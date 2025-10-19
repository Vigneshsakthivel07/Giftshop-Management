# 📁 Project Structure Explanation

## Complete File Organization

```
GiftShop_Management/
│
├── 📄 pom.xml                          # Maven configuration (dependencies)
├── 📄 COMPLETE_GUIDE.md                # Detailed documentation with all concepts
├── 📄 QUICK_START.md                   # 5-minute setup guide
├── 📄 PROJECT_STRUCTURE.md             # This file - structure explanation
│
├── 📁 sql/
│   └── 📄 giftshop_schema.sql         # Database creation script
│
└── 📁 src/main/java/com/example/giftshop/
    │
    ├── 📁 model/                       # Data Models (Java classes representing database tables)
    │   ├── 📄 Product.java            # Product entity (id, name, price, quantity, description)
    │   └── 📄 User.java               # User entity (id, username, password_hash, role)
    │
    ├── 📁 dao/                         # Data Access Objects (Database CRUD operations)
    │   ├── 📄 ProductDAO.java         # Product database operations
    │   │                               # - addProduct()
    │   │                               # - getProductById()
    │   │                               # - getAllProducts()
    │   │                               # - updateProduct()
    │   │                               # - deleteProduct()
    │   │
    │   └── 📄 UserDAO.java            # User database operations
    │                                   # - registerUser()
    │                                   # - loginUser()
    │                                   # - getUserById()
    │                                   # - getAllUsers()
    │                                   # - updateUser()
    │                                   # - deleteUser()
    │                                   # - changePassword()
    │
    ├── 📁 util/                        # Utility Classes (Helper functions)
    │   ├── 📄 DBConnection.java       # Database connection manager
    │   │                               # - getConnection() - Returns MySQL connection
    │   │
    │   └── 📄 PasswordUtil.java       # Password security utilities
    │                                   # - hashPassword() - Hash with SHA-256 + salt
    │                                   # - verifyPassword() - Compare hashed passwords
    │
    └── 📁 ui/                          # User Interface (Swing GUI components)
        ├── 📄 LoginFrame.java         # Login screen
        │                               # - Username and password fields
        │                               # - Login button → validates credentials
        │                               # - Register button → opens RegisterFrame
        │                               # - Entry point: main() method
        │
        ├── 📄 RegisterFrame.java      # Registration screen
        │                               # - Username, password, confirm password, role
        │                               # - Register button → creates new user
        │                               # - Back button → returns to login
        │                               # - Password validation (length, match)
        │
        └── 📄 MainFrame.java          # Main application window
                                        # - Tabbed interface (Products, Users)
                                        # - Product Management tab:
                                        #   • Table showing all products
                                        #   • Add, Update, Delete buttons
                                        #   • Form fields for product entry
                                        # - User Management tab (ADMIN only):
                                        #   • Table showing all users
                                        #   • Delete user, Change role buttons
```

---

## File Relationships (How They Connect)

### Data Flow:
```
UI Layer (LoginFrame, MainFrame)
    ↓ uses
DAO Layer (ProductDAO, UserDAO)
    ↓ uses
Util Layer (DBConnection, PasswordUtil)
    ↓ connects to
Database (MySQL - products, users tables)
```

### Example: Adding a Product
```
1. User clicks "Add Product" in MainFrame.java
   ↓
2. MainFrame creates Product object from form data
   ↓
3. MainFrame calls: productDAO.addProduct(product)
   ↓
4. ProductDAO.addProduct() gets connection from DBConnection
   ↓
5. ProductDAO executes: INSERT INTO products VALUES (...)
   ↓
6. Database stores the product
   ↓
7. MainFrame refreshes table to show new product
```

---

## Key Concepts in Each File

### Model Classes (Product.java, User.java)
- **Purpose**: Represent database rows as Java objects
- **Concept**: Object-Relational Mapping (ORM) - manual version
- **Contains**: Private fields, constructors, getters/setters, toString()

### DAO Classes (ProductDAO.java, UserDAO.java)
- **Purpose**: Handle all database operations
- **Concept**: Data Access Object pattern
- **Benefits**: Separates database logic from UI logic
- **Uses**: PreparedStatement (prevents SQL injection)

### Util Classes (DBConnection.java, PasswordUtil.java)
- **Purpose**: Reusable helper functions
- **DBConnection**: Singleton-like pattern for DB connections
- **PasswordUtil**: Security - hashing with SHA-256 + salt

