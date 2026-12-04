# PNG, JPEG, GIF, and Binary Layout

## Format tradeoffs
PNG uses lossless compression and supports alpha transparency. JPEG uses lossy compression suited to photographs. GIF uses an indexed palette and can store simple animation.

## Reading bytes
File signatures identify formats. Internal headers, chunks, blocks, and markers describe image data and metadata. Endianness can differ by format field.

## Inspectors
A byte inspector should label every byte exactly once and explain the boundaries it uses. Verify claims with authoritative format documentation and multiple sample files.
