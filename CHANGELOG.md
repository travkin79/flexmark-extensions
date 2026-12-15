# Changelog

All notable changes to the flexmark-extensions are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/). Releases carry a version
`x.y.z-yyyyMMdd-HHmm`, i.e. a version number and the moment of the release.

## [Unreleased]

## [1.1.0] - 2026-12-15

### Added

- flexmark-ext-sourcetracking: a new extension adding the attributes `source-offset` and `source-length` to rendered
  HTML elements, enabling navigation between the Markdown source code and an HTML preview.
- flexmark-extensions-info: a new module with `FlexmarkExtensionsInfo.getVersion()`, answering the version of the
  extensions in use, or `null` if it cannot be determined. Every extension depends on it.
- Every module ships its version in a resource, and every JAR's manifest carries `Implementation-Version` and the
  other default implementation entries.
- flexmark-ext-plantuml: where a diagram cannot be rendered, the reason is logged at debug level through the SLF4J
  API. No binding is declared, the embedding application provides one.
- Code coverage reports per module (JaCoCo) and tests for the PlantUML, math, figures and Jira ticket links
  extensions.

### Changed

- The extensions are licensed under the BSD 3-Clause License, previously the BSD 2-Clause License. Every Java file
  names the licence in its header, and the build fails if a Java file lacks that header.
- flexmark-ext-plantuml: renders diagrams with PlantUML's EPL edition `net.sourceforge.plantuml:plantuml-epl` instead
  of the GPL edition `net.sourceforge.plantuml:plantuml`, see the README. The EPL edition renders no Ditaa, JCCKit or
  Sudoku diagrams and writes no WebP images. The libraries PlantUML bundles (ELK, EMF, JLaTeXMath, Guava) are
  resolved as dependencies, so that licence reports and SBOMs list them.
- Built on flexmark-java `0.66.0-20261208-1547`, previously `0.65.2-20260519-1651`.

### Removed

- The extensions' own Guava dependency. HTML in captions is escaped with flexmark's escaping instead.

### Fixed

- flexmark-ext-math: a display formula whose closing `$$` starts a line was not recognised, and its content was read
  as Markdown.
- flexmark-ext-math: the content of an in-line formula was parsed as Markdown, e.g. as a link or code span, instead
  of being kept as text.
- flexmark-ext-math: a display formula whose closing `$$` was followed by text on the same line dropped that text
  from the output. Such a marker no longer closes a formula.
- flexmark-ext-figures: a `figure` element was opened, but never closed, around an image that is not rendered, e.g.
  with a suppressed link prefix. Inside a heading this made rendering fail.

## [1.0.1] - 2026-08-11

### Fixed

- flexmark-ext-math: an in-line formula next to punctuation, e.g. `$O(n)$.` or `($2^{127}$ vs $2^{128}$)`, was not
  recognised, and its `$` characters ended up in the HTML output.

## [1.0.0] - 2026-05-21

The first release of the extensions as a project of their own. Before, flexmark-ext-plantuml, flexmark-ext-math and
flexmark-ext-figures were part of Advantest's fork of [flexmark-java](https://github.com/advantest/flexmark-java), last
released with `0.65.1-20251030-1701`. They were moved out of the fork to keep its differences to the original
flexmark-java small, and to keep the extensions built by and for Advantest apart from it.

### Added

- flexmark-ext-jira-ticket-links: a new extension rendering Jira ticket numbers as links to the tickets. The Jira URL
  and the pattern of the Jira project keys can be configured.
- flexmark-ext-plantuml: the `figure` element around a diagram can carry additional attributes, e.g. from attribute
  providers.

### Changed

- The extensions have the group ID `com.advantest.flexmark` and the packages `com.advantest.flexmark.ext.*`,
  previously `com.vladsch.flexmark` and `com.vladsch.flexmark.ext.*`.
- The extensions have versions of their own, starting with 1.0.0, independent of flexmark-java's versions.
- Built on flexmark-java `0.65.2-20260519-1651`, previously `0.65.1-20251030-1701`.
- flexmark-ext-plantuml: renders diagrams with PlantUML `1.2026.3`, previously `1.2025.9`.

### Fixed

- flexmark-ext-plantuml: only the `svg` element of PlantUML's output is embedded in the HTML output. PlantUML
  `1.2026.3` writes a processing instruction `<?plantuml …?>` ahead of it, see
  [plantuml/plantuml#2583](https://github.com/plantuml/plantuml/issues/2583).

[Unreleased]: https://github.com/advantest/flexmark-extensions/compare/1.1.0-20261215-1041...HEAD
[1.1.0]: https://github.com/advantest/flexmark-extensions/compare/1.0.1-20260811-1540...1.1.0-20261215-1041
[1.0.1]: https://github.com/advantest/flexmark-extensions/compare/1.0.0-20260521-0957...1.0.1-20260811-1540
[1.0.0]: https://github.com/advantest/flexmark-extensions/tree/1.0.0-20260521-0957
