public class Main {
    public static void main(String[] args){
        Product[] products=new Product[5];
        products[0]=new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Gadgets");
        products[0].setPrice(320000);

        products[1]= new Product("Desk lamp","lighting",15000);

        products[2]=new Product();
        products[2].setName("Tablet");
        products[2].setCategory("Gadgets");
        products[2].setPrice(250000);

        products[3]=new Product("Ring","Accessories",17000);

        products[4]=new Product("Mug","Kitchenware",2500);

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }

    }
}