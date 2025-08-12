package com.example.contentprovider.ui.ligacoes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.contentprovider.R;
import com.example.contentprovider.model.Ligacao;

/**
 * Adapter para o RecyclerView que exibe uma lista de objetos {@link Ligacao}.
 * <p>
 * Estende {@link ListAdapter} para se beneficiar das atualizações de lista eficientes
 * e automáticas fornecidas pelo {@link DiffUtil}, que são executadas em uma thread
 * de segundo plano para manter a UI responsiva.
 */
public class LigacaoAdapter extends ListAdapter<Ligacao, LigacaoAdapter.LigacaoViewHolder> {

    /**
     * Construtor padrão do adapter.
     * Repassa a implementação do {@link DiffUtil.ItemCallback} para a superclasse.
     */
    // Construtor do adapter.
    public LigacaoAdapter() {
        super(DIFF_CALLBACK);
    }

    /**
     * Objeto de configuração para o DiffUtil, responsável por determinar
     * como as diferenças entre duas listas de ligações devem ser calculadas.
     */
    private static final DiffUtil.ItemCallback<Ligacao> DIFF_CALLBACK = new DiffUtil.ItemCallback<Ligacao>() {
        /**
         * Verifica se dois itens representam a mesma entidade.
         * Idealmente, usaríamos um ID único da ligação. Na ausência de um, uma combinação de
         * número e duração é usada como um identificador razoavelmente único.
         *
         * @param oldItem O item da lista antiga.
         * @param newItem O item da lista nova.
         * @return True se os itens representam a mesma ligação, false caso contrário.
         */
        @Override
        public boolean areItemsTheSame(@NonNull Ligacao oldItem, @NonNull Ligacao newItem) {
            return oldItem.getNumero().equals(newItem.getNumero()) && oldItem.getDuracao().equals(newItem.getDuracao());
        }

        /**
         * Verifica se o conteúdo visual de dois itens é o mesmo.
         * Este método é chamado apenas se areItemsTheSame() retornar true.
         *
         * @param oldItem O item da lista antiga.
         * @param newItem O item da lista nova.
         * @return True se o conteúdo for idêntico (neste caso, o nome), false caso contrário.
         */
        @Override
        public boolean areContentsTheSame(@NonNull Ligacao oldItem, @NonNull Ligacao newItem) {
            return oldItem.getNome().equals(newItem.getNome());
        }
    };

    /**
     * Chamado pelo RecyclerView quando um novo {@link LigacaoViewHolder} precisa ser criado.
     * O método infla o layout XML do item e retorna uma nova instância do ViewHolder.
     *
     * @param parent   O ViewGroup pai ao qual esta view será anexada.
     * @param viewType O tipo da view do novo item.
     * @return Um novo LigacaoViewHolder que contém a view para um item.
     */
    // Cria e infla a view para cada item da lista de ligações.
    @NonNull
    @Override
    public LigacaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ligacao, parent, false);
        return new LigacaoViewHolder(view);
    }

    /**
     * Chamado pelo RecyclerView para exibir os dados em uma posição específica.
     * O método obtém o objeto {@link Ligacao} da posição e preenche as views do ViewHolder com
     * os dados da ligação (nome, número e duração).
     *
     * @param holder   O ViewHolder a ser atualizado.
     * @param position A posição do item na lista.
     */
    // Vincula os dados de uma Ligacao específica à sua view correspondente (o ViewHolder).
    @Override
    public void onBindViewHolder(@NonNull LigacaoViewHolder holder, int position) {
        Ligacao ligacao = getItem(position);
        holder.textNome.setText(ligacao.getNome());
        holder.textNumero.setText(ligacao.getNumero());
        holder.textDuracao.setText("Duração: " + ligacao.getDuracao());
    }

    /**
     * ViewHolder que representa um único item na lista de ligações.
     * Ele armazena (faz cache) as referências das views filhas para evitar
     * chamadas repetidas ao custoso método `findViewById`.
     */
    static class LigacaoViewHolder extends RecyclerView.ViewHolder {
        TextView textNome;
        TextView textNumero;
        TextView textDuracao;

        /**
         * Construtor do ViewHolder.
         *
         * @param itemView A view raiz do layout do item (neste caso, item_ligacao.xml).
         */
        // Construtor do ViewHolder que inicializa as referências aos componentes da UI.
        public LigacaoViewHolder(@NonNull View itemView) {
            super(itemView);
            textNome = itemView.findViewById(R.id.text_nome_ligacao);
            textNumero = itemView.findViewById(R.id.text_numero_ligacao);
            textDuracao = itemView.findViewById(R.id.text_duracao_ligacao);
        }
    }
}
