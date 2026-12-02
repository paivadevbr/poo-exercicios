package polimorfismo.pluviometros;

/** Carrega qualquer peso, mas no máximo um pluviômetro de cada tipo. */
public class CaminhaoBeta extends Caminhao {

    private Pluviometro[] carga;
    private int quantidade;

    public CaminhaoBeta(int quantidadeEquipamentos) {
        super(quantidadeEquipamentos);
        this.carga = new Pluviometro[quantidadeEquipamentos];
        this.quantidade = 0;
    }

    @Override
    public boolean inserePluviometro(Pluviometro pluviometro) {
        if (pluviometro == null || quantidade == carga.length) {
            return false;
        }
        for (int i = 0; i < quantidade; i++) {
            if (carga[i].getTipo().equalsIgnoreCase(pluviometro.getTipo())) {
                return false;   // já tem um desse tipo
            }
        }
        carga[quantidade] = pluviometro;
        quantidade++;
        return true;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
