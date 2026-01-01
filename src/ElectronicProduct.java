public class ElectronicProduct extends Product {

    public ElectronicProduct(String id, String name, double price, Supplier supplier) {
        super(id, name, price, supplier);
    }

    @Override
    public String getCategory() {
        return "Electronics";
    }
}
