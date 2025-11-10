public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║   CYBER HEIST OPERATION: DARKWEB     ║");
        System.out.println("║   Target: Global Bank Database       ║");
        System.out.println("╚═══════════════════════════════════════╝\n");

        HackerThread ghost = new HackerThread("Ghost", "Exploit Hunter");

        System.out.println("🎯 Mission Start: All hackers deploying...\n");

        ghost.start();

        try {
            ghost.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║   MISSION ACCOMPLISHED ✓              ║");
        System.out.println("║   All targets have been breached!     ║");
        System.out.println("╚═══════════════════════════════════════╝");
    }
}