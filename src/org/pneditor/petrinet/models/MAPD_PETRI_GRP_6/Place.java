package org.pneditor.petrinet.models.MAPD_PETRI_GRP_6;

public class Place implements Node {
    private int tokens;

    /**
     * Constructs a place with a number of tokens
     *
     * @param t the number of tokens in the place
     * @throws IllegalArgumentException when the number of tokens given is negative
     */
    public Place(int t){
        if(t<0){
            throw new IllegalArgumentException("You can't have an place with a negative amount of token.");
        }
        this.tokens = t;
    }

    /**
     * A method to add tokens to an existing place
     *
     * @param n the number of tokens to add in the place
     * @throws IllegalArgumentException when the number of tokens given is negative
     */
    public void addTokens(int n){
        if(n<0){
            throw new IllegalArgumentException("You can't add a negative amount of token.");
        }

        this.tokens += n;

    }

    /**
     * A method to remove tokens from an existing place
     *
     * @param n the number of tokens to remove in the place
     * @throws IllegalArgumentException when the number of tokens to be removed is negative or when there is not enough token to be removed
     */
    public void removeTokens(int n) throws IllegalArgumentException {
        if(n<0||n>this.tokens){
            throw new IllegalArgumentException("You can't remove this amount of tokens.");
        }
        this.tokens -= n;

    }

    /**
     * A method to get the number of tokens from an existing place
     *
     * @return n the number of tokens in the place
     */
    public int getTokens(){
        return this.tokens;
    }

    /**
     * A method to set the number of tokens in an existing place
     */
    public void setTokens(int n){
        this.tokens = n;
    }
}
