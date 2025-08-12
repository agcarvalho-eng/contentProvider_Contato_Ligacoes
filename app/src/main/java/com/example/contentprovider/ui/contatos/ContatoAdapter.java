package com.example.contentprovider.ui.contatos;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.contentprovider.R;
import com.example.contentprovider.model.Contato;

/**
 * Adapter para o RecyclerView que exibe uma lista de objetos {@link Contato}.
 * <p>
 * Esta classe estende {@link ListAdapter}, que utiliza {@link DiffUtil} para calcular
 * as diferenças em uma lista de forma eficiente em uma thread de segundo plano,
 * resultando em animações e atualizações de UI mais performáticas.
 */
public class ContatoAdapter extends ListAdapter<Contato, ContatoAdapter.ContatoViewHolder> {

    /**
     * Construtor do adapter.
     * Passa a implementação do {@link DiffUtil.ItemCallback} para o construtor da superclasse ListAdapter.
     */
    // Construtor padrão do adapter.
    public ContatoAdapter() {
        super(DIFF_CALLBACK);
    }

    /**
     * Objeto estático que implementa o DiffUtil.ItemCallback para o tipo {@link Contato}.
     * O DiffUtil é uma ferramenta que calcula a diferença entre duas listas e otimiza
     * as atualizações do RecyclerView, atualizando apenas os itens que mudaram.
     */
    private static final DiffUtil.ItemCallback<Contato> DIFF_CALLBACK = new DiffUtil.ItemCallback<Contato>() {
        /**
         * Chamado para verificar se dois objetos representam o mesmo item.
         * Usamos o número de telefone como um identificador único neste caso.
         *
         * @param oldItem O item na lista antiga.
         * @param newItem O item na lista nova.
         * @return True se os itens são os mesmos, false caso contrário.
         */
        @Override
        public boolean areItemsTheSame(@NonNull Contato oldItem, @NonNull Contato newItem) {
            return oldItem.getNumero().equals(newItem.getNumero());
        }

        /**
         * Chamado para verificar se os dados de dois itens são os mesmos.
         * Este método só é chamado se areItemsTheSame() retornar true.
         *
         * @param oldItem O item na lista antiga.
         * @param newItem O item na lista nova.
         * @return True se o conteúdo dos itens é o mesmo, false caso contrário.
         */
        @Override
        public boolean areContentsTheSame(@NonNull Contato oldItem, @NonNull Contato newItem) {
            return oldItem.getNome().equals(newItem.getNome());
        }
    };

    /**
     * Chamado quando o RecyclerView precisa de um novo {@link ContatoViewHolder} para representar um item.
     * Este método infla o layout do item a partir do XML e retorna o ViewHolder.
     *
     * @param parent   O ViewGroup no qual a nova View será adicionada após ser vinculada a uma posição do adaptador.
     * @param viewType O tipo da nova View.
     * @return Um novo ContatoViewHolder que contém uma View do tipo de item fornecido.
     */
    // Cria e infla a view para cada item da lista.
    @NonNull
    @Override
    public ContatoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contato, parent, false);
        return new ContatoViewHolder(view);
    }

    /**
     * Chamado pelo RecyclerView para exibir os dados na posição especificada.
     * Este método obtém o objeto {@link Contato} da posição e preenche as Views do ViewHolder com seus dados.
     *
     * @param holder   O ViewHolder que deve ser atualizado para representar o conteúdo do item na posição dada.
     * @param position A posição do item no conjunto de dados do adaptador.
     */
    // Vincula os dados de um Contato específico à sua view correspondente (o ViewHolder).
    @Override
    public void onBindViewHolder(@NonNull ContatoViewHolder holder, int position) {
        Contato contato = getItem(position);
        holder.textNome.setText(contato.getNome());
        holder.textNumero.setText(contato.getNumero());
    }

    /**
     * ViewHolder que descreve um item da lista e armazena as referências para as suas sub-views.
     * Isso evita chamadas repetidas e custosas ao método findViewById(), melhorando a performance.
     */
    static class ContatoViewHolder extends RecyclerView.ViewHolder {
        TextView textNome;
        TextView textNumero;

        /**
         * Construtor do ViewHolder.
         * Encontra as TextViews no layout do item e as armazena para uso posterior.
         *
         * @param itemView A View que representa um único item na lista (ex: item_contato.xml).
         */
        // Construtor do ViewHolder que inicializa os componentes da UI.
        public ContatoViewHolder(@NonNull View itemView) {
            super(itemView);
            textNome = itemView.findViewById(R.id.text_nome);
            textNumero = itemView.findViewById(R.id.text_numero);
        }
    }
}
