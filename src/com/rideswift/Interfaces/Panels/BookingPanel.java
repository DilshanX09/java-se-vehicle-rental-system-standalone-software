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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableRowSorter;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

public class BookingPanel extends javax.swing.JPanel {

    private TableRowSorter<DefaultTableModel> filter;

    public BookingPanel() {
        initComponents();
        init();
        initTable();
        loadBookingTableData();
    }

    private void loadBookingTableData() {

        try {

            ResultSet result = Database.executeQuery("SELECT CONCAT(first_name , \" \" , last_name) AS customer_name ,\n"
                    + "CONCAT(brand_name, \" \" , model_name) AS booked_vehicle,\n"
                    + "vehicle_no , email , mobile , days , total_rent , start_date , end_date , booking_id , booking_status FROM `bookings` \n"
                    + "INNER JOIN users ON users.user_id = bookings.user_id \n"
                    + "INNER JOIN vehicle ON vehicle.vehicle_id = bookings.vehicle_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id");

            DefaultTableModel dtm = (DefaultTableModel) bookingTable.getModel();

            dtm.setRowCount(0);

            while (result.next()) {
                Vector<String> row = new Vector();
                row.add("#B_" + result.getString("booking_id"));
                row.add(result.getString("customer_name"));
                row.add(result.getString("booked_vehicle"));
                row.add(result.getString("vehicle_no"));
                row.add(result.getString("booking_status"));
                row.add(result.getString("email"));
                row.add(result.getString("mobile"));
                row.add(result.getString("days"));
                row.add(result.getString("start_date"));
                row.add(result.getString("end_date"));
                row.add("LKR " + result.getString("total_rent") + "0");
                dtm.addRow(row);
            }

            filter = new TableRowSorter<>((DefaultTableModel) bookingTable.getModel());
            bookingTable.setRowSorter(filter);

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Vehicle Booking Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void filterTable() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            filter.setRowFilter(null);
        } else {
            filter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }

    private void init() {
        tableBgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        reportBtn.putClientProperty(FlatClientProperties.STYLE, "arc:10");
        reloadBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        searchField.putClientProperty("JComponent.roundRect", true);
        searchBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        searchBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Search.svg", 25, 25));
        reloadBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        reportBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Download.svg", 25, 25));
    }

    private void initTable() {

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(BookingPanel.this);
        TableColumn actionColumn = bookingTable.getColumn("Action");
        ActionButtonRender actionBtn = new ActionButtonRender();

        actionBtn.actionButton(actionColumn, bookingTable, "bookingModel", parent);
        new CustomTableHeader(bookingTable.getTableHeader()).initHeader();
    }

    private void printBookingReport() {
        try {

            InputStream filePath = getClass()
                    .getClassLoader()
                    .getResourceAsStream("com/rideswift/Reports/Vehicle_Booking_Report.jasper");

            HashMap<String, Object> params = new HashMap();

            JRTableModelDataSource dataSrouce = new JRTableModelDataSource(bookingTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, params, dataSrouce);
            JasperViewer.viewReport(fillReport, false);

             String reportFileName = "Reports/Booking_Report_" + System.currentTimeMillis() + ".pdf";
            JasperExportManager.exportReportToPdfFile(fillReport, reportFileName);

            Loggers.logger.log(Level.INFO, "Vehicle booking report generated successfully: " + reportFileName);

        } catch (JRException e) {
            Loggers.logger.severe("Failed to generate Vehicle Booking Report");
            Loggers.logger.log(Level.SEVERE, "JR Exception occurred: " + e.toString());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        gridComboPanel = new javax.swing.JPanel();
        statusCombo = new javax.swing.JComboBox<>();
        searchField = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        reloadBtn = new javax.swing.JButton();
        responseLabel = new javax.swing.JLabel();
        tableBgPanel = new javax.swing.JPanel();
        bookingTableScrollPane = new javax.swing.JScrollPane();
        bookingTable = new javax.swing.JTable();
        reportBtn = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setBackground(new java.awt.Color(34, 34, 34));

        jLabel11.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Booking Information");

        gridComboPanel.setBackground(new java.awt.Color(34, 34, 34));
        gridComboPanel.setLayout(new java.awt.GridLayout(1, 6, 10, 0));

        statusCombo.setBackground(new java.awt.Color(23, 23, 23));
        statusCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        statusCombo.setForeground(new java.awt.Color(255, 255, 255));
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort By Vehicle Status", "Booked", "Cancelled", "Completed", "Pending" }));
        statusCombo.setToolTipText("");
        statusCombo.setBorder(null);
        statusCombo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        statusCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statusComboActionPerformed(evt);
            }
        });
        gridComboPanel.add(statusCombo);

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

