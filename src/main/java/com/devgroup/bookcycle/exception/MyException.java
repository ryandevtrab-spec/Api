package com.devgroup.bookcycle.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Sempre que esta exceção for lançada, o Spring devolve o status 400 (Bad Request)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class MyException extends RuntimeException {

    public MyException(String mensagem) {
        super(mensagem);
    }
}