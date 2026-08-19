package application;

import java.io.IOException;

// JavaFX event handling
import javafx.event.ActionEvent;

// JavaFX FXML
import javafx.fxml.FXML;

// JavaFX UI elements
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;

// JavaFX Stage (window)
import javafx.stage.Stage;

public class scenecontroller {

    @FXML private RadioButton model1res;
    @FXML private RadioButton model2mob;
    @FXML private ToggleGroup aiModel;

    @FXML private ImageView imageViewmodel1;
    @FXML private ImageView imageViewmodel2;

    @FXML private TextArea predResult1;
    @FXML private TextArea recommendResult1;
    @FXML private TextArea predResult2;
    @FXML private TextArea recommendResult2;

    @FXML private Label statusLabel;
    @FXML private TabPane tabPane;
    @FXML private Label imageViewLabel1;
    @FXML private Label imageViewLabel2;

    private AIModel aimodel = new AIModel();
    private ImageUploader uploader = new ImageUploader();

    @FXML
    public void tabSelect() {
        if (model1res.isSelected()) {
            tabPane.getSelectionModel().select(0);
        }
        if (model2mob.isSelected()) {
            tabPane.getSelectionModel().select(1);
        }
    }

    public void switchToMain(ActionEvent event) {
        try {
            Main.switchScene("main1.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void switchToLogin(ActionEvent event) {
        try {
            Main.switchScene("login1.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onClickUpload() {
        Stage stage = (Stage) statusLabel.getScene().getWindow();
        uploader.uploadImage(stage);

        if (uploader.getImage() != null) {
            imageViewmodel1.setImage(uploader.getImage());
            imageViewmodel2.setImage(uploader.getImage());
            statusLabel.setText("Status: Image Loaded ✓");
            imageViewLabel1.setVisible(false);
            imageViewLabel2.setVisible(false);
        } else {
            statusLabel.setText("Status: No Image Selected");
        }
    }

    @FXML
    public void onClickPredict() {

        if (uploader.getImagePath() == null) {
            statusLabel.setText("Status: Please upload an image first!");
            return;
        }

        if (aiModel.getSelectedToggle() == null) {
            statusLabel.setText("Status: Please select a model first!");
            return;
        }

        if (model1res.isSelected()) {
            aimodel.modelName = "resnet";
        } else {
            aimodel.modelName = "mobnet";
        }

        statusLabel.setText("Status: Classifying...");

        Prediction pred = aimodel.classifyImage(uploader.getImagePath());

        WasteItem wasteItem = new WasteItem(pred.getItemType());
        DisposalGuide guide = new DisposalGuide(pred.getItemType());

        String resultText = pred.getResult() + "\n" + wasteItem.getItemDetails();
        String recommendText = guide.getRecommendation();

        if (model1res.isSelected()) {
            predResult1.setText(resultText);
            recommendResult1.setText(recommendText);
        } else {
            predResult2.setText(resultText);
            recommendResult2.setText(recommendText);
        }

        statusLabel.setText("Status: Done!");
    }
}