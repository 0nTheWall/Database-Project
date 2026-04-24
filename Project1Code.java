import java.io.File;
import java.sql.*;
import java.util.Scanner;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;

public class Project1Code {
    
    private static Connection connection;
    private static Document xmlDoc;
    private static XPath xpath;
    
    public static void main(String[] args) {
        try {
            loadConfiguration();
            
            connectToDatabase();
            
            runQueryMenu();
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
    }
    
    private static void loadConfiguration() throws Exception {
        System.out.println("Loading configuration from configuration.xml...");
        
        File xmlFile = new File("configuration.xml");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        xmlDoc = builder.parse(xmlFile);
        
        XPathFactory xPathFactory = XPathFactory.newInstance();
        xpath = xPathFactory.newXPath();
        
        System.out.println("Configuration loaded successfully.\n");
    }
    
    private static void connectToDatabase() throws Exception {
        String dbName = xpath.evaluate("/configuration/db/dbName", xmlDoc);
        String user = xpath.evaluate("/configuration/db/user", xmlDoc);
        String password = xpath.evaluate("/configuration/db/password", xmlDoc);
        String host = xpath.evaluate("/configuration/db/host", xmlDoc);
        String port = xpath.evaluate("/configuration/db/port", xmlDoc);
        
        String connectionString = String.format(
            "jdbc:mysql://%s:%s/%s?user=%s&password=%s",
            host, port, dbName, user, password
        );
        
        System.out.println("Connecting to database: " + dbName);
        connection = DriverManager.getConnection(connectionString);
        System.out.println("Connected successfully!\n");
    }
    
    private static void runQueryMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            printMenu();
            System.out.print("Enter the query to execute: ");
            String choice = scanner.nextLine().trim().toLowerCase();
            System.out.println();
            
            if (choice.equals("exit")) {
                running = false;
                System.out.println("Exiting application...");
            } else {
                executeQuery(choice, scanner);
            }
            System.out.println();
        }
        
