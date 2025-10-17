import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class AirlineReservationGUI extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField resIdField, nameField, flightField, statusField;
    JButton addButton, updateButton, deleteButton;

    public AirlineReservationGUI() {
        setTitle("Airline Reservation System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table setup
        model = new DefaultTableModel(new String[]{"Res ID", "Passenger Name", "Flight No", "Status"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Sample data
        model.addRow(new Object[]{"101", "Amit Kumar", "AI202", "Booked"});
        model.addRow(new Object[]{"102", "Sneha Reddy", "6E305", "Confirmed"});

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 5, 10, 10));
        resIdField = new JTextField();
        nameField = new JTextField();
        flightField = new JTextField();
        statusField = new JTextField();

        inputPanel.add(new JLabel("Res ID"));
        inputPanel.add(new JLabel("Passenger Name"));
        inputPanel.add(new JLabel("Flight No"));
        inputPanel.add(new JLabel("Status"));
        inputPanel.add(new JLabel("")); // spacer

        inputPanel.add(resIdField);
        inputPanel.add(nameField);
        inputPanel.add(flightField);
        inputPanel.add(statusField);

        add(inputPanel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add action
        addButton.addActionListener(e -> {
            String resId = resIdField.getText();
            String name = nameField.getText();
            String flight = flightField.getText();
            String status = statusField.getText();
            if (!resId.isEmpty() && !name.isEmpty() && !flight.isEmpty() && !status.isEmpty()) {
                model.addRow(new Object[]{resId, name, flight, status});
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
            }
        });

        // Update action
        updateButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                model.setValueAt(resIdField.getText(), selectedRow, 0);
                model.setValueAt(nameField.getText(), selectedRow, 1);
                model.setValueAt(flightField.getText(), selectedRow, 2);
                model.setValueAt(statusField.getText(), selectedRow, 3);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to update.");
            }
        });

        // Delete action
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                model.removeRow(selectedRow);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete.");
            }
        });

        // Populate fields on row selection
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                resIdField.setText(model.getValueAt(selectedRow, 0).toString());
                nameField.setText(model.getValueAt(selectedRow, 1).toString());
                flightField.setText(model.getValueAt(selectedRow, 2).toString());
                statusField.setText(model.getValueAt(selectedRow, 3).toString());
            }
        });

        setVisible(true);
    }

    private void clearFields() {
        resIdField.setText("");
        nameField.setText("");
        flightField.setText("");
        statusField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AirlineReservationGUI::new);
    }
}