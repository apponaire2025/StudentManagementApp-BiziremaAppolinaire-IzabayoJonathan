package ui;

import model.Student;
import service.StudentService;
import service.StudentServiceImpl;
import util.ValidationUtil;

import javax.swing.*;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.util.List;

public class MainUI extends JFrame {

    private JTextField txtId, txtRegno, txtFirst, txtLast, txtEmail, txtPhone, txtDob;
    private JTable table;
    private DefaultTableModel tableModel;

    private StudentService service = new StudentServiceImpl();

    public MainUI() {
        setTitle("Student Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        txtId = new JTextField();
        txtId.setVisible(false);

        txtRegno = new JTextField();
        txtFirst = new JTextField();
        txtLast = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();
        txtDob = new JTextField(); // yyyy-MM-dd

        formPanel.add(new JLabel("Registration No:"));
        formPanel.add(txtRegno);

        formPanel.add(new JLabel("First Name:"));
        formPanel.add(txtFirst);

        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(txtLast);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("DOB (yyyy-MM-dd):"));
        formPanel.add(txtDob);

        JPanel buttonPanel = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnLoad = new JButton("Load");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "RegNo", "FirstName", "LastName", "Email", "Phone", "DOB"}, 0);

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addStudent());
        btnLoad.addActionListener(e -> loadStudents());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearForm());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtId.setText(tableModel.getValueAt(row, 0).toString());
                    txtRegno.setText(tableModel.getValueAt(row, 1).toString());
                    txtFirst.setText(tableModel.getValueAt(row, 2).toString());
                    txtLast.setText(tableModel.getValueAt(row, 3).toString());
                    txtEmail.setText(tableModel.getValueAt(row, 4) == null ? "" : tableModel.getValueAt(row, 4).toString());
                    txtPhone.setText(tableModel.getValueAt(row, 5) == null ? "" : tableModel.getValueAt(row, 5).toString());
                    txtDob.setText(tableModel.getValueAt(row, 6) == null ? "" : tableModel.getValueAt(row, 6).toString());
                }
            }
        });
    }

    private void addStudent() {
        try {
            String reg = txtRegno.getText().trim();
            String fn = txtFirst.getText().trim();
            String ln = txtLast.getText().trim();
            String em = txtEmail.getText().trim();
            String ph = txtPhone.getText().trim();
            String dob = txtDob.getText().trim();

            if (!ValidationUtil.validRegno(reg)) {
                JOptionPane.showMessageDialog(this, "Invalid RegNo!");
                return;
            }
            if (!ValidationUtil.validName(fn) || !ValidationUtil.validName(ln)) {
                JOptionPane.showMessageDialog(this, "Invalid Name!");
                return;
            }
            if (!ValidationUtil.validEmail(em)) {
                JOptionPane.showMessageDialog(this, "Invalid Email!");
                return;
            }
            if (!ValidationUtil.validPhone(ph)) {
                JOptionPane.showMessageDialog(this, "Invalid Phone!");
                return;
            }

            Date date = dob.isEmpty() ? null : Date.valueOf(dob);

            Student s = new Student(reg, fn, ln, em, ph, date);
            service.addStudent(s);

            JOptionPane.showMessageDialog(this, "Student Added!");
            loadStudents();
            clearForm();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void loadStudents() {
        try {
            List<Student> list = service.getAllStudents();
            tableModel.setRowCount(0);

            for (Student s : list) {
                tableModel.addRow(new Object[]{
                        s.getId(), s.getRegno(), s.getFirstname(), s.getLastname(),
                        s.getEmail(), s.getPhone(), s.getDob()
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateStudent() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a row to update!");
                return;
            }

            Student s = new Student();
            s.setId(Integer.parseInt(txtId.getText()));
            s.setRegno(txtRegno.getText());
            s.setFirstname(txtFirst.getText());
            s.setLastname(txtLast.getText());
            s.setEmail(txtEmail.getText());
            s.setPhone(txtPhone.getText());
            s.setDob(txtDob.getText().isEmpty() ? null : Date.valueOf(txtDob.getText()));

            service.updateStudent(s);

            JOptionPane.showMessageDialog(this, "Updated Successfully!");
            loadStudents();
            clearForm();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a row to delete!");
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            service.deleteStudent(id);

            JOptionPane.showMessageDialog(this, "Deleted Successfully!");
            loadStudents();
            clearForm();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtRegno.setText("");
        txtFirst.setText("");
        txtLast.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtDob.setText("");
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI());
    }
}
