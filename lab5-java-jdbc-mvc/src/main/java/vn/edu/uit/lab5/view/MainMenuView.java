package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainMenuView extends JFrame {
    private final JButton btnLoginRegister = new JButton("Câu 1 - Đăng nhập / Đăng ký");
    private final JButton btnThemBenhNhan = new JButton("Câu 2 - Thêm bệnh nhân");
    private final JButton btnDatLichKham = new JButton("Câu 2 - Đặt lịch khám");
    private final JButton btnKhamBenh = new JButton("Câu 2 - Khám bệnh");
    private final JButton btnThanhToan = new JButton("Câu 2 - Thanh toán khám bệnh");
    private final JButton btnSanPham = new JButton("Câu 3 - Quản lý sản phẩm MVC");

    public MainMenuView() {
        setTitle("Lab 5 - Java Swing JDBC MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 380);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("LAB 5 - JAVA JDBC MVC", SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(18, 16, 10, 16));

        JPanel buttonPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(16, 40, 28, 40));
        buttonPanel.add(btnLoginRegister);
        buttonPanel.add(btnThemBenhNhan);
        buttonPanel.add(btnDatLichKham);
        buttonPanel.add(btnKhamBenh);
        buttonPanel.add(btnThanhToan);
        buttonPanel.add(btnSanPham);

        add(title, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    public void addLoginRegisterListener(ActionListener listener) {
        btnLoginRegister.addActionListener(listener);
    }

    public void addThemBenhNhanListener(ActionListener listener) {
        btnThemBenhNhan.addActionListener(listener);
    }

    public void addDatLichKhamListener(ActionListener listener) {
        btnDatLichKham.addActionListener(listener);
    }

    public void addKhamBenhListener(ActionListener listener) {
        btnKhamBenh.addActionListener(listener);
    }

    public void addThanhToanListener(ActionListener listener) {
        btnThanhToan.addActionListener(listener);
    }

    public void addSanPhamListener(ActionListener listener) {
        btnSanPham.addActionListener(listener);
    }
}
