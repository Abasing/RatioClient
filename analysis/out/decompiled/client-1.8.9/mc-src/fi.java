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
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.f = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readDouble();
      this.b = ☃.readDouble();
      this.c = ☃.readDouble();
      this.d = ☃.readFloat();
      this.e = ☃.readFloat();
      this.f = fi.a.a(☃.readUnsignedByte());
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeDouble(this.a);
      ☃.writeDouble(this.b);
      ☃.writeDouble(this.c);
      ☃.writeFloat(this.d);
      ☃.writeFloat(this.e);
      ☃.writeByte(fi.a.a(this.f));
   }

   public void a(fj var1) {
      ☃.a(this);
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
         this.f = ☃;
      }

      private int a() {
         return 1 << this.f;
      }

      private boolean b(int var1) {
         return (☃ & this.a()) == this.a();
      }

      public static Set<fi.a> a(int var0) {
         Set<fi.a> ☃ = EnumSet.noneOf(fi.a.class);

         for (fi.a ☃x : values()) {
            if (☃x.b(☃)) {
               ☃.add(☃x);
            }
         }

         return ☃;
      }

      public static int a(Set<fi.a> var0) {
         int ☃ = 0;

         for (fi.a ☃x : ☃) {
            ☃ |= ☃x.a();
         }

         return ☃;
      }
   }
}
