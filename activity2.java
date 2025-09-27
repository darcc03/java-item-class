public class Item {
    private String item_name;
    private double price;
    private int sold;
    private int stock;
    
    public Item(String item_name, double price, int stock) {
        this.item_name = item_name;
        this.price = price;
        this.stock = stock;
        this.sold = 0;
    }
    
    public void logDetails() {
        System.out.println("Item Name: " + item_name);
        System.out.println("Price: ₱" + price);
        System.out.println("Stock: " + stock);
        System.out.println("Sold: " + sold);
        System.out.println("------------------------");
    }
    
    public void buy() {
        if (stock > 0) {
            stock--;
            sold++;
            System.out.println(item_name + " purchased successfully!");
        } else {
            System.out.println("Cannot buy " + item_name + " - Out of stock!");
        }
    }
    
    public void returnItem() {
        if (sold > 0) {
            stock++;
            sold--;
            System.out.println(item_name + " returned successfully!");
        } else {
            System.out.println("Cannot return " + item_name + " - No items sold to return!");
        }
    }
    
    public String getItem_name() { return item_name; }
    public void setItem_name(String item_name) { this.item_name = item_name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getSold() { return sold; }
    public void setSold(int sold) { this.sold = sold; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public static void main(String[] args) {
        System.out.println("=== Scenario 1 ===");
        Item item1 = new Item("Laptop", 25000, 3);
        item1.buy();
        item1.buy();
        item1.buy();
        item1.returnItem();
        item1.logDetails();
        
        System.out.println("=== Scenario 2 ===");
        Item item2 = new Item("Mouse", 1200, 3);
        item2.buy();
        item2.buy();
        item2.returnItem();
        item2.returnItem();
        item2.logDetails();
        
        System.out.println("=== Scenario 3 ===");
        Item item3 = new Item("Keyboard", 950.00, 5);
        item3.returnItem();
        item3.returnItem();
        item3.returnItem();
        item3.logDetails();
        
        System.out.println("=== Scenario 4 ===");
        Item item4 = new Item("Headphones", 500.00, 1);
        item4.buy();
        item4.buy();
        item4.logDetails();
    }
}