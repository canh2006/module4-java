
    

package com.barbershop.module4_quanlylichhen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class LichHenform extends JFrame {

    // Các ô nhập thông tin
    JTextField txtMaLichHen;
    JTextField txtNgayHen;
    JTextField txtGioBatDau;
    JTextField txtGioKetThuc;
    JTextField txtGhiChu;
    JTextField txtTimKiem;

    // Các danh sách lựa chọn
    JComboBox<String> cboKhachHang;
    JComboBox<String> cboNhanVien;
    JComboBox<String> cboDichVu;
    JComboBox<String> cboTrangThai;

    // Bảng danh sách lịch hẹn
    JTable table;
    DefaultTableModel model;

    public LichHenform() {

        setTitle("QUẢN LÝ LỊCH HẸN - TIỆM CẮT TÓC VÀ SPA");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tiêu đề
        JLabel lblTieuDe = new JLabel(
                "QUẢN LÝ LỊCH HẸN",
                JLabel.CENTER
        );

        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 25));

        // Panel nhập thông tin
        JPanel panelNhap = new JPanel(new GridLayout(5, 4, 10, 10));

        panelNhap.setBorder(
                BorderFactory.createTitledBorder("Thông tin lịch hẹn")
        );

        // Tạo các ô nhập
        txtMaLichHen = new JTextField();
        txtMaLichHen.setEditable(false);

        txtNgayHen = new JTextField();
        txtGioBatDau = new JTextField();
        txtGioKetThuc = new JTextField();
        txtGhiChu = new JTextField();

        // Tạo ComboBox
        cboKhachHang = new JComboBox<>();
        cboNhanVien = new JComboBox<>();
        cboDichVu = new JComboBox<>();

        cboTrangThai = new JComboBox<>();

       cboTrangThai.addItem("Chờ xác nhận");
