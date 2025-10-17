import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class vehiclerentalsystem extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField idField, carNameField, statusField, rentField;
    JButton addButton, updateButton, deleteButton;

    public vehiclerentalsystem() {
        setTitle("Vehicle Rental System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table setup
        model = new DefaultTableModel(new String[]{"ID", "Car Name", "Status", "Rent"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Sample data
        model.addRow(new Object[]{"101", "Hyundai i20", "Available", "1200"});
        model.addRow(new Object[]{"102", "Honda City", "Booked", "1800"});
        model.addRow(new Object[]{"103", "Maruti Swift", "Available", "1000"});

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 5, 10, 10));
        idField = new JTextField();
        carNameField = new JTextField();
        statusField = new JTextField();
        rentField = new JTextField();

        inputPanel.add(new JLabel("ID"));
        inputPanel.add(new JLabel("Car Name"));
        inputPanel.add(new JLabel("Status"));
        inputPanel.add(new JLabel("Rent"));
        inputPanel.add(new JLabel("")); // spacer

        inputPanel.add(idField);
        inputPanel.add(carNameField);
        inputPanel.add(statusField);
        inputPanel.add(rentField);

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
            String id = idField.getText().trim();
            String carName = carNameField.getText().trim();
            String status = statusField.getText().trim();
            String rent = rentField.getText().trim();

            if (!id.isEmpty() && !carName.isEmpty() && !status.isEmpty() && !rent.isEmpty()) {
                for (int i = 0; i < model.getRowCount(); i++) {
                    if (model.getValueAt(i, 0).toString().equals(id)) {
                        JOptionPane.showMessageDialog(this, "Vehicle ID already exists!");
                        return;
                    }
                }
                model.addRow(new Object[]{id, carName, status, rent});
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
            }
        });

        // Update action
        updateButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                model.setValueAt(idField.getText(), selectedRow, 0);
                model.setValueAt(carNameField.getText(), selectedRow, 1);
                model.setValueAt(statusField.getText(), selectedRow, 2);
                model.setValueAt(rentField.getText(), selectedRow, 3);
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
                idField.setText(model.getValueAt(selectedRow, 0).toString());
                carNameField.setText(model.getValueAt(selectedRow, 1).toString());
                statusField.setText(model.getValueAt(selectedRow, 2).toString());
                rentField.setText(model.getValueAt(selectedRow, 3).toString());
            }
        });

        setVisible(true);
    }

    private void clearFields() {
        idField.setText("");
        carNameField.setText("");
        statusField.setText("");
        rentField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(vehiclerentalsystem::new);
    }
}