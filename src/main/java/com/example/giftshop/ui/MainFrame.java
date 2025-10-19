package com.example.giftshop.ui;

import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

import com.example.giftshop.dao.ProductDAO;
import com.example.giftshop.dao.UserDAO;
import com.example.giftshop.model.Product;
import com.example.giftshop.model.User;

/**
 * MainFrame - Main application window with tabbed interface
 * Shows Product Management and User Management (for admins)
 */
public class MainFrame extends JFrame {
    private ProductDAO dao = new ProductDAO();
    private UserDAO userDAO = new UserDAO();
    private User currentUser;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTabbedPane tabbedPane;

    public MainFrame(User currentUser) {
        this.currentUser = currentUser;
        setTitle("Gift Shop Manager - Welcome, " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
        loadProducts();
    }


    private void initUI() {
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Dashboard Tab
        JPanel dashboardPanel = createDashboardPanel();
        tabbedPane.addTab("Dashboard", dashboardPanel);
        
        // Product Management Tab
        JPanel productPanel = createProductManagementPanel();
        tabbedPane.addTab("Product Management", productPanel);
        
        // User Management Tab (only for admins)
        if ("ADMIN".equals(currentUser.getRole())) {
            JPanel userPanel = createUserManagementPanel();
            tabbedPane.addTab("User Management", userPanel);
        }
        
        add(tabbedPane);
    }

    private JPanel createProductManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search & Filter"));
        
        JTextField searchIdField = new JTextField(8);
        JTextField searchNameField = new JTextField(15);
        JButton searchByIdBtn = createStyledButton("Search by ID", new Color(60, 120, 160));
        JButton searchByNameBtn = createStyledButton("Search by Name", new Color(60, 120, 160));
        JButton showAllBtn = createStyledButton("Show All", new Color(100, 100, 100));
        JButton viewDetailsBtn = createStyledButton("View Details", new Color(80, 140, 80));
        
        searchPanel.add(new JLabel("ID:"));
        searchPanel.add(searchIdField);
        searchPanel.add(searchByIdBtn);
        searchPanel.add(new JLabel("Name:"));
        searchPanel.add(searchNameField);
        searchPanel.add(searchByNameBtn);
        searchPanel.add(showAllBtn);
        searchPanel.add(viewDetailsBtn);
        
        panel.add(searchPanel, BorderLayout.NORTH);
        
        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID","Name","Price","Qty","Description"}, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setRowHeight(25);
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(80);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);
        table.getColumnModel().getColumn(4).setPreferredWidth(250);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Form panel
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Product Operations"));
        
        JTextField nameF = new JTextField(12);
        JTextField priceF = new JTextField(6);
        JTextField qtyF = new JTextField(4);
        JTextField descF = new JTextField(20);
        JButton addBtn = createStyledButton("Add Product", new Color(70, 130, 180));
        JButton updBtn = createStyledButton("Update", new Color(255, 165, 0));
        JButton delBtn = createStyledButton("Delete", new Color(220, 20, 60));

        form.add(new JLabel("Name:")); form.add(nameF);
        form.add(new JLabel("Price (₹):")); form.add(priceF);
        form.add(new JLabel("Qty:")); form.add(qtyF);
        form.add(new JLabel("Desc:")); form.add(descF);
        form.add(addBtn); form.add(updBtn); form.add(delBtn);

        panel.add(form, BorderLayout.SOUTH);

