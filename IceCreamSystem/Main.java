package IceCreamSystem;

public class Main {
    public static void main(String args[]){

        Customer customer1 = new Customer("Chocolate","Cone");
        System.out.println("CUSTOMER 1 : Cone");
        if(customer1.getIceCreamType()=="Cone"){
            ConeIcecream cone = new ConeIcecream("435",80);
            cone.orderIcecream(customer1.getFlavour());
            customer1.setOrderId(cone.getOrderId());
            customer1.setPrice(cone.getPrice());
        }

        Customer customer2 = new Customer("Vannila","Cup");
        System.out.println("CUSTOMER 2 : Cup");
        if(customer2.getIceCreamType()=="Cup"){
            CupIcecream cup = new CupIcecream();
            cup.setOrderId("345");
            cup.setPrice(60);
            cup.orderIcecream(customer2.getFlavour());
            customer2.setOrderId(cup.getOrderId());
            customer2.setPrice(cup.getPrice());
        }
    }
}