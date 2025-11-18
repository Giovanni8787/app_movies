import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.seu.pacote.databinding.ActivityDetailBinding // Importe o binding gerado

private val DetailActivity.ActivityDetailBinding.root: Any

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // **AQUI RECEBEMOS O DADO:**
        // Pega o "extra" que foi enviado pela MainActivity
        // Usamos a mesma chave: "ID_BOTAO_CLICADO"
        val idBotaoRecebido = intent.getStringExtra("ID_BOTAO_CLICADO")

        // Usa o 'when' para decidir o que fazer com o ID
        when (idBotaoRecebido) {
            "botao_1" -> {
                binding.textViewDetail.text = "Este é o texto para a Opção 1."
            }
            "botao_2" -> {
                binding.textViewDetail.text = "Aqui vai o conteúdo exclusivo do Botão 2."
            }
            "botao_3" -> {
                binding.textViewDetail.text = "Você clicou no Botão 3. Este é o texto."
            }
            else -> {
                // Um valor padrão caso algo dê errado
                binding.textViewDetail.text = "Erro: ID não reconhecido."
            }
        }
    }

    class ActivityDetailBinding {
        companion object

    }
}

private fun ActivityDetailBinding.Companion.inflate(layoutInflater: Any) {}
