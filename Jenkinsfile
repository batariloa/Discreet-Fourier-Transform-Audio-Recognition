pipeline {
    agent any

    environment {
        APP_NAME = "dft-audio-recognition"
        IMAGE_NAME = "dft-audo-recognition:latest"
        CONTAINER_NAME = "dft-audio-recognition"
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
                # Detect the first network that jenkins is connected to
                SELF_NET=$(docker inspect jenkins -f '{{range $net,$conf := .NetworkSettings.Networks}}{{$net}}{{end}}')

                docker run -d \
                  --name $CONTAINER_NAME \
                  --network "$SELF_NET" \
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
