package vn.edu.uit.lab5.controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import vn.edu.uit.lab5.model.BacSiModel;
import vn.edu.uit.lab5.model.DichVuModel;
import vn.edu.uit.lab5.model.KhamBenhModel;
import vn.edu.uit.lab5.model.entity.BacSi;
import vn.edu.uit.lab5.model.entity.DichVu;
import vn.edu.uit.lab5.model.entity.KhamBenh;
import vn.edu.uit.lab5.model.entity.ThuPhi;
import vn.edu.uit.lab5.util.DateUtil;
import vn.edu.uit.lab5.util.ValidationUtil;
import vn.edu.uit.lab5.view.KhamBenhView;

public class KhamBenhController {
    private final KhamBenhView view;
    private final BacSiModel bacSiModel = new BacSiModel();
    private final DichVuModel dichVuModel = new DichVuModel();
    private final KhamBenhModel khamBenhModel = new KhamBenhModel();

    public KhamBenhController(KhamBenhView view) {
        this.view = view;
        loadInitialData();
        bindEvents();
    }

    private void bindEvents() {
        view.addNgayKhamEnterListener(e -> loadBenhNhanTheoBacSiVaNgay(true));
        view.addBacSiSelectionListener(e -> loadBenhNhanTheoBacSiVaNgay(false));
        view.addBenhNhanSelectionListener(e -> showYeuCauKham());
        view.addAvailableServiceMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {
                    moveSelectedService();
                }
            }
        });
        view.addThemListener(e -> themChiTietKhamBenh());
    }

    private void loadInitialData() {
        view.setBacSiData(bacSiModel.getAllBacSi());
        loadDichVu();
    }

    private void loadDichVu() {
        view.setDichVuData(dichVuModel.getAllDichVu());
    }

    private void loadBenhNhanTheoBacSiVaNgay(boolean showEmptyMessage) {
        BacSi bacSi = view.getSelectedBacSi();
        if (bacSi == null || ValidationUtil.isBlank(view.getNgayKham())) {
            return;
        }
        try {
            LocalDate ngayKham = DateUtil.parseDate(view.getNgayKham());
            List<KhamBenh> lichKhams = khamBenhModel.findUnpaidByDoctorAndDate(bacSi.getMaBS(), ngayKham);
            view.setBenhNhanData(lichKhams);
            if (lichKhams.isEmpty() && showEmptyMessage) {
                view.showMessage("Không có bệnh nhân chưa thanh toán trong ngày khám này");
            }
            showYeuCauKham();
        } catch (DateTimeParseException ex) {
            view.showError("Ngày khám phải đúng định dạng yyyy-MM-dd");
        }
    }

    private void showYeuCauKham() {
        KhamBenh khamBenh = view.getSelectedKhamBenh();
        view.setYeuCauKham(khamBenh == null ? "" : khamBenh.getYeuCauKham());
    }

    private void moveSelectedService() {
        int row = view.getSelectedAvailableServiceRow();
        DichVu dichVu = view.getAvailableDichVuAt(row);
        if (dichVu != null) {
            view.addSelectedDichVu(dichVu);
            view.removeAvailableServiceAt(row);
        }
    }

    private void themChiTietKhamBenh() {
        try {
            if (view.getSelectedBacSi() == null) {
                view.showError("Vui lòng chọn bác sĩ");
                return;
            }
            DateUtil.parseDate(view.getNgayKham());
            KhamBenh khamBenh = view.getSelectedKhamBenh();
            if (khamBenh == null) {
                view.showError("Vui lòng chọn bệnh nhân");
                return;
            }
            if (ValidationUtil.isBlank(view.getKetLuan())) {
                view.showError("Kết luận không được rỗng");
                return;
            }
            if (view.getSelectedServiceCount() == 0) {
                view.showError("Vui lòng chọn ít nhất một dịch vụ");
                return;
            }

            List<ThuPhi> thuPhis = view.getSelectedThuPhiData(khamBenh.getMaKB());
            boolean success = khamBenhModel.themChiTietKhamBenh(khamBenh.getMaKB(), view.getKetLuan(), thuPhis);
            if (success) {
                view.showMessage("Thêm chi tiết khám bệnh thành công");
                view.clearDetailFields();
                loadDichVu();
            } else {
                view.showError("Thêm chi tiết khám bệnh không thành công");
            }
        } catch (DateTimeParseException ex) {
            view.showError("Ngày khám phải đúng định dạng yyyy-MM-dd");
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
        }
    }
}
