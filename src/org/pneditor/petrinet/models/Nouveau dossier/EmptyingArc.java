package main;

import exception.ImpossibleArcException;

public class EmptyingArc extends Arc {
    /**
     * Constructs an arc with weight, a source and a destination
     *
     * @param w the weight of the arc
     * @param s the source of the arc (a Node)
     * @param d the destination of the arc (a Node)
     * @throws ImpossibleArcException when either the source is a transition or the destination a place
     */
    public EmptyingArc(int w, Node s, Node d) throws ImpossibleArcException {
        super(w, s, d);
        if (s.getClass()== Transition.class||d.getClass()== Place.class){
            throw new ImpossibleArcException("It is impossible to create an EmptyingArc with a transition as the source or a place as the destination.");
        }

    }

    /**
     * A method to know if a emptying arc is active (if there is at least one token in the source place)
     *
     * @return a boolean that indicate if the emptying arc is active
     */
    @Override
    public boolean isActive(){
        Place source = (Place) this.getSource();
        return source.getTokens() > 0;
    }

    /**
     * A method to consume the tokens when the arc is activated. In the case of an emptying arc, remove all tokens.
     */
    @Override
    public void consume(){
        Place source = (Place) this.getSource();
        source.setTokens(0);
    }
}
