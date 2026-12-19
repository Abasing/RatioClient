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
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = Lists.newArrayList(snowman);
      if (snowman != null) {
         this.f = (float)snowman.a;
         this.g = (float)snowman.b;
         this.h = (float)snowman.c;
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readFloat();
      this.b = snowman.readFloat();
      this.c = snowman.readFloat();
      this.d = snowman.readFloat();
      int snowman = snowman.readInt();
      this.e = Lists.newArrayListWithCapacity(snowman);
      int snowmanx = (int)this.a;
      int snowmanxx = (int)this.b;
      int snowmanxxx = (int)this.c;

      for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
         int snowmanxxxxx = snowman.readByte() + snowmanx;
         int snowmanxxxxxx = snowman.readByte() + snowmanxx;
         int snowmanxxxxxxx = snowman.readByte() + snowmanxxx;
         this.e.add(new cj(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx));
      }

      this.f = snowman.readFloat();
      this.g = snowman.readFloat();
      this.h = snowman.readFloat();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeFloat((float)this.a);
      snowman.writeFloat((float)this.b);
      snowman.writeFloat((float)this.c);
      snowman.writeFloat(this.d);
      snowman.writeInt(this.e.size());
      int snowman = (int)this.a;
      int snowmanx = (int)this.b;
      int snowmanxx = (int)this.c;

      for (cj snowmanxxx : this.e) {
         int snowmanxxxx = snowmanxxx.n() - snowman;
         int snowmanxxxxx = snowmanxxx.o() - snowmanx;
         int snowmanxxxxxx = snowmanxxx.p() - snowmanxx;
         snowman.writeByte(snowmanxxxx);
         snowman.writeByte(snowmanxxxxx);
         snowman.writeByte(snowmanxxxxxx);
      }

      snowman.writeFloat(this.f);
      snowman.writeFloat(this.g);
      snowman.writeFloat(this.h);
   }

   public void a(fj var1) {
      snowman.a(this);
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
