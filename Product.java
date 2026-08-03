public class Product {

    private String articleNumber;
    private String productName;
    private String barcode;
    private double salesPrice;
    private int minimumStock;
    private int currentStock;

    public Product(
            String articleNumber,
            String productName,
            String barcode,
            double salesPrice,
            int minimumStock,
            int currentStock
    ) {
        this.articleNumber = articleNumber;
        this.productName = productName;
        this.barcode = barcode;
        this.salesPrice = salesPrice;
        this.minimumStock = minimumStock;
        this.currentStock = currentStock;
    }

    public String getArticleNumber() {
        return articleNumber;
    }

    public String getProductName() {
        return productName;
    }

    public String getBarcode() {
        return barcode;
    }

    public double getSalesPrice() {
        return salesPrice;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public boolean isBelowMinimumStock() {
        return currentStock < minimumStock;
    }

    @Override
    public String toString() {
        return "Artikelnummer: " + articleNumber
                + "\nProdukt: " + productName
                + "\nBarcode: " + barcode
                + "\nVerkaufspreis: " + salesPrice + " Euro"
                + "\nAktueller Bestand: " + currentStock
                + "\nMindestbestand: " + minimumStock;
    }
}
