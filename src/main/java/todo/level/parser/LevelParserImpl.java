package todo.level.parser;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import todo.level.Level;
import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.InputGenerator;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;

public class LevelParserImpl implements LevelParser {

    private Document document;
    private LevelBuilder builder;
    private Element level;
    private InputGenerator generator;
    private Node attribute;
    private final List<Instruction> temporarySolution;
    private final Map<String, Jump> jumps;

    public LevelParserImpl() {
        this.jumps = new HashMap<>();
        this.temporarySolution = new ArrayList<>();
    }

    @Override
    public Level parseLevel(final File filePath) throws LevelParsingException {
        init(filePath);
        parseSimpleInformations();
        parseInputGenerator();
        parseAllowedInstructions();
        parseSolution();
        return this.builder.build();
    }

    private void init(final File pathfile) throws LevelParsingException {
        // New builder and Element for the level
        try {
            this.builder = new LevelBuilder();
            this.document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(pathfile);
            this.level = this.document.getDocumentElement();
        } catch (final ParserConfigurationException e) {
            throw new LevelParsingException(
                    "A severe parser configuration error occurred for " + pathfile + " pathfile");
        } catch (final IOException e) {
            throw new LevelParsingException("There is something wrong with the " + pathfile + " pathfile");
        } catch (final SAXException e) {
            throw new LevelParsingException(
                    "An error occurred while trying to parse the document contained in the " + pathfile + " pathfile");
        }
    }

    private void parseSimpleInformations() {
        // Setting of title, memory addresses and description. null is actually safe
        // because it is blocked in the builder
        final Node titleNode = this.level.getElementsByTagName("title").item(0);
        this.builder.setTitle(getAttributeForNode(titleNode));
        final Node addressesNode = this.level.getElementsByTagName("memoryAddresses").item(0);
        this.builder.setMemoryAddressesCount(Integer.parseInt(getAttributeForNode(addressesNode)));
        final Node descriptionNode = this.level.getElementsByTagName("description").item(0);
        this.builder.setDescription(getAttributeForNode(descriptionNode));
    }

    private String getAttributeForNode(final Node parameterNode) {
        return parameterNode.getNodeType() == Node.ELEMENT_NODE ? ((Element) parameterNode).getAttribute("ref") : null;
    }

    private void parseInputGenerator() throws LevelParsingException {
        // Setting of input generator, reflection is used allowing flexibility
        try {
            final Node inputNode = this.level.getElementsByTagName("inputGenerator").item(0);
            this.generator = Stream.of(InputType.values())
                    .filter(input -> input.toString().equals(inputNode.getTextContent())).findFirst()
                    .orElseThrow(NoSuchElementException::new).getGenerator();
            if (inputNode.getNodeType() == Node.ELEMENT_NODE) {
                final Element inputElement = (Element) inputNode;
                for (int i = 0; i < inputElement.getAttributes().getLength(); i++) {
                    this.attribute = inputElement.getAttributes().item(i);
                    final String setter = this.attribute.getNodeName().substring(0, 1).toUpperCase()
                            + this.attribute.getNodeName().substring(1);
                    this.generator.getClass().getMethod("set" + setter, int.class).invoke(this.generator,
                            Integer.parseInt(this.attribute.getNodeValue()));
                }
            }
            this.builder.setInputGenerator(this.generator);
        } catch (final IllegalAccessException e) {
            throw new LevelParsingException("You don't have access to the setter for parameter "
                    + this.attribute.getNodeName() + " inside " + this.generator);
        } catch (final InvocationTargetException e) {
            throw new LevelParsingException("Setter for parameter " + this.attribute.getNodeName() + " inside "
                    + this.generator + " throws an exception");
        } catch (final NoSuchMethodException e) {
            throw new LevelParsingException("Input generator parameter " + this.attribute.getNodeName()
                    + " was not found for the input generator " + this.generator);
        }
    }

    private void parseAllowedInstructions() {
        // Parse the allowed instructions and add them to the builder
        final NodeList instructionsList = this.level.getElementsByTagName("allowedInstructions").item(0)
                .getChildNodes();
        for (int i = 0; i < instructionsList.getLength(); i++) {
            if (instructionsList.item(i).getNodeType() == Node.ELEMENT_NODE) {
                final Element singleInstruction = (Element) instructionsList.item(i);
                final InstructionType type = Stream.of(InstructionType.values())
                        .filter(instr -> instr.toString().equals(singleInstruction.getTagName().toUpperCase()))
                        .findFirst().orElseThrow(NoSuchElementException::new);
                // If one of the instructions is a jump I need to add to the allowed
                // instructions also JumpTarget, but it is hidden
                if (type == InstructionType.JUMP) {
                    this.builder.addAllowedInstruction(new Jump().getTarget().getClass());
                }
                this.builder.addAllowedInstruction(type.getInstruction().getClass());
            }
        }
    }

    private void parseSolution() throws LevelParsingException {
        // Parse the solution for this level

        // First part, create the temporary solution and populate the jumps map
        final NodeList solutionList = this.level.getElementsByTagName("solution").item(0).getChildNodes();
        for (int i = 0; i < solutionList.getLength(); i++) {
            if (solutionList.item(i).getNodeType() == Node.ELEMENT_NODE) {
                final Element singleInstruction = (Element) solutionList.item(i);
                Instruction toAdd = Stream.of(InstructionType.values())
                        .filter(instr -> instr.toString().equals(singleInstruction.getTagName().toUpperCase()))
                        .findFirst().orElseThrow(NoSuchElementException::new).getInstruction();
                if (toAdd.getClass() == Jump.class) {
                    final Jump jump = (Jump) toAdd;
                    this.jumps.put(singleInstruction.getAttribute("label"), jump);
                }
                if (toAdd.getClass() == DummyTarget.class) {
                    final DummyTarget target = (DummyTarget) toAdd;
                    target.setLabel(singleInstruction.getAttribute("label"));
                    toAdd = target;
                }
                this.temporarySolution.add(toAdd);
            }
        }

        // Second part, go from temporary solution to actual solution
        this.temporarySolution.stream().map(instr -> {
            if (instr.getClass() == DummyTarget.class) {
                final DummyTarget target = (DummyTarget) instr;
                return this.jumps.get(target.getLabel()).getTarget();
            }
            return instr;
        }).forEach(this.builder::addToSolution);
    }
}
