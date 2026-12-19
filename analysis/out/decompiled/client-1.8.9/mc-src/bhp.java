import com.google.common.collect.Lists;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bhp implements Runnable {
   private static final Logger a = LogManager.getLogger();
   private final bho b;
   private final bfg c;

   public bhp(bho var1) {
      this(☃, null);
   }

   public bhp(bho var1, bfg var2) {
      this.b = ☃;
      this.c = ☃;
   }

   @Override
   public void run() {
      while (true) {
         try {
            this.a(this.b.d());
         } catch (InterruptedException var3) {
            a.debug("Stopping due to interrupt");
            return;
         } catch (Throwable var4) {
            b ☃ = b.a(var4, "Batching chunks");
            ave.A().a(ave.A().b(☃));
            return;
         }
      }
   }

   protected void a(final bhn var1) throws InterruptedException {
      ☃.f().lock();

      try {
         if (☃.a() != bhn.a.a) {
            if (!☃.h()) {
               a.warn("Chunk render task was " + ☃.a() + " when I expected it to be pending; ignoring task");
            }

            return;
         }

         ☃.a(bhn.a.b);
      } finally {
         ☃.f().unlock();
      }

      pk ☃ = ave.A().ac();
      if (☃ == null) {
         ☃.e();
      } else {
         ☃.a(this.b());
         float ☃x = (float)☃.s;
         float ☃xx = (float)☃.t + ☃.aS();
         float ☃xxx = (float)☃.u;
         bhn.b ☃xxxx = ☃.g();
         if (☃xxxx == bhn.b.a) {
            ☃.b().b(☃x, ☃xx, ☃xxx, ☃);
         } else if (☃xxxx == bhn.b.b) {
            ☃.b().a(☃x, ☃xx, ☃xxx, ☃);
         }

         ☃.f().lock();

         try {
            if (☃.a() != bhn.a.b) {
               if (!☃.h()) {
                  a.warn("Chunk render task was " + ☃.a() + " when I expected it to be compiling; aborting task");
               }

               this.b(☃);
               return;
            }

            ☃.a(bhn.a.c);
         } finally {
            ☃.f().unlock();
         }

         final bhq var7 = ☃.c();
         ArrayList var8 = Lists.newArrayList();
         if (☃xxxx == bhn.b.a) {
            for (adf ☃xxxxx : adf.values()) {
               if (var7.d(☃xxxxx)) {
                  var8.add(this.b.a(☃xxxxx, ☃.d().a(☃xxxxx), ☃.b(), var7));
               }
            }
         } else if (☃xxxx == bhn.b.b) {
            var8.add(this.b.a(adf.d, ☃.d().a(adf.d), ☃.b(), var7));
         }

         final ListenableFuture<List<Object>> ☃xxxxxx = Futures.allAsList(var8);
         ☃.a(new Runnable() {
            @Override
            public void run() {
               ☃.cancel(false);
            }
         });
         Futures.addCallback(☃xxxxxx, new FutureCallback<List<Object>>() {
            public void a(List<Object> var1x) {
               bhp.this.b(☃);
               ☃.f().lock();

               label44: {
                  try {
                     if (☃.a() == bhn.a.c) {
                        ☃.a(bhn.a.d);
                        break label44;
                     }

                     if (!☃.h()) {
                        bhp.a.warn("Chunk render task was " + ☃.a() + " when I expected it to be uploading; aborting task");
                     }
                  } finally {
                     ☃.f().unlock();
                  }

                  return;
               }

               ☃.b().a(var7);
            }

            public void onFailure(Throwable var1x) {
               bhp.this.b(☃);
               if (!(☃ instanceof CancellationException) && !(☃ instanceof InterruptedException)) {
                  ave.A().a(b.a(☃, "Rendering chunk"));
               }
            }
         });
      }
   }

   private bfg b() throws InterruptedException {
      return this.c != null ? this.c : this.b.c();
   }

   private void b(bhn var1) {
      if (this.c == null) {
         this.b.a(☃.d());
      }
   }
}
