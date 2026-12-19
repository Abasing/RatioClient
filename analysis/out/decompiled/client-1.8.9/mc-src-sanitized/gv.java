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
      this.a = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   @Override
   public String toString() {
      return "Entity_" + super.toString();
   }

   public pk a(adm var1) {
      return snowman.a(this.a);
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
         super(snowman);
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
         this.g = snowman;
      }

      @Override
      public void a(em var1) throws IOException {
         super.a(snowman);
         this.b = snowman.readByte();
         this.c = snowman.readByte();
         this.d = snowman.readByte();
         this.g = snowman.readBoolean();
      }

      @Override
      public void b(em var1) throws IOException {
         super.b(snowman);
         snowman.writeByte(this.b);
         snowman.writeByte(this.c);
         snowman.writeByte(this.d);
         snowman.writeBoolean(this.g);
      }
   }

   public static class b extends gv {
      public b() {
         this.h = true;
      }

      public b(int var1, byte var2, byte var3, byte var4, byte var5, byte var6, boolean var7) {
         super(snowman);
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
         this.h = true;
      }

      @Override
      public void a(em var1) throws IOException {
         super.a(snowman);
         this.b = snowman.readByte();
         this.c = snowman.readByte();
         this.d = snowman.readByte();
         this.e = snowman.readByte();
         this.f = snowman.readByte();
         this.g = snowman.readBoolean();
      }

      @Override
      public void b(em var1) throws IOException {
         super.b(snowman);
         snowman.writeByte(this.b);
         snowman.writeByte(this.c);
         snowman.writeByte(this.d);
         snowman.writeByte(this.e);
         snowman.writeByte(this.f);
         snowman.writeBoolean(this.g);
      }
   }

   public static class c extends gv {
      public c() {
         this.h = true;
      }

      public c(int var1, byte var2, byte var3, boolean var4) {
         super(snowman);
         this.e = snowman;
         this.f = snowman;
         this.h = true;
         this.g = snowman;
      }

      @Override
      public void a(em var1) throws IOException {
         super.a(snowman);
         this.e = snowman.readByte();
         this.f = snowman.readByte();
         this.g = snowman.readBoolean();
      }

      @Override
      public void b(em var1) throws IOException {
         super.b(snowman);
         snowman.writeByte(this.e);
         snowman.writeByte(this.f);
         snowman.writeBoolean(this.g);
      }
   }
}
