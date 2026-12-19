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
      this(snowman, null);
   }

   public bhp(bho var1, bfg var2) {
      this.b = snowman;
      this.c = snowman;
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
            b snowman = b.a(var4, "Batching chunks");
            ave.A().a(ave.A().b(snowman));
            return;
         }
      }
   }

   protected void a(final bhn var1) throws InterruptedException {
      snowman.f().lock();

      try {
         if (snowman.a() != bhn.a.a) {
            if (!snowman.h()) {
               a.warn("Chunk render task was " + snowman.a() + " when I expected it to be pending; ignoring task");
            }

            return;
         }

         snowman.a(bhn.a.b);
      } finally {
         snowman.f().unlock();
      }

      pk snowman = ave.A().ac();
      if (snowman == null) {
         snowman.e();
      } else {
         snowman.a(this.b());
         float snowmanx = (float)snowman.s;
         float snowmanxx = (float)snowman.t + snowman.aS();
         float snowmanxxx = (float)snowman.u;
         bhn.b snowmanxxxx = snowman.g();
         if (snowmanxxxx == bhn.b.a) {
            snowman.b().b(snowmanx, snowmanxx, snowmanxxx, snowman);
         } else if (snowmanxxxx == bhn.b.b) {
            snowman.b().a(snowmanx, snowmanxx, snowmanxxx, snowman);
         }

         snowman.f().lock();

         try {
            if (snowman.a() != bhn.a.b) {
               if (!snowman.h()) {
                  a.warn("Chunk render task was " + snowman.a() + " when I expected it to be compiling; aborting task");
               }

               this.b(snowman);
               return;
            }

            snowman.a(bhn.a.c);
         } finally {
            snowman.f().unlock();
         }

         final bhq var7 = snowman.c();
         ArrayList var8 = Lists.newArrayList();
         if (snowmanxxxx == bhn.b.a) {
            for (adf snowmanxxxxx : adf.values()) {
               if (var7.d(snowmanxxxxx)) {
                  var8.add(this.b.a(snowmanxxxxx, snowman.d().a(snowmanxxxxx), snowman.b(), var7));
               }
            }
         } else if (snowmanxxxx == bhn.b.b) {
            var8.add(this.b.a(adf.d, snowman.d().a(adf.d), snowman.b(), var7));
         }

         final ListenableFuture<List<Object>> snowmanxxxxxx = Futures.allAsList(var8);
         snowman.a(new Runnable() {
            @Override
            public void run() {
               snowman.cancel(false);
            }
         });
         Futures.addCallback(snowmanxxxxxx, new FutureCallback<List<Object>>() {
            public void a(List<Object> var1x) {
               bhp.this.b(snowman);
               snowman.f().lock();

               label44: {
                  try {
                     if (snowman.a() == bhn.a.c) {
                        snowman.a(bhn.a.d);
                        break label44;
                     }

                     if (!snowman.h()) {
                        bhp.a.warn("Chunk render task was " + snowman.a() + " when I expected it to be uploading; aborting task");
                     }
                  } finally {
                     snowman.f().unlock();
                  }

                  return;
               }

               snowman.b().a(var7);
            }

            public void onFailure(Throwable var1x) {
               bhp.this.b(snowman);
               if (!(snowman instanceof CancellationException) && !(snowman instanceof InterruptedException)) {
                  ave.A().a(b.a(snowman, "Rendering chunk"));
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
         this.b.a(snowman.d());
      }
   }
}
