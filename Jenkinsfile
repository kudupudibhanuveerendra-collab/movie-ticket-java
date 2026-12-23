pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                sh 'docker build -t moviejavimg .'
            }
        }
        stage('Deploy') {
            steps {
                sh 'docker stop moviejavcont || true'
                sh 'docker rm moviejavcont || true'
                sh 'docker run -d -p 8087:8080 --restart unless-stopped --name moviejavcont moviejavimg'
            }
        }
    }
}
