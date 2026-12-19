import java.io.IOException;

public class gv implements ff<fj> {
   protected int a;
   protected byte b;
   protected byte c;
   protected byte d;
   protected byte e;
   protected byte f;
   protected boolean g;
   protected boolean h;

   public gv() {
   }

   public gv(int var1) {
      this.a = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.e();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.b(this.a);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   @Override
   public String toString() {
      return "Entity_" + super.toString();
   }

   public pk a(adm var1) {
      return ☃.a(this.a);
   }

   public byte a() {
      return this.b;
   }

   public byte b() {
      return this.c;
   }

   public byte c() {
      return this.d;
   }

   public byte d() {
      return this.e;
   }

   public byte e() {
      return this.f;
   }

   public boolean f() {
      return this.h;
   }

   public boolean g() {
      return this.g;
   }

   public static class a extends gv {
      public a() {
      }

      public a(int var1, byte var2, byte var3, byte var4, boolean var5) {
         super(☃);
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
         this.g = ☃;
      }

      @Override
      public void a(em var1) throws IOException {
         super.a(☃);
         this.b = ☃.readByte();
         this.c = ☃.readByte();
         this.d = ☃.readByte();
         this.g = ☃.readBoolean();
      }

      @Override
      public void b(em var1) throws IOException {
         super.b(☃);
         ☃.writeByte(this.b);
         ☃.writeByte(this.c);
         ☃.writeByte(this.d);
         ☃.writeBoolean(this.g);
      }
   }

   public static class b extends gv {
      public b() {
         this.h = true;
      }

      public b(int var1, byte var2, byte var3, byte var4, byte var5, byte var6, boolean var7) {
         super(☃);
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
         this.f = ☃;
         this.g = ☃;
         this.h = true;
      }

      @Override
      public void a(em var1) throws IOException {
         super.a(☃);
         this.b = ☃.readByte();
         this.c = ☃.readByte();
         this.d = ☃.readByte();
         this.e = ☃.readByte();
         this.f = ☃.readByte();
         this.g = ☃.readBoolean();
      }

      @Override
      public void b(em var1) throws IOException {
         super.b(☃);
         ☃.writeByte(this.b);
         ☃.writeByte(this.c);
         ☃.writeByte(this.d);
         ☃.writeByte(this.e);
         ☃.writeByte(this.f);
         ☃.writeBoolean(this.g);
      }
   }

   public static class c extends gv {
      public c() {
         this.h = true;
      }

      public c(int var1, byte var2, byte var3, boolean var4) {
         super(☃);
         this.e = ☃;
         this.f = ☃;
         this.h = true;
         this.g = ☃;
      }

      @Override
      public void a(em var1) throws IOException {
         super.a(☃);
         this.e = ☃.readByte();
         this.f = ☃.readByte();
         this.g = ☃.readBoolean();
      }

      @Override
      public void b(em var1) throws IOException {
         super.b(☃);
         ☃.writeByte(this.e);
         ☃.writeByte(this.f);
         ☃.writeBoolean(this.g);
      }
   }
}
