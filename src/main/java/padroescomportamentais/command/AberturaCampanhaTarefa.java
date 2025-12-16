package padroescomportamentais.command;

public class AberturaCampanhaTarefa implements Tarefa {

    private Campanha campanha;

    public AberturaCampanhaTarefa(Campanha campanha) {
        this.campanha = campanha;
    }

    @Override
    public void executar() {
        this.campanha.iniciarCampanha();
    }

    @Override
    public void cancelar() {
        this.campanha.encerrarCampanha();
    }
}
