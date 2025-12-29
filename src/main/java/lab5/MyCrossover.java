package lab5;

import org.uncommons.watchmaker.framework.operators.AbstractCrossover;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// арифметический кроссовер c = ax + (1-a)y в двух детей с обрезанием [-5,5]
public class MyCrossover extends AbstractCrossover<double[]> {
    protected MyCrossover() {
        super(1);
    }

    protected List<double[]> mate(double[] p1, double[] p2, int numberOfCrossoverPoints, Random random) {
        double alpha = random.nextDouble(); // [0,1)

        double[] c1 = new double[p1.length];
        double[] c2 = new double[p1.length];

        for (int i = 0; i < p1.length; i++) {
            c1[i] = alpha * p1[i] + (1.0 - alpha) * p2[i];
            c2[i] = (1.0 - alpha) * p1[i] + alpha * p2[i];

            c1[i] = clamp(c1[i], -5.0, 5.0);
            c2[i] = clamp(c2[i], -5.0, 5.0);
        }

        List<double[]> children = new ArrayList<>(2);
        children.add(c1);
        children.add(c2);
        return children;
    }

    private static double clamp(double x, double lo, double hi) {
        return Math.max(lo, Math.min(hi, x));
    }
}
