import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hall Booking System");
        frame.setSize(1000, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Form Panel
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));


        JTextField customer = new JTextField();
        JTextField manager = new JTextField();
        JTextField hallType = new JTextField();
        JTextField bookingRate = new JTextField();


        form.add(new JLabel("Customer name"));
        form.add(customer);
        form.add(new JLabel("Room Number"));
        form.add(manager);
        form.add(new JLabel("Hall Type"));
        form.add(hallType);
        form.add(new JLabel("Booking Rate"));
        form.add(bookingRate);


        frame.add(form, BorderLayout.NORTH);

        //TABLE
        DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Name");
            model.addColumn("Room Booked");
            model.addColumn("Hall Type");
            model.addColumn("Booking Rate");

            JTable table = new JTable(model);
            frame.add(new JScrollPane(table),BorderLayout.CENTER);

            //Buttons
        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(deleteBtn);

        frame.add(btnPanel,BorderLayout.SOUTH);

        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        });

        frame.setVisible(true);
    }
}