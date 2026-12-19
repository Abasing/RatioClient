package net.badlion.a;

public enum ace {
   SETTINGS("settings", acl.class),
   LOCALE("locale", aci.class),
   LOGIN("login", acj.class),
   KEEP_ALIVE("keepalive", ach.class),
   TIP("tip", acm.class),
   LOGOUT("logout", ack.class);

   private final String endpoint;
   private final Class<?> replyClass;

   private ace(String var3, Class<?> var4) {
      this.endpoint = var3;
      this.replyClass = var4;
   }

   public String getEndpoint() {
      return this.endpoint;
   }

   public Class<?> getReplyClass() {
      return this.replyClass;
   }
}
