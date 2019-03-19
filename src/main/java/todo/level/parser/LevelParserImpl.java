package todo.level.parser;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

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
    private static final String INPUTS_PACKAGE = "todo.level.inputs.";
    private static final String INSTRUCTIONS_PACKAGE = "todo.vm.instructions.";
    private static final String PARSER_PACKAGE = "todo.level.parser.";

    private Document document;
    private LevelBuilder builder;
    private Element level;

    @Override
    public Level parseLevel(final InputStream filePath) throws LevelParsingException {
        init(filePath);
        parseSimpleInformations();
        parseInputGenerator();
        parseAllowedInstructions();
        parseSolution();
        return this.builder.build();
    }

    private void init(final InputStream pathfile) throws LevelParsingException {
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
        // null is safe because it is blocked in the builder
        parseTag("title", this.builder::setTitle);
        parseTag("memoryAddresses", n -> this.builder.setMemoryAddressesCount(Integer.parseInt(n)));
        parseTag("description", this.builder::setDescription);
    }

    private void parseTag(final String parameter, final Consumer<String> setter) {
        final Node node = this.level.getElementsByTagName(parameter).item(0);
        setter.accept(node.getNodeType() == Node.ELEMENT_NODE ? ((Element) node).getAttribute("ref") : null);
    }

    private void parseInputGenerator() throws LevelParsingException {
        final Node inputNode = this.level.getElementsByTagName("inputGenerator").item(0);
        final String className = INPUTS_PACKAGE + inputNode.getTextContent();
        // Used for generator too, but it never has a position, hence the empty Optional
        final InputGenerator generator = getInstance(className, InputGenerator.class, Optional.empty());
        if (inputNode.getNodeType() == Node.ELEMENT_NODE) {
            final Element inputElement = (Element) inputNode;
            for (int i = 0; i < inputElement.getAttributes().getLength(); i++) {
                final Node attribute = inputElement.getAttributes().item(i);
                final String setter = attribute.getNodeName().substring(0, 1).toUpperCase() 
                                        + attribute.getNodeName().substring(1);
                try {
                    generator.getClass()
                             .getMethod("set" + setter, int.class)
                             .invoke(generator, Integer.parseInt(attribute.getNodeValue()));
                } catch (final IllegalAccessException e) {
                    throw new LevelParsingException(
                            "You don't have access to the setter for: " + setter + " inside " + generator.getClass());
                } catch (final InvocationTargetException e) {
                    throw new LevelParsingException(
                            "Setter of " + setter + " inside " + generator.getClass() + " throws an exception");
                } catch (final NoSuchMethodException e) {
                    throw new LevelParsingException("There's no setter of " + setter + "inside" + generator.getClass());
                }
            }
        }
        this.builder.setInputGenerator(generator);
    }

    private void parseAllowedInstructions() throws LevelParsingException {
        final NodeList instructionsList = this.level.getElementsByTagName("allowedInstructions")
                                                    .item(0)
                                                    .getChildNodes();
        for (int i = 0; i < instructionsList.getLength(); i++) {
            if (instructionsList.item(i).getNodeType() == Node.ELEMENT_NODE) {
                final Element singleInstruction = (Element) instructionsList.item(i);
                final String className = INSTRUCTIONS_PACKAGE
                                            + singleInstruction.getTagName().substring(0, 1).toUpperCase()
                                            + singleInstruction.getTagName().substring(1);
                final Class<? extends Instruction> type = getClass(className, Instruction.class);
                if (type == Jump.class) {
                    this.builder.addAllowedInstruction(new Jump().getTarget().getClass());
                }
                this.builder.addAllowedInstruction(type);
            }
        }
    }

    private void parseSolution() throws LevelParsingException {
        // First part, create the temporary solution and populate the jumps map
        final List<Instruction> temporarySolution = new ArrayList<>();
        final Map<String, Jump> jumps = new HashMap<>();
        final NodeList solutionList = this.level.getElementsByTagName("solution")
                                                .item(0)
                                                .getChildNodes();
        for (int i = 0; i < solutionList.getLength(); i++) {
            if (solutionList.item(i).getNodeType() == Node.ELEMENT_NODE) {
                final Element singleInstruction = (Element) solutionList.item(i);
                final String className = INSTRUCTIONS_PACKAGE
                                            + singleInstruction.getTagName().substring(0, 1).toUpperCase()
                                            + singleInstruction.getTagName().substring(1);
                Instruction type;
                if (singleInstruction.hasAttribute("position")) {
                    type = getInstance(className,
                                       Instruction.class,
                                       Optional.of(Integer.parseInt(singleInstruction.getAttribute("position"))));
                } else {
                    type = getInstance(className, Instruction.class, Optional.empty());
                }
                if (type.getClass() == Jump.class) {
                    final Jump jump = (Jump) type;
                    jumps.put(singleInstruction.getAttribute("label"), jump);
                }
                if (type.getClass() == Target.class) {
                    final Target target = (Target) type;
                    target.setLabel(singleInstruction.getAttribute("label"));
                    type = target;
                }
                temporarySolution.add(type);
            }
        }

        // Second part, go from temporary solution to actual solution
        temporarySolution.stream()
                         .map(instr -> {
                             if (instr.getClass() == Target.class) {
                                 final Target target = (Target) instr;
                                 return jumps.get(target.getLabel()).getTarget();
                             }
                             return instr;
                         })
                         .forEach(this.builder::addToSolution);
    }

    private <T> T getInstance(final String className, final Class<T> parent, final Optional<Integer> position)
            throws LevelParsingException {
        final Class<T> found = getClass(className, parent);
        try {
            if (position.isPresent()) {
                return found.getConstructor(int.class).newInstance(position.get());
            } else {
                return found.newInstance();
            }
        } catch (final InstantiationException exception) {
            throw new LevelParsingException("Can't create an instance of the class: " + className);
        } catch (final IllegalAccessException e) {
            throw new LevelParsingException("You don't have access to the class: " + className);
        } catch (final NoSuchMethodException e) {
            throw new LevelParsingException("No constructor with int argument found for class: " + className);
        } catch (final InvocationTargetException e) {
            throw new LevelParsingException("An exception was found while calling methods on class: " + className);
        }
    }

    @SuppressWarnings("unchecked")
    private <T> Class<T> getClass(final String className, final Class<T> parent) throws LevelParsingException {
        Class<?> found;
        try {
            found = Class.forName(className);
        } catch (final ClassNotFoundException e1) {
            try {
                final List<String> split = Arrays.asList(className.split("\\."));
                found = Class.forName(PARSER_PACKAGE + split.get(split.size() - 1));
            } catch (final ClassNotFoundException e2) {
                throw new LevelParsingException(
                        "The class: " + className + " doesn't exist, not even in the parser package");
            }
        }
        if (parent.isAssignableFrom(found)) {
            // Downcast is safe because it was checked at runtime
            return (Class<T>) found;
        } else {
            throw new LevelParsingException("The class: " + className + " is of the wrong type");
        }

    }
}
