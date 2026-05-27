def mvn(String args) {
    if (isUnix()) {
        sh "mvn ${args}"
    } else {
        bat "mvn ${args}"
    }
}

pipeline {
    agent any

    stages {
        stage('Compile') {
            steps {
                script {
                    mvn 'clean compile test-compile'
                }
            }
        }

        stage('Test') {
            when {
                branch 'feature/*'
            }
            steps {
                script {
                    mvn 'test'
                }
            }
        }

        stage('Static Analysis') {
            when {
                branch 'develop'
            }
            steps {
                script {
                    mvn 'spotless:check'
                }
            }
        }

        stage('Coverage') {
            when {
                branch 'feature/*'
            }
            steps {
                script {
                    mvn 'jacoco:report jacoco:check@default-check'
                }
                junit testResults: '**/surefire-reports/*.xml'
                jacoco()
            }
        }

        stage('Install') {
            steps {
                script {
                    mvn 'install -DskipTests'
                }
            }
        }

        stage('Publish') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'cp converter-app/target/converter.jar C:/published-artifacts/'
                    } else {
                        bat 'copy converter-app\\target\\converter.jar C:\\published-artifacts\\'
                    }
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline завершён успешно'
        }
        failure {
            echo 'Pipeline завершён с ошибкой'
        }
    }
}
