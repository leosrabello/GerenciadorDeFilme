package com.cine.catalogolite.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.cine.catalogolite.model.RegrasEntrada
import com.cine.catalogolite.model.entity.FilmeItem

class CatalogoViewModel: ViewModel() {

    var listaFilmes = mutableStateOf(listOf<FilmeItem>())
        private set

    fun salvarFilmeItem(titulo: String, diretor: String) : String {
        if (RegrasEntrada.haCamposEmBranco(titulo, diretor)) {
            return "Preencha todos os campos!"
        }

        var filme = FilmeItem(
            RegrasEntrada.getId(),
            titulo,
            diretor
        )

        listaFilmes.value += filme

        return "FilmeItem salvo com sucesso!"
    }

    fun excluirFilmeItem(id: Int) {
        listaFilmes.value = listaFilmes.value.filter { it.id != id }
    }

    fun atualizarFilmeItem(id: Int, titulo: String, diretor: String) : String {
        if (RegrasEntrada.haCamposEmBranco(titulo, diretor)) {
            return ("Ao editar, preencha todos os dados do filme!")
        }

        val filmesAtualizados = listaFilmes.value.map { filme ->
            if (filme.id == id) {
                filme.copy(titulo = titulo, diretor = diretor)
            } else {
                filme
            }
        }

        listaFilmes.value = filmesAtualizados

        return "FilmeItem atualizado!"
    }
}