package br.com.alura.Screenmatch.service;

public interface ICoverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
