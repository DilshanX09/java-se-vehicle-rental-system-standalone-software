package com.rideswift.Interfaces.Panels;

import com.formdev.flatlaf.FlatClientProperties;
import com.rideswift.Connection.Database;
import com.rideswift.CustomRenderComponent.CustomTableHeader;
import com.rideswift.Loggers.Loggers;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

public class VehicleRegisterPanel extends javax.swing.JPanel {

    private String vehicleImage;

    public VehicleRegisterPanel() {
        initComponents();
        init();
        loadComboData();
        initVehicleInfoTab();
        loadVehicleInfoTabData();
    }

    private void loadVehicleInfoTabData() {

        try {

            ResultSet brands = Database.executeQuery("SELECT * FROM brand");
            ResultSet models = Database.executeQuery("SELECT * FROM model");
            ResultSet colors = Database.executeQuery("SELECT * FROM color");

            DefaultTableModel dtm = (DefaultTableModel) brandTable.getModel();
            dtm.setRowCount(0);

            while (brands.next()) {
                Vector<String> row = new Vector();
                row.add("#Brand_ID" + brands.getString("brand_id"));
                row.add(brands.getString("brand_name"));
                dtm.addRow(row);
            }

            brandTable.setModel(dtm);

            DefaultTableModel dtm2 = (DefaultTableModel) modelTable.getModel();
            dtm2.setRowCount(0);

            while (models.next()) {
                Vector<String> row = new Vector();
                row.add("#Model_ID" + models.getString("model_id"));
                row.add(models.getString("model_name"));
                dtm2.addRow(row);
            }

            modelTable.setModel(dtm2);

            DefaultTableModel dtm3 = (DefaultTableModel) colorTable.getModel();
            dtm3.setRowCount(0);

            while (colors.next()) {
                Vector<String> row = new Vector();
                row.add("#Color_ID" + colors.getString("color_id"));
                row.add(colors.getString("color_name"));
                dtm3.addRow(row);
            }

            colorTable.setModel(dtm3);

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    private void initVehicleInfoTab() {

        brandPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        modelPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        colorPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        registerBtn1.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        brandField.putClientProperty("JComponent.roundRect", true);
        modelField.putClientProperty("JComponent.roundRect", true);
        colorField.putClientProperty("JComponent.roundRect", true);

        new CustomTableHeader(modelTable.getTableHeader()).initHeader();
        new CustomTableHeader(brandTable.getTableHeader()).initHeader();
        new CustomTableHeader(colorTable.getTableHeader()).initHeader();

    }

    private void loadComboData() {

        try {

            ResultSet brands = Database.executeQuery("SELECT brand_name FROM brand");
            Vector<String> brandData = new Vector();
            brandData.add("Vehicle Brand");
            while (brands.next()) {
                brandData.add(brands.getString("brand_name"));
            }

            brandCombo.setModel(new DefaultComboBoxModel<>(brandData));

            ResultSet models = Database.executeQuery("SELECT model_name FROM model");
            Vector<String> modelData = new Vector();
            modelData.add("Vehicle Model");
            while (models.next()) {
                modelData.add(models.getString("model_name"));
            }

            modelCombo.setModel(new DefaultComboBoxModel<>(modelData));

            ResultSet vehicleTypes = Database.executeQuery("SELECT vehicle_type_name FROM vehicle_types");
            Vector<String> vehicleTypeData = new Vector();
            vehicleTypeData.add("Vehicle Type");
            while (vehicleTypes.next()) {
                vehicleTypeData.add(vehicleTypes.getString("vehicle_type_name"));
            }

            vehicleCombo.setModel(new DefaultComboBoxModel<>(vehicleTypeData));

            ResultSet colors = Database.executeQuery("SELECT color_name FROM color");
            Vector<String> colorData = new Vector();
            colorData.add("Vehicle Color");
            while (colors.next()) {
                colorData.add(colors.getString("color_name"));
            }

            colorCombo.setModel(new DefaultComboBoxModel<>(colorData));

        } catch (SQLException e) {
            Loggers.logger.severe("Error loading combo box data for vehicle information.");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred:", e);
        }
    }

    private void init() {
        imageShowPanel2.putClientProperty(FlatClientProperties.STYLE, "arc:30");

        seatTextField.putClientProperty("JComponent.roundRect", true);
        costTextField.putClientProperty("JComponent.roundRect", true);
        vehicleNoTextField.putClientProperty("JComponent.roundRect", true);

        chooseBtn.putClientProperty(FlatClientProperties.STYLE, "arc:50");
        registerBtn.putClientProperty(FlatClientProperties.STYLE, "arc:50");
    }

    private void chooseImage() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Vehicle Image");

        chooser.setAcceptAllFileFilterUsed(false);
        chooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Image Files", "jpg", "png", "jpeg", "gif"));

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();

            try {

                File imageFolder = new File("Images");
                if (!imageFolder.exists()) {
                    imageFolder.mkdir();
                }

                String fileName = System.currentTimeMillis() + "_" + selectedFile.getName();
                vehicleImage = "Image/" + fileName;
                File destinationFile = new File(imageFolder, fileName);
                Files.copy(
                        selectedFile.toPath(),
                        destinationFile.toPath(),
                        StandardCopyOption.REPLACE_EXISTING);

                showImage(destinationFile);

                Loggers.logger.info("Vehicle Image added.. Image path : " + vehicleImage);

            } catch (IOException e) {
                Loggers.logger.severe("Error Image loading.");
                Loggers.logger.log(Level.SEVERE, "IO Exception occurred:", e.toString());
            }
        }
    }

