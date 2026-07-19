package Utilities;

import Interfaces.IDepthPolicy;
import Interfaces.INode;

import java.util.ArrayList;

public class DepthPolicy implements IDepthPolicy {

    public int calculateDepth(INode node) {
        int depth = 0;
        while (node.getFatherNode() != null) {
            depth++;
            node = node.getFatherNode();
        }
        return depth;
    }

    public boolean isAlreadySeenInBetterDepth(ArrayList<INode> expanded, INode current) {
        for (INode seen : expanded) {

            if (current.equals(seen)) {
                //seen in less depth
                if (calculateDepth(seen) < calculateDepth(current)) {
                    return true;
                }
            }
        }
        return false;
    }
}