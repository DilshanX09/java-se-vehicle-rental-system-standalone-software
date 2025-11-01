package com.rideswift.Interfaces.Dialogs;

import com.formdev.flatlaf.FlatClientProperties;
import com.rideswift.Connection.Database;
import com.rideswift.Loggers.Loggers;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;

public class BookingDialog extends javax.swing.JDialog {

    public BookingDialog(java.awt.Frame parent, boolean modal, Object vehicleNumber) {
        super(parent, modal);
        initComponents();
        init();
        loadBookingDetails(vehicleNumber);
    }

    private void loadBookingDetails(Object vehicleNumber) {

        String vehicle_id = String.valueOf(vehicleNumber).split("_")[1];

        try {

            ResultSet result = Database.executeQuery("SELECT CONCAT(first_name , \" \" , last_name) AS customer_name ,\n"
                    + "vehicle_no,nic,email,mobile ,address,user_status,days,total_rent,start_date,end_date,brand_name,model_name,booking_status FROM `bookings` \n"
                    + "INNER JOIN users ON users.user_id = bookings.user_id \n"
                    + "INNER JOIN vehicle ON vehicle.vehicle_id = bookings.vehicle_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id\n"
                    + "WHERE booking_id = '" + vehicle_id + "'");

            if (result.next()) {

                customerStatusLabel.setText("Status - " + result.getString("user_status"));
                vehicleStatusLabel.setText("Status - " + result.getString("booking_status"));
                fullNameLabel.setText(result.getString("customer_name"));
                emailLabel.setText(result.getString("email"));
                mobileLabel.setText(result.getString("mobile"));
                nicLabel.setText(result.getString("nic"));
                addressLabel.setText(result.getString("address"));

                brandLabel.setText(result.getString("brand_name"));
                modelLabel.setText(result.getString("model_name"));
                vehicleNumberLabel.setText(result.getString("vehicle_no"));
                daysLabel.setText(result.getString("days"));
                startDateLabel.setText(result.getString("start_date"));
                endDateLabel.setText(result.getString("end_date"));
                totalRentLabel.setText("LKR " + result.getString("total_rent"));
            }

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Booking Details");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void init() {
        vehicleInfoSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        customerInfoSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        statusPanel01.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        statusPanel02.putClientProperty(FlatClientProperties.STYLE, "arc:20");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        statusPanel01 = new javax.swing.JPanel();
        customerStatusLabel = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel14 = new javax.swing.JLabel();
        statusPanel02 = new javax.swing.JPanel();
        vehicleStatusLabel = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        startDateLabel = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        endDateLabel = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        totalRentLabel = new javax.swing.JLabel();
        vehicleInfoSubPanel = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        brandLabel = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        modelLabel = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        vehicleNumberLabel = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        daysLabel = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        customerInfoSubPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        fullNameLabel = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        mobileLabel = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        nicLabel = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        addressLabel = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Booking Information - RideSwift");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(23, 23, 23));

        jLabel1.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Booking Information");

        jLabel2.setBackground(new java.awt.Color(136, 133, 133));
        jLabel2.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel2.setText("Booked Vehicle Information");

        statusPanel01.setBackground(new java.awt.Color(37, 37, 37));
        statusPanel01.setPreferredSize(new java.awt.Dimension(141, 46));

        customerStatusLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        customerStatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        customerStatusLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        customerStatusLabel.setText("Status - Active");

        javax.swing.GroupLayout statusPanel01Layout = new javax.swing.GroupLayout(statusPanel01);
        statusPanel01.setLayout(statusPanel01Layout);
        statusPanel01Layout.setHorizontalGroup(
            statusPanel01Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanel01Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(customerStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                .addContainerGap())
        );
        statusPanel01Layout.setVerticalGroup(
            statusPanel01Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(customerStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        jSeparator2.setForeground(new java.awt.Color(55, 55, 55));
        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel14.setBackground(new java.awt.Color(136, 133, 133));
        jLabel14.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel14.setText("Customer Information");

        statusPanel02.setBackground(new java.awt.Color(37, 37, 37));

        vehicleStatusLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        vehicleStatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        vehicleStatusLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        vehicleStatusLabel.setText("Status - Booked");

        javax.swing.GroupLayout statusPanel02Layout = new javax.swing.GroupLayout(statusPanel02);
        statusPanel02.setLayout(statusPanel02Layout);
        statusPanel02Layout.setHorizontalGroup(
            statusPanel02Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanel02Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(vehicleStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                .addContainerGap())
        );
        statusPanel02Layout.setVerticalGroup(
            statusPanel02Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vehicleStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        jLabel24.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(136, 133, 133));
        jLabel24.setText("Start Date");

        startDateLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        startDateLabel.setForeground(new java.awt.Color(255, 255, 255));
        startDateLabel.setText("2025-07-01");

        jLabel26.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(136, 133, 133));
        jLabel26.setText("End Date");

        endDateLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        endDateLabel.setForeground(new java.awt.Color(255, 255, 255));
        endDateLabel.setText("2025-07-03");

        jLabel28.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(136, 133, 133));
        jLabel28.setText("Total Rent");

        totalRentLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        totalRentLabel.setForeground(new java.awt.Color(255, 255, 255));
        totalRentLabel.setText("LKR 27000.00");

        vehicleInfoSubPanel.setBackground(new java.awt.Color(37, 37, 37));

        jLabel16.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(136, 133, 133));
        jLabel16.setText("Brand");

        brandLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        brandLabel.setForeground(new java.awt.Color(255, 255, 255));
        brandLabel.setText("Toyota");

        jLabel18.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(136, 133, 133));
        jLabel18.setText("Model");

        modelLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        modelLabel.setForeground(new java.awt.Color(255, 255, 255));
        modelLabel.setText("Corolla");

        jLabel20.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(136, 133, 133));
        jLabel20.setText("Vehicle No");

        vehicleNumberLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        vehicleNumberLabel.setForeground(new java.awt.Color(255, 255, 255));
        vehicleNumberLabel.setText("WP-ABC-1234");

        jLabel22.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(136, 133, 133));
        jLabel22.setText("Days");

        daysLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        daysLabel.setForeground(new java.awt.Color(255, 255, 255));
        daysLabel.setText("3");

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        javax.swing.GroupLayout vehicleInfoSubPanelLayout = new javax.swing.GroupLayout(vehicleInfoSubPanel);
        vehicleInfoSubPanel.setLayout(vehicleInfoSubPanelLayout);
        vehicleInfoSubPanelLayout.setHorizontalGroup(
            vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(brandLabel)
                    .addComponent(jLabel16))
                .addGap(15, 15, 15)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(modelLabel)
                    .addComponent(jLabel18))
                .addGap(15, 15, 15)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(vehicleNumberLabel)
                    .addComponent(jLabel20))
                .addGap(15, 15, 15)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(daysLabel)
                    .addComponent(jLabel22))
                .addGap(48, 48, 48))
        );
        vehicleInfoSubPanelLayout.setVerticalGroup(
            vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(daysLabel))
                    .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(vehicleNumberLabel))
                    .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel16)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(brandLabel))
                        .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel18)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(modelLabel))))
                .addContainerGap(13, Short.MAX_VALUE))
            .addGroup(vehicleInfoSubPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(vehicleInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator3)
                    .addComponent(jSeparator1)
                    .addComponent(jSeparator4))
                .addContainerGap())
        );

        jLabel3.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 48)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText(".");

        customerInfoSubPanel.setBackground(new java.awt.Color(35, 35, 35));

        jLabel4.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(136, 133, 133));
        jLabel4.setText("Full Name");

        fullNameLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        fullNameLabel.setForeground(new java.awt.Color(255, 255, 255));
        fullNameLabel.setText("Chamod Dilshan");

        jLabel6.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(136, 133, 133));
        jLabel6.setText("Email Address");

        emailLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        emailLabel.setForeground(new java.awt.Color(255, 255, 255));
        emailLabel.setText("ChamodDilshan@gmail.com");

        jLabel8.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(136, 133, 133));
        jLabel8.setText("Mobile Number");

        mobileLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        mobileLabel.setForeground(new java.awt.Color(255, 255, 255));
        mobileLabel.setText("0719178824");

        jLabel10.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(136, 133, 133));
        jLabel10.setText("NIC");

        nicLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        nicLabel.setForeground(new java.awt.Color(255, 255, 255));
        nicLabel.setText("200534700942");

        jLabel13.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(136, 133, 133));
        jLabel13.setText("Address");

        addressLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        addressLabel.setForeground(new java.awt.Color(255, 255, 255));
        addressLabel.setText("C/87/16 Colombo Road , Avissawella");

        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator6.setOrientation(javax.swing.SwingConstants.VERTICAL);

        javax.swing.GroupLayout customerInfoSubPanelLayout = new javax.swing.GroupLayout(customerInfoSubPanel);
        customerInfoSubPanel.setLayout(customerInfoSubPanelLayout);
        customerInfoSubPanelLayout.setHorizontalGroup(
            customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(addressLabel)
                    .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                        .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(mobileLabel)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(fullNameLabel)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailLabel)
                            .addComponent(jLabel6)
                            .addComponent(nicLabel)
                            .addComponent(jLabel10))))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        customerInfoSubPanelLayout.setVerticalGroup(
            customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jSeparator5)
                    .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, customerInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel6)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(emailLabel))
                        .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(fullNameLabel))))
                .addGap(20, 20, 20)
                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(mobileLabel))
                    .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nicLabel))
                    .addComponent(jSeparator6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addressLabel)
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(statusPanel01, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(customerInfoSubPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(statusPanel02, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2)
                                    .addComponent(vehicleInfoSubPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(startDateLabel)
                                            .addComponent(jLabel24))
                                        .addGap(15, 15, 15)
                                        .addComponent(jLabel3)
                                        .addGap(15, 15, 15)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(endDateLabel)
                                            .addComponent(jLabel26)))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(totalRentLabel)
                                    .addComponent(jLabel28))))))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jSeparator2)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(statusPanel02, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(vehicleInfoSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel24)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(startDateLabel))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel26)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(endDateLabel)))
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel28)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(totalRentLabel))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(18, 18, 18)
                        .addComponent(statusPanel01, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(customerInfoSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel addressLabel;
    private javax.swing.JLabel brandLabel;
    private javax.swing.JPanel customerInfoSubPanel;
    private javax.swing.JLabel customerStatusLabel;
    private javax.swing.JLabel daysLabel;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JLabel endDateLabel;
    private javax.swing.JLabel fullNameLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JLabel mobileLabel;
    private javax.swing.JLabel modelLabel;
    private javax.swing.JLabel nicLabel;
    private javax.swing.JLabel startDateLabel;
    private javax.swing.JPanel statusPanel01;
    private javax.swing.JPanel statusPanel02;
    private javax.swing.JLabel totalRentLabel;
    private javax.swing.JPanel vehicleInfoSubPanel;
    private javax.swing.JLabel vehicleNumberLabel;
    private javax.swing.JLabel vehicleStatusLabel;
    // End of variables declaration//GEN-END:variables
}
