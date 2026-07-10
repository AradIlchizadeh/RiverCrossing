package Utilities;

import Core.Config;
import Models.Node;

import java.util.ArrayList;
import java.util.Arrays;

public class SearchAlgorithm {
    private ArrayList<Node> unexpandedNodes;
    private ArrayList<Node> expandedNodes;

    public SearchAlgorithm() {
        unexpandedNodes = new ArrayList<>();
        expandedNodes = new ArrayList<>();
    }

    public ArrayList<Node> generateChildren(Node node) {
        ArrayList<Node> children = new ArrayList<>();
        boolean boatSide = node.getState()[Config.membersCount - 1];
        ArrayList<Integer> candidates = new ArrayList<>();

        for (int i = 0; i < Config.membersCount - 1; i++) {
            if (node.getState()[i] == boatSide) {
                candidates.add(i);
            }
        }

        for (int i = 0; i < candidates.size(); i++) {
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

        return new Node(state, node);
    }
}
