def call(envName) {

    sh """
    kubectl apply \
    -f deployment.yaml \
    -n ${envName}
    """
}