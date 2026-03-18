Product Search Module

This is a standalone Spring Boot project demonstrating product search using Spring Data JPA.

Endpoints:
- GET /products/category/{category}
- GET /products/filter?min={min}&max={max}
- GET /products/sorted
- GET /products/expensive/{price}

How to run:

1. Build:

```cmd
cd product-search-module
mvn -DskipTests package
```

2. Run:

```cmd
mvn spring-boot:run
```

App runs on port 8081. Use Postman or curl to test endpoints.

Example curl:

```cmd
curl http://localhost:8081/products/sorted
curl "http://localhost:8081/products/filter?min=50&max=200"
curl http://localhost:8081/products/category/Books
curl http://localhost:8081/products/expensive/300
```

Push to GitHub:

```cmd
git init
git add .
git commit -m "Add product search module"
# create repo on GitHub, then:
# git remote add origin https://github.com/<you>/<repo>.git
# git push -u origin main
```
