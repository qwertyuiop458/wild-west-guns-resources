/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

public final class GloftWWGU
extends MIDlet {
    static e var_e_a;
    public static GloftWWGU var_GloftWWGU_a;

    public GloftWWGU() {
        var_GloftWWGU_a = this;
    }

    public final void startApp() {
        if (var_e_a == null) {
            var_e_a = new e((Object)this, null);
            var_e_a.void_b();
            p.var_javax_microedition_lcdui_Display_a = Display.getDisplay((MIDlet)this);
            p.var_javax_microedition_lcdui_Display_a.setCurrent((Displayable)var_e_a);
        }
    }

    public final void pauseApp() {
    }

    public final void destroyApp(boolean bl) {
        if (var_e_a != null) {
            e.void_i();
            p.r();
            var_e_a = null;
        }
    }

    static {
        var_e_a = null;
    }
}

