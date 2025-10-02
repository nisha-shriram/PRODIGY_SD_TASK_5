package WebApplication;


import java.awt.BorderLayout;

import java.awt.Color;
import java.awt.Font;
import java.io.FileWriter;
import java.io.IOException;

//import javax.lang.model.util.Elements;
//import javax.lang.model.util.Elements;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

 public class WebScraperApp extends JFrame {

	private JTable table;
	private DefaultTableModel model;

	    public WebScraperApp() {
	        setTitle("Web Scraper - E-Commerce Data");
	        setSize(800, 500);
	        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        getContentPane().setBackground(new Color(30, 30, 60));

	        // Title Label
	        JLabel title = new JLabel("E-Commerce Product Scraper", SwingConstants.CENTER);
	        title.setFont(new Font("Arial", Font.BOLD, 22));
	        title.setForeground(Color.WHITE);

	        // Table setup
	        model = new DefaultTableModel(new String[]{"Product Name", "Price", "Availability"}, 0);
	        table = new JTable(model);
	        table.setRowHeight(28);
	        table.setFont(new Font("Serif", Font.PLAIN, 16));
	        table.setBackground(new Color(245, 245, 245));

	        JScrollPane scrollPane = new JScrollPane(table);

	        // Buttons
	        JButton scrapeBtn = new JButton("Scrape Data");
	        scrapeBtn.setBackground(new Color(0, 153, 76));
	        scrapeBtn.setForeground(Color.WHITE);
	        scrapeBtn.setFont(new Font("Arial", Font.BOLD, 16));

	        JButton exportBtn = new JButton("Export to CSV");
	        exportBtn.setBackground(new Color(0, 102, 204));
	        exportBtn.setForeground(Color.WHITE);
	        exportBtn.setFont(new Font("Arial", Font.BOLD, 16));

	        // Panel for buttons
	        JPanel btnPanel = new JPanel();
	        btnPanel.setBackground(new Color(30, 30, 60));
	        btnPanel.add(scrapeBtn);
	        btnPanel.add(exportBtn);

	        // Layout
	        setLayout(new BorderLayout());
	        add(title, BorderLayout.NORTH);
	        add(scrollPane, BorderLayout.CENTER);
	        add(btnPanel, BorderLayout.SOUTH);

	        // Scrape action
	        scrapeBtn.addActionListener(e -> scrapeData());

	        // Export action
	        exportBtn.addActionListener(e -> exportCSV());
	    }
	    
	    /*   private void scrapeData() {
	    	try {
	    		Document doc = Jsoup.connect("http://books.toscrape.com/").get();
	    		System.out.println(doc.title());
	    		
	    	} catch(Exception e) {
	    		e.printStackTrace();
	    	}
	    }*/

	    private void scrapeData() {
	        try {
	            String url = "http://books.toscrape.com/";
	            Document doc = Jsoup.connect(url).get();
	            Elements products = doc.select(".product_pod");

	            model.setRowCount(0); // clear old data

	            for (Element product : products) {
	                String name = product.select("h3 a").attr("title");
	                
	                String price = product.select(".price_color").text();
	                String availability = product.select(".availability").text().trim();

	                model.addRow(new Object[]{name, price, availability});
	            }

	            JOptionPane.showMessageDialog(this, "Scraping Completed!", "Success", JOptionPane.INFORMATION_MESSAGE);

	        } catch (IOException ex) {
	            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Failed", JOptionPane.ERROR_MESSAGE);
	        }
	    }

	    private void exportCSV() {
	        try (FileWriter writer = new FileWriter("products.csv")) {
	            for (int i = 0; i < model.getRowCount(); i++) {
	                writer.append(model.getValueAt(i, 0).toString()).append(",");
	                writer.append(model.getValueAt(i, 1).toString()).append(",");
	                writer.append(model.getValueAt(i, 2).toString()).append("\n");
	            }
	            JOptionPane.showMessageDialog(this, "Data exported to products.csv", "Export Successful", JOptionPane.INFORMATION_MESSAGE);
	        } catch (IOException e) {
	            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Export Failed", JOptionPane.ERROR_MESSAGE);
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new WebScraperApp().setVisible(true));
	    }
	}


