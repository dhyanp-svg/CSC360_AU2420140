# Lecture 04 — Swing Graphics and Documentation

## Reflection

The Swing examples helped me keep the application window and drawing surface distinct: a JFrame contains a JPanel, and the panel handles custom painting. When I override paintComponent, calling the parent implementation first lets Swing clear and prepare the drawing area before I render the new frame.

I also want to think of painting as something that can happen again, such as after a resize or refresh. Drawing code should be able to reproduce the current view from the program's state instead of depending on one initial paint call.

The geometry exercises connect code to simple constructions. Two diagonal points can define a rectangle once I calculate its left, top, width, and height. Three points define a triangle, but if they lie on one straight line they do not enclose an area.

Documentation is part of making the work understandable. A short README should say what the program does and how to run it; comments are most useful when they explain a reason or a non-obvious choice.

## Revision prompts

- What belongs in a JFrame and what belongs in a JPanel?
- Why should a custom paintComponent call the parent method?
- Why should drawing be repeatable after a repaint?
- How can two opposite corners define a rectangle?
- What makes three points collinear?
- What should a concise project README explain?
