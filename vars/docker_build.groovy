def call(String imageName , String tag , String DockerHubUser){
  sh "docker build -t ${DockerHubUser}/${imageName}:${tag} ."
}
