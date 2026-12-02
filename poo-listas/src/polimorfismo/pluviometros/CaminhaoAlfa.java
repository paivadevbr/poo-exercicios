package polimorfismo.pluviometros;

/** Carrega no máximo 5 toneladas de pluviômetros, independente da quantidade e do tipo. */
public class CaminhaoAlfa extends Caminhao {

    private static final int LIMITE_KG = 5000;

    private Pluviometro[] carga;
    private int quantidade;
    private int pesoTotal;

    public CaminhaoAlfa(int quantidadeEquipamentos) {
        super(quantidadeEquipamentos);
        this.carga = new Pluviometro[quantidadeEquipamentos];
        this.quantidade = 0;
        this.pesoTotal = 0;
    }

    @Override
    public boolean inserePluviometro(Pluviometro pluviometro) {
        if (pluviometro == null || quantidade == carga.length) {
            return false;
        }
        if (pesoTotal + pluviometro.getPeso() > LIMITE_KG) {
            return false;
        }
        carga[quantidade] = pluviometro;
        quantidade++;
        pesoTotal += pluviometro.getPeso();
        return true;
    }

    public int getPesoTotal() {
        return pesoTotal;
    }
}
