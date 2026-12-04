# Lecture 07 — Compilation, CI, and Testing

## Reflection

I now have a clearer picture of how Java source becomes a runnable artifact: the compiler produces class files, and a packaging step can collect them into a JAR. Build configuration decides how compilation and packaging happen, while the manifest can identify the entry point for an executable archive.

This also explains why generated binaries usually belong in build output rather than source control: they can be recreated from source and configuration. Continuous integration automates checks after changes, but tests still need clear scope. Unit tests examine a small behavior in isolation; integration tests check how parts work together. Encoding is another practical detail: characters may take different numbers of bytes in UTF-8, so text should be decoded with the format actually used.

## Review prompts

- What is the difference between source, class files, and a JAR?
- What does a JAR manifest describe?
- How do unit and integration tests differ?
- Why should generated build output stay out of Git?
