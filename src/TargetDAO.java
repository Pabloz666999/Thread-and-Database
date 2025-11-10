import java.sql.*;
import java.util.*;

public class TargetDAO {
    
    public List<Target> getAllTargets() {
        List<Target> targets = new ArrayList<>();
        String sql = "SELECT * FROM bank_targets ORDER BY funds DESC";
        
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Target target = new Target(
                    rs.getInt("id"),
                    rs.getString("bank_name"),
                    rs.getString("location"),
                    rs.getString("security_level"),
                    rs.getDouble("funds")
                );
                targets.add(target);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Database Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        return targets;
    }
    
    public List<Target> getTargetsBySecurityLevel(String level) {
        List<Target> targets = new ArrayList<>();
        String sql = "SELECT * FROM bank_targets WHERE security_level = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, level);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Target target = new Target(
                    rs.getInt("id"),
                    rs.getString("bank_name"),
                    rs.getString("location"),
                    rs.getString("security_level"),
                    rs.getDouble("funds")
                );
                targets.add(target);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Database Error: " + e.getMessage());
        }
        
        return targets;
    }
    
    public boolean markAsBreached(int targetId) {
        String sql = "UPDATE bank_targets SET status = 'BREACHED' WHERE id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, targetId);
            int affected = pstmt.executeUpdate();
            return affected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Failed to update target status: " + e.getMessage());
            return false;
        }
    }
}