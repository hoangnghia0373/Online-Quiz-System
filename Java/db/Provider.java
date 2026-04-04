// package oes.db;

// import java.sql.Connection;
// import java.sql.DriverManager;

// public class Provider {
//     public static Connection getOracleConnection() {
//         Connection con = null;
//         try {
//             Class.forName("com.mysql.cj.jdbc.Driver");

//             con = DriverManager.getConnection(
//                     "jdbc:mysql://localhost:3306/quiz?useUnicode=true&characterEncoding=UTF-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
//                     "root",
//                     "root"
//             );
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//         return con;
//     }
// }
