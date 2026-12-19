package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@aBN
public class do {
   private static final Set<String> IGNORED_MODS = new HashSet<>();
   private Map<String, Boolean> mods = new HashMap<>();

   public do() {
      for (Yq var2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (!IGNORED_MODS.contains(var2.getName()) && !(var2 instanceof atO) && !(var2 instanceof auV)) {
            this.mods.put(var2.getName(), var2.isEnabled());
         }
      }
   }

   static {
      IGNORED_MODS.add("Notifications");
   }
}
