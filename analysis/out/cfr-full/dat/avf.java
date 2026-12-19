/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 */
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.fs;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class avf {
    public int a;
    public int b;

    public void a() {
        Mouse.setGrabbed((boolean)true);
        this.a = 0;
        this.b = 0;
    }

    public void b() {
        if (ais.bhd.aEW()) {
            Mouse.setCursorPosition((int)(Display.getWidth() / 2), (int)(Display.getHeight() / 2));
        }
        Mouse.setGrabbed((boolean)false);
    }

    public void c() {
        int n2 = Mouse.getDX();
        int n3 = Mouse.getDY();
        fs fs2 = new fs(n2, n3);
        db.getInstance().getWrapper().getActiveModProfile().passEvent(fs2);
        if (fs2.isCancelled()) {
            n3 = 0;
            n2 = 0;
        }
        this.a = n2;
        this.b = n3;
    }
}

