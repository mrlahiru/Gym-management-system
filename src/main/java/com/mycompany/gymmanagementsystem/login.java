package com.mycompany.gymmanagementsystem;
import javax.swing.*;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author quach
 */
public class login extends javax.swing.JFrame {

  
    public login() {
        initComponents();
        incorrectusernameView.setVisible(false);
        incorrectPassView.setVisible(false);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        loginView = new javax.swing.JLabel();
        incorrectPassView = new javax.swing.JLabel();
        userNameTxtField = new javax.swing.JTextField();
        passwordField = new javax.swing.JPasswordField();
        loginBtn = new javax.swing.JButton();
        showpasswordCheckBox = new javax.swing.JCheckBox();
        exitBtn = new javax.swing.JButton();
        incorrectusernameView = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Log In ");
        setLocation(new java.awt.Point(0, 0));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        loginView.setBackground(new java.awt.Color(204, 204, 204));
        loginView.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        loginView.setForeground(new java.awt.Color(255, 255, 255));
        loginView.setText("Master GYM");
        loginView.setPreferredSize(new java.awt.Dimension(160, 58));
        getContentPane().add(loginView, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 40, 310, 50));

        incorrectPassView.setBackground(new java.awt.Color(255, 255, 255));
        incorrectPassView.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        incorrectPassView.setForeground(new java.awt.Color(255, 0, 0));
        incorrectPassView.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/incorrecticon.png"))); // NOI18N
        incorrectPassView.setText("Incorrect Password");
        getContentPane().add(incorrectPassView, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 200, 32));

        userNameTxtField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        userNameTxtField.setText("Enter username!");
        userNameTxtField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                userNameTxtFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                userNameTxtFieldFocusLost(evt);
            }
        });
        getContentPane().add(userNameTxtField, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 316, 31));

        passwordField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        passwordField.setText("Enter password!");
        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                passwordFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                passwordFieldFocusLost(evt);
            }
        });
        getContentPane().add(passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 270, 316, 31));

        loginBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        loginBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/loginicon.png"))); // NOI18N
        loginBtn.setText("Login");
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginBtnActionPerformed(evt);
            }
        });
        getContentPane().add(loginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 360, -1, -1));

        showpasswordCheckBox.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        showpasswordCheckBox.setForeground(new java.awt.Color(255, 255, 255));
        showpasswordCheckBox.setText("Show passwords");
        showpasswordCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpasswordCheckBoxActionPerformed(evt);
            }
        });
        getContentPane().add(showpasswordCheckBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 310, -1, -1));

        exitBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        exitBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/exiticon.png"))); // NOI18N
        exitBtn.setText("Exit");
        exitBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitBtnActionPerformed(evt);
            }
        });
        getContentPane().add(exitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 360, 110, -1));

        incorrectusernameView.setBackground(new java.awt.Color(255, 255, 255));
        incorrectusernameView.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        incorrectusernameView.setForeground(new java.awt.Color(255, 0, 0));
        incorrectusernameView.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/incorrecticon.png"))); // NOI18N
        incorrectusernameView.setText("Incorrect Username");
        getContentPane().add(incorrectusernameView, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 200, 32));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/log (2).jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-3, 0, 780, 470));

        jLabel2.setText("Password");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, -1, -1));

        jLabel3.setText("User Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 207, -1, 20));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void showpasswordCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpasswordCheckBoxActionPerformed
        if (showpasswordCheckBox.isSelected()){
            passwordField.setEchoChar((char)0);
        }else{
            passwordField.setEchoChar('*');
        }
    }//GEN-LAST:event_showpasswordCheckBoxActionPerformed

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
        if (userNameTxtField.getText().equals("Enter username!") && passwordField.getText().equals("Enter password!")){
            JOptionPane.showMessageDialog(null,"Required username and password!","Error",JOptionPane.PLAIN_MESSAGE);
        }else{
            if(userNameTxtField.getText().equals("admin") && passwordField.getText().equals("admin")){
                setVisible(false);
                new home().setVisible(true);
            }else if (!userNameTxtField.getText().equals("admin") && passwordField.getText().equals("admin")){
                incorrectPassView.setVisible(false);
                incorrectusernameView.setVisible(true);
            }else if (userNameTxtField.getText().equals("admin") && !passwordField.getText().equals("admin")){
                incorrectusernameView.setVisible(false);
                incorrectPassView.setVisible(true);
            }else{
                incorrectusernameView.setVisible(true);
                incorrectPassView.setVisible(true);
            }
        }
    }//GEN-LAST:event_loginBtnActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        int exit = JOptionPane.showConfirmDialog(null, "Do you want to exit!","Select",JOptionPane.YES_NO_CANCEL_OPTION);
        if (exit == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exitBtnActionPerformed

    private void userNameTxtFieldFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_userNameTxtFieldFocusGained
        
        if (userNameTxtField.getText().equals("Enter username!")){
            userNameTxtField.setText("");
        }
    }//GEN-LAST:event_userNameTxtFieldFocusGained

    private void userNameTxtFieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_userNameTxtFieldFocusLost
        
        if (userNameTxtField.getText().equals("")){
            userNameTxtField.setText("Enter username!");
        }
    }//GEN-LAST:event_userNameTxtFieldFocusLost

    private void passwordFieldFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passwordFieldFocusGained
        
        if (passwordField.getText().equals("Enter password!")){
            passwordField.setText("");
        }
    }//GEN-LAST:event_passwordFieldFocusGained

    private void passwordFieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passwordFieldFocusLost
        
        if (passwordField.getText().equals("")){
            passwordField.setText("Enter password!");
        }
    }//GEN-LAST:event_passwordFieldFocusLost

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton exitBtn;
    private javax.swing.JLabel incorrectPassView;
    private javax.swing.JLabel incorrectusernameView;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton loginBtn;
    private javax.swing.JLabel loginView;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JCheckBox showpasswordCheckBox;
    private javax.swing.JTextField userNameTxtField;
    // End of variables declaration//GEN-END:variables
}
