package com.mycompany.app;

import java.io.IOException;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public class App {

    public static void main(String[] args) throws IOException {

        Manifest manifest = new Manifest(
                App.class.getResourceAsStream("/META-INF/MANIFEST.MF"));

        Attributes attributes = manifest.getMainAttributes();

        System.out.println("App Name: " + attributes.getValue("App-Name"));
        System.out.println("App Version: " + attributes.getValue("App-Version"));
    }
}