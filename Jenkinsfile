pipeline {
    agent any

    environment {
        APP_NAME = "dtf-audio-recognition"
        IMAGE_NAME = "dtf-audo-recognition:latest"
        CONTAINER_NAME = "dtf-audio-recognition"
        PORT = "8404"
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build JAR') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t $IMAGE_NAME .'
            }
        }

        stage('Stop Old Container') {
            steps {
                sh '''
                docker stop $CONTAINER_NAME || true
                docker rm $CONTAINER_NAME || true
                '''
            }
        }

        stage('Run Docker Container') {
            steps {
                sh '''
                docker run -d \
                  --name $CONTAINER_NAME \
                  -p $PORT:$PORT \
                  $IMAGE_NAME
                '''
            }
        }
    }

    post {
        success {
            echo "DTF Audio Recognition started on port 8404"
        }
    }
}
