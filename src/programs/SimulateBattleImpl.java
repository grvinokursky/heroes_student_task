package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.Comparator;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog; // Позволяет логировать. Использовать после каждой атаки юнита

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        var playerUnits = playerArmy.getUnits();
        var computerUnits = computerArmy.getUnits();

        playerUnits.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());
        computerUnits.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());

        while (!playerUnits.isEmpty() && !computerUnits.isEmpty()) {
            simulate(playerUnits);
            simulate(computerUnits);
        }
    }

    private void simulate(List<Unit> units) throws InterruptedException {
        units.removeIf(unit -> !unit.isAlive());
        for (var unit : units) {
            var target = unit.getProgram().attack();
            if (target != null) {
                printBattleLog.printBattleLog(unit, target);
            }
        }
    }
}
