# Pixel Memory and Endianness

## Pixel channels
RGB commonly uses three 8-bit channels. RGBA adds an alpha channel for transparency. A raw image's storage is approximately width × height × channel count bytes before metadata or compression.

## Flat indexing
For row-major pixels with n columns and c channels, the byte offset for row i and column j is (i × n + j) × c.

## Byte order
Channel order (RGB, BGR, RGBA) specifies color component arrangement. Endianness specifies how bytes of multi-byte numeric values are ordered. They are different concepts.
