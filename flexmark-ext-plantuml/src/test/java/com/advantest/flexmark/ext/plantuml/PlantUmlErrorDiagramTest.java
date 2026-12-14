/*
 * Copyright © 2026 Advantest Europe GmbH
 * SPDX-License-Identifier: BSD-3-Clause
 */
package com.advantest.flexmark.ext.plantuml;

import static org.junit.Assert.assertTrue;

import java.util.Map;

import org.junit.Test;

import com.vladsch.flexmark.util.ast.Document;

/**
 * An erroneous diagram renders as an error diagram showing the error message.
 */
public class PlantUmlErrorDiagramTest extends AbstractPlantUmlTest {

	private static final String ERRONEOUS_DIAGRAM = "@startuml\nclass ArrayList {\n@enduml\n";

	private static void assertErrorDiagram(String html) {
		assertTrue(html, html.contains("<svg"));
		assertTrue(html, html.contains("Syntax Error"));
	}

	@Test
	public void erroneousCodeBlockRendersAnErrorDiagram() {
		String html = renderer.render(parser.parse(ERRONEOUS_DIAGRAM));

		assertErrorDiagram(html);
	}

	@Test
	public void erroneousFencedCodeBlockRendersAnErrorDiagram() {
		String html = renderer.render(parser.parse("```plantuml\n" + ERRONEOUS_DIAGRAM + "```\n"));

		assertErrorDiagram(html);
	}

	@Test
	public void erroneousPumlFileRendersAnErrorDiagram() {
		Document document = parser.parse("![diagram](diagrams/broken.puml)");
		document.set(PlantUmlExtension.KEY_DOCUMENT_PATH_TO_FILE_CONTENTS_MAP,
				Map.of("diagrams/broken.puml", ERRONEOUS_DIAGRAM));

		String html = renderer.render(document);

		assertErrorDiagram(html);
	}
}