cboTrangThai.addItem("Đã xác nhận");
cboTrangThai.addItem("Hoàn thành");
cboTrangThai.addItem("Đã hủy");
        // Thêm các trường vào panel
        panelNhap.add(new JLabel("Mã lịch hẹn:"));
        panelNhap.add(txtMaLichHen);

        panelNhap.add(new JLabel("Khách hàng:"));
        panelNhap.add(cboKhachHang);

        panelNhap.add(new JLabel("Nhân viên:"));
        panelNhap.add(cboNhanVien);

        panelNhap.add(new JLabel("Dịch vụ:"));
        panelNhap.add(cboDichVu);

        panelNhap.add(new JLabel("Ngày hẹn (yyyy-mm-dd):"));
        panelNhap.add(txtNgayHen);

        panelNhap.add(new JLabel("Giờ bắt đầu (HH:mm):"));
        panelNhap.add(txtGioBatDau);

        panelNhap.add(new JLabel("Giờ kết thúc (HH:mm):"));
        panelNhap.add(txtGioKetThuc);

        panelNhap.add(new JLabel("Trạng thái:"));
        panelNhap.add(cboTrangThai);

        panelNhap.add(new JLabel("Ghi chú:"));
        panelNhap.add(txtGhiChu);

        // Các nút chức năng
        JButton btnThêm = new JButton("Thêm");
        JButton btnSửa = new JButton("Sửa");
        JButton btnHuy = new JButton("Hủy lịch");
        JButton btnDatLai = new JButton("Đặt lại");
        JButton btnLichSu = new JButton("Lịch sử");

        JPanel panelNut = new JPanel();

        panelNut.add(btnThêm);
        panelNut.add(btnSửa);
        panelNut.add(btnHuy);
        panelNut.add(btnDatLai);
        panelNut.add(btnLichSu);

        // Panel phía trên
        JPanel panelTren = new JPanel(new BorderLayout());

        panelTren.add(panelNhap, BorderLayout.CENTER);
        panelTren.add(panelNut, BorderLayout.SOUTH);

        // Tạo bảng
        String[] columns = {
            "Mã lịch hẹn",
            "Khách hàng",
            "Nhân viên",
            "Dịch vụ",
            "Ngày hẹn",
            "Giờ bắt đầu",
            "Giờ kết thúc",
            "Trạng thái"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        table.getSelectionModel().addListSelectionListener(evt -> {

    if (!evt.getValueIsAdjusting()) {

        int row = table.getSelectedRow();

        if (row >= 0) {

            String maLichHen = table.getValueAt(row, 0).toString();

            hienThiThongTinLichHen(maLichHen);

        }
    }
});
        JPanel panelBang = new JPanel(new BorderLayout());

        panelBang.setBorder(
                BorderFactory.createTitledBorder("Danh sách lịch hẹn")
        );

        panelBang.add(scrollPane, BorderLayout.CENTER);

        // Tìm kiếm
        JPanel panelTimKiem = new JPanel();

        txtTimKiem = new JTextField(20);

        JButton btnTimKiem = new JButton("Tìm kiếm");
        JButton btnLamMoi = new JButton("Làm mới");

        panelTimKiem.add(new JLabel("Mã lịch hẹn:"));
        panelTimKiem.add(txtTimKiem);
        panelTimKiem.add(btnTimKiem);
        panelTimKiem.add(btnLamMoi);

        panelBang.add(panelTimKiem, BorderLayout.SOUTH);

        // Ghép giao diện
        add(lblTieuDe, BorderLayout.NORTH);
        add(panelTren, BorderLayout.CENTER);
        add(panelBang, BorderLayout.SOUTH);

        // Sự kiện nút Thêm
        btnThêm.addActionListener(e -> themLichHen());
        // Sự kiện nút Tìm kiếm
        btnTimKiem.addActionListener(e -> timKiemLichHen());

        // Sự kiện nút Đặt lại
        btnDatLai.addActionListener(e -> datLai());
        // Sự kiện nút Sửa
btnSửa.addActionListener(e -> suaLichHen());

// Sự kiện nút Hủy
btnHuy.addActionListener(e -> huyLichHen());

// Sự kiện nút Làm mới
btnLamMoi.addActionListener(e -> {
    txtTimKiem.setText("");
    datLai();
    loadTable();
});
btnLichSu.addActionListener(e -> xemLichSuKhachHang());
        loadKhachHang();
        loadNhanVien();
        loadDichVu();

        // Tải dữ liệu khi mở giao diện
        loadData();
        loadTable();
 
    }

    // ==================================
    // 1. TẢI KHÁCH HÀNG, NHÂN VIÊN, DỊCH VỤ
    // ==================================

    private void loadData() {
    loadTable();
}
    
