package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import vn.edu.uit.lab5.model.entity.SanPham;
import vn.edu.uit.lab5.util.MessageUtil;

public class SanPhamView extends JFrame {
    private final JTextField txtMaSP = new JTextField(14);
    private final JTextField txtTenSP = new JTextField(18);
    private final JTextField txtGia = new JTextField(14);
    private final JButton btnThem = new JButton("Thêm");
    private final JButton btnXoa = new JButton("Xóa");
    private final JButton btnSua = new JButton("Sửa");
    private final JButton btnThoat = new JButton("Thoát");
    private final DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"Mã sản phẩm", "Tên sản phẩm", "Giá"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblSanPham = new JTable(tableModel);

    public SanPhamView() {
        setTitle("Quản lý sản phẩm MVC");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(650, 430);
        setLocationRelativeTo(null);

        tblSanPham.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(14, 18, 8, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, gbc, 0, "Mã sản phẩm", txtMaSP);
        addRow(form, gbc, 1, "Tên sản phẩm", txtTenSP);
        addRow(form, gbc, 2, "Giá", txtGia);

        JPanel buttons = new JPanel();
        buttons.add(btnThem);
        buttons.add(btnXoa);
        buttons.add(btnSua);
        buttons.add(btnThoat);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(tblSanPham), BorderLayout.CENTER);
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

    public String getMaSP() {
        return txtMaSP.getText().trim();
    }

    public String getTenSP() {
        return txtTenSP.getText().trim();
    }

    public String getGia() {
        return txtGia.getText().trim();
    }

    public SanPham getSelectedSanPham() {
        int row = getSelectedRow();
        if (row < 0) {
            return null;
        }
        return new SanPham(
                String.valueOf(tableModel.getValueAt(row, 0)),
                String.valueOf(tableModel.getValueAt(row, 1)),
                Long.parseLong(String.valueOf(tableModel.getValueAt(row, 2)))
        );
    }

    public int getSelectedRow() {
        return tblSanPham.getSelectedRow();
    }

    public String getSelectedMaSPFromTable() {
        int row = getSelectedRow();
        return row < 0 ? "" : String.valueOf(tableModel.getValueAt(row, 0));
    }

    public void setTableData(List<SanPham> sanPhams) {
        tableModel.setRowCount(0);
        for (SanPham sp : sanPhams) {
            tableModel.addRow(new Object[]{sp.getMaSP(), sp.getTenSP(), sp.getGia()});
        }
    }

    public void fillForm(SanPham sp) {
        txtMaSP.setText(sp.getMaSP());
        txtTenSP.setText(sp.getTenSP());
        txtGia.setText(String.valueOf(sp.getGia()));
        txtMaSP.setEditable(false);
    }

    public void clearForm() {
        txtMaSP.setText("");
        txtTenSP.setText("");
        txtGia.setText("");
        txtMaSP.setEditable(true);
        tblSanPham.clearSelection();
        txtMaSP.requestFocusInWindow();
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

    public void addThemListener(ActionListener listener) {
        btnThem.addActionListener(listener);
    }

    public void addXoaListener(ActionListener listener) {
        btnXoa.addActionListener(listener);
    }

    public void addSuaListener(ActionListener listener) {
        btnSua.addActionListener(listener);
    }

    public void addThoatListener(ActionListener listener) {
        btnThoat.addActionListener(listener);
    }

    public void addTableSelectionListener(ListSelectionListener listener) {
        tblSanPham.getSelectionModel().addListSelectionListener(listener);
    }
}
