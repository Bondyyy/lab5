package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import vn.edu.uit.lab5.model.entity.KhamBenh;
import vn.edu.uit.lab5.model.entity.ThuPhi;
import vn.edu.uit.lab5.util.MessageUtil;

public class ThanhToanView extends JFrame {
    private final JTextField txtMaBN = new JTextField(12);
    private final JTextField txtTenBN = new JTextField(20);
    private final JTextField txtNgayKham = new JTextField(12);
    private final JTextField txtYeuCauKham = new JTextField(25);
    private final JTextField txtKetLuan = new JTextField(28);
    private final JTextField txtTongTien = new JTextField(14);
    private final JCheckBox chkDaThanhToan = new JCheckBox("Đã thanh toán");
    private final JButton btnThanhToan = new JButton("Thanh toán");
    private final DefaultTableModel tblThuPhiModel = new DefaultTableModel(new Object[]{"Tên dịch vụ", "Số lượng", "Thành tiền"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblThuPhi = new JTable(tblThuPhiModel);

    public ThanhToanView() {
        setTitle("Thanh toán khám bệnh");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);

        txtTenBN.setEditable(false);
        txtYeuCauKham.setEditable(false);
        txtKetLuan.setEditable(false);
        txtTongTien.setEditable(false);
        chkDaThanhToan.setEnabled(false);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(14, 18, 8, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, gbc, 0, "Mã bệnh nhân", txtMaBN);
        addRow(form, gbc, 1, "Tên bệnh nhân", txtTenBN);
        addRow(form, gbc, 2, "Ngày khám", txtNgayKham);
        addRow(form, gbc, 3, "Yêu cầu khám", txtYeuCauKham);
        addRow(form, gbc, 4, "Kết luận", txtKetLuan);
        addRow(form, gbc, 5, "Tổng tiền", txtTongTien);
        addRow(form, gbc, 6, "", chkDaThanhToan);

        JPanel bottom = new JPanel();
        bottom.add(btnThanhToan);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblThuPhi), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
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

    public void setTenBenhNhan(String tenBenhNhan) {
        txtTenBN.setText(tenBenhNhan == null ? "" : tenBenhNhan);
    }

    public void setKhamBenhInfo(KhamBenh khamBenh) {
        txtYeuCauKham.setText(khamBenh.getYeuCauKham() == null ? "" : khamBenh.getYeuCauKham());
        txtKetLuan.setText(khamBenh.getKetLuan() == null ? "" : khamBenh.getKetLuan());
    }

    public void setThuPhiData(List<ThuPhi> thuPhis) {
        tblThuPhiModel.setRowCount(0);
        for (ThuPhi thuPhi : thuPhis) {
            tblThuPhiModel.addRow(new Object[]{thuPhi.getTenDV(), thuPhi.getSoLuong(), thuPhi.getThanhTien()});
        }
    }

    public void setTongTien(long tongTien) {
        txtTongTien.setText(String.valueOf(tongTien));
    }

    public void setThanhToanStatus(boolean daThanhToan) {
        chkDaThanhToan.setSelected(daThanhToan);
        btnThanhToan.setEnabled(!daThanhToan);
    }

    public void clearKhamBenhInfo() {
        txtYeuCauKham.setText("");
        txtKetLuan.setText("");
        txtTongTien.setText("");
        tblThuPhiModel.setRowCount(0);
        setThanhToanStatus(false);
    }

    public void showMessage(String message) {
        MessageUtil.showInfo(this, message);
    }

    public void showError(String message) {
        MessageUtil.showError(this, message);
    }

    public boolean confirm(String message) {
        return MessageUtil.confirm(this, message);
    }

    public void addMaBNEnterListener(ActionListener listener) {
        txtMaBN.addActionListener(listener);
    }

    public void addNgayKhamEnterListener(ActionListener listener) {
        txtNgayKham.addActionListener(listener);
    }

    public void addThanhToanListener(ActionListener listener) {
        btnThanhToan.addActionListener(listener);
    }
}
