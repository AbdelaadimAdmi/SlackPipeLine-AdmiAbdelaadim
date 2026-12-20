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
                        powershell '''
                            $ErrorActionPreference = 'Stop'
                            New-Item -ItemType Directory -Force build/classes | Out-Null
                            $sources = @(Get-ChildItem src/main/java,src/test/java -Filter '*.java' -Recurse | ForEach-Object { $_.FullName })
                            & javac -encoding UTF-8 -d build/classes $sources
                            if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
                        '''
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
                        powershell 'java -cp build/classes app.GreetingServiceTest; exit $LASTEXITCODE'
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
                        powershell 'java -cp build/classes app.GreetingApp Jenkins'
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
                    tokenCredentialId: 'slack-bot-tp',
                    botUser: true,
                    color: currentBuild.currentResult == 'SUCCESS' ? 'good' : 'danger',
                    message: "${env.JOB_NAME} #${env.BUILD_NUMBER} : ${currentBuild.currentResult} - ${env.BUILD_URL}"
                )
            }
        }
    }
}

