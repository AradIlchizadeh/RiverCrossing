package Interfaces;
import Models.Node;

public interface INode {

    public boolean[] getState();

    public INode getFatherNode();

    public boolean equals(Object obj);

    public INodeFormatter formatter();

}