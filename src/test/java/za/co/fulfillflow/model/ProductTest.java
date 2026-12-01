package za.co.fulfillflow.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTest {

    @Test
    void shouldCreateProductAndRetrieveItsName(){
        Product product = new Product("Laptop", 15000.00, 10);
        String productName = products.getName();
        assertEquals("Laptop", productName);
    }
}
