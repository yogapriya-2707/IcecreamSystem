package IceCreamSystem;

public class CupIcecream extends Icecream{
    private String orderId;
    private int price;

    public CupIcecream(String orderId,int price){
        this.orderId = orderId;
        this.price = price;
    }
    public CupIcecream(){
    }

}