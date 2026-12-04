# Lecture 02 — Java Project Setup and GUI Applications

## Reflection

A graphical Java program needs a build setup as well as drawing code. Maven gives me a repeatable way to resolve dependencies and run build steps; the GUI toolkit supplies the window and interaction model. Treating those as separate pieces should make problems easier to track when an exercise grows.

The examples also raised the question of choosing a toolkit for the task. JavaFX and Swing organize interface code differently, so I should follow the framework already used by an exercise instead of mixing patterns. Event listeners connect user actions to a response, which is what turns a drawing into an interactive program.

Raster and vector images store visual information in different ways. A raster is a grid of pixels; a vector is described with shapes and paths. I want to keep that distinction in mind when thinking about how graphics are stored, scaled, and drawn.

## Revision prompts

- What does Maven manage during a build?
- How do JavaFX and Swing differ as GUI toolkits?
- How does an event listener make a program interactive?
- What information is stored by raster and vector images?
- What should stay on a GUI application thread?
