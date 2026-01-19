# Setup

this doc talks about the initial steps taken for setup and the decisions taken

## Idea
the idea is to set up a good working base for development by creating the boilerplate code
and streamlining the project structure along with guides on how to set up the infrastructure needed for development


### Done
- created folder structure to group appropriate files
- created docker compose file to spin up postgres and kafka
- created application.yml for configurations

### Not Done

#### create multiple maven modules
  when starting a project it may look good to divide up all independent models into submodules of their own.
  
  But this is a pitfall at this stage, reason is we cannot accurately separate the concerns at this stage.
  
  For example, should Models be its own separate module ? this might be a good idea if there are dependencies between payment and orders
  since we will not know this ahead of time we should wait for a couple of development cycles

#### create beans for kafka templates or postgres
  Kafka development has not started yet, we just wanted to test kafka connection at this stage. Creating beans for configuration is not necessary.

#### added security configuration in kafka / postgres
  Same situation as above, we definitely need to add security in kafka and postgres but that can be our second to last step before production deployment.

#### Testing, linting and CI/CD
  While testing is a very important part of any application we have chosen not to move with Test Driven Development.
  Unit tests need to be included in each PR 
  Once demos are given to stakeholders integration tests can be written.
  Including tests right now will make them very brittle as the codebase will evolve a lot, so best to wait until the modules are separated
  
  Linting while appearing to increase code quality drastically decreases productivity.
  Linting and formatting rules is a discussion that has to be taken by the developers to suit their needs.

  


 