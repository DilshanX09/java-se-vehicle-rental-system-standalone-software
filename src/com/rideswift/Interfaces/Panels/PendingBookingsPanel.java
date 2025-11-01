package com.rideswift.Interfaces.Panels;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.rideswift.Connection.Database;
import com.rideswift.Constant.Colors;
import com.rideswift.CustomRenderComponent.ActionButtonRender;
import com.rideswift.CustomRenderComponent.CustomTableHeader;
import com.rideswift.Loggers.Loggers;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.BorderFactory;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableRowSorter;

public class PendingBookingsPanel extends javax.swing.JPanel {

    private TableRowSorter<DefaultTableModel> filter;

    public PendingBookingsPanel() {
        initComponents();
        initPendingTable();
        loadPendingTableData();
    }

    private void loadPendingTableData() {

        try {
            ResultSet result = Database.executeQuery("SELECT booking_id, CONCAT(first_name , \" \" , last_name) AS customer_name , email , mobile, "
                    + " CONCAT(brand_name , \" \" , model_name) AS vehicle_name ,\n"
                    + "vehicle_no , booking_status , start_date , vehicle.vehicle_id ,end_date,vehicle_status , days , total_rent , booking_created_at FROM bookings\n"
                    + "INNER JOIN users ON bookings.user_id = users.user_id\n"
                    + "INNER JOIN vehicle ON bookings.vehicle_id = vehicle.vehicle_id\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "WHERE booking_status = 'Pending' \n"
                    + "ORDER BY booking_created_at ASC");

            DefaultTableModel dtm = (DefaultTableModel) pendingBookingTable.getModel();
            dtm.setRowCount(0);

            while (result.next()) {
                Vector<String> row = new Vector();
                row.add("#P_" + result.getString("booking_id"));
                row.add(result.getString("customer_name"));
                row.add(result.getString("email"));
                row.add(result.getString("mobile"));
                row.add(result.getString("vehicle_name"));
                row.add(result.getString("vehicle_no"));
                row.add(result.getString("booking_status"));
                row.add(result.getString("start_date"));
                row.add(result.getString("end_date"));
                row.add(result.getString("vehicle_status"));
                row.add(result.getString("days"));
                row.add("LKR " + result.getString("total_rent") + "0");
                row.add(result.getString("booking_created_at"));
                dtm.addRow(row);
            }

            DefaultTableModel currentModel = (DefaultTableModel) pendingBookingTable.getModel();
            filter = new TableRowSorter<>(currentModel);
            pendingBookingTable.setRowSorter(filter);

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Pending Bookings Table Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void initPendingTable() {

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(PendingBookingsPanel.this);
        TableColumn actionColumn = pendingBookingTable.getColumn("Action");
        ActionButtonRender actionBtn = new ActionButtonRender();

        actionBtn.actionButton(actionColumn, pendingBookingTable, "pendingBookingModel", parent);

        reloadBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        searchField.putClientProperty("JComponent.roundRect", true);
        searchBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        pendingTableBgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        searchBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Search.svg", 25, 25));

        new CustomTableHeader(pendingBookingTable.getTableHeader()).initHeader();

    }

    private void filterTable() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            filter.setRowFilter(null);
        } else {
            filter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel11 = new javax.swing.JLabel();
        pendingTableBgPanel = new javax.swing.JPanel();
        pendingTableScrollPane = new javax.swing.JScrollPane();
        pendingBookingTable = new javax.swing.JTable();
        reloadBtn = new javax.swing.JButton();
        searchField = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        responseLabel = new javax.swing.JLabel();

        setBackground(new java.awt.Color(34, 34, 34));

        jLabel11.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Pending Bookings Informations");

        pendingTableBgPanel.setBackground(new java.awt.Color(23, 23, 23));

        pendingTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));

        pendingBookingTable.setBackground(new java.awt.Color(23, 23, 23));
        pendingBookingTable.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(43, 43, 43)));
        pendingBookingTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        pendingBookingTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking ID", "Customer Name", "Customer Email", "Mobile", "Booked Vehicle", "Vehicle No", "Booking Status", "Start Date", "End Date", "Vehicle Status", "Days", "Cost", "Booked Time", "Action"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        pendingBookingTable.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pendingBookingTable.setRowHeight(50);
        pendingBookingTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        pendingBookingTable.setShowHorizontalLines(true);
        pendingTableScrollPane.setViewportView(pendingBookingTable);

        javax.swing.GroupLayout pendingTableBgPanelLayout = new javax.swing.GroupLayout(pendingTableBgPanel);
        pendingTableBgPanel.setLayout(pendingTableBgPanelLayout);
        pendingTableBgPanelLayout.setHorizontalGroup(
            pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pendingTableScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1379, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        pendingTableBgPanelLayout.setVerticalGroup(
            pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pendingTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 704, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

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

        responseLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        responseLabel.setForeground(new java.awt.Color(255, 255, 255));
        responseLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(responseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(pendingTableBgPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(searchBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchField, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(reloadBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(responseLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addComponent(pendingTableBgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void reloadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtnActionPerformed
        loadPendingTableData();
        responseLabel.setText("Pending Bookings Table Refresh...!");
        new Timer(3000, (ActionEvent e) -> {
            responseLabel.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        filterTable();
    }//GEN-LAST:event_searchBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel11;
    private javax.swing.JTable pendingBookingTable;
    private javax.swing.JPanel pendingTableBgPanel;
    private javax.swing.JScrollPane pendingTableScrollPane;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JLabel responseLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchField;
    // End of variables declaration//GEN-END:variables
}
