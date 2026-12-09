public class VendingMachine {

    private int cokeCans = 0; //starting amount of cans
    private int drPepperCans = 0;
    private int cokeZeroCans = 0;
    private int capacity = 0;
    private int dollarsTaken = 0;

    public VendingMachine(int capacity) {
        this.capacity = capacity;
    }
    
    public void restock(int cokeCans, int drPepperCans, int cokeZeroCans) {
        if (this.cokeCans + this.drPepperCans + this.cokeZeroCans +
                cokeCans + drPepperCans + cokeZeroCans > capacity) {
            System.out.println("Restock failed! Too many cans!");
            return;
        }
        this.cokeCans += cokeCans;
        this.drPepperCans += drPepperCans;
        this.cokeZeroCans += cokeZeroCans;
    }

    private boolean dollarIsUsed(Dollar dollar) {
        if (dollar.shredded()) {
            System.out.println("That dollar's already used!");
            return true;
        }
        return false;
    }

    public DrPepper buyDrPepper(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (drPepperCans <= 0) {
            System.out.println("There are no Dr Pepper cans remaining!");
            return null;
        }

        dollar.shred();
        drPepperCans -= 1;
        dollarsTaken += 1;
        return new DrPepper();
    }

    public Coke buyCoke(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (cokeCans <= 0) {
            System.out.println("There are no cans of Coke remaining!");
            return null;
        }
         dollar.shred();
        cokeCans -= 1;
        dollarsTaken += 1;
        return new Coke();
    }

    @Override
    public String toString() {
        return String.format(
            "VendingMachine with %d cans of Dr. Pepper, " +
            "%d cans of Coca-Cola, and a capacity of %d.\n" +
            "It has shredded %d dollars.",
                drPepperCans, cokeCans, capacity, dollarsTaken);
    }
}
