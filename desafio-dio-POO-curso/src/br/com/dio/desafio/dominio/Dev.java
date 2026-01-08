package br.com.dio.desafio.dominio;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String nome;
    private Set<br.com.dio.desafio.dominio.Conteudo> conteudoInscritos = new LinkedHashSet<>();
    private Set<br.com.dio.desafio.dominio.Conteudo> conteudoConcluidos =  new LinkedHashSet<>();;

    public void inscreverBootcamp(br.com.dio.desafio.dominio.Bootcamp bootcamp){
        this.conteudoInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }

    public void progredir(){
        Optional<br.com.dio.desafio.dominio.Conteudo> conteudo = this.conteudoInscritos.stream().findFirst();
        if(conteudo.isPresent()){
            this.conteudoConcluidos.add(conteudo.get());
            this.conteudoInscritos.remove(conteudo.get());
        }else {
            System.err.println("Você não esta matriculado em nenhum conteudo!");
        }
    }

    public double calcularTotalXp(){
        return this.conteudoConcluidos
                .stream()
                .mapToDouble( Conteudo::calcularXp)
                .sum();
    }







    public Set<br.com.dio.desafio.dominio.Conteudo> getConteudoInscritos() {
        return conteudoInscritos;
    }

    public void setConteudoInscritos(Set<br.com.dio.desafio.dominio.Conteudo> conteudoInscritos) {
        this.conteudoInscritos = conteudoInscritos;
    }

    public Set<br.com.dio.desafio.dominio.Conteudo> getConteudoConcluidos() {
        return conteudoConcluidos;
    }

    public void setConteudoConcluidos(Set<br.com.dio.desafio.dominio.Conteudo> conteudoConcluidos) {
        this.conteudoConcluidos = conteudoConcluidos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}