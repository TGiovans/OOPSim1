package a06.e1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

public class FluentParserFactoryImpl implements FluentParserFactory{

    @Override
    public FluentParser<Integer> naturals() {
        return new FluentParserImpl<Integer>(x -> x + 1, 0);
    }

    @Override
    public FluentParser<List<Integer>> incrementalNaturalLists() {
       return new FluentParserImpl<List<Integer>>(l -> {
            l.add(l.size());
            return l;
       }, new ArrayList<>());
    }

    @Override
    public FluentParser<Integer> repetitiveIncrementalNaturals() {
        return new FluentParserImpl<Integer>(new FuncRepeat<Integer>(0, (a, b) -> a + 1), 0);
    }

    @Override
    public FluentParser<String> repetitiveIncrementalStrings(String s) {
        return new FluentParserImpl<String>(new FuncRepeat<String>(s, (a, b) -> a + b), s);
    }

    @Override
    public FluentParser<Pair<Integer, List<String>>> incrementalPairs(int i0, UnaryOperator<Integer> op, String s) {
        return new FluentParserImpl<Pair<Integer,List<String>>>((Pair<Integer, List<String>> t) -> {
                int base = t.getX();
                for(; base < op.apply(t.getX()); base++) {
                    t.getY().add(s);
                }
                return new Pair<Integer,List<String>>(base, t.getY());
            }, new Pair<Integer, List<String>>(i0, new ArrayList<>()));
    }


}
