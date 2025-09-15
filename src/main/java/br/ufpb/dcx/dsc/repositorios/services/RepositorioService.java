package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.exceptions.EntityNotFoundException;
import br.ufpb.dcx.dsc.repositorios.exceptions.InvalidDataException;
import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.models.Repositorio;
import br.ufpb.dcx.dsc.repositorios.repository.OrganizacaoRepository;
import br.ufpb.dcx.dsc.repositorios.repository.RepositorioRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RepositorioService {

    private RepositorioRepository repositorioRepository;
    private OrganizacaoRepository organizacaoRepository;
    RepositorioService(RepositorioRepository repositorioRepository, OrganizacaoRepository organizacaoRepository){
        this.repositorioRepository=repositorioRepository;
        this.organizacaoRepository = organizacaoRepository;
    }
    public Repositorio getRepositorio(Long id){
        return repositorioRepository.findById(id).orElseThrow(
            () -> new EntityNotFoundException("Nao foi possivel encontra repositorio com id " + id)
        );
    }

    public List<Repositorio> listRepositorios() {
        return repositorioRepository.findAll();
    }

    public Repositorio saveRepositorio(Repositorio r, Long orgId) {
        Optional<Organizacao> oOpt = organizacaoRepository.findById(orgId);
        if(oOpt.isPresent()){
            r.setOrganizacao(oOpt.get());
            return repositorioRepository.save(r);
        }
        throw new InvalidDataException("Nao foi possivel criar um repositorio com os dados informados");

    }

    public void deleteRepositorio(Long id) {
        repositorioRepository.deleteById(id);
    }

    public Repositorio updateRepositorio(Long id, Repositorio rUpdated) {
        Optional<Repositorio> r = repositorioRepository.findById(id);
        if(r.isPresent()){
            Repositorio toUpdate = r.get();
            toUpdate.setIsPrivate(rUpdated.getIsPrivate());
            toUpdate.setNome(rUpdated.getNome());
            repositorioRepository.save(toUpdate);
        }
        throw new EntityNotFoundException("Nao foi possivel encontrar um repositorio com o id " + id);
    }
}
