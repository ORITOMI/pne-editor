package main;

import exception.ImpossibleArcException;
import exception.ImpossibleWeightException;

public class Arc {
    private int weight;
    private Node source;
    private Node destination;

    /**
     * Constructs an arc with weight, a source and a destination.
     * If we try to construct an arc which link two places or two transition, we raise an exception.
     *
     * @param w the weight of the arc
     * @param s the source of the arc (a Node)
     * @param d the destination of the arc (a Node)
     * @throws ImpossibleWeightException when the weight given is not valid
     * @throws ImpossibleArcException when the source and destination are both Place or both Transition
     */
    public Arc(int w, Node s, Node d) throws ImpossibleArcException, ImpossibleWeightException {
        if (s.getClass()==d.getClass()){
            throw new ImpossibleArcException("This arc can't exist in a Petri Net (either the source and destination are both a place or they are both a transition");
        }
        if (w<0) {
            throw new ImpossibleWeightException("The weight must be positive or null.");
        }
        this.weight = w;
        this.source = s;
        this.destination = d;
    }

    /**
     * A method to change the weight of an existing arc
     *
     * @param newWeight the new weight of the given arc
     * @throws ImpossibleWeightException when the weight given is not valid
     */
    public void changeWeight(int newWeight) throws ImpossibleWeightException {
        if (newWeight<0){
            throw new ImpossibleWeightException("The weight must be positive or null.");
        }
        this.weight = newWeight;
    }

    /**
     * A method to get the weight of an existing arc
     *
     * @return the weight of the arc
     */
    public int getWeight(){
        return this.weight;
    }

    /**
     * A method to get the source of an existing arc
     *
     * @return the source of the arc
     */
    public Node getSource(){
        return this.source;
    }

    /**
     * A method to get the destination of an existing arc
     *
     * @return the destination of the arc
     */
    public Node getDestination(){
        return this.destination;
    }

    /**
     * A method to know if a regular arc can be activated. We check that the source place has at least as tokens as the weight of the arc.
     *
     * @return a boolean that says if the arc is activable
     */
    public boolean isActive(){
        Place source = (Place) this.getSource();
        return source.getTokens() >= this.getWeight();
    }

    /**
     * A method to consume a regular arc. We remove the weight of the arc in tokens in the source place.
     */
    public void consume(){
        Place source = (Place) this.getSource();
        source.removeTokens(this.getWeight());
    }
}
