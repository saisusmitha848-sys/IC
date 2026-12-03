class Bill {
    public static void main(String[] args) {
        double price = 1000;
        String category = "Electronics";
        double discount = 0;

        switch (category) {
            case "Electronics":
                discount = 10;
                break;

            case "Clothing":
                discount = 20;
                break;

            case "Food":
                discount = 5;
                break;

            default:
                System.out.println("Invalid Category");
                return;
        }

        double finalBill = price - (price * discount / 100);

        System.out.println("Product Price = " + price);
        System.out.println("Discount = " + discount + "%");
        System.out.println("Final Bill = " + finalBill);
    }
}
