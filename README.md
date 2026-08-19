# ♻️ E-Waste Classification System

An intelligent desktop application combining **JavaFX** and deep learning models (**MobileNet** & **ResNet**) to automate the classification and disposal guidance of electronic waste.

---

## 📌 Features

- **Interactive GUI**: Built with JavaFX and FXML for seamless image uploads and result visualization.
- **Dual Model Support**: Deep learning inference using fine-tuned **MobileNet** and **ResNet** architectures.
- **Disposal Recommendations**: Provides actionable e-waste management and recycling advice based on classification results.
- **User Authentication**: Simple login and user session management.

---

## 🛠️ Tech Stack

- **Frontend / Desktop UI**: Java (JDK 17+), JavaFX, FXML, CSS
- **Machine Learning / Backend**: Python 3.x, TensorFlow / Keras, NumPy, OpenCV / PIL
- **Integration**: Java `ProcessBuilder` bridging UI events to Python inference scripts

---

## 📂 Project Structure

```text
├── models/                  # Pretrained model weights (.keras files)
├── src/
│   ├── application/         # JavaFX controllers, views (.fxml), and logic
│   │   ├── Main.java
│   │   ├── scenecontroller.java
│   │   ├── ImageUploader.java
│   │   ├── AIModel.java
│   │   ├── Prediction.java
│   │   └── DisposalGuide.java
│   └── fonts/               # Custom UI typography (Poppins)
├── predict_model.py         # Python inference script
├── users.txt                # Local user data store
└── .gitignore
