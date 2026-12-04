# Lecture 06 — Graphics Complexity, Maven, and Concurrency

## Reflection

The graphics examples form a useful progression: simple primitives can be combined into polygons, and recursive rules can produce more complex patterns. Triangles are especially useful because many complicated surfaces can be divided into smaller triangular pieces.

The software workflow matters alongside the math. Maven has a lifecycle that moves from cleaning old output through compiling, testing, and packaging. Keeping a local branch synchronized before starting work reduces avoidable merge problems. Longer operations also need care: a desktop interface should not freeze while work runs, and a slow first launch can reflect runtime initialization rather than a drawing bug.

## Review prompts

- How do primitives, polygons, and recursive patterns differ?
- What steps does Maven run during a package build?
- Why synchronize a branch before beginning changes?
- Why should lengthy work stay off the UI thread?
