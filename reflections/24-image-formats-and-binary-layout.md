# Lecture 24 — Image Formats and Binary Layout

## Reflection

File extensions describe a format family, but they do not explain the bytes inside a file. PNG, JPEG, and GIF make different tradeoffs in compression, transparency, color representation, and animation. Understanding their signatures and internal structure helps explain why one format suits a photograph while another suits a small animation or a lossless graphic.

Research should come before implementation when the assignment is about binary details. A byte inspector is only useful if each segment has a defined meaning and the explanation distinguishes what the format guarantees from what one sample happens to contain. AI can help summarize, but I still need to check claims against reliable specifications and test files.

## Review prompts

- How do PNG, JPEG, and GIF differ in typical use?
- What information can a file signature provide?
- Why should binary structures be researched before coding an inspector?
- How can I verify a claim about a format?
