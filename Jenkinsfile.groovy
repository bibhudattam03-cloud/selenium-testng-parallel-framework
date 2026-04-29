
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/bibhudattam03-cloud/selenium-testng-parallel-framework.git'
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn clean test'
            }
        }
    }
}
