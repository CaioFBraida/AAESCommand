package padroescomportamentais.command;

public class Campanha {

    private int ano;
    private String nome;
    private String situacao;

    public Campanha(int ano, String nome) {
        this.ano = ano;
        this.nome = nome;
    }

    public String getSituacao() {
        return situacao;
    }

    public void iniciarCampanha() {
        this.situacao = "Campanha iniciada";
    }

    public void encerrarCampanha() {
        this.situacao = "Campanha encerrada";
    }
}
