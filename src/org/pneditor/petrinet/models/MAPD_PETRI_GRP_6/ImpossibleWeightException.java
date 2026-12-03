package org.pneditor.petrinet.models.MAPD_PETRI_GRP_6;
/**
 * An exception class that throws one when an entity doesn't have a valid weight
 */
public class ImpossibleWeightException extends RuntimeException {
    public ImpossibleWeightException(String message) {
        super(message);
    }
}
