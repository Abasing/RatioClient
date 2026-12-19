package net.minecraft.realms;

public class RealmsSliderButton extends RealmsButton {
   public float value = 1.0F;
   public boolean sliding;
   private final float minValue;
   private final float maxValue;
   private int steps;

   public RealmsSliderButton(int var1, int var2, int var3, int var4, int var5, int var6) {
      this(snowman, snowman, snowman, snowman, snowman, 0, 1.0F, snowman);
   }

   public RealmsSliderButton(int var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8) {
      super(snowman, snowman, snowman, snowman, 20, "");
      this.minValue = snowman;
      this.maxValue = snowman;
      this.value = this.toPct(snowman);
      this.getProxy().j = this.getMessage();
   }

   public String getMessage() {
      return "";
   }

   public float toPct(float var1) {
      return ns.a((this.clamp(snowman) - this.minValue) / (this.maxValue - this.minValue), 0.0F, 1.0F);
   }

   public float toValue(float var1) {
      return this.clamp(this.minValue + (this.maxValue - this.minValue) * ns.a(snowman, 0.0F, 1.0F));
   }

   public float clamp(float var1) {
      snowman = this.clampSteps(snowman);
      return ns.a(snowman, this.minValue, this.maxValue);
   }

   protected float clampSteps(float var1) {
      if (this.steps > 0) {
         snowman = this.steps * Math.round(snowman / this.steps);
      }

      return snowman;
   }

   @Override
   public int getYImage(boolean var1) {
      return 0;
   }

   @Override
   public void renderBg(int var1, int var2) {
      if (this.getProxy().m) {
         if (this.sliding) {
            this.value = (float)(snowman - (this.getProxy().h + 4)) / (this.getProxy().b() - 8);
            this.value = ns.a(this.value, 0.0F, 1.0F);
            float snowman = this.toValue(this.value);
            this.clicked(snowman);
            this.value = this.toPct(snowman);
            this.getProxy().j = this.getMessage();
         }

         ave.A().P().a(WIDGETS_LOCATION);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.blit(this.getProxy().h + (int)(this.value * (this.getProxy().b() - 8)), this.getProxy().i, 0, 66, 4, 20);
         this.blit(this.getProxy().h + (int)(this.value * (this.getProxy().b() - 8)) + 4, this.getProxy().i, 196, 66, 4, 20);
      }
   }

   @Override
   public void clicked(int var1, int var2) {
      this.value = (float)(snowman - (this.getProxy().h + 4)) / (this.getProxy().b() - 8);
      this.value = ns.a(this.value, 0.0F, 1.0F);
      this.clicked(this.toValue(this.value));
      this.getProxy().j = this.getMessage();
      this.sliding = true;
   }

   public void clicked(float var1) {
   }

   @Override
   public void released(int var1, int var2) {
      this.sliding = false;
   }
}
