public class Main {
    public static String weekDay(int day) {
        String result = "";

        switch (day){
            case 0:
                result = "dilluns";
                break;
            case 1:
                result = "dimartts";
                break;
            case 2:
                result = "dimecres";
                break;
            case 3:
                result = "dijous";
            case 4:
                result = "divendres";
            case 5:
                result = "dissabte";
                break;
            case 6:
                result = "diumenge";
                break;
            default:
                result = "aquest dia no existeix";

        }

        return result;
    }
}