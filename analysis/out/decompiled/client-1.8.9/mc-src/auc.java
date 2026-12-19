import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;

public class auc implements Runnable {
   private static final auc a = new auc();
   private List<aud> b = Collections.synchronizedList(Lists.newArrayList());
   private volatile long c;
   private volatile long d;
   private volatile boolean e;

   private auc() {
      Thread ☃ = new Thread(this, "File IO Thread");
      ☃.setPriority(1);
      ☃.start();
   }

   public static auc a() {
      return a;
   }

   @Override
   public void run() {
      while (true) {
         this.c();
      }
   }

   private void c() {
      for (int ☃ = 0; ☃ < this.b.size(); ☃++) {
         aud ☃x = this.b.get(☃);
         boolean ☃xx = ☃x.c();
         if (!☃xx) {
            this.b.remove(☃--);
            this.d++;
         }

         try {
            Thread.sleep(this.e ? 0L : 10L);
         } catch (InterruptedException var6) {
            var6.printStackTrace();
         }
      }

      if (this.b.isEmpty()) {
         try {
            Thread.sleep(25L);
         } catch (InterruptedException var5) {
            var5.printStackTrace();
         }
      }
   }

   public void a(aud var1) {
      if (!this.b.contains(☃)) {
         this.c++;
         this.b.add(☃);
      }
   }

   public void b() throws InterruptedException {
      this.e = true;

      while (this.c != this.d) {
         Thread.sleep(10L);
      }

      this.e = false;
   }
}
