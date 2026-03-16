# Spring Boot - JPQL and Query Methods Module

## Project Name
`SpringBootProductSearchJPQL`

## Endpoints
- `GET /products/category/{category}` (derived query)
- `GET /products/filter?min=&max=` (derived query)
- `GET /products/sorted` (JPQL sort by price)
- `GET /products/expensive/{price}` (JPQL price > value)
- `GET /products/jpql/category/{category}` (JPQL category)

## Sample Postman checks
- `/products/category/Electronics`
- `/products/filter?min=1000&max=6000`
- `/products/sorted`
- `/products/expensive/5000`
- `/products/jpql/category/Fashion`

## Run
```bash
mvn spring-boot:run
```
