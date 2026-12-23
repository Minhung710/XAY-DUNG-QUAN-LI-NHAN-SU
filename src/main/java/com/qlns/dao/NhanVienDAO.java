
package com.qlns.dao;

import com.qlns.database.DBConnection;
import com.qlns.model.NhanVien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {

    // 1. LAY DANH SACH NHAN VIEN
    public List<NhanVien> getAll() {

        List<NhanVien> list = new ArrayList<>();

        String sql = "SELECT * FROM NhanVien";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return list;

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                NhanVien nv = new NhanVien();

                nv.setMaNV(rs.getString("maNV"));
                nv.setHoTen(rs.getString("hoTen"));
                nv.setGioiTinh(rs.getString("gioiTinh"));

                Date date = rs.getDate("ngaySinh");

                if (date != null) {
                    nv.setNgaySinh(date.toLocalDate());
                }

                nv.setEmail(rs.getString("email"));
                nv.setSoDienThoai(rs.getString("soDienThoai"));
                nv.setPhongBan(rs.getString("phongBan"));
                nv.setChucVu(rs.getString("chucVu"));
                nv.setLuong(rs.getBigDecimal("luong"));

                list.add(nv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // 2. THEM NHAN VIEN
    public boolean insert(NhanVien nv) {

        String sql = "INSERT INTO NhanVien VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getGioiTinh());

            if (nv.getNgaySinh() == null) {
                ps.setNull(4, Types.DATE);
            } else {
                ps.setDate(4, Date.valueOf(nv.getNgaySinh()));
            }

            ps.setString(5, nv.getEmail());
            ps.setString(6, nv.getSoDienThoai());
            ps.setString(7, nv.getPhongBan());
            ps.setString(8, nv.getChucVu());
            ps.setBigDecimal(9, nv.getLuong());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. CAP NHAT NHAN VIEN
    public boolean update(NhanVien nv) {

        String sql = "UPDATE NhanVien SET "
                + "hoTen=?, gioiTinh=?, ngaySinh=?, "
                + "email=?, soDienThoai=?, phongBan=?, "
                + "chucVu=?, luong=? WHERE maNV=?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nv.getHoTen());
            ps.setString(2, nv.getGioiTinh());

            if (nv.getNgaySinh() == null) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(nv.getNgaySinh()));
            }

            ps.setString(4, nv.getEmail());
            ps.setString(5, nv.getSoDienThoai());
            ps.setString(6, nv.getPhongBan());
            ps.setString(7, nv.getChucVu());
            ps.setBigDecimal(8, nv.getLuong());
            ps.setString(9, nv.getMaNV());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. XOA NHAN VIEN
    public boolean delete(String maNV) {

        String sql = "DELETE FROM NhanVien WHERE maNV=?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, maNV);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. TIM KIEM NHAN VIEN
    public List<NhanVien> search(String keyword) {

        List<NhanVien> list = new ArrayList<>();

        String sql = "SELECT * FROM NhanVien "
                   + "WHERE maNV LIKE ? OR hoTen LIKE ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return list;

            PreparedStatement ps = conn.prepareStatement(sql);

            String key = "%" + keyword + "%";

            ps.setString(1, key);
            ps.setString(2, key);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                NhanVien nv = new NhanVien();

                nv.setMaNV(rs.getString("maNV"));
                nv.setHoTen(rs.getString("hoTen"));
                nv.setGioiTinh(rs.getString("gioiTinh"));

                Date date = rs.getDate("ngaySinh");

                if (date != null) {
                    nv.setNgaySinh(date.toLocalDate());
                }

                nv.setEmail(rs.getString("email"));
                nv.setSoDienThoai(rs.getString("soDienThoai"));
                nv.setPhongBan(rs.getString("phongBan"));
                nv.setChucVu(rs.getString("chucVu"));
                nv.setLuong(rs.getBigDecimal("luong"));

                list.add(nv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
