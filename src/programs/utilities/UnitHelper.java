package programs.utilities;

import com.battle.heroes.army.Unit;

public class UnitHelper {
    public static Unit cloneUnit(Unit unit) {
        return new Unit(
                unit.getName(),
                unit.getUnitType(),
                unit.getHealth(),
                unit.getBaseAttack(),
                unit.getCost(),
                unit.getAttackType(),
                unit.getAttackBonuses(),
                unit.getDefenceBonuses(),
                unit.getxCoordinate(),
                unit.getyCoordinate());
    }
}
