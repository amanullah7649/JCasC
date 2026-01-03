multibranchPipelineJob('backend-gateway-multibranch') {

  branchSources {
    git {
      id('backend-gateway')
      remote('https://github.com/Learn-2-Grow/backend-gateway-service.git')
      credentialsId('github-token')
    }
  }

  orphanedItemStrategy {
    discardOldItems {
      numToKeep(10)
    }
  }

  triggers {
    periodic(1)
  }
}
