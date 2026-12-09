
package br.edu.ifpe.aquarelapapelaria.ui.features.produtos

import androidx.compose.ui.unit.sp
import br.edu.ifpe.aquarelapapelaria.ui.theme.Morgen
import br.edu.ifpe.aquarelapapelaria.model.StatusPedido
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import br.edu.ifpe.aquarelapapelaria.R
import br.edu.ifpe.aquarelapapelaria.model.Produto
import br.edu.ifpe.aquarelapapelaria.viewmodel.ProdutosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProdutosScreen(
    viewModel: ProdutosViewModel = viewModel()
) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    var produtoSelecionado by remember {
        mutableStateOf<Produto?>(null)
    }

    var mostrarDialogoEdicao by remember {
        mutableStateOf(false)
    }

    var mostrarDialogoExclusao by remember {
        mutableStateOf(false)
    }

    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.produtos_titulo),
                        fontFamily = Morgen,
                        fontSize = 45.sp
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    mostrarDialogo = true
                },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = stringResource(R.string.produtos_cadastrar)
                )
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when (val atual = estado) {

                UiState.Carregando -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                UiState.Vazio -> {
                    Text(
                        text = stringResource(R.string.produtos_vazio),
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                is UiState.Erro -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(stringResource(atual.mensagemRes))

                        Button(
                            onClick = {
                                viewModel.carregar()
                            }
                        ) {
                            Text(stringResource(R.string.tentar_novamente))
                        }
                    }
                }

                is UiState.Sucesso -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(atual.produtos) { produto ->

                            ProdutoCard(
                                produto = produto,

                                onEditar = {
                                    produtoSelecionado = produto
                                    mostrarDialogoEdicao = true
                                },

                                onExcluir = {
                                    produtoSelecionado = produto
                                    mostrarDialogoExclusao = true
                                }
                            )
                        }
                    }
                }
            }
        }

        // JANELA DE CADASTRO
        if (mostrarDialogo) {
            CadastroProdutoDialog(
                onDismiss = {
                    mostrarDialogo = false
                    viewModel.limparMensagem()
                },
                onConfirm = { nome, marca, qtd, obs ->
                    viewModel.cadastrar(nome, marca, qtd, obs)
                },
                onLimparMensagem = {
                    viewModel.limparMensagem()
                },
                mensagem = viewModel.mensagem
            )
        }

        // JANELA DE EDIÇÃO
        if (mostrarDialogoEdicao && produtoSelecionado != null) {
            EditarProdutoDialog(
                produto = produtoSelecionado!!,

                onDismiss = {
                    mostrarDialogoEdicao = false
                    produtoSelecionado = null
                    viewModel.limparMensagem()
                },

                onConfirm = { nome, marca, qtd, obs ->

                    val quantidade = qtd.toIntOrNull() ?: 0

                    if (
                        nome.isNotBlank() &&
                        marca.isNotBlank() &&
                        quantidade > 0
                    ) {
                        viewModel.editar(
                            produtoSelecionado!!.copy(
                                nome = nome.trim(),
                                marca = marca.trim(),
                                quantidade = quantidade,
                                observacoes = obs.trim()
                            )
                        )

                        mostrarDialogoEdicao = false
                        produtoSelecionado = null
                    }
                },

                mensagem = viewModel.mensagem
            )
        }

        // JANELA DE EXCLUSÃO
        if (mostrarDialogoExclusao && produtoSelecionado != null) {
            AlertDialog(
                onDismissRequest = {
                    mostrarDialogoExclusao = false
                    produtoSelecionado = null
                },

                title = {
                    Text("Excluir produto?")
                },

                text = {
                    Text(
                        "Tem certeza que deseja excluir " +
                                "${produtoSelecionado!!.nome}?"
                    )
                },

                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.excluir(produtoSelecionado!!)

                            mostrarDialogoExclusao = false
                            produtoSelecionado = null
                        }
                    ) {
                        Text("Excluir")
                    }
                },

                dismissButton = {
                    TextButton(
                        onClick = {
                            mostrarDialogoExclusao = false
                            produtoSelecionado = null
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

// CARD DO PRODUTO
@Composable
fun ProdutoCard(
    produto: Produto,
    onEditar: () -> Unit,
    onExcluir: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = produto.nome,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = stringResource(
                    R.string.produtos_marca_label,
                    produto.marca
                ),
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = stringResource(
                    R.string.produtos_quantidade_label,
                    produto.quantidade
                ),
                style = MaterialTheme.typography.bodySmall
            )

            if (!produto.observacoes.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = produto.observacoes,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                IconButton(
                    onClick = onEditar
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar produto",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = onExcluir
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Excluir produto",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

// JANELA DE CADASTRO
@Composable
fun CadastroProdutoDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String) -> Unit,
    onLimparMensagem: () -> Unit = {},
    mensagem: String
) {
    var nome by rememberSaveable { mutableStateOf("") }
    var marca by rememberSaveable { mutableStateOf("") }
    var quantidade by rememberSaveable { mutableStateOf("") }
    var obs by rememberSaveable { mutableStateOf("") }
    var tentouSalvar by rememberSaveable { mutableStateOf(false) }

    val nomeInvalido = tentouSalvar && nome.isBlank()
    val marcaInvalida = tentouSalvar && marca.isBlank()
    val quantidadeInvalida =
        tentouSalvar && (quantidade.toIntOrNull() ?: 0) <= 0

    val temErro =
        nomeInvalido ||
                marcaInvalida ||
                quantidadeInvalida ||
                mensagem.contains("Erro", ignoreCase = true) ||
                mensagem.contains("Preencha", ignoreCase = true)

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(stringResource(R.string.produtos_cadastrar))
        },

        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                OutlinedTextField(
                    value = nome,
                    onValueChange = {
                        nome = it
                        if (mensagem.isNotBlank()) onLimparMensagem()
                    },
                    label = {
                        Text(stringResource(R.string.produtos_nome))
                    },
                    isError = nomeInvalido,
                    supportingText = {
                        if (nomeInvalido) {
                            Text(stringResource(R.string.produtos_campo_vazio))
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = marca,
                    onValueChange = {
                        marca = it
                        if (mensagem.isNotBlank()) onLimparMensagem()
                    },
                    label = {
                        Text(stringResource(R.string.produtos_marca))
                    },
                    isError = marcaInvalida,
                    supportingText = {
                        if (marcaInvalida) {
                            Text(stringResource(R.string.produtos_campo_vazio))
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = quantidade,
                    onValueChange = {
                        quantidade = it
                        if (mensagem.isNotBlank()) onLimparMensagem()
                    },
                    label = {
                        Text(stringResource(R.string.produtos_quantidade))
                    },
                    isError = quantidadeInvalida,
                    supportingText = {
                        if (quantidadeInvalida) {
                            Text(stringResource(R.string.produtos_campo_vazio))
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = obs,
                    onValueChange = {
                        obs = it
                    },
                    label = {
                        Text(stringResource(R.string.produtos_obs))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                if (mensagem.isNotBlank()) {
                    Text(
                        text = mensagem,
                        color = if (temErro) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },

        confirmButton = {
            Button(
                onClick = {
                    tentouSalvar = true
                    onConfirm(nome, marca, quantidade, obs)
                }
            ) {
                Text(stringResource(android.R.string.ok))
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(android.R.string.cancel))
            }
        }
    )
}

// JANELA DE EDIÇÃO
@Composable
fun EditarProdutoDialog(
    produto: Produto,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String) -> Unit,
    mensagem: String
) {
    var nome by remember(produto.id) {
        mutableStateOf(produto.nome)
    }

    var marca by remember(produto.id) {
        mutableStateOf(produto.marca)
    }

    var quantidade by remember(produto.id) {
        mutableStateOf(produto.quantidade.toString())
    }

    var obs by remember(produto.id) {
        mutableStateOf(produto.observacoes.orEmpty())
    }

    var tentouSalvar by remember(produto.id) {
        mutableStateOf(false)
    }

    val camposInvalidos =
        nome.isBlank() ||
                marca.isBlank() ||
                (quantidade.toIntOrNull() ?: 0) <= 0

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text("Editar produto")
        },

        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    label = {
                        Text(stringResource(R.string.produtos_nome))
                    },
                    isError = tentouSalvar && nome.isBlank(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = marca,
                    onValueChange = { marca = it },
                    label = {
                        Text(stringResource(R.string.produtos_marca))
                    },
                    isError = tentouSalvar && marca.isBlank(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = quantidade,
                    onValueChange = { quantidade = it },
                    label = {
                        Text(stringResource(R.string.produtos_quantidade))
                    },
                    isError = tentouSalvar &&
                            (quantidade.toIntOrNull() ?: 0) <= 0,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = obs,
                    onValueChange = { obs = it },
                    label = {
                        Text(stringResource(R.string.produtos_obs))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                if (tentouSalvar && camposInvalidos) {
                    Text(
                        text = "Preencha os campos corretamente.",
                        color = MaterialTheme.colorScheme.error
                    )
                }

                if (mensagem.isNotBlank()) {
                    Text(
                        text = mensagem,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },

        confirmButton = {
            Button(
                onClick = {
                    tentouSalvar = true

                    if (!camposInvalidos) {
                        onConfirm(nome, marca, quantidade, obs)
                    }
                }
            ) {
                Text("Salvar")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(android.R.string.cancel))
            }
        }
    )
}
