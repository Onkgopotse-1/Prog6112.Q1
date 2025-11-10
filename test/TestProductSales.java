/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import productsalesreport.ProductSales;

/**
 *
 * @author onkgopotsehume
 */
public class TestProductSales {
    
    public TestProductSales() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
// Test data - same as in main application
    private int[][] testSalesData = {
        {300, 150, 700}, // Year 1
        {250, 200, 600}  // Year 2
    };
    
    // Create ProductSales object for testing
    private ProductSales productSales = new ProductSales();
    
    /**
     * Test that total sales calculation is correct
     * Expected: 300+150+700+250+200+600 = 2200
     */
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        // Arrange
        int expectedTotal = 2200;
         // Act
        int actualTotal = productSales.TotalSales(testSalesData);
        
        // Assert
        assertEquals("Total sales should be 2200", expectedTotal, actualTotal);
    }
    
    /**
     * Test that average sales calculation is correct
     * Expected: 2200 / 6 = 366.66 → rounded to 367
     */
    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        // Arrange
        double expectedAverage = 367; // Rounded from 366.66
        
        // Act
        double actualAverage = productSales.AverageSales(testSalesData);
        
        // Assert
        assertEquals("Average sales should be approximately 367", 
                     expectedAverage, actualAverage, 0.1);
    }/**
     * Additional test for maximum sales
     */
    @Test
    public void MaxSale_ReturnsMaximumSales() {
        // Arrange
        int expectedMax = 700;
        
        // Act
        int actualMax = productSales.MaxSale(testSalesData);
        
        // Assert
        assertEquals("Maximum sale should be 700", expectedMax, actualMax);
    }
    
    /**
     * Additional test for minimum sales
     */
    @Test
    public void MinSale_ReturnsMinimumSales() {
        // Arrange
        int expectedMin = 150;
        // Act
        int actualMin = productSales.MinSale(testSalesData);
        
        // Assert
        assertEquals("Minimum sale should be 150", expectedMin, actualMin);

    
}

    private void assertEquals(String total_sales_should_be_2200, int expectedTotal, int actualTotal) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(String average_sales_should_be_approximately_367, double expectedAverage, double actualAverage, double d) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
