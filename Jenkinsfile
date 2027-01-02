#!/user/bin/env groovy

@Library('jenkins-shared-library')
def gv
pipeline {
    agent any
    tools {
        jdk 'JDK25'
    }
    stages {
        stage('
         dev') {
            steps {
                checkout scm
                echo "Executing pipeline for branch $BRANCH_NAME"
            }
        }

        stage('Java Version') {
            steps {
                sh 'java -version'
                sh 'javac -version'
                sh 'mvn -version'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
        stage("init") {
            steps {
                script {
                    gv = load "script.groovy"
                }
            }
        }
        stage("build jar") {
            when{
              expression{
                BRANCH_NAME == "main"
              }
            }
            steps {
                script {
                    echo "building jar"
                    //gv.buildJar()
                    buildJar()
                }
            }
        }
        stage("build image") {
            when{
              expression{
                BRANCH_NAME == "main"
              }
            }
            steps {
                script {
                    echo "building image"
                   // gv.buildImage()
                   buildImage()
                }
            }
        }
        stage("deploy") {
            when{
              expression{
                BRANCH_NAME == "main"
              }
            }
            steps {
                script {
                    echo "deploying"
                    gv.deployApp()
                }
            }
        }
    }   
}
