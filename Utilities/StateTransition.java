package Utilities;

import Core.Config;
import Interfaces.IFactory;
import Interfaces.INode;
import Interfaces.IRuleChecker;
import Interfaces.IStateTransition;

import java.util.ArrayList;

public class StateTransition implements IStateTransition {


    public ArrayList<INode> generateChildren(INode node, IRuleChecker ruleChecker) {
        ArrayList<INode> children = new ArrayList<>();
        boolean[] state = node.getState();
        for (int i = 0; i < Config.passengerCount; i++) {
            if (ruleChecker.isBoatDriver(i) && state[i] == state[Config.boatIndex]) {
                move(children, node, i);
            }
        }
        return children;
    }

    private void move(ArrayList<INode> children, INode node, int index) {

        for (int i = 0; i < Config.passengerCount; i++) {
            boolean[] state = node.getState();
            if (node.getState()[i] == node.getState()[index]) {
                state[Config.boatIndex] = !state[Config.boatIndex];
                state[index] = !state[index];
                state[i] = state[index];
                children.add(IFactory.createNode(state, node));
            }
        }
    }
}