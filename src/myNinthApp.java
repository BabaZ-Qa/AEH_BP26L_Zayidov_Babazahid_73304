public class myNinthApp{


    private int warehouseNumber;
    private int availableSpace;
    private String ownerName;
    private String email;
    private String phoneNumber;


    public myNinthApp(int warehouseNumber, int availableSpace,
                     String ownerName, String email, String phoneNumber) {

        this.warehouseNumber = warehouseNumber;
        this.availableSpace = availableSpace;
        this.ownerName = ownerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }


    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public int getAvailableSpace() {
        return availableSpace;
    }

    public void setAvailableSpace(int availableSpace) {
        this.availableSpace = availableSpace;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public void addGoods(int amount) {

        if (amount <= availableSpace) {
            availableSpace -= amount;

            System.out.println("Added " + amount + " units of goods.");
            System.out.println("Remaining warehouse space: "
                    + availableSpace + " units.");
        } else {
            System.out.println("Not enough space in the warehouse.");
            System.out.println("Remaining warehouse space: "
                    + availableSpace + " units.");
        }
    }


    public void removeGoods(int amount) {

        int occupiedSpace = 5000 - availableSpace;

        if (amount <= occupiedSpace) {
            availableSpace += amount;

            System.out.println("Removed " + amount + " units of goods.");
            System.out.println("Remaining warehouse space: "
                    + availableSpace + " units.");
        } else {
            System.out.println("Cannot remove more goods than available.");
        }
    }


    public void checkOccupancy() {

        int occupiedSpace = 5000 - availableSpace;

        System.out.println("Occupied warehouse space: "
                + occupiedSpace + " units.");
        System.out.println("Available warehouse space: "
                + availableSpace + " units.");
    }


    public void updateContact(String newEmail, String newPhoneNumber) {

        email = newEmail;
        phoneNumber = newPhoneNumber;

        System.out.println("Owner's contact details updated.");
        System.out.println("New email: " + email);
        System.out.println("New phone number: " + phoneNumber);
    }


    public static void main(String[] args) {

        myNinthApp warehouse = new myNinthApp(
                1,
                5000,
                "Zahid Zahidli",
                "JosephHill@gmail.com",
                "+48 555 114 226"
        );

        warehouse.addGoods(3000);

        warehouse.removeGoods(1000);

        warehouse.addGoods(2500);

        warehouse.checkOccupancy();

        warehouse.updateContact(
                "ArthurPaulie@gmail.com",
                "+48 123 456 789"
        );

        warehouse.addGoods(1000);
    }
}