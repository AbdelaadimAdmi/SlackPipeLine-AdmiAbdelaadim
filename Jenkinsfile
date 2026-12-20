pipeline {
    agent any
    options { timestamps() }

    stages {
        stage('Compilation') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mkdir -p build/classes && find src/main/java src/test/java -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d build/classes'
                    } else {
                        bat 'if not exist build\\classes mkdir build\\classes && javac -encoding UTF-8 -d build/classes src\\main\\java\\app\\GreetingService.java src\\main\\java\\app\\GreetingApp.java src\\test\\java\\app\\GreetingServiceTest.java'
                    }
                }
            }
        }
        stage('Tests') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -cp build/classes app.GreetingServiceTest'
                    } else {
                        bat 'java -cp build/classes app.GreetingServiceTest'
                    }
                }
            }
        }
        stage('Demo') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -cp build/classes app.GreetingApp Jenkins'
                    } else {
                        bat 'java -cp build/classes app.GreetingApp Jenkins'
                    }
                }
            }
        }
    }
    post {
        always {
            script {
                slackSend(
                    channel: '#new-channel',
                    tokenCredentialId: 'slack-bot-tp',
                    botUser: true,
                    color: currentBuild.currentResult == 'SUCCESS' ? 'good' : 'danger',
                    message: "${env.JOB_NAME} #${env.BUILD_NUMBER} : ${currentBuild.currentResult} - ${env.BUILD_URL}"
                )
            }
        }
    }
}

