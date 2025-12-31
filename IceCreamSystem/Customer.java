package IceCreamSystem;

public class Customer extends Icecream  {
    private String flavour;
    private String iceCreamType;

    public Customer(String flavour,String iceCreamType){
        this.flavour = flavour;
        this.iceCreamType = iceCreamType;
    }
    public Customer(){
    }
    public String getFlavour() {
        return flavour;
    }

    public void setFlavour(String flavour) {
        this.flavour = flavour;
    }

    public String getIceCreamType() {
        return iceCreamType;
    }

    public void setIceCreamType(String iceCreamType) {
        this.iceCreamType = iceCreamType;
    }

}