package classesObjectes.PairProgramming_Herencia;

import classesObjectes.PairProgramming_Herencia.Personatges.Arquer;
import classesObjectes.PairProgramming_Herencia.Personatges.Guerrer;
import classesObjectes.PairProgramming_Herencia.Personatges.Mag;
import classesObjectes.PairProgramming_Herencia.Personatges.Personatge;

public class MainArena {
    void main() throws InterruptedException {
        // Armes
        Arma dragonSlayer = new Arma("Dragon Slayer", 50, TipusDany.FISIC);
        Arma manoBrand = new Arma("Mano de Brand", 55, TipusDany.FOC);
        Arma cetroFreljord = new Arma("Cetro de Freljord", 45, TipusDany.GEL);
        Arma arcoGaladhrim = new Arma("Arco de los Galadhrim", 40, TipusDany.VERI);

        // Armadures
        Armadura berserker = new Armadura("Armadura Berserker", 35);
        Armadura chandalf = new Armadura("Chandalf", 15);
        Armadura cotaMontaraz = new Armadura("Cota del Montaraz", 25);

        // Equip Blau
        Guerrer guts = new Guerrer("Guts", 200);
        Mag griffith = new Mag("Griffith", 350);
        Arquer chino = new Arquer("Chino", 300);

        guts.equiparPersonatge(dragonSlayer, berserker);
        griffith.equiparPersonatge(cetroFreljord, chandalf);
        chino.equiparPersonatge(arcoGaladhrim, cotaMontaraz);
        Gremi equipBlau = new Gremi(guts, griffith, chino);

        // Equip Vermell
        Guerrer elena = new Guerrer("Elena Nito", 199);
        Mag brand = new Mag("Brand", 350);
        Arquer legolas = new Arquer("Légolas", 300);

        elena.equiparPersonatge(dragonSlayer, berserker);
        brand.equiparPersonatge(manoBrand, chandalf);
        legolas.equiparPersonatge(arcoGaladhrim, cotaMontaraz);
        Gremi equipVermell = new Gremi(elena, brand, legolas);

        // Combat
        combat(equipBlau, equipVermell);
    }

    private static void combat(Gremi equipBlau, Gremi equipVermell) throws InterruptedException {
        System.out.println("=== INICI DE LA BATALLA A L'ARENA ===");
        boolean batallaAcabada = false;

        while (!batallaAcabada) {

            // TORN DE L'EQUIP BLAU
            System.out.println("\n>>> TORN DE L'EQUIP BLAU");

            // Guts ataca a Elena
            if (equipBlau.getGuerrer().getVida() > 0 && equipVermell.getGuerrer().getVida() > 0) {
                equipBlau.getGuerrer().atacar(equipVermell.getGuerrer());
                Thread.sleep(800);
            }
            // Griffith ataca a Brand
            if (equipBlau.getMag().getVida() > 0 && equipVermell.getMag().getVida() > 0) {
                equipBlau.getMag().atacar(equipVermell.getMag());
                Thread.sleep(800);
            }
            // Chino ataca a Legolas
            if (equipBlau.getArquer().getVida() > 0 && equipVermell.getArquer().getVida() > 0) {
                equipBlau.getArquer().atacar(equipVermell.getArquer());
                Thread.sleep(800);
            }

            // TORN DE L'EQUIP VERMELL
            System.out.println("\n<<< TORN DE L'EQUIP VERMELL");

            if (equipVermell.getGuerrer().getVida() > 0 && equipBlau.getGuerrer().getVida() > 0) {
                equipVermell.getGuerrer().atacar(equipBlau.getGuerrer());
                Thread.sleep(800);
            }
            if (equipVermell.getMag().getVida() > 0 && equipBlau.getMag().getVida() > 0) {
                equipVermell.getMag().atacar(equipBlau.getMag());
                Thread.sleep(800);
            }
            if (equipVermell.getArquer().getVida() > 0 && equipBlau.getArquer().getVida() > 0) {
                equipVermell.getArquer().atacar(equipBlau.getArquer());
                Thread.sleep(800);
            }

            // Condició de victòria
            boolean blauViu = (equipBlau.getGuerrer().getVida() > 0 ||
                    equipBlau.getMag().getVida() > 0 ||
                    equipBlau.getArquer().getVida() > 0);

            boolean vermellViu = (equipVermell.getGuerrer().getVida() > 0 ||
                    equipVermell.getMag().getVida() > 0 ||
                    equipVermell.getArquer().getVida() > 0);

            if (!blauViu) {
                System.out.println("\n!!!! L'EQUIP VERMELL HA GUANYAT LA BATALLA !!!!");
                batallaAcabada = true;
            } else if (!vermellViu) {
                System.out.println("\n!!!! L'EQUIP BLAU HA GUANYAT LA BATALLA !!!!");
                batallaAcabada = true;
            }

        }
    }


}
