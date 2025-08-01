public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int m = 70;
        double h = 1.86d;
        int bmi = service.calculate(m, h);
        System.out.println(bmi);
    }
}