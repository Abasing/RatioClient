package net.badlion.a;

import org.jetbrains.annotations.Nullable;

final class RP implements Ui<Float> {
   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().s(var1 / 100.0F);
   }
}
