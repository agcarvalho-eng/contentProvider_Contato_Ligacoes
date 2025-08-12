package com.example.contentprovider.ui;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.contentprovider.R;
import java.util.Map;

/**
 * A Activity principal e única da aplicação (Single-Activity Architecture).
 * <p>
 * Atua como o contêiner para todos os fragmentos, que são gerenciados pelo componente
 * de Navegação do Jetpack. Sua principal responsabilidade é gerenciar o ciclo de vida
 * geral da aplicação e lidar com as solicitações de permissões de tempo de execução
 * necessárias para o funcionamento correto do aplicativo.
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Um ActivityResultLauncher para lidar com a solicitação de múltiplas permissões.
     * <p>
     * Esta é a abordagem moderna e recomendada para lidar com permissões, substituindo
     * o antigo método onRequestPermissionsResult. O launcher é registrado com um contrato
     * (RequestMultiplePermissions) e um callback (uma expressão lambda) que processa
     * o resultado da solicitação do usuário.
     */
    private final ActivityResultLauncher<String[]> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
                // O callback recebe um mapa com cada permissão solicitada e seu status (concedida ou não).
                Boolean contatosPermitido = result.get(Manifest.permission.READ_CONTACTS);
                Boolean ligacoesPermitido = result.get(Manifest.permission.READ_CALL_LOG);

                // Verifica se ambas as permissões cruciais foram concedidas pelo usuário.
                if (Boolean.TRUE.equals(contatosPermitido) && Boolean.TRUE.equals(ligacoesPermitido)) {
                    Toast.makeText(this, "Permissões concedidas!", Toast.LENGTH_SHORT).show();
                } else {
                    // Informa ao usuário que as permissões são necessárias para a funcionalidade completa.
                    Toast.makeText(this, "Permissões são necessárias para o app funcionar.", Toast.LENGTH_LONG).show();
                }
            });

    /**
     * Método de ciclo de vida chamado quando a activity é criada pela primeira vez.
     * É aqui que a UI é inflada e as configurações iniciais são feitas.
     *
     * @param savedInstanceState Se a activity está sendo recriada após ter sido
     * destruída (ex: por rotação de tela), este Bundle
     * contém o estado salvo anteriormente.
     */
    // Configura a view da activity e inicia o fluxo de verificação de permissões.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        verificarEPedirPermissoes();
    }

    /**
     * Método auxiliar privado que centraliza a lógica de verificação e solicitação
     * das permissões de Leitura de Contatos e Leitura do Histórico de Ligações.
     * Esta abordagem mantém o método onCreate limpo e focado em suas responsabilidades principais.
     */
    // Verifica se as permissões necessárias já foram concedidas; caso contrário, as solicita.
    private void verificarEPedirPermissoes() {
        // Verifica o status atual da permissão de contatos.
        boolean permissaoContatos = ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED;
        // Verifica o status atual da permissão de histórico de ligações.
        boolean permissaoLigacoes = ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CALL_LOG) == PackageManager.PERMISSION_GRANTED;

        // Se uma ou ambas as permissões não estiverem concedidas, lança a solicitação ao usuário.
        if (!permissaoContatos || !permissaoLigacoes) {
            requestPermissionLauncher.launch(new String[]{
                    Manifest.permission.READ_CONTACTS,
                    Manifest.permission.READ_CALL_LOG
            });
        }
    }
}