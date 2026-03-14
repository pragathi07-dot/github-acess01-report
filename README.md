# GitHub Access Report Service

## Description
This Spring Boot application connects to GitHub and retrieves repository
information for an organization and exposes it through a REST API.

## Technologies Used
- Java
- Spring Boot
- GitHub API

## How to Run
1. Clone the repository
2. Open the project in Eclipse
3. Run GithubReportApplication.java

## Configuration
Edit application.properties

server.port=8090
github.org=spring-projects
github.token=YOUR_TOKEN

## API Endpoint
GET http://localhost:8090/api/access-report

## Example Output
{
  "repositories": [
    "spring-framework",
    "spring-boot"
  ]
}