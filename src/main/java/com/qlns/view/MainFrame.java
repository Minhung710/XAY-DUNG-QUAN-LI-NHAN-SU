
package com.qlns.view;

import com.qlns.dao.NhanVienDAO;
import com.qlns.model.NhanVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class MainFrame extends JFrame {

    private JTextField txtMaNV;
    private JTextField txtHoTen;
    private JComboBox<String> cboGioiTinh;
    private JTextField txtNgaySinh;
    private JTextField txtEmail;
    private JTextField txtSDT;
    private JTextField txtPhongBan;
    private JTextField txtChucVu;
    private JTextField txtLuong;
    private JTextField txtTimKiem;

    private JTable table;
    private DefaultTableModel model;

    private NhanVienDAO dao = new NhanVienDAO();

    public MainFrame() {

        setTitle("PHAN MEM QUAN LY NHAN SU");

        setSize(1150, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        taoGiaoDien();

        loadData();
    }

    // TAO GIAO DIEN
    private void taoGiaoDien() {

        // TIEU DE
        JLabel lblTitle = new JLabel(
            "QUAN LY NHAN SU",
            SwingConstants.CENTER
        );

        lblTitle.setFont(new Font("Arial", Font.BOLD, 26));

        lblTitle.setForeground(new Color(25, 80, 150));

        add(lblTitle, BorderLayout.NORTH);

        // FORM NHAP DU LIEU
        JPanel form = new JPanel(new GridLayout(5, 4, 10, 10));

        form.setBorder(
            BorderFactory.createTitledBorder("Thong tin nhan vien")
        );

        txtMaNV = new JTextField();
        txtHoTen = new JTextField();

        cboGioiTinh = new JComboBox<>(
            new String[]{"Nam", "Nu", "Khac"}
        );

        txtNgaySinh = new JTextField();
        txtEmail = new JTextField();
        txtSDT = new JTextField();
        txtPhongBan = new JTextField();
        txtChucVu = new JTextField();
        txtLuong = new JTextField();

        form.add(new JLabel("Ma nhan vien:"));
        form.add(txtMaNV);

        form.add(new JLabel("Ho ten:"));
        form.add(txtHoTen);

        form.add(new JLabel("Gioi tinh:"));
        form.add(cboGioiTinh);

        form.add(new JLabel("Ngay sinh (yyyy-MM-dd):"));
        form.add(txtNgaySinh);

        form.add(new JLabel("Email:"));
        form.add(txtEmail);

        form.add(new JLabel("So dien thoai:"));
        form.add(txtSDT);

        form.add(new JLabel("Phong ban:"));
        form.add(txtPhongBan);

        form.add(new JLabel("Chuc vu:"));
        form.add(txtChucVu);

        form.add(new JLabel("Luong:"));
        form.add(txtLuong);

        form.add(new JLabel(""));
        form.add(new JLabel(""));

        // KHU VUC TREN
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(lblTitle, BorderLayout.NORTH);

        topPanel.add(form, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // BANG NHAN VIEN
        String[] columns = {
            "Ma NV",
            "Ho ten",
            "Gioi tinh",
            "Ngay sinh",
            "Email",
            "So dien thoai",
            "Phong ban",
            "Chuc vu",
            "Luong"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(25);

        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Danh sach nhan vien")
        );

        add(scrollPane, BorderLayout.CENTER);

        // KHU VUC NUT CHUC NANG
        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 12)
        );

        JButton btnThem = new JButton("Them");
        JButton btnSua = new JButton("Sua");
        JButton btnXoa = new JButton("Xoa");
        JButton btnLamMoi = new JButton("Lam moi");
        JButton btnTimKiem = new JButton("Tim kiem");

        txtTimKiem = new JTextField(15);

        bottomPanel.add(btnThem);
        bottomPanel.add(btnSua);
        bottomPanel.add(btnXoa);
        bottomPanel.add(btnLamMoi);

        bottomPanel.add(new JLabel("Tim kiem:"));
        bottomPanel.add(txtTimKiem);
        bottomPanel.add(btnTimKiem);

        add(bottomPanel, BorderLayout.SOUTH);

        // SU KIEN CAC NUT
        btnThem.addActionListener(e -> themNhanVien());

        btnSua.addActionListener(e -> suaNhanVien());

        btnXoa.addActionListener(e -> xoaNhanVien());

        btnLamMoi.addActionListener(e -> lamMoi());

        btnTimKiem.addActionListener(e -> timKiem());

        // CHON DONG TRONG BANG
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() != -1) {

                hienThiLenForm();
            }
        });
    }

    // DOC DU LIEU TU FORM
    private NhanVien docForm() {

        String maNV = txtMaNV.getText().trim();

        String hoTen = txtHoTen.getText().trim();

        String gioiTinh =
            cboGioiTinh.getSelectedItem().toString();

        String ngaySinhText =
            txtNgaySinh.getText().trim();

        LocalDate ngaySinh = null;

        if (!ngaySinhText.isEmpty()) {
            ngaySinh = LocalDate.parse(ngaySinhText);
        }

        String email = txtEmail.getText().trim();

        String sdt = txtSDT.getText().trim();

        String phongBan = txtPhongBan.getText().trim();

        String chucVu = txtChucVu.getText().trim();

        BigDecimal luong = new BigDecimal(
            txtLuong.getText().trim()
        );

        if (maNV.isEmpty() || hoTen.isEmpty()) {
            throw new IllegalArgumentException(
                "Ma nhan vien va ho ten khong duoc de trong!"
            );
        }

        if (luong.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Luong khong duoc la so am!"
            );
        }

        return new NhanVien(
            maNV,
            hoTen,
            gioiTinh,
            ngaySinh,
            email,
            sdt,
            phongBan,
            chucVu,
            luong
        );
    }

    // 1. THEM NHAN VIEN
    private void themNhanVien() {

        try {

            NhanVien nv = docForm();

            if (dao.insert(nv)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Them nhan vien thanh cong!"
                );

                loadData();

                lamMoi();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Them nhan vien that bai!"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Du lieu khong hop le: " + e.getMessage()
            );
        }
    }

    // 2. SUA NHAN VIEN
    private void suaNhanVien() {

        if (table.getSelectedRow() == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Vui long chon nhan vien can sua!"
            );

            return;
        }

        try {

            NhanVien nv = docForm();

            if (dao.update(nv)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Cap nhat thanh cong!"
                );

                loadData();

                lamMoi();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Cap nhat that bai!"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Du lieu khong hop le: " + e.getMessage()
            );
        }
    }

    // 3. XOA NHAN VIEN
    private void xoaNhanVien() {

        if (table.getSelectedRow() == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Vui long chon nhan vien can xoa!"
            );

            return;
        }

        String maNV = txtMaNV.getText().trim();

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Ban co chac chan muon xoa nhan vien " + maNV + "?",
            "Xac nhan",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (dao.delete(maNV)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Xoa nhan vien thanh cong!"
                );

                loadData();

                lamMoi();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Xoa that bai!"
                );
            }
        }
    }

    // 4. TIM KIEM NHAN VIEN
    private void timKiem() {

        String keyword = txtTimKiem.getText().trim();

        List<NhanVien> list = dao.search(keyword);

        hienThiBang(list);
    }

    // 5. HIEN THI DU LIEU
    private void loadData() {

        List<NhanVien> list = dao.getAll();

        hienThiBang(list);
    }

    private void hienThiBang(List<NhanVien> list) {

        model.setRowCount(0);

        for (NhanVien nv : list) {

            model.addRow(new Object[]{

                nv.getMaNV(),

                nv.getHoTen(),

                nv.getGioiTinh(),

                nv.getNgaySinh(),

                nv.getEmail(),

                nv.getSoDienThoai(),

                nv.getPhongBan(),

                nv.getChucVu(),

                nv.getLuong()
            });
        }
    }

    // 6. HIEN THI THONG TIN LEN FORM
    private void hienThiLenForm() {

        int row = table.getSelectedRow();

        txtMaNV.setText(
            model.getValueAt(row, 0).toString()
        );

        txtHoTen.setText(
            model.getValueAt(row, 1).toString()
        );

        cboGioiTinh.setSelectedItem(
            model.getValueAt(row, 2).toString()
        );

        txtNgaySinh.setText(
            model.getValueAt(row, 3) == null
                ? ""
                : model.getValueAt(row, 3).toString()
        );

        txtEmail.setText(
            model.getValueAt(row, 4).toString()
        );

        txtSDT.setText(
            model.getValueAt(row, 5).toString()
        );

        txtPhongBan.setText(
            model.getValueAt(row, 6).toString()
        );

        txtChucVu.setText(
            model.getValueAt(row, 7).toString()
        );

        txtLuong.setText(
            model.getValueAt(row, 8).toString()
        );
    }

    // 7. LAM MOI FORM
    private void lamMoi() {

        txtMaNV.setText("");
        txtHoTen.setText("");

        cboGioiTinh.setSelectedIndex(0);

        txtNgaySinh.setText("");
        txtEmail.setText("");
        txtSDT.setText("");
        txtPhongBan.setText("");
        txtChucVu.setText("");
        txtLuong.setText("");

        txtTimKiem.setText("");

        table.clearSelection();

        txtMaNV.requestFocus();
    }
}
