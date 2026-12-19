package net.badlion.clientcommon.mods.render;

import com.google.common.collect.ImmutableList;
import java.io.File;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.CF;
import net.badlion.a.CI;
import net.badlion.a.Cs;
import net.badlion.a.Ct;
import net.badlion.a.Cu;
import net.badlion.a.Cx;
import net.badlion.a.Cz;
import net.badlion.a.Fr;
import net.badlion.a.II;
import net.badlion.a.IR;
import net.badlion.a.JV;
import net.badlion.a.Kp;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.WC;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YM;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zn;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aaW;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.nd;
import net.badlion.a.qk;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.lwjgl.opengl.GL11;

public class aq extends Ys {
   public static final int cbc = 16;
   public static final int cbd = 64;
   private static final Preset cbe = new Preset("blc/crosshair/crosshair1.png");
   private static final ImmutableList<Preset> cbf = ImmutableList.builder().add(cbe).addAll(bdY()).build();
   private static final long cbg = TimeUnit.SECONDS.toMillis(20L);
   @aBP
   private final MutableDouble widthS = new MutableDouble(5.0);
   @aBP
   public float width;
   @aBP
   private final MutableDouble heightS = new MutableDouble(5.0);
   @aBP
   public float height;
   @aBP
   private final MutableDouble gapS = new MutableDouble(0.0);
   @aBP
   public float gap;
   @aBP
   private final MutableDouble thicknessS = new MutableDouble(2.0);
   @aBP
   public float thickness;
   @aBP
   public final MutableDouble outlineThickness = new MutableDouble(1.0);
   @aBP
   public final MutableDouble dotSize = new MutableDouble(1.0);
   @aBP
   public final MutableDouble multiplier = new MutableDouble(1.0);
   @aBP
   private final net.badlion.clientcommon.util.az visibleHideGui = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az visibleDebugScreen = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az visibleSpectatorMode = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az visibleThirdPerson = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az highlightPlayer = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az highlightHostile = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az highlightPassive = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az dynamicBow = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az dynamicAttack = new net.badlion.clientcommon.util.az(false);
   @aBP
   public final net.badlion.clientcommon.util.az outline = new net.badlion.clientcommon.util.az(true);
   @aBP
   public final net.badlion.clientcommon.util.az dotOutline = new net.badlion.clientcommon.util.az(false);
   @aBP
   public final net.badlion.clientcommon.util.az dot = new net.badlion.clientcommon.util.az(false);
   @aBP
   public final net.badlion.clientcommon.util.az vanillaBlendering = new net.badlion.clientcommon.util.az(false);
   @aBP
   public aCN crosshairColor = new aCN(-15732736);
   @aBP
   private aCN playerColor = new aCN(-16777216);
   @aBP
   private aCN hostileColor = new aCN(-16777216);
   @aBP
   private aCN passiveColor = new aCN(-16777216);
   @aBP
   public aCN outlineColor = new aCN(-16777216);
   @aBP
   public aCN dotColor = new aCN(-16777216);
   @aBP
   private aCN shiftColor = new aCN(-261373, false);
   @aBP
   private final MutableDouble shiftThreshold = new MutableDouble(4.5);
   @aBP
   public aq.b selected = aq.b.CROSS;
   @aBP
   public aq.a dotType = aq.a.CIRCLE;
   @aBP
   public final MutableBoolean useGuiModScale = new MutableBoolean(false);
   @aBX(
      bpW = "3.10"
   )
   @aBP
   private net.badlion.clientcommon.mods.render.crosshair.a mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
   @aBX(
      bpW = "3.10"
   )
   @aBP
   private final aCN presetColor = new aCN(-1);
   @aBX(
      bpW = "3.10"
   )
   @aBP
   private Preset preset = cbe;
   @aBP
   private final List<Preset> savedPresets = new ArrayList<>();
   @aBP
   private final Set<Preset> favourites = new HashSet<>();
   @aBP
   private final Set<Preset> favouritesSaved = new HashSet<>();
   @aBX(
      bpW = "3.10"
   )
   @aBP
   private net.badlion.clientcommon.mods.render.crosshair.b scale = net.badlion.clientcommon.mods.render.crosshair.b.AUTO;
   @aBX(
      bpW = "3.10"
   )
   @aBP
   private final MutableDouble bonusScale = new MutableDouble(0.0);
   @aBX(
      bpW = "3.10"
   )
   @aBP
   private final MutableBoolean presetVanillaBlending = new MutableBoolean(false);
   @aBX(
      bpW = "4.0"
   )
   @aBP
   private String currentCanvasCrosshair;
   @aBX(
      bpW = "4.0"
   )
   @aBP
   private int canvasSize = 16;
   @aBX(
      bpW = "4.0"
   )
   @aBP
   private aCN pencilColor = new aCN(-1);
   @aBX(
      bpW = "4.0"
   )
   @aBP
   private Cs.a mirrorType = Cs.a.NONE;
   private transient Ct aaN;
   private transient Ct.a cbh;
   @aBP
   private boolean migratedBlending = false;
   private transient aCN caB;
   private final transient aCN cbi = new aCN(-1, false);
   private transient long cbj = -1L;
   public transient boolean cbk = false;

