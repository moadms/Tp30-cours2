pipeline {
    agent any

    environment {
        JAVA_HOME = 'C:\\Program Files\\Java\\jdk-21'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn clean test package'
                    } else {
                        bat 'mvn clean test package'
                    }
                }
            }
        }
        stage('Docker Build') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'docker build -t tp30-cicd-app:latest .'
                    } else {
                        bat 'docker build -t tp30-cicd-app:latest .'
                    }
                }
            }
        }
        stage('Deploy') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'docker rm -f tp30-app || true'
                        sh 'docker run -d --name tp30-app -p 8090:8080 tp30-cicd-app:latest'
                    } else {
                        bat 'docker rm -f tp30-app 2>nul || exit /b 0'
                        bat 'docker run -d --name tp30-app -p 8090:8080 tp30-cicd-app:latest'
                    }
                }
            }
        }
    }
}