    private void showImage(File imageFile) {
        ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
        Image image = icon.getImage().getScaledInstance(400, 260, Image.SCALE_SMOOTH);
        imageShowLabel2.setIcon(new ImageIcon(image));
    }

    private void addVehicle() {

        String seatCount = seatTextField.getText();
        String cost = costTextField.getText();
        String vehicleNo = vehicleNoTextField.getText();
        String fuel = String.valueOf(fuelCombo.getSelectedItem());
        String transmission = String.valueOf(transmissionCombo.getSelectedItem());
        String vhicleStatus = String.valueOf(statusCombo.getSelectedItem());
        Integer air = (airCombo.getSelectedIndex() == 0 ? 1 : 0);
        Integer model = modelCombo.getSelectedIndex();
        Integer brand = brandCombo.getSelectedIndex();
        Integer color = colorCombo.getSelectedIndex();
        Integer type = vehicleCombo.getSelectedIndex();

        try {

            ResultSet isAdded = Database.executeQuery("SELECT * FROM vehicle WHERE vehicle_no = '" + vehicleNo + "' ");

            if (isAdded.next()) {
                JOptionPane
                        .showMessageDialog(null,
                                "This Vehicle is already exists", "Product duplicate error",
                                JOptionPane.ERROR);
            } else {

                boolean isDone = Database
                        .executeUpdate("INSERT INTO vehicle \n"
                                + "(`vehicle_no`,`air_conditioned` , `rent_per_day` , `fuel_type` , `transmission` , `seat_count` \n"
                                + ", `vehicle_status` , `model_id` , `brand_id`,`color_id` , `vehicle_types`)\n"
                                + "VALUE ( '" + vehicleNo + "', '" + air + "',"
                                + " '" + cost + "', '" + fuel + "', '" + transmission + "',"
                                + " '" + seatCount + "', '" + vhicleStatus + "', '" + model + "',"
                                + " '" + brand + "', '" + color + "', '" + type + "')");

                if (isDone) {
                    ResultSet resultId = Database.executeQuery("SELECT LAST_INSERT_ID()");
                    if (resultId.next()) {

                        Integer insertedId = resultId.getInt(1);
                        Database.executeUpdate("INSERT INTO vehicle_image \n"
                                + "(`image_src`, `vehicle_id`) VALUES ('" + vehicleImage + "', '" + insertedId + "')");

                        JOptionPane.showMessageDialog(null,
                                "Vehicle is added", "Vehicle added message",
                                JOptionPane.INFORMATION_MESSAGE);
                    }

                    Loggers.logger.info("Vehicle registration completed. Vehicle number: " + vehicleNo);

                }
            }

        } catch (SQLException e) {
            Loggers.logger.severe("Unexpected error occurred while adding a new vehicle.");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred:", e.toString());
        }
    }

