# Lecture 03 — Coordinates and Geometric Placement

## Reflection

Screen coordinates use the top-left corner as the origin, and the y-value increases downward. That is different from the usual graph I picture in mathematics, so I need to be deliberate when calculating where a shape should appear.

For a rectangle of width w and height h on a canvas W by H, its top-left corner is ((W - w) / 2, (H - h) / 2) when I want it centered. The formula makes clear why placing the top-left corner at the canvas midpoint would shift the shape down and right. It also works after a resize if I use the current canvas dimensions.

Drawing an outline and filling a shape are separate operations. I should decide which one I need and keep track of the current drawing color, rather than treating the drawing call as if it resets all the graphics state.

## Revision prompts

- How is the screen coordinate system oriented?
- Derive the top-left point for centering a rectangle.
- Why should a resizable drawing use the current canvas width and height?
- How do outline and fill operations differ?
