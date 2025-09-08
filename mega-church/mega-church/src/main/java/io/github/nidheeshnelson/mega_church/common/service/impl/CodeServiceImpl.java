package io.github.nidheeshnelson.mega_church.common.service.impl;

import io.github.nidheeshnelson.mega_church.common.steganography.service.PersonCryptoService;

public class CodeServiceImpl {
    PersonCryptoService codeProducer;
    public String createRouteCodes(){
        getCodeDetails();
        codeProducer = new PersonCryptoService();
        
        return null;
    }
    public void getCodeDetails(){
        
    }

}
