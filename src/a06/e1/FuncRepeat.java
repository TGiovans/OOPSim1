package a06.e1;

import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class FuncRepeat<T> implements UnaryOperator<T>{

    private final T baseSeg;
    private final BiFunction<T, T, T> add;
    private T segment;
    private int step = 0;
    private int curr = 0;

    public FuncRepeat(T s, BiFunction<T, T, T> add) {
        this.baseSeg = s;
        this.segment = s;
        this.add = add;
    }



    @Override
    public T apply(T t) {
        if (curr >= step) {
            step++;
            curr = 0;
            this.segment = baseSeg;
        } else {
            curr++;
            this.segment = add.apply(this.segment, this.baseSeg);
        }
        return segment;
    }

}
