PDF_COMMAND = pdflatex -halt-on-error
SVG2PDF_COMMAND = inkscape --export-pdf

DIR_SRC = src
DIR_BUILD = build

svg2pdfs = $(patsubst %.svg,%.pdf,$(shell find $(DIR_SRC) -type f -name "*.svg"))

.PHONY: build clean

build: $(svg2pdfs) $(DIR_BUILD)/report.pdf

clean:
	@rm -rf $(DIR_BUILD)
	@find $(DIR_SRC) -type f -name "*.pdf" -delete

$(DIR_SRC)/%.pdf: $(DIR_SRC)/%.svg
	$(SVG2PDF_COMMAND) $@ $<

$(DIR_BUILD)/report.pdf: $(DIR_BUILD)/tex/content.pdf
	@mkdir -p $(dir $@)
	cp $< $@

$(DIR_BUILD)/tex/content.pdf: $(DIR_SRC)/content.tex $(shell find $(DIR_SRC)/$* -type f)
	@mkdir -p $(dir $@)
	cd $(dir $<); $(PDF_COMMAND) -output-directory=$(abspath $(dir $@)) $(notdir $<)
	@cd $(dir $<); $(PDF_COMMAND) -output-directory=$(abspath $(dir $@)) $(notdir $<) >/dev/null 2>&1
