package net.minecraft.client.main;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.properties.PropertyMap.Serializer;
import java.io.File;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.util.List;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;

public class Main {
   public static void main(String[] var0) {
      System.setProperty("java.net.preferIPv4Stack", "true");
      OptionParser ☃ = new OptionParser();
      ☃.allowsUnrecognizedOptions();
      ☃.accepts("demo");
      ☃.accepts("fullscreen");
      ☃.accepts("checkGlErrors");
      OptionSpec<String> ☃x = ☃.accepts("server").withRequiredArg();
      OptionSpec<Integer> ☃xx = ☃.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo(25565, new Integer[0]);
      OptionSpec<File> ☃xxx = ☃.accepts("gameDir").withRequiredArg().ofType(File.class).defaultsTo(new File("."), new File[0]);
      OptionSpec<File> ☃xxxx = ☃.accepts("assetsDir").withRequiredArg().ofType(File.class);
      OptionSpec<File> ☃xxxxx = ☃.accepts("resourcePackDir").withRequiredArg().ofType(File.class);
      OptionSpec<String> ☃xxxxxx = ☃.accepts("proxyHost").withRequiredArg();
      OptionSpec<Integer> ☃xxxxxxx = ☃.accepts("proxyPort").withRequiredArg().defaultsTo("8080", new String[0]).ofType(Integer.class);
      OptionSpec<String> ☃xxxxxxxx = ☃.accepts("proxyUser").withRequiredArg();
      OptionSpec<String> ☃xxxxxxxxx = ☃.accepts("proxyPass").withRequiredArg();
      OptionSpec<String> ☃xxxxxxxxxx = ☃.accepts("username").withRequiredArg().defaultsTo("Player" + ave.J() % 1000L, new String[0]);
      OptionSpec<String> ☃xxxxxxxxxxx = ☃.accepts("uuid").withRequiredArg();
      OptionSpec<String> ☃xxxxxxxxxxxx = ☃.accepts("accessToken").withRequiredArg().required();
      OptionSpec<String> ☃xxxxxxxxxxxxx = ☃.accepts("version").withRequiredArg().required();
      OptionSpec<Integer> ☃xxxxxxxxxxxxxx = ☃.accepts("width").withRequiredArg().ofType(Integer.class).defaultsTo(854, new Integer[0]);
      OptionSpec<Integer> ☃xxxxxxxxxxxxxxx = ☃.accepts("height").withRequiredArg().ofType(Integer.class).defaultsTo(480, new Integer[0]);
      OptionSpec<String> ☃xxxxxxxxxxxxxxxx = ☃.accepts("userProperties").withRequiredArg().defaultsTo("{}", new String[0]);
      OptionSpec<String> ☃xxxxxxxxxxxxxxxxx = ☃.accepts("profileProperties").withRequiredArg().defaultsTo("{}", new String[0]);
      OptionSpec<String> ☃xxxxxxxxxxxxxxxxxx = ☃.accepts("assetIndex").withRequiredArg();
      OptionSpec<String> ☃xxxxxxxxxxxxxxxxxxx = ☃.accepts("userType").withRequiredArg().defaultsTo("legacy", new String[0]);
      OptionSpec<String> ☃xxxxxxxxxxxxxxxxxxxx = ☃.nonOptions();
      OptionSet ☃xxxxxxxxxxxxxxxxxxxxx = ☃.parse(☃);
      List<String> ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.valuesOf(☃xxxxxxxxxxxxxxxxxxxx);
      if (!☃xxxxxxxxxxxxxxxxxxxxxx.isEmpty()) {
         System.out.println("Completely ignored arguments: " + ☃xxxxxxxxxxxxxxxxxxxxxx);
      }

      String ☃xxxxxxxxxxxxxxxxxxxxxxx = (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxx);
      Proxy ☃xxxxxxxxxxxxxxxxxxxxxxxx = Proxy.NO_PROXY;
      if (☃xxxxxxxxxxxxxxxxxxxxxxx != null) {
         try {
            ☃xxxxxxxxxxxxxxxxxxxxxxxx = new Proxy(
               Type.SOCKS, new InetSocketAddress(☃xxxxxxxxxxxxxxxxxxxxxxx, (Integer)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxx))
            );
         } catch (Exception var46) {
         }
      }

      final String ☃xxxxxxxxxxxxxxxxxxxxxxxxx = (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxx);
      final String ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxxx);
      if (!☃xxxxxxxxxxxxxxxxxxxxxxxx.equals(Proxy.NO_PROXY) && a(☃xxxxxxxxxxxxxxxxxxxxxxxxx) && a(☃xxxxxxxxxxxxxxxxxxxxxxxxxx)) {
         Authenticator.setDefault(new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
               return new PasswordAuthentication(☃, ☃.toCharArray());
            }
         });
      }

      int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = (Integer)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxxxxxxxx);
      int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = (Integer)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxxxxxxxxx);
      boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has("fullscreen");
      boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has("checkGlErrors");
      boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has("demo");
      String ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxxxxxxx);
      Gson ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new GsonBuilder().registerTypeAdapter(PropertyMap.class, new Serializer()).create();
      PropertyMap ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (PropertyMap)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.fromJson(
         (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxxxxxxxxxx), PropertyMap.class
      );
      PropertyMap ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (PropertyMap)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.fromJson(
         (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxxxxxxxxxxxxxx), PropertyMap.class
      );
      File ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (File)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxx);
      File ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has(☃xxxx)
         ? (File)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxx)
         : new File(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, "assets/");
      File ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has(☃xxxxx)
         ? (File)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xxxxx)
         : new File(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, "resourcepacks/");
      String ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has(☃xxxxxxxxxxx)
         ? (String)☃xxxxxxxxxxx.value(☃xxxxxxxxxxxxxxxxxxxxx)
         : (String)☃xxxxxxxxxx.value(☃xxxxxxxxxxxxxxxxxxxxx);
      String ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.has(☃xxxxxxxxxxxxxxxxxx)
         ? (String)☃xxxxxxxxxxxxxxxxxx.value(☃xxxxxxxxxxxxxxxxxxxxx)
         : null;
      String ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (String)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃x);
      Integer ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (Integer)☃xxxxxxxxxxxxxxxxxxxxx.valueOf(☃xx);
      avm ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new avm(
         (String)☃xxxxxxxxxx.value(☃xxxxxxxxxxxxxxxxxxxxx),
         ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
         (String)☃xxxxxxxxxxxx.value(☃xxxxxxxxxxxxxxxxxxxxx),
         (String)☃xxxxxxxxxxxxxxxxxxx.value(☃xxxxxxxxxxxxxxxxxxxxx)
      );
      bao ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new bao(
         new bao.e(
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx
         ),
         new bao.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx),
         new bao.b(
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
         ),
         new bao.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx),
         new bao.d(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
      );
      Runtime.getRuntime().addShutdownHook(new Thread("Client Shutdown Thread") {
         @Override
         public void run() {
            ave.H();
         }
      });
      Thread.currentThread().setName("Client thread");
      new ave(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).a();
   }

   private static boolean a(String var0) {
      return ☃ != null && !☃.isEmpty();
   }
}
