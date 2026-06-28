# Face Recognition Java

Minimal OpenCV face-detection demo in Java.

## What it does

- Loads a Haar cascade classifier
- Reads an input image
- Detects faces
- Draws rectangles around detections
- Writes the result to a new image file

## Requirements

- Java 11 or newer
- OpenCV Java bindings
- `haarcascade_frontalface_default.xml`
- An input test image

## Run

```bash
java App haarcascade_frontalface_default.xml test_image.jpg detected_faces.jpg
```

If you omit the output file, the app writes `detected_faces.jpg`.

## Notes

- Put the cascade XML and test image in the working directory, or pass full paths.
- Generated output images should not be committed.

