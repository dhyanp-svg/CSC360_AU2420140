# Lecture 03 — Coordinates and Geometric Placement

## Reflection

This lecture clarified why apparently simple placement problems need a formula. To centre a square, I need the available canvas size as well as the square's side length. The x and y coordinates are each the remaining space divided by two. Using that calculation means the result adapts when the canvas changes.

I also need to remember that screen coordinates increase downward on the y-axis. This is different from the graph layout I am used to in mathematics, and it matters when I reason about movement, alignment, and transformations.

## Revision prompts

- Derive the x and y coordinates for centring a rectangle.
- State how the Java 2D coordinate system differs from a Cartesian graph.
- Explain why hard-coded positions are fragile in a resizable window.
