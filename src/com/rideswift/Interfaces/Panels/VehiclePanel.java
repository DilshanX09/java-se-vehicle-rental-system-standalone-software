package com.rideswift.Interfaces.Panels;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.rideswift.Connection.Database;
import com.rideswift.CustomRenderComponent.ActionButtonRender;
import com.rideswift.CustomRenderComponent.CustomTableHeader;
import com.rideswift.Loggers.Loggers;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.io.InputStream;
import javax.swing.SwingUtilities;
import javax.swing.table.TableColumn;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.RowFilter;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

public class VehiclePanel extends javax.swing.JPanel {

    private TableRowSorter<DefaultTableModel> filter;

    public VehiclePanel() {
        initComponents();
        init();
        initTable();
        loadVehicleInformation();
    }

    private void loadVehicleInformation() {
        try {

            ResultSet result = Database.executeQuery("SELECT vehicle_id , brand_name , model_name , vehicle_no , \n"
                    + "fuel_type , transmission , seat_count , air_conditioned , \n"
                    + "rent_per_day , color_name ,vehicle_status  FROM vehicle\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "INNER JOIN color ON vehicle.color_id = color.color_id\n"
                    + "INNER JOIN vehicle_types ON vehicle.vehicle_types = vehicle_types.Vehicle_type ORDER BY vehicle_id ASC ");

            DefaultTableModel dtm = (DefaultTableModel) vehicleTable.getModel();
            dtm.setRowCount(0);

            while (result.next()) {
                Vector<String> row = new Vector();
                row.add("#WI_" + result.getString("vehicle_id"));
                row.add(result.getString("brand_name"));
                row.add(result.getString("model_name"));
                row.add(result.getString("vehicle_no"));
                row.add(result.getString("fuel_type"));
                row.add(result.getString("transmission"));
                row.add(result.getString("seat_count"));
                row.add(result.getString("air_conditioned").equals("1") ? "Yes" : "No");
                row.add(result.getString("vehicle_status"));
                row.add(result.getString("color_name"));
                row.add("LKR " + result.getString("rent_per_day") + "0");

                dtm.addRow(row);
            }

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Vehicle Information Table Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }

        DefaultTableModel model = (DefaultTableModel) vehicleTable.getModel();
        filter = new TableRowSorter<>(model);
        vehicleTable.setRowSorter(filter);

    }

    private void printVehicleInformation() {
        try {

            InputStream filePath = getClass()
                    .getClassLoader()
                    .getResourceAsStream("com/rideswift/Reports/Vehicle_Report.jasper");

            HashMap<String, Object> params = new HashMap();

            JRTableModelDataSource dataSource = new JRTableModelDataSource(vehicleTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, params, dataSource);
            JasperViewer.viewReport(fillReport, false);

            String reportFileName = "Reports/Vehicle_Report_" + System.currentTimeMillis() + ".pdf";
            JasperExportManager.exportReportToPdfFile(fillReport, reportFileName);

            Loggers.logger.log(Level.INFO, "Vehicle Information report generated successfully : " + reportFileName);

        } catch (JRException e) {
            Loggers.logger.severe("Failed to generate Vehicle Information Report");
            Loggers.logger.log(Level.SEVERE, "JR Exception occurred: " + e.toString());
        }

    }

    private void initTable() {

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(VehiclePanel.this);
        TableColumn actionColumn = vehicleTable.getColumn("Action");
        ActionButtonRender actionBtn = new ActionButtonRender();

        actionBtn.actionButton(actionColumn, vehicleTable, "vehicleModel", parent);
        new CustomTableHeader(vehicleTable.getTableHeader()).initHeader();
    }