    private synchronized void vehicleInfoSave() {

        String brandName = brandField.getText().trim();
        String modelName = modelField.getText().trim();
        String colorName = colorField.getText().trim();

        if (!brandName.isEmpty()) {
            try {
                ResultSet isHave = Database
                        .executeQuery("SELECT * FROM brand WHERE brand_name = '" + brandName + "'");
                if (isHave.next()) {
                    brandResponse.setText(brandName + " * This Brand already exists.");
                } else {
                    boolean isAdded = Database
                            .executeUpdate("INSERT INTO brand (brand_name) VALUES ('" + brandName + "')");
                    if (isAdded) {
                        brandResponse.setText(brandName + " * Brand added successfully.");
                        brandField.setText("");
                    }
                }
            } catch (SQLException e) {
                Loggers.logger.severe("Unexpected error occurred while adding a new Brand Name.");
                Loggers.logger.log(Level.SEVERE, "SQL Exception occurred:", e.toString());
            }
        } else {
            brandResponse.setText("");
        }

        if (!modelName.isEmpty()) {
            try {
                ResultSet isHave = Database
                        .executeQuery("SELECT * FROM model WHERE model_name = '" + modelName + "'");
                if (isHave.next()) {
                    modelResponse.setText(modelName + " * This Model already exists.");
                } else {
                    boolean isAdded = Database
                            .executeUpdate("INSERT INTO model (model_name) VALUES ('" + modelName + "')");
                    if (isAdded) {
                        modelResponse.setText(modelName + " * Model added successfully.");
                        modelField.setText("");
                    }
                }
            } catch (SQLException e) {
                Loggers.logger.severe("Unexpected error occurred while adding a new Model Name.");
                Loggers.logger.log(Level.SEVERE, "SQL Exception occurred:", e.toString());
            }
        } else {
            modelResponse.setText("");
        }

        if (!colorName.isEmpty()) {
            try {
                ResultSet isHave = Database
                        .executeQuery("SELECT * FROM color WHERE color_name = '" + colorName + "'");
                if (isHave.next()) {
                    colorResponse.setText(colorName + " * This Color already exists.");
                } else {
                    boolean isAdded = Database
                            .executeUpdate("INSERT INTO color (color_name) VALUES ('" + colorName + "')");
                    if (isAdded) {
                        colorResponse.setText(colorName + " * Color added successfully.");
                        colorField.setText("");
                    }
                }
            } catch (SQLException e) {
                Loggers.logger.severe("Unexpected error occurred while adding a new Color Name.");
                Loggers.logger.log(Level.SEVERE, "SQL Exception occurred:", e.toString());
            }
        } else {
            colorResponse.setText("");
        }

        loadVehicleInfoTabData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel11 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        chooseBtn = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        brandCombo = new javax.swing.JComboBox<>();
        modelCombo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        registerBtn = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        vehicleCombo = new javax.swing.JComboBox<>();
        fuelCombo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        seatTextField = new javax.swing.JTextField();
        costTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        statusCombo = new javax.swing.JComboBox<>();
        colorCombo = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        imageShowPanel2 = new javax.swing.JPanel();
        imageShowLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        transmissionCombo = new javax.swing.JComboBox<>();
        airCombo = new javax.swing.JComboBox<>();
        vehicleNoTextField = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        modelField = new javax.swing.JTextField();
        brandField = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        colorField = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        registerBtn1 = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        brandPanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        brandTable = new javax.swing.JTable();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel22 = new javax.swing.JLabel();
        brandResponse = new javax.swing.JLabel();
        modelPanel = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        modelTable = new javax.swing.JTable();
        jLabel24 = new javax.swing.JLabel();
        modelResponse = new javax.swing.JLabel();
        colorPanel = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        colorTable = new javax.swing.JTable();
        jLabel25 = new javax.swing.JLabel();
        colorResponse = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel23 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        responseAllTable = new javax.swing.JLabel();

        setBackground(new java.awt.Color(34, 34, 34));

        jLabel11.setFont(new java.awt.Font("Inter 18pt Medium", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Vehicle Register");

        jTabbedPane1.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(34, 34, 34));

        jLabel8.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(180, 180, 180));
        jLabel8.setText("Select Air Conditioned");

        chooseBtn.setBackground(new java.awt.Color(255, 255, 255));
        chooseBtn.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 15)); // NOI18N
        chooseBtn.setForeground(new java.awt.Color(0, 0, 0));
        chooseBtn.setText("Choose");
        chooseBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        chooseBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseBtnActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(34, 34, 34));
        jPanel2.setLayout(new java.awt.GridLayout(1, 2, 30, 0));

        brandCombo.setBackground(new java.awt.Color(23, 23, 23));
        brandCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        brandCombo.setForeground(new java.awt.Color(255, 255, 255));
        brandCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Brand" }));
        brandCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(brandCombo);

        modelCombo.setBackground(new java.awt.Color(23, 23, 23));
        modelCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        modelCombo.setForeground(new java.awt.Color(255, 255, 255));
        modelCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Model" }));
        modelCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(modelCombo);

        jLabel3.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(180, 180, 180));
        jLabel3.setText("Select Vehicle Type");

        jLabel9.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(180, 180, 180));
        jLabel9.setText("Select Color");

        jLabel2.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(180, 180, 180));
        jLabel2.setText("Vehicle Image");

        jLabel7.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(180, 180, 180));
        jLabel7.setText("Select Fuel Type");

        jLabel13.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(180, 180, 180));
        jLabel13.setText("Seat Capacity");

        jLabel6.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(180, 180, 180));
        jLabel6.setText("Select Model");

        registerBtn.setBackground(new java.awt.Color(255, 255, 255));
        registerBtn.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 15)); // NOI18N
        registerBtn.setForeground(new java.awt.Color(0, 0, 0));
        registerBtn.setText("Register");
        registerBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        registerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerBtnActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(34, 34, 34));
        jPanel3.setPreferredSize(new java.awt.Dimension(180, 22));
        jPanel3.setLayout(new java.awt.GridLayout(1, 2, 30, 0));

        vehicleCombo.setBackground(new java.awt.Color(23, 23, 23));
        vehicleCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleCombo.setForeground(new java.awt.Color(255, 255, 255));
        vehicleCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vehicle Type" }));
        vehicleCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel3.add(vehicleCombo);

        fuelCombo.setBackground(new java.awt.Color(23, 23, 23));
        fuelCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        fuelCombo.setForeground(new java.awt.Color(255, 255, 255));
        fuelCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fuel Type", "Petrol", "Diesel" }));
        fuelCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel3.add(fuelCombo);

        jLabel5.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(180, 180, 180));
        jLabel5.setText("Select Status");

        jPanel4.setBackground(new java.awt.Color(34, 34, 34));
        jPanel4.setPreferredSize(new java.awt.Dimension(180, 22));
        jPanel4.setLayout(new java.awt.GridLayout(1, 0, 20, 0));

        seatTextField.setBackground(new java.awt.Color(23, 23, 23));
        seatTextField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        seatTextField.setBorder(null);
        seatTextField.setMargin(new java.awt.Insets(2, 20, 2, 6));
        jPanel4.add(seatTextField);

        costTextField.setBackground(new java.awt.Color(23, 23, 23));
        costTextField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        costTextField.setBorder(null);
        costTextField.setMargin(new java.awt.Insets(2, 20, 2, 6));
        jPanel4.add(costTextField);

        jLabel1.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(180, 180, 180));
        jLabel1.setText("Vehicle Number ( WP-ABC-1234 )");

        jLabel4.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(180, 180, 180));
        jLabel4.setText("Select Transmission");

        jPanel5.setBackground(new java.awt.Color(34, 34, 34));
        jPanel5.setPreferredSize(new java.awt.Dimension(180, 22));
        jPanel5.setLayout(new java.awt.GridLayout(1, 2, 30, 0));

        statusCombo.setBackground(new java.awt.Color(23, 23, 23));
        statusCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        statusCombo.setForeground(new java.awt.Color(255, 255, 255));
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vehicle Status", "Booked", "Available", "Maintenance", "Deactive" }));
        statusCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel5.add(statusCombo);

        colorCombo.setBackground(new java.awt.Color(23, 23, 23));
        colorCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        colorCombo.setForeground(new java.awt.Color(255, 255, 255));
        colorCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Color" }));
        colorCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel5.add(colorCombo);

        jLabel10.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(180, 180, 180));
        jLabel10.setText("Select Brand");

        jLabel12.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(180, 180, 180));
        jLabel12.setText("Cost Per Day ( 8000 )");

        imageShowPanel2.setBackground(new java.awt.Color(23, 23, 23));

        imageShowLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout imageShowPanel2Layout = new javax.swing.GroupLayout(imageShowPanel2);
        imageShowPanel2.setLayout(imageShowPanel2Layout);
        imageShowPanel2Layout.setHorizontalGroup(
            imageShowPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(imageShowLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        imageShowPanel2Layout.setVerticalGroup(
            imageShowPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(imageShowLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jPanel6.setBackground(new java.awt.Color(34, 34, 34));
        jPanel6.setPreferredSize(new java.awt.Dimension(180, 22));
        jPanel6.setLayout(new java.awt.GridLayout(1, 2, 30, 0));

        transmissionCombo.setBackground(new java.awt.Color(23, 23, 23));
        transmissionCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        transmissionCombo.setForeground(new java.awt.Color(255, 255, 255));
        transmissionCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Transmission", "Manual", "Automatic" }));
        transmissionCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel6.add(transmissionCombo);

        airCombo.setBackground(new java.awt.Color(23, 23, 23));
        airCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        airCombo.setForeground(new java.awt.Color(255, 255, 255));
        airCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Yes", "No" }));
        airCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel6.add(airCombo);

        vehicleNoTextField.setBackground(new java.awt.Color(23, 23, 23));
        vehicleNoTextField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleNoTextField.setBorder(null);
        vehicleNoTextField.setMargin(new java.awt.Insets(2, 20, 2, 6));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(187, 187, 187)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(chooseBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(imageShowPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 186, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(207, 207, 207)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(registerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(vehicleNoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(184, 184, 184)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(164, 164, 164)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(164, 164, 164)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(196, 196, 196)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(166, 249, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel10)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(imageShowPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(chooseBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel7))
                        .addGap(12, 12, 12)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel8))
                        .addGap(12, 12, 12)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel9))
                        .addGap(12, 12, 12)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel12))
                        .addGap(12, 12, 12)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(vehicleNoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(registerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(46, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Vehicle Register", jPanel1);

        jPanel7.setBackground(new java.awt.Color(34, 34, 34));

        modelField.setBackground(new java.awt.Color(23, 23, 23));
        modelField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        modelField.setBorder(null);
        modelField.setMargin(new java.awt.Insets(2, 20, 2, 6));

        brandField.setBackground(new java.awt.Color(23, 23, 23));
        brandField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        brandField.setBorder(null);
        brandField.setMargin(new java.awt.Insets(2, 20, 2, 6));

        jLabel15.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(180, 180, 180));
        jLabel15.setText("Type Vehicle Model");

        jLabel16.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(180, 180, 180));
        jLabel16.setText("Type Vehicle Color");

        colorField.setBackground(new java.awt.Color(23, 23, 23));
        colorField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        colorField.setBorder(null);
        colorField.setMargin(new java.awt.Insets(2, 20, 2, 6));

        jLabel17.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(180, 180, 180));
        jLabel17.setText("Type Vehicle Brand");

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        registerBtn1.setBackground(new java.awt.Color(255, 255, 255));
        registerBtn1.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 15)); // NOI18N
        registerBtn1.setForeground(new java.awt.Color(0, 0, 0));
        registerBtn1.setText("Register");
        registerBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        registerBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerBtn1ActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("** You can add one or more details — Brand, Model, or Color — as needed");

        jLabel21.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("** Duplicate entries are not allowed for Brand, Model, or Color");

        brandPanel.setBackground(new java.awt.Color(23, 23, 23));

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(23, 23, 23)));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        brandTable.setBackground(new java.awt.Color(23, 23, 23));
        brandTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        brandTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Brand ID", "Brand Name"
            }
        ));
        brandTable.setRowHeight(30);
        brandTable.setShowHorizontalLines(true);
        jScrollPane1.setViewportView(brandTable);

        jPanel9.setBackground(new java.awt.Color(23, 23, 23));

        jScrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(23, 23, 23)));

        jTable2.setBackground(new java.awt.Color(23, 23, 23));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Brand ID", "Brand Name"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jLabel22.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Brands");

        brandResponse.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        brandResponse.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout brandPanelLayout = new javax.swing.GroupLayout(brandPanel);
        brandPanel.setLayout(brandPanelLayout);
        brandPanelLayout.setHorizontalGroup(
            brandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(brandPanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(brandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(brandPanelLayout.createSequentialGroup()
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(brandResponse, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 399, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(brandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(brandPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(437, Short.MAX_VALUE)))
        );
        brandPanelLayout.setVerticalGroup(
            brandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(brandPanelLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(brandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(brandResponse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
            .addGroup(brandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(brandPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        modelPanel.setBackground(new java.awt.Color(23, 23, 23));

        jScrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(23, 23, 23)));
        jScrollPane4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        modelTable.setBackground(new java.awt.Color(23, 23, 23));
        modelTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        modelTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Model ID", "Model Name"
            }
        ));
        modelTable.setRowHeight(30);
        modelTable.setShowHorizontalLines(true);
        jScrollPane4.setViewportView(modelTable);

        jLabel24.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Models");

        modelResponse.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        modelResponse.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout modelPanelLayout = new javax.swing.GroupLayout(modelPanel);
        modelPanel.setLayout(modelPanelLayout);
        modelPanelLayout.setHorizontalGroup(
            modelPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(modelPanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(modelPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(modelPanelLayout.createSequentialGroup()
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(modelResponse, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        modelPanelLayout.setVerticalGroup(
            modelPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(modelPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(modelPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                    .addComponent(modelResponse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        colorPanel.setBackground(new java.awt.Color(23, 23, 23));

        jScrollPane6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(23, 23, 23)));
        jScrollPane6.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane6.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        colorTable.setBackground(new java.awt.Color(23, 23, 23));
        colorTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        colorTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Color ID", "Color Name"
            }
        ));
        colorTable.setRowHeight(30);
        colorTable.setShowHorizontalLines(true);
        jScrollPane6.setViewportView(colorTable);

        jLabel25.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Colors");

        colorResponse.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        colorResponse.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout colorPanelLayout = new javax.swing.GroupLayout(colorPanel);
        colorPanel.setLayout(colorPanelLayout);
        colorPanelLayout.setHorizontalGroup(
            colorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(colorPanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(colorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(colorPanelLayout.createSequentialGroup()
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(colorResponse, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        colorPanelLayout.setVerticalGroup(
            colorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(colorPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(colorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(colorResponse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel23.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("** Added Items");

        jButton1.setBackground(new java.awt.Color(23, 23, 23));
        jButton1.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        jButton1.setText("Refresh All Tables");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        responseAllTable.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(registerBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(brandField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(modelField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(colorField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel16, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, 1, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(465, 465, 465)
                        .addComponent(responseAllTable, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(240, 240, 240)
                        .addComponent(colorPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(brandPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(modelPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64)
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(brandField, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(modelField, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(colorField, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(registerBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel23))
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(responseAllTable, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(modelPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(brandPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(colorPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.DEFAULT_SIZE, 692, Short.MAX_VALUE)
                        .addComponent(jSeparator1)))
                .addGap(30, 30, 30))
        );

        jTabbedPane1.addTab("Vehicle Info Setup", jPanel7);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jTabbedPane1))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(jTabbedPane1)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void chooseBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseBtnActionPerformed
        chooseImage();
    }//GEN-LAST:event_chooseBtnActionPerformed

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        addVehicle();
    }//GEN-LAST:event_registerBtnActionPerformed

    private void registerBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtn1ActionPerformed
        vehicleInfoSave();
    }//GEN-LAST:event_registerBtn1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        loadVehicleInfoTabData();
        responseAllTable.setText("Tables Reloading....");
        new Timer(3000, (ActionEvent e) -> {
            responseAllTable.setText("");
        }).start();
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> airCombo;
    private javax.swing.JComboBox<String> brandCombo;
    private javax.swing.JTextField brandField;
    private javax.swing.JPanel brandPanel;
    private javax.swing.JLabel brandResponse;
    private javax.swing.JTable brandTable;
    private javax.swing.JButton chooseBtn;
    private javax.swing.JComboBox<String> colorCombo;
    private javax.swing.JTextField colorField;
    private javax.swing.JPanel colorPanel;
    private javax.swing.JLabel colorResponse;
    private javax.swing.JTable colorTable;
    private javax.swing.JTextField costTextField;
    private javax.swing.JComboBox<String> fuelCombo;
    private javax.swing.JLabel imageShowLabel;
    private javax.swing.JLabel imageShowLabel1;
    private javax.swing.JLabel imageShowLabel2;
    private javax.swing.JPanel imageShowPanel;
    private javax.swing.JPanel imageShowPanel1;
    private javax.swing.JPanel imageShowPanel2;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable5;
    private javax.swing.JComboBox<String> modelCombo;
    private javax.swing.JTextField modelField;
    private javax.swing.JPanel modelPanel;
    private javax.swing.JLabel modelResponse;
    private javax.swing.JTable modelTable;
    private javax.swing.JButton registerBtn;
    private javax.swing.JButton registerBtn1;
    private javax.swing.JLabel responseAllTable;
    private javax.swing.JTextField seatTextField;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JComboBox<String> transmissionCombo;
    private javax.swing.JComboBox<String> vehicleCombo;
    private javax.swing.JTextField vehicleNoTextField;
    // End of variables declaration//GEN-END:variables
}
