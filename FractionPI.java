public class EstimatingPi {
    public static void main(String[] args) {
        Fraction MILU = new Fraction(355, 113);
        Fraction approx = new Fraction(356, 114);
        final double EPSILON = Math.abs(Math.PI - MILU.toDouble());
        while (Math.abs(Math.PI - approx.toDouble()) >= EPSILON) {
            if (Math.PI > approx.toDouble()) {
                approx.increaseNum();
            } else if (Math.PI < approx.toDouble()) {
                approx.increaseDenom();
            }
        }
        System.out.print(approx);
    }
}
}
