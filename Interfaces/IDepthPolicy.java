package Interfaces;

import java.util.ArrayList;

public interface IDepthPolicy {

    public boolean isAlreadySeenInBetterDepth(ArrayList<INode> expanded, INode current);

    public int calculateDepth(INode node);
}