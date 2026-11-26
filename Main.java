class SevenWonders {
    public void displayInfo() {
        System.out.println("One of the New Seven Wonders of the World.");
    }
}

class GreatWallOfChina extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Great Wall of China - Location: Northern China");
    }
}

class Petra extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Petra - Location: Ma'an Governorate, Jordan");
    }
}

class ChristTheRedeemer extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Christ the Redeemer - Location: Rio de Janeiro, Brazil");
    }
}

class MachuPicchu extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Machu Picchu - Location: Cusco Region, Peru");
    }
}

class ChichenItza extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Chichen Itza - Location: Yucatan, Mexico");
    }
}

class Colosseum extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Colosseum - Location: Rome, Italy");
    }
}

class TajMahal extends SevenWonders {
    @Override
    public void displayInfo() {
        System.out.println("Taj Mahal - Location: Agra, Uttar Pradesh, India");
    }
}

public class Main {
    public static void main(String[] args) {
        SevenWonders[] wonders = {
            new GreatWallOfChina(),
            new Petra(),
            new ChristTheRedeemer(),
            new MachuPicchu(),
            new ChichenItza(),
            new Colosseum(),
            new TajMahal()
        };

        for (SevenWonders wonder : wonders) {
            wonder.displayInfo();
        }
    }
}
