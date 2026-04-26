User Management System (Spring Boot)

* Project Description
This is a REST API project built using Spring Boot.
It allows users to register, view, update, and delete user details.

* Technologies Used
  
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Postman

  
* Features
  
- Register User (POST /register)
- Get All Users (GET /users)
- Get User by ID (GET /users/{id})
- Update User (PUT /users/{id})
- Delete User (DELETE /users/{id})


* How to Run
  
1. Clone the repository
2. Open in Eclipse
3. Configure MySQL in application.properties
4. Run as Spring Boot App
5. Test APIs using Postman


## Sample Output
{
  "id": 1,
  "name": "Ravi",
  "email": "www.java@gmail.com",
  "password": "1234"
}
