import java.io.IOException;

public class ip implements ff<ic> {
   protected double a;
   protected double b;
   protected double c;
   protected float d;
   protected float e;
   protected boolean f;
   protected boolean g;
   protected boolean h;

   public ip() {
   }

   public ip(boolean var1) {
      this.f = ☃;
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.f = ☃.readUnsignedByte() != 0;
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.f ? 1 : 0);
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

   public boolean f() {
      return this.f;
   }

   public boolean g() {
      return this.g;
   }

   public boolean h() {
      return this.h;
   }

   public void a(boolean var1) {
      this.g = ☃;
   }

   public static class a extends ip {
      public a() {
         this.g = true;
      }

      public a(double var1, double var3, double var5, boolean var7) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.f = ☃;
         this.g = true;
      }

      @Override
      public void a(em var1) throws IOException {
         this.a = ☃.readDouble();
         this.b = ☃.readDouble();
         this.c = ☃.readDouble();
         super.a(☃);
      }

      @Override
      public void b(em var1) throws IOException {
         ☃.writeDouble(this.a);
         ☃.writeDouble(this.b);
         ☃.writeDouble(this.c);
         super.b(☃);
      }
   }

   public static class b extends ip {
      public b() {
         this.g = true;
         this.h = true;
      }

      public b(double var1, double var3, double var5, float var7, float var8, boolean var9) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
         this.f = ☃;
         this.h = true;
         this.g = true;
      }

      @Override
      public void a(em var1) throws IOException {
         this.a = ☃.readDouble();
         this.b = ☃.readDouble();
         this.c = ☃.readDouble();
         this.d = ☃.readFloat();
         this.e = ☃.readFloat();
         super.a(☃);
      }

      @Override
      public void b(em var1) throws IOException {
         ☃.writeDouble(this.a);
         ☃.writeDouble(this.b);
         ☃.writeDouble(this.c);
         ☃.writeFloat(this.d);
         ☃.writeFloat(this.e);
         super.b(☃);
      }
   }

   public static class c extends ip {
      public c() {
         this.h = true;
      }

      public c(float var1, float var2, boolean var3) {
         this.d = ☃;
         this.e = ☃;
         this.f = ☃;
         this.h = true;
      }

      @Override
      public void a(em var1) throws IOException {
         this.d = ☃.readFloat();
         this.e = ☃.readFloat();
         super.a(☃);
      }

      @Override
      public void b(em var1) throws IOException {
         ☃.writeFloat(this.d);
         ☃.writeFloat(this.e);
         super.b(☃);
      }
   }
}
