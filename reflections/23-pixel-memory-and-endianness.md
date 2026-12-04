# Lecture 23 — Pixels, Memory, and Endianness

## Reflection

A digital image can be viewed as a sequence of channel values. RGB uses three color components per pixel, while RGBA adds transparency. Once pixels are stored in a flat byte array, a two-dimensional coordinate must be translated into an offset based on image width and channel count.

The channel names do not by themselves tell me how bytes are arranged in memory. Formats and APIs may use different channel orders, and multi-byte values also follow an endian convention. Keeping the coordinate calculation, channel order, and byte order as separate questions makes it easier to debug raw image data.

## Review prompts

- How many channel bytes are used by RGB and RGBA?
- How can I calculate a pixel's byte offset?
- Why are channel order and endianness separate ideas?
- How does image size affect raw storage?
