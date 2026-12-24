package com.bank.platform.common;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;

/**
 * Log satırlarını messages dosyalarından üretir. Kafka dinleyicilerinde bir HTTP isteği
 * (dolayısıyla Accept-Language) olmadığı için dil sabittir: {@code app.log-locale} (varsayılan tr).
 */
@Component
public class LogMessages {

    private final MessageSource messageSource;
    private final Locale locale;

    public LogMessages(MessageSource messageSource, @Value("${app.log-locale:tr}") Locale locale) {
        this.messageSource = messageSource;
        this.locale = locale;
    }

    /** Parametreler metne çevrilir, böylece id'ler binlik ayraçla biçimlenmez (1.000 gibi). */
    public String get(String key, Object... args) {
        Object[] text = new Object[args.length];
        for (int i = 0; i < args.length; i++) {
            text[i] = String.valueOf(args[i]);
        }
        return messageSource.getMessage(key, text, key, locale);
    }

    /** Olaylarla gelen sebep anahtarını (ReasonKeys) log diline çevirir. */
    public String reason(String reasonKey, List<String> reasonArgs) {
        if (reasonKey == null) {
            return "-";
        }
        Object[] args = reasonArgs == null ? new Object[0] : reasonArgs.toArray();
        return messageSource.getMessage(reasonKey, args, reasonKey, locale);
    }
}