   private static List<Preset> bdY() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 2; aq.class.getResource("/assets/minecraft/blc/crosshair/crosshair" + var1 + ".png") != null; var1++) {
         var0.add(new Preset("blc/crosshair/crosshair" + var1 + ".png"));
      }

      return var0;
   }

   public aq() {
      super(LC.cW("Crosshair"), LC.cW("Customize your in-game crosshair"), false, Yv.POPULAR, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(76, 76);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931700-Crosshair-Mod");
      this.names.addAll(Arrays.asList("Reticle", "+", "Aim"));
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      if (this.selected == null) {
         this.selected = aq.b.CROSS;
      }

      if (this.mode == null) {
         this.mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
      }

      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
      this.width = this.widthS.floatValue();
      this.height = this.heightS.floatValue();
      this.gap = this.gapS.floatValue();
      this.thickness = this.thicknessS.floatValue();
      if (!this.migratedBlending) {
         this.migratedBlending = true;
         this.presetColor.setEnabled(!this.presetVanillaBlending.booleanValue());
         this.crosshairColor.setEnabled(!this.vanillaBlendering.booleanValue());
      }

      net.badlion.clientcommon.util.az var1 = net.badlion.a.db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5();
      if (this.visibleThirdPerson.getValue() != var1.getValue()) {
         var1.setValue(this.visibleThirdPerson.getValue());
      }

      this.aaN = new Ct(this);
      this.aaN.CV();
      if (this.currentCanvasCrosshair != null) {
         this.cbh = this.aaN.CZ().get(this.currentCanvasCrosshair);
      }

      if (this.cbh == null) {
         this.currentCanvasCrosshair = null;
      }
   }

   @Override
   public void reset() {
      this.crosshairColor = new aCN(-16711936);
      this.playerColor = new aCN(-16777216);
      this.hostileColor = new aCN(-16777216);
      this.passiveColor = new aCN(-16777216);
      this.outlineColor = new aCN(-16777216);
      this.dotColor = new aCN(-16777216);
      this.shiftColor = new aCN(-261373, false);
      this.selected = aq.b.CROSS;
      this.visibleDebugScreen.setValue(true);
      this.visibleSpectatorMode.setValue(true);
      this.visibleThirdPerson.setValue(false);
      net.badlion.a.db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(false);
      this.highlightPlayer.setValue(false);
      this.highlightHostile.setValue(false);
      this.highlightPassive.setValue(false);
      this.dynamicBow.setValue(false);
      this.dynamicAttack.setValue(false);
      this.outline.setValue(true);
      this.dotOutline.setValue(false);
      this.dot.setValue(false);
      this.vanillaBlendering.setValue(false);
      this.dotType = aq.a.CIRCLE;
      this.dotSize.setValue(1.0);
      this.width = 5.0F;
      this.widthS.setValue(5.0);
      this.height = 5.0F;
      this.heightS.setValue(5.0);
      this.gap = 0.0F;
      this.gapS.setValue(0.0);
      this.thickness = 2.0F;
      this.thicknessS.setValue(2.0);
      this.outlineThickness.setValue(1.0);
      this.multiplier.setValue(1.0);
      this.shiftThreshold.setValue(4.5);
      this.useGuiModScale.setValue(false);
      this.mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
      this.presetColor.setEnabled(true);
      this.presetColor.setColor(-1);
      this.presetColor.d(aCN.a.STATIC);
      this.preset = cbe;
      this.scale = net.badlion.clientcommon.mods.render.crosshair.b.AUTO;
      this.bonusScale.setValue(0.0);
      this.favourites.clear();
      this.favouritesSaved.clear();
      this.savedPresets.clear();
      this.presetVanillaBlending.setValue(false);
      this.cbj = -1L;
      this.visibleHideGui.setValue(true);
      super.reset();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      if (this.mode.isPreset()) {
         return this.do(var2);
      } else {
         switch (this.mode) {
            case CUSTOM:
               return this.dp(var2);
            case PRESET:
               return this.do(var2);
            case CANVAS:
               return this.dn(var2);
            default:
               throw new UnsupportedOperationException("Unsupported mode " + this.mode);
         }
      }
   }

   private void a(float var1, YQ var2) {
      var2.b(LC.b("Mode"), new Cx(var1, this.mode, var1x -> {
         this.mode = var1x;
         this.refreshSettingsPage();
      }));
   }

   public Map<String, Map<zu<?>, String>> dn(float var1) {
      YO var2 = new YO(this, var1);
      this.a(var1, var2.a(YJ.NONE));
      YQ var3 = var2.a(YJ.NONE);
      int[] var4 = null;
      if (this.cbh != null) {
         this.canvasSize = this.cbh.getWidth();
         int[] var5 = this.cbh.Db();
         var4 = new int[var5.length];
         System.arraycopy(var5, 0, var4, 0, var5.length);
      }

      Cs var16 = (Cs)new Cs(this.canvasSize, this.canvasSize, var4, this.pencilColor, this.aaN, this::bel, this).R(18.0F);
      Cz var6 = new Cz(() -> {
         if (this.cbk) {
            this.cbk = false;
         } else if (this.cbh == null || !Arrays.equals(this.cbh.Db(), var16.CR())) {
            if (!Arrays.stream(var16.CR()).allMatch(var0 -> var0 == 0)) {
               net.badlion.a.db.getInstance().fI().a(new CI(() -> {
                  try {
                     if (this.cbh == null) {
                        Ct.a var2x = this.aaN.c(var16.CR(), var16.CS(), var16.CT());
                        this.d(var2x);
                     } else {
                        this.aaN.a(var16.CR(), var16.CS(), var16.CT(), this.cbh);
                     }
                  } catch (Throwable var3x) {
                     var3x.printStackTrace();
                  }
               }, () -> {}), true);
            }
         }
      });
      var16.d(new zu[]{var6});
      var3.K(var16);
      float var7 = var1;
      float var8 = -32.0F;
      boolean var9 = net.badlion.a.db.getInstance().fu().hl() != nd.CENTER;
      if (var9) {
         var7 = var1 + 295.0F;
         var8 = -24.0F;
      }

      Fr var10 = new Fr(var7 - 295.0F);
      var10.d(
         new zu[]{
            (zu)new Ze<>(LC.b("Canvas size"), this.canvasSize, this.bdZ(), var2x -> {
               var16.V(var2x, var2x);
               this.canvasSize = var2x;
            }, var0 -> var0 + "x").a(this, var7 - 295.0F).getValue(),
            (zu)new Ze<>(LC.b("Mirror"), this.mirrorType, Cs.a.VALUES, var1x -> this.mirrorType = var1x, Cs.a::getNameName).a(this, var7 - 295.0F).getValue(),
            (zu)new Zj(LC.b("Pencil Color"), this.pencilColor).aoK().a(this, var7 - 295.0F).getValue(),
            new zt()
               .R(8.0F)
               .a(new Kp(var7 - 295.0F + var8), new Kp(40.0F))
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .Bb()
               .d(
                  new zu[]{
                     var4 != null
                        ? ((Ay)((Ay)((Ay)new Ay().p(40.0F, 40.0F)).R(8.0F))
                              .d(new zu[]{(zu)((Ae)new Ae(gP.vt).p(24.0F, 24.0F)).m(8.0F, 8.0F), new II(LC.b("New"))}))
                           .f(() -> {
                              this.bec();
                              this.cbk = true;
                              net.badlion.a.db.getInstance().fI().e(var16.CU());
                           })
                        : null,
                     ((Ay)((Ay)((Ay)new Ay().p(40.0F, 40.0F)).R(8.0F)).d(new zu[]{(zu)((Ae)new Ae(gP.vJ).p(24.0F, 24.0F)).m(8.0F, 8.0F), new II(LC.b("Save"))}))
                        .f(() -> {
                           try {
                              if (this.cbh == null) {
                                 Ct.a var2x = this.aaN.c(var16.CR(), var16.CS(), var16.CT());
                                 this.d(var2x);
                              } else {
                                 this.aaN.a(var16.CR(), var16.CS(), var16.CT(), this.cbh);
                              }
                           } catch (Throwable var3x) {
                              var3x.printStackTrace();
                           }
                        }),
                     var4 != null
                        ? ((Ay)((Ay)((Ay)new Ay().p(40.0F, 40.0F)).R(8.0F))
                              .d(new zu[]{(zu)((Ae)new Ae(gP.vk).p(24.0F, 24.0F)).m(8.0F, 8.0F), new II(LC.b("Delete"))}))
                           .f(() -> {
                              this.aaN.a(this.cbh);
                              this.bec();
                           })
                        : null,
                     ((Ay)((Ay)((Ay)new Ay().p(40.0F, 40.0F)).R(8.0F))
                           .d(new zu[]{(zu)((Ae)new Ae(gP.vd).p(24.0F, 24.0F)).m(8.0F, 8.0F), new II(LC.b("Open Folder"))}))
                        .f(() -> {
                           File var1x = this.aaN.CY();
                           if (var1x != null) {
                              net.badlion.a.db.minecraft.k(var1x);
                           }
                        })
                  }
               )
         }
      );
      var3.K(var10);
      Map var11 = this.aaN.CZ();
      if (!var11.isEmpty()) {
         YQ var12 = var2.fg(LC.cW("Saved Crosshairs"));
         zt var13 = new zt().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(var1 - 20.0F, 1.0F, var1, Float.MAX_VALUE);
         var12.K(var13);

         for (Ct.a var15 : var11.values()) {
            var13.y(
               ((Ay)((Ay)((Ay)new Ay().y((zu<?>)((Ae)new Ae(var15.getKey()).p(64.0F, 64.0F)).m(4.0F, 4.0F))).p(72.0F, 72.0F)).i(8.0F, 2.0F, 8.0F, 8.0F))
                  .f(() -> {
                     String var3x = var15.getKey();
                     Ct.a var4x = this.aaN.CZ().get(var3x);
                     if (var4x != null) {
                        this.d(var4x);
                        this.cbk = true;
                        net.badlion.a.db.getInstance().fI().e(var16.CU());
                     }
                  })
            );
         }
      }

      return var2.r(this);
   }

   private Integer[] bdZ() {
      int var1 = (int)(1.0 + XG.log2(64.0) - XG.log2(16.0));
      Integer[] var2 = new Integer[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = (int)Math.pow(2.0, var3 + XG.log2(16.0));
      }

      return var2;
   }

   public Map<String, Map<zu<?>, String>> do(float var1) {
      YO var2 = new YO(this, var1);
      this.a(var1, var2.a(YJ.NONE));
      if (net.badlion.a.db.eX()) {
         var2.a(YJ.NONE).K(new Cu(false, false));
      }

      if (this.preset != null && this.preset.getSnapshot() == null) {
         var2.a(YJ.GENERAL)
            .a(
               new Zj(LC.b("Color"), this.presetColor)
                  .aoK()
                  .a(new MutableBoolean(this.presetColor.isEnabled()), var1x -> this.presetVanillaBlending.setValue(!this.presetColor.isEnabled())),
               new Zn(LC.b("Scale"), LC.b("Use slider for extra scaling"), this.bonusScale, -0.5F, 0.5F, 0.01F).a(this.scale).N(var1x -> this.scale = var1x)
            );
      }

      var2.fg(LC.cW("Presets")).b(LC.b("Presets"), new CF(this, var1, this.favourites, cbf, var1x -> this.preset = var1x));
      if (!this.savedPresets.isEmpty()) {
         var2.fg(LC.cW("Saved Presets")).K(new CF(this, var1, this.favouritesSaved, this.savedPresets, var1x -> this.preset = var1x));
      }

      return var2.r(this);
   }

   public Map<String, Map<zu<?>, String>> dp(float var1) {
      YO var2 = new YO(this, var1);
      this.a(var1, var2.a(YJ.NONE));
      YQ var3 = var2.a(net.badlion.a.db.eX() ? YJ.NONE : YJ.GENERAL);
      boolean var4 = net.badlion.a.db.eX();
      if (var4) {
         var3.K(new Cu(true, true));
      }

      YQ var5 = var2.a(YJ.ADVANCED);
      var3.a(
         var4 ? null : new Zh(LC.b("Gui Mod Crosshair Scale"), this.useGuiModScale),
         var4 ? null : new Zh(LC.b("Crosshair Dot Outline"), this.dotOutline),
         new Ze<>(LC.b("Crosshair Type"), this.selected, aq.b.values(), var1x -> this.selected = var1x),
         var4 ? null : new Ze<>(LC.b("Dot Type"), this.dotType, aq.a.values(), var1x -> this.dotType = var1x),
         new Zl(LC.b("Width"), (var1x, var2x) -> {
            this.width = var2x;
            this.widthS.setValue(var2x);
         }, this.widthS.floatValue(), 1.0F, 40.0F, 1.0F),
         new Zl(LC.b("Height"), (var1x, var2x) -> {
            this.height = var2x;
            this.heightS.setValue(var2x);
         }, this.heightS.floatValue(), 1.0F, 40.0F, 1.0F),
         new Zl(LC.b("Gap"), (var1x, var2x) -> {
            this.gap = var2x;
            this.gapS.setValue(var2x);
         }, this.gapS.floatValue(), 0.0F, 40.0F, 1.0F),
         new Zl(LC.b("Thickness"), (var1x, var2x) -> {
            this.thickness = var2x;
            this.thicknessS.setValue(var2x);
         }, this.thicknessS.floatValue(), 1.0F, 10.0F, 1.0F)
      );
      if (!var4) {
         var3.a(new Zl(LC.b("Dot Size"), this.dotSize, 1.0F, 10.0F, 1.0F));
         var2.a(YJ.COLOR)
            .a(
               new Zj(LC.b("Crosshair"), this.crosshairColor)
                  .aoK()
                  .a(new MutableBoolean(this.crosshairColor.isEnabled()), var1x -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())),
               new Zs(LC.b("Outline"), this.outlineColor, this.outline).aoK(),
               new Zs(LC.b("Dot"), this.dotColor, this.dot).aoK()
            );
      }

      if (var4) {
         var3.a(
            new Zj(LC.b("Color"), this.crosshairColor)
               .aoK()
               .a(new MutableBoolean(this.crosshairColor.isEnabled()), var1x -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())),
            new Zs(LC.b("Outline"), this.outlineColor).aoK().a(this.outline, var1x -> this.refreshSettingsPage()),
            !this.outlineColor.isEnabled() ? null : new Zl(LC.b("Outline Size"), this.outlineThickness, 1.0F, 10.0F, 1.0F),
            new Zs(LC.b("Dot"), this.dotColor).aoK().a(this.dot, var1x -> this.refreshSettingsPage()),
            !this.dotColor.isEnabled() ? null : new Zl(LC.b("Dot Size"), this.dotSize, 1.0F, 10.0F, 1.0F)
         );
         nd var6 = net.badlion.a.db.getInstance().fu().hl();
         float var7 = var6 != nd.CENTER ? var1 : var1 / 2.0F - 36.0F;
         Fr var8 = new Fr(var7);
         Iterator var9 = var3.getElements().iterator();

         while (var9.hasNext()) {
            YM var10 = (YM)var9.next();
            if (var10 instanceof YN) {
               var9.remove();
               zu var11 = (zu)var10.a(this, var7).getValue();
               var8.G(var11);
            }
         }

         var3.K(var8);
      }

      var5.a(
         !var4 ? null : new Ze<>(LC.b("Dot Type"), this.dotType, aq.a.values(), var1x -> this.dotType = var1x),
         !var4 ? null : new Zh(LC.b("Gui Mod Crosshair Scale"), this.useGuiModScale),
         !var4 ? null : new Zh(LC.b("Crosshair Dot Outline"), this.dotOutline),
         new Zh(
            LC.b("Show in Third Person"),
            this.visibleThirdPerson,
            var0 -> net.badlion.a.db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(var0.getValue())
         ),
         new Zh(LC.b("Highlight Hostile Mobs"), this.highlightHostile),
         new Zh(LC.b("Highlight Passive Mobs"), this.highlightPassive),
         new Zh(LC.b("Highlight Players"), this.highlightPlayer),
         new Zh(LC.b("Visible in Debug Screen"), this.visibleDebugScreen),
         new Zh(LC.b("Visible in Spectator Mode"), this.visibleSpectatorMode),
         new Zh(LC.b("Visible in Hide GUI"), this.visibleHideGui),
         new Zh(LC.b("Dynamic Bow Animation"), this.dynamicBow),
         new Zh(LC.b("Dynamic Attack Animation"), this.dynamicAttack),
         var4 ? null : new Zh(LC.b("Vanilla Blending"), LC.b("Makes the crosshair color change depending on what you are looking at."), this.vanillaBlendering),
         new Zs(LC.b("Health Color Shift"), this.shiftColor).aoK(),
         new Zj(LC.b("Player Color"), this.playerColor).aoK(),
         new Zj(LC.b("Hostile Color"), this.hostileColor).aoK(),
         new Zj(LC.b("Passive Color"), this.passiveColor).aoK(),
         var4 ? null : new Zl(LC.b("Outline Thickness"), this.outlineThickness, 1.0F, 10.0F, 1.0F),
         new Zl(LC.b("Size Multiplier"), this.multiplier, 1.0F, 4.0F, 1.0F),
         new Zl(LC.b("Health Color Shift Threshold"), this.shiftThreshold, 0.5F, 9.5F, 1.0F)
      );
      this.crosshairColor.init();
      this.playerColor.init();
      this.hostileColor.init();
      this.passiveColor.init();
      this.outlineColor.init();
      this.dotColor.init();
      this.shiftColor.init();
      return var2.r(this);
   }

   public void bea() {
      qk var1 = new qk(
         LC.b("Save to Presets"),
         LC.b("Are you sure you want to save this crosshair to Presets?"),
         LC.b("Yes"),
         LC.b("No"),
         var1x -> {
            if (var1x) {
               long var2 = System.currentTimeMillis() - this.cbj;
               if (var2 < cbg) {
                  var2 = (long)Math.ceil((cbg - var2) / 1000.0);
                  net.badlion.a.db.getInstance()
                     .fJ()
                     .a(
                        new aHI()
                           .lM(LC.b("Crosshair"))
                           .lN(LC.b("Please wait {0} seconds before saving another crosshair to Presets", var2))
                           .a(aHH.a.ERROR)
                           .byS()
                     );
                  return;
               }

               PresetSnapshot var4 = new PresetSnapshot(
                  this.selected,
                  this.dotType,
                  this.widthS.floatValue(),
                  this.heightS.floatValue(),
                  this.gapS.floatValue(),
                  this.thicknessS.floatValue(),
                  this.outlineThickness.floatValue(),
                  this.dotSize.floatValue(),
                  this.multiplier.floatValue(),
                  this.outline.booleanValue(),
                  this.dot.booleanValue(),
                  this.dotOutline.booleanValue(),
                  this.useGuiModScale.booleanValue(),
                  this.crosshairColor.brk(),
                  this.outlineColor.brk(),
                  this.dotColor.brk()
               );
               Preset var5 = new Preset(String.valueOf(var4.hashCode()), var4);
               if (this.savedPresets.contains(var5)) {
                  net.badlion.a.db.getInstance()
                     .fJ()
                     .a(new aHI().lM(LC.b("Crosshair")).lN(LC.b("You already have that crosshair saved in Presets!")).a(aHH.a.ERROR).byS());
                  return;
               }

               this.savedPresets.add(var5);
               this.cbj = System.currentTimeMillis();
            }
         }
      );
      net.badlion.a.db.getInstance().fI().a(var1, true);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         if (this.isEnabled()) {
            if (net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse()
               && net.badlion.a.db.minecraft.getGameSettings().ahf() > 0) {
               return;
            }

            this.a(false, false, null);
            net.badlion.a.db.iW.ci(1.0F);
         }
      } else if (var1 instanceof fT) {
         this.crosshairColor.awq();
         if (this.shiftColor.isEnabled()) {
            this.shiftColor.awq();
         }

         this.playerColor.awq();
         this.hostileColor.awq();
         this.passiveColor.awq();
         this.outlineColor.awq();
         this.dotColor.awq();
         this.presetColor.awq();

         for (Preset var3 : this.savedPresets) {
            if (var3.getSnapshot() != null) {
               var3.getSnapshot().tickColors();
            }
         }
      }

      super.onEvent(var1);
   }

   public void a(boolean var1, boolean var2, PresetSnapshot var3) {
      if (this.mode == net.badlion.clientcommon.mods.render.crosshair.a.CANVAS && this.currentCanvasCrosshair != null) {
         this.beb();
      } else {
         boolean var4 = this.mode.isPreset() && this.preset != null;
         if (var4 && var3 == null && this.preset.getSnapshot() == null) {
            this.gm(var1 && !var2);
         } else {
            PresetSnapshot var5 = var3 != null ? var3 : (var4 ? this.preset.getSnapshot() : null);
            boolean var6 = this.vanillaBlendering.booleanValue();
            if (var5 != null) {
               var5.apply(this);
               if (var1 && var2) {
                  this.thickness /= 2.0F;
                  this.thickness = Math.max(2.0F, this.thickness);
                  this.outlineThickness.setValue(this.outlineThickness.floatValue() / 2.0F);
                  this.vanillaBlendering.setValue(false);
               } else {
                  this.vanillaBlendering.setValue(this.presetVanillaBlending.booleanValue());
               }
            }

            double var7 = this.multiplier.doubleValue();

            try {
               if (var1 && !var2) {
                  this.multiplier.setValue(1.0);
               }

               this.gl(var1);
            } finally {
               this.multiplier.setValue(var7);
               if (var5 != null) {
                  var5.restore(this);
                  this.vanillaBlendering.setValue(var6);
               }
            }
         }
      }
   }

   public void gl(boolean var1) {
      net.badlion.clientcommon.util.cb var2 = new net.badlion.clientcommon.util.cb();
      float var3 = this.multiplier.floatValue();
      if (net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
         var3 /= var2.getScaleFactor();
      }

      if (this.useGuiModScale.booleanValue()) {
         aaW var4 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
         if (var4.isEnabled()) {
            var3 *= net.badlion.clientcommon.util.F.ig(var4.aqg());
            if (var4.aqh() != 0.0) {
               var3 = (float)(var3 + var3 * var4.aqh());
            }
         }
      }

      float var24 = net.badlion.a.db.minecraft.UH() / 2.0F;
      float var5 = net.badlion.a.db.minecraft.UI() / 2.0F;
      if (this.thickness % 2.0F != 0.0F) {
         if (var24 % 2.0F == 0.0F) {
            var24++;
         }

         if (var5 % 2.0F == 0.0F) {
            var5--;
         }
      }

      if (var1) {
         var24 = 0.0F;
         var5 = 0.0F;
         var3 = 1.0F;
      }

      net.badlion.a.db.iW.aes();
      boolean var6 = net.badlion.a.db.minecraft.getGameSettings().ahf() > 0;
      if (this.vanillaBlendering.isTrue() && (!var6 || this.visibleThirdPerson.getValue())) {
         net.badlion.a.db.iW.adZ();
         net.badlion.a.db.iW.o(775, 769, 1, 0);
      }

      boolean var7 = this.isEnabled()
         && (
            var6 && this.visibleThirdPerson.getValue()
               || !var6 && (!net.badlion.a.db.minecraft.getGameSettings().isHideGUI() || this.visibleHideGui.getValue())
         );
      if (var1 || var7) {
         float var8 = 1.0F / net.badlion.clientcommon.util.cb.bCT();
         if (!var1 && !net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.identity();
            net.badlion.clientcommon.util.aF.glScaled(var8, var8, 1.0);
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -2000.0F);
         } else if (var1) {
            net.badlion.clientcommon.util.aF.glPushMatrix();
         }

         if (!var1 && net.badlion.a.db.minecraft.getGameSettings().isHideGUI()) {
            double[] var9 = net.badlion.clientcommon.util.ap.bBm();
            GL11.glClear(256);
            net.badlion.clientcommon.util.aF.matrixMode(5889);
            net.badlion.clientcommon.util.aF.identity();
            net.badlion.clientcommon.util.aF.glOrtho(0.0F, (float)var9[0], (float)var9[1], 0.0F, 1000.0F, 3000.0F);
            net.badlion.clientcommon.util.aF.matrixMode(5888);
            net.badlion.clientcommon.util.aF.identity();
            net.badlion.a.db.iW.s(0.0F, 0.0F, -2000.0F);
         }

         this.caB = this.shiftColor.isEnabled() && super.gameInstance.UP().Xs() < this.shiftThreshold.floatValue() * 2.0F
            ? this.shiftColor
            : this.crosshairColor;
         net.badlion.clientcommon.util.U var25 = this.caB.Ay();
         float var10 = this.gap;
         Xw var11 = net.badlion.a.db.minecraft.UU();
         if (!var1 && var11 != null && var11.ajU() == Xw.a.ENTITY) {
            UI var12 = var11.ajV();
            if (var12.Wz() && this.highlightPlayer.getValue() && !var12.zM()) {
               var25 = this.playerColor.Ay();
            } else if (var12.WA()) {
               if (this.highlightHostile.getValue() && var12.WC() && !var12.zM()) {
                  var25 = this.hostileColor.Ay();
               } else if (this.highlightPassive.getValue() && !var12.zM()) {
                  var25 = this.passiveColor.Ay();
               }
            }
         }

         if (!var1) {
            if (!net.badlion.a.db.minecraft.UP().YD().isEmpty()
               && this.dynamicBow.getValue()
               && net.badlion.a.db.minecraft.UP().YD().kC().aaa()
               && net.badlion.a.db.minecraft.UP().YH() > 0) {
               Vg var27 = net.badlion.a.db.minecraft.UP().YD();
               float var13 = net.badlion.a.db.minecraft.UP().YH();
               if (!net.badlion.a.db.getInstance().fr().is1_14AndUp()) {
                  var13 = var27.kC().a(var27, net.badlion.a.db.minecraft.UP()) - var13;
               }

               var13 /= 20.0F;
               if (var13 > 1.0F) {
                  var13 = 1.0F;
               }

               var10 = this.gap + (int)((1.0F - var13) * (this.gap + 5.0F) * 2.0F);
            } else if (this.dynamicAttack.getValue()) {
               float var26 = net.badlion.a.db.minecraft.UP().cf(net.badlion.a.db.minecraft.UR().ake());
               if (var26 != 0.0F) {
                  var10 = this.gap + (int)((1.0F - var26) * (this.gap + 5.0F) * 2.0F);
               }
            }
         }

         if (var1
            || !net.badlion.a.db.minecraft.getGameSettings().ahg()
            || net.badlion.a.db.minecraft.getGameSettings().ahg() && this.visibleDebugScreen.getValue()) {
            if (!var1 && net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
               var24 = var2.bCO() / 2.0F;
               var5 = var2.bCP() / 2.0F;
            }

            if (this.dot.getValue() && this.selected != aq.b.DOT && this.selected != aq.b.CIRCLE_DOT) {
               net.badlion.clientcommon.util.U var28 = this.dotColor.Ay();
               if (this.vanillaBlendering.isTrue()) {
                  var28 = net.badlion.clientcommon.util.W.ij(-1);
                  net.badlion.a.db.iW.adZ();
                  net.badlion.a.db.iW.o(775, 769, 1, 0);
               }

               float var30 = var3 * this.dotSize.floatValue();
               float var14 = var24 - var30 / 2.0F;
               float var15 = var5 - var30 / 2.0F;
               float var16 = var24 + var30 / 2.0F;
               float var17 = var5 + var30 / 2.0F;
               if (this.dotType == aq.a.SQUARE) {
                  if (this.dotOutline.booleanValue()) {
                     net.badlion.clientcommon.util.ap.e(
                        var14 - this.outlineThickness.floatValue(),
                        var15 - this.outlineThickness.floatValue(),
                        var16 + this.outlineThickness.floatValue(),
                        var17 + this.outlineThickness.floatValue(),
                        this.outlineColor.Ay(),
                        this.vanillaBlendering.isTrue()
                     );
                  }

                  net.badlion.clientcommon.util.ap.e(var14, var15, var16, var17, var28, this.vanillaBlendering.isTrue());
               } else {
                  net.badlion.a.db.iW.adZ();
                  if (var1) {
                     var30 *= this.multiplier.floatValue();
                  }

                  if (net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
                     float var18 = var14 + (var16 - var14) / 2.0F;
                     float var19 = var15 + (var17 - var15) / 2.0F;
                     if (!var1 && this.thickness % 2.0F != 0.0F && this.multiplier.intValue() == 1) {
                        var18 -= 0.25F * var3;
                        var19 += 0.25F * var3;
                     }

                     byte var20 = 30;
                     if (this.dotOutline.booleanValue()) {
                        net.badlion.a.db.ja.a(6, Wf.a.POSITION_COLOR);
                        net.badlion.a.db.ja
                           .A(var18, var5, -1.0)
                           .p(
                              this.outlineColor.Ay().getRed(),
                              this.outlineColor.Ay().getGreen(),
                              this.outlineColor.Ay().getBlue(),
                              this.outlineColor.Ay().getAlpha()
                           )
                           .endVertex();

                        for (int var21 = 0; var21 <= var20; var21++) {
                           float var22 = (float)(var18 + (var30 + this.outlineThickness.floatValue() * 2.0F) / 2.0F * XG.sin(var21 * 2 * Math.PI / var20));
                           float var23 = (float)(var19 + (var30 + this.outlineThickness.floatValue() * 2.0F) / 2.0F * XG.cos(var21 * 2 * Math.PI / var20));
                           net.badlion.a.db.ja
                              .A(var22, var23, -1.0)
                              .p(
                                 this.outlineColor.Ay().getRed(),
                                 this.outlineColor.Ay().getGreen(),
                                 this.outlineColor.Ay().getBlue(),
                                 this.outlineColor.Ay().getAlpha()
                              )
                              .endVertex();
                        }

                        net.badlion.a.db.ja.RH();
                     }

                     net.badlion.a.db.ja.a(6, Wf.a.POSITION_COLOR);
                     net.badlion.a.db.ja.A(var18, var5, 0.0).p(var28.getRed(), var28.getGreen(), var28.getBlue(), var28.getAlpha()).endVertex();

                     for (int var33 = 0; var33 <= var20; var33++) {
                        float var34 = (float)(var18 + var30 / 2.0F * XG.sin(var33 * 2 * Math.PI / var20));
                        float var35 = (float)(var19 + var30 / 2.0F * XG.cos(var33 * 2 * Math.PI / var20));
                        net.badlion.a.db.ja.A(var34, var35, 0.0).p(var28.getRed(), var28.getGreen(), var28.getBlue(), var28.getAlpha()).endVertex();
                     }

                     net.badlion.a.db.ja.RH();
                  } else {
                     float var31 = 0.0F;
                     if (!var1 && this.thickness % 2.0F != 0.0F) {
                        var31 = -0.5F / var3;
                     }

                     float[] var32 = new float[]{var14 + (var16 - var14) / 2.0F + var31, var15 + (var17 - var15) / 2.0F};
                     if (this.dotOutline.booleanValue()) {
                        net.badlion.clientcommon.util.ap.b(
                           var32, var30 + this.outlineThickness.floatValue() * 3.14F, this.outlineColor.Ay(), false, this.vanillaBlendering.isTrue()
                        );
                     }

                     net.badlion.clientcommon.util.ap.b(var32, var30, var28, false, this.vanillaBlendering.isTrue());
                  }
               }
            }

            switch (this.selected) {
               case CIRCLE:
                  this.b(var24, var5, var3, var10, var25, this.vanillaBlendering.isTrue());
                  break;
               case SQUARE:
                  this.c(var24, var5, var3, var10, var25, this.vanillaBlendering.isTrue());
                  break;
               case ARROW:
                  this.d(var24, var5, var3, var10, var25, this.vanillaBlendering.isTrue());
                  break;
               case CROSS:
                  this.a(var24, var5, var3, var10, var25, false, this.vanillaBlendering.isTrue());
                  break;
               case X:
                  this.a(var24, var5, var3, var10, var25, true, this.vanillaBlendering.isTrue());
                  break;
               case DOT:
                  this.a(var24, var5, var3, var25, this.vanillaBlendering.isTrue(), false);
                  break;
               case CIRCLE_DOT:
                  this.a(var24, var5, var3, var25, this.vanillaBlendering.isTrue(), true);
                  break;
               case TRIANGLE:
                  this.a(var24, var5, var3, var10, var25, this.vanillaBlendering.isTrue());
            }
         }

         if (var1 || !net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
            net.badlion.clientcommon.util.aF.glPopMatrix();
         }
      }

      if (this.vanillaBlendering.isTrue()) {
         net.badlion.a.db.iW.aea();
      }

      net.badlion.a.db.iW.aet();
   }

   private void a(float var1, float var2, float var3, float var4, net.badlion.clientcommon.util.U var5, boolean var6) {
      net.badlion.clientcommon.util.U var7 = this.outlineColor.Ay();
      if (this.vanillaBlendering.booleanValue()) {
         var5 = net.badlion.clientcommon.util.W.ij(-1);
         var7 = net.badlion.clientcommon.util.W.ij(-1);
      }

      FloatBuffer var8 = net.badlion.a.db.je.createDirectFloatBuffer(16);
      net.badlion.a.db.iW.g(2850, var8);
      int var9 = (int)var8.get(1);
      float var10 = this.width * var3;
      float var11 = this.height * var3;
      float var12 = Math.min((float)var9, this.thickness * var3 * 2.0F);
      float var13 = Math.min((float)var9, this.outlineThickness.floatValue() * var3 * 2.0F);
      var4 *= var3;
      float var14 = var4 / 2.0F + var10 / 2.0F;
      float var15 = var4 + var11;
      float var16 = (float)Math.atan(var15 / var14);
      float var17 = (float)Math.cos(var16 / 2.0F) * var12 / 2.0F;
      float var18 = (float)Math.cos(var16 / 2.0F) * var13 / 2.0F;
      float var19 = var17 + var18;
      float var20 = var12 / 2.0F + var13 / 2.0F;
      float var21 = var12 / 4.0F + var13 / 4.0F;
      float[] var22 = new float[]{
         var1,
         var2 - var4 - var11 / 2.0F,
         var1 - var4 - var10 / 2.0F,
         var2 + var4 + var11 / 2.0F,
         var1 - var4 - var10 / 2.0F,
         var2 + var4 + var11 / 2.0F,
         var1 + var4 + var10 / 2.0F,
         var2 + var4 + var11 / 2.0F,
         var1 + var4 + var10 / 2.0F,
         var2 + var4 + var11 / 2.0F,
         var1,
         var2 - var4 - var11 / 2.0F
      };
      if (this.bee()) {
         net.badlion.clientcommon.util.ap.b(var22, var12, this.caB);
      } else {
         net.badlion.clientcommon.util.ap.a(var22, var12, var5, true, var6);
      }

      if (var12 - 1.0F > 0.0F && !this.bee()) {
         net.badlion.clientcommon.util.ap.b(
            new float[]{
               var1, var2 - var4 - var11 / 2.0F, var1 - var4 - var10 / 2.0F, var2 + var4 + var11 / 2.0F, var1 + var4 + var10 / 2.0F, var2 + var4 + var11 / 2.0F
            },
            var12 - 1.0F,
            var5,
            true,
            var6
         );
      }

      if (this.outline.getValue()) {
         net.badlion.clientcommon.util.ap.a(
            new float[]{
               var1 - var4 - var10 / 2.0F - var19,
               var2 + var4 + var11 / 2.0F + var21,
               var1 + var4 + var10 / 2.0F + var19,
               var2 + var4 + var11 / 2.0F + var21,
               var1 + var4 + var10 / 2.0F + var19,
               var2 + var4 + var11 / 2.0F + var21,
               var1,
               var2 - var4 - var11 / 2.0F - var20,
               var1 - var4 - var10 / 2.0F - var19,
               var2 + var4 + var11 / 2.0F + var21,
               var1,
               var2 - var4 - var11 / 2.0F - var20
            },
            var13,
            var7,
            true,
            var6
         );
         net.badlion.clientcommon.util.ap.a(
            new float[]{
               var1 - var4 - var10 / 2.0F + var19,
               var2 + var4 + var11 / 2.0F - var21,
               var1 + var4 + var10 / 2.0F - var19,
               var2 + var4 + var11 / 2.0F - var21,
               var1 + var4 + var10 / 2.0F - var19,
               var2 + var4 + var11 / 2.0F - var21,
               var1,
               var2 - var4 - var11 / 2.0F + var20,
               var1 - var4 - var10 / 2.0F + var19,
               var2 + var4 + var11 / 2.0F - var21,
               var1,
               var2 - var4 - var11 / 2.0F + var20
            },
            var13,
            var7,
            true,
            var6
         );
         if (var13 - 1.0F > 0.0F) {
            net.badlion.clientcommon.util.ap.b(
               new float[]{
                  var1 - var4 - var10 / 2.0F - var19,
                  var2 + var4 + var11 / 2.0F + var21,
                  var1 + var4 + var10 / 2.0F + var19,
                  var2 + var4 + var11 / 2.0F + var21,
                  var1,
                  var2 - var4 - var11 / 2.0F - var20
               },
               var13 - 1.0F,
               var7,
               true,
               var6
            );
            net.badlion.clientcommon.util.ap.b(
               new float[]{
                  var1 - var4 - var10 / 2.0F + var19,
                  var2 + var4 + var11 / 2.0F - var21,
                  var1 + var4 + var10 / 2.0F - var19,
                  var2 + var4 + var11 / 2.0F - var21,
                  var1,
                  var2 - var4 - var11 / 2.0F + var20
               },
               var13 - 1.0F,
               var7,
               true,
               var6
            );
         }
      }
   }

   private void a(float var1, float var2, float var3, net.badlion.clientcommon.util.U var4, boolean var5, boolean var6) {
      net.badlion.clientcommon.util.U var7 = this.outlineColor.Ay();
      if (this.vanillaBlendering.booleanValue()) {
         var4 = net.badlion.clientcommon.util.W.ij(-1);
         var7 = net.badlion.clientcommon.util.W.ij(-1);
      }

      if (var6) {
         float var8 = 4.0F + 3.0F * this.multiplier.floatValue() + (this.width + this.height) / 2.0F;
         if (this.outline.booleanValue()) {
            net.badlion.clientcommon.util.ap.b(new float[]{var1, var2}, var8 + this.outlineThickness.floatValue(), var7, true, var5);
         }

         if (this.bee()) {
            float var9 = 1.0F;
            if (net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
               var9 = net.badlion.clientcommon.util.cb.bCT();
            }

            float var10 = var8 / 2.0F / var9;
            net.badlion.clientcommon.util.ap.e(var1, var2, var10, var10 - 0.01F, this.caB);
         } else if (net.badlion.a.db.getInstance().fr().is1_17AndUp()) {
            float var12 = var8 / 2.0F / net.badlion.clientcommon.util.cb.bCT();
            gI.b(var1 - var12, var2 - var12, var12 * 2.0F, var12 * 2.0F, var12, this.caB);
         } else {
            net.badlion.clientcommon.util.ap.b(new float[]{var1, var2}, var8, var4, true, var5);
         }
      } else {
         float var11 = this.width / 2.0F * var3;
         float var13 = this.height / 2.0F * var3;
         if (this.bee()) {
            net.badlion.clientcommon.util.ap.d(var1 - var11, var2 - var13, var1 + var11 + 1.0F, var2 + var13 + 1.0F, this.caB);
         } else {
            net.badlion.clientcommon.util.ap.e(var1 - var11, var2 - var13, var1 + var11 + 1.0F, var2 + var13 + 1.0F, var4, var5);
         }

         if (this.outline.booleanValue()) {
            net.badlion.clientcommon.util.ap.b(
               var1 - var11 - 1.0F, var2 - var13 - 1.0F, var1 + var11 + 1.0F, var2 + var13 + 1.0F, var7, this.outlineThickness.floatValue() * var3, var5
            );
         }
      }
   }

   private void a(float var1, float var2, float var3, float var4, net.badlion.clientcommon.util.U var5, boolean var6, boolean var7) {
      net.badlion.clientcommon.util.U var8 = this.outlineColor.Ay();
      if (this.vanillaBlendering.booleanValue()) {
         var5 = net.badlion.clientcommon.util.W.ij(-1);
         var8 = net.badlion.clientcommon.util.W.ij(-1);
      }

      if (var6) {
         net.badlion.a.db.iW.aes();
         net.badlion.a.db.iW.s(var1 - 0.5F, var2, 0.0F);
         net.badlion.a.db.iW.A(45.0F, 0.0F, 0.0F, 1.0F);
         var1 = 0.0F;
         var2 = 0.0F;
      }

      float var9 = this.thickness / 2.0F * var3;
      float var10 = (this.outline.booleanValue() ? this.outlineThickness.floatValue() : 0.0F) * var3;
      float var11 = var4 * var3 + var9 + var10;
      float var12 = this.width * var3;
      float var13 = this.height * var3;
      this.a(var11 + var1, -var9 + var2, var11 + var12 + var1, var9 + var2, var5, var7, var10, var8);
      this.a(-var11 - var12 + var1, -var9 + var2, -var11 + var1, var9 + var2, var5, var7, var10, var8);
      this.a(-var9 + var1, var11 + var2, var9 + var1, var11 + var13 + var2, var5, var7, var10, var8);
      this.a(-var9 + var1, -var11 - var13 + var2, var9 + var1, -var11 + var2, var5, var7, var10, var8);
      if (var6) {
         net.badlion.a.db.iW.aet();
      }
   }

   private void a(
      float var1, float var2, float var3, float var4, net.badlion.clientcommon.util.U var5, boolean var6, float var7, net.badlion.clientcommon.util.U var8
   ) {
      if (this.bee()) {
         net.badlion.clientcommon.util.ap.d(var1, var2, var3, var4, this.caB);
      } else {
         net.badlion.clientcommon.util.ap.e(var1, var2, var3, var4, var5, var6);
      }

      if (var7 > 0.0F) {
         net.badlion.clientcommon.util.ap.e(var1 - var7, var2 - var7, var1, var4 + var7, var8, var6);
         net.badlion.clientcommon.util.ap.e(var3 + var7, var2 - var7, var3, var4 + var7, var8, var6);
         net.badlion.clientcommon.util.ap.e(var1, var4 + var7, var3, var4, var8, var6);
         net.badlion.clientcommon.util.ap.e(var1, var2 - var7, var3, var2, var8, var6);
      }
   }

   private void b(float var1, float var2, float var3, float var4, net.badlion.clientcommon.util.U var5, boolean var6) {
      float var7 = this.thickness * var3;
      float var8 = this.outlineThickness.floatValue() * var3;
      var4 *= var3;
      net.badlion.clientcommon.util.U var9 = this.outlineColor.Ay();
      if (this.vanillaBlendering.booleanValue()) {
         var5 = net.badlion.clientcommon.util.W.ij(-1);
         var9 = net.badlion.clientcommon.util.W.ij(-1);
      }

      FloatBuffer var10 = net.badlion.a.db.je.createDirectFloatBuffer(16);
      net.badlion.a.db.iW.g(2850, var10);
      int var11 = (int)var10.get(1);
      if (var7 > var11) {
         var7 = var11;
      }

      if (var8 > var11) {
         var8 = var11;
      }

      if (this.bee()) {
         var7 = this.thickness * var3;
         net.badlion.clientcommon.util.ap.e(var1, var2, var4, var7, this.caB);
      } else {
         net.badlion.clientcommon.util.ap.b(var1, var2, var4, var7, var5, true, var6);
      }

      if (this.outline.getValue()) {
         float var12 = (var7 + var8) / 3.0F;
         net.badlion.clientcommon.util.ap.b(var1, var2, var4 + var12, var8, var9, true, var6);
         net.badlion.clientcommon.util.ap.b(var1, var2, var4 - var12, var8, var9, true, var6);
      }
   }

   private void c(float var1, float var2, float var3, float var4, net.badlion.clientcommon.util.U var5, boolean var6) {
      net.badlion.clientcommon.util.U var7 = this.outlineColor.Ay();
      var1 -= 0.5F;
      var2 -= 0.5F;
      float var8 = var3 * this.thickness;
      float var9 = var3 * this.outlineThickness.floatValue();
      var4 *= var3;
      if (this.vanillaBlendering.booleanValue()) {
         var5 = net.badlion.clientcommon.util.W.ij(-1);
         var7 = net.badlion.clientcommon.util.W.ij(-1);
      }

      if (this.outline.getValue()) {
         net.badlion.clientcommon.util.ap.a(var1 - var4 + 1.0F, var2 - var4 + 1.0F, var1 + var4 - 1.0F, var2 + var4 - 1.0F, var7, var9, var6);
         net.badlion.clientcommon.util.ap.b(var1 - var4 - var8, var2 - var4 - var8, var1 + var4 + var8, var2 + var4 + var8, var7, var9, var6);
      }

      if (this.bee()) {
         net.badlion.clientcommon.util.ap.d(var1 - var4 - var8 + 1.0F, var2 - var4 - var8 + 1.0F, var1 + var4 + var8, var2 - var4 + 1.0F, this.caB);
         net.badlion.clientcommon.util.ap.d(var1 - var4 - var8 + 1.0F, var2 + var4, var1 + var4 + var8, var2 + var4 + var8, this.caB);
         net.badlion.clientcommon.util.ap.d(var1 - var4 - var8 + 1.0F, var2 - var4 + 1.0F, var1 - var4 + 1.0F, var2 + var4, this.caB);
         net.badlion.clientcommon.util.ap.d(var1 + var4, var2 - var4 + 1.0F, var1 + var4 + var8, var2 + var4, this.caB);
      } else {
         net.badlion.clientcommon.util.ap.e(var1 - var4 - var8 + 1.0F, var2 - var4 - var8 + 1.0F, var1 + var4 + var8, var2 - var4 + 1.0F, var5, var6);
         net.badlion.clientcommon.util.ap.e(var1 - var4 - var8 + 1.0F, var2 + var4, var1 + var4 + var8, var2 + var4 + var8, var5, var6);
         net.badlion.clientcommon.util.ap.e(var1 - var4 - var8 + 1.0F, var2 - var4 + 1.0F, var1 - var4 + 1.0F, var2 + var4, var5, var6);
         net.badlion.clientcommon.util.ap.e(var1 + var4, var2 - var4 + 1.0F, var1 + var4 + var8, var2 + var4, var5, var6);
      }

      net.badlion.a.db.iW.ci(2.0F);
   }

   private void d(float var1, float var2, float var3, float var4, net.badlion.clientcommon.util.U var5, boolean var6) {
      var4 = Math.max(1.0F, var4);
      int var7 = (int)(this.width * var3);
      int var8 = (int)(this.height * 2.0F * var3);
      net.badlion.clientcommon.util.U var9 = this.outlineColor.Ay();
      if (this.vanillaBlendering.booleanValue()) {
         var5 = net.badlion.clientcommon.util.W.ij(-1);
         var9 = net.badlion.clientcommon.util.W.ij(-1);
      }

      float var10 = this.thickness * var3 * 2.0F;
      float var11 = this.outlineThickness.floatValue() * var3 * 2.0F;
      float var12 = var10 / 2.0F;
      float var13 = var11 / 2.0F;
      if (this.outline.getValue()) {
         net.badlion.clientcommon.util.ap.a(var1 - var7 - var4, var2 + var8 + var13, var1, var2 + var13, var9, var6, var11);
         net.badlion.clientcommon.util.ap.a(var1, var2 + var13, var1 + var7 + var4, var2 + var8 + var13, var9, var6, var11);
         float var16 = var2 + (var11 + var10);
         net.badlion.clientcommon.util.ap.a(var1 - var7 - var4, var16 + var8 + var13, var1, var16 + var13, var9, var6, var11);
         net.badlion.clientcommon.util.ap.a(var1, var16 + var13, var1 + var7 + var4, var16 + var8 + var13, var9, var6, var11);
         var2 = var16 - var10;
         float var14 = (float)Math.atan2(var2 + var13 - (var2 + var8 + var13), var1 - (var1 - var7 - var4));
         float var15 = (float)(var13 * Math.tan(var14));
         net.badlion.clientcommon.util.ap.a(
            var1 - var7 - var4 - var13, var2 + var8 + var12 - var15, var1 - var7 - var4, var2 + var8 + var12, var9, var6, var11 * 2.0F + var10
         );
         net.badlion.clientcommon.util.ap.a(
            var1 + var7 + var4, var2 + var8 + var12, var1 + var7 + var4 + var13, var2 + var8 + var12 - var15, var9, var6, var11 * 2.0F + var10
         );
      }

      net.badlion.clientcommon.util.ap.a(var1 - var7 - var4, var2 + var8 + var12, var1, var2 + var12, var5, var6, var10);
      net.badlion.clientcommon.util.ap.a(var1, var2 + var12, var1 + var7 + var4, var2 + var8 + var12, var5, var6, var10);
   }

   @aBP
   public static void renderDefaultCrosshair(int var0, int var1) {
      WC var2 = net.badlion.a.db.minecraft.getGameSettings();
      if (!net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() || var2.ahf() <= 0) {
         if (!net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            aaW.b var3 = aaW.d(aaW.c.CROSSHAIR);
            boolean var4 = aaW.b(var3);
            if (var4) {
               var0 = aaW.b(aaW.c.CROSSHAIR);
               var1 = aaW.c(aaW.c.CROSSHAIR);
               net.badlion.clientcommon.util.aF.glPushMatrix();
               aaW.a(aaW.c.CROSSHAIR);
            }

            net.badlion.a.db.minecraft.UT().k(var0 / 2 - 7, var1 / 2 - 7, 0, 0, 16, 16);
            if (var4) {
               aaW.eG(true);
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         }
      }
   }

   @aBP
   public static void renderDefaultCrosshair(int var0, int var1, BiConsumer<Integer, Integer> var2) {
      WC var3 = net.badlion.a.db.minecraft.getGameSettings();
      if (!net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() || var3.ahf() <= 0) {
         if (!net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            aaW.b var4 = aaW.d(aaW.c.CROSSHAIR);
            boolean var5 = aaW.b(var4);
            if (var5) {
               var0 = aaW.b(aaW.c.CROSSHAIR);
               var1 = aaW.c(aaW.c.CROSSHAIR);
               net.badlion.clientcommon.util.aF.glPushMatrix();
               aaW.a(aaW.c.CROSSHAIR);
            }

            var2.accept(var0, var1);
            if (var5) {
               aaW.eG(true);
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         }
      }
   }

   private void beb() {
      net.badlion.clientcommon.util.aF.glPushMatrix();
      int var1 = net.badlion.clientcommon.util.cb.bCU();
      int var2 = net.badlion.clientcommon.util.cb.bCW();
      int var3 = var1 / 2 - 7;
      int var4 = var2 / 2 - 7;
      boolean var5 = this.presetVanillaBlending.booleanValue();
      net.badlion.a.db.iW.aem();
      net.badlion.a.db.jl.lZ(this.currentCanvasCrosshair);
      net.badlion.a.db.iW.adT();
      net.badlion.a.db.iW.adZ();
      if (var5) {
         net.badlion.a.db.iW.o(775, 769, 1, 0);
      }

      net.badlion.clientcommon.util.W.a(net.badlion.clientcommon.util.U.cEf);
      net.badlion.a.db.iY.c(var3, var4, 0.0F, 0.0F, 16, 16, 16.0F, 16.0F);
      net.badlion.clientcommon.util.W.a(net.badlion.clientcommon.util.U.cEf);
      net.badlion.a.db.iW.o(770, 771, 1, 0);
      net.badlion.a.db.iW.aea();
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   private void gm(boolean var1) {
      net.badlion.clientcommon.util.aF.glPushMatrix();
      double var2 = net.badlion.clientcommon.util.cb.bCV();
      double var4 = net.badlion.clientcommon.util.cb.bCX();
      double var6 = 1.0;
      double var8 = 0.0;
      double var10 = 0.0;
      if (!var1) {
         switch (this.scale) {
            case AUTO:
               var6 = net.badlion.a.db.minecraft.getGameSettings().aho();
               if (var6 == 0.0) {
                  var6 = 4.0;
               }
               break;
            case SMALL:
               var6 = 1.5;
               break;
            case MEDIUM:
               var6 = 2.0;
               break;
            case LARGE:
               var6 = 3.0;
         }

         var6 += this.bonusScale.doubleValue() * var6;
         var8 = var2 / 2.0 - 8.0 * var6;
         var10 = var4 / 2.0 - 8.0 * var6;
      }

      boolean var12 = this.presetVanillaBlending.booleanValue();
      net.badlion.clientcommon.util.U var13 = this.presetColor.Ay();
      net.badlion.a.db.iW.aem();
      net.badlion.a.db.minecraft.UM().q(this.preset.getTexture());
      net.badlion.a.db.iW.adT();
      net.badlion.a.db.iW.adZ();
      if (var12) {
         var13 = net.badlion.clientcommon.util.U.cEf;
         net.badlion.a.db.iW.o(775, 769, 1, 0);
      }

      if (this.presetColor.brj() && !var12) {
         net.badlion.a.db.iW.dg(7425);
         net.badlion.a.db.iW.z(var8, var10, 0.0);
         net.badlion.a.db.iW.y(var6, var6, 1.0);
         gI.a(0.0F, 0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 16.0F, 16.0F, this.presetColor);
         net.badlion.a.db.iW.dg(7424);
      } else {
         net.badlion.clientcommon.util.W.a(var13);
         net.badlion.a.db.iW.z(var8, var10, 0.0);
         net.badlion.a.db.iW.y(var6, var6, 1.0);
         net.badlion.a.db.iY.c(0, 0, 0.0F, 0.0F, 16, 16, 16.0F, 16.0F);
         net.badlion.clientcommon.util.W.a(net.badlion.clientcommon.util.U.cEf);
      }

      net.badlion.a.db.iW.o(770, 771, 1, 0);
      net.badlion.a.db.iW.aea();
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   public void b(Preset var1) {
      qk var2 = new qk(LC.b("Delete Preset"), LC.b("Are you sure you want to delete this preset?"), LC.b("Yes"), LC.b("No"), var2x -> {
         if (var2x) {
            this.savedPresets.remove(var1);
            this.favouritesSaved.remove(var1);
            this.preset = (Preset)(this.savedPresets.isEmpty() ? cbf : this.savedPresets).get(0);
            net.badlion.a.db.getInstance().fI().e(net.badlion.a.db.getInstance().fI().Ac());
         }
      });
      net.badlion.a.db.getInstance().fI().a(var2, true);
   }

   public void bec() {
      this.currentCanvasCrosshair = null;
      this.cbh = null;
   }

   public void d(Ct.a var1) {
      this.currentCanvasCrosshair = var1.getKey();
      this.cbh = var1;
   }

   public Preset bed() {
      return this.preset;
   }

   public boolean bee() {
      return this.caB.bqU() == aCN.a.CHROMA && this.vanillaBlendering.isFalse();
   }

   public net.badlion.clientcommon.mods.render.crosshair.a bef() {
      return this.mode;
   }

   public net.badlion.clientcommon.mods.render.crosshair.b beg() {
      return this.scale;
   }

   public float getWidth() {
      return this.width;
   }

   public float getHeight() {
      return this.height;
   }

   public float beh() {
      return this.gap;
   }

   public MutableDouble bei() {
      return this.bonusScale;
   }

   public net.badlion.clientcommon.util.az bej() {
      return this.visibleThirdPerson;
   }

   public String bek() {
      return this.currentCanvasCrosshair;
   }

   public Cs.a bel() {
      return this.mirrorType;
   }

   public static enum a {
      CIRCLE(LC.cW("Circle")),
      SQUARE(LC.cW("Square"));

      private final String displayName;

      private a(String var3) {
         this.displayName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.displayName);
      }
   }

   public static enum b {
      CROSS(LC.cW("Cross")),
      CIRCLE(LC.cW("Circle")),
      ARROW(LC.cW("Arrow")),
      TRIANGLE(LC.cW("Triangle")),
      SQUARE(LC.cW("Square")),
      DOT(LC.cW("Dot")),
      CIRCLE_DOT(LC.cW("Circle Dot")),
      X("X"),
      NONE(LC.cW("None"));

      private final String displayName;

      private b(String var3) {
         this.displayName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.displayName);
      }
   }
}
