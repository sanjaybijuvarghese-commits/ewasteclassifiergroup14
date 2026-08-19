import os
os.environ['TF_CPP_MIN_LOG_LEVEL'] = '3'
os.environ['TF_ENABLE_ONEDNN_OPTS'] = '0'
os.environ['PYTHONWARNINGS'] = 'ignore'

import sys
import warnings
warnings.filterwarnings('ignore')
stderr = sys.stderr
sys.stderr = open(os.devnull, 'w')

import numpy as np
import tensorflow as tf
from PIL import Image
from tensorflow.keras.applications.resnet50 import preprocess_input as resnet_preprocess

sys.stderr = stderr

image_path = sys.argv[1]
model_type  = sys.argv[2]

CLASSES = [
    "Battery", "Keyboard", "Microwave", "Mobile",
    "Mouse", "PCB", "Player", "Printer",
    "Television", "Washing Machine"
]

image = Image.open(image_path).convert("RGB").resize((224, 224))
tensor = np.array(image, dtype=np.float32)
tensor = np.expand_dims(tensor, axis=0)

if model_type == "resnet":
    model = tf.keras.models.load_model("models/resnet.keras", compile=False)
    tensor = resnet_preprocess(tensor)
else:
    model = tf.keras.models.load_model("models/mobilenet.keras", compile=False)

predictions = model.predict(tensor, verbose=0)
predicted_index = int(np.argmax(predictions[0]))
confidence = float(predictions[0][predicted_index])

print(CLASSES[predicted_index])
print(f"{confidence:.4f}")
