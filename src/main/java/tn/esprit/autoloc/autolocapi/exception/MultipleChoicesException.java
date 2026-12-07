package tn.esprit.autoloc.autolocapi.exception;

public class MultipleChoicesException extends RuntimeException {
    public MultipleChoicesException(String ressource, String field, String value) {
        super(ressource + " trouver plusieurs fois avec  " + field + " "+ value +" ");
    }
}
