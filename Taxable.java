public interface Taxable {
    // ثوابت الواجهة تكون دائماً public static final
    double TAX_RATE = 0.15;

    double calculateTax();
}
