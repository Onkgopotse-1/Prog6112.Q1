/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsalesreport;

/**
 *
 * @author onkgopotsehume
 */

       // ProductSalesReport.java
/**
 * Main application class that generates the product sales report
 * This program displays sales data for 2 years for 3 quarters
 */
public class ProductSalesReport {
    
    public static void main(String[] args) {
        // Create 2D array to store product sales data
        // Rows represent years, columns represent quarters
        int[][] productSales = {
            {300, 150, 700}, // Year 1: Q1, Q2, Q3
            {250, 200, 600}  // Year 2: Q1, Q2, Q3
        };
        
        // Create ProductSales object to perform calculations
        ProductSales calculator = new ProductSales();
        
        // Generate and display the sales report
        displaySalesReport(productSales, calculator);
    }
    
    /**
     * Displays the complete product sales report
     * @param salesData 2D array with sales information
     * @param calc ProductSales object for calculations
     */
    public static void displaySalesReport(int[][] salesData, ProductSales calc) {
        // Display report header
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("---");
        
        // Display the sales data table
        displaySalesTable(salesData);
        
        // Calculate and display summary statistics
        displaySummaryStatistics(salesData, calc);
    }
    
    /**
     * Displays the sales data in a table format
     * @param salesData 2D array with sales information
     */
    public static void displaySalesTable(int[][] salesData) {
        // Display table header
        System.out.println("\nSales Data Table:");
        System.out.println("|          | QUARTER 1 | QUARTER 2 | QUARTER 3 |");
        System.out.println("|----------|-----------|-----------|-----------|");
        
        // Display sales data for each year
        for (int year = 0; year < salesData.length; year++) {
            System.out.printf("| YEAR %d   |", year + 1);
            
            // Display each quarter's sales for this year
            for (int quarter = 0; quarter < salesData[year].length; quarter++) {
                System.out.printf(" %-9d |", salesData[year][quarter]);
            }
            System.out.println();
        }
        System.out.println(); // Add empty line for spacing
    }
    
    /**
     * Displays the summary statistics (total, average, max, min)
     * @param salesData 2D array with sales information
     * @param calc ProductSales object for calculations
     */
    public static void displaySummaryStatistics(int[][] salesData, ProductSales calc) {
        // Calculate statistics using the ProductSales class
        int total = calc.TotalSales(salesData);
        double average = calc.AverageSales(salesData);
        int max = calc.MaxSale(salesData);
        int min = calc.MinSale(salesData);
        
        // Display the summary statistics
        System.out.println("Summary Statistics:");
        System.out.println("Total sales: " + total);
        System.out.println("Average sales: " + (int) average); // Display as integer
        System.out.println("Maximum sale: " + max);
        System.out.println("Minimum sale: " + min);
    }
}
    
    

