package vn.edu.uit.lab5.controller;

import vn.edu.uit.lab5.model.SanPhamModel;
import vn.edu.uit.lab5.model.entity.SanPham;
import vn.edu.uit.lab5.util.ValidationUtil;
import vn.edu.uit.lab5.view.SanPhamView;

public class SanPhamController {
    private final SanPhamView view;
    private final SanPhamModel sanPhamModel = new SanPhamModel();
    private String selectedMaSP = "";

    public SanPhamController(SanPhamView view) {
        this.view = view;
        bindEvents();
        loadTable();
    }

    private void bindEvents() {
        view.addTableSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                SanPham selected = view.getSelectedSanPham();
                if (selected != null) {
                    selectedMaSP = selected.getMaSP();
                    view.fillForm(selected);
                }
            }
        });
        view.addThemListener(e -> addSanPham());
        view.addXoaListener(e -> deleteSanPham());
        view.addSuaListener(e -> updateSanPham());
        view.addThoatListener(e -> view.dispose());
    }

    private void loadTable() {
        view.setTableData(sanPhamModel.getAll());
    }

    private void addSanPham() {
        try {
            String maSP = view.getMaSP();
            String tenSP = view.getTenSP();
            long gia = validateSanPham(maSP, tenSP, view.getGia());

            boolean success = sanPhamModel.insert(new SanPham(maSP, tenSP, gia));
            if (success) {
                view.showMessage("Thêm sản phẩm thành công");
                view.clearForm();
                loadTable();
            } else {
                view.showError("Thêm sản phẩm không thành công");
            }
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
        }
    }

    private void deleteSanPham() {
        String maSP = selectedMaSP.isBlank() ? view.getSelectedMaSPFromTable() : selectedMaSP;
        if (maSP.isBlank()) {
            view.showError("Vui lòng chọn sản phẩm cần xóa");
            return;
        }
        if (!view.confirm("Bạn có muốn xóa")) {
            return;
        }
        if (sanPhamModel.delete(maSP)) {
            view.showMessage("Xóa sản phẩm thành công");
            selectedMaSP = "";
            view.clearForm();
            loadTable();
        } else {
            view.showError("Xóa sản phẩm không thành công");
        }
    }

    private void updateSanPham() {
        if (selectedMaSP.isBlank()) {
            view.showError("Vui lòng chọn sản phẩm cần sửa");
            return;
        }
        try {
            String tenSP = view.getTenSP();
            long gia = validateSanPham(selectedMaSP, tenSP, view.getGia());
            if (!view.confirm("Bạn có muốn sửa dữ liệu")) {
                return;
            }
            if (sanPhamModel.update(new SanPham(selectedMaSP, tenSP, gia))) {
                view.showMessage("Sửa sản phẩm thành công");
                selectedMaSP = "";
                view.clearForm();
                loadTable();
            } else {
                view.showError("Sửa sản phẩm không thành công");
            }
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
        }
    }

    private long validateSanPham(String maSP, String tenSP, String giaText) {
        if (!ValidationUtil.hasExactLength(maSP, 4)) {
            throw new IllegalArgumentException("MASP phải gồm đúng 4 ký tự");
        }
        if (ValidationUtil.isBlank(tenSP)) {
            throw new IllegalArgumentException("TENSP không được rỗng");
        }
        return ValidationUtil.parseNonNegativeLong(giaText, "GIA");
    }
}
