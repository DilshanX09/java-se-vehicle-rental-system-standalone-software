package com.rideswift.CustomRenderComponent;

import com.rideswift.Constant.Colors;
import java.awt.Color;
import java.awt.Font;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;

public class ChartRender {

    public ChartPanel initCharts(
            String chartTitle,
            String xAxisTItle,
            String yAxixTitle,
            DefaultCategoryDataset dataset
    ) {

        JFreeChart chart = ChartFactory.createBarChart(chartTitle, xAxisTItle, yAxixTitle, dataset);
        chart.setBorderStroke(null);
        chart.setBackgroundPaint(Colors.PRIMARAY);
        chart.setBorderVisible(false);

        CategoryPlot plot = chart.getCategoryPlot();
        plot.setOutlineVisible(false);
        plot.setBackgroundPaint(Colors.PRIMARAY);
        plot.setRangeGridlinePaint(Colors.MID_GRAY);

        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, Colors.MID_RED);
        renderer.setDrawBarOutline(false);
        renderer.setBarPainter(new StandardBarPainter());

        chart.getTitle().setFont(new Font("Inter 24pt SemiBold", Font.BOLD, 22));
        chart.getTitle().setPaint(Color.WHITE);

        plot.getDomainAxis().setLabelFont(new Font("Inter 18pt", Font.BOLD, 16));
        plot.getDomainAxis().setLabelPaint(Colors.MID_GRAY);

        plot.getRangeAxis().setLabelFont(new Font("Inter 18pt", Font.BOLD, 16));
        plot.getRangeAxis().setLabelPaint(Colors.MID_GRAY);

        plot.getDomainAxis().setTickLabelFont(new Font("Inter 18pt", Font.PLAIN, 14));
        plot.getDomainAxis().setTickLabelPaint(Colors.MID_GRAY);

        plot.getRangeAxis().setTickLabelFont(new Font("Inter 18pt", Font.PLAIN, 14));
        plot.getRangeAxis().setTickLabelPaint(Colors.MID_GRAY);

        chart.getLegend().setItemFont(new Font("Inter 18pt", Font.PLAIN, 14));
        chart.getLegend().setItemPaint(Colors.MID_GRAY);
        chart.getLegend().setBackgroundPaint(Colors.PRIMARAY);
        chart.getLegend().setBorder(0, 0, 0, 0);

        ChartPanel chartPanel = new ChartPanel(chart);
        return chartPanel;
    }
}
