package main;

import exception.ImpossibleArcException;

import java.util.ArrayList;
import java.util.List;

public class PetriNet {

    private List<Place> places;
    private List<Transition> transitions;
    private List<Arc> arcs;
    private boolean arcInPetriNet(Arc a){
        return ((this.places.contains(a.getSource())&&this.transitions.contains(a.getDestination()))||(this.places.contains(a.getDestination())&&this.transitions.contains(a.getSource())));
    }
    /**
     * Constructs a PetriNet with places, transition and arcs
     *
     * @param p the list of places
     * @param t the list of transitions
     * @param a the list of arcs
     */
    public PetriNet(List<Place> p, List<Transition> t, List<Arc> a){
        this.places = p;
        this.transitions = t;
        this.arcs = a;
    }

    /**
     * A method to add a place to an existing petrinet
     * @param p the place to add to the petrinet
     */
    public void addPlace(Place p){
        this.places.add(p);
    }

    public List<Arc> getArcs(){
        return this.arcs;
    }
    public List<Place> getPlaces(){
        return this.places;
    }
    public List<Transition> getTransitions(){
        return this.transitions;
    }

    /**
     * A method to delete a place to an existing petrinet
     * @param p the place to delete from the petrinet
     */
    public void deletePlace(Place p){
        this.places.remove(p);
    }

    /**
     * A method to add a transition to an existing petrinet
     * @param t the transition to add to the petrinet
     */
    public void addTransition(Transition t){
        this.transitions.add(t);
    }

    /**
     * A method to delete a transition to an existing petrinet
     * @param t the transition to delete from the petrinet
     */
    public void deleteTransition(Transition t){
        this.transitions.remove(t);
    }

    /**
     * A method to add an arc to an existing petrinet
     * @param a the arc we want to add to the petrinet
     */

    public void addArc(Arc a) throws ImpossibleArcException {
        if(!arcInPetriNet(a)){
            throw new ImpossibleArcException("This arc can't be added because it has either not its source in the petrinet or not its destination in the petrinet");
        }
        for(Arc arcInPetriNet : arcs){
            if(arcInPetriNet.getSource()==a.getSource()&&arcInPetriNet.getDestination()==a.getDestination()){
                throw new ImpossibleArcException("This arc already exist thus you cannot create the same arc twice.");
            }
        }
        this.arcs.add(a);
    }

    /**
     * A method to delete an arc from an existing petrinet
     * @param a the arc to delete from the petrinet
     */
    public void deleteArc(Arc a){
        this.arcs.remove(a);
    }

    /**
     * A method to get all the incoming arcs from a given transition
     * @param t the transition which we want to get the incoming arcs
     * @return a list of the incoming arcs
     */
    public List<Arc> getIncomingArcs(Transition t){
        List<Arc> results = new ArrayList<Arc>();

        for (Arc arc : this.arcs) {
            if (arc.getDestination().equals(t)) {
                results.add(arc);
            }
        }
        return results;
    }

    /**
     * A method to get all the outcoming arcs from a given transition
     * @param t the transition which we want to get the outcoming arcs
     * @return a list of the outcoming arcs
     */
    public List<Arc> getOutgoingArcs(Transition t){
        List<Arc> results = new ArrayList<Arc>();

        for (Arc arc : this.arcs) {
            if (arc.getSource().equals(t)) {
                results.add(arc);
            }
        }
        return results;
    }
}