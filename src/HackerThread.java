import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

public class HackerThread extends Thread {
    private String codeName;
    private String specialization;
    private Random random;
    private DateTimeFormatter formatter;
    
    public HackerThread(String codeName, String specialization) {
        this.codeName = codeName;
        this.specialization = specialization;
        this.random = new Random();
        this.formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    }
    
    @Override
    public void run() {
        TargetDAO dao = new TargetDAO();
        List<Target> targets = dao.getAllTargets();
        
        logAction("🚀 Initiating attack sequence...");
        logAction("💼 Specialization: " + specialization);
        
        try {
            Thread.sleep(500); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        for (Target target : targets) {
            try {
                attackTarget(target);
                Thread.sleep(random.nextInt(1000) + 500); 
            } catch (InterruptedException e) {
                logAction("⚠️ Operation interrupted!");
                break;
            }
        }
        
        logAction("✅ Mission complete. Exfiltrating data...");
    }
    
    private void attackTarget(Target target) {
        String timestamp = LocalDateTime.now().format(formatter);
        
        System.out.printf("[%s] 🔍 %s | Scanning: %s%n", 
                         timestamp, codeName, target.getBankName());
        
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String attackResult = getAttackMessage(target.getSecurityLevel());
        timestamp = LocalDateTime.now().format(formatter);
        System.out.printf("[%s] ⚔️  %s | %s %s%n", 
                         timestamp, codeName, attackResult, target);
        
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        timestamp = LocalDateTime.now().format(formatter);
        System.out.printf("[%s] 💾 %s | Extracting data from %s... %s SUCCESS%n", 
                         timestamp, codeName, target.getBankName(), 
                         target.getSecurityEmoji());
    }
    
    private String getAttackMessage(String securityLevel) {
        switch(securityLevel.toLowerCase()) {
            case "low":
                return "Bypassing firewall...";
            case "medium":
                return "Cracking encryption...";
            case "high":
                return "Exploiting vulnerability...";
            case "maximum":
                return "Deploying zero-day exploit...";
            default:
                return "Analyzing system...";
        }
    }
    
    private void logAction(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.printf("[%s] 👤 %s | %s%n", timestamp, codeName, message);
    }
}