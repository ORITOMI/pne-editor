package org.pneditor.petrinet.adapters.MAPD_PETRI_GRP_6;

import java.util.ArrayList;

import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.Arc;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.EmptyingArc;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.ImpossibleArcException;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.Node;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.PetriNet;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.Place;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.Transition;
import org.pneditor.petrinet.models.MAPD_PETRI_GRP_6.ZeroArc;

import org.pneditor.petrinet.AbstractArc;
import org.pneditor.petrinet.AbstractNode;
import org.pneditor.petrinet.AbstractPlace;
import org.pneditor.petrinet.AbstractTransition;
import org.pneditor.petrinet.PetriNetInterface;
import org.pneditor.petrinet.ResetArcMultiplicityException;
import org.pneditor.petrinet.UnimplementedCaseException;

public class PetriNetAdapter extends PetriNetInterface {

	private final PetriNet model = new PetriNet(
			new ArrayList<Place>(), new ArrayList<Transition>(), new ArrayList<Arc>());

	@Override
	public AbstractPlace addPlace() {
		final Place place = new Place(0);
		this.model.addPlace(place);
		return new AdapterPlace(this, place);
	}

	@Override
	public AbstractTransition addTransition() {
		final Transition transition = new Transition(this.model);
		this.model.addTransition(transition);
		return new AdapterTransition(this, transition);
	}

	@Override
	public AbstractArc addRegularArc(final AbstractNode source, final AbstractNode destination)
			throws UnimplementedCaseException {
		try {
			final Arc arc = new Arc(1, toModelNode(source), toModelNode(destination));
			this.model.addArc(arc);
			return new AdapterArc(this, source, destination, arc, ArcType.REGULAR);
		} catch (ImpossibleArcException e) {
			throw new UnimplementedCaseException(e.getMessage());
		}
	}

	@Override
	public AbstractArc addInhibitoryArc(final AbstractPlace place, final AbstractTransition transition)
			throws UnimplementedCaseException {
		final AdapterPlace adapterPlace = requirePlace(place);
		final AdapterTransition adapterTransition = requireTransition(transition);
		try {
			final ZeroArc arc = new ZeroArc(1, adapterPlace.place, adapterTransition.transition);
			this.model.addArc(arc);
			return new AdapterArc(this, place, transition, arc, ArcType.INHIBITORY);
		} catch (ImpossibleArcException e) {
			throw new UnimplementedCaseException(e.getMessage());
		}
	}

	@Override
	public AbstractArc addResetArc(final AbstractPlace place, final AbstractTransition transition)
			throws UnimplementedCaseException {
		final AdapterPlace adapterPlace = requirePlace(place);
		final AdapterTransition adapterTransition = requireTransition(transition);
		try {
			final EmptyingArc arc = new EmptyingArc(1, adapterPlace.place, adapterTransition.transition);
			this.model.addArc(arc);
			return new AdapterArc(this, place, transition, arc, ArcType.RESET);
		} catch (ImpossibleArcException e) {
			throw new UnimplementedCaseException(e.getMessage());
		}
	}

	@Override
	public void removePlace(final AbstractPlace place) {
		this.model.deletePlace(requirePlace(place).place);
	}

	@Override
	public void removeTransition(final AbstractTransition transition) {
		this.model.deleteTransition(requireTransition(transition).transition);
	}

	@Override
	public void removeArc(final AbstractArc arc) {
		this.model.deleteArc(requireArc(arc).arc);
	}

	@Override
	public boolean isEnabled(final AbstractTransition transition) {
		return requireTransition(transition).transition.isFirable();
	}

	@Override
	public void fire(final AbstractTransition transition) throws ResetArcMultiplicityException {
		final Transition modelTransition = requireTransition(transition).transition;
		if (!modelTransition.isFirable()) {
			throw new IllegalStateException("Cannot fire a transition that is not enabled.");
		}
		modelTransition.fire();
	}

	private Node toModelNode(final AbstractNode node) {
		if (node instanceof AbstractPlace) {
			return requirePlace((AbstractPlace) node).place;
		}
		if (node instanceof AbstractTransition) {
			return requireTransition((AbstractTransition) node).transition;
		}
		throw new IllegalArgumentException("Unsupported Petri net node.");
	}

	private AdapterPlace requirePlace(final AbstractPlace place) {
		if (!(place instanceof AdapterPlace) || ((AdapterPlace) place).owner != this) {
			throw new IllegalArgumentException("Place does not belong to this adapter.");
		}
		return (AdapterPlace) place;
	}

	private AdapterTransition requireTransition(final AbstractTransition transition) {
		if (!(transition instanceof AdapterTransition) || ((AdapterTransition) transition).owner != this) {
			throw new IllegalArgumentException("Transition does not belong to this adapter.");
		}
		return (AdapterTransition) transition;
	}

	private AdapterArc requireArc(final AbstractArc arc) {
		if (!(arc instanceof AdapterArc) || ((AdapterArc) arc).owner != this) {
			throw new IllegalArgumentException("Arc does not belong to this adapter.");
		}
		return (AdapterArc) arc;
	}

	private enum ArcType {
		REGULAR, INHIBITORY, RESET
	}

	private static final class AdapterPlace extends AbstractPlace {
		private final PetriNetAdapter owner;
		private final Place place;

		private AdapterPlace(final PetriNetAdapter owner, final Place place) {
			super("");
			this.owner = owner;
			this.place = place;
		}

		@Override
		public void addToken() {
			this.place.addTokens(1);
		}

		@Override
		public void removeToken() {
			this.place.removeTokens(1);
		}

		@Override
		public int getTokens() {
			return this.place.getTokens();
		}

		@Override
		public void setTokens(final int tokens) {
			if (tokens < 0) {
				throw new IllegalArgumentException("Token count cannot be negative.");
			}
			this.place.setTokens(tokens);
		}
	}

	private static final class AdapterTransition extends AbstractTransition {
		private final PetriNetAdapter owner;
		private final Transition transition;

		private AdapterTransition(final PetriNetAdapter owner, final Transition transition) {
			super("");
			this.owner = owner;
			this.transition = transition;
		}
	}

	private static final class AdapterArc extends AbstractArc {
		private final PetriNetAdapter owner;
		private final AbstractNode source;
		private final AbstractNode destination;
		private final Arc arc;
		private final ArcType type;

		private AdapterArc(final PetriNetAdapter owner, final AbstractNode source,
				final AbstractNode destination, final Arc arc, final ArcType type) {
			this.owner = owner;
			this.source = source;
			this.destination = destination;
			this.arc = arc;
			this.type = type;
		}

		@Override
		public AbstractNode getSource() {
			return this.source;
		}

		@Override
		public AbstractNode getDestination() {
			return this.destination;
		}

		@Override
		public boolean isReset() {
			return this.type == ArcType.RESET;
		}

		@Override
		public boolean isRegular() {
			return this.type == ArcType.REGULAR;
		}

		@Override
		public boolean isInhibitory() {
			return this.type == ArcType.INHIBITORY;
		}

		@Override
		public int getMultiplicity() throws ResetArcMultiplicityException {
			if (isReset()) {
				throw new ResetArcMultiplicityException();
			}
			return this.arc.getWeight();
		}

		@Override
		public void setMultiplicity(final int multiplicity) throws ResetArcMultiplicityException {
			if (isReset()) {
				throw new ResetArcMultiplicityException();
			}
			this.arc.changeWeight(multiplicity);
		}
	}
}
