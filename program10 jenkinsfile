pipeline {
    agent any

    environment {
        REGISTRY = "localhost:5000"
        IMAGE_NAME = "demo-10-app"
        PYTHON = "C:\\Users\\HP\\AppData\\Local\\Python\\bin\\python.exe"
        DOCKER = "C:\\Users\\HP\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe"
    }

    stages {
        stage('1. Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('2. Application Build & Test') {
            steps {
                bat "\"%PYTHON%\" -m py_compile app.py"
            }
        }

        stage('3. Build & Tag Docker Image') {
            steps {
                bat "\"%DOCKER%\" build -t ${REGISTRY}/${IMAGE_NAME}:${BUILD_NUMBER} ."
            }
        }

        stage('4. Push Image to Registry') {
            steps {
                bat "\"%DOCKER%\" push ${REGISTRY}/${IMAGE_NAME}:${BUILD_NUMBER}"
            }
        }
    }
}
