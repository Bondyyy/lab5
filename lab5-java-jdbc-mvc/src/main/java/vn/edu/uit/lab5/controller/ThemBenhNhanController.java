package vn.edu.uit.lab5.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import vn.edu.uit.lab5.model.BenhNhanModel;
import vn.edu.uit.lab5.model.entity.BenhNhan;
import vn.edu.uit.lab5.util.DateUtil;
import vn.edu.uit.lab5.util.ValidationUtil;
import vn.edu.uit.lab5.view.ThemBenhNhanView;

public class ThemBenhNhanController {
    private final ThemBenhNhanView view;
    private final BenhNhanModel benhNhanModel = new BenhNhanModel();

    public ThemBenhNhanController(ThemBenhNhanView view) {
        this.view = view;
        bindEvents();
    }

    private void bindEvents() {
        view.addThemListener(e -> addBenhNhan());
        view.addLamMoiListener(e -> view.clearForm());
        view.addThoatListener(e -> view.dispose());
    }

    private void addBenhNhan() {
        try {
            String maBN = view.getMaBN();
            String tenBN = view.getTenBN();
            String dienThoai = view.getDienThoai();
            if (!ValidationUtil.hasExactLength(maBN, 4)) {
                throw new IllegalArgumentException("MABN phải gồm đúng 4 ký tự");
            }
            if (ValidationUtil.isBlank(tenBN)) {
                throw new IllegalArgumentException("TENBN không được rỗng");
            }
            if (!ValidationUtil.hasMaxLength(dienThoai, 10)) {
                throw new IllegalArgumentException("DTHOAI tối đa 10 ký tự");
            }
            LocalDate ngaySinh = DateUtil.parseDate(view.getNgaySinh());
            BenhNhan benhNhan = new BenhNhan(maBN, tenBN, ngaySinh, view.getDiaChi(), dienThoai, view.getGioiTinh());

            if (benhNhanModel.addBenhNhan(benhNhan)) {
                view.showMessage("Thêm bệnh nhân thành công");
                view.clearForm();
            } else {
                view.showError("Thêm bệnh nhân không thành công");
            }
        } catch (DateTimeParseException ex) {
            view.showError("Ngày sinh phải đúng định dạng yyyy-MM-dd");
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
        }
    }
}
