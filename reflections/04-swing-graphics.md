# Lecture 04 — Swing Graphics and Documentation

## Reflection

Building the square exercise connected several ideas from the course: a window provides the context, a panel owns the drawing area, and `paintComponent` is responsible for rendering the current state. Calling the parent implementation first is important because it clears the old frame before the new one is drawn.

Writing a short README was also part of the exercise, not an afterthought. A clear run command and a plain description make the work easier for another person—and for me later in the semester—to understand and reproduce.

## Revision prompts

- Why should `super.paintComponent` be called in a Swing drawing method?
- What is the difference between filling and outlining a rectangle?
- What information should a small project README include?
