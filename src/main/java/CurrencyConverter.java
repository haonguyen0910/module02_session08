public class CurrencyConverter {
    // biến static lưu tỷ giá
    private static double rate;

    // set tỷ giá
    public static void setRate(double r) {
        if (r <= 0) {
            System.out.println("Ty gia khong hop le!");
        } else {
            rate = r;
        }
    }

    // get tỷ giá (optional)
    public static double getRate() {
        return rate;
    }

    // chuyển VND -> USD
    public static double toUSD(int vnd) {
        return vnd / rate;
    }

    // format USD (làm tròn 2 chữ số)
    public static String formatUSD(double usd) {
        return String.format("%.2f USD", usd);
    }

    public static void main(String[] args) {

        // set tỷ giá (ví dụ 1 USD = 24,000 VND)
        CurrencyConverter.setRate(24000);

        int vnd = 480000;

        double usd = CurrencyConverter.toUSD(vnd);

        System.out.println("VND: " + vnd);
        System.out.println("USD: " + CurrencyConverter.formatUSD(usd));
    }
}
