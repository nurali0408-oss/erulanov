public class FoodProduct extends Product {

    public FoodProduct(String id, String name, double price, Supplier supplier) {
        super(id, name, price, supplier);
    }

    @Override
    public String getCategory() {
        return "Food";
    }
}
