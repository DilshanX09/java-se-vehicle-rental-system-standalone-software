package com.rideswift.CustomRenderComponent;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.rideswift.Constant.Colors;
import com.rideswift.Interfaces.Dialogs.BookingDialog;
import com.rideswift.Interfaces.Dialogs.CustomerDialog;
import com.rideswift.Interfaces.Dialogs.PendingBookingDialog;
import com.rideswift.Interfaces.Dialogs.VehicleDialog;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Frame;
import javax.swing.table.TableColumn;
import java.awt.event.ActionEvent;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTable;

public class ActionButtonRender {

    public void actionButton(TableColumn actionColumn, JTable actionTable, String modelType, Frame parentFrame) {

        actionColumn.setCellRenderer((table, value, isSelected, hasFocus, row, column) -> {
            JButton btn = new JButton();
            btn.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Edit.svg", 25, 25));
            btn.setForeground(Color.WHITE);
            btn.setBackground(Colors.PRIMARAY);
            btn.setBorder(null);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.setFocusPainted(false);
            return btn;
        });

        actionColumn.setCellEditor(new DefaultCellEditor(new JCheckBox()) {
            private final JButton button = new JButton();

            {
                button.setIcon(new FlatSVGIcon("com/rideswift/Resources/Icons/Edit.svg", 25, 25));
                button.setForeground(Color.WHITE);
                button.setBackground(Colors.PRIMARAY);
                button.setBorder(null);
                button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                button.setFocusPainted(false);

                button.addActionListener((ActionEvent e) -> {

                    switch (modelType) {
                        case "bookingModel":
                            new BookingDialog(parentFrame, true,
                                    actionTable.getValueAt(actionTable.getSelectedRow(), 0))
                                    .setVisible(true);
                            break;
                        case "CustomerModel":
                            new CustomerDialog(parentFrame, true,
                                    actionTable.getValueAt(actionTable.getSelectedRow(), 0))
                                    .setVisible(true);
                            break;
                        case "vehicleModel":
                            new VehicleDialog(parentFrame, true,
                                    actionTable.getValueAt(actionTable.getSelectedRow(), 0))
                                    .setVisible(true);
                            break;
                        case "pendingBookingModel":
                            new PendingBookingDialog(parentFrame, true,
                                    actionTable.getValueAt(actionTable.getSelectedRow(), 0))
                                    .setVisible(true);
                            break;
                        default:
                            break;
                    }

                    fireEditingStopped();
                });
            }

            @Override
            public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
                return button;
            }
        });
    }
}
