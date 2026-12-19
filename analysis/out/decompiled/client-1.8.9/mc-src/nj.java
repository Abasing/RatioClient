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
      StringBuilder ☃ = new StringBuilder();

      for (Entry<String, Object> ☃x : ☃.entrySet()) {
         if (☃.length() > 0) {
            ☃.append('&');
         }

         try {
            ☃.append(URLEncoder.encode(☃x.getKey(), "UTF-8"));
         } catch (UnsupportedEncodingException var6) {
            var6.printStackTrace();
         }

         if (☃x.getValue() != null) {
            ☃.append('=');

            try {
               ☃.append(URLEncoder.encode(☃x.getValue().toString(), "UTF-8"));
            } catch (UnsupportedEncodingException var5) {
               var5.printStackTrace();
            }
         }
      }

      return ☃.toString();
   }

   public static String a(URL var0, Map<String, Object> var1, boolean var2) {
      return a(☃, a(☃), ☃);
   }

   private static String a(URL var0, String var1, boolean var2) {
      try {
         Proxy ☃ = MinecraftServer.N() == null ? null : MinecraftServer.N().ay();
         if (☃ == null) {
            ☃ = Proxy.NO_PROXY;
         }

         HttpURLConnection ☃x = (HttpURLConnection)☃.openConnection(☃);
         ☃x.setRequestMethod("POST");
         ☃x.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         ☃x.setRequestProperty("Content-Length", "" + ☃.getBytes().length);
         ☃x.setRequestProperty("Content-Language", "en-US");
         ☃x.setUseCaches(false);
         ☃x.setDoInput(true);
         ☃x.setDoOutput(true);
         DataOutputStream ☃xx = new DataOutputStream(☃x.getOutputStream());
         ☃xx.writeBytes(☃);
         ☃xx.flush();
         ☃xx.close();
         BufferedReader ☃xxx = new BufferedReader(new InputStreamReader(☃x.getInputStream()));
         StringBuffer ☃xxxx = new StringBuffer();

         String ☃xxxxx;
         while ((☃xxxxx = ☃xxx.readLine()) != null) {
            ☃xxxx.append(☃xxxxx);
            ☃xxxx.append('\r');
         }

         ☃xxx.close();
         return ☃xxxx.toString();
      } catch (Exception var9) {
         if (!☃) {
            c.error("Could not post to " + ☃, var9);
         }

         return "";
      }
   }

   public static ListenableFuture<Object> a(final File var0, final String var1, final Map<String, String> var2, final int var3, final nu var4, final Proxy var5) {
      return a.submit(new Runnable() {
         @Override
         public void run() {
            HttpURLConnection ☃ = null;
            InputStream ☃x = null;
            OutputStream ☃xx = null;
            if (☃ != null) {
               ☃.b("Downloading Resource Pack");
               ☃.c("Making Request...");
            }

            try {
               byte[] ☃xxx = new byte[4096];
               URL ☃xxxx = new URL(☃);
               ☃ = (HttpURLConnection)☃xxxx.openConnection(☃);
               float ☃xxxxx = 0.0F;
               float ☃xxxxxx = ☃.entrySet().size();

               for (Entry<String, String> ☃xxxxxxx : ☃.entrySet()) {
                  ☃.setRequestProperty(☃xxxxxxx.getKey(), ☃xxxxxxx.getValue());
                  if (☃ != null) {
                     ☃.a((int)(++☃xxxxx / ☃xxxxxx * 100.0F));
                  }
               }

               ☃x = ☃.getInputStream();
               ☃xxxxxx = ☃.getContentLength();
               int ☃xxxxxxxx = ☃.getContentLength();
               if (☃ != null) {
                  ☃.c(String.format("Downloading file (%.2f MB)...", ☃xxxxxx / 1000.0F / 1000.0F));
               }

               if (☃.exists()) {
                  long ☃xxxxxxxxx = ☃.length();
                  if (☃xxxxxxxxx == ☃xxxxxxxx) {
                     if (☃ != null) {
                        ☃.a();
                     }

                     return;
                  }

                  nj.c.warn("Deleting " + ☃ + " as it does not match what we currently have (" + ☃xxxxxxxx + " vs our " + ☃xxxxxxxxx + ").");
                  FileUtils.deleteQuietly(☃);
               } else if (☃.getParentFile() != null) {
                  ☃.getParentFile().mkdirs();
               }

               ☃xx = new DataOutputStream(new FileOutputStream(☃));
               if (☃ > 0 && ☃xxxxxx > ☃) {
                  if (☃ != null) {
                     ☃.a();
                  }

                  throw new IOException("Filesize is bigger than maximum allowed (file is " + ☃xxxxx + ", limit is " + ☃ + ")");
               }

               int ☃xxxxxxxxx = 0;

               while (true) {
                  if ((☃xxxxxxxxx = ☃x.read(☃xxx)) < 0) {
                     if (☃ != null) {
                        ☃.a();
                     }

                     return;
                  }

                  ☃xxxxx += ☃xxxxxxxxx;
                  if (☃ != null) {
                     ☃.a((int)(☃xxxxx / ☃xxxxxx * 100.0F));
                  }

                  if (☃ > 0 && ☃xxxxx > ☃) {
                     if (☃ != null) {
                        ☃.a();
                     }

                     throw new IOException("Filesize was bigger than maximum allowed (got >= " + ☃xxxxx + ", limit was " + ☃ + ")");
                  }

                  if (Thread.interrupted()) {
                     nj.c.error("INTERRUPTED");
                     if (☃ != null) {
                        ☃.a();
                     }
                     break;
                  }

                  ☃xx.write(☃xxx, 0, ☃xxxxxxxxx);
               }
            } catch (Throwable var16) {
               var16.printStackTrace();
               if (☃ != null) {
                  InputStream ☃xxx = ☃.getErrorStream();

                  try {
                     nj.c.error(IOUtils.toString(☃xxx));
                  } catch (IOException var15) {
                     var15.printStackTrace();
                  }
               }

               if (☃ != null) {
                  ☃.a();
               }

               return;
            } finally {
               IOUtils.closeQuietly(☃x);
               IOUtils.closeQuietly(☃xx);
            }
         }
      });
   }

   public static int a() throws IOException {
      ServerSocket ☃ = null;
      int ☃x = -1;

      try {
         ☃ = new ServerSocket(0);
         ☃x = ☃.getLocalPort();
      } finally {
         try {
            if (☃ != null) {
               ☃.close();
            }
         } catch (IOException var8) {
         }
      }

      return ☃x;
   }

   public static String a(URL var0) throws IOException {
      HttpURLConnection ☃ = (HttpURLConnection)☃.openConnection();
      ☃.setRequestMethod("GET");
      BufferedReader ☃x = new BufferedReader(new InputStreamReader(☃.getInputStream()));
      StringBuilder ☃xx = new StringBuilder();

      String ☃xxx;
      while ((☃xxx = ☃x.readLine()) != null) {
         ☃xx.append(☃xxx);
         ☃xx.append('\r');
      }

      ☃x.close();
      return ☃xx.toString();
   }
}
