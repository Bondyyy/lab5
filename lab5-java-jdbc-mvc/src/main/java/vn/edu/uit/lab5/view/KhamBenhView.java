package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import vn.edu.uit.lab5.model.entity.BacSi;
import vn.edu.uit.lab5.model.entity.DichVu;
import vn.edu.uit.lab5.model.entity.KhamBenh;
import vn.edu.uit.lab5.model.entity.ThuPhi;
import vn.edu.uit.lab5.util.MessageUtil;
import vn.edu.uit.lab5.util.ValidationUtil;

public class KhamBenhView extends JFrame {
    private final JComboBox<BacSi> cboBacSi = new JComboBox<>();
    private final JTextField txtNgayKham = new JTextField(12);
    private final JComboBox<KhamBenh> cboBenhNhan = new JComboBox<>();
    private final JTextField txtYeuCauKham = new JTextField(22);
    private final JTextField txtKetLuan = new JTextField(28);
    private final JButton btnThem = new JButton("Thêm");
    private final DefaultTableModel tblDichVuModel = new DefaultTableModel(new Object[]{"Mã dịch vụ", "Tên dịch vụ", "Đơn giá"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final DefaultTableModel tblDichVuChonModel = new DefaultTableModel(new Object[]{"Mã dịch vụ", "Tên dịch vụ", "Đơn giá", "Số lượng"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 3;
        }
    };
    private final JTable tblDichVu = new JTable(tblDichVuModel);
    private final JTable tblDichVuChon = new JTable(tblDichVuChonModel);

    public KhamBenhView() {
        setTitle("Khám bệnh");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(920, 560);
        setLocationRelativeTo(null);

        txtYeuCauKham.setEditable(false);
        tblDichVu.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblDichVuChon.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(14, 18, 8, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, gbc, 0, "Bác sĩ khám", cboBacSi);
        addRow(form, gbc, 1, "Ngày khám", txtNgayKham);
        addRow(form, gbc, 2, "Tên bệnh nhân", cboBenhNhan);
        addRow(form, gbc, 3, "Yêu cầu khám", txtYeuCauKham);
        addRow(form, gbc, 4, "Kết luận", txtKetLuan);

        JPanel tablePanel = new JPanel(new GridLayout(1, 2, 12, 0));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        JScrollPane leftScroll = new JScrollPane(tblDichVu);
        leftScroll.setBorder(BorderFactory.createTitledBorder("Danh sách dịch vụ"));
        JScrollPane rightScroll = new JScrollPane(tblDichVuChon);
        rightScroll.setBorder(BorderFactory.createTitledBorder("Danh sách dịch vụ bác sĩ chọn"));
        tablePanel.add(leftScroll);
        tablePanel.add(rightScroll);

        JPanel bottom = new JPanel();
        bottom.add(btnThem);

        add(form, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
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

    public BacSi getSelectedBacSi() {
        return (BacSi) cboBacSi.getSelectedItem();
    }

    public String getNgayKham() {
        return txtNgayKham.getText().trim();
    }

    public KhamBenh getSelectedKhamBenh() {
        return (KhamBenh) cboBenhNhan.getSelectedItem();
    }

    public String getKetLuan() {
        return txtKetLuan.getText().trim();
    }

    public void setBacSiData(List<BacSi> bacSis) {
        DefaultComboBoxModel<BacSi> model = new DefaultComboBoxModel<>();
        for (BacSi bacSi : bacSis) {
            model.addElement(bacSi);
        }
        cboBacSi.setModel(model);
    }

    public void setDichVuData(List<DichVu> dichVus) {
        tblDichVuModel.setRowCount(0);
        for (DichVu dichVu : dichVus) {
            tblDichVuModel.addRow(new Object[]{dichVu.getMaDV(), dichVu.getTenDV(), dichVu.getDonGia()});
        }
    }

    public void setBenhNhanData(List<KhamBenh> khamBenhs) {
        DefaultComboBoxModel<KhamBenh> model = new DefaultComboBoxModel<>();
        for (KhamBenh khamBenh : khamBenhs) {
            model.addElement(khamBenh);
        }
        cboBenhNhan.setModel(model);
        if (model.getSize() == 0) {
            txtYeuCauKham.setText("");
        }
    }

    public void setYeuCauKham(String yeuCauKham) {
        txtYeuCauKham.setText(yeuCauKham == null ? "" : yeuCauKham);
    }

    public int getSelectedAvailableServiceRow() {
        return tblDichVu.getSelectedRow();
    }

    public DichVu getAvailableDichVuAt(int row) {
        if (row < 0 || row >= tblDichVuModel.getRowCount()) {
            return null;
        }
        return new DichVu(
                String.valueOf(tblDichVuModel.getValueAt(row, 0)),
                String.valueOf(tblDichVuModel.getValueAt(row, 1)),
                Long.parseLong(String.valueOf(tblDichVuModel.getValueAt(row, 2)))
        );
    }

    public void removeAvailableServiceAt(int row) {
        if (row >= 0 && row < tblDichVuModel.getRowCount()) {
            tblDichVuModel.removeRow(row);
        }
    }

    public void addSelectedDichVu(DichVu dichVu) {
        tblDichVuChonModel.addRow(new Object[]{dichVu.getMaDV(), dichVu.getTenDV(), dichVu.getDonGia(), 1});
    }

    public List<ThuPhi> getSelectedThuPhiData(String maKB) {
        List<ThuPhi> thuPhis = new ArrayList<>();
        for (int row = 0; row < tblDichVuChonModel.getRowCount(); row++) {
            String maDV = String.valueOf(tblDichVuChonModel.getValueAt(row, 0));
            String tenDV = String.valueOf(tblDichVuChonModel.getValueAt(row, 1));
            long donGia = Long.parseLong(String.valueOf(tblDichVuChonModel.getValueAt(row, 2)));
            int soLuong = ValidationUtil.parsePositiveInt(String.valueOf(tblDichVuChonModel.getValueAt(row, 3)), "Số lượng");
            long thanhTien = donGia * soLuong;
            thuPhis.add(new ThuPhi(maKB, maDV, tenDV, donGia, soLuong, thanhTien));
        }
        return thuPhis;
    }

    public int getSelectedServiceCount() {
        return tblDichVuChonModel.getRowCount();
    }

    public void clearSelectedServices() {
        tblDichVuChonModel.setRowCount(0);
    }

    public void clearDetailFields() {
        txtYeuCauKham.setText("");
        txtKetLuan.setText("");
        clearSelectedServices();
        setBenhNhanData(List.of());
    }

    public void showMessage(String message) {
        MessageUtil.showInfo(this, message);
    }

    public void showError(String message) {
        MessageUtil.showError(this, message);
    }

    public void addNgayKhamEnterListener(ActionListener listener) {
        txtNgayKham.addActionListener(listener);
    }

    public void addBacSiSelectionListener(ActionListener listener) {
        cboBacSi.addActionListener(listener);
    }

    public void addBenhNhanSelectionListener(ActionListener listener) {
        cboBenhNhan.addActionListener(listener);
    }

    public void addAvailableServiceMouseListener(MouseListener listener) {
        tblDichVu.addMouseListener(listener);
    }

    public void addThemListener(ActionListener listener) {
        btnThem.addActionListener(listener);
    }
}
