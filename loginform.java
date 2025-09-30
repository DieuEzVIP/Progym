package app_gymm;

public class loginform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(loginform.class.getName());

    public loginform() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        jLabelEmail = new javax.swing.JLabel();
        jLabelPassword = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();
        chkShowPass = new javax.swing.JCheckBox();
        btnSignIn = new javax.swing.JButton();
        lblForgot = new javax.swing.JLabel();
        lblSignup = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(230, 255, 250)); // màu xanh nhạt

        jLabelTitle.setFont(new java.awt.Font("Segoe UI", 1, 24));
        jLabelTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitle.setText("Login");

        jLabelEmail.setText("Email");

        jLabelPassword.setText("Password");

        chkShowPass.setText("Show Password");
        chkShowPass.addActionListener(evt -> {
            if(chkShowPass.isSelected()) {
                txtPassword.setEchoChar((char)0); 
            } else {
                txtPassword.setEchoChar('*'); 
            }
        });

        btnSignIn.setBackground(new java.awt.Color(0, 153, 102));
        btnSignIn.setForeground(new java.awt.Color(255, 255, 255));
        btnSignIn.setText("SIGN IN");
        btnSignIn.addActionListener(evt -> {
            String email = txtEmail.getText();
            String pass = new String(txtPassword.getPassword());
            if(email.equals("admin@gmail.com") && pass.equals("123")) {
                javax.swing.JOptionPane.showMessageDialog(this, "Login successful!");
                new design().setVisible(true); // mở màn hình chính
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Wrong Email or Password!");
            }
        });

        lblForgot.setText("Forgot Username | Password?");
        lblForgot.setForeground(new java.awt.Color(0, 102, 204));

        lblSignup.setText("Don't have an account? Sign up");
        lblSignup.setForeground(new java.awt.Color(0, 102, 204));

        // Layout
        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                    .addComponent(jLabelEmail)
                    .addComponent(txtEmail)
                    .addComponent(jLabelPassword)
                    .addComponent(txtPassword)
                    .addComponent(chkShowPass)
                    .addComponent(btnSignIn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblForgot)
                    .addComponent(lblSignup))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelEmail)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelPassword)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(chkShowPass)
                .addGap(18, 18, 18)
                .addComponent(btnSignIn, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblForgot)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSignup)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new loginform().setVisible(true));
    }

    // Variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JLabel jLabelEmail;
    private javax.swing.JLabel jLabelPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JCheckBox chkShowPass;
    private javax.swing.JButton btnSignIn;
    private javax.swing.JLabel lblForgot;
    private javax.swing.JLabel lblSignup;
}
