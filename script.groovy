/*def buildJar() {
    echo "building the application..."
    sh 'mvn package'
} 

def buildImage() {
    echo "building the docker image..."
    withCredentials([usernamePassword(credentialsId: 'docker-hub-repo', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh "docker build -t joeynovember/demo-app:jma-${BUILD_NUMBER} ."
        sh "echo $PASS | docker login -u $USER --password-stdin"
        sh "docker push joeynovember/demo-app:jma-${BUILD_NUMBER}"
    }
} */

def deployApp() {
    echo 'deploying the application...'
} 

return this
