import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;

public class bdc {
   private final GameProfile a;
   private adp.a b;
   private int c;
   private boolean d = false;
   private jy e;
   private jy f;
   private String g;
   private eu h;
   private int i = 0;
   private int j = 0;
   private long k = 0L;
   private long l = 0L;
   private long m = 0L;

   public bdc(GameProfile var1) {
      this.a = snowman;
   }

   public bdc(gz.b var1) {
      this.a = snowman.a();
      this.b = snowman.c();
      this.c = snowman.b();
      this.h = snowman.d();
   }

   public GameProfile a() {
      return this.a;
   }

   public adp.a b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   protected void a(adp.a var1) {
      this.b = snowman;
   }

   protected void a(int var1) {
      this.c = snowman;
   }

   public boolean e() {
      return this.e != null;
   }

   public String f() {
      return this.g == null ? bmz.b(this.a.getId()) : this.g;
   }

   public jy g() {
      if (this.e == null) {
         this.j();
      }

      return (jy)Objects.firstNonNull(this.e, bmz.a(this.a.getId()));
   }

   public jy h() {
      if (this.f == null) {
         this.j();
      }

      return this.f;
   }

   public aul i() {
      return ave.A().f.Z().h(this.a().getName());
   }

   protected void j() {
      synchronized (this) {
         if (!this.d) {
            this.d = true;
            ave.A().ab().a(this.a, new bnp.a() {
               @Override
               public void a(Type var1, jy var2, MinecraftProfileTexture var3) {
                  switch (snowman) {
                     case SKIN:
                        bdc.this.e = snowman;
                        bdc.this.g = snowman.getMetadata("model");
                        if (bdc.this.g == null) {
                           bdc.this.g = "default";
                        }
                        break;
                     case CAPE:
                        bdc.this.f = snowman;
                  }
               }
            }, true);
         }
      }
   }

   public void a(eu var1) {
      this.h = snowman;
   }

   public eu k() {
      return this.h;
   }

   public int l() {
      return this.i;
   }

   public void b(int var1) {
      this.i = snowman;
   }

   public int m() {
      return this.j;
   }

   public void c(int var1) {
      this.j = snowman;
   }

   public long n() {
      return this.k;
   }

   public void a(long var1) {
      this.k = snowman;
   }

   public long o() {
      return this.l;
   }

   public void b(long var1) {
      this.l = snowman;
   }

   public long p() {
      return this.m;
   }

   public void c(long var1) {
      this.m = snowman;
   }
}
