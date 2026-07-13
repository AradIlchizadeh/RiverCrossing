package Utilities;

import Core.Config;
import Interfaces.INode;
import Interfaces.IRuleChecker;

public class RuleChecker implements IRuleChecker {

    public boolean isValid(INode node) {

        boolean[] state = node.getState();

        if ((state[Config.fatherIndex] == state[Config.girl1Index] || state[Config.fatherIndex] == state[Config.girl2Index]) && (state[Config.fatherIndex] != state[Config.motherIndex]))
            return false;

        if ((state[Config.motherIndex] == state[Config.boy1Index] || state[Config.motherIndex] == state[Config.boy2Index]) && (state[Config.fatherIndex] != state[Config.motherIndex]))
            return false;

        if ((state[Config.thiefIndex] == state[Config.policeIndex]) || 
                ((state[Config.thiefIndex] != state[Config.boy1Index]) && (state[Config.thiefIndex] != state[Config.boy2Index]) && 
                 (state[Config.thiefIndex] != state[Config.girl1Index]) && (state[Config.thiefIndex] != state[Config.girl2Index]) && 
                 (state[Config.thiefIndex] != state[Config.motherIndex]) && (state[Config.thiefIndex] != state[Config.fatherIndex])))
            return true;

        return false;
        
    }

    public boolean isGoal(INode node) {
        if (node.formatter().toNumber() == Config.goalNumber)
            return true;
        return false;
    }

    public boolean isBoatDriver(int index) {
        if (index == Config.fatherIndex || index == Config.motherIndex || index == Config.policeIndex)
            return true;
        return false;
    }
}
