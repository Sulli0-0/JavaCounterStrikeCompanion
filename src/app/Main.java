package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class Main {
    public static void openImage(String img) {
        try {
            File imgFile = new File(img);
            Desktop desktop = Desktop.getDesktop();
            desktop.open(imgFile);
        } catch (IOException e) {
            System.out.println("Could not open image: " + img);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Map> maps = new ArrayList<>();

        maps.add(new Map("Dust 2", List.of(
            new Utility(
                "Car Molotov",
                "Burns A Car to force defenders out before Ts cross from Long. Jump Throw.",
                "A",
                "images/dust2/aSite/carMollyAim.webp",
                "images/dust2/aSite/carMollyPosition.webp"),
            new Utility(
                "CT Cross Smoke", 
                "Blocks the view from CT Spawn so Ts can cross from Long to A.", 
                "A",
                "images/dust2/aSite/ctDustAim.webp", 
                "images/dust2/aSite/ctDustPosition.webp"),
            new Utility(
                "Long Smoke",
                "Blocks a sightline at Long so Ts can take control of the A approach. Jump throw.",
                "A",
                "images/dust2/aSite/longAim.webp",
                "images/dust2/aSite/longPosition.webp"),
            new Utility(
                "Long Flash", 
                "Blinds defenders looking down Long so Ts can take space toward A.", 
                "A",
                "images/dust2/aSite/longFlashAim.webp", 
                "images/dust2/aSite/longFlashPosition.webp"),
            new Utility(
                "Short Smoke", 
                "Blocks a sightline on Short so Ts can move up Catwalk toward A.", 
                "A",
                "images/dust2/aSite/shortSmokeAim.webp", 
                "images/dust2/aSite/shortSmokePosition.webp"),
            new Utility(
                "B Flash", 
                "Blinds defenders on B so Ts can swing out of Upper Tunnels.", 
                "B",
                "images/dust2/bSite/bFlashAim.webp", 
                "images/dust2/bSite/bFlashPosition.webp"),
            new Utility(
                "B Platform Smoke", 
                "Blocks vision from Back Platform so Ts can enter B from Tunnels.", 
                "B",
                "images/dust2/bSite/bPlatAim.webp", 
                "images/dust2/bSite/bPlatPosition.webp"),
            new Utility(
                "B Car Smoke", 
                "Blocks vision from B Car so Ts can enter without being seen from that corner.", 
                "B",
                "images/dust2/bSite/carSmokeAim.webp", 
                "images/dust2/bSite/carSmokePosition.webp"),
            new Utility(
                "B Doors Smoke", 
                "Blocks the view through B Doors so Ts can take the site with cover from Mid.", 
                "B",
                "images/dust2/bSite/doorsAim.webp", 
                "images/dust2/bSite/doorsPosition.webp"),
            new Utility(
                "B Window Smoke", 
                "Blocks the view through B Window so Ts can take the site with cover from Mid.", 
                "B",
                "images/dust2/bSite/windowAim.webp", 
                "images/dust2/bSite/windowPosition.webp")
        )));
        
        maps.add(new Map("Cache", List.of(
            new Utility(
                "A Site Default Smoke", 
                "Smokes Default to help Ts move into A and plant.", 
                "A",
                "images/cache/aSite/aDefaultAim.webp", 
                "images/cache/aSite/aDefaultPosition.webp"),
            new Utility(
                "Deep NBK Smoke From T", 
                "Blocks vision from deep NBK so Ts can enter A with one fewer angle to clear.", 
                "A",
                "images/cache/aSite/deepNBKAim.webp", 
                "images/cache/aSite/deepNBKPosition.webp"),
            new Utility(
                "Highway Smoke", 
                "Blocks the view from Highway so Ts can enter A without being seen from Mid. Jump Throw.", 
                "A",
                "images/cache/aSite/highwayAim.webp", 
                "images/cache/aSite/highwayPosition.webp"),
            new Utility(
                "Quad Smoke", 
                "Blocks vision from Quad so Ts can cross onto A. Jump Throw.", 
                "A",
                "images/cache/aSite/quadAim.webp", 
                "images/cache/aSite/quadPosition.webp"),
            new Utility(
                "Truck Smoke", 
                "Blocks the Truck angle so Ts can move onto A with cover.", 
                "A",
                "images/cache/aSite/truckAim.webp", 
                "images/cache/aSite/truckPosition.webp"),
            new Utility(
                "CT Smoke", 
                "Blocks the CT approach so Ts can enter B without being seen from CT. Jump throw.", 
                "B",
                "images/cache/bSite/ctCacheAim.webp", 
                "images/cache/bSite/ctCachePosition.webp"),
            new Utility(
                "B Default Molotov", 
                "Burns Default to force defenders out of cover before Ts plant on B. Step forward and jump throw.", 
                "B",
                "images/cache/bSite/defMollyAim.webp", 
                "images/cache/bSite/defMollyPostion.webp"),
            new Utility(
                "Heaven Smoke", 
                "Blocks the view from Heaven so Ts can cross onto B. Crouch jump throw.", 
                "B",
                "images/cache/bSite/heavenAim.webp", 
                "images/cache/bSite/heavenPostion.webp"),
            new Utility(
                "Headshot Smoke", 
                "Blocks the Headshot angle so Ts can enter B with one fewer position to clear. Jump throw.", 
                "B",
                "images/cache/bSite/hsAim.webp", 
                "images/cache/bSite/hsPosition.webp"),
            new Utility(
                "B Site Left Molotov", 
                "Burns the left side of B to force defenders out of cover as Ts enter. Jump throw.", 
                "B",
                "images/cache/bSite/leftMollyAim.webp", 
                "images/cache/bSite/leftMollyPosition.webp")
        )));

        maps.add(new Map("Mirage", List.of(
            new Utility(
                "Deep Connector Smoke", 
                "Blocks vision from deep Connector so Ts can cross onto A. Jump throw.", 
                "A",
                "images/mirage/aSite/connectorAim.webp", 
                "images/mirage/aSite/connectorPosition.webp"),
            new Utility(
                "CT Smoke", 
                "Blocks the view from Ticket and CT Spawn so Ts can cross onto A. Jump throw.", 
                "A",
                "images/mirage/aSite/ctMirageAim.webp", 
                "images/mirage/aSite/ctMiragePosition.webp"),
            new Utility(
                "Jungle Smoke", 
                "Blocks the Jungle sightline so Ts can enter A from Ramp.", 
                "A",
                "images/mirage/aSite/jungleAim.webp", 
                "images/mirage/aSite/junglePosition.webp"),
            new Utility(
                "T Flash over Ramp", 
                "Blinds defenders watching A Ramp so Ts can swing onto the site.", 
                "A",
                "images/mirage/aSite/rampFlashAim.webp", 
                "images/mirage/aSite/rampFlashPosition.webp"),
            new Utility(
                "Stairs Smoke", 
                "Blocks vision from Stairs so Ts can enter A from Ramp or Palace. Jump throw.", 
                "A",
                "images/mirage/aSite/stairsAim.webp", 
                "images/mirage/aSite/stairsPosition.webp"),
            new Utility(
                "Arches Smoke Left", 
                "Blocks the left Catwalk arch so Ts can enter B with one fewer angle to clear. Jump throw.", 
                "B",
                "images/mirage/bSite/archesLeftAim.webp", 
                "images/mirage/bSite/archesLeftPosition.webp"),
            new Utility(
                "Arches Smoke Right", 
                "Blocks the right Catwalk arch so Ts can enter B with one fewer angle to clear.", 
                "B",
                "images/mirage/bSite/archesRightAim.webp", 
                "images/mirage/bSite/archesRightPosition.webp"),
            new Utility(
                "B Pop Flash from Apartments", 
                "Blinds defenders watching Apartments so Ts can swing onto B.", 
                "B",
                "images/mirage/bSite/bPopAim.webp", 
                "images/mirage/bSite/bPopPosition.webp"),
            new Utility(
                "Kitchen Main Smoke", 
                "Blocks the Market Door sightline so Ts can take B with cover. Jump throw.", 
                "B",
                "images/mirage/bSite/kitchenAim.webp", 
                "images/mirage/bSite/kitchenPosition.webp"),
            new Utility(
                "Kitchen Window Smoke", 
                "Blocks the Market Window sightline so Ts can cross onto B. Jump throw.", 
                "B",
                "images/mirage/bSite/kitchWinAim.webp", 
                "images/mirage/bSite/kitchWinPosition.webp")
        )));

        maps.add(new Map("Inferno", List.of(
            new Utility(
                "A Pop Flash from Apartments", 
                "Blinds defenders watching Apartments so Ts can swing onto A.", 
                "A",
                "images/inferno/aSite/apsPopAim.webp", 
                "images/inferno/aSite/apsPopPosition.webp"),
            new Utility(
                "Close Long Smoke", 
                "Blocks the close Long angle so Ts can push Short toward A. Step forward and jump throw.", 
                "A",
                "images/inferno/aSite/closeLongAim.webp", 
                "images/inferno/aSite/closeLongPosition.webp"),
            new Utility(
                "Moto Smoke", 
                "Blocks vision from Moto so Ts can cross onto A with cover from Arch.", 
                "A",
                "images/inferno/aSite/motoAim.webp", 
                "images/inferno/aSite/motoPosition.webp"),
            new Utility(
                "Pit Molotov", 
                "Burns Pit to force defenders out as Ts enter A. Step forward and jump throw.", 
                "A",
                "images/inferno/aSite/pitMollyAim.webp", 
                "images/inferno/aSite/pitMollyPosition.webp"),
            new Utility(
                "Under Balcony Molotov", 
                "Burns Under Balcony to flush out defenders hiding below Apartments. Jump throw.", 
                "A",
                "images/inferno/aSite/underMollyAim.webp", 
                "images/inferno/aSite/underMollyPosition.webp"),
            new Utility(
                "Banana Pop Flash",
                "Set up at the B-site fountain. Jump throw.",
                "B",
                "images/inferno/bSite/bananaPopAim.webp",
                "images/inferno/bSite/bananaPopPosition.webp"),
            new Utility(
                "Coffins Smoke",
                "Blocks the Coffins angle so Ts can cross onto B. Step forward and jump throw.",
                "B",
                "images/inferno/bSite/coffinAim.webp",
                "images/inferno/bSite/coffinPosition.webp"),
            new Utility(
                "CT Smoke", 
                "Blocks the CT Spawn sightline so Ts can enter B from Banana.", 
                "B",
                "images/inferno/bSite/ctInfernoAim.webp", 
                "images/inferno/bSite/ctInfernoPosition.webp"),
            new Utility(
                "Dark Molotov", 
                "Burns Dark to force defenders out of the back corner of B. Jump throw.", 
                "B",
                "images/inferno/bSite/darkAim.webp", 
                "images/inferno/bSite/darkPosition.webp"),
            new Utility(
                "First Box Molotov", 
                "Burns First Box to flush out defenders near the B entrance.", 
                "B",
                "images/inferno/bSite/firstBoxMollyAim.webp", 
                "images/inferno/bSite/firstBoxMollyPosition.webp")
        )));

while (true) {
            System.out.println("\nCounter-Strike Companion");
            System.out.println("0. EXIT");
            System.out.println("1. Mirage");
            System.out.println("2. Dust II");
            System.out.println("3. Cache");
            System.out.println("4. Inferno");
            System.out.print("Make Choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    scanner.close();
                    return;
                case "1":
                    selectSite(scanner, maps.get(2)); 
                    break;
                case "2":
                    selectSite(scanner, maps.get(0)); 
                    break;
                case "3":
                    selectSite(scanner, maps.get(1)); 
                    break;
                case "4":
                    selectSite(scanner, maps.get(3)); 
                    break;
                default:
                    System.out.println("Invalid Selection");
            }
        }
    }

    public static void selectSite(Scanner scanner, Map map){
        while (true){
            System.out.println("\n" + map.getName()); 
            System.out.println("0. Back");
            System.out.println("1. A Site");
            System.out.println("2. B Site");
            System.out.print("Make Choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    selectUtil(scanner, map, "A"); 
                    break;
                case "2":
                    selectUtil(scanner, map, "B"); 
                    break;
                default:
                    System.out.println("Invalid Selection");
            }
        }
    }

    public static void selectUtil(Scanner scanner, Map map, String site){

        List<Utility> utilities = new ArrayList<>();

        for (Utility util : map.getUtilities()){
            if (util.getSite().equals(site)){
                utilities.add(util);
            }
        }

        while (true){
            System.out.println("\n" + map.getName() + " - " + site + " Site");
            System.out.println("0. Back");

            for (int i = 0; i < utilities.size(); i++){
                System.out.println((i + 1) + ". " + utilities.get(i).getName());
            }

            System.out.print("Make Choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":

                    int index = Integer.parseInt(choice) - 1;

                    if (index < utilities.size()){
                        Utility util = utilities.get(index);
                        System.out.println("\n" + util.getName());
                        System.out.println(util.getDescription());
                        openImage(util.getAim());
                        openImage(util.getPosition());
                    }
                    else {
                        System.out.println("Invalid Selection");
                    }
                    break;

                default:
                    System.out.println("Invalid Selection");
            }
        }
    }
}