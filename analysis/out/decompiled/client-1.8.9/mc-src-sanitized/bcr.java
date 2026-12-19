public class bcr {
   private bcg[] h;
   private bbs[] i;
   public final float a;
   public final float b;
   public final float c;
   public final float d;
   public final float e;
   public final float f;
   public String g;

   public bcr(bct var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10) {
      this(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman.i);
   }

   public bcr(bct var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, boolean var11) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman + snowman;
      this.e = snowman + snowman;
      this.f = snowman + snowman;
      this.h = new bcg[8];
      this.i = new bbs[6];
      float snowman = snowman + snowman;
      float snowmanx = snowman + snowman;
      float snowmanxx = snowman + snowman;
      snowman -= snowman;
      snowman -= snowman;
      snowman -= snowman;
      snowman += snowman;
      snowmanx += snowman;
      snowmanxx += snowman;
      if (snowman) {
         float snowmanxxx = snowman;
         snowman = snowman;
         snowman = snowmanxxx;
      }

      bcg snowmanxxx = new bcg(snowman, snowman, snowman, 0.0F, 0.0F);
      bcg snowmanxxxx = new bcg(snowman, snowman, snowman, 0.0F, 8.0F);
      bcg snowmanxxxxx = new bcg(snowman, snowmanx, snowman, 8.0F, 8.0F);
      bcg snowmanxxxxxx = new bcg(snowman, snowmanx, snowman, 8.0F, 0.0F);
      bcg snowmanxxxxxxx = new bcg(snowman, snowman, snowmanxx, 0.0F, 0.0F);
      bcg snowmanxxxxxxxx = new bcg(snowman, snowman, snowmanxx, 0.0F, 8.0F);
      bcg snowmanxxxxxxxxx = new bcg(snowman, snowmanx, snowmanxx, 8.0F, 8.0F);
      bcg snowmanxxxxxxxxxx = new bcg(snowman, snowmanx, snowmanxx, 8.0F, 0.0F);
      this.h[0] = snowmanxxx;
      this.h[1] = snowmanxxxx;
      this.h[2] = snowmanxxxxx;
      this.h[3] = snowmanxxxxxx;
      this.h[4] = snowmanxxxxxxx;
      this.h[5] = snowmanxxxxxxxx;
      this.h[6] = snowmanxxxxxxxxx;
      this.h[7] = snowmanxxxxxxxxxx;
      this.i[0] = new bbs(new bcg[]{snowmanxxxxxxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxxxxx}, snowman + snowman + snowman, snowman + snowman, snowman + snowman + snowman + snowman, snowman + snowman + snowman, snowman.a, snowman.b);
      this.i[1] = new bbs(new bcg[]{snowmanxxx, snowmanxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxx}, snowman, snowman + snowman, snowman + snowman, snowman + snowman + snowman, snowman.a, snowman.b);
      this.i[2] = new bbs(new bcg[]{snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxx, snowmanxxxx}, snowman + snowman, snowman, snowman + snowman + snowman, snowman + snowman, snowman.a, snowman.b);
      this.i[3] = new bbs(new bcg[]{snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxx}, snowman + snowman + snowman, snowman + snowman, snowman + snowman + snowman + snowman, snowman, snowman.a, snowman.b);
      this.i[4] = new bbs(new bcg[]{snowmanxxxx, snowmanxxx, snowmanxxxxxx, snowmanxxxxx}, snowman + snowman, snowman + snowman, snowman + snowman + snowman, snowman + snowman + snowman, snowman.a, snowman.b);
      this.i[5] = new bbs(new bcg[]{snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx}, snowman + snowman + snowman + snowman, snowman + snowman, snowman + snowman + snowman + snowman + snowman, snowman + snowman + snowman, snowman.a, snowman.b);
      if (snowman) {
         for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < this.i.length; snowmanxxxxxxxxxxx++) {
            this.i[snowmanxxxxxxxxxxx].a();
         }
      }
   }

   public void a(bfd var1, float var2) {
      for (int snowman = 0; snowman < this.i.length; snowman++) {
         this.i[snowman].a(snowman, snowman);
      }
   }

   public bcr a(String var1) {
      this.g = snowman;
      return this;
   }
}
