package com.qlns.view;

import com.qlns.database.DBConnection;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

public class LoginFrame extends JFrame {
    private final JTextField username = new JTextField("root", 22);
    private final JPasswordField password = new JPasswordField(22);
    private final JButton loginButton = new JButton("Đăng nhập");
    private final JLabel status = new JLabel("Nhập tài khoản và mật khẩu MySQL.");

    public LoginFrame() {
        super("Đăng nhập – Quản lý nhân sự");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBorder(new EmptyBorder(26, 32, 24, 32));

        JPanel heading = new JPanel(new GridLayout(0, 1, 0, 6));
        JLabel title = new JLabel("QUẢN LÝ NHÂN SỰ");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(new Color(25, 80, 150));
        heading.add(title);
        heading.add(new JLabel("Đăng nhập vào hệ thống"));
        root.add(heading, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(4, 0, 4, 0);
        c.gridy = 0;
        fields.add(new JLabel("Tài khoản MySQL"), c);
        c.gridy++;
        fields.add(username, c);
        c.gridy++;
        fields.add(new JLabel("Mật khẩu MySQL"), c);
        c.gridy++;
        fields.add(password, c);
        c.gridy++;
        JCheckBox showPassword = new JCheckBox("Hiện mật khẩu");
        char echo = password.getEchoChar();
        showPassword.addActionListener(e -> password.setEchoChar(showPassword.isSelected() ? (char) 0 : echo));
        fields.add(showPassword, c);
        root.add(fields, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.add(status, BorderLayout.NORTH);
        loginButton.setBackground(new Color(25, 80, 150));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(e -> login());
        bottom.add(loginButton, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        setContentPane(root);
        getRootPane().setDefaultButton(loginButton);
        pack();
        setMinimumSize(new Dimension(400, getHeight()));
        setLocationRelativeTo(null);
    }

    private void login() {
        String user = username.getText().trim();
        char[] secret = password.getPassword();
        if (user.isEmpty()) {
            Arrays.fill(secret, '\0');
            status.setText("Vui lòng nhập tài khoản MySQL.");
            username.requestFocusInWindow();
            return;
        }
        loginButton.setEnabled(false);
        username.setEnabled(false);
        password.setEnabled(false);
        status.setForeground(new Color(25, 80, 150));
        status.setText("Đang kết nối MySQL...");
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws SQLException {
                try {
                    DBConnection.login(user, secret);
                    return null;
                } finally {
                    Arrays.fill(secret, '\0');
                }
            }

            @Override
            protected void done() {
                try {
                    get();
                    password.setText("");
                    dispose();
                    new MainFrame().setVisible(true);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    showFailure("Đăng nhập bị gián đoạn.");
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    String message = "Không thể kết nối MySQL. Kiểm tra máy chủ và cơ sở dữ liệu.";
                    if (cause instanceof SQLException sql && sql.getErrorCode() == 1045) {
                        message = "Sai tài khoản hoặc mật khẩu MySQL.";
                    }
                    showFailure(message);
                }
            }
        }.execute();
    }

    private void showFailure(String message) {
        status.setForeground(new Color(170, 40, 40));
        status.setText(message);
        loginButton.setEnabled(true);
        username.setEnabled(true);
        password.setEnabled(true);
        password.setText("");
        password.requestFocusInWindow();
        pack();
    }
}
