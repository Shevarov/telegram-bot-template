package by.ilya.telegrambot.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Configuration
public class LocaleConfig {

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setBasename("classpath:messages");
        return messageSource;
    }

    @Bean
    public Map<String, Locale> supportedLanguages() throws IOException {
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath*:messages_*.properties");
        Map<String, Locale> languages = new LinkedHashMap<>();
        Pattern pattern = Pattern.compile("messages_([a-z]{2}(?:_[A-Z]{2})?)\\.properties");

        for (Resource resource : resources) {
            String filename = resource.getFilename();
            if (filename == null) {
                continue;
            }
            Matcher matcher = pattern.matcher(filename);
            if (!matcher.matches()) {
                continue;
            }
            String localeCode = matcher.group(1);
            languages.put(
                    "language_" + localeCode,
                    Locale.forLanguageTag(localeCode.replace('_', '-'))
            );
        }

        return Collections.unmodifiableMap(languages);
    }
}
