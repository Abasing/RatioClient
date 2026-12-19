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
      this.a = snowman;

      for (qc snowman : snowman) {
         this.b.add(new ia.a(snowman.a().a(), snowman.b(), snowman.c()));
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      int snowman = snowman.readInt();

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         String snowmanxx = snowman.c(64);
         double snowmanxxx = snowman.readDouble();
         List<qd> snowmanxxxx = Lists.newArrayList();
         int snowmanxxxxx = snowman.e();

         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxxx; snowmanxxxxxx++) {
            UUID snowmanxxxxxxx = snowman.g();
            snowmanxxxx.add(new qd(snowmanxxxxxxx, "Unknown synced attribute modifier", snowman.readDouble(), snowman.readByte()));
         }

         this.b.add(new ia.a(snowmanxx, snowmanxxx, snowmanxxxx));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeInt(this.b.size());

      for (ia.a snowman : this.b) {
         snowman.a(snowman.a());
         snowman.writeDouble(snowman.b());
         snowman.b(snowman.c().size());

         for (qd snowmanx : snowman.c()) {
            snowman.a(snowmanx.a());
            snowman.writeDouble(snowmanx.d());
            snowman.writeByte(snowmanx.c());
         }
      }
   }

   public void a(fj var1) {
      snowman.a(this);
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
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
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
