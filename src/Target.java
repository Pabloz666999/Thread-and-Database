public class Target {
    private int id;
    private String bankName;
    private String location;
    private String securityLevel;
    private double funds;
    
    public Target(int id, String bankName, String location, String securityLevel, double funds) {
        this.id = id;
        this.bankName = bankName;
        this.location = location;
        this.securityLevel = securityLevel;
        this.funds = funds;
    }

    public int getId() { return id; }
    public String getBankName() { return bankName; }
    public String getLocation() { return location; }
    public String getSecurityLevel() { return securityLevel; }
    public double getFunds() { return funds; }

    @Override
    public String toString() {
        return String.format("🏦 %s | 📍 %s | 🔒 Security: %s | 💰 $%.2fM", 
                             bankName, location, securityLevel, funds);
    }
    
    public String getSecurityEmoji() {
        switch(securityLevel.toLowerCase()) {
            case "low": return "🟢";
            case "medium": return "🟡";
            case "high": return "🔴";
            case "maximum": return "🔥";
            default: return "❓";
        }
    }
}