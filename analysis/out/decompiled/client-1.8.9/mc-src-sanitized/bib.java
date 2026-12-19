import java.nio.Buffer;
import java.nio.FloatBuffer;

public class bib extends bid {
   private static bib e = new bib();
   private FloatBuffer f = avd.h(16);
   private FloatBuffer g = avd.h(16);
   private FloatBuffer h = avd.h(16);

   public static bid a() {
      e.b();
      return e;
   }

   private void a(float[] var1) {
      float snowman = ns.c(snowman[0] * snowman[0] + snowman[1] * snowman[1] + snowman[2] * snowman[2]);
      snowman[0] /= snowman;
      snowman[1] /= snowman;
      snowman[2] /= snowman;
      snowman[3] /= snowman;
   }

   public void b() {
      ((Buffer)this.f).clear();
      ((Buffer)this.g).clear();
      ((Buffer)this.h).clear();
      bfl.a(2983, this.f);
      bfl.a(2982, this.g);
      float[] snowman = this.b;
      float[] snowmanx = this.c;
      ((Buffer)this.f).flip().limit(16);
      this.f.get(snowman);
      ((Buffer)this.g).flip().limit(16);
      this.g.get(snowmanx);
      this.d[0] = snowmanx[0] * snowman[0] + snowmanx[1] * snowman[4] + snowmanx[2] * snowman[8] + snowmanx[3] * snowman[12];
      this.d[1] = snowmanx[0] * snowman[1] + snowmanx[1] * snowman[5] + snowmanx[2] * snowman[9] + snowmanx[3] * snowman[13];
      this.d[2] = snowmanx[0] * snowman[2] + snowmanx[1] * snowman[6] + snowmanx[2] * snowman[10] + snowmanx[3] * snowman[14];
      this.d[3] = snowmanx[0] * snowman[3] + snowmanx[1] * snowman[7] + snowmanx[2] * snowman[11] + snowmanx[3] * snowman[15];
      this.d[4] = snowmanx[4] * snowman[0] + snowmanx[5] * snowman[4] + snowmanx[6] * snowman[8] + snowmanx[7] * snowman[12];
      this.d[5] = snowmanx[4] * snowman[1] + snowmanx[5] * snowman[5] + snowmanx[6] * snowman[9] + snowmanx[7] * snowman[13];
      this.d[6] = snowmanx[4] * snowman[2] + snowmanx[5] * snowman[6] + snowmanx[6] * snowman[10] + snowmanx[7] * snowman[14];
      this.d[7] = snowmanx[4] * snowman[3] + snowmanx[5] * snowman[7] + snowmanx[6] * snowman[11] + snowmanx[7] * snowman[15];
      this.d[8] = snowmanx[8] * snowman[0] + snowmanx[9] * snowman[4] + snowmanx[10] * snowman[8] + snowmanx[11] * snowman[12];
      this.d[9] = snowmanx[8] * snowman[1] + snowmanx[9] * snowman[5] + snowmanx[10] * snowman[9] + snowmanx[11] * snowman[13];
      this.d[10] = snowmanx[8] * snowman[2] + snowmanx[9] * snowman[6] + snowmanx[10] * snowman[10] + snowmanx[11] * snowman[14];
      this.d[11] = snowmanx[8] * snowman[3] + snowmanx[9] * snowman[7] + snowmanx[10] * snowman[11] + snowmanx[11] * snowman[15];
      this.d[12] = snowmanx[12] * snowman[0] + snowmanx[13] * snowman[4] + snowmanx[14] * snowman[8] + snowmanx[15] * snowman[12];
      this.d[13] = snowmanx[12] * snowman[1] + snowmanx[13] * snowman[5] + snowmanx[14] * snowman[9] + snowmanx[15] * snowman[13];
      this.d[14] = snowmanx[12] * snowman[2] + snowmanx[13] * snowman[6] + snowmanx[14] * snowman[10] + snowmanx[15] * snowman[14];
      this.d[15] = snowmanx[12] * snowman[3] + snowmanx[13] * snowman[7] + snowmanx[14] * snowman[11] + snowmanx[15] * snowman[15];
      float[] snowmanxx = this.a[0];
      snowmanxx[0] = this.d[3] - this.d[0];
      snowmanxx[1] = this.d[7] - this.d[4];
      snowmanxx[2] = this.d[11] - this.d[8];
      snowmanxx[3] = this.d[15] - this.d[12];
      this.a(snowmanxx);
      float[] snowmanxxx = this.a[1];
      snowmanxxx[0] = this.d[3] + this.d[0];
      snowmanxxx[1] = this.d[7] + this.d[4];
      snowmanxxx[2] = this.d[11] + this.d[8];
      snowmanxxx[3] = this.d[15] + this.d[12];
      this.a(snowmanxxx);
      float[] snowmanxxxx = this.a[2];
      snowmanxxxx[0] = this.d[3] + this.d[1];
      snowmanxxxx[1] = this.d[7] + this.d[5];
      snowmanxxxx[2] = this.d[11] + this.d[9];
      snowmanxxxx[3] = this.d[15] + this.d[13];
      this.a(snowmanxxxx);
      float[] snowmanxxxxx = this.a[3];
      snowmanxxxxx[0] = this.d[3] - this.d[1];
      snowmanxxxxx[1] = this.d[7] - this.d[5];
      snowmanxxxxx[2] = this.d[11] - this.d[9];
      snowmanxxxxx[3] = this.d[15] - this.d[13];
      this.a(snowmanxxxxx);
      float[] snowmanxxxxxx = this.a[4];
      snowmanxxxxxx[0] = this.d[3] - this.d[2];
      snowmanxxxxxx[1] = this.d[7] - this.d[6];
      snowmanxxxxxx[2] = this.d[11] - this.d[10];
      snowmanxxxxxx[3] = this.d[15] - this.d[14];
      this.a(snowmanxxxxxx);
      float[] snowmanxxxxxxx = this.a[5];
      snowmanxxxxxxx[0] = this.d[3] + this.d[2];
      snowmanxxxxxxx[1] = this.d[7] + this.d[6];
      snowmanxxxxxxx[2] = this.d[11] + this.d[10];
      snowmanxxxxxxx[3] = this.d[15] + this.d[14];
      this.a(snowmanxxxxxxx);
   }
}
