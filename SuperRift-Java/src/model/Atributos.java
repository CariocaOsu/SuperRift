package model;

public class Atributos {
    private int danoDeAtaque;
    private int magia;
    private int vida;
    private int armadura;
    private int resistenciaMagica;

    public Atributos(int danoDeAtaque, int magia, int vida, int armadura, int resistenciaMagica) {
        this.danoDeAtaque = danoDeAtaque;
        this.magia = magia;
        this.vida = vida;
        this.armadura = armadura;
        this.resistenciaMagica = resistenciaMagica;
    }

    public int getDanoDeAtaque() {
        return danoDeAtaque;
    }

    public int getMagia() {
        return magia;
    }

    public int getVida() {
        return vida;
    }

    public int getArmadura() {
        return armadura;
    }

    public int getResistenciaMagica() {
        return resistenciaMagica;
    }

    public void poderKruges() {
        this.armadura += 3;
        this.resistenciaMagica += 3;
    }

// Metodo especial para somar os atributos de um item aos atributos do personagem
    public Atributos somarAtributos(Atributos bonus) {

        if (bonus == null){
            return this;
        } else {
            return new Atributos(
                    this.danoDeAtaque + bonus.getDanoDeAtaque(),
                    this.magia + bonus.getMagia(),
                    this.vida + bonus.getVida(),
                    this.armadura + bonus.getArmadura(),
                    this.resistenciaMagica + bonus.getResistenciaMagica()
            );
        }
    }

    public String toString() {
        return "--Atributos--" + "\n" + "Dano de Ataque: " + danoDeAtaque + "\n" + "Magia: " + magia + "\n" + "Vida: " + vida + "\n" + "Armadura: " + armadura + "\n" + "Resistencia Magica: " + resistenciaMagica;
    }
}
