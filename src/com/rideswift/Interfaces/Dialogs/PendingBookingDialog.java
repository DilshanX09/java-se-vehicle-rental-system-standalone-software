package com.rideswift.Interfaces.Dialogs;

import com.formdev.flatlaf.FlatClientProperties;
import com.rideswift.Connection.Database;
import com.rideswift.Loggers.Loggers;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;

public class PendingBookingDialog extends javax.swing.JDialog {

    private String bookedVehicleId;
    private String bookingId;

    public PendingBookingDialog(java.awt.Frame parent, boolean modal, Object pendingId) {
        super(parent, modal);
        initComponents();
        init();
        loadData(pendingId);
    }

    private void init() {
        vehicleDataSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        customerInfoSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        statusPanel01.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        statusPanel02.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        jPanel1.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        confirmBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
    }

    private void loadData(Object id) {

        String pendingBooking = String.valueOf(id).split("_")[1];
        bookingId = pendingBooking;

        try {

            ResultSet result = Database.executeQuery("SELECT users.user_status AS customer_status "
                    + ", CONCAT(users.first_name, \" \" , users.last_name) AS customer_name ,\n"
                    + "vehicle.vehicle_id,users.email,users.mobile,users.Nic,users.address,\n"
                    + "model.model_name,brand.brand_name,bookings.start_date,bookings.end_date,bookings.total_rent, bookings.days,\n"
                    + "vehicle.vehicle_no,vehicle.vehicle_status\n"
                    + "FROM bookings\n"
                    + "INNER JOIN users ON bookings.user_id = users.user_id\n"
                    + "INNER JOIN vehicle ON bookings.vehicle_id = vehicle.vehicle_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id\n"
                    + "WHERE bookings.booking_id = '" + pendingBooking + "' ");

            if (result.next()) {
                customerStatusLabel.setText("Status - " + result.getString("customer_status"));
                fullNameLabel.setText(result.getString("customer_name"));
                emailLabel.setText(result.getString("email"));
                mobileLabel.setText(result.getString("mobile"));
                nicLabel.setText(result.getString("Nic"));
                addressLabel.setText(result.getString("address"));

                vehicleStatusLabel.setText("Status - " + result.getString("vehicle_status"));
                brandLabel.setText(result.getString("brand_name"));
                modelLabel.setText(result.getString("model_name"));
                vehicleNumberLabel.setText(result.getString("vehicle_no"));
                daysLabel.setText(result.getString("days"));
                startDateLabel.setText(result.getString("start_date"));
                endDateLabel.setText(result.getString("end_date"));
                totalRentLabel.setText(result.getString("total_rent"));

                bookedVehicleId = result.getString("vehicle_id");

            }

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Selected Booking Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private synchronized void updateVehicleStatus() {

        String status = String.valueOf(confirmCombo.getSelectedItem());

        if (status.equals("Booked")) {
            boolean vehicleIsDone = Database.executeUpdate("UPDATE vehicle\n"
                    + "SET vehicle.vehicle_status =  '" + status + "' \n"
                    + "WHERE vehicle.vehicle_id = '" + bookedVehicleId + "' ");

            boolean bookingIsDone = Database.executeUpdate("UPDATE bookings\n"
                    + "SET bookings.booking_status = 'Booked'  \n"
                    + "WHERE booking_id = '" + bookingId + "' ");

            if (vehicleIsDone & bookingIsDone) {
                vehicleStatusLabel.setText("Status - " + status);
            }
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        vehicleStatusPanel = new javax.swing.JPanel();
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
        totalRentLabel = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        confirmBtn = new javax.swing.JButton();
        vehicleDataSubPanel = new javax.swing.JPanel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        brandLabel = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        modelLabel = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel20 = new javax.swing.JLabel();
        vehicleNumberLabel = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel22 = new javax.swing.JLabel();
        daysLabel = new javax.swing.JLabel();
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
        jPanel1 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        confirmCombo = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        vehicleStatusPanel.setBackground(new java.awt.Color(23, 23, 23));

        jLabel1.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Pending Booking Information");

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

        totalRentLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        totalRentLabel.setForeground(new java.awt.Color(255, 255, 255));
        totalRentLabel.setText("LKR 27000.00");

        jLabel29.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(136, 133, 133));
        jLabel29.setText("Total Rent");

        jLabel3.setFont(new java.awt.Font("Inter 18pt", 1, 36)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText(".");

        confirmBtn.setBackground(new java.awt.Color(238, 64, 59));
        confirmBtn.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        confirmBtn.setForeground(new java.awt.Color(255, 255, 255));
        confirmBtn.setText("Confirm");
        confirmBtn.setBorderPainted(false);
        confirmBtn.setFocusPainted(false);
        confirmBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmBtnActionPerformed(evt);
            }
        });

        vehicleDataSubPanel.setBackground(new java.awt.Color(37, 37, 37));

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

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

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel20.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(136, 133, 133));
        jLabel20.setText("Vehicle No");

        vehicleNumberLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        vehicleNumberLabel.setForeground(new java.awt.Color(255, 255, 255));
        vehicleNumberLabel.setText("WP-ABC-1234");

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel22.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(136, 133, 133));
        jLabel22.setText("Days");

        daysLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        daysLabel.setForeground(new java.awt.Color(255, 255, 255));
        daysLabel.setText("3");

        javax.swing.GroupLayout vehicleDataSubPanelLayout = new javax.swing.GroupLayout(vehicleDataSubPanel);
        vehicleDataSubPanel.setLayout(vehicleDataSubPanelLayout);
        vehicleDataSubPanelLayout.setHorizontalGroup(
            vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleDataSubPanelLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(brandLabel)
                    .addComponent(jLabel16))
                .addGap(25, 25, 25)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(modelLabel)
                    .addComponent(jLabel18))
                .addGap(25, 25, 25)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(vehicleNumberLabel)
                    .addComponent(jLabel20))
                .addGap(19, 19, 19)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(daysLabel)
                    .addComponent(jLabel22))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        vehicleDataSubPanelLayout.setVerticalGroup(
            vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleDataSubPanelLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vehicleDataSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, vehicleDataSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel20)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(vehicleNumberLabel))
                        .addGroup(vehicleDataSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel16)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(brandLabel))
                        .addGroup(vehicleDataSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel18)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(modelLabel))
                        .addGroup(vehicleDataSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel22)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(daysLabel)))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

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
                    .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                        .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13)
                            .addComponent(addressLabel))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                        .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(mobileLabel)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(fullNameLabel)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(10, 10, 10)
                        .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailLabel)
                            .addComponent(jLabel6)
                            .addComponent(nicLabel)
                            .addComponent(jLabel10))
                        .addGap(28, 28, 28))))
        );
        customerInfoSubPanelLayout.setVerticalGroup(
            customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel6)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(emailLabel))
                        .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(fullNameLabel)))
                    .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(customerInfoSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel8)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(mobileLabel))
                        .addGroup(customerInfoSubPanelLayout.createSequentialGroup()
                            .addComponent(jLabel10)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(nicLabel)))
                    .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addressLabel)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(37, 37, 37));

        jLabel28.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(136, 133, 133));
        jLabel28.setText("Confirm Booking");

        confirmCombo.setBackground(new java.awt.Color(23, 23, 23));
        confirmCombo.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        confirmCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Confirm Vehicle", "Booked", "Cancelled", "Completed", "Pending" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(confirmCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel28)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(confirmCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout vehicleStatusPanelLayout = new javax.swing.GroupLayout(vehicleStatusPanel);
        vehicleStatusPanel.setLayout(vehicleStatusPanelLayout);
        vehicleStatusPanelLayout.setHorizontalGroup(
            vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(78, 78, 78))
                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                        .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(statusPanel01, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(customerInfoSubPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, vehicleStatusPanelLayout.createSequentialGroup()
                                        .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(vehicleDataSubPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, vehicleStatusPanelLayout.createSequentialGroup()
                                                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(statusPanel02, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(0, 0, Short.MAX_VALUE))
                                            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                                .addGap(0, 0, Short.MAX_VALUE)
                                                .addComponent(confirmBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(20, 20, 20))
                                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                        .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel24)
                                                    .addComponent(startDateLabel))
                                                .addGap(15, 15, 15)
                                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(15, 15, 15)
                                                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(endDateLabel)
                                                    .addComponent(jLabel26)))
                                            .addComponent(totalRentLabel)
                                            .addComponent(jLabel29))
                                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())))))
        );
        vehicleStatusPanelLayout.setVerticalGroup(
            vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(36, 36, 36)
                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(18, 18, 18)
                        .addComponent(statusPanel01, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(customerInfoSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                        .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(statusPanel02, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)
                                .addComponent(vehicleDataSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, vehicleStatusPanelLayout.createSequentialGroup()
                                            .addComponent(jLabel24)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(startDateLabel))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, vehicleStatusPanelLayout.createSequentialGroup()
                                            .addComponent(jLabel26)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(endDateLabel)))
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(vehicleStatusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                        .addComponent(jLabel29)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(totalRentLabel)
                                        .addGap(20, 20, 20)
                                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(vehicleStatusPanelLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(confirmBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jSeparator2))
                        .addGap(22, 22, 22))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vehicleStatusPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vehicleStatusPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void confirmBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmBtnActionPerformed
        updateVehicleStatus();
    }//GEN-LAST:event_confirmBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel addressLabel;
    private javax.swing.JLabel brandLabel;
    private javax.swing.JButton confirmBtn;
    private javax.swing.JComboBox<String> confirmCombo;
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
    private javax.swing.JLabel jLabel29;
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
    private javax.swing.JPanel vehicleDataSubPanel;
    private javax.swing.JLabel vehicleNumberLabel;
    private javax.swing.JLabel vehicleStatusLabel;
    private javax.swing.JPanel vehicleStatusPanel;
    // End of variables declaration//GEN-END:variables
}
