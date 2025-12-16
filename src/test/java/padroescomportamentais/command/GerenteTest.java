package padroescomportamentais.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GerenteTest {

    Gerente gerente;
    Campanha campanha;

    @BeforeEach
    void setUp() {
        gerente = new Gerente();
        campanha = new Campanha(2025, "Promoção de Inverno");
    }

    @Test
    void deveIniciarCampanha() {
        Tarefa aberturaCampanha = new AberturaCampanhaTarefa(campanha);
        gerente.executarTarefa(aberturaCampanha);

        assertEquals("Campanha iniciada", campanha.getSituacao());
    }

    @Test
    void deveEncerrarCampanha() {
        Tarefa fechamentoCampanha = new FechamentoCampanhaTarefa(campanha);
        gerente.executarTarefa(fechamentoCampanha);

        assertEquals("Campanha encerrada", campanha.getSituacao());
    }

    @Test
    void deveCancelarEncerramentoCampanha() {
        Tarefa aberturaCampanha = new AberturaCampanhaTarefa(campanha);
        Tarefa fechamentoCampanha = new FechamentoCampanhaTarefa(campanha);

        gerente.executarTarefa(aberturaCampanha);
        gerente.executarTarefa(fechamentoCampanha);

        gerente.cancelarUltimaTarefa();

        assertEquals("Campanha iniciada", campanha.getSituacao());
    }

}
