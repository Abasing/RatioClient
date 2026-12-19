import java.io.IOException;
import java.util.Collection;

public class gu implements ff<fj> {
   private int a;
   private byte b;
   private atf[] c;
   private int d;
   private int e;
   private int f;
   private int g;
   private byte[] h;

   public gu() {
   }

   public gu(int var1, byte var2, Collection<atf> var3, byte[] var4, int var5, int var6, int var7, int var8) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman.toArray(new atf[snowman.size()]);
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
      this.h = new byte[snowman * snowman];

      for (int snowman = 0; snowman < snowman; snowman++) {
         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            this.h[snowman + snowmanx * snowman] = snowman[snowman + snowman + (snowman + snowmanx) * 128];
         }
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.readByte();
      this.c = new atf[snowman.e()];

      for (int snowman = 0; snowman < this.c.length; snowman++) {
         short snowmanx = snowman.readByte();
         this.c[snowman] = new atf((byte)(snowmanx >> 4 & 15), snowman.readByte(), snowman.readByte(), (byte)(snowmanx & 15));
      }

      this.f = snowman.readUnsignedByte();
      if (this.f > 0) {
         this.g = snowman.readUnsignedByte();
         this.d = snowman.readUnsignedByte();
         this.e = snowman.readUnsignedByte();
         this.h = snowman.a();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeByte(this.b);
      snowman.b(this.c.length);

      for (atf snowman : this.c) {
         snowman.writeByte((snowman.a() & 15) << 4 | snowman.d() & 15);
         snowman.writeByte(snowman.b());
         snowman.writeByte(snowman.c());
      }

      snowman.writeByte(this.f);
      if (this.f > 0) {
         snowman.writeByte(this.g);
         snowman.writeByte(this.d);
         snowman.writeByte(this.e);
         snowman.a(this.h);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public void a(atg var1) {
      snowman.e = this.b;
      snowman.h.clear();

      for (int snowman = 0; snowman < this.c.length; snowman++) {
         atf snowmanx = this.c[snowman];
         snowman.h.put("icon-" + snowman, snowmanx);
      }

      for (int snowman = 0; snowman < this.f; snowman++) {
         for (int snowmanx = 0; snowmanx < this.g; snowmanx++) {
            snowman.f[this.d + snowman + (this.e + snowmanx) * 128] = this.h[snowman + snowmanx * this.f];
         }
      }
   }
}
