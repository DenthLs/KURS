package dev.denthls.montecarlo;

import dev.denthls.geometry.Figure;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

public class MonteCarloCalculator {

    public double calculateArea(Figure figure, int pointsCount) {
        int insideCount = calculateInsidePoints(figure, pointsCount);

        return figure.getBoundingRectangleArea() * insideCount / pointsCount;
    }

    public int calculateInsidePoints(Figure figure, int pointsCount) {
        if (figure == null) {
            throw new IllegalArgumentException("Фигура не может быть пустой");
        }

        if (pointsCount <= 0) {
            throw new IllegalArgumentException("Точки должны быть положительными");
        }

        ThreadLocalRandom random = ThreadLocalRandom.current();

        double minX = figure.getMinX();
        double maxX = figure.getMaxX();
        double minY = figure.getMinY();
        double maxY = figure.getMaxY();

        if (pointsCount > 100_000) {
            return (int) IntStream.range(0, pointsCount)
                    .parallel()
                    .filter(i -> {
                        double x = random.nextDouble(minX, maxX);
                        double y = random.nextDouble(minY, maxY);
                        return figure.contains(x, y);
                    })
                    .count();
        } else {
            int insideCount = 0;
            for (int i = 0; i < pointsCount; i++) {
                double x = random.nextDouble(minX, maxX);
                double y = random.nextDouble(minY, maxY);
                if (figure.contains(x, y)) {
                    insideCount++;
                }
            }
            return insideCount;
        }
    }
}

