 - ProductServiceTest tests all four service methods through a mocked repository , DigitalProductTest tests the price rule and the discount boundaries,these are the places a bug could occur

- ProductRepository is mocked with Mockito in ProductServiceTest so the tests run in milliseconds without Spring, and a red test means the service logic is wrong rather than the storage

- The coverage report showed ProductService at XX%, InMemoryProductRepository only became covered after writing  InMemoryProductRepositoryTest, and findByName, getAllSummaries and the controller are still untested.