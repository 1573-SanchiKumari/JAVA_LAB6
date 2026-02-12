//Q4.
class Bank {
    double principal = 10000;
    static double rate = 5.0;
    static class InterestCalculator {
        public static double calculateSimpleInterest(double p, double r, double t) {
            return (p * r * t) / 100;
        }
        public void showAccess() {

            System.out.println("Rate of Interest: " + rate);
        }
    }
    public static void main(String[] args) {
        double si = Bank.InterestCalculator
                .calculateSimpleInterest(10000, 5, 2);
        System.out.println("Simple Interest: " + si);
        Bank.InterestCalculator ic = new Bank.InterestCalculator();
        ic.showAccess();
    }
}
