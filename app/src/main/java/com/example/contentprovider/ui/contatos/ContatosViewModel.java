package com.example.contentprovider.ui.contatos;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.contentprovider.model.Contato;
import com.example.contentprovider.model.RepositorioDeDados;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ViewModel para a tela de exibição de contatos (FragmentoContatos).
 * <p>
 * Esta classe é responsável por preparar e gerenciar os dados para a UI,
 * sobrevivendo a mudanças de configuração como rotação de tela. Ela se comunica
 * com o {@link RepositorioDeDados} para obter os contatos e os expõe para a View
 * através de {@link LiveData}.
 */
public class ContatosViewModel extends ViewModel {

    private final RepositorioDeDados repositorio;

    /**
     * LiveData que contém a lista de contatos. A View (Fragment) observa este
     * objeto para receber atualizações. O '_' no início do nome (`_contatos`) é uma
     * convenção para indicar que esta é a versão mutável e privada.
     */
    private final MutableLiveData<List<Contato>> _contatos = new MutableLiveData<>();

    /**
     * Versão pública e imutável do LiveData de contatos. As Views devem usar
     * esta versão para apenas observar os dados, sem poder modificá-los, garantindo
     * que a fonte da verdade (o ViewModel) não seja alterada externamente.
     */
    public final LiveData<List<Contato>> contatos = _contatos;

    // Executor para rodar tarefas em background, evitando travar a UI.
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    // Handler para postar resultados da thread de background para a thread principal (UI).
    private final Handler handler = new Handler(Looper.getMainLooper());

    /**
     * Construtor do ViewModel.
     * Recebe uma instância do {@link RepositorioDeDados} como dependência,
     * o que facilita a testabilidade e a separação de responsabilidades.
     *
     * @param repositorio A fonte de dados para os contatos.
     */
    // Inicializa o ViewModel com o repositório de dados.
    public ContatosViewModel(RepositorioDeDados repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Solicita a busca da lista de contatos de forma assíncrona.
     * A operação de busca é delegada a uma thread de segundo plano para não bloquear a
     * thread principal. Quando a busca termina, o resultado é postado no {@link LiveData}
     * de contatos, que notificará a UI sobre a atualização.
     */
    // Inicia o carregamento assíncrono dos contatos.
    public void carregarContatos() {
        executor.execute(() -> {
            // A busca de dados é executada em uma thread de background.
            List<Contato> lista = repositorio.buscarContatos();

            // O resultado é postado de volta para a thread principal para atualizar a UI.
            handler.post(() -> {
                _contatos.setValue(lista);
            });
        });
    }

    /**
     * Este método é chamado pelo framework quando o ViewModel não é mais necessário e
     * está prestes a ser destruído. É o local ideal para liberar recursos.
     * <p>
     * Aqui, ele é usado para desligar o {@link ExecutorService}, garantindo que
     * nenhuma thread em segundo plano continue executando desnecessariamente,
     * o que poderia causar vazamentos de memória (memory leaks).
     */
    // Limpa os recursos quando o ViewModel é destruído.
    @Override
    protected void onCleared() {
        super.onCleared();
        // Desliga o executor para evitar vazamento de threads.
        executor.shutdown();
    }
}
