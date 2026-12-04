pipeline {
    agent any

    stages {
        stage('Build Maven') {
            steps {
                sh 'chmod +x mvnw && ./mvnw clean package -DskipTests'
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
