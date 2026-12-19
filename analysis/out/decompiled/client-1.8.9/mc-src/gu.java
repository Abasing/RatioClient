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
      this.a = ☃;
      this.b = ☃;
      this.c = ☃.toArray(new atf[☃.size()]);
      this.d = ☃;
      this.e = ☃;
      this.f = ☃;
      this.g = ☃;
      this.h = new byte[☃ * ☃];

      for (int ☃ = 0; ☃ < ☃; ☃++) {
         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            this.h[☃ + ☃x * ☃] = ☃[☃ + ☃ + (☃ + ☃x) * 128];
         }
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.e();
      this.b = ☃.readByte();
      this.c = new atf[☃.e()];

      for (int ☃ = 0; ☃ < this.c.length; ☃++) {
         short ☃x = ☃.readByte();
         this.c[☃] = new atf((byte)(☃x >> 4 & 15), ☃.readByte(), ☃.readByte(), (byte)(☃x & 15));
      }

      this.f = ☃.readUnsignedByte();
      if (this.f > 0) {
         this.g = ☃.readUnsignedByte();
         this.d = ☃.readUnsignedByte();
         this.e = ☃.readUnsignedByte();
         this.h = ☃.a();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.b(this.a);
      ☃.writeByte(this.b);
      ☃.b(this.c.length);

      for (atf ☃ : this.c) {
         ☃.writeByte((☃.a() & 15) << 4 | ☃.d() & 15);
         ☃.writeByte(☃.b());
         ☃.writeByte(☃.c());
      }

      ☃.writeByte(this.f);
      if (this.f > 0) {
         ☃.writeByte(this.g);
         ☃.writeByte(this.d);
         ☃.writeByte(this.e);
         ☃.a(this.h);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public int a() {
      return this.a;
   }

   public void a(atg var1) {
      ☃.e = this.b;
      ☃.h.clear();

      for (int ☃ = 0; ☃ < this.c.length; ☃++) {
         atf ☃x = this.c[☃];
         ☃.h.put("icon-" + ☃, ☃x);
      }

      for (int ☃ = 0; ☃ < this.f; ☃++) {
         for (int ☃x = 0; ☃x < this.g; ☃x++) {
            ☃.f[this.d + ☃ + (this.e + ☃x) * 128] = this.h[☃ + ☃x * this.f];
         }
      }
   }
}
