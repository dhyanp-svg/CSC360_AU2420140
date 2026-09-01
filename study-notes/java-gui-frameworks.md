# Java GUI Frameworks

Java GUI frameworks provide windows, buttons, layouts, events, and drawing surfaces.

## Swing

Swing is a mature Java desktop toolkit. A `JFrame` is a top-level window and a `JPanel` is a reusable area inside it. Custom drawing is commonly placed in a panel's `paintComponent(Graphics)` method.

## JavaFX

JavaFX is a more modern Java UI toolkit with a scene graph, CSS-style styling, and declarative layout support. It is useful when an application benefits from richer interface controls or animations.

In either framework, update interface components on the appropriate UI thread and keep expensive work off that thread so the window remains responsive.
