# Day 33 – Mock a Repository in a Service Test

## Objective
Implemented unit tests for the service layer by mocking the repository dependency with Mockito. This allowed the service logic to be tested without connecting to a real database.

## Files Created
- `Product.java` – represents a product with an ID, name, and price.
- `ProductRepository.java` – declares methods to find and save products.
- `ProductService.java` – contains the business logic for retrieving and adding products.
- `ProductServiceTest.java` – contains JUnit 5 and Mockito unit tests.
- `output/TestExecution.txt` – records the test scenarios covered.

## Concepts Implemented

### 1. Repository Mocking
A mock is a fake object created for testing. The mocked repository returns values configured in the test instead of accessing a real database.

### 2. @Mock
The `@Mock` annotation creates a mock object for `ProductRepository`.

### 3. @InjectMocks
The `@InjectMocks` annotation creates the `ProductService` object and injects the mocked repository into it.

### 4. @ExtendWith(MockitoExtension.class)
This enables Mockito support in JUnit 5 tests.

### 5. when(...).thenReturn(...)
This configures the mock repository response. For example, the test can make `findById(1L)` return a product wrapped in `Optional`.

### 6. verify(...)
This checks whether the service called the repository method with the expected argument.

## Test Cases Implemented
1. Retrieved a product successfully when the repository returned a product.
2. Checked that an exception was thrown when the product was not found.
3. Checked that the service saved a product using the repository.

## Dependencies
The Maven project requires JUnit 5 and Mockito test dependencies:

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.2</version>
    <scope>test</scope>
</dependency>

<dependency>
    <groupId>org.mockito</groupId>
    <artifactId>mockito-junit-jupiter</artifactId>
    <version>5.12.0</version>
    <scope>test</scope>
</dependency>
```

## Conclusion
Implemented service-layer unit testing with a mocked repository. The tests cover successful retrieval, product-not-found handling, and saving a product without requiring a database connection.
