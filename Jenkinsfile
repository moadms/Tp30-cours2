pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test') {
            steps {
                sh 'mvn clean test package'
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t tp30-cicd-app:latest .'
            }
        }
        stage('Deploy') {
            steps {
                sh 'docker rm -f tp30-app || true'
                sh 'docker run -d --name tp30-app -p 8090:8080 tp30-cicd-app:latest'
            }
        }
    }
}
