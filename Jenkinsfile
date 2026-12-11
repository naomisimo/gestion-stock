pipeline {
    agent any
    environment {
        IMAGE = "naomisimo/gestion_stock"
     KUBECONFIG = "/var/lib/jenkins/.kube/config"
    }
    stages {
        stage('Build Maven') {
            steps { sh 'chmod +x mvnw && ./mvnw clean package -DskipTests' }
        }
        stage('Docker Build') {
            steps { sh 'docker build -t $IMAGE:$BUILD_NUMBER .' }
        }
        stage('Docker Push') {
            steps { sh 'docker push $IMAGE:$BUILD_NUMBER' }
        }
        stage('Deploy Kubernetes') {
            steps {
                sh 'kubectl set image deployment/gestion-stock-app "*=$IMAGE:$BUILD_NUMBER"'
                sh 'kubectl rollout status deployment/gestion-stock-app --timeout=180s'
            }
        }
    }
}
