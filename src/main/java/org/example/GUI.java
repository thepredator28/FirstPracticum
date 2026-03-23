package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GUI extends JFrame {
    private JCheckBox cbSauce = new JCheckBox("Огненный соус (10)");
    private JCheckBox cbVenison = new JCheckBox("Двойная порция оленятины (20)");
    private JCheckBox cbBerries = new JCheckBox("Нежные ягоды (5)");
    private JCheckBox cbBread = new JCheckBox("Нордская лепешка (7)");

    private DefaultListModel<String> historyModel = new DefaultListModel<>();
    private List<JCheckBox> checkBoxes = List.of(cbSauce, cbVenison, cbBerries, cbBread);

    public GUI() {
        setupUI();
    }

    private void setupUI() {
        setTitle("Свиток заказов");
        setSize(600, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        for (JCheckBox cb : checkBoxes) {
            panel.add(cb);
            cb.addActionListener(e -> updateCheckboxes());
        }

        JButton btnOrder = new JButton("Оформить заказ");
        btnOrder.addActionListener(e -> processOrder());

        add(panel, BorderLayout.NORTH);
        add(btnOrder, BorderLayout.CENTER);
        add(new JList<>(historyModel), BorderLayout.SOUTH);
    }

    private void updateCheckboxes() {
        long count = checkBoxes.stream().filter(AbstractButton::isSelected).count();
        checkBoxes.forEach(cb -> {
            if (!cb.isSelected()) cb.setEnabled(count < 3);
        });
    }

    private void processOrder() {
        IDish myOrder = new NordicStew();

        if (cbSauce.isSelected()) myOrder = new FireSauce(myOrder);
        if (cbVenison.isSelected()) myOrder = new DoubleDeerPortion(myOrder);
        if (cbBerries.isSelected()) myOrder = new SnowBerries(myOrder);
        if (cbBread.isSelected()) myOrder = new NordicBread(myOrder);

        historyModel.addElement( myOrder.getDescription() + " = " + myOrder.getCost());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
    }
}
