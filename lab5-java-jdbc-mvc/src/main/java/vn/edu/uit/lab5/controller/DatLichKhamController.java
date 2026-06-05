package vn.edu.uit.lab5.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import vn.edu.uit.lab5.model.BacSiModel;
import vn.edu.uit.lab5.model.BenhNhanModel;
import vn.edu.uit.lab5.model.KhamBenhModel;
import vn.edu.uit.lab5.model.entity.BacSi;
import vn.edu.uit.lab5.model.entity.BenhNhan;
import vn.edu.uit.lab5.model.entity.KhamBenh;
import vn.edu.uit.lab5.util.DateUtil;
import vn.edu.uit.lab5.util.ValidationUtil;
import vn.edu.uit.lab5.view.DatLichKhamView;

public class DatLichKhamController {
    private final DatLichKhamView view;
    private final BenhNhanModel benhNhanModel = new BenhNhanModel();
    private final BacSiModel bacSiModel = new BacSiModel();
    private final KhamBenhModel khamBenhModel = new KhamBenhModel();

    public DatLichKhamController(DatLichKhamView view) {
        this.view = view;
        view.setBacSiData(bacSiModel.getAllBacSi());
        bindEvents();
    }

    private void bindEvents() {
        view.addMaBNEnterListener(e -> loadBenhNhan());
        view.addDatLichListener(e -> datLichKham());
    }

    private BenhNhan loadBenhNhan() {
        String maBN = view.getMaBN();
        if (ValidationUtil.isBlank(maBN)) {
            view.showError("Vui lòng nhập mã bệnh nhân");
            view.setTenBenhNhan("");
            return null;
        }
        BenhNhan benhNhan = benhNhanModel.findById(maBN);
        if (benhNhan == null) {
            view.setTenBenhNhan("");
            view.showError("Bệnh nhân chưa đăng ký");
            return null;
        }
        view.setTenBenhNhan(benhNhan.getTenBN());
        return benhNhan;
    }

    private void datLichKham() {
        try {
            BenhNhan benhNhan = benhNhanModel.findById(view.getMaBN());
            if (benhNhan == null) {
                view.setTenBenhNhan("");
                view.showError("Bệnh nhân chưa đăng ký");
                return;
            }
            view.setTenBenhNhan(benhNhan.getTenBN());

            LocalDate ngayKham = DateUtil.parseDate(view.getNgayKham());
            if (ngayKham.isBefore(LocalDate.now())) {
                view.showError("Ngày khám phải lớn hơn hoặc bằng ngày hiện tại");
                return;
            }
            if (ValidationUtil.isBlank(view.getYeuCauKham())) {
                view.showError("Yêu cầu khám không được rỗng");
                return;
            }
            BacSi bacSi = view.getSelectedBacSi();
            if (bacSi == null) {
                view.showError("Vui lòng chọn bác sĩ khám");
                return;
            }

            String maKB = khamBenhModel.generateNextMaKB();
            KhamBenh khamBenh = new KhamBenh(
                    maKB,
                    benhNhan.getMaBN(),
                    bacSi.getMaBS(),
                    ngayKham,
                    view.getYeuCauKham(),
                    null,
                    false
            );
            if (khamBenhModel.datLichKham(khamBenh)) {
                view.showMessage("Đặt lịch khám thành công");
                view.clearForm();
            } else {
                view.showError("Đặt lịch khám không thành công");
            }
        } catch (DateTimeParseException ex) {
            view.showError("Ngày khám phải đúng định dạng yyyy-MM-dd");
        }
    }
}
