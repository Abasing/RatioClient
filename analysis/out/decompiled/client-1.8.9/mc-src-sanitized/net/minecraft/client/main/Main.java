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
      OptionParser snowman = new OptionParser();
      snowman.allowsUnrecognizedOptions();
      snowman.accepts("demo");
      snowman.accepts("fullscreen");
      snowman.accepts("checkGlErrors");
      OptionSpec<String> snowmanx = snowman.accepts("server").withRequiredArg();
      OptionSpec<Integer> snowmanxx = snowman.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo(25565, new Integer[0]);
      OptionSpec<File> snowmanxxx = snowman.accepts("gameDir").withRequiredArg().ofType(File.class).defaultsTo(new File("."), new File[0]);
      OptionSpec<File> snowmanxxxx = snowman.accepts("assetsDir").withRequiredArg().ofType(File.class);
      OptionSpec<File> snowmanxxxxx = snowman.accepts("resourcePackDir").withRequiredArg().ofType(File.class);
      OptionSpec<String> snowmanxxxxxx = snowman.accepts("proxyHost").withRequiredArg();
      OptionSpec<Integer> snowmanxxxxxxx = snowman.accepts("proxyPort").withRequiredArg().defaultsTo("8080", new String[0]).ofType(Integer.class);
      OptionSpec<String> snowmanxxxxxxxx = snowman.accepts("proxyUser").withRequiredArg();
      OptionSpec<String> snowmanxxxxxxxxx = snowman.accepts("proxyPass").withRequiredArg();
      OptionSpec<String> snowmanxxxxxxxxxx = snowman.accepts("username").withRequiredArg().defaultsTo("Player" + ave.J() % 1000L, new String[0]);
      OptionSpec<String> snowmanxxxxxxxxxxx = snowman.accepts("uuid").withRequiredArg();
      OptionSpec<String> snowmanxxxxxxxxxxxx = snowman.accepts("accessToken").withRequiredArg().required();
      OptionSpec<String> snowmanxxxxxxxxxxxxx = snowman.accepts("version").withRequiredArg().required();
      OptionSpec<Integer> snowmanxxxxxxxxxxxxxx = snowman.accepts("width").withRequiredArg().ofType(Integer.class).defaultsTo(854, new Integer[0]);
      OptionSpec<Integer> snowmanxxxxxxxxxxxxxxx = snowman.accepts("height").withRequiredArg().ofType(Integer.class).defaultsTo(480, new Integer[0]);
      OptionSpec<String> snowmanxxxxxxxxxxxxxxxx = snowman.accepts("userProperties").withRequiredArg().defaultsTo("{}", new String[0]);
      OptionSpec<String> snowmanxxxxxxxxxxxxxxxxx = snowman.accepts("profileProperties").withRequiredArg().defaultsTo("{}", new String[0]);
      OptionSpec<String> snowmanxxxxxxxxxxxxxxxxxx = snowman.accepts("assetIndex").withRequiredArg();
      OptionSpec<String> snowmanxxxxxxxxxxxxxxxxxxx = snowman.accepts("userType").withRequiredArg().defaultsTo("legacy", new String[0]);
      OptionSpec<String> snowmanxxxxxxxxxxxxxxxxxxxx = snowman.nonOptions();
      OptionSet snowmanxxxxxxxxxxxxxxxxxxxxx = snowman.parse(snowman);
      List<String> snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.valuesOf(snowmanxxxxxxxxxxxxxxxxxxxx);
      if (!snowmanxxxxxxxxxxxxxxxxxxxxxx.isEmpty()) {
         System.out.println("Completely ignored arguments: " + snowmanxxxxxxxxxxxxxxxxxxxxxx);
      }

      String snowmanxxxxxxxxxxxxxxxxxxxxxxx = (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxx);
      Proxy snowmanxxxxxxxxxxxxxxxxxxxxxxxx = Proxy.NO_PROXY;
      if (snowmanxxxxxxxxxxxxxxxxxxxxxxx != null) {
         try {
            snowmanxxxxxxxxxxxxxxxxxxxxxxxx = new Proxy(
               Type.SOCKS, new InetSocketAddress(snowmanxxxxxxxxxxxxxxxxxxxxxxx, (Integer)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxx))
            );
         } catch (Exception var46) {
         }
      }

      final String snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxx);
      final String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxxx);
      if (!snowmanxxxxxxxxxxxxxxxxxxxxxxxx.equals(Proxy.NO_PROXY) && a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) && a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)) {
         Authenticator.setDefault(new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
               return new PasswordAuthentication(snowman, snowman.toCharArray());
            }
         });
      }

      int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = (Integer)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxxxxxxxx);
      int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (Integer)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxxxxxxxxx);
      boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has("fullscreen");
      boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has("checkGlErrors");
      boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has("demo");
      String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxxxxxxx);
      Gson snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new GsonBuilder().registerTypeAdapter(PropertyMap.class, new Serializer()).create();
      PropertyMap snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (PropertyMap)snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.fromJson(
         (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxxxxxxxxxx), PropertyMap.class
      );
      PropertyMap snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (PropertyMap)snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.fromJson(
         (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxxxxxxxxxxxxxx), PropertyMap.class
      );
      File snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (File)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxx);
      File snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has(snowmanxxxx)
         ? (File)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxx)
         : new File(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, "assets/");
      File snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has(snowmanxxxxx)
         ? (File)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxxxxx)
         : new File(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, "resourcepacks/");
      String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has(snowmanxxxxxxxxxxx)
         ? (String)snowmanxxxxxxxxxxx.value(snowmanxxxxxxxxxxxxxxxxxxxxx)
         : (String)snowmanxxxxxxxxxx.value(snowmanxxxxxxxxxxxxxxxxxxxxx);
      String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.has(snowmanxxxxxxxxxxxxxxxxxx)
         ? (String)snowmanxxxxxxxxxxxxxxxxxx.value(snowmanxxxxxxxxxxxxxxxxxxxxx)
         : null;
      String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (String)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanx);
      Integer snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (Integer)snowmanxxxxxxxxxxxxxxxxxxxxx.valueOf(snowmanxx);
      avm snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new avm(
         (String)snowmanxxxxxxxxxx.value(snowmanxxxxxxxxxxxxxxxxxxxxx),
         snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
         (String)snowmanxxxxxxxxxxxx.value(snowmanxxxxxxxxxxxxxxxxxxxxx),
         (String)snowmanxxxxxxxxxxxxxxxxxxx.value(snowmanxxxxxxxxxxxxxxxxxxxxx)
      );
      bao snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new bao(
         new bao.e(
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx
         ),
         new bao.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx),
         new bao.b(
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
         ),
         new bao.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx),
         new bao.d(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
      );
      Runtime.getRuntime().addShutdownHook(new Thread("Client Shutdown Thread") {
         @Override
         public void run() {
            ave.H();
         }
      });
      Thread.currentThread().setName("Client thread");
      new ave(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).a();
   }

   private static boolean a(String var0) {
      return snowman != null && !snowman.isEmpty();
   }
}
