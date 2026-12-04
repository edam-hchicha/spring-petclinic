pipeline {
    agent any

    environment {
        MAVEN_OPTS = "-Xmx512m -Xms256m"
    }

    stages {
        stage('Build & Test (JaCoCo)') {
            steps {
                sh 'chmod +x mvnw && ./mvnw clean test -Dtest=OwnerCustomTest jacoco:report -Dspring-javaformat.skip=true'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh './mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dspring-javaformat.skip=true -Dsonar.projectKey=spring-petclinic -Dsonar.projectName=spring-petclinic -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml'
                }
            }
        }

        stage('Package JAR') {
            steps {
                sh './mvnw package -DskipTests -Dspring-javaformat.skip=true'
            }
        }

        stage('Docker Build & Push') {
            steps {
                script {
                    sh "docker build -t edamhchicha/spring-petclinic:${BUILD_NUMBER} ."

                    withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                        sh 'docker logout || true'
                        sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                        sh "docker push edamhchicha/spring-petclinic:${BUILD_NUMBER}"
                    }
                }
            }
        }
    }
}
