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

public class CustomerPanel extends javax.swing.JPanel {

    private TableRowSorter<DefaultTableModel> filter;

    public CustomerPanel() {
        initComponents();
        init();
        initTable();
        loadCustomerData();
    }

    private void loadCustomerData() {
        try {
            ResultSet result = Database.executeQuery("SELECT user_id, "
                    + "CONCAT(first_name,\" \",last_name)"
                    + " AS user_name,email,mobile,created_at,Nic,user_status,address\n"
                    + " FROM users");

            DefaultTableModel dtm = (DefaultTableModel) customerTable.getModel();
            dtm.setRowCount(0);

            while (result.next()) {
                Vector<String> row = new Vector<>();
                row.add("#C" + result.getString("user_id"));
                row.add(result.getString("user_name"));
                row.add(result.getString("email"));
                row.add(result.getString("mobile"));
                row.add(result.getString("Nic"));
                row.add(result.getString("address"));
                row.add(result.getString("created_at"));
                row.add(result.getString("user_status"));
                dtm.addRow(row);
            }

            DefaultTableModel currentModel = (DefaultTableModel) customerTable.getModel();
            filter = new TableRowSorter<>(currentModel);
            customerTable.setRowSorter(filter);

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Customer Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void fillterTable() {
        String text = searchTextField.getText().trim();
        if (text.isEmpty()) {
            filter.setRowFilter(null);
        } else {
            filter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }

    private void init() {
        customerInfoBgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        reloadBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        searchTextField.putClientProperty("JComponent.roundRect", true);
        searchBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        searchBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Search.svg", 25, 25));
    }

    private void initTable() {

        vehicleReportBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Download.svg", 25, 25));
        vehicleReportBtn.putClientProperty(FlatClientProperties.STYLE, "arc:10");

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(CustomerPanel.this);
        TableColumn actionColumn = customerTable.getColumn("Action");
        ActionButtonRender actionBtn = new ActionButtonRender();

        actionBtn.actionButton(actionColumn, customerTable, "CustomerModel", parent);
        new CustomTableHeader(customerTable.getTableHeader()).initHeader();

    }

    private void printCustomerReport() {

        try {

            InputStream filePath = getClass()
                    .getClassLoader()
                    .getResourceAsStream("com/rideswift/Reports/Customer_Report.jasper");

            HashMap<String, Object> params = new HashMap();

            JRTableModelDataSource dataSource = new JRTableModelDataSource(customerTable.getModel());

            JasperPrint fillReport = JasperFillManager.fillReport(filePath, params, dataSource);
            JasperViewer.viewReport(fillReport, false);

            String reportFileName = "Reports/Customer_Report_" + System.currentTimeMillis() + ".pdf";
            JasperExportManager.exportReportToPdfFile(fillReport, reportFileName);

            Loggers.logger.log(Level.INFO, "Customer Information report generated successfully : " + reportFileName);

        } catch (JRException e) {
            Loggers.logger.severe("Failed to generate Customer Information Report");
            Loggers.logger.log(Level.SEVERE, "JR Exception occurred: " + e.toString());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel11 = new javax.swing.JLabel();
        searchTextField = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        reloadBtn = new javax.swing.JButton();
        responseLabel = new javax.swing.JLabel();
        customerInfoBgPanel = new javax.swing.JPanel();
        bookingTableScrollPane = new javax.swing.JScrollPane();
        customerTable = new javax.swing.JTable();
        vehicleReportBtn = new javax.swing.JButton();
        statusCombo = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(34, 34, 34));

        jLabel11.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Customer Management");

        searchTextField.setBackground(new java.awt.Color(23, 23, 23));
        searchTextField.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        searchTextField.setBorder(null);
        searchTextField.setMargin(new java.awt.Insets(2, 20, 2, 6));
        searchTextField.setOpaque(true);

        searchBtn.setBackground(new java.awt.Color(23, 23, 23));
        searchBtn.setBorder(null);
        searchBtn.setBorderPainted(false);
        searchBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        searchBtn.setFocusPainted(false);
        searchBtn.setOpaque(true);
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
        reloadBtn.setOpaque(true);
        reloadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadBtnActionPerformed(evt);
            }
        });

        responseLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        responseLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        customerInfoBgPanel.setBackground(new java.awt.Color(23, 23, 23));

        bookingTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));
        bookingTableScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        bookingTableScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        customerTable.setBackground(new java.awt.Color(23, 23, 23));
        customerTable.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(43, 43, 43)));
        customerTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        customerTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Customer ID", "Full Name", "Email Address", "Phone No", "NIC", "Address", "Registered Date", "Status", "Action"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        customerTable.setRowHeight(50);
        customerTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        customerTable.setShowHorizontalLines(true);
        customerTable.getTableHeader().setReorderingAllowed(false);
        bookingTableScrollPane.setViewportView(customerTable);
        if (customerTable.getColumnModel().getColumnCount() > 0) {
            customerTable.getColumnModel().getColumn(0).setPreferredWidth(10);
            customerTable.getColumnModel().getColumn(2).setPreferredWidth(100);
            customerTable.getColumnModel().getColumn(3).setPreferredWidth(5);
            customerTable.getColumnModel().getColumn(4).setPreferredWidth(5);
            customerTable.getColumnModel().getColumn(5).setPreferredWidth(30);
            customerTable.getColumnModel().getColumn(6).setPreferredWidth(5);
            customerTable.getColumnModel().getColumn(7).setPreferredWidth(1);
            customerTable.getColumnModel().getColumn(8).setPreferredWidth(0);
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

        javax.swing.GroupLayout customerInfoBgPanelLayout = new javax.swing.GroupLayout(customerInfoBgPanel);
        customerInfoBgPanel.setLayout(customerInfoBgPanelLayout);
        customerInfoBgPanelLayout.setHorizontalGroup(
            customerInfoBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, customerInfoBgPanelLayout.createSequentialGroup()
                .addGroup(customerInfoBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(customerInfoBgPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(vehicleReportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(customerInfoBgPanelLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(bookingTableScrollPane)))
                .addGap(20, 20, 20))
        );
        customerInfoBgPanelLayout.setVerticalGroup(
            customerInfoBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerInfoBgPanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(vehicleReportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bookingTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        statusCombo.setBackground(new java.awt.Color(23, 23, 23));
        statusCombo.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        statusCombo.setForeground(new java.awt.Color(255, 255, 255));
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Customer Status", "Active", "Block" }));
        statusCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statusComboActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(customerInfoBgPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(statusCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(648, 648, 648)
                        .addComponent(responseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(responseLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(reloadBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(searchTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(statusCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(customerInfoBgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void reloadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtnActionPerformed
        loadCustomerData();
        responseLabel.setText("Customer Table Refresh...!");
        new Timer(3000, (ActionEvent e) -> {
            responseLabel.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        fillterTable();
    }//GEN-LAST:event_searchBtnActionPerformed

    private void statusComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusComboActionPerformed
        if (statusCombo.getSelectedIndex() != 0) {
            filter.setRowFilter(RowFilter.regexFilter("(?i)" + statusCombo.getSelectedItem()));
        } else {
            filter.setRowFilter(null);
        }
    }//GEN-LAST:event_statusComboActionPerformed

    private void vehicleReportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vehicleReportBtnActionPerformed
        printCustomerReport();
    }//GEN-LAST:event_vehicleReportBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane bookingTableScrollPane;
    private javax.swing.JPanel customerInfoBgPanel;
    private javax.swing.JTable customerTable;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JLabel responseLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchTextField;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JButton vehicleReportBtn;
    // End of variables declaration//GEN-END:variables
}
