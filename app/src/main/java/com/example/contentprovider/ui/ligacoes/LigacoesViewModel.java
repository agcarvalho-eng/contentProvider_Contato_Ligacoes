package com.example.contentprovider.ui.ligacoes;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.contentprovider.model.Ligacao;
import com.example.contentprovider.model.RepositorioDeDados;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ViewModel para a tela de exibição do histórico de ligações ({@link FragmentoLigacoes}).
 * <p>
 * Esta classe segue o padrão MVVM, agindo como a ponte entre a fonte de dados ({@link RepositorioDeDados})
 * e a UI ({@link FragmentoLigacoes}). É responsável por buscar, gerenciar e expor os dados
 * de ligações de uma forma que seja consciente do ciclo de vida da UI.
 */
public class LigacoesViewModel extends ViewModel {

    private final RepositorioDeDados repositorio;

    /**
     * LiveData privado e mutável que armazena a lista de ligações.
     * Apenas o ViewModel tem permissão para modificar estes dados, seguindo o princípio
     * de encapsulamento e de ter uma única fonte de verdade.
     */
    private final MutableLiveData<List<Ligacao>> _ligacoes = new MutableLiveData<>();

    /**
     * LiveData público e imutável exposto para a UI.
     * O Fragmento observa este LiveData para receber atualizações na lista de ligações
     * e redesenhar a tela de forma reativa, sem poder modificar os dados diretamente.
     */
    public final LiveData<List<Ligacao>> ligacoes = _ligacoes;

    // Executor para rodar a busca em uma thread separada, mantendo a UI responsiva.
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    // Handler para postar o resultado da busca de volta para a thread principal (UI).
    private final Handler handler = new Handler(Looper.getMainLooper());

    /**
     * Construtor do ViewModel.
     * A injeção do {@link RepositorioDeDados} permite uma melhor separação de
     * responsabilidades e facilita a realização de testes unitários no ViewModel.
     *
     * @param repositorio A fonte de dados para o histórico de ligações.
     */
    // Inicializa o ViewModel com o repositório de dados.
    public LigacoesViewModel(RepositorioDeDados repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Inicia o processo de carregamento do histórico de ligações de forma assíncrona.
     * A consulta ao ContentProvider é executada em uma thread de segundo plano para
     * evitar o bloqueio da thread da UI. O resultado é então postado no LiveData.
     */
    // Inicia o carregamento assíncrono do histórico de ligações.
    public void carregarLigacoes() {
        executor.execute(() -> {
            // A tarefa de busca de dados é executada em background.
            List<Ligacao> lista = repositorio.buscarLigacoes();

            // O resultado é postado para a thread principal para uma atualização segura da UI.
            handler.post(() -> {
                _ligacoes.setValue(lista);
            });
        });
    }

    /**
     * Método de ciclo de vida do ViewModel chamado pelo framework quando ele não é mais utilizado e
     * está prestes a ser destruído (por exemplo, quando o Fragmento associado é permanentemente destruído).
     * <p>
     * É essencial sobrescrever este método para liberar recursos, como threads,
     * para prevenir vazamentos de memória (memory leaks).
     */
    // Limpa os recursos (desliga o executor) quando o ViewModel é destruído.
    @Override
    protected void onCleared() {
        super.onCleared();
        executor.shutdown();
    }
}