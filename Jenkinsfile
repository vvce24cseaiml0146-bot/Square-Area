pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    environment {
        DOCKERHUB_USERNAME = 'syedaaaa123'
        IMAGE_NAME = 'square-area'
    }

    stages {

        stage('Git Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/vvce24cseaiml0146-bot/Square-Area.gitL'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t %DOCKERHUB_USERNAME%/%IMAGE_NAME%:latest .'
            }
        }

        stage('Docker Hub Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    bat '''
                        echo %DOCKER_TOKEN% | docker login -u %DOCKER_USER% --password-stdin
                        docker push %DOCKERHUB_USERNAME%/%IMAGE_NAME%:latest
                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Build and Docker Hub push successful!'
        }
        failure {
            echo 'Pipeline failed!'
        }
    }
}
