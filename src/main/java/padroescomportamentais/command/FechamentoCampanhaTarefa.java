package padroescomportamentais.command;

public class FechamentoCampanhaTarefa implements Tarefa {

    private Campanha campanha;

    public FechamentoCampanhaTarefa(Campanha campanha) {
        this.campanha = campanha;
    }

    @Override
    public void executar() {
        this.campanha.encerrarCampanha();
    }

    @Override
    public void cancelar() {
        this.campanha.iniciarCampanha();
    }
}
