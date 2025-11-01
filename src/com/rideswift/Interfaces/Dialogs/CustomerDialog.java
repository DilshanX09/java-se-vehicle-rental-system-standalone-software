package com.rideswift.Interfaces.Dialogs;

import com.formdev.flatlaf.FlatClientProperties;
import com.rideswift.Connection.Database;
import com.rideswift.Entity.UserTypes;
import com.rideswift.Loggers.Loggers;
import java.awt.HeadlessException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class CustomerDialog extends javax.swing.JDialog {

    private String userId;

    public CustomerDialog(java.awt.Frame parent, boolean modal, Object userId) {
        super(parent, modal);
        initComponents();
        init();
        this.userId = String.valueOf(userId);
        loadUserData(userId);
    }

    private void loadUserData(Object userId) {

        Vector<String> data = new Vector();

        for (UserTypes type : UserTypes.values()) {
            data.add(type.name());
        }

        statusCombo.setModel(new DefaultComboBoxModel(data));

        String uId = String.valueOf(userId).split("C")[1];

        try {

            ResultSet result = Database.executeQuery("SELECT * FROM users WHERE user_id = '" + uId + "'");

            if (result.next()) {

                statusLabel.setText("Status - " + result.getString("user_status"));
                joinedLabel.setText("Joined Date - " + result.getString("created_at").split(" ")[0]);

                nameLabel.setText(result.getString("first_name") + " " + result.getString("last_name"));
                emailLabel.setText(result.getString("email"));
                mobileName.setText(result.getString("mobile"));
                nicLabel.setText(result.getString("Nic"));
                addressLabel.setText(result.getString("address"));

                statusCombo.setSelectedItem(result.getString("user_status"));

            }

        } catch (SQLException e) {
            Loggers.logger.severe("Single Customer is not loading....");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred:", e.toString());
        }
    }

    private void init() {
        indoSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        statusPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        joinedDatePanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");

        saveBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        joinedDatePanel = new javax.swing.JPanel();
        joinedLabel = new javax.swing.JLabel();
        statusPanel = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();
        indoSubPanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        nicLabel = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        mobileName = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        addressLabel = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel15 = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        saveBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Customer Information - RideSwift");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(23, 23, 23));

        jLabel1.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 19)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Customer Information");

        joinedDatePanel.setBackground(new java.awt.Color(37, 37, 37));
        joinedDatePanel.setPreferredSize(new java.awt.Dimension(141, 46));

        joinedLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        joinedLabel.setForeground(new java.awt.Color(255, 255, 255));
        joinedLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        joinedLabel.setText("Joined Date - 2025-01-01");

        javax.swing.GroupLayout joinedDatePanelLayout = new javax.swing.GroupLayout(joinedDatePanel);
        joinedDatePanel.setLayout(joinedDatePanelLayout);
        joinedDatePanelLayout.setHorizontalGroup(
            joinedDatePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(joinedDatePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(joinedLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 195, Short.MAX_VALUE)
                .addContainerGap())
        );
        joinedDatePanelLayout.setVerticalGroup(
            joinedDatePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(joinedLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        statusPanel.setBackground(new java.awt.Color(37, 37, 37));
        statusPanel.setPreferredSize(new java.awt.Dimension(141, 46));

        statusLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        statusLabel.setForeground(new java.awt.Color(255, 255, 255));
        statusLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        statusLabel.setText("Status - Active");

        javax.swing.GroupLayout statusPanelLayout = new javax.swing.GroupLayout(statusPanel);
        statusPanel.setLayout(statusPanelLayout);
        statusPanelLayout.setHorizontalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                .addContainerGap())
        );
        statusPanelLayout.setVerticalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(statusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        indoSubPanel.setBackground(new java.awt.Color(35, 35, 35));

        jLabel5.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(136, 133, 133));
        jLabel5.setText("Full Name");

        nameLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        nameLabel.setForeground(new java.awt.Color(255, 255, 255));
        nameLabel.setText("Chamod Dilshan");

        jLabel7.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(136, 133, 133));
        jLabel7.setText("Email Address");

        emailLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        emailLabel.setForeground(new java.awt.Color(255, 255, 255));
        emailLabel.setText("ChamodDilshan@gmail.com");

        jLabel11.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(136, 133, 133));
        jLabel11.setText("NIC");

        nicLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        nicLabel.setForeground(new java.awt.Color(255, 255, 255));
        nicLabel.setText("200534700942");

        jLabel9.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(136, 133, 133));
        jLabel9.setText("Mobile Number");

        mobileName.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        mobileName.setForeground(new java.awt.Color(255, 255, 255));
        mobileName.setText("0719178824");

        jLabel13.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(136, 133, 133));
        jLabel13.setText("Address");

        addressLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        addressLabel.setForeground(new java.awt.Color(255, 255, 255));
        addressLabel.setText("C/87/16 Colombo Road , Avissawella");

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel15.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(136, 133, 133));
        jLabel15.setText("Status");

        statusCombo.setBackground(new java.awt.Color(23, 23, 23));
        statusCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        statusCombo.setForeground(new java.awt.Color(255, 255, 255));
        statusCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        saveBtn.setBackground(new java.awt.Color(238, 64, 59));
        saveBtn.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        saveBtn.setForeground(new java.awt.Color(255, 255, 255));
        saveBtn.setText("Save");
        saveBtn.setBorder(null);
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout indoSubPanelLayout = new javax.swing.GroupLayout(indoSubPanel);
        indoSubPanel.setLayout(indoSubPanelLayout);
        indoSubPanelLayout.setHorizontalGroup(
            indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(indoSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(indoSubPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(indoSubPanelLayout.createSequentialGroup()
                                .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(addressLabel)
                                    .addComponent(jLabel13))
                                .addGap(225, 225, 225))
                            .addGroup(indoSubPanelLayout.createSequentialGroup()
                                .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, indoSubPanelLayout.createSequentialGroup()
                                        .addComponent(jLabel15)
                                        .addGap(159, 159, 159))
                                    .addComponent(statusCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20))))
                    .addGroup(indoSubPanelLayout.createSequentialGroup()
                        .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nameLabel)
                            .addComponent(jLabel5)
                            .addComponent(mobileName)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 74, Short.MAX_VALUE)
                        .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(emailLabel)
                            .addComponent(jLabel7)
                            .addComponent(nicLabel))
                        .addGap(69, 69, 69))))
        );
        indoSubPanelLayout.setVerticalGroup(
            indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(indoSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(indoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(emailLabel))
                    .addGroup(indoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nameLabel))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(indoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nicLabel))
                    .addGroup(indoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(mobileName))
                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addressLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(indoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(statusPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(joinedDatePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(indoSubPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(16, 16, 16))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(joinedDatePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(indoSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        updateCustomer();
    }//GEN-LAST:event_saveBtnActionPerformed

    private synchronized void updateCustomer() {
        
        String id = userId.split("C")[1];
        String status = String.valueOf(statusCombo.getSelectedItem());
        try {
            boolean isDone = Database.executeUpdate("UPDATE users"
                    + " SET user_status = '" + status + "' WHERE user_id = '" + id + "' ");
            
            if (isDone) {
                JOptionPane.showMessageDialog(
                        null,
                        "Customer changes saved!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Customer changes not saved! please try again!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
            
        } catch (HeadlessException e) {
            Loggers.logger.severe("Customer Status not updated.... Error occurred");
            Loggers.logger.log(Level.SEVERE, "Headless Exception occurred:", e.toString());
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel addressLabel;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JPanel indoSubPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JPanel joinedDatePanel;
    private javax.swing.JLabel joinedLabel;
    private javax.swing.JLabel mobileName;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JLabel nicLabel;
    private javax.swing.JButton saveBtn;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JPanel statusPanel;
    // End of variables declaration//GEN-END:variables
}
