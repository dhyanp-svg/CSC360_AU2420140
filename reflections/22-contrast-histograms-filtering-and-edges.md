# Lecture 22 — Contrast, Histograms, Filtering, and Edges

## Reflection

Image processing begins with measurable pixel values. Contrast affects how clearly regions differ, and a histogram summarizes how often each intensity occurs. Histogram equalization uses the cumulative distribution to remap intensities, while Otsu's method chooses a threshold by separating two groups in a bimodal distribution.

Filtering changes local image structure. Convolution combines a neighborhood with a kernel, which can smooth noise or emphasize patterns. Edge detection looks for sharp intensity changes; methods such as Sobel and Canny organize that search in different ways. I see these techniques as connected stages: diagnose the image, choose a transformation, and inspect whether the result supports the task.

## Review prompts

- What can an intensity histogram tell me?
- How does equalization remap values?
- What does Otsu's threshold try to separate?
- How does convolution use a kernel?
- Why are edges useful in image analysis?
