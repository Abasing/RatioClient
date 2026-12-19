import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bho {
   private static final Logger a = LogManager.getLogger();
   private static final ThreadFactory b = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
   private final List<bhp> c = Lists.newArrayList();
   private final BlockingQueue<bhn> d = Queues.newArrayBlockingQueue(100);
   private final BlockingQueue<bfg> e = Queues.newArrayBlockingQueue(5);
   private final bfe f = new bfe();
   private final bfz g = new bfz();
   private final Queue<ListenableFutureTask<?>> h = Queues.newArrayDeque();
   private final bhp i;

   public bho() {
      for (int ☃ = 0; ☃ < 2; ☃++) {
         bhp ☃x = new bhp(this);
         Thread ☃xx = b.newThread(☃x);
         ☃xx.start();
         this.c.add(☃x);
      }

      for (int ☃ = 0; ☃ < 5; ☃++) {
         this.e.add(new bfg());
      }

      this.i = new bhp(this, new bfg());
   }

   public String a() {
      return String.format("pC: %03d, pU: %1d, aB: %1d", this.d.size(), this.h.size(), this.e.size());
   }

   public boolean a(long var1) {
      boolean ☃ = false;

      long ☃x;
      do {
         boolean ☃xx = false;
         synchronized (this.h) {
            if (!this.h.isEmpty()) {
               this.h.poll().run();
               ☃xx = true;
               ☃ = true;
            }
         }

         if (☃ == 0L || !☃xx) {
            break;
         }

         ☃x = ☃ - System.nanoTime();
      } while (☃x >= 0L);

      return ☃;
   }

   public boolean a(bht var1) {
      ☃.c().lock();

      boolean var4;
      try {
         final bhn ☃ = ☃.d();
         ☃.a(new Runnable() {
            @Override
            public void run() {
               bho.this.d.remove(☃);
            }
         });
         boolean ☃x = this.d.offer(☃);
         if (!☃x) {
            ☃.e();
         }

         var4 = ☃x;
      } finally {
         ☃.c().unlock();
      }

      return var4;
   }

   public boolean b(bht var1) {
      ☃.c().lock();

      boolean var3;
      try {
         bhn ☃ = ☃.d();

         try {
            this.i.a(☃);
         } catch (InterruptedException var7) {
         }

         var3 = true;
      } finally {
         ☃.c().unlock();
      }

      return var3;
   }

   public void b() {
      this.e();

      while (this.a(0L)) {
      }

      List<bfg> ☃ = Lists.newArrayList();

      while (☃.size() != 5) {
         try {
            ☃.add(this.c());
         } catch (InterruptedException var3) {
         }
      }

      this.e.addAll(☃);
   }

   public void a(bfg var1) {
      this.e.add(☃);
   }

   public bfg c() throws InterruptedException {
      return this.e.take();
   }

   public bhn d() throws InterruptedException {
      return this.d.take();
   }

   public boolean c(bht var1) {
      ☃.c().lock();

      boolean var3;
      try {
         final bhn ☃ = ☃.e();
         if (☃ == null) {
            return true;
         }

         ☃.a(new Runnable() {
            @Override
            public void run() {
               bho.this.d.remove(☃);
            }
         });
         var3 = this.d.offer(☃);
      } finally {
         ☃.c().unlock();
      }

      return var3;
   }

   public ListenableFuture<Object> a(final adf var1, final bfd var2, final bht var3, final bhq var4) {
      if (ave.A().aJ()) {
         if (bqs.f()) {
            this.a(☃, ☃.b(☃.ordinal()));
         } else {
            this.a(☃, ((bhs)☃).a(☃, ☃), ☃);
         }

         ☃.c(0.0, 0.0, 0.0);
         return Futures.immediateFuture(null);
      } else {
         ListenableFutureTask<Object> ☃ = ListenableFutureTask.create(new Runnable() {
            @Override
            public void run() {
               bho.this.a(☃, ☃, ☃, ☃);
            }
         }, null);
         synchronized (this.h) {
            this.h.add(☃);
            return ☃;
         }
      }
   }

   private void a(bfd var1, int var2, bht var3) {
      GL11.glNewList(☃, 4864);
      bfl.E();
      ☃.f();
      this.f.a(☃);
      bfl.F();
      GL11.glEndList();
   }

   private void a(bfd var1, bmt var2) {
      this.g.a(☃);
      this.g.a(☃);
   }

   public void e() {
      while (!this.d.isEmpty()) {
         bhn ☃ = this.d.poll();
         if (☃ != null) {
            ☃.e();
         }
      }
   }
}
