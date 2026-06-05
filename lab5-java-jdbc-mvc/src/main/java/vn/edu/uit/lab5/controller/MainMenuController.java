package vn.edu.uit.lab5.controller;

import vn.edu.uit.lab5.view.DatLichKhamView;
import vn.edu.uit.lab5.view.KhamBenhView;
import vn.edu.uit.lab5.view.LoginRegisterView;
import vn.edu.uit.lab5.view.MainMenuView;
import vn.edu.uit.lab5.view.SanPhamView;
import vn.edu.uit.lab5.view.ThanhToanView;
import vn.edu.uit.lab5.view.ThemBenhNhanView;

public class MainMenuController {
    private final MainMenuView view;

    public MainMenuController(MainMenuView view) {
        this.view = view;
        bindEvents();
    }

    private void bindEvents() {
        view.addLoginRegisterListener(e -> {
            LoginRegisterView childView = new LoginRegisterView();
            new LoginRegisterController(childView);
            childView.setVisible(true);
        });
        view.addThemBenhNhanListener(e -> {
            ThemBenhNhanView childView = new ThemBenhNhanView();
            new ThemBenhNhanController(childView);
            childView.setVisible(true);
        });
        view.addDatLichKhamListener(e -> {
            DatLichKhamView childView = new DatLichKhamView();
            new DatLichKhamController(childView);
            childView.setVisible(true);
        });
        view.addKhamBenhListener(e -> {
            KhamBenhView childView = new KhamBenhView();
            new KhamBenhController(childView);
            childView.setVisible(true);
        });
        view.addThanhToanListener(e -> {
            ThanhToanView childView = new ThanhToanView();
            new ThanhToanController(childView);
            childView.setVisible(true);
        });
        view.addSanPhamListener(e -> {
            SanPhamView childView = new SanPhamView();
            new SanPhamController(childView);
            childView.setVisible(true);
        });
    }

    public void show() {
        view.setVisible(true);
    }
}
