def call() {
  stage('Building App'){
  sh 'npm run build'
  }
}
