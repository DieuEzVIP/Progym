package app_gymm;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

public class DoanhThu extends javax.swing.JFrame {
    
    private static final Logger logger = Logger.getLogger(DoanhThu.class.getName());

    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelTien;
    private javax.swing.JPanel jPanel1;

    public DoanhThu() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabelTien = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 0, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); 
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Tổng doanh thu");

        jLabelTien.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabelTien.setForeground(new java.awt.Color(255, 255, 0));
        jLabelTien.setText("0 VNĐ"); // mặc định

        // dùng GroupLayout để bố trí giao diện
        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTien, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE))
                .addContainerGap(200, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(192, 192, 192)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabelTien)
                .addContainerGap(150, Short.MAX_VALUE))
        );

        // layout tổng của frame
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null); // căn giữa màn hình
    }

    // Hàm cập nhật doanh thu
    public void capNhatDoanhThu(int tongTien) {
        jLabelTien.setText(tongTien + " VNĐ");
    }

    // chạy thử
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DoanhThu dt = new DoanhThu();
            dt.capNhatDoanhThu(3600000); // test với số tiền mẫu
            dt.setVisible(true);
        });
    }
}
