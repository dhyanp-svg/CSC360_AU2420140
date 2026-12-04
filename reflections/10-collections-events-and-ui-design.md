# Lecture 10 — Collections, Events, and UI Design

## Reflection

Java collections provide standard ways to group and access data. Lists preserve order, sets focus on uniqueness, queues model processing order, and maps associate keys with values. A read-only view can help protect state, though it is important to understand whether the underlying collection can still change.

JavaFX events travel through a scene graph. Capturing and bubbling give different points at which a parent or child can respond, and consuming an event prevents it from continuing. This links technical event flow to interface design: clear affordances and a master-detail layout help people understand what can be selected and how the selected item changes the details shown.

## Review prompts

- When should I choose a List, Set, Queue, or Map?
- What is the difference between event capturing and bubbling?
- What does consuming an event do?
- How does a master-detail interface communicate selection?
