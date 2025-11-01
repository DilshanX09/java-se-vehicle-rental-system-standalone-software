package com.rideswift.Interfaces.Panels;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.rideswift.CustomRenderComponent.ChartRender;
import com.rideswift.Connection.Database;
import com.rideswift.CustomRenderComponent.ActionButtonRender;
import com.rideswift.CustomRenderComponent.CustomTableHeader;
import com.rideswift.Loggers.Loggers;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.table.TableColumn;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartPanel;
import org.jfree.data.category.DefaultCategoryDataset;

public final class DashboardPanel extends javax.swing.JPanel {

    public DashboardPanel() {
        initComponents();
        init();
        initTable();
        initPendingTable();
        loadCardData();
        loadCustomerData();
        loadBookingTableData();
        loadPendingTableData();
    }

    private void loadCardData() {
        try {

            ResultSet totalVehicle = Database.executeQuery("SELECT COUNT(vehicle_id) AS total_vehicle_count FROM `vehicle`");
            if (totalVehicle.next()) {
                totalVehicleCountLabel.setText(totalVehicle.getString("total_vehicle_count"));
            }

            ResultSet totalCustomers = Database.executeQuery("SELECT COUNT(user_id) AS total_users FROM `users`");
            if (totalCustomers.next()) {
                totalCustomerLabel.setText(totalCustomers.getString("total_users"));
            }

            ResultSet activeBookings = Database.executeQuery("SELECT COUNT(booking_id) AS active_booking_count FROM `bookings` WHERE booking_status != 'Pending'");
            if (activeBookings.next()) {
                activeBookingCountLabel.setText(activeBookings.getString("active_booking_count"));
            }

            ResultSet PendingApprovals = Database.executeQuery("SELECT COUNT(booking_id) AS pending_bookings FROM `bookings` WHERE booking_status = 'Pending'");
            if (PendingApprovals.next()) {
                pendingBookingCountLabel.setText(PendingApprovals.getString("pending_bookings"));
            }

            ResultSet availableVehicles = Database.executeQuery("SELECT COUNT(vehicle_id) AS available_vehicle FROM `vehicle` WHERE vehicle_status = 'Available'");
            if (availableVehicles.next()) {
                availableVehicleCount.setText(availableVehicles.getString("available_vehicle"));
            }

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load KPI Card Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void loadBookingTableData() {

        try {

            ResultSet result = Database.executeQuery("SELECT CONCAT(first_name , \" \" , last_name) AS customer_name ,\n"
                    + "CONCAT(brand_name, \" \" , model_name) AS booked_vehicle,\n"
                    + "vehicle_no , email , mobile , days , total_rent , start_date , end_date , booking_id , booking_status FROM `bookings` \n"
                    + "INNER JOIN users ON users.user_id = bookings.user_id \n"
                    + "INNER JOIN vehicle ON vehicle.vehicle_id = bookings.vehicle_id\n"
                    + "INNER JOIN brand ON vehicle.brand_id = brand.brand_id\n"
                    + "INNER JOIN model ON vehicle.model_id = model.model_id ORDER BY booking_id ASC LIMIT 10");

            DefaultTableModel dtm = (DefaultTableModel) recentBookingTable.getModel();
            dtm.setRowCount(0);

            while (result.next()) {
                Vector<String> row = new Vector();
                row.add("#B_" + result.getString("booking_id"));
                row.add(result.getString("customer_name"));
                row.add(result.getString("booked_vehicle"));
                row.add(result.getString("booking_status"));
                row.add(result.getString("vehicle_no"));
                row.add(result.getString("email"));
                row.add(result.getString("mobile"));
                row.add(result.getString("days"));
                row.add("LKR " + result.getString("total_rent") + "0");
                row.add(result.getString("start_date"));
                row.add(result.getString("end_date"));

                dtm.addRow(row);
            }
        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Vehicle Booking Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void loadPendingTableData() {

        try {
            ResultSet result = Database.executeQuery("SELECT booking_id, CONCAT(first_name , \" \" , last_name) AS customer_name , email , mobile, "
                    + " CONCAT(brand_name , \" \" , model_name) AS vehicle_name ,\n"
                    + "vehicle_no , booking_status , start_date , end_date,vehicle.vehicle_id,vehicle_status , days , total_rent , booking_created_at FROM bookings\n"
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

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Pending Bookings Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void loadCustomerData() {

        try {
            ResultSet result = Database.executeQuery("SELECT user_id , CONCAT(first_name,\" \",last_name) "
                    + "AS customer_name, email ,mobile, nic , role , user_status , address FROM users\n"
                    + "ORDER BY users.created_at DESC LIMIT 20;");

            DefaultTableModel dtm = (DefaultTableModel) customerTable.getModel();
            dtm.setRowCount(0);

            while (result.next()) {
                Vector<String> row = new Vector();
                row.add("#UID_" + result.getString("user_id"));
                row.add(result.getString("customer_name"));
                row.add(result.getString("email"));
                row.add(result.getString("mobile"));
                row.add(result.getString("nic"));
                row.add(result.getString("role"));
                row.add(result.getString("user_status"));
                row.add(result.getString("address"));
                dtm.addRow(row);
            }

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Customer information Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }
    }

    private void loadChartData() {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        String series = "Revenue (LKR)";

        try {

            ResultSet result = Database.executeQuery("SELECT \n"
                    + "    EXTRACT(YEAR FROM booking_created_at) AS year,\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 1 THEN total_rent ELSE 0 END) AS \"Jan\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 2 THEN total_rent ELSE 0 END) AS \"Feb\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 3 THEN total_rent ELSE 0 END) AS \"Mar\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 4 THEN total_rent ELSE 0 END) AS \"Apr\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 5 THEN total_rent ELSE 0 END) AS \"May\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 6 THEN total_rent ELSE 0 END) AS \"Jun\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 7 THEN total_rent ELSE 0 END) AS \"Jul\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 8 THEN total_rent ELSE 0 END) AS \"Aug\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 9 THEN total_rent ELSE 0 END) AS \"Sep\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 10 THEN total_rent ELSE 0 END) AS \"Oct\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 11 THEN total_rent ELSE 0 END) AS \"Nov\",\n"
                    + "    SUM(CASE WHEN EXTRACT(MONTH FROM booking_created_at) = 12 THEN total_rent ELSE 0 END) AS \"Dec\"\n"
                    + "FROM bookings\n"
                    + "WHERE booking_status = 'Booked' OR booking_status = 'Completed'\n"
                    + "GROUP BY EXTRACT(YEAR FROM booking_created_at)\n"
                    + "ORDER BY year");

            if (result.next()) {

                String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

                for (String month : months) {
                    double value = result.getDouble(month);
                    dataset.addValue(value, series, month);
                }

                ChartRender monthlySalesChart = new ChartRender();
                ChartPanel monthlyChart = monthlySalesChart.initCharts("Monthly Sales Revenue Report - " + result.getString("year"),
                        "Month", "Revenue (LKR)", dataset);
                monthlySalesRevenuePanel.add(monthlyChart);

            }

        } catch (SQLException e) {
            Loggers.logger.severe("Failed to load Chart Data");
            Loggers.logger.log(Level.SEVERE, "SQL Exception occurred: " + e.toString());
        }

    }

    private void init() {
        loadChartData();
        latestCustomersPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        monthlySalesRevenueMainPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(10);
        recentBookingTableBgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        pendingTableBgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        reloadBtn1.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn2.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn1.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        reloadBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        reloadBtn2.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));
        KPICard01.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        KPICard02.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        KPICard03.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        KPICard04.putClientProperty(FlatClientProperties.STYLE, "arc:30");
        KPICard05.putClientProperty(FlatClientProperties.STYLE, "arc:30");
    }

    private void initTable() {

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(DashboardPanel.this);
        TableColumn actionColumn = recentBookingTable.getColumn("Action");
        ActionButtonRender actionBtn = new ActionButtonRender();

        actionBtn.actionButton(actionColumn, recentBookingTable, "bookingModel", parent);

        new CustomTableHeader(customerTable.getTableHeader()).initHeader();
        new CustomTableHeader(recentBookingTable.getTableHeader()).initHeader();
        new CustomTableHeader(pendingBookingTable.getTableHeader()).initHeader();
    }

    private void initPendingTable() {

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(DashboardPanel.this);
        TableColumn actionColumn = pendingBookingTable.getColumn("Action");
        ActionButtonRender actionBtn = new ActionButtonRender();

        actionBtn.actionButton(actionColumn, recentBookingTable, "pendingBookingModel", parent);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        KPICard01 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        totalVehicleCountLabel = new javax.swing.JLabel();
        KPICard02 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        totalCustomerLabel = new javax.swing.JLabel();
        KPICard03 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        activeBookingCountLabel = new javax.swing.JLabel();
        KPICard04 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        pendingBookingCountLabel = new javax.swing.JLabel();
        KPICard05 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        availableVehicleCount = new javax.swing.JLabel();
        recentBookingTableBgPanel = new javax.swing.JPanel();
        recentTableScrollPane = new javax.swing.JScrollPane();
        recentBookingTable = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();
        reloadBtn = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        responseLabel1 = new javax.swing.JLabel();
        pendingTableBgPanel = new javax.swing.JPanel();
        pendingTableScrollPane = new javax.swing.JScrollPane();
        pendingBookingTable = new javax.swing.JTable();
        jLabel17 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        reloadBtn2 = new javax.swing.JButton();
        responseLabel2 = new javax.swing.JLabel();
        monthlySalesRevenueMainPanel = new javax.swing.JPanel();
        monthlySalesRevenuePanel = new javax.swing.JPanel();
        latestCustomersPanel = new javax.swing.JPanel();
        customerTableScrollPane = new javax.swing.JScrollPane();
        customerTable = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        reloadBtn1 = new javax.swing.JButton();
        customerTableResponseLabel = new javax.swing.JLabel();

        setBackground(new java.awt.Color(34, 34, 34));
        setForeground(new java.awt.Color(34, 34, 34));
        setEnabled(false);

        jScrollPane1.setBackground(new java.awt.Color(34, 34, 34));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(34, 34, 34)));
        jScrollPane1.setForeground(new java.awt.Color(34, 34, 34));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setEnabled(false);

        jPanel2.setBackground(new java.awt.Color(34, 34, 34));
        jPanel2.setForeground(new java.awt.Color(34, 34, 34));

        jPanel1.setBackground(new java.awt.Color(34, 34, 34));
        jPanel1.setLayout(new java.awt.GridLayout(0, 5, 20, 10));

        KPICard01.setBackground(new java.awt.Color(23, 23, 23));

        jLabel2.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 22)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Total Vehicles");

        jLabel13.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(184, 180, 180));
        jLabel13.setText("<html>Total number of vehicles available across all categories, including cars, bikes, and vans.</html>");

        totalVehicleCountLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 60)); // NOI18N
        totalVehicleCountLabel.setForeground(new java.awt.Color(255, 255, 255));
        totalVehicleCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        totalVehicleCountLabel.setText("2.3k");

