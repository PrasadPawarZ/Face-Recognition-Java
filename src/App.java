import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

public class App {
    public static void main(String[] args) throws Exception {
        if (args.length < 2 || args.length > 3) {
            printUsage();
            return;
        }

        Path cascadePath = Paths.get(args[0]);
        Path inputImagePath = Paths.get(args[1]);
        Path outputImagePath = args.length == 3
            ? Paths.get(args[2])
            : Paths.get("detected_faces.jpg");

        if (!Files.exists(cascadePath)) {
            throw new IllegalArgumentException("Cascade file not found: " + cascadePath.toAbsolutePath());
        }

        if (!Files.exists(inputImagePath)) {
            throw new IllegalArgumentException("Input image not found: " + inputImagePath.toAbsolutePath());
        }

        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        CascadeClassifier faceDetector = new CascadeClassifier(cascadePath.toString());
        if (faceDetector.empty()) {
            throw new IllegalStateException("Failed to load cascade classifier: " + cascadePath.toAbsolutePath());
        }

        Mat image = Imgcodecs.imread(inputImagePath.toString());
        if (image.empty()) {
            throw new IllegalStateException("Failed to read image: " + inputImagePath.toAbsolutePath());
        }

        MatOfRect faceDetections = new MatOfRect();
        faceDetector.detectMultiScale(image, faceDetections);

        System.out.println(String.format("Detected %s faces", faceDetections.toArray().length));

        for (Rect rect : faceDetections.toArray()) {
            Imgproc.rectangle(image, rect.tl(), rect.br(), new Scalar(0, 255, 0), 3);
        }

        Imgcodecs.imwrite(outputImagePath.toString(), image);
        System.out.println("Detection complete. Check " + outputImagePath.toAbsolutePath());
    }

    private static void printUsage() {
        System.out.println("Usage: java App <path-to-haarcascade_frontalface_default.xml> <path-to-image> [output-image]");
        System.out.println("Example: java App haarcascade_frontalface_default.xml test_image.jpg detected_faces.jpg");
    }
}
