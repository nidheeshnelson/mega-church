package io.github.nidheeshnelson.mega_church.common.steganography.person.service;

public class PersonCryptoService {
    private char[] charCodes;
    public PersonCryptoService(){
    }
    PersonCryptoService(char[] routeCodes){
        this.charCodes = routeCodes;
        //add
    }
    public char[] stringToCharArray(String routeCodes){
        return this.charCodes = routeCodes.toCharArray();
    }
    
}
