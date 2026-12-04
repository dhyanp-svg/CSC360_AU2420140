# Contrast, Histograms, Filtering, and Edges

## Histograms and contrast
An intensity histogram counts pixel values. Its shape can reveal underexposure, overexposure, or a narrow contrast range. Histogram equalization remaps intensities using the cumulative distribution. Otsu's method selects a threshold by separating intensity groups.

## Convolution
A kernel combines each pixel with a neighborhood to smooth noise or emphasize structure.

## Edge detection
Edges occur where intensity changes sharply. Sobel estimates gradients; Canny adds stages such as smoothing and non-maximum suppression for cleaner edges.