private void timKiemLichHen() {

    String tuKhoa = txtTimKiem.getText().trim();

    String sql = "SELECT lh.MaLichHen, "
            + "kh.HoTen AS KhachHang, "
            + "nv.HoTen AS NhanVien, "
            + "dv.TenDichVu AS DichVu, "
            + "lh.NgayHen, "
            + "lh.GioBatDau, "
            + "lh.GioKetThuc, "
            + "lh.TrangThai "
            + "FROM LichHen lh "
            + "JOIN KhachHang kh ON lh.MaKhachHang = kh.MaKhachHang "
            + "JOIN NhanVien nv ON lh.MaNhanVien = nv.MaNhanVien "
            + "JOIN ChiTietLichHen ct ON lh.MaLichHen = ct.MaLichHen "
            + "JOIN DichVu dv ON ct.MaDichVu = dv.MaDichVu "
            + "WHERE CAST(lh.MaLichHen AS CHAR) LIKE ? "
            + "OR kh.HoTen LIKE ? "
            + "OR CAST(lh.MaKhachHang AS CHAR) LIKE ? "
            + "OR nv.HoTen LIKE ? "
            + "OR CAST(lh.MaNhanVien AS CHAR) LIKE ? "
            + "OR lh.TrangThai LIKE ? "
            + "ORDER BY lh.MaLichHen DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        String key = "%" + tuKhoa + "%";

        for (int i = 1; i <= 6; i++) {
            ps.setString(i, key);
        }

        ResultSet rs = ps.executeQuery();

        model = new DefaultTableModel(
                new String[]{
                    "Mã lịch hẹn",
                    "Khách hàng",
                    "Nhân viên",
                    "Dịch vụ",
                    "Ngày hẹn",
                    "Giờ bắt đầu",
                    "Giờ kết thúc",
                    "Trạng thái"
                }, 0
        );

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getInt("MaLichHen"),
                rs.getString("KhachHang"),
                rs.getString("NhanVien"),
                rs.getString("DichVu"),
                rs.getDate("NgayHen"),
                rs.getTime("GioBatDau"),
                rs.getTime("GioKetThuc"),
                rs.getString("TrangThai")
            });
        }

        table.setModel(model);

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không tìm thấy lịch hẹn!"
            );
        }

        rs.close();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Lỗi tìm kiếm: " + e.getMessage()
        );
    }
}

    private void chonComboTheoMa(JComboBox<String> combo, String ma) {

    if (ma == null) {
        combo.setSelectedIndex(-1);
        return;
    }

    for (int i = 0; i < combo.getItemCount(); i++) {

        String item = combo.getItemAt(i);

        if (item.startsWith(ma + " - ")) {

            combo.setSelectedIndex(i);
            return;
        }
    }

    combo.setSelectedIndex(-1);
}
private void hienThiThongTinLichHen(String maLichHen) {

    try {

        Connection conn = DBConnection.getConnection();

        String sql = "SELECT lh.MaLichHen, lh.MaKhachHang, "
                + "lh.MaNhanVien, ct.MaDichVu, "
                + "lh.NgayHen, lh.GioBatDau, "
                + "lh.GioKetThuc, lh.TrangThai, lh.GhiChu "
                + "FROM LichHen lh "
                + "LEFT JOIN ChiTietLichHen ct "
                + "ON lh.MaLichHen = ct.MaLichHen "
                + "WHERE lh.MaLichHen = ?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, maLichHen);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            txtMaLichHen.setText(rs.getString("MaLichHen"));

            chonComboTheoMa(
                    cboKhachHang,
                    rs.getString("MaKhachHang")
            );

            chonComboTheoMa(
                    cboNhanVien,
                    rs.getString("MaNhanVien")
            );

            chonComboTheoMa(
                    cboDichVu,
                    rs.getString("MaDichVu")
            );

            txtNgayHen.setText(rs.getString("NgayHen"));

            txtGioBatDau.setText(rs.getString("GioBatDau"));

            txtGioKetThuc.setText(rs.getString("GioKetThuc"));

            cboTrangThai.setSelectedItem(rs.getString("TrangThai"));

            txtGhiChu.setText(rs.getString("GhiChu"));
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this, e.getMessage());

    }
}
    // Sửa thông tin lịch hẹn
