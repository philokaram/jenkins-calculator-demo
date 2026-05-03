pipeline {
    agent any

    stages {
        stage('Clone/Pull Repository') {
            steps {
                 git branch: 'main',
                    url: 'https://github.com/philokaram/jenkins-calculator-demo.git'
            }
        }
        
        stage('Build project') {
            steps {
                sh 'mvn clean compile'
            }
        }
        
        stage('Run Unit Tests') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
    }
}
