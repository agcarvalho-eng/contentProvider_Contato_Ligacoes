package com.example.contentprovider.ui.contatos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.contentprovider.databinding.FragmentoContatosBinding;
import com.example.contentprovider.model.RepositorioDeDados;
import com.example.contentprovider.ui.ViewModelFactory;

/**
 * Fragmento responsável por exibir a lista de contatos do dispositivo.
 * <p>
 * Atua como a "View" na arquitetura MVVM, sendo responsável apenas por exibir os dados
 * e delegar todas as ações e lógicas de negócio para o {@link ContatosViewModel}.
 */
public class FragmentoContatos extends Fragment {
    private FragmentoContatosBinding binding;
    private ContatosViewModel viewModel;
    private ContatoAdapter adapter;

    /**
     * Chamado para que o fragmento instancie sua view de interface do usuário.
     * Este método utiliza View Binding para inflar o layout XML e o retorna para ser exibido.
     *
     * @param inflater           O LayoutInflater que pode ser usado para inflar qualquer view no fragmento.
     * @param container          Se não nulo, esta é a view pai à qual a UI do fragmento deve ser anexada.
     * @param savedInstanceState Se não nulo, este fragmento está sendo reconstruído a partir de um estado salvo.
     * @return A View para a UI do fragmento.
     */
    // Infla o layout do fragmento usando View Binding.
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentoContatosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Chamado imediatamente após onCreateView() ter retornado, mas antes de qualquer estado salvo ter sido restaurado.
     * É aqui que a maior parte da inicialização da UI (como configurar listeners e observers) deve acontecer.
     *
     * @param view               A View retornada por onCreateView().
     * @param savedInstanceState Se não nulo, este fragmento está sendo reconstruído a partir de um estado salvo.
     */
    // Configura o ViewModel, o RecyclerView e o observador de dados.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Inicializa o ViewModel usando uma Factory para injetar o repositório como dependência.
        RepositorioDeDados repositorio = new RepositorioDeDados(requireContext());
        ViewModelFactory factory = new ViewModelFactory(repositorio);
        viewModel = new ViewModelProvider(this, factory).get(ContatosViewModel.class);

        // Configura o RecyclerView e seu adapter.
        setupRecyclerView();

        // Observa o LiveData de contatos no ViewModel.
        // Quando os dados mudam, a lista no adapter é atualizada automaticamente de forma reativa.
        viewModel.contatos.observe(getViewLifecycleOwner(), contatos -> {
            adapter.submitList(contatos);
        });

        // Solicita ao ViewModel que inicie o processo de carregamento dos dados.
        viewModel.carregarContatos();
    }

    /**
     * Método auxiliar privado para inicializar e configurar o RecyclerView.
     * Cria o adapter, define o layout manager (que organiza os itens de forma linear)
     * e vincula o adapter ao RecyclerView.
     */
    // Prepara o RecyclerView e seu adapter.
    private void setupRecyclerView() {
        adapter = new ContatoAdapter();
        binding.recyclerContatos.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerContatos.setAdapter(adapter);
    }

    /**
     * Chamado quando a view associada ao fragmento está sendo destruída.
     * É crucial limpar referências à view aqui para evitar vazamentos de memória (memory leaks),
     * pois a instância do fragmento pode continuar viva por mais tempo que sua view.
     */
    // Limpa a referência do binding para evitar vazamentos de memória.
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
