package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Employee;

public class EmployeeDao {
	/*
	 * This class handles all the database operations related to the employee table
	 */
	
	public String addEmployee(Employee employee) {

		/*
		 * All the values of the add employee form are encapsulated in the employee object.
		 * These can be accessed by getter methods (see Employee class in model package).
		 * e.g. firstName can be accessed by employee.getFirstName() method.
		 * The sample code returns "success" by default.
		 * You need to handle the database insertion of the employee details and return "success" or "failure" based on result of the database insertion.
		 */
		
		Connection conn = null;
		PreparedStatement psMaxId = null;
		PreparedStatement psPerson = null;
		PreparedStatement psEmployee = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();
			conn.setAutoCommit(false); // Start transaction

			// Get the next available Person.Id
			String sqlMaxId = "SELECT COALESCE(MAX(Id), 0) + 1 AS NextId FROM Person";
			psMaxId = conn.prepareStatement(sqlMaxId);
			rs = psMaxId.executeQuery();
			int personId = 1;
			if (rs.next()) {
				personId = rs.getInt("NextId");
			}
			rs.close();

			// Insert into Person table
			String sqlPerson = "INSERT INTO Person (Id, FirstName, LastName, Address, City, State, ZipCode) " +
					"VALUES (?, ?, ?, ?, ?, ?, ?)";
			psPerson = conn.prepareStatement(sqlPerson);
			psPerson.setInt(1, personId);
			psPerson.setString(2, employee.getFirstName());
			psPerson.setString(3, employee.getLastName());
			psPerson.setString(4, employee.getAddress());
			psPerson.setString(5, employee.getCity());
			psPerson.setString(6, employee.getState());
			psPerson.setInt(7, employee.getZipCode());
			psPerson.executeUpdate();

			// Insert into Employee table
			String sqlEmployee = "INSERT INTO Employee (Id, SSN, Email, IsManager, StartDate, HourlyRate) " +
					"VALUES (?, ?, ?, ?, ?, ?)";
			psEmployee = conn.prepareStatement(sqlEmployee);
			psEmployee.setInt(1, personId);
			psEmployee.setInt(2, Integer.parseInt(employee.getSSN()));
			psEmployee.setString(3, employee.getEmail());
			psEmployee.setBoolean(4, employee.getIsManager());
			psEmployee.setString(5, employee.getStartDate());
			psEmployee.setFloat(6, employee.getHourlyRate());
			psEmployee.executeUpdate();

			conn.commit(); // Commit transaction
			return "success";

		} catch (Exception e) {
			if (conn != null) {
				try {
					conn.rollback(); // Rollback on error
				} catch (SQLException se) {
					se.printStackTrace();
				}
			}
			e.printStackTrace();
			return "failure";
		} finally {
			try {
				if (rs != null) rs.close();
				if (psMaxId != null) psMaxId.close();
				if (psPerson != null) psPerson.close();
				if (psEmployee != null) psEmployee.close();
				if (conn != null) {
					conn.setAutoCommit(true);
					conn.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public String editEmployee(Employee employee) {
		/*
		 * All the values of the edit employee form are encapsulated in the employee object.
		 * These can be accessed by getter methods (see Employee class in model package).
		 * e.g. firstName can be accessed by employee.getFirstName() method.
		 * The sample code returns "success" by default.
		 * You need to handle the database update and return "success" or "failure" based on result of the database update.
		 */
		
		Connection conn = null;
		PreparedStatement psGetOldEmail = null;
		PreparedStatement psPerson = null;
		PreparedStatement psEmployee = null;
		PreparedStatement psLogin = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();
			conn.setAutoCommit(false); // Start transaction

			int ssn = Integer.parseInt(employee.getSSN());

			// Get the person ID and old email
			String sqlGetPersonId = "SELECT e.Id, e.Email FROM Employee e WHERE e.SSN = ?";
			psGetOldEmail = conn.prepareStatement(sqlGetPersonId);
			psGetOldEmail.setInt(1, ssn);
			rs = psGetOldEmail.executeQuery();

			int personId = 0;
			String oldEmail = null;
			if (rs.next()) {
				personId = rs.getInt("Id");
				oldEmail = rs.getString("Email");
			}
			rs.close();
			psGetOldEmail.close();

			// Update Person table
			String sqlPerson = "UPDATE Person SET FirstName = ?, LastName = ?, Address = ?, " +
					"City = ?, State = ?, ZipCode = ? WHERE Id = ?";
			psPerson = conn.prepareStatement(sqlPerson);
			psPerson.setString(1, employee.getFirstName());
			psPerson.setString(2, employee.getLastName());
			psPerson.setString(3, employee.getAddress());
			psPerson.setString(4, employee.getCity());
			psPerson.setString(5, employee.getState());
			psPerson.setInt(6, employee.getZipCode());
			psPerson.setInt(7, personId);
			psPerson.executeUpdate();

			// Update Employee table including Email
			String sqlEmployee = "UPDATE Employee SET Email = ?, IsManager = ?, StartDate = ?, HourlyRate = ? WHERE SSN = ?";
			psEmployee = conn.prepareStatement(sqlEmployee);
			psEmployee.setString(1, employee.getEmail());
			psEmployee.setBoolean(2, employee.getIsManager());
			psEmployee.setString(3, employee.getStartDate());
			psEmployee.setFloat(4, employee.getHourlyRate());
			psEmployee.setInt(5, ssn);
			psEmployee.executeUpdate();

			// Update Login table if email changed and employee has login
			if (oldEmail != null && employee.getEmail() != null && !oldEmail.equals(employee.getEmail())) {
				String sqlLogin = "UPDATE Login SET Username = ? WHERE Username = ?";
				psLogin = conn.prepareStatement(sqlLogin);
				psLogin.setString(1, employee.getEmail());
				psLogin.setString(2, oldEmail);
				psLogin.executeUpdate();
			}

			conn.commit(); // Commit transaction
			return "success";

		} catch (Exception e) {
			if (conn != null) {
				try {
					conn.rollback(); // Rollback on error
				} catch (SQLException se) {
					se.printStackTrace();
				}
			}
			e.printStackTrace();
			return "failure";
		} finally {
			try {
				if (rs != null) rs.close();
				if (psGetOldEmail != null) psGetOldEmail.close();
				if (psPerson != null) psPerson.close();
				if (psEmployee != null) psEmployee.close();
				if (psLogin != null) psLogin.close();
				if (conn != null) {
					conn.setAutoCommit(true);
					conn.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public String deleteEmployee(String SSN) {
		/*
		 * SSN, which is the Employee's SSN which has to be deleted, is given as method parameter
		 * The sample code returns "success" by default.
		 * You need to handle the database deletion and return "success" or "failure" based on result of the database deletion.
		 */
		
		Connection conn = null;
		PreparedStatement psGetEmail = null;
		PreparedStatement psLogin = null;
		PreparedStatement psEmployee = null;
		PreparedStatement psPerson = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();
			conn.setAutoCommit(false); // Start transaction

			int ssn = Integer.parseInt(SSN);

			// Get the employee's person ID and email
			String sqlGetPersonId = "SELECT e.Id, e.Email FROM Employee e WHERE e.SSN = ?";
			psGetEmail = conn.prepareStatement(sqlGetPersonId);
			psGetEmail.setInt(1, ssn);
			rs = psGetEmail.executeQuery();

			int personId = 0;
			String email = null;
			if (rs.next()) {
				personId = rs.getInt("Id");
				email = rs.getString("Email");
			}
			rs.close();
			psGetEmail.close();

			// Delete from Login table if employee has login
			if (email != null && !email.isEmpty()) {
				String sqlLogin = "DELETE FROM Login WHERE Username = ?";
				psLogin = conn.prepareStatement(sqlLogin);
				psLogin.setString(1, email);
				psLogin.executeUpdate();
			}

			// Delete from Employee table first (due to foreign key constraints)
			String sqlEmployee = "DELETE FROM Employee WHERE SSN = ?";
			psEmployee = conn.prepareStatement(sqlEmployee);
			psEmployee.setInt(1, ssn);
			psEmployee.executeUpdate();

			// Delete from Person table
			String sqlPerson = "DELETE FROM Person WHERE Id = ?";
			psPerson = conn.prepareStatement(sqlPerson);
			psPerson.setInt(1, personId);
			psPerson.executeUpdate();

			conn.commit(); // Commit transaction
			return "success";

		} catch (Exception e) {
			if (conn != null) {
				try {
					conn.rollback(); // Rollback on error
				} catch (SQLException se) {
					se.printStackTrace();
				}
			}
			e.printStackTrace();
			return "failure";
		} finally {
			try {
				if (rs != null) rs.close();
				if (psGetEmail != null) psGetEmail.close();
				if (psLogin != null) psLogin.close();
				if (psEmployee != null) psEmployee.close();
				if (psPerson != null) psPerson.close();
				if (conn != null) {
					conn.setAutoCommit(true);
					conn.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	
	public List<Employee> getEmployees() {

		/*
		 * The students code to fetch data from the database will be written here
		 * Query to return details about all the employees must be implemented
		 * Each record is required to be encapsulated as a "Employee" class object and added to the "employees" List
		 */

		List<Employee> employees = new ArrayList<Employee>();
		
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			String sql = "SELECT e.SSN, e.Email, e.IsManager, e.StartDate, e.HourlyRate, " +
					"p.FirstName, p.LastName, p.Address, p.City, p.State, p.ZipCode " +
					"FROM Employee e " +
					"JOIN Person p ON e.Id = p.Id " +
					"ORDER BY e.SSN";

			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				Employee employee = new Employee();
				employee.setSSN(String.valueOf(rs.getInt("SSN")));
				employee.setEmail(rs.getString("Email"));
				employee.setIsManager(rs.getBoolean("IsManager"));
				employee.setStartDate(rs.getString("StartDate"));
				employee.setHourlyRate(rs.getFloat("HourlyRate"));
				employee.setFirstName(rs.getString("FirstName"));
				employee.setLastName(rs.getString("LastName"));
				employee.setAddress(rs.getString("Address"));
				employee.setCity(rs.getString("City"));
				employee.setState(rs.getString("State"));
				employee.setZipCode(rs.getInt("ZipCode"));

				employees.add(employee);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null) rs.close();
				if (ps != null) ps.close();
				if (conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return employees;
	}

	public Employee getEmployee(String SSN) {

		/*
		 * The students code to fetch data from the database based on "SSN" will be written here
		 * SSN, which is the Employee's SSN who's details have to be fetched, is given as method parameter
		 * The record is required to be encapsulated as a "Employee" class object
		 */

		Employee employee = new Employee();
		
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			String sql = "SELECT e.SSN, e.Email, e.IsManager, e.StartDate, e.HourlyRate, " +
					"p.FirstName, p.LastName, p.Address, p.City, p.State, p.ZipCode " +
					"FROM Employee e " +
					"JOIN Person p ON e.Id = p.Id " +
					"WHERE e.SSN = ?";

			ps = conn.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(SSN));
			rs = ps.executeQuery();

			if (rs.next()) {
				employee.setSSN(String.valueOf(rs.getInt("SSN")));
				employee.setEmail(rs.getString("Email"));
				employee.setIsManager(rs.getBoolean("IsManager"));
				employee.setStartDate(rs.getString("StartDate"));
				employee.setHourlyRate(rs.getFloat("HourlyRate"));
				employee.setFirstName(rs.getString("FirstName"));
				employee.setLastName(rs.getString("LastName"));
				employee.setAddress(rs.getString("Address"));
				employee.setCity(rs.getString("City"));
				employee.setState(rs.getString("State"));
				employee.setZipCode(rs.getInt("ZipCode"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null) rs.close();
				if (ps != null) ps.close();
				if (conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return employee;
	}
	
	public Employee getHighestRevenueEmployee() {
		
		/*
		 * The students code to fetch employee data who generated the highest revenue will be written here
		 * The record is required to be encapsulated as a "Employee" class object
		 */
		
		Employee employee = new Employee();
		
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			String sql = "SELECT e.SSN, SUM(r.TotalFare) AS TotalRevenue " +
					"FROM Employee e " +
					"JOIN Reservation r ON e.SSN = r.RepSSN " +
					"GROUP BY e.SSN " +
					"ORDER BY TotalRevenue DESC " +
					"LIMIT 1";

			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			if (rs.next()) {
				employee.setSSN(String.valueOf(rs.getInt("SSN")));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null) rs.close();
				if (ps != null) ps.close();
				if (conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return employee;
	}

    public String getEmployeeID(String username) {
        /*
         * The students code to fetch data from the database based on "username"(email) will be written here
         * username, which is the Employee's email address who's Employee ID has to be fetched, is given as method parameter
         * The Employee ID(SSN) is required to be returned as a String
         */

        if (username == null) {
            return null;
        }

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Check if this username exists in Login table and get the role
            String sqlCheckLogin = "SELECT Role FROM Login WHERE Username = ?";
            ps = conn.prepareStatement(sqlCheckLogin);
            ps.setString(1, username);
            rs = ps.executeQuery();

            if (!rs.next()) {
                // Username not found in Login table
                return null;
            }

            String role = rs.getString("Role");

            // If role is customer, this is not an employee
            if ("customer".equals(role)) {
                return null;
            }

            rs.close();
            ps.close();

            // Get the SSN for the employee with this email
            String sql =
                    "SELECT e.SSN " +
                            "FROM Employee e " +
                            "JOIN Person p ON e.SSN = p.SSN " +
                            "WHERE p.Email = ?";

            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();

            if (rs.next()) {
                return String.valueOf(rs.getInt("SSN"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return null;
    }

}
