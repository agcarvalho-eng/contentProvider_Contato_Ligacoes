package com.example.contentprovider.model;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog;
import android.provider.ContactsContract;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Representa o Repositório de Dados (Repository Pattern), atuando como a única fonte de
 * verdade para os dados da aplicação. Esta classe é responsável por interagir com os
 * ContentProviders do Android para buscar informações de contatos e do histórico de ligações.
 */
public class RepositorioDeDados {

    private final ContentResolver contentResolver;

    /**
     * Construtor da classe RepositorioDeDados.
     * Inicializa o ContentResolver, que é necessário para consultar os provedores de conteúdo.
     *
     * @param context O contexto da aplicação, usado para obter o ContentResolver.
     */
    // Inicializa o repositório com o contexto da aplicação.
    public RepositorioDeDados(Context context) {
        this.contentResolver = context.getContentResolver();
    }

    /**
     * Busca a lista de contatos do dispositivo que possuem um número de telefone.
     * Os dados são obtidos através do ContentProvider {@link ContactsContract}.
     *
     * @return Uma {@link List} de objetos {@link Contato}, ordenada alfabeticamente pelo nome.
     * Retorna uma lista vazia se nenhum contato for encontrado ou se ocorrer um erro.
     */
    // Consulta o Content Provider para obter a lista de contatos do celular.
    public List<Contato> buscarContatos() {
        List<Contato> listaContatos = new ArrayList<>();
        Cursor cursor = contentResolver.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                new String[]{
                        ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                        ContactsContract.CommonDataKinds.Phone.NUMBER
                },
                null,
                null,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String nome = cursor.getString(cursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
                String numero = cursor.getString(cursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER));
                listaContatos.add(new Contato(nome, numero));
            }
            cursor.close();
        }
        return listaContatos;
    }

    /**
     * Busca o histórico de ligações do dispositivo.
     * Os dados são obtidos através do ContentProvider {@link CallLog}. A duração da chamada,
     * originalmente em segundos, é formatada para o padrão HH:MM:SS.
     *
     * @return Uma {@link List} de objetos {@link Ligacao}, ordenada pelas mais recentes primeiro.
     * Retorna uma lista vazia se o histórico estiver vazio ou se ocorrer um erro.
     */
    // Consulta o Content Provider para obter o histórico de ligações do celular.
    public List<Ligacao> buscarLigacoes() {
        List<Ligacao> listaLigacoes = new ArrayList<>();
        Cursor cursor = contentResolver.query(
                CallLog.Calls.CONTENT_URI,
                new String[]{
                        CallLog.Calls.CACHED_NAME,
                        CallLog.Calls.NUMBER,
                        CallLog.Calls.DURATION
                },
                null,
                null,
                CallLog.Calls.DATE + " DESC" // Mais recentes primeiro
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String nome = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.CACHED_NAME));
                String numero = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.NUMBER));
                long duracaoSegundos = cursor.getLong(cursor.getColumnIndexOrThrow(CallLog.Calls.DURATION));

                // Formata a duração de segundos para HH:MM:SS
                String duracaoFormatada = String.format("%02d:%02d:%02d",
                        TimeUnit.SECONDS.toHours(duracaoSegundos),
                        TimeUnit.SECONDS.toMinutes(duracaoSegundos) % 60,
                        duracaoSegundos % 60);

                listaLigacoes.add(new Ligacao(nome != null ? nome : "Desconhecido", numero, duracaoFormatada));
            }
            cursor.close();
        }
        return listaLigacoes;
    }
}
