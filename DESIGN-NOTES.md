(a) Modularity : I passed the ProductRepository.java through the constructor instead of directly using InMemoryProductRepository. This keeps the controller, service and repository layers seperate, withe ach layer depending on an interface and not a specific implementation

(b) Testability : Since ProductService receives the repository through its constructor, we can easily pass a mock repository when testing it using new ProductService(mockRepository).

(c) The swap test : If we wanted to switch to a database, we would only need to create a new class that implements the four methods in ProductRepository (). We could then replace InMemoryProductRepository without having to make any changes to ProductService.java or ProductController.java.