        javax.swing.GroupLayout KPICard01Layout = new javax.swing.GroupLayout(KPICard01);
        KPICard01.setLayout(KPICard01Layout);
        KPICard01Layout.setHorizontalGroup(
            KPICard01Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard01Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(KPICard01Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(totalVehicleCountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        KPICard01Layout.setVerticalGroup(
            KPICard01Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard01Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel2)
                .addGap(20, 20, 20)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(totalVehicleCountLabel))
        );

        jPanel1.add(KPICard01);

        KPICard02.setBackground(new java.awt.Color(23, 23, 23));

        jLabel1.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 22)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Customers");

        jLabel14.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(184, 180, 180));
        jLabel14.setText("<html>Total users registered on RideSwift, including new and returning.\n</html>");

        totalCustomerLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 60)); // NOI18N
        totalCustomerLabel.setForeground(new java.awt.Color(255, 255, 255));
        totalCustomerLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        totalCustomerLabel.setText("20k");

        javax.swing.GroupLayout KPICard02Layout = new javax.swing.GroupLayout(KPICard02);
        KPICard02.setLayout(KPICard02Layout);
        KPICard02Layout.setHorizontalGroup(
            KPICard02Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard02Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(KPICard02Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(totalCustomerLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        KPICard02Layout.setVerticalGroup(
            KPICard02Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard02Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(15, 15, 15)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(totalCustomerLabel))
        );

        jPanel1.add(KPICard02);

        KPICard03.setBackground(new java.awt.Color(23, 23, 23));

        jLabel3.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 22)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Active Bookings");

        jLabel15.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(184, 180, 180));
        jLabel15.setText("<html>\nToday's active or scheduled bookings to track fleet usage.\n</html>");

        activeBookingCountLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 60)); // NOI18N
        activeBookingCountLabel.setForeground(new java.awt.Color(255, 255, 255));
        activeBookingCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        activeBookingCountLabel.setText("2k");

        javax.swing.GroupLayout KPICard03Layout = new javax.swing.GroupLayout(KPICard03);
        KPICard03.setLayout(KPICard03Layout);
        KPICard03Layout.setHorizontalGroup(
            KPICard03Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard03Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(KPICard03Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(activeBookingCountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        KPICard03Layout.setVerticalGroup(
            KPICard03Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard03Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3)
                .addGap(22, 22, 22)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(activeBookingCountLabel))
        );

        jPanel1.add(KPICard03);

        KPICard04.setBackground(new java.awt.Color(23, 23, 23));

        jLabel4.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Pending Approvals");

        jLabel16.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(184, 180, 180));
        jLabel16.setText("<html>\nToday's active or scheduled bookings to track fleet usage.\n</html>");

        pendingBookingCountLabel.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 60)); // NOI18N
        pendingBookingCountLabel.setForeground(new java.awt.Color(255, 255, 255));
        pendingBookingCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        pendingBookingCountLabel.setText("20");

        javax.swing.GroupLayout KPICard04Layout = new javax.swing.GroupLayout(KPICard04);
        KPICard04.setLayout(KPICard04Layout);
        KPICard04Layout.setHorizontalGroup(
            KPICard04Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard04Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(KPICard04Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pendingBookingCountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        KPICard04Layout.setVerticalGroup(
            KPICard04Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard04Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel4)
                .addGap(22, 22, 22)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(pendingBookingCountLabel))
        );

        jPanel1.add(KPICard04);

        KPICard05.setBackground(new java.awt.Color(23, 23, 23));

        jLabel5.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 22)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Available Vehicles");

        jLabel12.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(184, 180, 180));
        jLabel12.setText("<html> Count of vehicles currently free for new bookings. </html>");

        availableVehicleCount.setFont(new java.awt.Font("Inter 24pt SemiBold", 1, 60)); // NOI18N
        availableVehicleCount.setForeground(new java.awt.Color(255, 255, 255));
        availableVehicleCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        availableVehicleCount.setText("500");

        javax.swing.GroupLayout KPICard05Layout = new javax.swing.GroupLayout(KPICard05);
        KPICard05.setLayout(KPICard05Layout);
        KPICard05Layout.setHorizontalGroup(
            KPICard05Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard05Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(KPICard05Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(availableVehicleCount, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        KPICard05Layout.setVerticalGroup(
            KPICard05Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KPICard05Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(availableVehicleCount))
        );

        jPanel1.add(KPICard05);

        recentBookingTableBgPanel.setBackground(new java.awt.Color(23, 23, 23));

        recentTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));
        recentTableScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        recentTableScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        recentBookingTable.setBackground(new java.awt.Color(23, 23, 23));
        recentBookingTable.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(43, 43, 43)));
        recentBookingTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        recentBookingTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking ID", "Customer Name", "Booked Vehicle", "Status", "Vehicle No", "Email", "Mobile", "Days", "Cost", "Start Date", "End Date", "Action"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        recentBookingTable.setCellSelectionEnabled(true);
        recentBookingTable.setCursor(new java.awt.Cursor(java.awt.Cursor.MOVE_CURSOR));
        recentBookingTable.setRowHeight(50);
        recentBookingTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        recentBookingTable.setShowHorizontalLines(true);
        recentTableScrollPane.setViewportView(recentBookingTable);
        if (recentBookingTable.getColumnModel().getColumnCount() > 0) {
            recentBookingTable.getColumnModel().getColumn(0).setPreferredWidth(5);
            recentBookingTable.getColumnModel().getColumn(3).setPreferredWidth(5);
            recentBookingTable.getColumnModel().getColumn(7).setPreferredWidth(3);
            recentBookingTable.getColumnModel().getColumn(11).setPreferredWidth(5);
        }

        jLabel11.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Recent Bookings");

        reloadBtn.setBackground(new java.awt.Color(34, 34, 34));
        reloadBtn.setBorder(null);
        reloadBtn.setBorderPainted(false);
        reloadBtn.setFocusPainted(false);
        reloadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadBtnActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel6.setText("Recent bookings show consistent demand with high-value rentals across all months");

        responseLabel1.setFont(new java.awt.Font("Inter 18pt Medium", 0, 12)); // NOI18N

        javax.swing.GroupLayout recentBookingTableBgPanelLayout = new javax.swing.GroupLayout(recentBookingTableBgPanel);
        recentBookingTableBgPanel.setLayout(recentBookingTableBgPanelLayout);
        recentBookingTableBgPanelLayout.setHorizontalGroup(
            recentBookingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(recentBookingTableBgPanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(recentBookingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(recentBookingTableBgPanelLayout.createSequentialGroup()
                        .addGroup(recentBookingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(responseLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(recentTableScrollPane))
                .addGap(19, 19, 19))
        );
        recentBookingTableBgPanelLayout.setVerticalGroup(
            recentBookingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, recentBookingTableBgPanelLayout.createSequentialGroup()
                .addGroup(recentBookingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(recentBookingTableBgPanelLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6))
                    .addGroup(recentBookingTableBgPanelLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(recentBookingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(responseLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(15, 15, 15)
                .addComponent(recentTableScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 568, Short.MAX_VALUE)
                .addGap(21, 21, 21))
        );

        pendingTableBgPanel.setBackground(new java.awt.Color(23, 23, 23));

        pendingTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));
        pendingTableScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pendingTableScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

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
        pendingBookingTable.setAutoscrolls(false);
        pendingBookingTable.setCellSelectionEnabled(true);
        pendingBookingTable.setCursor(new java.awt.Cursor(java.awt.Cursor.MOVE_CURSOR));
        pendingBookingTable.setRowHeight(50);
        pendingBookingTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        pendingBookingTable.setShowHorizontalLines(true);
        pendingTableScrollPane.setViewportView(pendingBookingTable);
        if (pendingBookingTable.getColumnModel().getColumnCount() > 0) {
            pendingBookingTable.getColumnModel().getColumn(0).setPreferredWidth(5);
            pendingBookingTable.getColumnModel().getColumn(10).setPreferredWidth(4);
            pendingBookingTable.getColumnModel().getColumn(11).setPreferredWidth(10);
            pendingBookingTable.getColumnModel().getColumn(13).setPreferredWidth(2);
        }

        jLabel17.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Pending Approvals");

        jLabel7.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel7.setText("Bookings awaiting approval. Review to confirm or reject requests.");

        reloadBtn2.setBackground(new java.awt.Color(34, 34, 34));
        reloadBtn2.setBorder(null);
        reloadBtn2.setBorderPainted(false);
        reloadBtn2.setFocusPainted(false);
        reloadBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadBtn2ActionPerformed(evt);
            }
        });

        responseLabel2.setFont(new java.awt.Font("Inter 18pt Medium", 0, 12)); // NOI18N

        javax.swing.GroupLayout pendingTableBgPanelLayout = new javax.swing.GroupLayout(pendingTableBgPanel);
        pendingTableBgPanel.setLayout(pendingTableBgPanelLayout);
        pendingTableBgPanelLayout.setHorizontalGroup(
            pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                        .addGroup(pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel17))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 861, Short.MAX_VALUE)
                        .addComponent(responseLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(reloadBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pendingTableScrollPane))
                .addGap(20, 20, 20))
        );
        pendingTableBgPanelLayout.setVerticalGroup(
            pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                .addGroup(pendingTableBgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7))
                    .addGroup(pendingTableBgPanelLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(reloadBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pendingTableBgPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(responseLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15)
                .addComponent(pendingTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        monthlySalesRevenueMainPanel.setBackground(new java.awt.Color(23, 23, 23));

        monthlySalesRevenuePanel.setBackground(new java.awt.Color(23, 23, 23));
        monthlySalesRevenuePanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout monthlySalesRevenueMainPanelLayout = new javax.swing.GroupLayout(monthlySalesRevenueMainPanel);
        monthlySalesRevenueMainPanel.setLayout(monthlySalesRevenueMainPanelLayout);
        monthlySalesRevenueMainPanelLayout.setHorizontalGroup(
            monthlySalesRevenueMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, monthlySalesRevenueMainPanelLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(monthlySalesRevenuePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 676, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        monthlySalesRevenueMainPanelLayout.setVerticalGroup(
            monthlySalesRevenueMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(monthlySalesRevenueMainPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(monthlySalesRevenuePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 466, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
        );

        latestCustomersPanel.setBackground(new java.awt.Color(23, 23, 23));

        customerTableScrollPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(23, 23, 23)));
        customerTableScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        customerTableScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        customerTable.setBackground(new java.awt.Color(23, 23, 23));
        customerTable.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 0, new java.awt.Color(0, 0, 0)));
        customerTable.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        customerTable.setForeground(new java.awt.Color(255, 255, 255));
        customerTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Email", "Mobile", "NIC", "Role", "Status", "Address"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        customerTable.setRowHeight(50);
        customerTable.setSelectionBackground(new java.awt.Color(23, 23, 23));
        customerTable.setShowHorizontalLines(true);
        customerTableScrollPane.setViewportView(customerTable);
        if (customerTable.getColumnModel().getColumnCount() > 0) {
            customerTable.getColumnModel().getColumn(0).setPreferredWidth(4);
            customerTable.getColumnModel().getColumn(1).setPreferredWidth(20);
            customerTable.getColumnModel().getColumn(2).setPreferredWidth(40);
            customerTable.getColumnModel().getColumn(3).setPreferredWidth(10);
            customerTable.getColumnModel().getColumn(4).setPreferredWidth(10);
            customerTable.getColumnModel().getColumn(5).setPreferredWidth(3);
            customerTable.getColumnModel().getColumn(6).setPreferredWidth(3);
            customerTable.getColumnModel().getColumn(7).setPreferredWidth(3);
        }

        jLabel8.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel8.setText("List of newly registered customers to monitor recent user activity.");

        jLabel18.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Latest Customers");

        reloadBtn1.setBackground(new java.awt.Color(34, 34, 34));
        reloadBtn1.setBorder(null);
        reloadBtn1.setBorderPainted(false);
        reloadBtn1.setFocusPainted(false);
        reloadBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadBtn1ActionPerformed(evt);
            }
        });

        customerTableResponseLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 12)); // NOI18N
        customerTableResponseLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout latestCustomersPanelLayout = new javax.swing.GroupLayout(latestCustomersPanel);
        latestCustomersPanel.setLayout(latestCustomersPanelLayout);
        latestCustomersPanelLayout.setHorizontalGroup(
            latestCustomersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(latestCustomersPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(latestCustomersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(customerTableScrollPane)
                    .addGroup(latestCustomersPanelLayout.createSequentialGroup()
                        .addGroup(latestCustomersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel18))
                        .addGap(143, 143, 143)
                        .addComponent(customerTableResponseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(reloadBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );
        latestCustomersPanelLayout.setVerticalGroup(
            latestCustomersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, latestCustomersPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(latestCustomersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, latestCustomersPanelLayout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8))
                    .addComponent(reloadBtn1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(customerTableResponseLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addComponent(customerTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pendingTableBgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(recentBookingTableBgPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(monthlySalesRevenueMainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(latestCustomersPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 1563, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(monthlySalesRevenueMainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(latestCustomersPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addComponent(recentBookingTableBgPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(pendingTableBgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1622, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void reloadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtnActionPerformed
        loadBookingTableData();
        responseLabel1.setText("Booking Table Refresh....");
        new Timer(3000, (ActionEvent e) -> {
            responseLabel1.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtnActionPerformed

    private void reloadBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtn2ActionPerformed
        loadPendingTableData();
        responseLabel2.setText("Pending Table Refresh...");
        new Timer(3000, (ActionEvent e) -> {
            responseLabel2.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtn2ActionPerformed

    private void reloadBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadBtn1ActionPerformed
        loadCustomerData();
        customerTableResponseLabel.setText("Customer Table Refresh....");
        new Timer(3000, (ActionEvent e) -> {
            customerTableResponseLabel.setText("");
        }).start();
    }//GEN-LAST:event_reloadBtn1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel KPICard01;
    private javax.swing.JPanel KPICard02;
    private javax.swing.JPanel KPICard03;
    private javax.swing.JPanel KPICard04;
    private javax.swing.JPanel KPICard05;
    private javax.swing.JLabel activeBookingCountLabel;
    private javax.swing.JLabel availableVehicleCount;
    private javax.swing.JTable customerTable;
    private javax.swing.JLabel customerTableResponseLabel;
    private javax.swing.JScrollPane customerTableScrollPane;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel latestCustomersPanel;
    private javax.swing.JPanel monthlySalesRevenueMainPanel;
    private javax.swing.JPanel monthlySalesRevenuePanel;
    private javax.swing.JLabel pendingBookingCountLabel;
    private javax.swing.JTable pendingBookingTable;
    private javax.swing.JPanel pendingTableBgPanel;
    private javax.swing.JScrollPane pendingTableScrollPane;
    private javax.swing.JTable recentBookingTable;
    private javax.swing.JPanel recentBookingTableBgPanel;
    private javax.swing.JScrollPane recentTableScrollPane;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JButton reloadBtn1;
    private javax.swing.JButton reloadBtn2;
    private javax.swing.JLabel responseLabel1;
    private javax.swing.JLabel responseLabel2;
    private javax.swing.JLabel totalCustomerLabel;
    private javax.swing.JLabel totalVehicleCountLabel;
    // End of variables declaration//GEN-END:variables
}