        // Event listeners
        addBtn.addActionListener(e -> {
            try {
                String name = nameF.getText().trim();
                if (name.isEmpty()) { 
                    JOptionPane.showMessageDialog(this, "Name required"); 
                    return; 
                }
                double price = Double.parseDouble(priceF.getText().trim());
                int qty = Integer.parseInt(qtyF.getText().trim());
                String desc = descF.getText().trim();
                
                Product p = new Product(name, desc, price, qty);
                dao.addProduct(p);
                loadProducts();
                
                // Clear fields
                nameF.setText(""); 
                priceF.setText(""); 
                qtyF.setText(""); 
                descF.setText("");
                
                JOptionPane.showMessageDialog(this, "Product added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format for price or qty");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            }
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { 
                JOptionPane.showMessageDialog(this, "Select a product"); 
                return; 
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Delete product ID " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    dao.deleteProduct(id);
                    loadProducts();
                    JOptionPane.showMessageDialog(this, "Product deleted successfully!");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
                }
            }
        });

        updBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { 
                JOptionPane.showMessageDialog(this, "Select a product"); 
                return; 
            }
            try {
                int id = (int) tableModel.getValueAt(row, 0);
                String currentName = (String) tableModel.getValueAt(row, 1);
                String currentPrice = String.valueOf(tableModel.getValueAt(row, 2));
                String currentQty = String.valueOf(tableModel.getValueAt(row, 3));
                String currentDesc = (String) tableModel.getValueAt(row, 4);

                String name = JOptionPane.showInputDialog(this, "Name:", currentName);
                if (name == null) return;
                String priceS = JOptionPane.showInputDialog(this, "Price:", currentPrice);
                if (priceS == null) return;
                String qtyS = JOptionPane.showInputDialog(this, "Quantity:", currentQty);
                if (qtyS == null) return;
                String desc = JOptionPane.showInputDialog(this, "Description:", currentDesc);
                if (desc == null) return;

                Product p = new Product(name, desc, Double.parseDouble(priceS), Integer.parseInt(qtyS));
                p.setId(id);
                dao.updateProduct(p);
                loadProducts();
                JOptionPane.showMessageDialog(this, "Product updated successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            }
        });

        // Search by ID functionality
        searchByIdBtn.addActionListener(e -> {
            String idText = searchIdField.getText().trim();
            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an ID to search");
                return;
            }
            try {
                int id = Integer.parseInt(idText);
                Product product = dao.getProductById(id);
                tableModel.setRowCount(0);
                if (product != null) {
                    tableModel.addRow(new Object[]{product.getId(), product.getName(), 
                        product.getPrice(), product.getQuantity(), product.getDescription()});
                } else {
                    JOptionPane.showMessageDialog(this, "No product found with ID: " + id);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            }
        });

        // Search by Name functionality
        searchByNameBtn.addActionListener(e -> {
            String searchName = searchNameField.getText().trim().toLowerCase();
            if (searchName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a name to search");
                return;
            }
            try {
                List<Product> allProducts = dao.getAllProducts();
                tableModel.setRowCount(0);
                int found = 0;
                for (Product p : allProducts) {
                    if (p.getName().toLowerCase().contains(searchName)) {
                        tableModel.addRow(new Object[]{p.getId(), p.getName(), 
                            p.getPrice(), p.getQuantity(), p.getDescription()});
                        found++;
                    }
                }
                if (found == 0) {
                    JOptionPane.showMessageDialog(this, "No products found matching: " + searchName);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            }
        });

        // Show All functionality
        showAllBtn.addActionListener(e -> {
            loadProducts();
            searchIdField.setText("");
            searchNameField.setText("");
        });

        // View Details functionality
        viewDetailsBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a product");
                return;
            }
            try {
                int id = (int) tableModel.getValueAt(row, 0);
                Product product = dao.getProductById(id);
                if (product != null) {
                    showProductDetails(product);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            }
        });

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    try {
                        int row = table.getSelectedRow();
                        if (row != -1) {
                            int id = (int) tableModel.getValueAt(row, 0);
                            Product product = dao.getProductById(id);
                            if (product != null) {
                                showProductDetails(product);
                            }
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(MainFrame.this, "Error: " + ex.getMessage());
                    }
                }
            }
        });
        
        return panel;
    }

    // Helper method to create styled buttons
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    // Show product details in a dialog
    private void showProductDetails(Product product) {
        JDialog dialog = new JDialog(this, "Product Details - ID: " + product.getId(), true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Product Information", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(70, 130, 180));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Details panel
        JPanel detailsPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font valueFont = new Font("Arial", Font.PLAIN, 14);
        
        JLabel idLabel = new JLabel("Product ID:");
        idLabel.setFont(labelFont);
        JLabel idValue = new JLabel(String.valueOf(product.getId()));
        idValue.setFont(valueFont);
        
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        JLabel nameValue = new JLabel(product.getName());
        nameValue.setFont(valueFont);
        
        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setFont(labelFont);
        JLabel priceValue = new JLabel("₹" + String.format("%.2f", product.getPrice()));
        priceValue.setFont(valueFont);
        priceValue.setForeground(new Color(0, 128, 0));
        
        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setFont(labelFont);
        JLabel qtyValue = new JLabel(String.valueOf(product.getQuantity()));
        qtyValue.setFont(valueFont);
        
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(labelFont);
        JTextArea descValue = new JTextArea(product.getDescription());
        descValue.setFont(valueFont);
        descValue.setLineWrap(true);
        descValue.setWrapStyleWord(true);
        descValue.setEditable(false);
        descValue.setBackground(detailsPanel.getBackground());
        
        detailsPanel.add(idLabel);
        detailsPanel.add(idValue);
        detailsPanel.add(nameLabel);
        detailsPanel.add(nameValue);
        detailsPanel.add(priceLabel);
        detailsPanel.add(priceValue);
        detailsPanel.add(qtyLabel);
        detailsPanel.add(qtyValue);
        detailsPanel.add(descLabel);
        detailsPanel.add(new JScrollPane(descValue));
        
        mainPanel.add(detailsPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton closeButton = createStyledButton("Close", new Color(100, 100, 100));
        closeButton.setPreferredSize(new Dimension(100, 35));
        closeButton.addActionListener(e -> dialog.dispose());
        buttonPanel.add(closeButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);
        dialog.setVisible(true);
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Title
        JLabel titleLabel = new JLabel("Dashboard & Statistics", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(70, 130, 180));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Stat cards
        JPanel totalProductsCard = createStatCard("Total Products", "0", new Color(70, 130, 180));
        JPanel totalValueCard = createStatCard("Total Inventory Value", "₹0.00", new Color(60, 179, 113));
        JPanel lowStockCard = createStatCard("Low Stock Items", "0", new Color(255, 165, 0));
        JPanel outOfStockCard = createStatCard("Out of Stock", "0", new Color(220, 20, 60));
        JPanel totalUsersCard = createStatCard("Total Users", "0", new Color(147, 112, 219));
        JPanel avgPriceCard = createStatCard("Average Price", "₹0.00", new Color(100, 149, 237));
        
        statsPanel.add(totalProductsCard);
        statsPanel.add(totalValueCard);
        statsPanel.add(lowStockCard);
        statsPanel.add(outOfStockCard);
        if ("ADMIN".equals(currentUser.getRole())) {
            statsPanel.add(totalUsersCard);
        }
        statsPanel.add(avgPriceCard);
        
        panel.add(statsPanel, BorderLayout.CENTER);
        
        // Refresh button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton refreshStatsBtn = createStyledButton("Refresh Statistics", new Color(70, 130, 180));
        refreshStatsBtn.setPreferredSize(new Dimension(180, 40));
        bottomPanel.add(refreshStatsBtn);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Load stats
        refreshStatsBtn.addActionListener(e -> updateDashboardStats(
            totalProductsCard, totalValueCard, lowStockCard, 
            outOfStockCard, totalUsersCard, avgPriceCard));
        
        // Initial load
        updateDashboardStats(totalProductsCard, totalValueCard, lowStockCard, 
            outOfStockCard, totalUsersCard, avgPriceCard);
        
        return panel;
    }
    
    private JPanel createStatCard(String label, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        card.setBackground(Color.WHITE);
        
        JLabel labelText = new JLabel(label, SwingConstants.CENTER);
        labelText.setFont(new Font("Arial", Font.BOLD, 14));
        labelText.setForeground(color);
        
        JLabel valueText = new JLabel(value, SwingConstants.CENTER);
        valueText.setFont(new Font("Arial", Font.BOLD, 24));
        valueText.setForeground(color);
        valueText.setName("value"); // For updating later
        
        card.add(labelText, BorderLayout.NORTH);
        card.add(valueText, BorderLayout.CENTER);
        
        return card;
    }
    
    private void updateDashboardStats(JPanel totalProductsCard, JPanel totalValueCard, 
                                      JPanel lowStockCard, JPanel outOfStockCard, 
                                      JPanel totalUsersCard, JPanel avgPriceCard) {
        try {
            List<Product> products = dao.getAllProducts();
            
            // Calculate statistics
            int totalProducts = products.size();
            double totalValue = 0;
            int lowStock = 0;
            int outOfStock = 0;
            double avgPrice = 0;
            
            for (Product p : products) {
                totalValue += p.getPrice() * p.getQuantity();
                if (p.getQuantity() == 0) outOfStock++;
                else if (p.getQuantity() < 5) lowStock++;
            }
            
            if (totalProducts > 0) {
                avgPrice = products.stream().mapToDouble(Product::getPrice).average().orElse(0);
            }
            
            // Update cards
            updateCardValue(totalProductsCard, String.valueOf(totalProducts));
            updateCardValue(totalValueCard, "₹" + String.format("%.2f", totalValue));
            updateCardValue(lowStockCard, String.valueOf(lowStock));
            updateCardValue(outOfStockCard, String.valueOf(outOfStock));
            updateCardValue(avgPriceCard, "₹" + String.format("%.2f", avgPrice));
            
            if ("ADMIN".equals(currentUser.getRole())) {
                List<User> users = userDAO.getAllUsers();
                updateCardValue(totalUsersCard, String.valueOf(users.size()));
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading statistics: " + ex.getMessage());
        }
    }
    
    private void updateCardValue(JPanel card, String newValue) {
        for (Component c : card.getComponents()) {
            if (c instanceof JLabel && "value".equals(c.getName())) {
                ((JLabel) c).setText(newValue);
                break;
            }
        }
    }

    private JPanel createUserManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        DefaultTableModel userTableModel = new DefaultTableModel(
            new Object[]{"ID","Username","Role","Created At"}, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable userTable = new JTable(userTableModel);
        userTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        userTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        userTable.setRowHeight(25);
        panel.add(new JScrollPane(userTable), BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("User Operations"));
        
        JButton refreshBtn = createStyledButton("Refresh", new Color(70, 130, 180));
        JButton deleteBtn = createStyledButton("Delete User", new Color(220, 20, 60));
        JButton changeRoleBtn = createStyledButton("Change Role", new Color(255, 165, 0));
        
        buttonPanel.add(refreshBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(changeRoleBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Load users
        Runnable loadUsers = () -> {
            try {
                List<User> users = userDAO.getAllUsers();
                userTableModel.setRowCount(0);
                for (User u : users) {
                    String createdAt = u.getCreatedAt() != null ? u.getCreatedAt() : "N/A";
                    userTableModel.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole(), createdAt});
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Load error: " + ex.getMessage());
            }
        };
        
        loadUsers.run();

        refreshBtn.addActionListener(e -> loadUsers.run());

        deleteBtn.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a user");
                return;
            }
            int userId = (int) userTableModel.getValueAt(row, 0);
            if (userId == currentUser.getId()) {
                JOptionPane.showMessageDialog(this, "Cannot delete yourself!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Delete user?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    userDAO.deleteUser(userId);
                    loadUsers.run();
                    JOptionPane.showMessageDialog(this, "User deleted successfully!");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
                }
            }
        });

        changeRoleBtn.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a user");
                return;
            }
            try {
                int userId = (int) userTableModel.getValueAt(row, 0);
                String username = (String) userTableModel.getValueAt(row, 1);
                String currentRole = (String) userTableModel.getValueAt(row, 2);
                
                String[] roles = {"USER", "ADMIN"};
                String newRole = (String) JOptionPane.showInputDialog(this, 
                    "Select new role for " + username, "Change Role",
                    JOptionPane.QUESTION_MESSAGE, null, roles, currentRole);
                
                if (newRole != null && !newRole.equals(currentRole)) {
                    User user = userDAO.getUserById(userId);
                    user.setRole(newRole);
                    userDAO.updateUser(user);
                    loadUsers.run();
                    JOptionPane.showMessageDialog(this, "Role updated successfully!");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            }
        });
        
        return panel;
    }


    private void loadProducts() {
        try {
            List<Product> list = dao.getAllProducts();
            tableModel.setRowCount(0);
            for (Product p : list) {
                tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getPrice(), p.getQuantity(), p.getDescription()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Load error: " + ex.getMessage());
        }
    }
}
