pipeline {
    agent any

    triggers {
        pollSCM('H/5 * * * *')   // vérifie le dépôt toutes les 5 minutes
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'rm -rf build && mkdir -p build/classes build/test'
                sh 'javac -encoding UTF-8 -d build/classes src/*.java'
            }
        }
        stage('Test') {
            steps {
                sh 'javac -encoding UTF-8 -cp build/classes -d build/test test/*.java'
                sh 'java -cp build/classes:build/test TestsCourse'
            }
        }
    }

    post {
        success { echo 'Pipeline reussi : compilation et tests OK.' }
        failure { echo 'Pipeline en echec : voir la sortie de l etape en erreur.' }
    }
}