private void suaLichHen() {
    if (!kiemTraDuLieu()) {
    return;
}

    if (txtMaLichHen.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn lịch hẹn cần sửa!");
        return;
    }

    try {

        int maLichHen = Integer.parseInt(
                txtMaLichHen.getText().trim());

        int maKhachHang = layMaTuCombo(cboKhachHang);
        int maNhanVien = layMaTuCombo(cboNhanVien);
        int maDichVu = layMaTuCombo(cboDichVu);

        String ngayHen = txtNgayHen.getText().trim();
        String gioBatDau = txtGioBatDau.getText().trim();
        String gioKetThuc = txtGioKetThuc.getText().trim();
        String trangThai = cboTrangThai.getSelectedItem().toString();
        String ghiChu = txtGhiChu.getText().trim();
        if (kiemTraTrungLich(
        maNhanVien,
        ngayHen,
        gioBatDau,
        gioKetThuc,
        maLichHen)) {

    return;
}

        Connection conn = DBConnection.getConnection();

        try {

            conn.setAutoCommit(false);

            // Lấy đơn giá dịch vụ
            String sqlGia = "SELECT DonGia FROM DichVu WHERE MaDichVu = ?";

            PreparedStatement psGia = conn.prepareStatement(sqlGia);

            psGia.setInt(1, maDichVu);

            ResultSet rsGia = psGia.executeQuery();

            if (!rsGia.next()) {
                throw new Exception("Không tìm thấy dịch vụ!");
            }

            double donGia = rsGia.getDouble("DonGia");

            rsGia.close();
            psGia.close();

            // Cập nhật lịch hẹn
            String sql = "UPDATE LichHen SET "
                    + "MaKhachHang = ?, "
                    + "MaNhanVien = ?, "
                    + "NgayHen = ?, "
                    + "GioBatDau = ?, "
                    + "GioKetThuc = ?, "
                    + "TrangThai = ?, "
                    + "GhiChu = ? "
                    + "WHERE MaLichHen = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, maKhachHang);
            ps.setInt(2, maNhanVien);
            ps.setString(3, ngayHen);
            ps.setString(4, gioBatDau);
            ps.setString(5, gioKetThuc);
            ps.setString(6, trangThai);
            ps.setString(7, ghiChu);
            ps.setInt(8, maLichHen);

            int ketQua = ps.executeUpdate();

            ps.close();

            if (ketQua == 0) {
                throw new Exception("Không tìm thấy lịch hẹn!");
            }

            // Cập nhật dịch vụ trong ChiTietLichHen
            String sqlChiTiet =
                    "UPDATE ChiTietLichHen "
                    + "SET MaDichVu = ?, DonGia = ? "
                    + "WHERE MaLichHen = ?";

            PreparedStatement psChiTiet =
                    conn.prepareStatement(sqlChiTiet);

            psChiTiet.setInt(1, maDichVu);
            psChiTiet.setDouble(2, donGia);
            psChiTiet.setInt(3, maLichHen);

            int soDong = psChiTiet.executeUpdate();

            psChiTiet.close();

            // Nếu chưa có chi tiết thì thêm mới
            if (soDong == 0) {

                String sqlThêmChiTiet =
                        "INSERT INTO ChiTietLichHen "
                        + "(MaLichHen, MaDichVu, DonGia) "
                        + "VALUES (?, ?, ?)";

                PreparedStatement psThêm =
                        conn.prepareStatement(sqlThêmChiTiet);

                psThêm.setInt(1, maLichHen);
                psThêm.setInt(2, maDichVu);
                psThêm.setDouble(3, donGia);

                psThêm.executeUpdate();

                psThêm.close();
            }

            conn.commit();

            JOptionPane.showMessageDialog(this,
                    "Cập nhật lịch hẹn thành công!");

        } catch (Exception e) {

            conn.rollback();
            throw e;

        } finally {

            conn.setAutoCommit(true);
            conn.close();
        }

        loadData();
        loadTable();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "Lỗi: " + e.getMessage());
    }
}
private void huyLichHen() {

    int row = table.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn lịch hẹn cần hủy!");
        return;
    }

    String maLichHen = table.getValueAt(row, 0).toString();

    int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn hủy lịch hẹn này?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        Connection conn = DBConnection.getConnection();

        String sql = "UPDATE LichHen SET TrangThai = ? WHERE MaLichHen = ?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, "Đã hủy");
        ps.setString(2, maLichHen);

        ps.executeUpdate();

        JOptionPane.showMessageDialog(this,
                "Hủy lịch hẹn thành công!");

        ps.close();
        conn.close();

        loadData();
        loadTable();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

