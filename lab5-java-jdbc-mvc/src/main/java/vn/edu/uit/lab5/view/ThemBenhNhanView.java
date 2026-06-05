package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import vn.edu.uit.lab5.util.MessageUtil;

public class ThemBenhNhanView extends JFrame {
    private final JTextField txtMaBN = new JTextField(15);
    private final JTextField txtTenBN = new JTextField(20);
    private final JTextField txtNgaySinh = new JTextField(15);
    private final JTextField txtDiaChi = new JTextField(25);
    private final JTextField txtDienThoai = new JTextField(15);
    private final JComboBox<String> cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});
    private final JButton btnThem = new JButton("Thêm");
    private final JButton btnLamMoi = new JButton("Làm mới");
    private final JButton btnThoat = new JButton("Thoát");

    public ThemBenhNhanView() {
        setTitle("Thêm bệnh nhân");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 330);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(18, 24, 10, 24));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, gbc, 0, "Mã bệnh nhân", txtMaBN);
        addRow(form, gbc, 1, "Tên bệnh nhân", txtTenBN);
        addRow(form, gbc, 2, "Ngày sinh", txtNgaySinh);
        addRow(form, gbc, 3, "Địa chỉ", txtDiaChi);
        addRow(form, gbc, 4, "Điện thoại", txtDienThoai);
        addRow(form, gbc, 5, "Giới tính", cboGioiTinh);

        JPanel buttons = new JPanel();
        buttons.add(btnThem);
        buttons.add(btnLamMoi);
        buttons.add(btnThoat);

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private void addRow(JPanel form, GridBagConstraints gbc, int row, String label, java.awt.Component input) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        form.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(input, gbc);
    }

    public String getMaBN() {
        return txtMaBN.getText().trim();
    }

    public String getTenBN() {
        return txtTenBN.getText().trim();
    }

    public String getNgaySinh() {
        return txtNgaySinh.getText().trim();
    }

    public String getDiaChi() {
        return txtDiaChi.getText().trim();
    }

    public String getDienThoai() {
        return txtDienThoai.getText().trim();
    }

    public boolean getGioiTinh() {
        return cboGioiTinh.getSelectedIndex() == 0;
    }

    public void clearForm() {
        txtMaBN.setText("");
        txtTenBN.setText("");
        txtNgaySinh.setText("");
        txtDiaChi.setText("");
        txtDienThoai.setText("");
        cboGioiTinh.setSelectedIndex(0);
        txtMaBN.requestFocusInWindow();
    }

    public void showMessage(String message) {
        MessageUtil.showInfo(this, message);
    }

    public void showError(String message) {
        MessageUtil.showError(this, message);
    }

    public void addThemListener(ActionListener listener) {
        btnThem.addActionListener(listener);
    }

    public void addLamMoiListener(ActionListener listener) {
        btnLamMoi.addActionListener(listener);
    }

    public void addThoatListener(ActionListener listener) {
        btnThoat.addActionListener(listener);
    }
}
