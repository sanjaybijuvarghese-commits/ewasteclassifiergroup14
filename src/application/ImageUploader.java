package application;

import java.io.File;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class ImageUploader {
    private Image image;
    private String imagePath;

    public void uploadImage(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select E-Waste Image");

        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null && validateImage(selectedFile)) {
            this.image = new Image(selectedFile.toURI().toString());
            this.imagePath = selectedFile.getAbsolutePath();
        }
    }

    public boolean validateImage(File file) {
        return file.exists() && file.length() > 0;
    }

    public Image getImage() { return image; }
    public String getImagePath() { return imagePath; }
}