package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;
import programs.utilities.RandomCoordinateGeneratorWithoutRepetitions;
import programs.utilities.UnitHelper;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {
    private static final int MAX_UNITS_OF_TYPE = 11;
    private static final int START_X = 0;
    private static final int END_X = 3;
    private static final int START_Y = 0;
    private static final int END_Y = 21;

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        var selectedUnits = new ArrayList<Unit>();
        var randomCoordinateGenerator = new RandomCoordinateGeneratorWithoutRepetitions();
        var currentPoints = 0;
        maxPoints = 1500;

        unitList.sort(Comparator.comparingDouble(this::calculateUnitEffectiveness).reversed());

        for (var unit : unitList) {
            var unitsToAdd = Math.min(MAX_UNITS_OF_TYPE, (maxPoints - currentPoints) / unit.getCost());
            currentPoints += unitsToAdd * unit.getCost();

            for (var i = 0; i < unitsToAdd; i++) {
                var unitCoordinate = randomCoordinateGenerator.generateNext(START_X, START_Y, END_X, END_Y);

                var newUnit = UnitHelper.cloneUnit(unit);
                newUnit.setName(unit.getUnitType() + " " + i);
                newUnit.setxCoordinate(unitCoordinate.getX());
                newUnit.setyCoordinate(unitCoordinate.getY());

                selectedUnits.add(newUnit);
            }
        }

        var computerArmy = new Army();
        computerArmy.setUnits(selectedUnits);
        computerArmy.setPoints(currentPoints);

        return computerArmy;
    }

    private double calculateUnitEffectiveness(Unit unit) {
        return (double) (unit.getBaseAttack() + unit.getHealth()) / unit.getCost();
    }
}