# Design Decisions and Background Tasks

## Explaining design
Record why an approach was selected, its alternatives, and important assumptions. This makes later review and project demonstrations more precise.

## JavaFX Task and executors
Long-running work belongs in a background task. An ExecutorService manages worker threads; UI updates must be passed safely back to the JavaFX application thread.

## Weighted progress
If tasks have different workloads, combine their progress using workload weights. A simple average can misrepresent total completion.
