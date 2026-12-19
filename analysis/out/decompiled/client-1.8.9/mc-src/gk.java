import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;

public class gk implements ff<fj> {
   private double a;
   private double b;
   private double c;
   private float d;
   private List<cj> e;
   private float f;
   private float g;
   private float h;

   public gk() {
   }

   public gk(double var1, double var3, double var5, float var7, List<cj> var8, aui var9) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = Lists.newArrayList(☃);
      if (☃ != null) {
         this.f = (float)☃.a;
         this.g = (float)☃.b;
         this.h = (float)☃.c;
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readFloat();
      this.b = ☃.readFloat();
      this.c = ☃.readFloat();
      this.d = ☃.readFloat();
      int ☃ = ☃.readInt();
      this.e = Lists.newArrayListWithCapacity(☃);
      int ☃x = (int)this.a;
      int ☃xx = (int)this.b;
      int ☃xxx = (int)this.c;

      for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
         int ☃xxxxx = ☃.readByte() + ☃x;
         int ☃xxxxxx = ☃.readByte() + ☃xx;
         int ☃xxxxxxx = ☃.readByte() + ☃xxx;
         this.e.add(new cj(☃xxxxx, ☃xxxxxx, ☃xxxxxxx));
      }

      this.f = ☃.readFloat();
      this.g = ☃.readFloat();
      this.h = ☃.readFloat();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeFloat((float)this.a);
      ☃.writeFloat((float)this.b);
      ☃.writeFloat((float)this.c);
      ☃.writeFloat(this.d);
      ☃.writeInt(this.e.size());
      int ☃ = (int)this.a;
      int ☃x = (int)this.b;
      int ☃xx = (int)this.c;

      for (cj ☃xxx : this.e) {
         int ☃xxxx = ☃xxx.n() - ☃;
         int ☃xxxxx = ☃xxx.o() - ☃x;
         int ☃xxxxxx = ☃xxx.p() - ☃xx;
         ☃.writeByte(☃xxxx);
         ☃.writeByte(☃xxxxx);
         ☃.writeByte(☃xxxxxx);
      }

      ☃.writeFloat(this.f);
      ☃.writeFloat(this.g);
      ☃.writeFloat(this.h);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public float a() {
      return this.f;
   }

   public float b() {
      return this.g;
   }

   public float c() {
      return this.h;
   }

   public double d() {
      return this.a;
   }

   public double e() {
      return this.b;
   }

   public double f() {
      return this.c;
   }

   public float g() {
      return this.d;
   }

   public List<cj> h() {
      return this.e;
   }
}
