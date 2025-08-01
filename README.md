# Articles Management

### Task
````
You are a member of a new startup that is developing a cutting edge software that will take out any competition in no time.
It is a new iteration of an exciting software engineering life. The product manager has assigned you a few new tasks. You cannot wait to start!

You are required to create a secured restful API to create and list articles
- To create an article the user should provide a title, author, the content and date for publishing.
- All of the fields are mandatory and the title should not exceed 100 characters. The publishing date should bind to ISO 8601 format.
- Article results should be paginated.

Additionally, you are required to develop an endpoint for statistics that would be accessible only by admins.
- The endpoint should return top-3 authors by amount of their articles for last 50 days, response should contain each author articles amount for last 50 days.

Please also write tests to verify that your code works.
````

### Properties
- DB: 
  - app - H2;
  - test - H2;
- OpenAPI: 
  - [Swagger UI](http://localhost:8080/swagger-ui/index.html#/);

### Getting Started

#### Application (Local Run)

1. Open the terminal and execute:
`mvn clean package`
This will build and test the project.

2. Run the application by executing **ArticlesManagementApplication** from your IDE or from the generated JAR.

#### Docker

1. Build the Docker image:
`docker build -t articles-app .`

2. Run the Docker container:
`docker run -p 8080:8080 --rm articles-app`

### Default users
- User:
````
  {
    "username": "user",
    "password": "securePassword123"
  }
````
- Admin:
````
  {
    "username": "admin",
    "password": "securePassword123"
  }
````

### Test coverage

![img.png](testCoverage.png)
