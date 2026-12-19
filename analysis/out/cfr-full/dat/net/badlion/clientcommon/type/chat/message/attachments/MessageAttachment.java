/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import net.badlion.a.aBP;
import net.badlion.clientcommon.type.chat.message.attachments.b;
import net.badlion.clientcommon.type.chat.message.attachments.c;

public interface MessageAttachment {
    public void setData(String var1);

    public void bqp();

    public String toJson();

    public Types bqo();

    @aBP
    public static abstract class Types
    extends Enum<Types> {
        public static final /* enum */ Types MOD_PROFILE = new c("Profile");
        private final String displayName;
        private static final /* synthetic */ Types[] $VALUES;

        public static Types[] values() {
            return (Types[])$VALUES.clone();
        }

        public static Types valueOf(String string) {
            return Enum.valueOf(Types.class, string);
        }

        private Types(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public abstract MessageAttachment createMessageAttachment();

        /* synthetic */ Types(String string, int n2, String string2, b b2) {
            this(string2);
        }

        static {
            $VALUES = new Types[]{MOD_PROFILE};
        }
    }
}

