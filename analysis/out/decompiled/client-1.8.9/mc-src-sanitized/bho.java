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
      for (int snowman = 0; snowman < 2; snowman++) {
         bhp snowmanx = new bhp(this);
         Thread snowmanxx = b.newThread(snowmanx);
         snowmanxx.start();
         this.c.add(snowmanx);
      }

      for (int snowman = 0; snowman < 5; snowman++) {
         this.e.add(new bfg());
      }

      this.i = new bhp(this, new bfg());
   }

   public String a() {
      return String.format("pC: %03d, pU: %1d, aB: %1d", this.d.size(), this.h.size(), this.e.size());
   }

   public boolean a(long var1) {
      boolean snowman = false;

      long snowmanx;
      do {
         boolean snowmanxx = false;
         synchronized (this.h) {
            if (!this.h.isEmpty()) {
               this.h.poll().run();
               snowmanxx = true;
               snowman = true;
            }
         }

         if (snowman == 0L || !snowmanxx) {
            break;
         }

         snowmanx = snowman - System.nanoTime();
      } while (snowmanx >= 0L);

      return snowman;
   }

   public boolean a(bht var1) {
      snowman.c().lock();

      boolean var4;
      try {
         final bhn snowman = snowman.d();
         snowman.a(new Runnable() {
            @Override
            public void run() {
               bho.this.d.remove(snowman);
            }
         });
         boolean snowmanx = this.d.offer(snowman);
         if (!snowmanx) {
            snowman.e();
         }

         var4 = snowmanx;
      } finally {
         snowman.c().unlock();
      }

      return var4;
   }

   public boolean b(bht var1) {
      snowman.c().lock();

      boolean var3;
      try {
         bhn snowman = snowman.d();

         try {
            this.i.a(snowman);
         } catch (InterruptedException var7) {
         }

         var3 = true;
      } finally {
         snowman.c().unlock();
      }

      return var3;
   }

   public void b() {
      this.e();

      while (this.a(0L)) {
      }

      List<bfg> snowman = Lists.newArrayList();

      while (snowman.size() != 5) {
         try {
            snowman.add(this.c());
         } catch (InterruptedException var3) {
         }
      }

      this.e.addAll(snowman);
   }

   public void a(bfg var1) {
      this.e.add(snowman);
   }

   public bfg c() throws InterruptedException {
      return this.e.take();
   }

   public bhn d() throws InterruptedException {
      return this.d.take();
   }

   public boolean c(bht var1) {
      snowman.c().lock();

      boolean var3;
      try {
         final bhn snowman = snowman.e();
         if (snowman == null) {
            return true;
         }

         snowman.a(new Runnable() {
            @Override
            public void run() {
               bho.this.d.remove(snowman);
            }
         });
         var3 = this.d.offer(snowman);
      } finally {
         snowman.c().unlock();
      }

      return var3;
   }

   public ListenableFuture<Object> a(final adf var1, final bfd var2, final bht var3, final bhq var4) {
      if (ave.A().aJ()) {
         if (bqs.f()) {
            this.a(snowman, snowman.b(snowman.ordinal()));
         } else {
            this.a(snowman, ((bhs)snowman).a(snowman, snowman), snowman);
         }

         snowman.c(0.0, 0.0, 0.0);
         return Futures.immediateFuture(null);
      } else {
         ListenableFutureTask<Object> snowman = ListenableFutureTask.create(new Runnable() {
            @Override
            public void run() {
               bho.this.a(snowman, snowman, snowman, snowman);
            }
         }, null);
         synchronized (this.h) {
            this.h.add(snowman);
            return snowman;
         }
      }
   }

   private void a(bfd var1, int var2, bht var3) {
      GL11.glNewList(snowman, 4864);
      bfl.E();
      snowman.f();
      this.f.a(snowman);
      bfl.F();
      GL11.glEndList();
   }

   private void a(bfd var1, bmt var2) {
      this.g.a(snowman);
      this.g.a(snowman);
   }

   public void e() {
      while (!this.d.isEmpty()) {
         bhn snowman = this.d.poll();
         if (snowman != null) {
            snowman.e();
         }
      }
   }
}
