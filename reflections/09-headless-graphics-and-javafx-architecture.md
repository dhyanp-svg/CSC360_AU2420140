# Lecture 09 — Headless Graphics and JavaFX Architecture

## Reflection

A graphical tree can show relationships at a glance, while an ASCII tree remains useful in terminals, logs, and headless environments. Text tools are easy to pipe into scripts; graphical tools make spatial relationships visible. The best representation depends on who or what needs to use the result.

JavaFX separates concerns in several ways. FXML can describe layout apart from application logic, while TreeView presents hierarchical data. Serialization can preserve objects for later use, but that requires a deliberate data format. A splash screen may use a separate stage or a preloader, and longer tasks should run in a worker so the interface can keep responding.

## Review prompts

- When is a text tree more useful than a graphical tree?
- What problem does FXML solve?
- How can a tree UI represent hierarchical data?
- Why should loading work not block the event thread?
