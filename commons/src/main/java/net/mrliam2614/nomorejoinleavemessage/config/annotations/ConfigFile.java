package net.mrliam2614.nomorejoinleavemessage.config.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ConfigFile {
    String name();

    String path();
}