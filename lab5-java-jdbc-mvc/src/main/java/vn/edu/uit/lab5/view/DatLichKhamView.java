package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import vn.edu.uit.lab5.model.entity.BacSi;
import vn.edu.uit.lab5.util.MessageUtil;

public class DatLichKhamView extends JFrame {
    private final JTextField txtMaBN = new JTextField(15);
    private final JTextField txtTenBN = new JTextField(20);
    private final JTextField txtNgayKham = new JTextField(15);
    private final JTextField txtYeuCauKham = new JTextField(25);
    private final JComboBox<BacSi> cboBacSi = new JComboBox<>();
    private final JButton btnDatLich = new JButton("Đặt lịch khám");

    public DatLichKhamView() {
        setTitle("Đặt lịch khám");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 300);
        setLocationRelativeTo(null);
        txtTenBN.setEditable(false);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(18, 24, 10, 24));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, gbc, 0, "Mã bệnh nhân", txtMaBN);
        addRow(form, gbc, 1, "Tên bệnh nhân", txtTenBN);
        addRow(form, gbc, 2, "Ngày khám", txtNgayKham);
        addRow(form, gbc, 3, "Yêu cầu khám", txtYeuCauKham);
        addRow(form, gbc, 4, "Bác sĩ khám", cboBacSi);

        JPanel buttons = new JPanel();
        buttons.add(btnDatLich);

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

    public String getNgayKham() {
        return txtNgayKham.getText().trim();
    }

    public String getYeuCauKham() {
        return txtYeuCauKham.getText().trim();
    }

    public BacSi getSelectedBacSi() {
        return (BacSi) cboBacSi.getSelectedItem();
    }

    public void setTenBenhNhan(String tenBenhNhan) {
        txtTenBN.setText(tenBenhNhan == null ? "" : tenBenhNhan);
    }

    public void setBacSiData(List<BacSi> bacSis) {
        DefaultComboBoxModel<BacSi> model = new DefaultComboBoxModel<>();
        for (BacSi bacSi : bacSis) {
            model.addElement(bacSi);
        }
        cboBacSi.setModel(model);
    }

    public void clearForm() {
        txtMaBN.setText("");
        txtTenBN.setText("");
        txtNgayKham.setText("");
        txtYeuCauKham.setText("");
        if (cboBacSi.getItemCount() > 0) {
            cboBacSi.setSelectedIndex(0);
        }
        txtMaBN.requestFocusInWindow();
    }

    public void showMessage(String message) {
        MessageUtil.showInfo(this, message);
    }

    public void showError(String message) {
        MessageUtil.showError(this, message);
    }

    public void addMaBNEnterListener(ActionListener listener) {
        txtMaBN.addActionListener(listener);
    }

    public void addDatLichListener(ActionListener listener) {
        btnDatLich.addActionListener(listener);
    }
}
