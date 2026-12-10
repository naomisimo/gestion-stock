pipeline {
    agent any
    
    environment {
        DOCKER_IMAGE = 'naomisimo/gestion_stock'
        DOCKER_CREDENTIALS = credentials('docker-hub')
        KUBECONFIG_CREDENTIALS = credentials('k3s-kubeconfig')
    }
    
    stages {
        stage('1. Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/naomisimo/gestion-stock.git'
            }
        }
        
        stage('2. Build Maven') {
            steps {
                sh './mvnw clean package -DskipTests'
            }
        }
        
        stage('3. Docker Build') {
            steps {
                script {
                    docker.build("${DOCKER_IMAGE}:${BUILD_NUMBER}")
                }
            }
        }
        
        stage('4. Docker Push') {
            steps {
                script {
                    docker.withRegistry('https://index.docker.io/v1/', 'docker-hub') {
                        docker.image("${DOCKER_IMAGE}:${BUILD_NUMBER}").push()
                        docker.image("${DOCKER_IMAGE}:${BUILD_NUMBER}").push('latest')
                    }
                }
            }
        }
        
        stage('5. Deploy Kubernetes') {
            steps {
                sh '''
                    echo "$KUBECONFIG_CREDENTIALS" > /tmp/kubeconfig
                    export KUBECONFIG=/tmp/kubeconfig
                    kubectl set image deployment/gestion-stock-app gestion-stock=${DOCKER_IMAGE}:${BUILD_NUMBER}
                    kubectl rollout status deployment/gestion-stock-app
                '''
            }
        }
    }
    
    post {
        success {
            echo '✅ Pipeline réussie ! Nouvelle version déployée.'
        }
        failure {
            echo '❌ Pipeline échouée. Vérifiez les logs.'
        }
    }
}