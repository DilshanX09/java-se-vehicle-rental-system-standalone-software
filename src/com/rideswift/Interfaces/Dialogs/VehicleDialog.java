package com.rideswift.Interfaces.Dialogs;

import com.formdev.flatlaf.FlatClientProperties;
import com.rideswift.Connection.Database;
import com.rideswift.Entity.AirConditioned;
import com.rideswift.Entity.FuelType;
import com.rideswift.Entity.Transmission;
import com.rideswift.Entity.VehicleStatus;
import com.rideswift.Loggers.Loggers;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class VehicleDialog extends javax.swing.JDialog {

    private final String vehicle_id;

    public VehicleDialog(java.awt.Frame parent, boolean modal, Object vehicleId) {
        super(parent, modal);
        initComponents();
        loadEnumValues();
        vehicle_id = String.valueOf(vehicleId).split("_")[1];
        init();
        loadVehicleData(vehicleId);
    }

    private void loadEnumValues() {

        // Vehicle Status
        Vector<String> statusData = new Vector<>();

        for (VehicleStatus status : VehicleStatus.values()) {
            statusData.add(status.name());
        }

        statusCombo.setModel(new DefaultComboBoxModel<>(statusData));

        // Fuel types
        Vector<String> fuelTypeData = new Vector();

        for (FuelType fuelType : FuelType.values()) {
            fuelTypeData.add(fuelType.name());
        }

        fuelCombo.setModel(new DefaultComboBoxModel<>(fuelTypeData));

        // Air Conditioned
        Vector<String> airData = new Vector();

        for (AirConditioned airCon : AirConditioned.values()) {
            airData.add(airCon.name());
        }

        airCombo.setModel(new DefaultComboBoxModel<>(airData));

        // Transmission
        Vector<String> transMissionData = new Vector();

        for (Transmission trans : Transmission.values()) {
            transMissionData.add(trans.name());
        }

        transmissionCombo.setModel(new DefaultComboBoxModel<>(transMissionData));

        try {

            ResultSet brandResult = Database.executeQuery("SELECT * FROM brand");
            Vector<String> brandData = new Vector();
            while (brandResult.next()) {
                brandData.add(brandResult.getString("brand_name"));
            }

            brandCombo.setModel(new DefaultComboBoxModel<>(brandData));

            ResultSet modelResult = Database.executeQuery("SELECT * FROM model");
            Vector<String> modelData = new Vector();
            while (modelResult.next()) {
                modelData.add(modelResult.getString("model_name"));
            }

            modelCombo.setModel(new DefaultComboBoxModel<>(modelData));

            ResultSet colorResult = Database.executeQuery("SELECT * FROM color");
            Vector<String> colorData = new Vector();
            while (colorResult.next()) {
                colorData.add(colorResult.getString("color_name"));
            }

            colorCombo.setModel(new DefaultComboBoxModel<>(colorData));

            ResultSet vehicleResult = Database.executeQuery("SELECT * FROM vehicle_types");
            Vector<String> vehicleTypeData = new Vector();
            while (vehicleResult.next()) {
                vehicleTypeData.add(vehicleResult.getString("vehicle_type_name"));
            }

            vehicleTypeCombo.setModel(new DefaultComboBoxModel<>(vehicleTypeData));

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Enum Values & Database Values");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void loadVehicleData(Object vehicleId) {
        String[] vehicle_id = String.valueOf(vehicleId).split("_");

        try {
            ResultSet result = Database.executeQuery("SELECT seat_count , rent_per_day , vehicle_no , brand_name , model_name , transmission , fuel_type , air_conditioned\n"
                    + ", color_name , vehicle_status ,  vehicle_type_name  FROM vehicle\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "INNER JOIN color ON vehicle.color_id = color.color_id\n"
                    + "INNER JOIN vehicle_types ON vehicle.vehicle_types = vehicle_types.Vehicle_type WHERE vehicle_id = '" + vehicle_id[1] + "' ");

            if (result.next()) {
                vehicleStatusLabel.setText("Status - " + result.getString("vehicle_status"));
                seatCapacityField.setText(result.getString("seat_count"));
                rentPerDayField.setText(result.getString("rent_per_day"));
                vehicleNumberField.setText(result.getString("vehicle_no"));

                VehicleStatus enumStatus = VehicleStatus.valueOf(result.getString("vehicle_status"));
                statusCombo.setSelectedItem(enumStatus.toString());

                FuelType enumFuel = FuelType.valueOf(result.getString("fuel_type"));
                fuelCombo.setSelectedItem(enumFuel.toString());

                String value = result.getString("air_conditioned").equals("1") ? "Yes" : "No";
                AirConditioned enumAir = AirConditioned.valueOf(value);
                airCombo.setSelectedItem(enumAir.toString());

                Transmission enumTransmission = Transmission.valueOf(result.getString("transmission"));
                transmissionCombo.setSelectedItem(enumTransmission.toString());

                brandCombo.setSelectedItem(result.getString("brand_name"));
                modelCombo.setSelectedItem(result.getString("model_name"));
                colorCombo.setSelectedItem(result.getString("color_name"));
                vehicleTypeCombo.setSelectedItem(result.getString("vehicle_type_name"));
            }
        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Vehicle Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private synchronized void updateVehicle() {

        String seatCount = seatCapacityField.getText();
        String rentPerDay = rentPerDayField.getText();
        String status = String.valueOf(statusCombo.getSelectedItem());
        String brand = String.valueOf(brandCombo.getSelectedIndex() + 1);
        String model = String.valueOf(modelCombo.getSelectedIndex() + 1);
        String transmission = String.valueOf(transmissionCombo.getSelectedItem());
        String fuel = String.valueOf(fuelCombo.getSelectedItem());
        String air = String.valueOf(airCombo.getSelectedItem()).equals("Yes") ? "1" : "0";
        String color = String.valueOf(colorCombo.getSelectedIndex() + 1);
        String type = String.valueOf(vehicleTypeCombo.getSelectedIndex() + 1);

        boolean isDone = Database.executeUpdate("UPDATE vehicle "
                + "SET rent_per_day = '" + rentPerDay + "' , "
                + "seat_count = '" + seatCount + "' , "
                + "vehicle_status = '" + status + "', "
                + "model_id = '" + model + "' ,"
                + "brand_id = '" + brand + "' ,"
                + "color_id = '" + color + "' ,"
                + "vehicle_types = '" + type + "' ,"
                + "transmission = '" + transmission + "' ,"
                + "fuel_type = '" + fuel + "' ,"
                + "air_conditioned = '" + air + "'"
                + "WHERE vehicle_id = '" + vehicle_id + "' ");

        if (isDone) {
            JOptionPane.showMessageDialog(
                    null,
                    "Vehicle changes saved!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Vehicle changes not Saved! Please try again!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void init() {
        updateSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        updateComboSubPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        statusPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        saveBtn.putClientProperty(FlatClientProperties.STYLE, "arc:50");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        statusPanel = new javax.swing.JPanel();
        vehicleStatusLabel = new javax.swing.JLabel();
        saveBtn = new javax.swing.JButton();
        updateSubPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        seatCapacityField = new javax.swing.JTextField();
        rentPerDayField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        vehicleNumberField = new javax.swing.JTextField();
        updateComboSubPanel = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        brandCombo = new javax.swing.JComboBox<>();
        modelCombo = new javax.swing.JComboBox<>();
        transmissionCombo = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        fuelCombo = new javax.swing.JComboBox<>();
        airCombo = new javax.swing.JComboBox<>();
        colorCombo = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        vehicleTypeCombo = new javax.swing.JComboBox<>();
        vehicleType = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vehicle Information - RideSwift");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(23, 23, 23));

        jLabel1.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Vehicle Information");

        statusPanel.setBackground(new java.awt.Color(37, 37, 37));

        vehicleStatusLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        vehicleStatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        vehicleStatusLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        vehicleStatusLabel.setText("Status - Booked");

        javax.swing.GroupLayout statusPanelLayout = new javax.swing.GroupLayout(statusPanel);
        statusPanel.setLayout(statusPanelLayout);
        statusPanelLayout.setHorizontalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, statusPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(vehicleStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                .addContainerGap())
        );
        statusPanelLayout.setVerticalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vehicleStatusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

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

        updateSubPanel.setBackground(new java.awt.Color(35, 35, 35));

        jLabel4.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(136, 133, 133));
        jLabel4.setText("Seat Capacity");

        seatCapacityField.setBackground(new java.awt.Color(35, 35, 35));
        seatCapacityField.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        seatCapacityField.setText("5");
        seatCapacityField.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(124, 123, 123)));
        seatCapacityField.setHighlighter(null);

        rentPerDayField.setBackground(new java.awt.Color(35, 35, 35));
        rentPerDayField.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        rentPerDayField.setText("8500");
        rentPerDayField.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(124, 123, 123)));
        rentPerDayField.setHighlighter(null);

        jLabel5.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(136, 133, 133));
        jLabel5.setText("Rent Per Day");

        jLabel6.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(136, 133, 133));
        jLabel6.setText("Vehicle Number");

        vehicleNumberField.setBackground(new java.awt.Color(35, 35, 35));
        vehicleNumberField.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        vehicleNumberField.setText("WP-ABC-1234");
        vehicleNumberField.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(124, 123, 123)));
        vehicleNumberField.setEnabled(false);
        vehicleNumberField.setHighlighter(null);

        javax.swing.GroupLayout updateSubPanelLayout = new javax.swing.GroupLayout(updateSubPanel);
        updateSubPanel.setLayout(updateSubPanelLayout);
        updateSubPanelLayout.setHorizontalGroup(
            updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(vehicleNumberField)
                    .addGroup(updateSubPanelLayout.createSequentialGroup()
                        .addGroup(updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(seatCapacityField, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(26, 26, 26)
                        .addGroup(updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(rentPerDayField, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        updateSubPanelLayout.setVerticalGroup(
            updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(updateSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(seatCapacityField, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rentPerDayField, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(vehicleNumberField, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        updateComboSubPanel.setBackground(new java.awt.Color(35, 35, 35));

        jLabel8.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(136, 133, 133));
        jLabel8.setText("Brand");

        jLabel9.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(136, 133, 133));
        jLabel9.setText("Model");

        jLabel7.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(136, 133, 133));
        jLabel7.setText("Transmission");

        jPanel2.setBackground(new java.awt.Color(35, 35, 35));
        jPanel2.setLayout(new java.awt.GridLayout(1, 0, 20, 10));

        brandCombo.setBackground(new java.awt.Color(23, 23, 23));
        brandCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        brandCombo.setForeground(new java.awt.Color(255, 255, 255));
        brandCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(brandCombo);

        modelCombo.setBackground(new java.awt.Color(23, 23, 23));
        modelCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        modelCombo.setForeground(new java.awt.Color(255, 255, 255));
        modelCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(modelCombo);

        transmissionCombo.setBackground(new java.awt.Color(23, 23, 23));
        transmissionCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        transmissionCombo.setForeground(new java.awt.Color(255, 255, 255));
        transmissionCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(transmissionCombo);

        jPanel3.setBackground(new java.awt.Color(35, 35, 35));
        jPanel3.setPreferredSize(new java.awt.Dimension(0, 61));
        jPanel3.setLayout(new java.awt.GridLayout(1, 0, 20, 10));

        fuelCombo.setBackground(new java.awt.Color(23, 23, 23));
        fuelCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        fuelCombo.setForeground(new java.awt.Color(255, 255, 255));
        fuelCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel3.add(fuelCombo);

        airCombo.setBackground(new java.awt.Color(23, 23, 23));
        airCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        airCombo.setForeground(new java.awt.Color(255, 255, 255));
        airCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel3.add(airCombo);

        colorCombo.setBackground(new java.awt.Color(23, 23, 23));
        colorCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        colorCombo.setForeground(new java.awt.Color(255, 255, 255));
        colorCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel3.add(colorCombo);

        jLabel10.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(136, 133, 133));
        jLabel10.setText("Fuel Type");

        jLabel11.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(136, 133, 133));
        jLabel11.setText("Air Conditioned");

        jLabel13.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(136, 133, 133));
        jLabel13.setText("Color");

        jLabel12.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(136, 133, 133));
        jLabel12.setText("Status");

        statusCombo.setBackground(new java.awt.Color(23, 23, 23));
        statusCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        statusCombo.setForeground(new java.awt.Color(255, 255, 255));
        statusCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        vehicleTypeCombo.setBackground(new java.awt.Color(23, 23, 23));
        vehicleTypeCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleTypeCombo.setForeground(new java.awt.Color(255, 255, 255));
        vehicleTypeCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        vehicleType.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        vehicleType.setForeground(new java.awt.Color(136, 133, 133));
        vehicleType.setText("Vehicle Type");

        javax.swing.GroupLayout updateComboSubPanelLayout = new javax.swing.GroupLayout(updateComboSubPanel);
        updateComboSubPanel.setLayout(updateComboSubPanelLayout);
        updateComboSubPanelLayout.setHorizontalGroup(
            updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateComboSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(updateComboSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(112, 112, 112)
                        .addComponent(jLabel11)
                        .addGap(79, 79, 79)
                        .addComponent(jLabel13)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(updateComboSubPanelLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(138, 138, 138)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addGap(84, 84, 84))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, updateComboSubPanelLayout.createSequentialGroup()
                        .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20))
                    .addGroup(updateComboSubPanelLayout.createSequentialGroup()
                        .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(statusCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(vehicleType)
                            .addComponent(vehicleTypeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        updateComboSubPanelLayout.setVerticalGroup(
            updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateComboSubPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel8)
                    .addComponent(jLabel7))
                .addGap(7, 7, 7)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(vehicleType))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(updateComboSubPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(vehicleTypeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(178, 178, 178)
                        .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(statusPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(updateSubPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(updateComboSubPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(statusPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(updateSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(updateComboSubPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        updateVehicle();
    }//GEN-LAST:event_saveBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> airCombo;
    private javax.swing.JComboBox<String> brandCombo;
    private javax.swing.JComboBox<String> colorCombo;
    private javax.swing.JComboBox<String> fuelCombo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JComboBox<String> modelCombo;
    private javax.swing.JTextField rentPerDayField;
    private javax.swing.JButton saveBtn;
    private javax.swing.JTextField seatCapacityField;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JPanel statusPanel;
    private javax.swing.JComboBox<String> transmissionCombo;
    private javax.swing.JPanel updateComboSubPanel;
    private javax.swing.JPanel updateSubPanel;
    private javax.swing.JTextField vehicleNumberField;
    private javax.swing.JLabel vehicleStatusLabel;
    private javax.swing.JLabel vehicleType;
    private javax.swing.JComboBox<String> vehicleTypeCombo;
    // End of variables declaration//GEN-END:variables
}
