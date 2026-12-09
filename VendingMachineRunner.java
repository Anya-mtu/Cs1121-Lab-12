public class VendingMachineRunner {

    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine(10);
        vendingMachine.restock(2, 3, 4);

        Dollar dollar1 = new Dollar();
        Dollar dollar2 = new Dollar();
        Dollar dollar3 = new Dollar();
        Dollar dollar4 = new Dollar();
        Dollar dollar5 = new Dollar();

        DrPepper firstDrink = vendingMachine.buyDrPepper(new Dollar());
        
        DrPepper secondDrink = vendingMachine.buyDrPepper(dollar1);
        DrPepper thirdDrink = vendingMachine.buyDrPepper(dollar2);
        DrPepper fourthDrink = vendingMachine.buyDrPepper(dollar3);

        Coke fifthDrink = vendingMachine.buyCoke(dollar3);
        Coke sixthDrink = vendingMachine.buyCoke(dollar3);
        Coke seventhDrink = vendingMachine.buyCoke(dollar4);

        System.out.println(firstDrink);
        System.out.println(secondDrink);
        System.out.println(thirdDrink);
        System.out.println(fourthDrink);
        System.out.println(fifthDrink);
        System.out.println(sixthDrink);
        System.out.println(seventhDrink);

        vendingMachine.restock(20, 20,20);
        
        System.out.println(vendingMachine);
    }
}
