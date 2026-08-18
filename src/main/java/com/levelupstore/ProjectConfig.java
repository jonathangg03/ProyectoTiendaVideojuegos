package com.levelupstore;

import java.util.Locale;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

@Configuration
public class ProjectConfig implements WebMvcConfigurer {

    @Bean
    LocaleResolver localeResolver() {
        var r = new SessionLocaleResolver();
        r.setDefaultLocale(Locale.forLanguageTag("es-CR"));
        return r;
    }

    @Bean
    LocaleChangeInterceptor localeChangeInterceptor() {
        var i = new LocaleChangeInterceptor();
        i.setParamName("lang");
        return i;
    }

    @Override
    public void addInterceptors(InterceptorRegistry r) {
        r.addInterceptor(localeChangeInterceptor());
    }
}
