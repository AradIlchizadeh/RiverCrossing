package Utilities;

import Interfaces.IDepthPolicy;
import Interfaces.INode;

import java.util.ArrayList;

public class DepthPolicy implements IDepthPolicy {
    //---[finding depth by replacing node with father node until end]---
    public int calculateDepth(INode node) {
        int depth = 0;
        while (node.getFatherNode() != null) {
            depth++;
            node = node.getFatherNode();
        }
        return depth;
    }
    //---[if we saw it before we dont need to check it again]---
    public boolean isAlreadySeenInBetterDepth(ArrayList<INode> expanded, INode current) {
        for (INode seen : expanded) {
            if (current.equals(seen) && (calculateDepth(seen) < calculateDepth(current))) {
                //seen in less depth
                return true;
            }
        }
        return false;
    }
}