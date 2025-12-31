package IceCreamSystem;

public abstract class Icecream{
    String orderId;
    int price;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    public void orderIcecream(String flavour){
        int price;
        System.out.println("Icecream served.");
        System.out.println("Flavour:");
        System.out.println(flavour);
    }
}