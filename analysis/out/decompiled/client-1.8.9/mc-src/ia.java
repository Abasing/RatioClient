import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class ia implements ff<fj> {
   private int a;
   private final List<ia.a> b = Lists.newArrayList();

   public ia() {
   }

   public ia(int var1, Collection<qc> var2) {
      this.a = ☃;

      for (qc ☃ : ☃) {
         this.b.add(new ia.a(☃.a().a(), ☃.b(), ☃.c()));
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.e();
      int ☃ = ☃.readInt();

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         String ☃xx = ☃.c(64);
         double ☃xxx = ☃.readDouble();
         List<qd> ☃xxxx = Lists.newArrayList();
         int ☃xxxxx = ☃.e();

         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxxx; ☃xxxxxx++) {
            UUID ☃xxxxxxx = ☃.g();
            ☃xxxx.add(new qd(☃xxxxxxx, "Unknown synced attribute modifier", ☃.readDouble(), ☃.readByte()));
         }

         this.b.add(new ia.a(☃xx, ☃xxx, ☃xxxx));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.b(this.a);
      ☃.writeInt(this.b.size());

      for (ia.a ☃ : this.b) {
         ☃.a(☃.a());
         ☃.writeDouble(☃.b());
         ☃.b(☃.c().size());

         for (qd ☃x : ☃.c()) {
            ☃.a(☃x.a());
            ☃.writeDouble(☃x.d());
            ☃.writeByte(☃x.c());
         }
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public int a() {
      return this.a;
   }

   public List<ia.a> b() {
      return this.b;
   }

   public class a {
      private final String b;
      private final double c;
      private final Collection<qd> d;

      public a(String var2, double var3, Collection<qd> var5) {
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
      }

      public String a() {
         return this.b;
      }

      public double b() {
         return this.c;
      }

      public Collection<qd> c() {
         return this.d;
      }
   }
}
