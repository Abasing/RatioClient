import java.io.IOException;
import java.util.EnumSet;
import java.util.Set;

public class fi implements ff<fj> {
   private double a;
   private double b;
   private double c;
   private float d;
   private float e;
   private Set<fi.a> f;

   public fi() {
   }

   public fi(double var1, double var3, double var5, float var7, float var8, Set<fi.a> var9) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readDouble();
      this.b = snowman.readDouble();
      this.c = snowman.readDouble();
      this.d = snowman.readFloat();
      this.e = snowman.readFloat();
      this.f = fi.a.a(snowman.readUnsignedByte());
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeDouble(this.a);
      snowman.writeDouble(this.b);
      snowman.writeDouble(this.c);
      snowman.writeFloat(this.d);
      snowman.writeFloat(this.e);
      snowman.writeByte(fi.a.a(this.f));
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public double a() {
      return this.a;
   }

   public double b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public float d() {
      return this.d;
   }

   public float e() {
      return this.e;
   }

   public Set<fi.a> f() {
      return this.f;
   }

   public static enum a {
      a(0),
      b(1),
      c(2),
      d(3),
      e(4);

      private int f;

      private a(int var3) {
         this.f = snowman;
      }

      private int a() {
         return 1 << this.f;
      }

      private boolean b(int var1) {
         return (snowman & this.a()) == this.a();
      }

      public static Set<fi.a> a(int var0) {
         Set<fi.a> snowman = EnumSet.noneOf(fi.a.class);

         for (fi.a snowmanx : values()) {
            if (snowmanx.b(snowman)) {
               snowman.add(snowmanx);
            }
         }

         return snowman;
      }

      public static int a(Set<fi.a> var0) {
         int snowman = 0;

         for (fi.a snowmanx : snowman) {
            snowman |= snowmanx.a();
         }

         return snowman;
      }
   }
}
