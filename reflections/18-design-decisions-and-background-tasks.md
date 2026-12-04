# Lecture 18 — Design Decisions and Background Tasks

## Reflection

Presenting a project makes design choices concrete: I need to explain what problem each part solves and what would happen with unexpected input. Keeping short decision notes during development can make that explanation more precise later.

Long-running operations should not block a graphical interface. A background task can report progress and completion back to the UI thread. When several tasks have different sizes, overall progress should reflect their relative work rather than averaging their percentages equally. Interoperability between JavaFX and Swing is possible, but it adds thread and lifecycle boundaries that need careful handling.

## Review prompts

- How can I document a design decision while coding?
- Why must a long task run away from the UI thread?
- How should progress be combined across tasks of different sizes?
- What extra care is needed when JavaFX and Swing work together?