private boolean kiemTraDuLieu() {

    // Kiểm tra khách hàng
    if (cboKhachHang.getSelectedIndex() == -1) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn khách hàng!");
        return false;
    }

    // Kiểm tra nhân viên
    if (cboNhanVien.getSelectedIndex() == -1) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn nhân viên!");
        return false;
    }

    // Kiểm tra dịch vụ
    if (cboDichVu.getSelectedIndex() == -1) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn dịch vụ!");
        return false;
    }

    // Kiểm tra ngày hẹn
    if (txtNgayHen.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập ngày hẹn!");
        return false;
    }

    // Kiểm tra giờ bắt đầu
    if (txtGioBatDau.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập giờ bắt đầu!");
        return false;
    }

    // Kiểm tra giờ kết thúc
    if (txtGioKetThuc.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập giờ kết thúc!");
        return false;
    }

    try {

        java.sql.Date ngay = java.sql.Date.valueOf(
                txtNgayHen.getText().trim()
        );

        String gioBD = txtGioBatDau.getText().trim();
        String gioKT = txtGioKetThuc.getText().trim();

        if (gioBD.length() == 5) {
            gioBD += ":00";
        }

        if (gioKT.length() == 5) {
            gioKT += ":00";
        }

        java.sql.Time batDau = java.sql.Time.valueOf(gioBD);
        java.sql.Time ketThuc = java.sql.Time.valueOf(gioKT);

        if (!batDau.before(ketThuc)) {
            JOptionPane.showMessageDialog(this,
                    "Giờ kết thúc phải sau giờ bắt đầu!");
            return false;
        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "Ngày hoặc giờ không đúng định dạng!");

        return false;
    }

    return true;
}
private boolean kiemTraTrungLich(int maNhanVien,
                                 String ngayHen,
                                 String gioBatDau,
                                 String gioKetThuc,
                                 int maLichHen) {

    String sql = "SELECT COUNT(*) FROM LichHen "
               + "WHERE MaNhanVien = ? "
               + "AND NgayHen = ? "
               + "AND TrangThai NOT IN ('Đã hủy', 'Da huy') "
               + "AND GioBatDau < ? "
               + "AND GioKetThuc > ?";

    // Nếu đang sửa lịch hẹn thì bỏ qua chính lịch đó
    if (maLichHen > 0) {
        sql += " AND MaLichHen <> ?";
    }

    try {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, maNhanVien);
        ps.setDate(2, java.sql.Date.valueOf(ngayHen));
        ps.setTime(3, java.sql.Time.valueOf(
            gioKetThuc.length() == 5 ? gioKetThuc + ":00" : gioKetThuc
        ));
        ps.setTime(4, java.sql.Time.valueOf(
            gioBatDau.length() == 5 ? gioBatDau + ":00" : gioBatDau
        ));

        if (maLichHen > 0) {
            ps.setInt(5, maLichHen);
        }

        ResultSet rs = ps.executeQuery();

        if (rs.next() && rs.getInt(1) > 0) {
            JOptionPane.showMessageDialog(
                this,
                "Nhân viên đã có lịch hẹn trong khoảng thời gian này!",
                "Trùng lịch",
                JOptionPane.WARNING_MESSAGE
            );

            rs.close();
            ps.close();
            conn.close();

            return true;
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
        return true;
    }

    return false;
}

    

    // ==================================
    // 2. THEM LICH HEN VAO MYSQL
    // ==================================

    private void themLichHen() {
        if (!kiemTraDuLieu()) {
    return;
}

        // Kiểm tra lựa chọn
       // Kiểm tra lựa chọn
if (cboKhachHang.getSelectedIndex() == -1
        || cboNhanVien.getSelectedIndex() == -1
        || cboDichVu.getSelectedIndex() == -1) {

    JOptionPane.showMessageDialog(
            this,
            "Vui lòng chọn khách hàng, nhân viên và dịch vụ!"
    );

    return;
}

        try {

            // Lấy mã khách hàng
            int maKH = Integer.parseInt(
                    cboKhachHang.getSelectedItem()
                            .toString().split(" - ")[0]
            );

            // Lấy mã nhân viên
            int maNV = Integer.parseInt(
                    cboNhanVien.getSelectedItem()
                            .toString().split(" - ")[0]
            );

            // Lấy mã dịch vụ
            int maDV = Integer.parseInt(
                    cboDichVu.getSelectedItem()
                            .toString().split(" - ")[0]
            );

            // Lấy ngày hẹn
            java.sql.Date ngayHen = java.sql.Date.valueOf(
                    txtNgayHen.getText().trim()
            );

            // Lấy giờ bắt đầu
            String gioBD = txtGioBatDau.getText().trim();
           

            if (gioBD.length() == 5) {
                gioBD = gioBD + ":00";
            }

            java.sql.Time batDau = java.sql.Time.valueOf(gioBD);

            // Lấy giờ kết thúc
            String gioKT = txtGioKetThuc.getText().trim();

            if (gioKT.length() == 5) {
                gioKT = gioKT + ":00";
            }

            java.sql.Time ketThuc = java.sql.Time.valueOf(gioKT);

            // Kiểm tra thời gian
            if (!batDau.before(ketThuc)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Giờ kết thúc phải sau giờ bắt đầu!"
                );

                return;
            }
            // Kiểm tra nhân viên có bị trùng lịch không
if (kiemTraTrungLich(
        maNV,
        ngayHen.toString(),
        gioBD,
        gioKT,
        0)) {

    return;
}
           
    

            // Kết nối database
            Connection conn = DBConnection.getConnection();

            if (conn == null) {
                return;
            }

            conn.setAutoCommit(false);

            try {

                // Thêm vào bảng LichHen
                String sql = "INSERT INTO LichHen "
                        + "(MaKhachHang, MaNhanVien, NgayHen, "
                        + "GioBatDau, GioKetThuc, TrangThai, GhiChu) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?)";

                int maLichHen;

                try (PreparedStatement ps = conn.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, maKH);
                    ps.setInt(2, maNV);
                    ps.setDate(3, ngayHen);
                    ps.setTime(4, batDau);
                    ps.setTime(5, ketThuc);
                    ps.setString(6, cboTrangThai.getSelectedItem().toString());
                    ps.setString(7, txtGhiChu.getText());

                    ps.executeUpdate();

                    // Lấy mã lịch hẹn vừa tạo
                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Không lấy được mã lịch hẹn!"
                            );
                        }

                        maLichHen = rs.getInt(1);
                    }
                }

                // Thêm dịch vụ vào ChiTietLichHen
                String sqlCT = "INSERT INTO ChiTietLichHen "
                        + "(MaLichHen, MaDichVu, DonGia) "
                        + "SELECT ?, MaDichVu, DonGia "
                        + "FROM DichVu WHERE MaDichVu = ?";

                try (PreparedStatement psCT = conn.prepareStatement(sqlCT)) {

                    psCT.setInt(1, maLichHen);
                    psCT.setInt(2, maDV);

                    int soDong = psCT.executeUpdate();

                    if (soDong == 0) {
                        throw new SQLException(
                                "Không tìm thấy dịch vụ!"
                        );
                    }
                }

                // Lưu dữ liệu
                conn.commit();

                txtMaLichHen.setText(String.valueOf(maLichHen));

                JOptionPane.showMessageDialog(
                        this,
                        "Thêm lịch hẹn thành công!"
                );
                loadData();

                // Cập nhật lại bảng
                loadTable();

                // Xóa các ô nhập
                datLai();

            } catch (SQLException e) {

                conn.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "Lỗi khi thêm lịch hẹn: " + e.getMessage()
                );

            } finally {

                conn.setAutoCommit(true);
                conn.close();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Dữ liệu không hợp lệ: " + e.getMessage()
            );
        }
    }

    // ==================================
    // 3. HIỂN THỊ DANH SÁCH LỊCH HẸN
    // ==================================

    private void loadTable() {

        model.setRowCount(0);

        String sql = "SELECT lh.MaLichHen, kh.HoTen AS KhachHang, "
                + "nv.HoTen AS NhanVien, dv.TenDichVu AS DichVu, "
                + "lh.NgayHen, lh.GioBatDau, lh.GioKetThuc, "
                + "lh.TrangThai "
                + "FROM LichHen lh "
                + "JOIN KhachHang kh ON lh.MaKhachHang = kh.MaKhachHang "
                + "JOIN NhanVien nv ON lh.MaNhanVien = nv.MaNhanVien "
                + "JOIN ChiTietLichHen ct ON lh.MaLichHen = ct.MaLichHen "
                + "JOIN DichVu dv ON ct.MaDichVu = dv.MaDichVu "
                + "ORDER BY lh.MaLichHen DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt("MaLichHen"),
                        rs.getString("KhachHang"),
                        rs.getString("NhanVien"),
                        rs.getString("DichVu"),
                        rs.getDate("NgayHen"),
                        rs.getTime("GioBatDau"),
                        rs.getTime("GioKetThuc"),
                        rs.getString("TrangThai")
                    });
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi hiển thị lịch hẹn: " + e.getMessage()
            );
        }
    }

    // ==================================
    // 4. ĐẶT LẠI CÁC Ô NHẬP
    // ==================================

    private void datLai() {

        txtMaLichHen.setText("");
        txtNgayHen.setText("");
        txtGioBatDau.setText("");
        txtGioKetThuc.setText("");
        txtGhiChu.setText("");

        cboKhachHang.setSelectedIndex(0);
        cboNhanVien.setSelectedIndex(0);
        cboDichVu.setSelectedIndex(0);
        cboTrangThai.setSelectedIndex(0);
    }
    private int layMaTuCombo(JComboBox<String> combo) {

    String item = (String) combo.getSelectedItem();

    if (item == null) {
        throw new IllegalArgumentException("Vui lòng chọn dữ liệu!");
    }

    String ma = item.split(" - ")[0];

    return Integer.parseInt(ma);
}
    private void loadKhachHang() {

    try {
        Connection conn = DBConnection.getConnection();

        String sql = "SELECT * FROM KhachHang";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        cboKhachHang.removeAllItems();

        while (rs.next()) {

            int ma = rs.getInt("MaKhachHang");
            String ten = rs.getString("HoTen");

            cboKhachHang.addItem(ma + " - " + ten);
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
    private void loadNhanVien() {

    try {
        Connection conn = DBConnection.getConnection();

        String sql = "SELECT * FROM NhanVien";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        cboNhanVien.removeAllItems();

        while (rs.next()) {

            int ma = rs.getInt("MaNhanVien");
            String ten = rs.getString("HoTen");

            cboNhanVien.addItem(ma + " - " + ten);
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
    private void loadDichVu() {

    try {
        Connection conn = DBConnection.getConnection();

        String sql = "SELECT * FROM DichVu";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        cboDichVu.removeAllItems();

        while (rs.next()) {

            int ma = rs.getInt("MaDichVu");
            String ten = rs.getString("TenDichVu");

            cboDichVu.addItem(ma + " - " + ten);
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
    private void xemLichSuKhachHang() {

    if (cboKhachHang.getSelectedIndex() == -1) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn khách hàng!");
        return;
    }

    int maKH = layMaTuCombo(cboKhachHang);

    String sql = "SELECT lh.MaLichHen, "
            + "nv.HoTen AS NhanVien, "
            + "dv.TenDichVu AS DichVu, "
            + "lh.NgayHen, "
            + "lh.GioBatDau, "
            + "lh.GioKetThuc, "
            + "lh.TrangThai "
            + "FROM LichHen lh "
            + "JOIN NhanVien nv ON lh.MaNhanVien = nv.MaNhanVien "
            + "LEFT JOIN ChiTietLichHen ct "
            + "ON lh.MaLichHen = ct.MaLichHen "
            + "LEFT JOIN DichVu dv ON ct.MaDichVu = dv.MaDichVu "
            + "WHERE lh.MaKhachHang = ? "
            + "ORDER BY lh.NgayHen DESC";

    String[] columns = {
        "Mã lịch hẹn",
        "Nhân viên",
        "Dịch vụ",
        "Ngày hẹn",
        "Giờ bắt đầu",
        "Giờ kết thúc",
        "Trạng thái"
    };

    DefaultTableModel lichSuModel =
            new DefaultTableModel(columns, 0);

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, maKH);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                lichSuModel.addRow(new Object[]{
                    rs.getInt("MaLichHen"),
                    rs.getString("NhanVien"),
                    rs.getString("DichVu"),
                    rs.getDate("NgayHen"),
                    rs.getTime("GioBatDau"),
                    rs.getTime("GioKetThuc"),
                    rs.getString("TrangThai")
                });
            }
        }

        if (lichSuModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Khách hàng chưa có lịch hẹn nào!");
            return;
        }

        JTable bangLichSu = new JTable(lichSuModel);

        JScrollPane scrollPane = new JScrollPane(bangLichSu);

        scrollPane.setPreferredSize(new Dimension(750, 300));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Lịch sử đặt lịch của khách hàng",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "Lỗi xem lịch sử: " + e.getMessage());
    }
}


}
