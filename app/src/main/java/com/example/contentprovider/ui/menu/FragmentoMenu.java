package com.example.contentprovider.ui.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.example.contentprovider.R;
import com.example.contentprovider.databinding.FragmentoMenuBinding;

/**
 * Fragmento que atua como o menu principal e ponto de entrada da aplicação.
 * <p>
 * Apresenta ao usuário as opções de navegação para as diferentes seções do aplicativo,
 * como a lista de contatos e o histórico de ligações, utilizando o componente de
 * Navegação do Jetpack para transitar entre os fragmentos.
 */
public class FragmentoMenu extends Fragment {
    private FragmentoMenuBinding binding;

    /**
     * Chamado pelo sistema para criar a hierarquia de views associada ao fragmento.
     * Este método infla o layout do menu usando a classe de View Binding gerada,
     * o que garante acesso seguro e tipado às views do layout.
     *
     * @param inflater           O objeto LayoutInflater que pode ser usado para inflar quaisquer views no fragmento.
     * @param container          A view pai à qual a UI do fragmento deve ser anexada.
     * @param savedInstanceState Se não nulo, o fragmento está sendo reconstruído a partir de um estado anterior.
     * @return A View raiz da UI do fragmento.
     */
    // Infla o layout do fragmento usando View Binding.
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentoMenuBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Chamado após a view do fragmento ter sido criada.
     * É o local apropriado para configurar os listeners de clique dos botões de navegação,
     * pois garante que a hierarquia de views já foi completamente inflada.
     *
     * @param view               A View retornada por onCreateView().
     * @param savedInstanceState Se não nulo, o fragmento está sendo reconstruído.
     */
    // Configura os listeners de clique para os botões de navegação.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Define a ação de clique para o botão que leva à tela de contatos.
        binding.botaoVerContatos.setOnClickListener(v ->
                // Usa o NavController para navegar para o destino definido no nav_graph.xml.
                NavHostFragment.findNavController(this).navigate(R.id.action_fragmentoMenu_to_fragmentoContatos)
        );

        // Define a ação de clique para o botão que leva à tela de histórico de ligações.
        binding.botaoVerLigacoes.setOnClickListener(v ->
                // Usa o NavController para navegar para o destino definido no nav_graph.xml.
                NavHostFragment.findNavController(this).navigate(R.id.action_fragmentoMenu_to_fragmentoLigacoes)
        );
    }

    /**
     * Chamado quando a view do fragmento está prestes a ser destruída.
     * Limpa a referência ao objeto de binding para evitar vazamentos de memória (memory leaks),
     * permitindo que o Garbage Collector recupere a memória usada pela view quando ela não é mais necessária.
     */
    // Limpa a referência do binding para evitar vazamentos de memória.
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
