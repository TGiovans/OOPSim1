package a06.e2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LogicsImpl implements Logics {

    private final int size;
    private final List<List<Integer>> values;
    private final Random rng = new Random(System.currentTimeMillis());

    public LogicsImpl(final int size) {
        this.size = size;
        this.values = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            final List<Integer> a = new ArrayList<>();
            for (int j = 0; j < size; j++) {
                a.add(rng.nextInt(2)+1);
            }
            values.add(a);
        }
    }

    @Override
    public int getVal(Pair<Integer, Integer> pos) {
        return values.get(pos.getY()).get(pos.getX());
    }

    @Override
    public void fire() {
        for (List<Integer> l : values) {
            for (int i = this.size-1; i >= 1; i--) {
                if (l.get(i).equals(l.get(i-1))) {
                    l.set(i, l.get(i) + l.get(i-1));
                    l.remove(i-1);
                    break;
                }
            }
            if (l.size() < this.size) {
                l.addFirst(0);
            }
        }
    }

    @Override
    public boolean canExit() {
        for (List<Integer> l : values) {
            for (int i = this.size-1; i >= 1; i--) {
                if (l.get(i).equals(0)) {
                    break;
                } else if (l.get(i).equals(l.get(i-1))) {
                    return false;
                }
            }
        }
        return true;
    }

}
