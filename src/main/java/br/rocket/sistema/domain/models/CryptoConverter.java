package br.rocket.sistema.domain.models;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Component;

@Component
@Converter
public class CryptoConverter implements AttributeConverter<String, String> {

    private final TextEncryptor textEncryptor;

    public CryptoConverter(TextEncryptor textEncryptor) {
        this.textEncryptor = textEncryptor;
    }

    @Override
    public String convertToDatabaseColumn(String dadoOriginal) {
        if (dadoOriginal == null) {
            return null;
        }
        return textEncryptor.encrypt(dadoOriginal);
    }

    @Override
    public String convertToEntityAttribute(String dadoBanco) {
        if (dadoBanco == null) {
            return null;
        }
        return textEncryptor.decrypt(dadoBanco);
    }
}