        scanner.close();
    }
    
    private static void printMenu() {
        System.out.println("========================================");
        System.out.println("Water Treatment Decision Support System");
        System.out.println("========================================");
        System.out.println("a - List all facilities and treatments they perform");
        System.out.println("b - List facilities that can perform a given treatment");
        System.out.println("c - Total water consumption per month");
        System.out.println("d - Total waste water generated per month");
        System.out.println("e - Average water consumption (industrial)");
        System.out.println("f - Average waste water (agricultural)");
        System.out.println("g - List water sources with quality below threshold");
        System.out.println("h - List treatments done to a water source");
        System.out.println("i - List treatments required by a regulation");
        System.out.println("j - Insert 2 new treatments");
        System.out.println("k - Insert new regulation with treatments");
        System.out.println("l - Update facility to perform new treatments");
        System.out.println("m - Total water treated between two dates");
        System.out.println("exit - Exit application");
        System.out.println("========================================");
    }
    
    private static void executeQuery(String queryId, Scanner scanner) {
        try {
            switch (queryId) {
                case "a":
                    executeQueryA();
                    break;
                case "b":
                    executeQueryB(scanner);
                    break;
                case "c":
                    executeQueryC();
                    break;
                case "d":
                    executeQueryD();
                    break;
                case "e":
                    executeQueryE();
                    break;
                case "f":
                    executeQueryF();
                    break;
                case "g":
                    executeQueryG(scanner);
                    break;
                case "h":
                    executeQueryH(scanner);
                    break;
                case "i":
                    executeQueryI(scanner);
                    break;
                case "j":
                    executeQueryJ(scanner);
                    break;
                case "k":
                    executeQueryK(scanner);
                    break;
                case "l":
                    executeQueryL(scanner);
                    break;
                case "m":
                    executeQueryM(scanner);
                    break;
                default:
                    System.out.println("Invalid query choice. Please try again.");
            }
        } catch (Exception e) {
            System.err.println("Error executing query: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void executeQueryA() throws Exception {
        String query = xpath.evaluate("/configuration/queries/query[@id='a']", xmlDoc);
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        
        System.out.println("FACILITIES AND TREATMENTS:");
        System.out.println("--------------------------------------------------");
        
        int currentFacilityId = -1;
        while (rs.next()) {
            int facilityId = rs.getInt("facility_id");
            String facilityName = rs.getString("facility_name");
            String treatmentName = rs.getString("treatment_name");
            
            if (facilityId != currentFacilityId) {
                System.out.println("\nFacility ID: " + facilityId);
                System.out.println("Name: " + facilityName);
                System.out.println("Treatments:");
                currentFacilityId = facilityId;
            }
            
            if (treatmentName != null) {
                System.out.println("  - " + treatmentName);
            }
        }
        
        rs.close();
        stmt.close();
    }
    
    private static void executeQueryB(Scanner scanner) throws Exception {
        System.out.print("Enter treatment ID: ");
        int treatmentId = Integer.parseInt(scanner.nextLine().trim());
        
        String query = xpath.evaluate("/configuration/queries/query[@id='b']", xmlDoc);
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, treatmentId);
        ResultSet rs = pstmt.executeQuery();
        
        System.out.println("\nFACILITIES THAT CAN PERFORM THIS TREATMENT:");
        System.out.println("--------------------------------------------------");
        
        boolean hasResults = false;
        while (rs.next()) {
            if (!hasResults) {
                System.out.println("Treatment: " + rs.getString("treatment_name"));
                System.out.println();
                hasResults = true;
            }
            System.out.println("Facility ID: " + rs.getInt("facility_id"));
            System.out.println("Name: " + rs.getString("facility_name"));
            System.out.println("Address: " + rs.getString("address"));
            System.out.println();
        }
        
        if (!hasResults) {
            System.out.println("No facilities found for this treatment.");
        }
        
        rs.close();
        pstmt.close();
    }
    
    private static void executeQueryC() throws Exception {
        String query = xpath.evaluate("/configuration/queries/query[@id='c']", xmlDoc);
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        
        if (rs.next()) {
            double total = rs.getDouble("total_water_consumption");
            System.out.println("TOTAL WATER CONSUMPTION PER MONTH:");
            System.out.println("--------------------------------------------------");
            System.out.printf("%.2f gallons\n", total);
        }
        
        rs.close();
        stmt.close();
    }
    
    private static void executeQueryD() throws Exception {
        String query = xpath.evaluate("/configuration/queries/query[@id='d']", xmlDoc);
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        
        if (rs.next()) {
            double total = rs.getDouble("total_waste_water");
            System.out.println("TOTAL WASTE WATER GENERATED PER MONTH:");
            System.out.println("--------------------------------------------------");
            System.out.printf("%.2f gallons\n", total);
        }
        
        rs.close();
        stmt.close();
    }
    
    private static void executeQueryE() throws Exception {
        String query = xpath.evaluate("/configuration/queries/query[@id='e']", xmlDoc);
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        
        if (rs.next()) {
            double avg = rs.getDouble("avg_industrial_consumption");
            System.out.println("AVERAGE WATER CONSUMPTION (INDUSTRIAL):");
            System.out.println("--------------------------------------------------");
            System.out.printf("%.2f gallons per month\n", avg);
        }
        
        rs.close();
        stmt.close();
    }
    
    private static void executeQueryF() throws Exception {
        String query = xpath.evaluate("/configuration/queries/query[@id='f']", xmlDoc);
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        
        if (rs.next()) {
            double avg = rs.getDouble("avg_agricultural_waste");
            System.out.println("AVERAGE WASTE WATER (AGRICULTURAL):");
            System.out.println("--------------------------------------------------");
            System.out.printf("%.2f gallons per month\n", avg);
        }
        
        rs.close();
        stmt.close();
    }
    
    private static void executeQueryG(Scanner scanner) throws Exception {
        System.out.print("Enter maximum quality level (1-10): ");
        int maxQuality = Integer.parseInt(scanner.nextLine().trim());
        
        String query = xpath.evaluate("/configuration/queries/query[@id='g']", xmlDoc);
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, maxQuality);
        ResultSet rs = pstmt.executeQuery();
        
        System.out.println("\nWATER SOURCES WITH QUALITY < " + maxQuality + ":");
        System.out.println("--------------------------------------------------");
        
        boolean hasResults = false;
        while (rs.next()) {
            hasResults = true;
            System.out.println("Source ID: " + rs.getInt("source_id"));
            System.out.println("ID Number: " + rs.getString("identification_number"));
            System.out.println("Location: " + rs.getString("location"));
            System.out.println("Quality Level: " + rs.getInt("quality_level"));
            System.out.printf("Quantity: %.2f gallons\n", rs.getDouble("available_quantity"));
            System.out.println();
        }
        
        if (!hasResults) {
            System.out.println("No water sources found with quality below " + maxQuality);
        }
        
        rs.close();
        pstmt.close();
    }
    
    private static void executeQueryH(Scanner scanner) throws Exception {
        System.out.print("Enter water source ID: ");
        int sourceId = Integer.parseInt(scanner.nextLine().trim());
        
        String query = xpath.evaluate("/configuration/queries/query[@id='h']", xmlDoc);
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, sourceId);
        ResultSet rs = pstmt.executeQuery();
        
        System.out.println("\nTREATMENTS DONE TO WATER SOURCE " + sourceId + ":");
        System.out.println("--------------------------------------------------");
        
        boolean hasResults = false;
        while (rs.next()) {
            hasResults = true;
            System.out.println("Event ID: " + rs.getInt("event_id"));
            System.out.println("Date: " + rs.getDate("treatment_date"));
            System.out.println("Treatment: " + rs.getString("treatment_name"));
            System.out.println("Facility: " + rs.getString("facility_name"));
            System.out.printf("Quantity: %.2f gallons\n", rs.getDouble("water_quantity"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println();
        }
        
        if (!hasResults) {
            System.out.println("No treatment events found for this water source.");
        }
        
        rs.close();
        pstmt.close();
    }
    
    private static void executeQueryI(Scanner scanner) throws Exception {
        System.out.print("Enter regulation ID: ");
        int regulationId = Integer.parseInt(scanner.nextLine().trim());
        
        String query = xpath.evaluate("/configuration/queries/query[@id='i']", xmlDoc);
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, regulationId);
        ResultSet rs = pstmt.executeQuery();
        
        System.out.println("\nTREATMENTS REQUIRED BY REGULATION " + regulationId + ":");
        System.out.println("--------------------------------------------------");
        
        boolean hasResults = false;
        while (rs.next()) {
            if (!hasResults) {
                System.out.println("Regulation: " + rs.getString("regulation_name"));
                System.out.println();
                hasResults = true;
            }
            System.out.println("Order: " + rs.getInt("sequence_order"));
            System.out.println("Treatment: " + rs.getString("treatment_name"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println();
        }
        
        if (!hasResults) {
            System.out.println("No treatments found for this regulation.");
        }
        
        rs.close();
        pstmt.close();
    }
    
    private static void executeQueryJ(Scanner scanner) throws Exception {
        String query = xpath.evaluate("/configuration/queries/query[@id='j']", xmlDoc);
        
        for (int i = 1; i <= 2; i++) {
            System.out.println("Enter details for treatment " + i + ":");
            System.out.print("Treatment ID: ");
            int treatmentId = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Treatment Number: ");
            String treatmentNumber = scanner.nextLine().trim();
            
            System.out.print("Treatment Name: ");
            String treatmentName = scanner.nextLine().trim();
            
            System.out.print("Description: ");
            String description = scanner.nextLine().trim();
            
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setInt(1, treatmentId);
            pstmt.setString(2, treatmentNumber);
            pstmt.setString(3, treatmentName);
            pstmt.setString(4, description);
            
            int rows = pstmt.executeUpdate();
            System.out.println("Treatment " + i + " inserted successfully (" + rows + " row affected).\n");
            pstmt.close();
        }
    }
    
    private static void executeQueryK(Scanner scanner) throws Exception {
        System.out.println("Enter new regulation details:");
        System.out.print("Regulation ID: ");
        int regulationId = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Identification Number: ");
        String idNumber = scanner.nextLine().trim();
        
        System.out.print("Regulation Name: ");
        String regulationName = scanner.nextLine().trim();
        
        System.out.print("Approval Date (YYYY-MM-DD): ");
        String approvalDate = scanner.nextLine().trim();
        
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        
        String regQuery = xpath.evaluate("/configuration/queries/query[@id='k_regulation']", xmlDoc);
        PreparedStatement pstmt = connection.prepareStatement(regQuery);
        pstmt.setInt(1, regulationId);
        pstmt.setString(2, idNumber);
        pstmt.setString(3, regulationName);
        pstmt.setString(4, approvalDate);
        pstmt.setString(5, description);
        
        int rows = pstmt.executeUpdate();
        System.out.println("Regulation inserted successfully (" + rows + " row affected).");
        pstmt.close();
        
        System.out.print("Enter first treatment ID to link: ");
        int treatment1 = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Enter second treatment ID to link: ");
        int treatment2 = Integer.parseInt(scanner.nextLine().trim());
        
        String linkQuery = xpath.evaluate("/configuration/queries/query[@id='k_reg_treatment']", xmlDoc);
        
        PreparedStatement pstmt1 = connection.prepareStatement(linkQuery);
        pstmt1.setInt(1, regulationId);
        pstmt1.setInt(2, treatment1);
        pstmt1.setInt(3, 1); // sequence order
        pstmt1.executeUpdate();
        pstmt1.close();
        
        PreparedStatement pstmt2 = connection.prepareStatement(linkQuery);
        pstmt2.setInt(1, regulationId);
        pstmt2.setInt(2, treatment2);
        pstmt2.setInt(3, 2); // sequence order
        pstmt2.executeUpdate();
        pstmt2.close();
        
        System.out.println("Treatments linked to regulation successfully.");
    }
    
    private static void executeQueryL(Scanner scanner) throws Exception {
        System.out.print("Enter facility ID: ");
        int facilityId = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Enter first treatment ID: ");
        int treatment1 = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Enter second treatment ID: ");
        int treatment2 = Integer.parseInt(scanner.nextLine().trim());
        
        String query = xpath.evaluate("/configuration/queries/query[@id='l']", xmlDoc);
        
        PreparedStatement pstmt1 = connection.prepareStatement(query);
        pstmt1.setInt(1, facilityId);
        pstmt1.setInt(2, treatment1);
        int rows1 = pstmt1.executeUpdate();
        pstmt1.close();
        
        PreparedStatement pstmt2 = connection.prepareStatement(query);
        pstmt2.setInt(1, facilityId);
        pstmt2.setInt(2, treatment2);
        int rows2 = pstmt2.executeUpdate();
        pstmt2.close();
        
        System.out.println("Facility updated successfully.");
        System.out.println("(" + (rows1 + rows2) + " rows affected)");
    }
    
    private static void executeQueryM(Scanner scanner) throws Exception {
        System.out.print("Enter start date (YYYY-MM-DD): ");
        String startDate = scanner.nextLine().trim();
        
        System.out.print("Enter end date (YYYY-MM-DD): ");
        String endDate = scanner.nextLine().trim();
        
        String query = xpath.evaluate("/configuration/queries/query[@id='m']", xmlDoc);
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setString(1, startDate);
        pstmt.setString(2, endDate);
        ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            double total = rs.getDouble("total_water_treated");
            int count = rs.getInt("treatment_count");
            System.out.println("\nWATER TREATED BETWEEN " + startDate + " AND " + endDate + ":");
            System.out.println("--------------------------------------------------");
            System.out.printf("Total: %.2f gallons\n", total);
            System.out.println("Number of treatments: " + count);
        }
        
        rs.close();
        pstmt.close();
    }
    
    private static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("\nDatabase connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}