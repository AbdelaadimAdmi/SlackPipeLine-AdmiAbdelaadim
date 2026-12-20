pipeline {
    agent any

    stages {
        stage('Compilation') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mkdir -p build/classes && javac -encoding UTF-8 -d build/classes src/main/java/Greeting.java src/test/java/GreetingTest.java'
                    } else {
                        powershell 'New-Item -ItemType Directory -Force build/classes | Out-Null; javac -encoding UTF-8 -d build/classes src/main/java/Greeting.java src/test/java/GreetingTest.java; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }'
                    }
                }
            }
        }
        stage('Tests') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -cp build/classes GreetingTest'
                    } else {
                        powershell 'java -cp build/classes GreetingTest; exit $LASTEXITCODE'
                    }
                }
            }
        }
    }
    post {
        always {
            script {
                slackSend(
                    channel: '#jenkins-test',
                    teamDomain: 'salah',
                    tokenCredentialId: 'slack-bot-token',
                    botUser: true,
                    color: currentBuild.currentResult == 'SUCCESS' ? 'good' : 'danger',
                    message: "${env.JOB_NAME} #${env.BUILD_NUMBER} : ${currentBuild.currentResult} - ${env.BUILD_URL}"
                )
            }
        }
    }
}
