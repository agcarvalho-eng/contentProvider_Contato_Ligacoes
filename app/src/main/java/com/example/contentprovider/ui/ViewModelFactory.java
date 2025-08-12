package com.example.contentprovider.ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.example.contentprovider.model.RepositorioDeDados;
import com.example.contentprovider.ui.contatos.ContatosViewModel;
import com.example.contentprovider.ui.ligacoes.LigacoesViewModel;

/**
 * Uma fábrica (Factory) para criar instâncias de nossas classes de ViewModel.
 * <p>
 * O sistema Android, por padrão, só sabe instanciar ViewModels que possuem construtores vazios.
 * Como nossos ViewModels precisam de um {@link RepositorioDeDados} em seus construtores,
 * precisamos desta fábrica personalizada para ensinar ao sistema como criá-los.
 * Este é um padrão comum para realizar a <strong>injeção de dependências</strong> manual.
 */
public class ViewModelFactory implements ViewModelProvider.Factory {
    private final RepositorioDeDados repositorio;

    /**
     * Construtor da fábrica.
     * Recebe todas as dependências que os ViewModels criados por esta fábrica possam precisar.
     *
     * @param repositorio A instância do repositório de dados a ser injetada nos ViewModels.
     */
    // Armazena a dependência (repositório) que será passada para os ViewModels.
    public ViewModelFactory(RepositorioDeDados repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * O método principal da fábrica, chamado pelo {@link ViewModelProvider} para criar uma
     * instância de um ViewModel.
     *
     * @param modelClass A classe do ViewModel que precisa ser criada (ex: ContatosViewModel.class).
     * @param <T>        O tipo do ViewModel que herda de {@link ViewModel}.
     * @return Uma nova instância do ViewModel solicitado.
     * @throws IllegalArgumentException se a fábrica não souber como criar a classe de ViewModel solicitada.
     */
    // Cria a instância do ViewModel específico, injetando o repositório em seu construtor.
    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        // Verifica se a classe solicitada é ou uma subclasse de ContatosViewModel.
        if (modelClass.isAssignableFrom(ContatosViewModel.class)) {
            // Se for, cria e retorna uma nova instância, fazendo o cast para o tipo genérico T.
            return (T) new ContatosViewModel(repositorio);
        }
        // Verifica se a classe solicitada é ou uma subclasse de LigacoesViewModel.
        else if (modelClass.isAssignableFrom(LigacoesViewModel.class)) {
            // Se for, cria e retorna uma nova instância, fazendo o cast para o tipo genérico T.
            return (T) new LigacoesViewModel(repositorio);
        }
        // Se a classe não for conhecida, lança uma exceção. Isso ajuda a identificar erros
        // durante o desenvolvimento, caso um novo ViewModel seja criado e não adicionado aqui.
        throw new IllegalArgumentException("Classe ViewModel desconhecida: " + modelClass.getName());
    }
}
