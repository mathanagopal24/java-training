

class Chefs extends Thread {

    public void run() {
        System.out.println(Thread.currentThread().getName() + " : Making Noodles");
        System.out.println(Thread.currentThread().getName() + " : Preparing Fried Rice");
        System.out.println(Thread.currentThread().getName() + " : Food Ready");
    }
}



class RestaurantManagements {

    public static void main(String[] args) {

        Chefs Chefs = new Chefs();
        Chefs.setName("Chefs Thread");
        Chefs.setName("naveen" );
        
    }
}