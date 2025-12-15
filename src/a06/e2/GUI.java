package a06.e2;

import javax.swing.*;
import java.util.*;
import java.util.List;
import java.awt.*;

public class GUI extends JFrame {
    
    private final List<JButton> cells = new ArrayList<>();
    private transient final LogicsImpl logics;
    private final int size;
    
    public GUI(int size) {
        this.size = size;
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(100*size, 100*size);
        this.logics = new LogicsImpl(size);
        JPanel main = new JPanel(new BorderLayout());
        JPanel panel = new JPanel(new GridLayout(size,size));
        this.getContentPane().add(main);
        main.add(BorderLayout.CENTER, panel);
        JButton go = new JButton("Fire");
        main.add(BorderLayout.SOUTH, go);
        go.addActionListener(e -> {
            this.logics.fire();
            multiSetText();
            go.setEnabled(!this.logics.canExit());
        });
        
                
        for (int i=0; i<size; i++){
            for (int j=0; j<size; j++){
                final JButton jb = new JButton("");
                this.cells.add(jb);
                panel.add(jb);
            }
        }
        multiSetText();
        this.setVisible(true);
    }    

    private void multiSetText() {
        for (int i=0; i<size; i++){
            for (int j=0; j<size; j++){
                int val = this.logics.getVal(new Pair<Integer, Integer>(i, j));
                this.cells.get(i*this.size+j).setText(val == 0 ? "" : String.valueOf(val));
            }
        }
    }
}
