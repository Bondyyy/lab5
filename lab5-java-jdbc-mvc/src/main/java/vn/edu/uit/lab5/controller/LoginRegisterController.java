package vn.edu.uit.lab5.controller;

import vn.edu.uit.lab5.model.UserModel;
import vn.edu.uit.lab5.util.ValidationUtil;
import vn.edu.uit.lab5.view.LoginRegisterView;

public class LoginRegisterController {
    private final LoginRegisterView view;
    private final UserModel userModel = new UserModel();

    public LoginRegisterController(LoginRegisterView view) {
        this.view = view;
        bindEvents();
    }

    private void bindEvents() {
        view.addSignInListener(e -> signIn());
        view.addSignUpListener(e -> signUp());
        view.addCancelListener(e -> view.dispose());
    }

    private void signIn() {
        String username = view.getUsername();
        String password = view.getPassword();
        if (ValidationUtil.isBlank(username) || ValidationUtil.isBlank(password)) {
            view.showError("Vui lòng nhập Username và Password");
            return;
        }

        if (userModel.checkLogin(username, password)) {
            view.showMessage("Đăng nhập thành công");
        } else {
            view.showError("Đăng nhập không thành công. Vui lòng nhập lại");
        }
    }

    private void signUp() {
        String username = view.getUsername();
        String password = view.getPassword();
        String confirm = view.getConfirmPassword();

        if (ValidationUtil.isBlank(username)) {
            view.showError("Username không được rỗng");
            return;
        }
        if (!ValidationUtil.hasMaxLength(username, 10)) {
            view.showError("Username tối đa 10 ký tự");
            return;
        }
        if (ValidationUtil.isBlank(password)) {
            view.showError("Password không được rỗng");
            return;
        }
        if (!ValidationUtil.hasMaxLength(password, 20)) {
            view.showError("Password tối đa 20 ký tự");
            return;
        }
        if (!password.equals(confirm)) {
            view.showError("Password và Confirm phải giống nhau");
            return;
        }
        if (userModel.existsUsername(username)) {
            view.showError("Username đã tồn tại");
            return;
        }

        if (userModel.register(username, password)) {
            view.showMessage("Bạn đã đăng ký tài khoản thành công");
            view.clearForm();
        } else {
            view.showError("Đăng ký tài khoản không thành công");
        }
    }
}
