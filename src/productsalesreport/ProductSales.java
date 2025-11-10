/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productsalesreport;

/**
 *
 * @author onkgopotsehume
 */

    // ProductSales.java
/**
 * This class handles product sales calculations including total, average,
 * maximum and minimum sales for a 2 year period
 */
public class ProductSales implements IProduct {
    
    /**
     * Calculates the total sales from all quarters and years
     * @param productSales 2D array containing sales data
     * @return total sum of all sales
     */
    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;
        
        // Loop through each year
        for (int year = 0; year < productSales.length; year++) {
            // Loop through each quarter in the year
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                total += productSales[year][quarter];
            }
        }
        
        return total;
    }
    
    /**
     * Calculates the average sales across all quarters and years
     * @param productSales 2D array containing sales data
     * @return average sales value
     */
    @Override
    public double AverageSales(int[][] productSales) {
        int totalSales = TotalSales(productSales);
        int totalEntries = 0;
        
        // Count total number of sales entries
        for (int year = 0; year < productSales.length; year++) {
            totalEntries += productSales[year].length;
        }
        
        // Calculate average
        double average = (double) totalSales / totalEntries;
        return Math.round(average); // Round to nearest whole number
    }
    
    /**
     * Finds the maximum sales value from all data
     * @param productSales 2D array containing sales data
     * @return highest sales value
     */
    @Override
    public int MaxSale(int[][] productSales) {
        int maxSale = productSales[0][0]; // Start with first value
        
        // Loop through all sales to find maximum
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                if (productSales[year][quarter] > maxSale) {
                    maxSale = productSales[year][quarter];
                }
            }
        }
        
        return maxSale;
    }
    
    /**
     * Finds the minimum sales value from all data
     * @param productSales 2D array containing sales data
     * @return lowest sales value
     */
    //@Override
    public int MinSale(int[][] productSales) {
        int minSale = productSales[0][0]; // Start with first value
        
        // Loop through all sales to find minimum
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                if (productSales[year][quarter] < minSale) {
                    minSale = productSales[year][quarter];
                }
            }
        }
        
        return minSale;
    }
}