        tableBgPanel.setBackground(new java.awt.Color(23, 23, 23));

        bookingTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));
        bookingTableScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        bookingTableScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        bookingTable.setBackground(new java.awt.Color(23, 23, 23));
        bookingTable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(23, 23, 23)));
        bookingTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        bookingTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking ID", "Customer Name", "Booked Vehicle", "Vehicle No", "Status", "Email", "Mobile", "Days", "Start Date", "End Date", "Cost", "Action"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        bookingTable.setRowHeight(50);
        bookingTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        bookingTable.setShowHorizontalLines(true);
        bookingTableScrollPane.setViewportView(bookingTable);
        if (bookingTable.getColumnModel().getColumnCount() > 0) {
            bookingTable.getColumnModel().getColumn(0).setPreferredWidth(3);
            bookingTable.getColumnModel().getColumn(5).setPreferredWidth(10);
            bookingTable.getColumnModel().getColumn(7).setPreferredWidth(2);
            bookingTable.getColumnModel().getColumn(11).setPreferredWidth(2);
        }

        reportBtn.setBackground(new java.awt.Color(34, 34, 34));
        reportBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        reportBtn.setText("Export Report");
        reportBtn.setBorderPainted(false);
        reportBtn.setFocusPainted(false);
        reportBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tableBgPanelLayout = new javax.swing.GroupLayout(tableBgPanel);
        tableBgPanel.setLayout(tableBgPanelLayout);
        tableBgPanelLayout.setHorizontalGroup(
            tableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tableBgPanelLayout.createSequentialGroup()
                .addGroup(tableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(tableBgPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(reportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tableBgPanelLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(bookingTableScrollPane)))
                .addGap(25, 25, 25))
        );
        tableBgPanelLayout.setVerticalGroup(
            tableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tableBgPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(reportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(bookingTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 664, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addContainerGap(1244, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(tableBgPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(gridComboPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(responseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(20, 20, 20))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(responseLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(reloadBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchField)
                    .addComponent(gridComboPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addComponent(tableBgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void reloadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtnActionPerformed
        loadBookingTableData();
        responseLabel.setText("Booking Table Refresh...!");
        new Timer(3000, (ActionEvent e) -> {
            responseLabel.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        filterTable();
    }//GEN-LAST:event_searchBtnActionPerformed

    private void reportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportBtnActionPerformed
        printBookingReport();
    }//GEN-LAST:event_reportBtnActionPerformed

    private void statusComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusComboActionPerformed
        if (statusCombo.getSelectedIndex() != 0) {
            filter.setRowFilter(RowFilter.regexFilter("(?i)"
                    + String.valueOf(statusCombo.getSelectedItem())));
        } else {
            filter.setRowFilter(null);
        }
    }//GEN-LAST:event_statusComboActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bookingTable;
    private javax.swing.JScrollPane bookingTableScrollPane;
    private javax.swing.JPanel gridComboPanel;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JButton reportBtn;
    private javax.swing.JLabel responseLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchField;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JPanel tableBgPanel;
    // End of variables declaration//GEN-END:variables
}
