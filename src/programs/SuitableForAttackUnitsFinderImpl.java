package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        var suitableUnits = new ArrayList<Unit>();

        for (List<Unit> row : unitsByRow) {
            if (row.isEmpty()) {
                continue;
            }

            var suitableUnit = isLeftArmyTarget
                    ? findRightmostSuitableUnit(row)
                    : findLeftmostSuitableUnit(row);

            if (suitableUnit != null) {
                suitableUnits.add(suitableUnit);
            }
        }

        return suitableUnits;
    }

    private Unit findRightmostSuitableUnit(List<Unit> row) {
        for (var i = row.size() - 1; i >= 0; i--) {
            var unit = row.get(i);
            if (unit != null && unit.isAlive()) {
                return unit;
            }
        }

        return null;
    }

    private Unit findLeftmostSuitableUnit(List<Unit> row) {
        for (var unit : row) {
            if (unit != null && unit.isAlive()) {
                return unit;
            }
        }

        return null;
    }
}
