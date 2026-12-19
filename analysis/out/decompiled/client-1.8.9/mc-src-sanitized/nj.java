import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class nj {
   public static final ListeningExecutorService a = MoreExecutors.listeningDecorator(
      Executors.newCachedThreadPool(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Downloader %d").build())
   );
   private static final AtomicInteger b = new AtomicInteger(0);
   private static final Logger c = LogManager.getLogger();

   public static String a(Map<String, Object> var0) {
      StringBuilder snowman = new StringBuilder();

      for (Entry<String, Object> snowmanx : snowman.entrySet()) {
         if (snowman.length() > 0) {
            snowman.append('&');
         }

         try {
            snowman.append(URLEncoder.encode(snowmanx.getKey(), "UTF-8"));
         } catch (UnsupportedEncodingException var6) {
            var6.printStackTrace();
         }

         if (snowmanx.getValue() != null) {
            snowman.append('=');

            try {
               snowman.append(URLEncoder.encode(snowmanx.getValue().toString(), "UTF-8"));
            } catch (UnsupportedEncodingException var5) {
               var5.printStackTrace();
            }
         }
      }

      return snowman.toString();
   }

   public static String a(URL var0, Map<String, Object> var1, boolean var2) {
      return a(snowman, a(snowman), snowman);
   }

   private static String a(URL var0, String var1, boolean var2) {
      try {
         Proxy snowman = MinecraftServer.N() == null ? null : MinecraftServer.N().ay();
         if (snowman == null) {
            snowman = Proxy.NO_PROXY;
         }

         HttpURLConnection snowmanx = (HttpURLConnection)snowman.openConnection(snowman);
         snowmanx.setRequestMethod("POST");
         snowmanx.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         snowmanx.setRequestProperty("Content-Length", "" + snowman.getBytes().length);
         snowmanx.setRequestProperty("Content-Language", "en-US");
         snowmanx.setUseCaches(false);
         snowmanx.setDoInput(true);
         snowmanx.setDoOutput(true);
         DataOutputStream snowmanxx = new DataOutputStream(snowmanx.getOutputStream());
         snowmanxx.writeBytes(snowman);
         snowmanxx.flush();
         snowmanxx.close();
         BufferedReader snowmanxxx = new BufferedReader(new InputStreamReader(snowmanx.getInputStream()));
         StringBuffer snowmanxxxx = new StringBuffer();

         String snowmanxxxxx;
         while ((snowmanxxxxx = snowmanxxx.readLine()) != null) {
            snowmanxxxx.append(snowmanxxxxx);
            snowmanxxxx.append('\r');
         }

         snowmanxxx.close();
         return snowmanxxxx.toString();
      } catch (Exception var9) {
         if (!snowman) {
            c.error("Could not post to " + snowman, var9);
         }

         return "";
      }
   }

   public static ListenableFuture<Object> a(final File var0, final String var1, final Map<String, String> var2, final int var3, final nu var4, final Proxy var5) {
      return a.submit(new Runnable() {
         @Override
         public void run() {
            HttpURLConnection snowman = null;
            InputStream snowmanx = null;
            OutputStream snowmanxx = null;
            if (snowman != null) {
               snowman.b("Downloading Resource Pack");
               snowman.c("Making Request...");
            }

            try {
               byte[] snowmanxxx = new byte[4096];
               URL snowmanxxxx = new URL(snowman);
               snowman = (HttpURLConnection)snowmanxxxx.openConnection(snowman);
               float snowmanxxxxx = 0.0F;
               float snowmanxxxxxx = snowman.entrySet().size();

               for (Entry<String, String> snowmanxxxxxxx : snowman.entrySet()) {
                  snowman.setRequestProperty(snowmanxxxxxxx.getKey(), snowmanxxxxxxx.getValue());
                  if (snowman != null) {
                     snowman.a((int)(++snowmanxxxxx / snowmanxxxxxx * 100.0F));
                  }
               }

               snowmanx = snowman.getInputStream();
               snowmanxxxxxx = snowman.getContentLength();
               int snowmanxxxxxxxx = snowman.getContentLength();
               if (snowman != null) {
                  snowman.c(String.format("Downloading file (%.2f MB)...", snowmanxxxxxx / 1000.0F / 1000.0F));
               }

               if (snowman.exists()) {
                  long snowmanxxxxxxxxx = snowman.length();
                  if (snowmanxxxxxxxxx == snowmanxxxxxxxx) {
                     if (snowman != null) {
                        snowman.a();
                     }

                     return;
                  }

                  nj.c.warn("Deleting " + snowman + " as it does not match what we currently have (" + snowmanxxxxxxxx + " vs our " + snowmanxxxxxxxxx + ").");
                  FileUtils.deleteQuietly(snowman);
               } else if (snowman.getParentFile() != null) {
                  snowman.getParentFile().mkdirs();
               }

               snowmanxx = new DataOutputStream(new FileOutputStream(snowman));
               if (snowman > 0 && snowmanxxxxxx > snowman) {
                  if (snowman != null) {
                     snowman.a();
                  }

                  throw new IOException("Filesize is bigger than maximum allowed (file is " + snowmanxxxxx + ", limit is " + snowman + ")");
               }

               int snowmanxxxxxxxxx = 0;

               while (true) {
                  if ((snowmanxxxxxxxxx = snowmanx.read(snowmanxxx)) < 0) {
                     if (snowman != null) {
                        snowman.a();
                     }

                     return;
                  }

                  snowmanxxxxx += snowmanxxxxxxxxx;
                  if (snowman != null) {
                     snowman.a((int)(snowmanxxxxx / snowmanxxxxxx * 100.0F));
                  }

                  if (snowman > 0 && snowmanxxxxx > snowman) {
                     if (snowman != null) {
                        snowman.a();
                     }

                     throw new IOException("Filesize was bigger than maximum allowed (got >= " + snowmanxxxxx + ", limit was " + snowman + ")");
                  }

                  if (Thread.interrupted()) {
                     nj.c.error("INTERRUPTED");
                     if (snowman != null) {
                        snowman.a();
                     }
                     break;
                  }

                  snowmanxx.write(snowmanxxx, 0, snowmanxxxxxxxxx);
               }
            } catch (Throwable var16) {
               var16.printStackTrace();
               if (snowman != null) {
                  InputStream snowmanxxx = snowman.getErrorStream();

                  try {
                     nj.c.error(IOUtils.toString(snowmanxxx));
                  } catch (IOException var15) {
                     var15.printStackTrace();
                  }
               }

               if (snowman != null) {
                  snowman.a();
               }

               return;
            } finally {
               IOUtils.closeQuietly(snowmanx);
               IOUtils.closeQuietly(snowmanxx);
            }
         }
      });
   }

   public static int a() throws IOException {
      ServerSocket snowman = null;
      int snowmanx = -1;

      try {
         snowman = new ServerSocket(0);
         snowmanx = snowman.getLocalPort();
      } finally {
         try {
            if (snowman != null) {
               snowman.close();
            }
         } catch (IOException var8) {
         }
      }

      return snowmanx;
   }

   public static String a(URL var0) throws IOException {
      HttpURLConnection snowman = (HttpURLConnection)snowman.openConnection();
      snowman.setRequestMethod("GET");
      BufferedReader snowmanx = new BufferedReader(new InputStreamReader(snowman.getInputStream()));
      StringBuilder snowmanxx = new StringBuilder();

      String snowmanxxx;
      while ((snowmanxxx = snowmanx.readLine()) != null) {
         snowmanxx.append(snowmanxxx);
         snowmanxx.append('\r');
      }

      snowmanx.close();
      return snowmanxx.toString();
   }
}
