package com.example.swagger.service;

import com.example.swagger.dtos.ShowRequest;
import com.example.swagger.dtos.ShowResponse;
import com.example.swagger.entities.Show;
import com.example.swagger.repositories.ShowRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    // Listar todos os shows
    public List<ShowResponse> listarTodos() {

        return showRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    // Buscar show pelo ID
    public ShowResponse buscarPorId(Long id) {

        return converterParaResponse(buscarShow(id));
    }

    // Cadastrar show
    public ShowResponse cadastrar(ShowRequest requisicao) {

        Show show = new Show();

        show.setNome(requisicao.getNome());
        show.setData(requisicao.getData());
        show.setLocal(requisicao.getLocal());
        show.setValorIngresso(requisicao.getValorIngresso());

        return converterParaResponse(showRepository.save(show));
    }

    // Atualizar show
    public ShowResponse atualizar(Long id, ShowRequest requisicao) {

        Show show = buscarShow(id);

        show.setNome(requisicao.getNome());
        show.setData(requisicao.getData());
        show.setLocal(requisicao.getLocal());
        show.setValorIngresso(requisicao.getValorIngresso());

        return converterParaResponse(showRepository.save(show));
    }

    // Excluir show
    public void excluir(Long id) {

        Show show = buscarShow(id);

        showRepository.delete(show);
    }

    // Buscar show no banco
    private Show buscarShow(Long id) {

        return showRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Show não encontrado"
                ));
    }

    // Converter Entity para Response
    private ShowResponse converterParaResponse(Show show) {

        return new ShowResponse(
                show.getId(),
                show.getNome(),
                show.getData(),
                show.getLocal(),
                show.getValorIngresso()
        );
    }
}