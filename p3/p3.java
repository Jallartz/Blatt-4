public class p3 {
    public static void main(String[] args) {

        boolean[] values = {true, false};

        System.out.println("x\t y\t !(x!=y && x==y)\t x || true\t x && false\t (x&&!y)||(!x)");

        for (boolean x : values) {
            for (boolean y : values) {

                boolean exprA = !(x != y && x == y);
                boolean exprB = x || true;
                boolean exprC = x && false;
                boolean exprD = (x && !y) || (!x);

                System.out.println(
                        x + "\t " +
                        y + "\t " +
                        exprA + "\t\t\t " +
                        exprB + "\t\t " +
                        exprC + "\t\t " +
                        exprD
                );
            }
        }
    }
}
