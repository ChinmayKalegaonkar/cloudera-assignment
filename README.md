# Assignment

## Objective

Design and implement a backend system using Java and Spring Boot that manages products, orders, and payments.
This assignment is intended to evaluate system design, code quality, clean coding practices. 


## Setup

This project uses Springboot with Postgres and kafka

### project setup
simply clone the repo and install using
```
mvn clean install
```

### infrastructure setup
to start other infra required to run the project run the local dockerfile

```declarative
docker compose -f local-infra.yml up
```

### database seeding
once the local infrastructure is up we can seed our database
- using pgadmin create a new connection to localhost:5432 using postgres and password
- create a new db called assignment
- start the application - this will create the required tables
- use this script to insert dummy data
```
  INSERT INTO public.product(
	id, deleted_at, name, price)
	VALUES (gen_random_uuid(), null, 'product1', 100);
  ```
- there is an EventListener in the Application file, if it prints out "product1" your database connection is successful

### kafka 
the infra docker compose should automatically start kafka, you can use the kafka UI at localhost:8010



