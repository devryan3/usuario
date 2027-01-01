package com.devryan34.usuario.infrastructure.exceptions;

public class ConflictEception extends RuntimeException {

    public ConflictEception(String mensagem)        {
        super(mensagem);
    }

    public ConflictEception(String mensagem, Throwable throwable){
        super(mensagem);
    }
}