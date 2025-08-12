package com.example.contentprovider.ui.ligacoes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.contentprovider.databinding.FragmentoLigacoesBinding;
import com.example.contentprovider.model.RepositorioDeDados;
import com.example.contentprovider.ui.ViewModelFactory;

/**
 * Fragmento responsável por exibir o histórico de ligações do dispositivo.
 * <p>
 * Segue a arquitetura MVVM, atuando como a "View". Sua única responsabilidade é
 * exibir os dados fornecidos pelo {@link LigacoesViewModel} e capturar eventos do usuário,
 * delegando toda a lógica para o ViewModel.
 */
public class FragmentoLigacoes extends Fragment {
    private FragmentoLigacoesBinding binding;
    private LigacoesViewModel viewModel;
    private LigacaoAdapter adapter;

    /**
     * Chamado para que o fragmento instancie sua view de interface do usuário.
     * Este método utiliza View Binding para inflar o layout XML correspondente e o retorna
     * para ser exibido na tela.
     *
     * @param inflater           O LayoutInflater que pode ser usado para inflar qualquer view no fragmento.
     * @param container          Se não nulo, esta é a view pai à qual a UI do fragmento deve ser anexada.
     * @param savedInstanceState Se não nulo, este fragmento está sendo reconstruído a partir de um estado salvo.
     * @return A View para a UI do fragmento.
     */
    // Infla o layout do fragmento usando a classe de binding gerada.
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentoLigacoesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Chamado logo após onCreateView() ter retornado. É o local ideal para realizar a
     * configuração inicial da UI, como a inicialização de views, adapters e observers.
     *
     * @param view               A View retornada por onCreateView().
     * @param savedInstanceState Se não nulo, o fragmento está sendo recriado.
     */
    // Realiza a configuração do ViewModel, RecyclerView e do observador de dados.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Instancia o ViewModel de forma segura, passando o repositório através de uma Factory.
        RepositorioDeDados repositorio = new RepositorioDeDados(requireContext());
        ViewModelFactory factory = new ViewModelFactory(repositorio);
        viewModel = new ViewModelProvider(this, factory).get(LigacoesViewModel.class);

        // Configura o RecyclerView.
        setupRecyclerView();

        // Cria um observador para o LiveData de ligações.
        // Toda vez que a lista de ligações no ViewModel for atualizada, este bloco será executado.
        viewModel.ligacoes.observe(getViewLifecycleOwner(), ligacoes -> {
            // Envia a nova lista para o adapter, que calculará as diferenças e atualizará a UI.
            adapter.submitList(ligacoes);
        });

        // Dispara o comando para que o ViewModel comece a carregar os dados.
        viewModel.carregarLigacoes();
    }

    /**
     * Método auxiliar que encapsula a lógica de configuração do RecyclerView.
     * Ele inicializa o adapter, define o gerenciador de layout e os associa ao RecyclerView.
     */
    // Prepara o RecyclerView e seu respectivo adapter.
    private void setupRecyclerView() {
        adapter = new LigacaoAdapter();
        binding.recyclerLigacoes.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerLigacoes.setAdapter(adapter);
    }

    /**
     * Chamado quando a hierarquia de views do fragmento está sendo removida.
     * É fundamental limpar a referência ao objeto de binding para evitar vazamentos de memória,
     * garantindo que o Garbage Collector possa liberar os recursos da view.
     */
    // Limpa a referência do objeto de binding para prevenir memory leaks.
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
