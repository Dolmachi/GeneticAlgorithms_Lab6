package lab5;

import org.uncommons.watchmaker.framework.*;
import org.uncommons.watchmaker.framework.islands.IslandEvolution;
import org.uncommons.watchmaker.framework.islands.IslandEvolutionObserver;
import org.uncommons.watchmaker.framework.islands.Migration;
import org.uncommons.watchmaker.framework.islands.RingMigration;
import org.uncommons.watchmaker.framework.operators.EvolutionPipeline;
import org.uncommons.watchmaker.framework.selection.RouletteWheelSelection;
import org.uncommons.watchmaker.framework.termination.GenerationCount;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class IslandsAlg {

    public static void main(String[] args) {
        int dimension = 50; // dimension of problem
        int complexity = 5; // fitness estimation time multiplicator
        int populationSize = 25; // размер популяции на один остров
        int generations = 1000; // number of generations
        int epochLen = 50;  // через сколько итераций внутри islands произойдет миграция
        int epochs = generations / epochLen; // 20

        Random random = new Random(); // random

        CandidateFactory<double[]> factory = new MyFactory(dimension); // generation of solutions

        ArrayList<EvolutionaryOperator<double[]>> operators = new ArrayList<EvolutionaryOperator<double[]>>();
        operators.add(new MyCrossover()); // Crossover
        operators.add(new MyMutation()); // Mutation
        EvolutionPipeline<double[]> pipeline = new EvolutionPipeline<double[]>(operators);

        SelectionStrategy<Object> selection = new RouletteWheelSelection(); // Selection operator

        FitnessEvaluator<double[]> evaluator = new MultiFitnessFunction(dimension, complexity); // Fitness function

        // Кольцевая миграция: остров передает мигрантов следующему острову и принимает от предыдущего
        Migration migration = new RingMigration();
        int islands = 4; // кол-во островов

        // Островная модель: делаем k одинаковых островов
        // Остров - GenerationalEvolution (каждое поколение заменяет предыдущее)
        IslandEvolution<double[]> island_model = new IslandEvolution<>(
                islands,
                migration,
                factory,
                pipeline,
                evaluator,
                selection,
                random
        );

        island_model.addEvolutionObserver(new IslandEvolutionObserver() {
            public void populationUpdate(PopulationData populationData) {
                double bestFit = populationData.getBestCandidateFitness();
                System.out.println("Epoch " + populationData.getGenerationNumber() + ": " + bestFit);
                System.out.println("\tEpoch best solution = " + Arrays.toString((double[])populationData.getBestCandidate()));
            }

            public void islandPopulationUpdate(int i, PopulationData populationData) {
                double bestFit = populationData.getBestCandidateFitness();
                System.out.println("Island " + i);
                System.out.println("\tGeneration " + populationData.getGenerationNumber() + ": " + bestFit);
                System.out.println("\tBest solution = " + Arrays.toString((double[])populationData.getBestCandidate()));
            }
        });

        TerminationCondition terminate = new GenerationCount(epochs);


        long t0 = System.nanoTime();
        double[] best = island_model.evolve(populationSize, 1, epochLen, 2, terminate);
        long t1 = System.nanoTime();

        double timeSec = (t1 - t0) / 1e9;
        System.out.println("=== ISLANDS DONE ===");
        System.out.println("timeSec=" + timeSec);
        System.out.println("best=" + Arrays.toString(best));
        double bestFit = evaluator.getFitness(best, java.util.Collections.emptyList());
        System.out.println("bestFit=" + bestFit);
    }
}
