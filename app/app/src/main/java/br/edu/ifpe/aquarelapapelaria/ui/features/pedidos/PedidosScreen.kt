
package br.edu.ifpe.aquarelapapelaria.ui.features.pedidos

import androidx.compose.ui.unit.sp
import br.edu.ifpe.aquarelapapelaria.ui.theme.Morgen
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import br.edu.ifpe.aquarelapapelaria.R
import br.edu.ifpe.aquarelapapelaria.model.Pedido
import br.edu.ifpe.aquarelapapelaria.model.StatusPedido
import br.edu.ifpe.aquarelapapelaria.ui.UiState
import br.edu.ifpe.aquarelapapelaria.viewmodel.PedidosViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidosScreen(
    viewModel: PedidosViewModel = viewModel()
) {
    var mostrarDialogo by remember { mutableStateOf(false) }
    var pedidoSelecionado by remember { mutableStateOf<Pedido?>(null) }
    var mostrarConfirmacaoExclusao by remember { mutableStateOf(false) }

    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.pedidos_lista_titulo),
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
                onClick = { mostrarDialogo = true },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Novo Pedido")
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
                        text = stringResource(R.string.pedidos_vazios),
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

                        Button(onClick = { viewModel.carregar() }) {
                            Text(stringResource(R.string.tentar_novamente))
                        }
                    }
                }

                is UiState.Sucesso -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(atual.itens) { item ->
                            PedidoCard(
                                pedido = item.pedido,
                                nomeCliente = item.cliente.nome,
                                onConcluir = {
                                    viewModel.concluir(item.pedido)
                                },
                                onExcluir = {
                                    pedidoSelecionado = item.pedido
                                    mostrarConfirmacaoExclusao = true
                                }
                            )
                        }
                    }
                }
            }
        }

        if (mostrarDialogo) {
            CadastroPedidoDialog(
                onDismiss = {
                    mostrarDialogo = false
                    viewModel.limparMensagem()
                },
                onConfirm = { nome, servico, qtd, prazo ->
                    viewModel.cadastrar(nome, servico, qtd, prazo)
                },
                mensagem = viewModel.mensagem
            )
        }

        if (mostrarConfirmacaoExclusao && pedidoSelecionado != null) {
            AlertDialog(
                onDismissRequest = {
                    mostrarConfirmacaoExclusao = false
                    pedidoSelecionado = null
                },
                title = {
                    Text("Excluir pedido?")
                },
                text = {
                    Text(
                        "Tem certeza que deseja excluir o pedido de ${pedidoSelecionado!!.servico}?"
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.excluir(pedidoSelecionado!!)
                            mostrarConfirmacaoExclusao = false
                            pedidoSelecionado = null
                        }
                    ) {
                        Text("Excluir")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            mostrarConfirmacaoExclusao = false
                            pedidoSelecionado = null
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun PedidoCard(
    pedido: Pedido,
    nomeCliente: String,
    onConcluir: () -> Unit,
    onExcluir: () -> Unit
) {
    val data = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale("pt", "BR")
    ).format(Date(pedido.prazo))

    val pedidoConcluido = pedido.status == StatusPedido.ENTREGUE_PAGO

    val statusExibicao = if (pedidoConcluido) {
        "Concluído"
    } else {
        pedido.status
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = nomeCliente,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                SuggestionChip(
                    onClick = {},
                    label = { Text(statusExibicao) }
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = pedido.servico,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(
                        R.string.pedidos_quantidade_linha,
                        pedido.quantidade
                    ),
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = stringResource(
                        R.string.pedidos_prazo_linha,
                        data
                    ),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onConcluir,
                    enabled = !pedidoConcluido
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        if (pedidoConcluido) "Concluído" else "Concluir"
                    )
                }

                IconButton(onClick = onExcluir) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Excluir pedido",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
fun CadastroPedidoDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String) -> Unit,
    mensagem: String
) {
    var nomeCliente by rememberSaveable { mutableStateOf("") }
    var servico by rememberSaveable { mutableStateOf("") }
    var quantidade by rememberSaveable { mutableStateOf("") }
    var prazo by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(stringResource(R.string.pedidos_cadastrar_titulo))
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = nomeCliente,
                    onValueChange = { nomeCliente = it },
                    label = {
                        Text(stringResource(R.string.pedidos_nome_cliente))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = servico,
                    onValueChange = { servico = it },
                    label = {
                        Text(stringResource(R.string.pedidos_servico_campo))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = quantidade,
                        onValueChange = { quantidade = it },
                        label = {
                            Text(stringResource(R.string.pedidos_quantidade_campo))
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = prazo,
                        onValueChange = { prazo = it },
                        label = {
                            Text(stringResource(R.string.pedidos_prazo_dias))
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                if (mensagem.isNotBlank()) {
                    Text(
                        text = mensagem,
                        color = if (
                            mensagem.contains("Erro") ||
                            mensagem.contains("Preencha")
                        ) {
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
                    onConfirm(nomeCliente, servico, quantidade, prazo)
                }
            ) {
                Text("Confirmar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}