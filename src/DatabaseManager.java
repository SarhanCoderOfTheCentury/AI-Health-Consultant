import java.sql.*;

public class DatabaseManager {
    //Basic setup for database connectivity
    private static final String URL = "jdbc:mysql://localhost:3306/aiconsultancy";
    private static final String USER = "root";
    private static final String PASSWORD = "Sarhandsu2028"; // 🔒 your MySQL password

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    //01. Register patient method
    public static void registerPatient(String name, int age) throws SQLException {
        try (Connection con = connect()) {
            String query = "INSERT INTO Patients(name, age) VALUES (?,?)";
            //=>Storing query + returning generated keys(unique id)
            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                 int generatedID=rs.getInt(1);
                System.out.println("Patient registered with ID: " + generatedID);

            }

        }
    }
    //02. Add consultation method
    public static void addConsultation(int id, String symptoms, String advice) throws SQLException{
        try(Connection con= connect()){
            String query = "INSERT INTO consultations(patient_id, symptoms, advice) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            //=>SETTING the values of Placeholders(?)
            ps.setInt(1, id);
            ps.setString(2, symptoms);
            ps.setString(3, advice);
            //=>RUNNING THE QUERY
            int rowsAffected=ps.executeUpdate();

            if(rowsAffected > 0){
                System.out.println("Consultations inserted successfully");
                System.out.println("Rows affected: " + rowsAffected);
            }
        }
        catch (Exception e) {

            System.out.println("AN error occurred");
            e.printStackTrace();
        }
    }
    //03. A method to check if a patient exists
    public static boolean patientExists(int id) throws SQLException{
        try(Connection con=connect()){
            String query = "SELECT * FROM patients WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }

    }
    //04. View Patient Information Method
    public static void viewPatient(int id) throws SQLException {
        try (Connection con = connect()) {
            //=> Selects all the data for the mentioned ID, and stores in Result set
            String query = "SELECT * FROM patients WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            //=>Printing general details of the client
            //=>Iterating over all the client data for the given ID
            if (rs.next()) {
                System.out.println("------------------------------------------------");
                System.out.println("Patient Information");
                System.out.println("Patient ID: " + id);
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("-----------------------------------------------");

                //=>Printing all the consultations taken by client
                String query2 = "SELECT symptoms, advice FROM consultations WHERE patient_id=?";
                PreparedStatement cs = con.prepareStatement(query2);
                cs.setInt(1, id);
                ResultSet consultations = cs.executeQuery();

                while (consultations.next()) {
                    System.out.println("Consultation Record:");
                    System.out.println(consultations.getString("advice"));
                    System.out.println("-------------------------------------------");
                }
            }
            else{
                System.out.println("Patient not found!!");
            }
        }
    }
}

