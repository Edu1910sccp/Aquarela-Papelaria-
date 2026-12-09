package br.edu.ifpe.aquarelapapelaria.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import br.edu.ifpe.aquarelapapelaria.R
import br.edu.ifpe.aquarelapapelaria.data.local.AppDatabase
import br.edu.ifpe.aquarelapapelaria.data.repository.ProdutoRepository
import br.edu.ifpe.aquarelapapelaria.model.Produto
import br.edu.ifpe.aquarelapapelaria.ui.features.produtos.UiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProdutosViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProdutoRepository

    private val _uiState = MutableStateFlow<UiState>(UiState.Carregando)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    var mensagem by mutableStateOf("")
        private set

    private var leituraJob: Job? = null

    init {
        val dao = AppDatabase.obterBanco(application).produtoDao()
        repository = ProdutoRepository(dao)
        carregar()
    }

    fun carregar() {
        leituraJob?.cancel()
        leituraJob = viewModelScope.launch {
            _uiState.value = UiState.Carregando
            try {
                repository.listarTodos().collect { lista ->
                    _uiState.value = if (lista.isEmpty()) {
                        UiState.Vazio
                    } else {
                        UiState.Sucesso(lista)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = UiState.Erro(R.string.produtos_erro)
            }
        }
    }

    fun cadastrar(nome: String, marca: String, quantidadeStr: String, obs: String) {
        fun editar(produto: Produto) {
            if (
                produto.nome.isBlank() ||
                produto.marca.isBlank() ||
                produto.quantidade <= 0
            ) {
                mensagem = getApplication<Application>()
                    .getString(R.string.produtos_campos_obrigatorios)
                return
            }

            viewModelScope.launch {
                try {
                    repository.atualizar(
                        produto.copy(
                            nome = produto.nome.trim(),
                            marca = produto.marca.trim(),
                            observacoes = produto.observacoes?.trim()
                        )
                    )

                    mensagem = "Produto atualizado com sucesso!"
                } catch (e: Exception) {
                    mensagem = "Erro ao atualizar produto."
                }
            }
        }

        val qtd = quantidadeStr.toIntOrNull() ?: 0

        if (nome.isBlank() || marca.isBlank() || qtd <= 0) {
            mensagem = getApplication<Application>().getString(R.string.produtos_campos_obrigatorios)
            return
        }

        viewModelScope.launch {
            try {
                val produto = Produto(
                    nome = nome.trim(),
                    marca = marca.trim(),
                    quantidade = qtd,
                    observacoes = obs.trim()
                )
                repository.inserir(produto)
                mensagem = getApplication<Application>().getString(R.string.produtos_sucesso)
            } catch (e: Exception) {
                mensagem = getApplication<Application>().getString(R.string.produtos_falha)
            }
        }
    }

    fun editar(produto: Produto) {
        fun excluir(produto: Produto) {
            viewModelScope.launch {
                try {
                    repository.excluir(produto)
                    mensagem = "Produto excluído com sucesso!"
                } catch (e: Exception) {
                    mensagem = "Erro ao excluir produto."
                }
            }
        }
        viewModelScope.launch {
            try {
                if (
                    produto.nome.isBlank() ||
                    produto.marca.isBlank() ||
                    produto.quantidade <= 0
                ) {
                    mensagem = "Preencha os campos corretamente."
                    return@launch
                }

                repository.atualizar(
                    produto.copy(
                        nome = produto.nome.trim(),
                        marca = produto.marca.trim(),
                        observacoes = produto.observacoes?.trim()
                    )
                )

                mensagem = "Produto atualizado com sucesso!"
            } catch (e: Exception) {
                mensagem = "Erro ao atualizar produto."
            }
        }
    }

    fun excluir(produto: Produto) {
        viewModelScope.launch {
            try {
                repository.excluir(produto)
                mensagem = "Produto excluído com sucesso!"
            } catch (e: Exception) {
                mensagem = "Erro ao excluir produto."
            }
        }
    }

    fun limparMensagem() {
        mensagem = ""
    }
}
