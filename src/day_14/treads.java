package Day14;

class Chef extends Thread {

    public void run() {
        System.out.println(Thread.currentThread().getName() + " : Making Noodles");
        System.out.println(Thread.currentThread().getName() + " : Preparing Fried Rice");
        System.out.println(Thread.currentThread().getName() + " : Food Ready");
    }
}

class Waiter extends Thread {

    public void run() {
        System.out.println(Thread.currentThread().getName() + " : Serving Table 1");
        System.out.println(Thread.currentThread().getName() + " : Serving Table 2");
        System.out.println(Thread.currentThread().getName() + " : Taking New Order");
    }
}

class Cashier extends Thread {

    public void run() {
        System.out.println(Thread.currentThread().getName() + " : Generating Bill for Table 1");
        System.out.println(Thread.currentThread().getName() + " : Collecting Payment");
        System.out.println(Thread.currentThread().getName() + " : Printing Receipt");
    }
}

class RestaurantManagement {

    public static void main(String[] args) {

        Chef chef = new Chef();
        Waiter waiter = new Waiter();
        Cashier cashier = new Cashier();

        chef.setName("Chef Thread");
        waiter.setName("Waiter Thread");
        cashier.setName("Cashier Thread");

        chef.start();
        waiter.start();
        cashier.start();
    }
}