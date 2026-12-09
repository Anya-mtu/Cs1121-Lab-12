/**
 * CashRegister models a Cash Register.
 *
 * @author Anya Swafford <amswaffo@mtu.edu>
 */
public class CashRegister {

    private double money = 0; //sets money to 0

    /**
     * Instantiates a CashRegister object with an amount of money in it.
     *
     * @param money the amount of money in the register
     */
    public CashRegister(double money) {
        this.money = money;
    }

    /**
     * Adds money to the CashRegister from a purchase.
     *
     * @param money the amount of money from the purchase
     */
    public void purchase(double money) {  //won't accept a purchase if no money is added
        if (money < 0) {
            System.out.println(
                "You can't buy something for a negative amount!");
            return;
        }
        this.money += money;  //how much money is currently in register
    }

    /**
     * Removes money from the CashRegister from a refund.
     *
     * @param money the amount of money for the refund.
     */
    public void refund(double money) {  //cannot refund more than how much money is currently in register
        if (this.money - money < 0) {
            System.out.println(
                "You can't refund more than is in the register!");
            return;
        }
        if (money < 0) {
            System.out.println(
                "You can't refund a negative amount!");
            return;
        }
        this.money -= money*1.1;
    }

    public static void main(String[] args) {
        CashRegister register = new CashRegister(10); //this tells how much should be refunded

        register.money = 100;
        
        System.out.println(register);

        register.purchase(19.99);

        register.refund(6.30);

        register.refund(1000);

        register.purchase(-10);
    }
}
