# conftest.py
import os
import sys

# Добавляем корень проекта в sys.path, чтобы pytest видел модули models, storage, algorithms
sys.path.insert(0, os.path.dirname(__file__))