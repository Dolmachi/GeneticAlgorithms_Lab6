package lab5;

import org.uncommons.watchmaker.framework.factories.AbstractCandidateFactory;
import java.util.Random;

// инициализируем вектор чисел размера dimension из равномерного распредления от -5 до 5
public class MyFactory extends AbstractCandidateFactory<double[]> {

    private int dimension;

    public MyFactory(int dimension) {
        this.dimension = dimension;
    }

    public double[] generateRandomCandidate(Random random) {
        double[] solution = new double[dimension];
        // x from -5.0 to 5.0
        for (int i = 0; i < dimension; i++) {
            solution[i] = -5.0 + 10.0 * random.nextDouble(); // nextDouble() выдает [0,1)
        }
        return solution;
    }
}

