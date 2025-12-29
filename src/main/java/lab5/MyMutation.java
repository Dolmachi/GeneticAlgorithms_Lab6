package lab5;

import org.uncommons.watchmaker.framework.EvolutionaryOperator;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// неравномерная мутация gen + N(0, sigma)
// отбираем кандидатов с MUT_PROB вероятностью и добавляем сдвиг к одному случайному гену (+ обрезка [-5,5])
public class MyMutation implements EvolutionaryOperator<double[]> {
    private static final double MUT_PROB = 0.4; // вероятность мутировать индивида
    private static final double SIGMA = 0.5;    // сила сдвига

    public List<double[]> apply(List<double[]> population, Random random) {
        List<double[]> mutated = new ArrayList<>(population.size());

        for (double[] ind : population) {
            double[] child = ind.clone();

            if (random.nextDouble() < MUT_PROB) {
                int gene = random.nextInt(child.length);
                double delta = SIGMA * random.nextGaussian(); // N(0, sigma)
                child[gene] = clamp(child[gene] + delta, -5.0, 5.0);
            }

            mutated.add(child);
        }
        return mutated;
    }

    private static double clamp(double x, double lo, double hi) {
        return Math.max(lo, Math.min(hi, x));
    }
}
