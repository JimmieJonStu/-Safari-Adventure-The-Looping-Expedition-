import java.util.Random;
import java.util.Scanner;

public class SafariAdventure {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int totalPoints = 0;
        int totalDays = 5;
        
        System.out.println("Welcome to Safari Adventure!");
        
        // for Loop 
        for (int day = 1; day <= totalDays; day++) {
            System.out.println("\n-----------------------------------");
            System.out.println("Day " + day + " of " + totalDays);
            
            String area = "";
            
            // do while Loop
            do {
                System.out.print("Where would you like to explore? (Jungle, River, Desert, Mountains): ");
                area = scanner.nextLine().trim();
                
                if (area.equalsIgnoreCase("Jungle") || 
                    area.equalsIgnoreCase("River") || 
                    area.equalsIgnoreCase("Desert") || 
                    area.equalsIgnoreCase("Mountains")) {
                    break;
                } else {
                    System.out.println("Invalid area. Please choose again.");
                }
            } while (true);
            
            System.out.println("You chose: " + area);
            System.out.println("Exploring " + area + "...");
            
            int dayPoints = 0;
            int eventCount = 0;
            boolean escapedDanger = false;
            
            while (eventCount < 6 && !escapedDanger) {
                eventCount++;
                int eventType = random.nextInt(7); // Generates 0, 1, 2, or 3
                
                System.out.print("Event " + eventCount + ": ");
                
                // Continue (Skip)
                if (eventType == 0) {
                    System.out.println("You spotted a bird. (Too small to track. Moving on.)");
                    continue;
                } 
                // Escape
                else if (eventType == 1) {
                    System.out.println("A dangerous Lion appears!");
                    System.out.print("Type 'run' to escape: ");
                    String action = scanner.nextLine().trim();
                    
                    if (action.equalsIgnoreCase("run")) {
                        System.out.println("You escaped safely, ending the day early.");
                        escapedDanger = true;
                        break; // Failsafe
                    } else {
                        System.out.println("You hesitated and had to retreat, ending the day early!");
                        escapedDanger = true;
                        break;
                    }
                } 
                // Positive event: Edible berries
                else if (eventType == 2) {
                    int pointsEarned = 15;
                    System.out.println("You found edible berries! (+" + pointsEarned + " points)");
                    dayPoints += pointsEarned;
                } 
                // Positive event: Rare artifact
                else if (eventType == 3) {
                    int pointsEarned = 30;
                    System.out.println("You discovered ancient safari relics! (+" + pointsEarned + " points)");
                    dayPoints += pointsEarned;
                }
                // Positive event: Moringa tree (most nutrient dense plant in the world)
                else if (eventType == 4) {
                    int pointsEarned = 55;
                    System.out.println("You found a moringa tree! (+" + pointsEarned + " points)");
                    dayPoints += pointsEarned;
                }
                // Negatve event: Poisonous berries
                else if (eventType == 5) {
                    int pointsEarned = -10;
                    System.out.println("You discovered poisonous berries... (-" + pointsEarned + " points)");
                    dayPoints += pointsEarned;
                }
                // Negatve event: Cursed artifact
                else {
                    int pointsEarned = -20;
                    System.out.println("You discovered a cursed artifact... (-" + pointsEarned + " points)");
                    dayPoints += pointsEarned;
                }
            }
            
            totalPoints += dayPoints;
            System.out.println("Day Summary: " + dayPoints + " points earned today.");
        }
        
        // Summary
        System.out.println("\n-----------------------");
        System.out.println("Safari Complete!");
        System.out.println("You collected " + totalPoints + " points!");
        
        if (totalPoints >= 100) {
            System.out.println("You survived and completed the adventure!");
        } else {
            System.out.println("You survived, but didn't collect enough points (need 100). Try again!");
        }
        
        scanner.close();
    }
}
                                   