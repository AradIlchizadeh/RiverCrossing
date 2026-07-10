package Utilities;

import Core.Config;
import Interfaces.INode;
import Models.Node;

import java.util.ArrayList;
import java.util.Arrays;

public class SearchAlgorithm {
    private ArrayList<Node> unexpandedNodes; //TODO use interface instead of Node
    private ArrayList<Node> expandedNodes;

    public SearchAlgorithm() {
        unexpandedNodes = new ArrayList<>();
        expandedNodes = new ArrayList<>();
    }

    public ArrayList<Node> generateChildren(Node node) {
        ArrayList<Node> children = new ArrayList<>();// TODO remove children array and work with unexpanded
        boolean boatSide = node.getState()[Config.membersCount - 1]; //TODO "Config.membersCount - 1" index is hard to undrstanding, fix it
        ArrayList<Integer> candidates = new ArrayList<>();

        for (int i = 0; i < Config.membersCount - 1; i++) {
            if (node.getState()[i] == boatSide) {
                candidates.add(i);
            }
        }

        for (int i = 0; i < candidates.size(); i++) { //TODO change name of p1 and p2. add comment for this part.
            int p1 = candidates.get(i);

            if (p1 == 0 || p1 == 1) {
                children.add(move(node, p1, -1));
            }
        }

        for (int i = 0; i < candidates.size(); i++) {
            for (int j = i + 1; j < candidates.size(); j++) {
                int p1 = candidates.get(i);
                int p2 = candidates.get(j);

                if (p1 == 0 || p1 == 1 || p2 == 0 || p2 == 1) {
                    children.add(move(node, p1, p2));
                }
            }
        }

        return children;
    }

    public Node move(Node node, int index1, int index2) {
        boolean[] state = Arrays.copyOf(node.getState(), node.getState().length);

        state[Config.membersCount - 1] = !state[Config.membersCount - 1];
        state[index1] = !state[index1];

        if (index2 != -1) {
            state[index2] = !state[index2];
        }

        return new Node(state, node); //TODO dont use new 
    }

    private boolean isValid(INode node){ //TODO set name for indexs in config or with enums

        boolean[] state = node.getState();
        
        if ((state[0] == state[4] || state[0] == state[5]) && (state[0] != state[1] && state[0] != state[2] && state[0] != state[3]))
            return false;

        if ((state[1] == state[2] || state[1] == state[3]) && (state[1] != state[0] && state[1] != state[4] && state[1] != state[5]))
            return false;

        return true;
        
    }

    private boolean isGoal(INode node){
        if (node.toNumber() == 127)
            return true;
        return false;
    }
}
// you can add "todo" any where of code but dont solve them!