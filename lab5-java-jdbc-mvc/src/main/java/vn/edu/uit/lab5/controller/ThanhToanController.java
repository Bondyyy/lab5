package vn.edu.uit.lab5.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import vn.edu.uit.lab5.model.BenhNhanModel;
import vn.edu.uit.lab5.model.KhamBenhModel;
import vn.edu.uit.lab5.model.ThuPhiModel;
import vn.edu.uit.lab5.model.entity.BenhNhan;
import vn.edu.uit.lab5.model.entity.KhamBenh;
import vn.edu.uit.lab5.model.entity.ThuPhi;
import vn.edu.uit.lab5.util.DateUtil;
import vn.edu.uit.lab5.util.ValidationUtil;
import vn.edu.uit.lab5.view.ThanhToanView;

public class ThanhToanController {
    private final ThanhToanView view;
    private final BenhNhanModel benhNhanModel = new BenhNhanModel();
    private final KhamBenhModel khamBenhModel = new KhamBenhModel();
    private final ThuPhiModel thuPhiModel = new ThuPhiModel();
    private KhamBenh currentKhamBenh;

    public ThanhToanController(ThanhToanView view) {
        this.view = view;
        bindEvents();
    }

    private void bindEvents() {
        view.addMaBNEnterListener(e -> loadBenhNhan());
        view.addNgayKhamEnterListener(e -> loadKhamBenh());
        view.addThanhToanListener(e -> thanhToan());
    }

    private BenhNhan loadBenhNhan() {
        if (ValidationUtil.isBlank(view.getMaBN())) {
            view.showError("Vui lòng nhập mã bệnh nhân");
            view.setTenBenhNhan("");
            view.clearKhamBenhInfo();
            return null;
        }
        BenhNhan benhNhan = benhNhanModel.findById(view.getMaBN());
        if (benhNhan == null) {
            view.setTenBenhNhan("");
            view.clearKhamBenhInfo();
            view.showError("Không tìm thấy bệnh nhân");
            return null;
        }
        view.setTenBenhNhan(benhNhan.getTenBN());
        return benhNhan;
    }

    private void loadKhamBenh() {
        try {
            BenhNhan benhNhan = loadBenhNhan();
            if (benhNhan == null) {
                return;
            }
            LocalDate ngayKham = DateUtil.parseDate(view.getNgayKham());
            currentKhamBenh = khamBenhModel.findByBenhNhanAndDate(benhNhan.getMaBN(), ngayKham);
            if (currentKhamBenh == null) {
                view.clearKhamBenhInfo();
                view.showMessage("Không tìm thấy thông tin khám bệnh");
                return;
            }
            view.setKhamBenhInfo(currentKhamBenh);
            List<ThuPhi> thuPhis = thuPhiModel.getThuPhiByMaKB(currentKhamBenh.getMaKB());
            view.setThuPhiData(thuPhis);
            view.setTongTien(thuPhiModel.calculateTotal(currentKhamBenh.getMaKB()));
            view.setThanhToanStatus(currentKhamBenh.isThanhToan());
        } catch (DateTimeParseException ex) {
            view.showError("Ngày khám phải đúng định dạng yyyy-MM-dd");
        }
    }

    private void thanhToan() {
        if (currentKhamBenh == null) {
            view.showError("Không tìm thấy thông tin khám bệnh");
            return;
        }
        if (currentKhamBenh.isThanhToan()) {
            view.setThanhToanStatus(true);
            return;
        }
        if (!view.confirm("Bạn có muốn thanh toán?")) {
            return;
        }
        if (khamBenhModel.updateThanhToan(currentKhamBenh.getMaKB(), true)) {
            currentKhamBenh.setThanhToan(true);
            view.setThanhToanStatus(true);
            view.showMessage("Thanh toán thành công");
        } else {
            view.showError("Thanh toán không thành công");
        }
    }
}
