/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.authlib.properties.PropertyMap$Serializer
 *  joptsimple.ArgumentAcceptingOptionSpec
 *  joptsimple.NonOptionArgumentSpec
 *  joptsimple.OptionParser
 *  joptsimple.OptionSet
 *  joptsimple.OptionSpec
 */
package net.minecraft.client.main;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.properties.PropertyMap;
import java.io.File;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.util.List;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.NonOptionArgumentSpec;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;

public class Main {
    public static void main(String[] stringArray) {
        System.setProperty("java.net.preferIPv4Stack", "true");
        OptionParser optionParser = new OptionParser();
        optionParser.allowsUnrecognizedOptions();
        optionParser.accepts("demo");
        optionParser.accepts("fullscreen");
        optionParser.accepts("checkGlErrors");
        ArgumentAcceptingOptionSpec cfr_renamed_0 = optionParser.accepts("server").withRequiredArg();
        ArgumentAcceptingOptionSpec cfr_renamed_2 = optionParser.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo((Object)25565, (Object[])new Integer[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_4 = optionParser.accepts("gameDir").withRequiredArg().ofType(File.class).defaultsTo((Object)new File("."), (Object[])new File[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_5 = optionParser.accepts("assetsDir").withRequiredArg().ofType(File.class);
        ArgumentAcceptingOptionSpec cfr_renamed_6 = optionParser.accepts("resourcePackDir").withRequiredArg().ofType(File.class);
        ArgumentAcceptingOptionSpec cfr_renamed_7 = optionParser.accepts("proxyHost").withRequiredArg();
        ArgumentAcceptingOptionSpec cfr_renamed_8 = optionParser.accepts("proxyPort").withRequiredArg().defaultsTo((Object)"8080", (Object[])new String[0]).ofType(Integer.class);
        ArgumentAcceptingOptionSpec cfr_renamed_9 = optionParser.accepts("proxyUser").withRequiredArg();
        ArgumentAcceptingOptionSpec cfr_renamed_10 = optionParser.accepts("proxyPass").withRequiredArg();
        ArgumentAcceptingOptionSpec cfr_renamed_11 = optionParser.accepts("username").withRequiredArg().defaultsTo((Object)("Player" + ave.J() % 1000L), (Object[])new String[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_12 = optionParser.accepts("uuid").withRequiredArg();
        ArgumentAcceptingOptionSpec cfr_renamed_3 = optionParser.accepts("accessToken").withRequiredArg().required();
        ArgumentAcceptingOptionSpec cfr_renamed_13 = optionParser.accepts("version").withRequiredArg().required();
        ArgumentAcceptingOptionSpec cfr_renamed_14 = optionParser.accepts("width").withRequiredArg().ofType(Integer.class).defaultsTo((Object)854, (Object[])new Integer[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_15 = optionParser.accepts("height").withRequiredArg().ofType(Integer.class).defaultsTo((Object)480, (Object[])new Integer[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_21 = optionParser.accepts("userProperties").withRequiredArg().defaultsTo((Object)"{}", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_22 = optionParser.accepts("profileProperties").withRequiredArg().defaultsTo((Object)"{}", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec cfr_renamed_23 = optionParser.accepts("assetIndex").withRequiredArg();
        ArgumentAcceptingOptionSpec cfr_renamed_24 = optionParser.accepts("userType").withRequiredArg().defaultsTo((Object)"legacy", (Object[])new String[0]);
        NonOptionArgumentSpec cfr_renamed_25 = optionParser.nonOptions();
        OptionSet cfr_renamed_17 = optionParser.parse(stringArray);
        List cfr_renamed_26 = cfr_renamed_17.valuesOf((OptionSpec)cfr_renamed_25);
        if (!cfr_renamed_26.isEmpty()) {
            System.out.println("Completely ignored arguments: " + cfr_renamed_26);
        }
        String cfr_renamed_27 = (String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_7);
        Proxy cfr_renamed_28 = Proxy.NO_PROXY;
        if (cfr_renamed_27 != null) {
            try {
                cfr_renamed_28 = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(cfr_renamed_27, (int)((Integer)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_8))));
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        final String cfr_renamed_29 = (String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_9);
        final String cfr_renamed_30 = (String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_10);
        if (!cfr_renamed_28.equals(Proxy.NO_PROXY) && Main.a(cfr_renamed_29) && Main.a(cfr_renamed_30)) {
            Authenticator.setDefault(new Authenticator(){

                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(cfr_renamed_29, cfr_renamed_30.toCharArray());
                }
            });
        }
        int cfr_renamed_31 = (Integer)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_14);
        int cfr_renamed_36 = (Integer)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_15);
        boolean cfr_renamed_32 = cfr_renamed_17.has("fullscreen");
        boolean cfr_renamed_33 = cfr_renamed_17.has("checkGlErrors");
        boolean cfr_renamed_19 = cfr_renamed_17.has("demo");
        String cfr_renamed_35 = (String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_13);
        Gson cfr_renamed_37 = new GsonBuilder().registerTypeAdapter(PropertyMap.class, (Object)new PropertyMap.Serializer()).create();
        PropertyMap cfr_renamed_38 = (PropertyMap)cfr_renamed_37.fromJson((String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_21), PropertyMap.class);
        PropertyMap cfr_renamed_39 = (PropertyMap)cfr_renamed_37.fromJson((String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_22), PropertyMap.class);
        File cfr_renamed_40 = (File)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_4);
        File cfr_renamed_45 = cfr_renamed_17.has((OptionSpec)cfr_renamed_5) ? (File)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_5) : new File(cfr_renamed_40, "assets/");
        File cfr_renamed_34 = cfr_renamed_17.has((OptionSpec)cfr_renamed_6) ? (File)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_6) : new File(cfr_renamed_40, "resourcepacks/");
        String cfr_renamed_44 = cfr_renamed_17.has((OptionSpec)cfr_renamed_12) ? (String)cfr_renamed_12.value(cfr_renamed_17) : (String)cfr_renamed_11.value(cfr_renamed_17);
        String cfr_renamed_43 = cfr_renamed_17.has((OptionSpec)cfr_renamed_23) ? (String)cfr_renamed_23.value(cfr_renamed_17) : null;
        String cfr_renamed_42 = (String)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_0);
        Integer cfr_renamed_41 = (Integer)cfr_renamed_17.valueOf((OptionSpec)cfr_renamed_2);
        avm cfr_renamed_46 = new avm((String)cfr_renamed_11.value(cfr_renamed_17), cfr_renamed_44, (String)cfr_renamed_3.value(cfr_renamed_17), (String)cfr_renamed_24.value(cfr_renamed_17));
        bao cfr_renamed_47 = new bao(new bao.e(cfr_renamed_46, cfr_renamed_38, cfr_renamed_39, cfr_renamed_28), new bao.a(cfr_renamed_31, cfr_renamed_36, cfr_renamed_32, cfr_renamed_33), new bao.b(cfr_renamed_40, cfr_renamed_34, cfr_renamed_45, cfr_renamed_43), new bao.c(cfr_renamed_19, cfr_renamed_35), new bao.d(cfr_renamed_42, cfr_renamed_41));
        Runtime.getRuntime().addShutdownHook(new Thread("Client Shutdown Thread"){

            @Override
            public void run() {
                ave.H();
            }
        });
        Thread.currentThread().setName("Client thread");
        new ave(cfr_renamed_47).a();
    }

    private static boolean a(String string) {
        return string != null && !string.isEmpty();
    }
}

