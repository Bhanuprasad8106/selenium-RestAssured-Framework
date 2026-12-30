pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                bat '''
                    set "PATH=C:\\Windows\\System32;C:\\Windows;%PATH%"
                    set "JAVA_HOME=C:\\Program Files\\Java\\jdk-11"
                    set "PATH=%JAVA_HOME%\\bin;%PATH%"
                    call "C:\\Users\\bhanu\\Tools\\apache-maven-3.9.16\\bin\\mvn.cmd" clean test
                '''
            }
        }
    }

   post {
    always {
        junit testResults: '**/target/surefire-reports/*.xml',
              allowEmptyResults: true

        archiveArtifacts artifacts: 'screenshots/**/*.png',
                        allowEmptyArchive: true
    }
}
}