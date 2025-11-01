package com.rideswift.Interfaces;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.rideswift.Constant.Colors;
import com.rideswift.Interfaces.Panels.BookingPanel;
import com.rideswift.Interfaces.Panels.CustomerPanel;
import com.rideswift.Interfaces.Panels.DashboardPanel;
import com.rideswift.Interfaces.Panels.PendingBookingsPanel;
import com.rideswift.Interfaces.Panels.VehiclePanel;
import com.rideswift.Interfaces.Panels.VehicleRegisterPanel;
import com.rideswift.Util.AppIconUtil;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class MainScreen extends javax.swing.JFrame {

    private DashboardPanel dashboard;
    private VehiclePanel vehicle;
    private BookingPanel booking;
    private CustomerPanel customer;
    private VehicleRegisterPanel vehicleRegister;
    private PendingBookingsPanel pending;
    private CardLayout cardLayout;

    public MainScreen(ResultSet data) {
        initComponents();
        init();
        loadPanels();
        initButtons();
        initDynamicData(data);
    }

    private void initDynamicData(ResultSet data) {

        ZoneId sriLankaZone = ZoneId.of("Asia/Colombo");
        ZonedDateTime now = ZonedDateTime.now(sriLankaZone);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd yyyy");
        String formattedDate = now.format(formatter);
        String greeting = getGreeting();

        try {

            String formatLabel = greeting + ", " + data.getString("admin_username");
            adminNameLabel.setText(formatLabel);
            todayDateLabel.setText(formattedDate);
        } catch (SQLException e) {
            System.out.println("Database error : " + e);
        }
    }

    private String getGreeting() {
        LocalTime now = LocalTime.now(ZoneId.of("Asia/Colombo"));
        int hour = now.getHour();

        if (hour >= 5 && hour < 12) {
            return "Good Morning";
        } else if (hour >= 12 && hour < 17) {
            return "Good Afternoon";
        } else if (hour >= 17 && hour < 21) {
            return "Good Evening";
        } else {
            return "Good Night";
        }
    }

    private void initButtons() {

        Color defaultColor = Colors.PRIMARAY;
        Color clickedColor = Colors.BUTTON_DARK;

        ArrayList<JButton> buttonsList = new ArrayList<>();
        buttonsList.add(dashboardBtn1);
        buttonsList.add(vehicleBtn);
        buttonsList.add(bookingBtn);
        buttonsList.add(customersBtn);
        buttonsList.add(reportBtn);
        buttonsList.add(paymentBtn);
        buttonsList.add(revenueBtn);
        buttonsList.add(usageBtn);
        buttonsList.add(backupBtn);
        buttonsList.add(pendingApprovalsBtn);

        for (JButton btn : buttonsList) {
            btn.setBackground(defaultColor);
            btn.setForeground(Color.WHITE);
            btn.setBorder(null);
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setMargin(new Insets(5, 20, 5, 5));
            btn.putClientProperty(FlatClientProperties.STYLE,
                    "arc:10; borderColor:#171717; borderWidth:0");
        }

        dashboardBtn1.setBackground(clickedColor);

        for (JButton btn : buttonsList) {
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    for (JButton b : buttonsList) {
                        b.setBackground(defaultColor);
                    }

                    btn.setBackground(clickedColor);
                }
            });
        }
    }

    private void loadPanels() {
        if (cardLayout == null && mainCardPanel.getLayout() instanceof CardLayout) {
            this.cardLayout = (CardLayout) mainCardPanel.getLayout();
        }

        this.dashboard = new DashboardPanel();
        this.vehicle = new VehiclePanel();
        this.booking = new BookingPanel();
        this.customer = new CustomerPanel();
        this.vehicleRegister = new VehicleRegisterPanel();
        this.pending = new PendingBookingsPanel();

        dashboard.setBorder(BorderFactory.createEmptyBorder());
        dashboard.putClientProperty(FlatClientProperties.STYLE, "arc:40");

        vehicle.setBorder(BorderFactory.createEmptyBorder());
        vehicle.putClientProperty(FlatClientProperties.STYLE, "arc:40");

        booking.setBorder(BorderFactory.createEmptyBorder());
        booking.putClientProperty(FlatClientProperties.STYLE, "arc:40");

        customer.setBorder(BorderFactory.createEmptyBorder());
        customer.putClientProperty(FlatClientProperties.STYLE, "arc:40");

        vehicleRegister.setBorder(BorderFactory.createEmptyBorder());
        vehicleRegister.putClientProperty(FlatClientProperties.STYLE, "arc:40");

        pending.setBorder(BorderFactory.createEmptyBorder());
        pending.putClientProperty(FlatClientProperties.STYLE, "arc:40");

        this.mainCardPanel.add(dashboard, "dashboard");
        this.mainCardPanel.add(vehicle, "vehicle");
        this.mainCardPanel.add(booking, "booking");
        this.mainCardPanel.add(customer, "customer");
        this.mainCardPanel.add(vehicleRegister, "vehicleRegister");
        this.mainCardPanel.add(pending, "pendingBookings");

        SwingUtilities.updateComponentTreeUI(mainCardPanel);
    }

    private void init() {
        // <editor-fold defaultstate="collapsed" desc="Initialized all resources"> 
        AppIconUtil.applyIcon(this);

        logoLabel.setIcon(new FlatSVGIcon("com/rideswift/Resources/Images/Logo.svg", 70, 50));

        vehicleAddBtn1.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        vehicleAddBtn1.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Add.svg", 30, 30));
        vehicleAddBtn1.setIconTextGap(10);

        reloadBtn.putClientProperty(FlatClientProperties.STYLE, "arc:100");
        reloadBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Load.svg", 25, 25));

        dashboardBtn1.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Dashboard.svg", 20, 25));
        dashboardBtn1.setHorizontalAlignment(SwingConstants.LEFT);
        dashboardBtn1.setIconTextGap(10);
        dashboardBtn1.setHorizontalTextPosition(SwingConstants.RIGHT);

        vehicleBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Darhboard.svg", 25, 25));
        vehicleBtn.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleBtn.setIconTextGap(7);
        vehicleBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        bookingBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Desk_alt_light.svg", 25, 25));
        bookingBtn.setHorizontalAlignment(SwingConstants.LEFT);
        bookingBtn.setIconTextGap(7);
        bookingBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        customersBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Group.svg", 25, 25));
        customersBtn.setHorizontalAlignment(SwingConstants.LEFT);
        customersBtn.setIconTextGap(7);
        customersBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        reportBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/File.svg", 25, 25));
        reportBtn.setHorizontalAlignment(SwingConstants.LEFT);
        reportBtn.setIconTextGap(7);
        reportBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        paymentBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/File_Plus.svg", 25, 25));
        paymentBtn.setHorizontalAlignment(SwingConstants.LEFT);
        paymentBtn.setIconTextGap(7);
        paymentBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        revenueBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/StickyNote.svg", 25, 25));
        revenueBtn.setHorizontalAlignment(SwingConstants.LEFT);
        revenueBtn.setIconTextGap(7);
        revenueBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        usageBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Status.svg", 25, 25));
        usageBtn.setHorizontalAlignment(SwingConstants.LEFT);
        usageBtn.setIconTextGap(7);
        usageBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        backupBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Database.svg", 25, 25));
        backupBtn.setHorizontalAlignment(SwingConstants.LEFT);
        backupBtn.setIconTextGap(7);
        backupBtn.setHorizontalTextPosition(SwingConstants.RIGHT);

        pendingApprovalsBtn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Pending.svg", 25, 25));
        pendingApprovalsBtn.setHorizontalAlignment(SwingConstants.LEFT);
        pendingApprovalsBtn.setIconTextGap(7);
        pendingApprovalsBtn.setHorizontalTextPosition(SwingConstants.RIGHT);
        // </editor-fold> 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        mainCardPanel = new javax.swing.JPanel();
        logoLabel = new javax.swing.JLabel();
        vehicleBtn = new javax.swing.JButton();
        dashboardBtn1 = new javax.swing.JButton();
        bookingBtn = new javax.swing.JButton();
        customersBtn = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        revenueBtn = new javax.swing.JButton();
        usageBtn = new javax.swing.JButton();
        reportBtn = new javax.swing.JButton();
        paymentBtn = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        adminNameLabel = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        todayDateLabel = new javax.swing.JLabel();
        backupBtn = new javax.swing.JButton();
        pendingApprovalsBtn = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        reloadBtn = new javax.swing.JButton();
        vehicleAddBtn1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ride Swift - Dashboard");
        setBackground(new java.awt.Color(18, 18, 18));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(23, 23, 23));

        mainCardPanel.setBackground(new java.awt.Color(23, 23, 23));
        mainCardPanel.setForeground(new java.awt.Color(34, 34, 34));
        mainCardPanel.setLayout(new java.awt.CardLayout());

        vehicleBtn.setBackground(new java.awt.Color(23, 23, 23));
        vehicleBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        vehicleBtn.setText("Vehicle");
        vehicleBtn.setBorder(null);
        vehicleBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        vehicleBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        vehicleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vehicleBtnActionPerformed(evt);
            }
        });

        dashboardBtn1.setBackground(new java.awt.Color(34, 34, 34));
        dashboardBtn1.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        dashboardBtn1.setText("Dashboard");
        dashboardBtn1.setBorder(null);
        dashboardBtn1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        dashboardBtn1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        dashboardBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardBtn1ActionPerformed(evt);
            }
        });

        bookingBtn.setBackground(new java.awt.Color(23, 23, 23));
        bookingBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        bookingBtn.setText("Bookings");
        bookingBtn.setBorder(null);
        bookingBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        bookingBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        bookingBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookingBtnActionPerformed(evt);
            }
        });

        customersBtn.setBackground(new java.awt.Color(23, 23, 23));
        customersBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        customersBtn.setText("Customers");
        customersBtn.setBorder(null);
        customersBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        customersBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        customersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customersBtnActionPerformed(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(71, 71, 71));
        jSeparator1.setForeground(new java.awt.Color(71, 71, 71));

        revenueBtn.setBackground(new java.awt.Color(23, 23, 23));
        revenueBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        revenueBtn.setText("Revenue Summary");
        revenueBtn.setBorder(null);
        revenueBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        revenueBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        usageBtn.setBackground(new java.awt.Color(23, 23, 23));
        usageBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        usageBtn.setText("Vehicle Usage Stats");
        usageBtn.setBorder(null);
        usageBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        usageBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        reportBtn.setBackground(new java.awt.Color(23, 23, 23));
        reportBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        reportBtn.setText("Reports");
        reportBtn.setBorder(null);
        reportBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        reportBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        paymentBtn.setBackground(new java.awt.Color(23, 23, 23));
        paymentBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        paymentBtn.setText("Payment History");
        paymentBtn.setBorder(null);
        paymentBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paymentBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        jSeparator2.setBackground(new java.awt.Color(71, 71, 71));
        jSeparator2.setForeground(new java.awt.Color(71, 71, 71));

        adminNameLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 15)); // NOI18N
        adminNameLabel.setText("Good Morning, Chamod Dilshan");

        jLabel2.setFont(new java.awt.Font("Inter 18pt Medium", 0, 13)); // NOI18N
        jLabel2.setText("Welcome Back to RideSwift");

        todayDateLabel.setFont(new java.awt.Font("Inter 28pt Light", 0, 14)); // NOI18N
        todayDateLabel.setText("12/12/2025");

        backupBtn.setBackground(new java.awt.Color(23, 23, 23));
        backupBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        backupBtn.setText("Backup & Restore");
        backupBtn.setBorder(null);
        backupBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        backupBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        pendingApprovalsBtn.setBackground(new java.awt.Color(23, 23, 23));
        pendingApprovalsBtn.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        pendingApprovalsBtn.setText("Pending Approvals");
        pendingApprovalsBtn.setBorder(null);
        pendingApprovalsBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        pendingApprovalsBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        pendingApprovalsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pendingApprovalsBtnActionPerformed(evt);
            }
        });

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        reloadBtn.setBackground(new java.awt.Color(34, 34, 34));
        reloadBtn.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        reloadBtn.setBorderPainted(false);
        reloadBtn.setFocusPainted(false);

        vehicleAddBtn1.setBackground(new java.awt.Color(34, 34, 34));
        vehicleAddBtn1.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 14)); // NOI18N
        vehicleAddBtn1.setText("Add Vehicle");
        vehicleAddBtn1.setBorderPainted(false);
        vehicleAddBtn1.setFocusPainted(false);
        vehicleAddBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vehicleAddBtn1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(logoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(dashboardBtn1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(vehicleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bookingBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(customersBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSeparator1)
                        .addComponent(revenueBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(usageBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                        .addComponent(reportBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paymentBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSeparator2)
                        .addComponent(backupBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pendingApprovalsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(mainCardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1103, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(adminNameLabel)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(todayDateLabel)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 617, Short.MAX_VALUE)
                        .addComponent(vehicleAddBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(reloadBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(vehicleAddBtn1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGap(15, 15, 15))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(adminNameLabel)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(todayDateLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel2)
                                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18))))
                        .addComponent(mainCardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(137, 137, 137)
                                .addComponent(dashboardBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(vehicleBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(bookingBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(customersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(logoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(14, 14, 14)
                        .addComponent(pendingApprovalsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(reportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(paymentBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(revenueBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(usageBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(backupBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 36, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // <editor-fold defaultstate="collapsed" desc="Button Events"> 

    private void vehicleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vehicleBtnActionPerformed
        cardLayout.show(mainCardPanel, "vehicle");
    }//GEN-LAST:event_vehicleBtnActionPerformed

    private void dashboardBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardBtn1ActionPerformed
        cardLayout.show(mainCardPanel, "dashboard");
    }//GEN-LAST:event_dashboardBtn1ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }//GEN-LAST:event_formWindowOpened

    private void bookingBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookingBtnActionPerformed
        cardLayout.show(mainCardPanel, "booking");
    }//GEN-LAST:event_bookingBtnActionPerformed

    private void customersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customersBtnActionPerformed
        cardLayout.show(mainCardPanel, "customer");
    }//GEN-LAST:event_customersBtnActionPerformed

    private void pendingApprovalsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pendingApprovalsBtnActionPerformed
        cardLayout.show(mainCardPanel, "pendingBookings");
    }//GEN-LAST:event_pendingApprovalsBtnActionPerformed

    private void vehicleAddBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vehicleAddBtn1ActionPerformed
        cardLayout.show(mainCardPanel, "vehicleRegister");
    }//GEN-LAST:event_vehicleAddBtn1ActionPerformed

    // </editor-fold> 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adminNameLabel;
    private javax.swing.JButton backupBtn;
    private javax.swing.JButton bookingBtn;
    private javax.swing.JButton customersBtn;
    private javax.swing.JButton dashboardBtn1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JPanel mainCardPanel;
    private javax.swing.JButton paymentBtn;
    private javax.swing.JButton pendingApprovalsBtn;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JButton reportBtn;
    private javax.swing.JButton revenueBtn;
    private javax.swing.JLabel todayDateLabel;
    private javax.swing.JButton usageBtn;
    private javax.swing.JButton vehicleAddBtn1;
    private javax.swing.JButton vehicleBtn;
    // End of variables declaration//GEN-END:variables
}
