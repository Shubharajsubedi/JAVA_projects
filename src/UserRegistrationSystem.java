import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class UserRegistrationSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Simple User Form");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

// -------- FORM --------
    JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);

        JSpinner dob = new JSpinner(new SpinnerDateModel());
        dob.setEditor(new JSpinner.DateEditor(dob, "yyyy-MM-dd"));

        form.add(new JLabel("Full Name"));
        form.add(nameField);
        form.add(new JLabel("Email"));
        form.add(emailField);
        form.add(new JLabel("Gender"));
        form.add(genderPanel);
        form.add(new JLabel("DOB"));
        form.add(dob);

        frame.add(form, BorderLayout.NORTH);

// -------- TABLE --------
    DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Gender");
        model.addColumn("DOB");

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

// -------- BUTTONS --------
    JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(deleteBtn);

        frame.add(btnPanel, BorderLayout.SOUTH);

// -------- ACTIONS --------
    addBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {

            String gender = male.isSelected() ? "Male" : "Female";

            model.addRow(new Object[]{
                    nameField.getText(),
                    emailField.getText(),
                    gender,
                    dob.getValue()
            });

            nameField.setText("");
            emailField.setText("");
            bg.clearSelection();
        }
    });

deleteBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
            }
        }
    });

frame.setVisible(true);
}
}