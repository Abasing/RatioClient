package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yc extends yM {
   private static final Logger LOGGER = LogManager.getLogger(yc.class);
   public static boolean Sv = false;
   private static boolean Sw = false;
   private static boolean Sx = true;
   private static boolean Sy = false;
   private static boolean Sz = false;
   private static boolean SA = false;
   private final zC SB;
   private final Gv<?> SD;
   private final zt SF;
   private final zt SG;
   private final zt SI;
   private final zt SJ;
   protected AC<?> SK;
   protected II SL;
   protected zu<?> SM;
   private boolean init = false;
   private int Lk;
   private int step;

   public yc() {
      this.aI(false);
      this.aN(true);
      this.aM(true);
      if (!db.getInstance().fu().hK().booleanValue()) {
         Sx = false;
      }

      this.c(
         new zu[]{
            this.yn()
               .d(
                  this.SG = this.ys(),
                  this.SI = this.yr(),
                  this.SJ = this.yo(),
                  new zt()
                     .bT("full-screen-right-anchor")
                     .d(new zu[]{this.SB = new zC().bT("amm-slider-container").d(new yd(this)).d(new zu[]{this.SD = this.yu()})})
               ),
            this.SF = this.yt()
         }
      );
      this.bQ("title-menu");
      this.yx();
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public static void ym() {
      Sw = true;
   }

   protected zu<?> yn() {
      return new zt().bT("full-screen-anchor-corners");
   }

   protected zt yo() {
      return new zt().bT("full-screen-bottomleft-anchor").y(net.badlion.clientcommon.util.m.bAi() ? this.yp() : this.yq());
   }

   protected zu<?> yp() {
      return ((AC)((AC)new AC("amm-advent", gP.we).f(() -> {
         dE var0 = db.getInstance().fu();
         var0.b(System.currentTimeMillis());
         db.minecraft.dI("https://client.badlion.net/advent-calendar");
      })).c(() -> {
         dE var0 = db.getInstance().fu();
         Long var1 = var0.hV();
         if (var1 == null) {
            return true;
         } else {
            Date var2 = new Date(var1);
            return !net.badlion.clientcommon.util.m.l(var2);
         }
      })).c(new yZ(300L, 100L));
   }

   protected zu<?> yq() {
      return this.SM = ((Ah)new Ah(LC.b("Badlion Client {0}", db.minecraft.getVersionName())).bT("amm-client-version")).c(new yZ(300L, 100L));
   }

   protected zt yr() {
      String var1 = db.minecraft.lT().getUsername();
      boolean var2 = var1.startsWith("BadlionEvent");
      return new zt()
         .bT("full-screen-right-anchor")
         .d(new zu[]{var2 ? null : new Ak(db.minecraft.lT()).bT("amm-alt").c(new yZ(300L, 100L)).c(new za(100.0F, 0.0F, 500L))});
   }

   protected zt ys() {
      return new zt()
         .bT("full-screen-topleft-anchor")
         .d(new zu[]{this.SK = new AC<AC<AC<AC<AC<AC<?>>>>>>("lite-top-left-icon", gP.vA).c(new yZ(300L, 100L)).c(new za(-100.0F, 0.0F, 500L)).f(() -> {
            yQ var1 = db.getInstance().fI();
            var1.k(ys.class);
            this.X(true);
         }).b(Ae.a.BOTH).y(this.SL = new II(LC.b("Advanced Settings")).a(IJ.a.LEFT))});
   }

   public void X(boolean var1) {
      this.SM.bj(var1);
      this.SK.f(var1, true);
      if (!var1) {
         this.SL.cD(true);
      }
   }

   protected zt yt() {
      return this.bB("");
   }

   protected final zt bB(String var1) {
      Ws var2 = db.jd.abP().u(yQ.Aj());
      int var3 = 0;
      long var4 = 20L;
      return new zt()
         .bT("full-screen-anchor-center-top")
         .d(
            new zu[]{
               new Fi(true).bT("amm-logo").c(new yZ(300L, 200L)).c(new za(0.0F, -100.0F, 500L, 100L)).aE(100.0F).aH(1),
               this.yv(),
               ((AO)((AO)new AO(var1 + "amm-big", LC.b("Singleplayer")).c(new yZ(300L, 100L + var3 * var4))).c(new za(0.0F, 100.0F, 500L, var3++ * var4)))
                  .f(() -> {
                     db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Singleplayer").Qr());
                     this.close();
                     db.minecraft.k(db.jd.abP().o(var2));
                  }),
               ((AO)((AO)((AO)new AO(var1 + "amm-big", LC.b("Multiplayer")).c(new yZ(300L, 100L + var3 * var4))).c(new za(0.0F, 100.0F, 500L, var3++ * var4)))
                     .f(() -> {
                        this.close();
                        db.getInstance().fI().k(pJ.class);
                        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Multiplayer Menu").Qr());
                     }))
                  .y(
                     new zt()
                        .a(new Kp(1.0F), new Kp(1.0F))
                        .y(
                           ((Ay)((Ay)((Ay)((Ay)new Ay().bU("default-outline default-rounding")).a(new Ku(130.0F * Kb.DISPLAY_MULTIPLIER)))
                                    .a(new Kp(56.0F), new Kp(50.0F)))
                                 .d(
                                    new zu[]{
                                       (zu)((Ab)((Ab)new Ab().a(new aCN(-13026502))).M(1.0F)).L(1.0F),
                                       (zu)((Ae)((Ae)new Ae(gP.vt).a(WY.WHITE.getModColor())).a(new Kp(26.0F), new Kp(26.0F)))
                                          .m(15.0F * Kb.DISPLAY_MULTIPLIER, 12.0F * Kb.DISPLAY_MULTIPLIER)
                                    }
                                 ))
                              .f(() -> {
                                 if (!MG.dh("ShowPixelhostButton") && net.badlion.clientcommon.cef.b.gE()) {
                                    db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
                                    db.getInstance().fI().c(new ayV(null, "https://badlion.pockethost.app/"), true);
                                 } else {
                                    db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
                                    db.minecraft.dI("https://badlion.pockethost.app/");
                                 }
                              })
                        )
                  ),
               db.getInstance().fR()
                  ? ((AO)((AO)new AO(var1 + "amm-big", LC.b("Realms")).c(new yZ(300L, 100L + var3 * var4))).c(new za(0.0F, 100.0F, 500L, var3++ * var4)))
                     .f(() -> {
                        this.close();
                        db.getInstance().getWrapper().openRealmsMenu();
                     })
                  : null,
               new zt()
                  .bT("amm-small-btn-anchor")
                  .d(
                     new zu[]{
                        ((AO)((AO)new AO(var1 + "amm-small", LC.b("BLC Options")).c(new yZ(300L, 100L + var3 * var4)))
                              .c(new za(0.0F, 100.0F, 500L, var3 * var4)))
                           .f(() -> {
                              yM var1x = db.getInstance().fI().a(wx.rb(), true);
                              var1x.g(yQ.Aj());
                              this.close();
                           }),
                        ((AO)((AO)((AO)new AO(var1 + "amm-small", LC.b("Cosmetics")).c(new yZ(300L, 100L + var3 * var4)))
                                 .c(new za(0.0F, 100.0F, 500L, var3++ * var4)))
                              .a(db.getInstance().eY().bsP() ? new Jc() : null))
                           .f(() -> {
                              this.close();
                              jn.a var1x = jn.a.YOUR_COSMETICS;
                              if (MG.dh("cosmetics_landing_page_store")) {
                                 var1x = jn.a.STORE;
                              }

                              yM var2x = yQ.a(yQ.Aj(), var1x);
                              db.getInstance().fI().a(var2x, true);
                              db.getInstance().eY().hh(false);
                              a(var1x);
                           }),
                        ((AO)((AO)new AO(var1 + "amm-small", LC.b("Options")).c(new yZ(300L, 100L + var3 * var4))).c(new za(0.0F, 100.0F, 500L, var3 * var4)))
                           .f(() -> {
                              this.close();
                              db.minecraft.k(db.jd.abP().m(var2));
                           }),
                        ((AO)((AO)new AO(var1 + "amm-small", LC.b("Quit Game")).c(new yZ(300L, 100L + var3 * var4))).c(new za(0.0F, 100.0F, 500L, var3 * var4)))
                           .f(() -> db.minecraft.shutdown())
                     }
                  )
            }
         );
   }

   public static void a(jn.a var0) {
      db.getInstance()
         .fn()
         .a(No.CLIENT_COSMETIC_WEB_STORE_OPEN, new Np().d("glowing_button", MG.dh("new_cosmetics_glowing_button")).d("landing_page", var0.getNiceName()).Qr());
   }

   protected Gv<?> yu() {
      return new Gv<Gv<Gv<?>>>(40.0F).bT("amm-image-ad").aH(2);
   }

   protected zu<?> yv() {
      return ((Ah)((Ah)new Ah("BADLION CLIENT").bT("amm-logo-text")).c(new yZ(300L, 100L))).c(new za(0.0F, -100.0F, 500L));
   }

   protected void yw() {
      this.close();
      db.getInstance().fI().k(yQ.Al());
   }

   protected void yx() {
   }

   @Override
   public void open() {
      super.open();
      if (Sx) {
         this.yz();
      }

      if (Sv) {
         db.getInstance().fI().l(yo.class);
      } else {
         dE var1 = db.getInstance().fu();
         if (Sw) {
            this.yB();
            db.getInstance().fm().SO();
            if (!db.getInstance().fh().o(this)) {
               if (!db.getInstance().fh().n(this)) {
                  this.yD().ifPresent(var0 -> db.getInstance().fI().c(var0, true));
                  if (var1.gZ() == 1 && !qM.LF) {
                     db.getInstance().fI().c(new qM(), true);
                     qM.LF = true;
                  }

                  if (db.getInstance().fr().isVersionDeprecated()) {
                     db.getInstance()
                        .fI()
                        .a(
                           new qk(
                              LC.b("Supported Versions"),
                              LC.b(
                                 "This Minecraft version of the Badlion Client will be removed on March 12th 2024, please upgrade to the latest version. Thank you!"
                              ),
                              LC.b("Ok"),
                              null,
                              null
                           ),
                           true
                        );
                  }
               }
            }
         } else {
            Set var2 = db.getInstance().fu().hs();
            HashSet var3 = new HashSet();
            if (yk.imagePanels != null) {
               for (ye var5 : yk.imagePanels.mainImagePanels) {
                  if (!var5.yR() && var5.getTextureKey() != null) {
                     var3.add(var5.yQ());
                  }
               }
            }

            boolean var6 = false;
            int var7 = var1.gZ();
            if (var7 > 1 && !var2.equals(var3) || var6) {
               this.yw();
            }

            Sw = true;
         }
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (!this.init && yk.imagePanels != null) {
         for (ye var2 : yk.imagePanels.bottomRightPanels) {
            this.SD.a(var2.getTextureKey().nz(), () -> {
               try {
                  String var1 = var2.bC("bottomright");
                  if (var1 != null && !var1.isEmpty()) {
                     db.minecraft.dI(var1);
                  }
               } catch (Exception var2x) {
                  LOGGER.catching(var2x);
               }
            });
         }

         boolean var4 = yk.imagePanels.bottomRightPanels.size() == 0;
         this.SD.bj(var4);
         this.init = true;
      }

      if (this.init) {
         short var5 = 140;
         if (!this.SD.Fe().isEmpty()) {
            int var6 = this.step % this.SD.Fe().size();
            String var3 = this.SD.Fe().get(var6);
            if (db.jl.md(var3)) {
               this.Lk++;
            }
         }

         if (this.Lk >= var5) {
            this.vH();
            this.Lk = 0;
         }
      }
   }

   @Override
   public void render() {
      if (Sx) {
         mk var1 = db.getInstance().fI().r(mk.class);
         if (var1 == null || var1.rA()) {
            this.yy();
            Sx = false;
         }
      }

      super.render();
   }

   private void vH() {
      this.step++;
      this.SD.aI(this.step);
   }

   private void yy() {
      this.m(this.SF);
      this.m(this.SG);
      this.m(this.SI);
      this.m(this.SJ);
   }

   private void m(zu<?> var1) {
      for (zu var3 : var1.getChildren()) {
         var3.AY();
         this.m(var3);
      }
   }

   private void yz() {
      this.n(this.SF);
      this.n(this.SG);
      this.n(this.SI);
      this.n(this.SJ);
   }

   private void n(zu<?> var1) {
      for (zu var3 : var1.getChildren()) {
         if (var3 instanceof zd) {
            ((zd)var3).setOpacity(0.0F);
         }

         this.n(var3);
      }
   }

   private boolean yA() {
      return true;
   }

   private void yB() {
      dE var1 = db.getInstance().fu();
      if (var1.hY().isFalse()) {
         if (var1.gZ() > 1) {
            db.getInstance()
               .fI()
               .f(
                  new qk(
                     LC.b("Raw Mouse Input"),
                     LC.b(
                        "We recently added a new setting; 'Raw Mouse Input'!\nThis setting improves the accuracy of your mouse input and removes any previously added mouse acceleration.\n\nThe annoying bug from Vanilla Minecraft that would sometimes make your mouse spin randomly is also resolved by having this setting enabled.\n\nYou can disable this, although not recommended, in the 'General' category in the settings menu."
                     ),
                     LC.b("Continue"),
                     null,
                     null
                  )
               );
         }

         var1.hY().setValue(true);
      }
   }

   private void yC() {
      dE var1 = db.getInstance().fu();
      if (!var1.if().booleanValue() && var1.gZ() >= 3) {
         db.getInstance()
            .fI()
            .a(
               new qk(
                     LC.b("Store & Premium Survey"),
                     LC.b(
                        "Your feedback is valuable to us as we continue to grow and improve. That's why we've created this Store and Premium survey to hear directly from you."
                     ),
                     LC.b("Enter"),
                     LC.b("No Thanks"),
                     var0 -> {
                        if (var0) {
                           db.minecraft.dI("https://www.surveymonkey.com/r/5TTKD85");
                        }
                     }
                  )
                  .ar(false),
               true
            );
         var1.if().setValue(true);
      }
   }

   private Optional<yr> yD() {
      JsonObject var1 = db.getInstance().fv().bpS();
      if (!var1.has("name")) {
         return Optional.empty();
      } else {
         String var2 = var1.get("name").getAsString();
         return db.getInstance().fu().gR().equals(var2) ? Optional.empty() : Optional.of(new yr(this, var1));
      }
   }
}
