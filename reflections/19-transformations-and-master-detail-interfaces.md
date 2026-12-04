# Lecture 19 — Transformations and Master-Detail Interfaces

## Reflection

A master-detail interface connects a selected item to a focused view of its details. Selection listeners and live filtering let the interface respond as the user explores the data, but the state changes should remain predictable.

Translation, rotation, and scaling change how a shape is displayed. Their order and pivot point matter: rotating around the origin produces a different result from rotating around the shape's own center. It is useful to distinguish a node's layout position from a transform applied to it. Together, these concepts show how interface behavior and geometric behavior both depend on explicit state.

## Review prompts

- How does selection update a detail panel?
- What makes a live filter feel responsive?
- Why does a transform's pivot point matter?
- How do node position and translation differ?