    private void init() {
        vehicleReportBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Download.svg", 25, 25));
        vehicleReportBtn.putClientProperty(FlatClientProperties.STYLE, "arc:10");
        vehicleTableBgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        reloadBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        searchField.putClientProperty("JComponent.roundRect", true);
        searchBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        searchBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Search.svg", 25, 25));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jRadioButton1 = new javax.swing.JRadioButton();
        jLabel11 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        vehicleStatusCombo = new javax.swing.JComboBox<>();
        fuelCombo = new javax.swing.JComboBox<>();
        airCombo = new javax.swing.JComboBox<>();
        transmissoinCombo = new javax.swing.JComboBox<>();
        searchField = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        reloadBtn = new javax.swing.JButton();
        responseLabel = new javax.swing.JLabel();
        vehicleTableBgPanel = new javax.swing.JPanel();
        bookingTableScrollPane = new javax.swing.JScrollPane();
        vehicleTable = new javax.swing.JTable();
        vehicleReportBtn = new javax.swing.JButton();

        jRadioButton1.setText("jRadioButton1");

        setBackground(new java.awt.Color(34, 34, 34));

        jLabel11.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Vehicle Information");

        jPanel1.setBackground(new java.awt.Color(34, 34, 34));
        jPanel1.setLayout(new java.awt.GridLayout(1, 6, 10, 0));

        vehicleStatusCombo.setBackground(new java.awt.Color(23, 23, 23));
        vehicleStatusCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleStatusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vehicle Status", "Booked", "Available", "Maintenance", "Deactive" }));
        vehicleStatusCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vehicleStatusComboActionPerformed(evt);
            }
        });
        jPanel1.add(vehicleStatusCombo);

        fuelCombo.setBackground(new java.awt.Color(23, 23, 23));
        fuelCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        fuelCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fuel Type", "Petrol", "Diesel" }));
        fuelCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fuelComboActionPerformed(evt);
            }
        });
        jPanel1.add(fuelCombo);

        airCombo.setBackground(new java.awt.Color(23, 23, 23));
        airCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        airCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Air Conditioned", "Yes", "No" }));
        airCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                airComboActionPerformed(evt);
            }
        });
        jPanel1.add(airCombo);

        transmissoinCombo.setBackground(new java.awt.Color(23, 23, 23));
        transmissoinCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        transmissoinCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Transmission", "Manual", "Automatic" }));
        transmissoinCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                transmissoinComboActionPerformed(evt);
            }
        });
        jPanel1.add(transmissoinCombo);

        searchField.setBackground(new java.awt.Color(23, 23, 23));
        searchField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        searchField.setBorder(null);
        searchField.setMargin(new java.awt.Insets(2, 20, 2, 6));

        searchBtn.setBackground(new java.awt.Color(23, 23, 23));
        searchBtn.setBorder(null);
        searchBtn.setBorderPainted(false);
        searchBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        searchBtn.setFocusPainted(false);
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });

        reloadBtn.setBackground(new java.awt.Color(23, 23, 23));
        reloadBtn.setBorder(null);
        reloadBtn.setBorderPainted(false);
        reloadBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        reloadBtn.setFocusPainted(false);
        reloadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadBtnActionPerformed(evt);
            }
        });

        responseLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N

        vehicleTableBgPanel.setBackground(new java.awt.Color(23, 23, 23));

        bookingTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));
        bookingTableScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        bookingTableScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        vehicleTable.setBackground(new java.awt.Color(23, 23, 23));
        vehicleTable.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(43, 43, 43)));
        vehicleTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Vehicle ID", "Brand", "Model", "Vehicle No", "Fuel Type", "Transmission", "Seat Count", "AC", "Status", "Color", "Rent Per Day", "Action"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        vehicleTable.setRowHeight(50);
        vehicleTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        vehicleTable.setShowHorizontalLines(true);
        vehicleTable.setVerifyInputWhenFocusTarget(false);
        bookingTableScrollPane.setViewportView(vehicleTable);
        if (vehicleTable.getColumnModel().getColumnCount() > 0) {
            vehicleTable.getColumnModel().getColumn(6).setPreferredWidth(3);
            vehicleTable.getColumnModel().getColumn(7).setPreferredWidth(2);
            vehicleTable.getColumnModel().getColumn(8).setPreferredWidth(4);
            vehicleTable.getColumnModel().getColumn(9).setPreferredWidth(3);
            vehicleTable.getColumnModel().getColumn(11).setPreferredWidth(0);
        }

        vehicleReportBtn.setBackground(new java.awt.Color(34, 34, 34));
        vehicleReportBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleReportBtn.setText("Export Report");
        vehicleReportBtn.setBorderPainted(false);
        vehicleReportBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        vehicleReportBtn.setFocusPainted(false);
        vehicleReportBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vehicleReportBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout vehicleTableBgPanelLayout = new javax.swing.GroupLayout(vehicleTableBgPanel);
        vehicleTableBgPanel.setLayout(vehicleTableBgPanelLayout);
        vehicleTableBgPanelLayout.setHorizontalGroup(
            vehicleTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, vehicleTableBgPanelLayout.createSequentialGroup()
                .addGroup(vehicleTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(vehicleTableBgPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(vehicleReportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(vehicleTableBgPanelLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(bookingTableScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1362, Short.MAX_VALUE)))
                .addGap(23, 23, 23))
        );
        vehicleTableBgPanelLayout.setVerticalGroup(
            vehicleTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vehicleTableBgPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(vehicleReportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(bookingTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 657, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(vehicleTableBgPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(jLabel11))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 756, Short.MAX_VALUE)
                                .addGap(48, 48, 48)
                                .addComponent(responseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(responseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(vehicleTableBgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void reloadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtnActionPerformed
        loadVehicleInformation();
        responseLabel.setText("Vehicle Table Refresh...!");
        new Timer(3000, (ActionEvent e) -> {
            responseLabel.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            filter.setRowFilter(null);
        } else {
            filter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }//GEN-LAST:event_searchBtnActionPerformed

    private void vehicleStatusComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vehicleStatusComboActionPerformed
        if (vehicleStatusCombo.getSelectedIndex() != 0) {
            filter.setRowFilter(RowFilter.regexFilter("(?i)"
                    + String.valueOf(vehicleStatusCombo.getSelectedItem())));
        } else {
            filter.setRowFilter(null);
        }
    }//GEN-LAST:event_vehicleStatusComboActionPerformed

    private void fuelComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fuelComboActionPerformed
        if (fuelCombo.getSelectedIndex() != 0) {
            filter.setRowFilter(RowFilter.regexFilter("(?i)"
                    + String.valueOf(fuelCombo.getSelectedItem())));
        } else {
            filter.setRowFilter(null);
        }
    }//GEN-LAST:event_fuelComboActionPerformed

    private void airComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_airComboActionPerformed
        if (airCombo.getSelectedIndex() != 0) {
            filter.setRowFilter(RowFilter.regexFilter("(?i)"
                    + String.valueOf(airCombo.getSelectedItem())));
        } else {
            filter.setRowFilter(null);
        }
    }//GEN-LAST:event_airComboActionPerformed

    private void transmissoinComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_transmissoinComboActionPerformed
        if (transmissoinCombo.getSelectedIndex() != 0) {
            filter.setRowFilter(RowFilter.regexFilter("(?i)"
                    + String.valueOf(transmissoinCombo.getSelectedItem())));
        } else {
            filter.setRowFilter(null);
        }
    }//GEN-LAST:event_transmissoinComboActionPerformed

    private void vehicleReportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vehicleReportBtnActionPerformed
        printVehicleInformation();
    }//GEN-LAST:event_vehicleReportBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> airCombo;
    private javax.swing.JScrollPane bookingTableScrollPane;
    private javax.swing.JComboBox<String> fuelCombo;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JLabel responseLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchField;
    private javax.swing.JComboBox<String> transmissoinCombo;
    private javax.swing.JButton vehicleReportBtn;
    private javax.swing.JComboBox<String> vehicleStatusCombo;
    private javax.swing.JTable vehicleTable;
    private javax.swing.JPanel vehicleTableBgPanel;
    // End of variables declaration//GEN-END:variables
}
