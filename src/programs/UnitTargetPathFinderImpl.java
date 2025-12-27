package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.EdgeDistance;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    private static final int FIELD_WIDTH = 27;
    private static final int FIELD_HEIGHT = 21;
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        var occupiedCoordinates = getOccupiedCoordinates(existingUnitList, attackUnit, targetUnit);

        var gScores = new HashMap<String, Double>();
        var fScores = new HashMap<String, Double>();

        var beforeCoordinates = new HashMap<String, Edge>();
        var openCoordinates = new PriorityQueue<>(Comparator.comparingDouble(EdgeDistance::getDistance));

        var startCoordinateKey = getCoordinateAsString(attackUnit);
        var targetCoordinateKey = getCoordinateAsString(targetUnit);

        gScores.put(startCoordinateKey, 0.0);
        fScores.put(startCoordinateKey, calculateHeuristic(attackUnit, targetUnit));

        openCoordinates.add(new EdgeDistance(attackUnit.getxCoordinate(), attackUnit.getyCoordinate(), fScores.get(startCoordinateKey).intValue()));

        while (!openCoordinates.isEmpty()) {
            var currentDistance = openCoordinates.poll();
            var currentCoordinateKey = getCoordinateAsString(currentDistance.getX(), currentDistance.getY());

            if (currentCoordinateKey.equals(targetCoordinateKey)) {
                return getPath(beforeCoordinates, currentCoordinateKey, attackUnit);
            }

            for (var direction : DIRECTIONS) {
                var neighborX = currentDistance.getX() + direction[0];
                var neighborY = currentDistance.getY() + direction[1];

                if (!isValid(neighborX, neighborY, occupiedCoordinates)) {
                    continue;
                }

                var neighborCoordinateKey = getCoordinateAsString(neighborX, neighborY);
                var preGScore = gScores.getOrDefault(currentCoordinateKey, Double.MAX_VALUE) + 1;

                if (preGScore < gScores.getOrDefault(neighborCoordinateKey, Double.MAX_VALUE)) {
                    beforeCoordinates.put(neighborCoordinateKey, new Edge(currentDistance.getX(), currentDistance.getY()));

                    gScores.put(neighborCoordinateKey, preGScore);
                    fScores.put(neighborCoordinateKey, preGScore + calculateHeuristic(neighborX, neighborY, targetUnit));

                    if (openCoordinates.stream().noneMatch(e -> e.getX() == neighborX && e.getY() == neighborY)) {
                        openCoordinates.add(new EdgeDistance(neighborX, neighborY, fScores.get(neighborCoordinateKey).intValue()));
                    }
                }
            }
        }

        var bc = new ArrayList<String>();
        for (var p : beforeCoordinates.values()) {
            bc.add(getCoordinateAsString(p));
        }

        return Collections.emptyList();
    }

    private String getCoordinateAsString(Unit unit) {
        return unit.getxCoordinate() + "_" + unit.getyCoordinate();
    }

    private String getCoordinateAsString(int x, int y) {
        return x + "_" + y;
    }

    private String getCoordinateAsString(Edge coordinate) {
        return coordinate.getX() + "_" + coordinate.getY();
    }

    // Используется эвристика "Манхэттенское расстояние".
    private double calculateHeuristic(Unit start, Unit target) {
        return Math.abs(start.getxCoordinate() - target.getxCoordinate()) + Math.abs(start.getyCoordinate() - target.getyCoordinate());
    }

    // Используется эвристика "Манхэттенское расстояние".
    private double calculateHeuristic(int startX, int startY, Unit target) {
        return Math.abs(startX - target.getxCoordinate()) + Math.abs(startY - target.getyCoordinate());
    }

    private boolean isValid(int x, int y, Set<String> occupiedCoordinates) {
        return x >= 0 && x < FIELD_WIDTH && y >= 0 && y < FIELD_HEIGHT && !occupiedCoordinates.contains(getCoordinateAsString(x, y));
    }

    private Set<String> getOccupiedCoordinates(List<Unit> existingUnits, Unit attackUnit, Unit targetUnit) {
        var occupiedCoordinates = new HashSet<String>();

        for (var unit : existingUnits) {
            if (!unit.isAlive() || unit == attackUnit || unit == targetUnit) {
                continue;
            }

            occupiedCoordinates.add(getCoordinateAsString(unit.getxCoordinate(), unit.getyCoordinate()));
        }

        return occupiedCoordinates;
    }

    private List<Edge> getPath(Map<String, Edge> beforeCoordinates, String currentCoordinateKey, Unit attackUnit) {
        var path = new ArrayList<Edge>();

        while (beforeCoordinates.containsKey(currentCoordinateKey)) {
            var currentCoordinate = beforeCoordinates.get(currentCoordinateKey);

            path.add(currentCoordinate);

            currentCoordinateKey = getCoordinateAsString(currentCoordinate.getX(), currentCoordinate.getY());
        }

        path.add(new Edge(attackUnit.getxCoordinate(), attackUnit.getyCoordinate()));
        Collections.reverse(path);

        return path;
    }
}