### UI Classes (LoginFrame, RegisterFrame, MainFrame)
- **Purpose**: User interface (what users see and interact with)
- **Technology**: Java Swing (JFrame, JPanel, JTable, JButton, etc.)
- **Concept**: Event-driven programming (ActionListeners)

---

## Class Dependencies

```
LoginFrame.java
├── imports UserDAO
├── imports User
├── imports PasswordUtil
└── creates MainFrame (after successful login)

RegisterFrame.java
├── imports UserDAO
├── imports User
└── imports PasswordUtil

MainFrame.java
├── imports ProductDAO
├── imports UserDAO
├── imports Product
└── imports User

ProductDAO.java
├── imports DBConnection
└── imports Product

UserDAO.java
├── imports DBConnection
├── imports User
└── imports PasswordUtil

PasswordUtil.java
└── (no dependencies - pure utility)

DBConnection.java
└── (only Java SQL imports)
```

---

## Technology Stack

| Layer | Technology | Purpose |
|-------|-----------|---------|
| **Frontend** | Java Swing | Desktop GUI |
| **Backend** | JDBC | Database connectivity |
| **Database** | MySQL | Data storage |
| **Security** | SHA-256 + Salt | Password hashing |
| **Build Tool** | Maven | Dependency management |
| **Design Pattern** | DAO + MVC | Code organization |

---

## CRUD Operations Mapping

### Products:
| Operation | UI Action | DAO Method | SQL Query |
|-----------|-----------|------------|-----------|
| **Create** | Click "Add Product" | addProduct() | INSERT INTO products |
| **Read** | View table | getAllProducts() | SELECT * FROM products |
| **Update** | Select row + "Update" | updateProduct() | UPDATE products SET... |
| **Delete** | Select row + "Delete" | deleteProduct() | DELETE FROM products |

### Users:
| Operation | UI Action | DAO Method | SQL Query |
|-----------|-----------|------------|-----------|
| **Create** | Click "Register" | registerUser() | INSERT INTO users |
| **Read** | Login / View users table | loginUser(), getAllUsers() | SELECT * FROM users |
| **Update** | "Change Role" | updateUser() | UPDATE users SET... |
| **Delete** | "Delete User" | deleteUser() | DELETE FROM users |

---

## Entry Points

### To Run the Application:
**Main Method Location**: `src/main/java/com/example/giftshop/ui/LoginFrame.java`

```java
public static void main(String[] args) {
    // This is where the application starts
    SwingUtilities.invokeLater(() -> {
        LoginFrame frame = new LoginFrame();
        frame.setVisible(true);
    });
}
```

---

## Configuration Files

### pom.xml (Maven Configuration)
```xml
<dependencies>
    <!-- MySQL JDBC Driver -->
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.1.0</version>
    </dependency>
</dependencies>
```

### DBConnection.java (Database Configuration)
```java
private static final String URL = "jdbc:mysql://localhost:3306/giftshop";
private static final String USER = "root";        // CHANGE THIS
private static final String PASS = "your_password"; // CHANGE THIS
```

---

## Code Statistics

- **Total Classes**: 9
- **Model Classes**: 2 (Product, User)
- **DAO Classes**: 2 (ProductDAO, UserDAO)
- **Util Classes**: 2 (DBConnection, PasswordUtil)
- **UI Classes**: 3 (LoginFrame, RegisterFrame, MainFrame)
- **Total CRUD Methods**: 14
- **Database Tables**: 2 (products, users)

---

## Testing Checklist

- [ ] Database connection works
- [ ] User registration works
- [ ] User login works
- [ ] Add product works
- [ ] View products works
- [ ] Update product works
- [ ] Delete product works
- [ ] Admin can see User Management tab
- [ ] Regular user cannot see User Management tab
- [ ] Admin can delete users
- [ ] Admin can change user roles
- [ ] Password is hashed (not plain text in database)

---

## For Team Members

### How to Work Together:
1. **Frontend Team**: Focus on UI classes (LoginFrame, RegisterFrame, MainFrame)
2. **Backend Team**: Focus on DAO classes (ProductDAO, UserDAO)
3. **Database Team**: Focus on SQL schema and DBConnection
4. **Security Team**: Focus on PasswordUtil and user authentication

### Git Workflow:
```bash
# Create your branch
git checkout -b feature/your-feature-name

# Make changes and commit
git add .
git commit -m "Add: description of changes"

# Push to your branch
git push origin feature/your-feature-name

# Create Pull Request for team review
```

---

**Need Help?** Refer to COMPLETE_GUIDE.md for detailed explanations!
