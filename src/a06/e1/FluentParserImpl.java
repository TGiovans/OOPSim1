package a06.e1;

import java.util.function.Function;

public class FluentParserImpl<T> implements FluentParser<T>{

    private final Function<T, T> next;
    private T currVal;

    public FluentParserImpl(final Function<T, T> set, final T start) {
        this.next = set;
        this.currVal = start;
    }

    @Override
    public FluentParser<T> accept(T value) {
       if (value.equals(this.currVal)) {
            this.currVal = this.next.apply(currVal);
            return this; 
        } else {
            throw new IllegalStateException("Given value " + value + " is not the next item for this parser (" + this.currVal + " was expected).");
        }  
    }

    public T showNext() {
        return this.currVal;
    }

}
