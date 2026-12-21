pipeline {
    agent any
    options { timestamps() }

    stages {
        stage('Compile') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mkdir -p build/classes && find src/main/java src/test/java -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d build/classes'
                    } else {
                        bat 'if not exist build\\classes mkdir build\\classes && javac -encoding UTF-8 -d build/classes src\\main\\java\\app\\GreetingService.java src\\main\\java\\app\\GreetingApp.java src\\main\\java\\app\\VulnerablePatterns.java src\\main\\java\\app\\DuplicatedCodeExamples.java src\\test\\java\\app\\GreetingServiceTest.java'
                    }
                }
            }
        }
        stage('Unit checks') {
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
        stage('SonarQube SAST') {
            steps {
                script {
                    def scannerHome = tool 'SonarScanner'
                    withSonarQubeEnv('SonarQubeLocal') {
                        if (isUnix()) {
                            sh "${scannerHome}/bin/sonar-scanner"
                        } else {
                            withEnv(["PATH+SONAR=${scannerHome}/bin"]) {
                                bat 'sonar-scanner.bat'
                            }
                        }
                    }
                }
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'build/classes/**/*.class', allowEmptyArchive: true
        }
        success {
            echo 'Compilation, checks, and SonarQube scan completed.'
        }
        failure {
            echo 'Pipeline failed. Review the stage output and SonarQube configuration.'
        }
    }
}
