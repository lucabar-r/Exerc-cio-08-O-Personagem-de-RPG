// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

public class Personagem {
    String nome;
    String classe;
    int nivel;
    int pontosDeVida;
    int pontosDeVidaMaximos;
    int ataque;
    int defesa;


    public void atacar(Personagem alvo) {
        int dano = this.ataque - alvo.defesa;
        if (dano < 1) {
            dano = 1;
        }
        alvo.receberDano(dano);
    }

    public void receberDano(int dano) {
        pontosDeVida -= dano;
        if (pontosDeVida < 0) {
            pontosDeVida = 0;
        }
    }

    public void curar(int valor) {
        pontosDeVida += valor;
        if (pontosDeVida > pontosDeVidaMaximos) {
            pontosDeVida = pontosDeVidaMaximos;
        }
    }

    public boolean estavivo() {
        return pontosDeVida > 0;
    }

    public void subirNivel() {
        nivel++;
        ataque += 5;
        defesa += 3;
        pontosDeVidaMaximos += 15;
        pontosDeVida = pontosDeVidaMaximos;
    }

    public void exibirStatus() {
        System.out.println("[" + nome + " " + classe + " Nv." + nivel + "] HP: " + pontosDeVida + "/" + pontosDeVidaMaximos + " | ATK: " + ataque + " | DEF: " + defesa);
    }
}