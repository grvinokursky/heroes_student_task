package programs.utilities;

import com.battle.heroes.army.programs.Edge;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class RandomCoordinateGeneratorWithoutRepetitions {
    private final Set<String> occupiedCoordinates = new HashSet<String>();
    private final Random random = new Random();

    public Edge generateNext(int startX, int startY, int endX, int endY) {
        Edge coordinate;

        do {
            var x = random.nextInt(startX, endX);
            var y = random.nextInt(startY, endY);

            coordinate = new Edge(x, y);
        } while (occupiedCoordinates.contains(coordinate.getX() + "_" + coordinate.getY()));

        occupiedCoordinates.add(coordinate.getX() + "_" + coordinate.getY());
        return coordinate;
    }
}
