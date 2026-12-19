package mc;
import net.badlion.a.B;
import net.badlion.a.aQl;
import net.badlion.a.db;

public class avs extends avp {
   protected static final jy a = new jy("textures/gui/widgets.png");
   public static final jy earthIcon = new jy("blc/textures/menu/home/earth-icon.svg_large.png");
   public static final jy newButton = new jy("blc/textures/menu/home/regular-button.svg_large.png");
   public static final jy newButtonHover = new jy("blc/textures/menu/home/hoverstate-button.svg_large.png");
   public static final jy disconnectButton = new jy("blc/textures/menu/esc/disconnect-button.svg_large.png");
   public static final jy backToGameButton = new jy("blc/textures/menu/esc/back-to-game-button.svg_large.png");
   public static final jy singleplayerIcon = new jy("blc/textures/menu/home/singleplayer-icon.svg_large.png");
   public static final jy multiplayerIcon = new jy("blc/textures/menu/home/multiplayer-icon.svg_large.png");
   protected int f;
   protected int g;
   public int h;
   public int i;
   public String j;
   public int k;
   public boolean l;
   public boolean m;
   protected boolean n;
   private B buttonType = B.NORMAL;
   private aQl iconTexture = null;
   private int iconWidth;
   private int iconHeight;
   protected avp parentGui;

   public avs(int var1, int var2, int var3, int var4, int var5, String var6, B var7, jy var8, int var9, int var10) {
      this(var1, var2, var3, var4, var5, var6);
      this.buttonType = var7;
      this.iconTexture = new aQl(var8);
      this.iconWidth = var9;
      this.iconHeight = var10;
   }

   public avs(int var1, int var2, int var3, int var4, int var5, String var6, B var7) {
      this(var1, var2, var3, var4, var5, var6);
      this.buttonType = var7;
   }

   public avs(int var1, int var2, int var3, String var4) {
      this(var1, var2, var3, 200, 20, var4);
   }

   public avs(int var1, int var2, int var3, int var4, int var5, String var6) {
      this.f = 200;
      this.g = 20;
      this.l = true;
      this.m = true;
      this.k = var1;
      this.h = var2;
      this.i = var3;
      this.f = var4;
      this.g = var5;
      this.j = var6;
   }

   protected int a(boolean var1) {
      byte var2 = 1;
      if (!this.l) {
         var2 = 0;
      } else if (var1) {
         var2 = 2;
      }

      return var2;
   }

   public void a(ave var1, int var2, int var3) {
      if (this.m) {
         avn var4 = var1.k;
         var1.P().a(a);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.n = var2 >= this.h && var3 >= this.i && var2 < this.h + this.f && var3 < this.i + this.g;
         if (this.parentGui != null) {
            this.n = this.n & !this.parentGui.isButtonOccludedByOtherGui(var2, var3);
         }

         int var5 = this.a(this.n);
         bfl.l();
         bqs.c(770, 771, 1, 0);
         bfl.b(770, 771);
         this.b(this.h, this.i, 0, 46 + var5 * 20, this.f / 2, this.g);
         this.b(this.h + this.f / 2, this.i, 200 - this.f / 2, 46 + var5 * 20, this.f / 2, this.g);
         this.b(var1, var2, var3);
         int var6 = 14737632;
         if (!this.l) {
            var6 = 10526880;
         } else if (this.n) {
            var6 = 16777120;
         }

         byte var7 = 14;
         int var8 = var4.a(this.j);
         int var9 = var8;
         int var10 = 0;
         if (this.iconTexture != null) {
            byte var11 = 2;
            var9 = var8 + this.iconWidth + var11;
            var10 = this.iconWidth + var11;
            db.jl.a(this.iconTexture);
            avp.a(this.h + this.f / 2 - var9 / 2, this.i + (this.g - 14) / 2 + 3, 0.0F, 0.0F, this.iconWidth, this.iconHeight, this.iconWidth, this.iconHeight);
         }

         this.c(var4, this.j, this.h + this.f / 2 - var9 / 2 + var10, this.i + (this.g - 8) / 2, var6);
      }
   }

   protected void b(ave var1, int var2, int var3) {
   }

   public void a(int var1, int var2) {
   }

   public boolean c(ave var1, int var2, int var3) {
      return !this.isButtonOccludedByOtherGui(var2, var3)
         && this.l
         && this.m
         && var2 >= this.h
         && var3 >= this.i
         && var2 < this.h + this.f
         && var3 < this.i + this.g;
   }

   public boolean a() {
      return this.n;
   }

   public void b(int var1, int var2) {
   }

   public void a(bpz var1) {
      var1.a(bpf.a(new jy("gui.button.press"), 1.0F));
   }

   public int b() {
      return this.f;
   }

   public void a(int var1) {
      this.f = var1;
   }

   public void setParentGui(avp var1) {
      this.parentGui = var1;
   }
}
