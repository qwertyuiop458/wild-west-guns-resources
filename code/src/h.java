/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

final class h
implements Runnable {
    int var_int_a;
    int var_int_b;
    int var_int_c;
    j var_j_a;
    private int var_int_d;
    private int var_int_e;
    private int var_int_f;
    private int var_int_g;
    private boolean var_boolean_a;
    private int var_int_h;
    private static int var_int_i;
    private int var_int_j;
    private static int var_int_k;
    private static final int l;
    private static int m;
    private static int n;
    private static boolean var_boolean_b;
    private static byte[][] var_byte_arr_arr_a;
    private static int[] var_int_arr_a;
    private static boolean var_boolean_c;
    private static Player[] var_javax_microedition_media_Player_arr_a;
    private static Player[] var_javax_microedition_media_Player_arr_b;
    private static int[] var_int_arr_b;
    private static int[] var_int_arr_c;
    private static int[] var_int_arr_d;
    private static int[] var_int_arr_e;
    private static int[] var_int_arr_f;
    private static int[] var_int_arr_g;
    private static int[] var_int_arr_h;
    private static int[] var_int_arr_i;
    private static int[] var_int_arr_j;
    private static short[] var_short_arr_a;
    private static short[] var_short_arr_b;
    private static boolean var_boolean_d;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static final int s;
    private static int[] var_int_arr_k;
    private static int[][] var_int_arr_arr_a;
    private static byte[][][] var_byte_arr_arr_arr_a;
    private static Image[][] var_javax_microedition_lcdui_Image_arr_arr_a;
    private static Graphics[][] var_javax_microedition_lcdui_Graphics_arr_arr_a;
    private static int[][][] var_int_arr_arr_arr_a;
    private static int t;
    private static j[] var_j_arr_a;

    h() {
        this.f();
    }

    h(j j2, int n2, int n3) {
        this.f();
        this.var_int_a = n2;
        this.var_int_b = n3;
        v0.var_j_a = j2;
        if (j2 != null) {
            this.void_b(var_int_k, -1);
            return;
        }
        this.var_int_d = var_int_k;
    }

    private void f() {
        this.var_int_a = 0;
        this.var_int_b = 0;
        this.var_int_d = var_int_k;
        this.var_int_e = 0;
        this.var_j_a = null;
        this.var_int_c = 0;
        this.var_int_f = 0;
        this.var_int_g = 1;
        this.var_int_j = -1;
        this.var_boolean_a = true;
        this.var_int_h = -1;
    }

    final void void_a(int n2, int n3) {
        this.var_int_a = n2;
        this.var_int_b = n3;
    }

    final j j_a() {
        return this.var_j_a;
    }

    final void void_a(int n2) {
        this.void_b(93, -1);
    }

    final void a(int n2, int n3, boolean bl) {
        if (bl) {
            this.void_b(var_int_k, 1);
        }
        this.void_b(n2, n3);
    }

    final void void_b(int n2, int n3) {
        if (this.var_boolean_a || n2 != this.var_int_d) {
            int n4;
            this.var_int_d = n2;
            h h2 = this;
            if (h2.var_int_d < 0) {
                n4 = -1;
            } else {
                int n5;
                int n6 = h2.int_e();
                for (n5 = 0; n5 > n6; n5 -= n6) {
                }
                h2.var_int_e = n5;
                h2.var_int_f = 0;
                n4 = n5;
            }
            this.var_int_g = n3 - 1;
            this.var_boolean_a = false;
        }
    }

    final int int_a() {
        return this.var_int_d;
    }

    final int int_b() {
        return this.var_int_e;
    }

    final int int_c() {
        if (this.var_j_a == null || this.var_int_d == var_int_k) {
            return -1;
        }
        return this.var_j_a.int_e(this.var_int_d, this.var_int_e);
    }

    final int int_d() {
        return this.var_j_a.int_a();
    }

    final int int_e() {
        if (this.var_int_d >= 0) {
            return this.var_j_a.int_a(this.var_int_d);
        }
        return -1;
    }

    final boolean boolean_a() {
        if (this.var_int_d < 0) {
            return true;
        }
        if (this.var_int_g < 0) {
            return false;
        }
        return this.var_boolean_a;
    }

    final void void_a() {
        if (this.var_int_d < 0) {
            return;
        }
        if (this.var_int_h != -1) {
            p.void_k(11);
            p.void_m(this.var_int_h);
        }
        if (this.var_int_j != -1) {
            int n2 = this.var_j_a.h();
            this.var_j_a.void_e(this.var_int_j);
            this.var_j_a.a(p.var_javax_microedition_lcdui_Graphics_a, this.var_int_d, this.var_int_e, this.var_int_a, this.var_int_b, this.var_int_c, 0, 0);
            this.var_j_a.void_e(n2);
        } else {
            this.var_j_a.a(p.var_javax_microedition_lcdui_Graphics_a, this.var_int_d, this.var_int_e, this.var_int_a, this.var_int_b, this.var_int_c, 0, 0);
        }
        p.x();
    }

    final void void_b() {
        this.void_b(1);
    }

    final void void_b(int n2) {
        if (this.var_boolean_a || this.var_int_d < 0) {
            return;
        }
        h h2 = this;
        int n3 = h2.var_int_d >= 0 ? h2.var_j_a.int_a(h2.var_int_d, h2.var_int_e) * var_int_i : 0;
        if (n3 == 0) {
            return;
        }
        if (this.var_int_f >= n3) {
            this.var_int_f -= n3;
            if (this.var_int_e < this.var_j_a.int_a(this.var_int_d) - 1) {
                ++this.var_int_e;
            } else if (this.var_int_g == 0) {
                this.var_boolean_a = true;
            } else {
                if (this.var_int_g > 0) {
                    --this.var_int_g;
                }
                this.var_int_e = 0;
            }
        }
        ++this.var_int_f;
    }

    private static final int int_c(int n2) {
        while (n2 >= 7) {
            n2 -= 7;
        }
        while (n2 < 0) {
            n2 += 7;
        }
        return n2;
    }

    private static final int int_a(int n2, int n3) {
        return n2 * 7 * 5 + n3 * 5;
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8;
        if (!var_boolean_b) {
            return;
        }
        int n9 = var_int_arr_h[n2];
        int n10 = var_int_arr_i[n2];
        n9 = h.int_c(n9 + n10);
        for (int i2 = 0; i2 < n10; ++i2) {
            n8 = h.int_c(n9 - i2 - 1);
            if (var_int_arr_g[n8 = h.int_a(n2, n8)] != n3 || (n3 == 3 || n3 == 1) && var_int_arr_g[n8 + 2] < n5) continue;
            h.var_int_arr_g[n8] = 0;
        }
        n8 = h.int_a(n2, n9);
        h.var_int_arr_g[n8] = n3;
        h.var_int_arr_g[n8 + 1] = n4;
        h.var_int_arr_g[n8 + 2] = n5;
        h.var_int_arr_g[n8 + 3] = n6;
        h.var_int_arr_g[n8 + 4] = n7;
        int n11 = n2;
        var_int_arr_i[n11] = var_int_arr_i[n11] + 1;
    }

    private static void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        h.a(n2, n3, n4, n5, n6, n7);
    }

    private static final void c(int n2, int n3) {
        h.b(n2, n3, -1, -1, -1, -1);
    }

    private static void a(int n2, int[] nArray) {
        nArray[5] = var_int_arr_i[n2];
        if (var_int_arr_i[n2] > 0) {
            int n3 = h.int_a(n2, var_int_arr_h[n2]);
            System.arraycopy(var_int_arr_g, n3, nArray, 0, 5);
            h.var_int_arr_h[n2] = h.int_c(var_int_arr_h[n2] + 1);
            int n4 = n2;
            var_int_arr_i[n4] = var_int_arr_i[n4] - 1;
        }
    }

    static void void_c(int n2) {
        var_javax_microedition_media_Player_arr_a = new Player[l];
        var_javax_microedition_media_Player_arr_b = new Player[60];
        var_int_arr_b = new int[l];
        var_int_arr_c = new int[l];
        var_int_arr_d = new int[l];
        var_int_arr_e = new int[l];
        var_int_arr_f = new int[l];
        var_int_arr_g = new int[l * 7 * 5];
        var_int_arr_h = new int[l];
        var_int_arr_i = new int[l];
        var_int_arr_j = new int[6];
        for (n2 = 0; n2 < l; ++n2) {
            h.var_int_arr_b[n2] = -1;
            h.var_int_arr_h[n2] = 0;
            h.var_int_arr_i[n2] = 0;
        }
        n = 60;
        var_byte_arr_arr_a = new byte[60][];
        var_int_arr_a = new int[n];
        m = 100;
        var_boolean_b = true;
    }

    static final void a(String string, int n2) {
        boolean bl = true;
        Object object = string;
        if (var_boolean_b && n2 >= 0) {
            p.void_a((String)object);
            byte[] byArray = p.byte_arr_a(n2);
            object = byArray;
            boolean bl2 = true;
            int n3 = n2;
            n2 = p.g_;
            object = byArray;
            if (var_boolean_b) {
                if (object == null || ((Object)object).length <= 0) {
                    return;
                }
                h.var_byte_arr_arr_a[n3] = (byte[])object;
                h.var_int_arr_a[n3] = n2;
                if (bl2) {
                    h.var_javax_microedition_media_Player_arr_b[n3] = Manager.createPlayer((InputStream)new ByteArrayInputStream(var_byte_arr_arr_a[n3]), (String)p.java_lang_String_b(var_int_arr_a[n3]));
                    h.var_byte_arr_arr_a[n3] = null;
                }
            }
        }
    }

    static boolean boolean_a(int n2) {
        if (var_byte_arr_arr_a != null && n2 < var_byte_arr_arr_a.length && var_byte_arr_arr_a[n2] != null) {
            return true;
        }
        return var_javax_microedition_media_Player_arr_b != null && n2 < var_javax_microedition_media_Player_arr_b.length && var_javax_microedition_media_Player_arr_b[n2] != null;
    }

    static void d(int n2) {
        if (!var_boolean_b) {
            return;
        }
        if (n2 < 0) {
            return;
        }
        h.var_byte_arr_arr_a[n2] = null;
        if (var_javax_microedition_media_Player_arr_b != null && var_javax_microedition_media_Player_arr_b[n2] != null) {
            var_javax_microedition_media_Player_arr_b[n2].close();
        }
        h.var_javax_microedition_media_Player_arr_b[n2] = null;
        for (int i2 = 0; i2 < l; ++i2) {
            int n3 = i2;
            if (n2 != (var_boolean_b && var_int_arr_b != null ? var_int_arr_b[n3] : -1)) continue;
            h.var_int_arr_d[i2] = 0;
            h.var_javax_microedition_media_Player_arr_a[i2] = null;
        }
        p.u();
    }

    static void a(int n2, int n3, int n4, int n5, int n6) {
        if (n3 < 0) {
            return;
        }
        h.b(0, 3, n3, n6, 100, n4);
    }

    static final void e(int n2) {
        h.c(n2, 4);
    }

    static final void f(int n2) {
        h.c(0, 5);
    }

    static final void g(int n2) {
        h.c(0, 6);
    }

    private static void void_b(int n2, int n3, int n4) {
        if (var_int_arr_d[n2] == 2 && var_int_arr_c[n2] < n4) {
            return;
        }
        if (var_int_arr_b[n2] == n3 && var_int_arr_d[n2] != 0) {
            return;
        }
        n4 = var_int_arr_b[n2];
        h.l(n2);
        h.var_javax_microedition_media_Player_arr_a[n2] = var_javax_microedition_media_Player_arr_b[n3];
        if (var_javax_microedition_media_Player_arr_a[n2] == null) {
            if (var_byte_arr_arr_a[n3] == null) {
                return;
            }
            h.var_javax_microedition_media_Player_arr_a[n2] = Manager.createPlayer((InputStream)new ByteArrayInputStream(var_byte_arr_arr_a[n3]), (String)p.java_lang_String_b(var_int_arr_a[n3]));
        }
        if (var_javax_microedition_media_Player_arr_a[n2] == null) {
            return;
        }
        var_javax_microedition_media_Player_arr_a[n2].realize();
        h.var_int_arr_d[n2] = 1;
        h.var_int_arr_b[n2] = n3;
        if (n4 >= 0 && n4 < n) {
            n2 = n4;
            if ((!var_boolean_b ? -1 : (n2 < 0 || n2 >= n || var_javax_microedition_media_Player_arr_b == null || var_javax_microedition_media_Player_arr_b[n2] == null ? -1 : var_javax_microedition_media_Player_arr_b[n2].getState())) == 400) {
                var_javax_microedition_media_Player_arr_b[n4].stop();
            }
        }
    }

    static void h(int n2) {
        if (!var_boolean_b) {
            return;
        }
        m = 100;
        try {
            for (n2 = 0; n2 < l; ++n2) {
                int n3 = var_int_arr_e[n2];
                n3 = n2;
                if (var_boolean_b && var_javax_microedition_media_Player_arr_a[n3] != null) continue;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static void void_c() {
        if (var_boolean_b) {
            for (int i2 = 0; i2 < l; ++i2) {
                int[] nArray = var_int_arr_j;
                int n2 = i2;
                h.a(n2, nArray);
                if (var_int_arr_j[5] <= 0) continue;
                if (var_int_arr_d[i2] == 2) {
                    try {
                        n2 = h.boolean_b(i2) ? 1 : 0;
                    }
                    catch (Exception exception) {
                        n2 = 0;
                    }
                    if (n2 == 0) {
                        h.var_int_arr_d[i2] = 1;
                    }
                }
                while (var_int_arr_j[5] > 0) {
                    try {
                        switch (var_int_arr_j[0]) {
                            case 1: {
                                h.void_b(i2, var_int_arr_j[1], var_int_arr_j[2]);
                                break;
                            }
                            case 2: {
                                h.l(i2);
                                break;
                            }
                            case 3: {
                                int n3 = var_int_arr_j[3];
                                int n4 = var_int_arr_j[4];
                                int n5 = var_int_arr_j[2];
                                int n6 = var_int_arr_j[1];
                                n2 = i2;
                                if (!p.var_boolean_A) {
                                    h.void_b(n2, n6, n5);
                                    if (!p.var_boolean_A && var_int_arr_d[n2] == 1) {
                                        if (var_javax_microedition_media_Player_arr_a[n2] == null) break;
                                        if (n4 == 0) {
                                            var_javax_microedition_media_Player_arr_a[n2].setLoopCount(-1);
                                        } else {
                                            var_javax_microedition_media_Player_arr_a[n2].setLoopCount(n4);
                                        }
                                        var_javax_microedition_media_Player_arr_a[n2].start();
                                        h.var_int_arr_d[n2] = 2;
                                        h.var_int_arr_e[n2] = n3;
                                        h.var_int_arr_f[n2] = n4;
                                        h.var_int_arr_c[n2] = n5;
                                        h.var_int_arr_b[n2] = n6;
                                    }
                                }
                                break;
                            }
                            case 4: {
                                n2 = i2;
                                if (var_javax_microedition_media_Player_arr_a[n2] != null) {
                                    var_javax_microedition_media_Player_arr_a[n2].stop();
                                    h.var_int_arr_d[n2] = 1;
                                    h.l(n2);
                                }
                                break;
                            }
                            case 5: {
                                n2 = i2;
                                if (var_int_arr_d[n2] == 2 && var_javax_microedition_media_Player_arr_a[n2] != null) {
                                    var_javax_microedition_media_Player_arr_a[n2].stop();
                                    h.var_int_arr_d[n2] = 3;
                                }
                                break;
                            }
                            case 6: {
                                n2 = i2;
                                if (var_int_arr_d[n2] == 3 && var_javax_microedition_media_Player_arr_a[n2] != null) {
                                    var_javax_microedition_media_Player_arr_a[n2].start();
                                    h.var_int_arr_d[n2] = 2;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    catch (Exception exception) {}
                    nArray = var_int_arr_j;
                    n2 = i2;
                    h.a(n2, nArray);
                }
            }
        }
    }

    public final void run() {
    }

    protected static boolean boolean_b(int n2) {
        if (!var_boolean_b) {
            return false;
        }
        if (n2 >= l || var_javax_microedition_media_Player_arr_a[n2] == null) {
            return false;
        }
        return var_javax_microedition_media_Player_arr_a[n2].getState() == 400;
    }

    private static void l(int n2) {
        if (!var_boolean_b) {
            return;
        }
        if (var_javax_microedition_media_Player_arr_a[n2] != null) {
            var_javax_microedition_media_Player_arr_a[n2].stop();
            int n3 = var_int_arr_b[n2];
            if (n3 < 0 || var_javax_microedition_media_Player_arr_b[n3] == null) {
                var_javax_microedition_media_Player_arr_a[n2].close();
            }
            h.var_javax_microedition_media_Player_arr_a[n2] = null;
            p.u();
        }
        h.var_int_arr_d[n2] = 0;
        h.var_int_arr_b[n2] = -1;
    }

    static void void_d() {
        int n2 = 0;
        while (n2 < l) {
            int n3 = n2++;
            h.c(n3, 4);
        }
        h.void_c();
    }

    static void void_e() {
        try {
            h.void_d();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static void void_a(int n2, int n3, int n4, int n5) {
        var_int_arr_k = new int[8];
        var_int_arr_arr_a = new int[o][18];
        var_javax_microedition_lcdui_Image_arr_arr_a = new Image[o][1];
        var_javax_microedition_lcdui_Graphics_arr_arr_a = new Graphics[o][1];
        var_byte_arr_arr_arr_a = new byte[o][2][];
        var_j_arr_a = new j[o];
        h.var_int_arr_k[2] = 30;
        h.var_int_arr_k[4] = 0;
        h.var_int_arr_k[5] = 30;
        h.var_int_arr_k[7] = 0;
        var_int_arr_arr_arr_a = new int[o][s][4];
        h.var_int_arr_k[0] = 640;
        h.var_int_arr_k[1] = 360;
        var_boolean_d = true;
    }

    private static void m(int n2) {
        try {
            h.var_javax_microedition_lcdui_Image_arr_arr_a[n2][0] = Image.createImage((int)var_int_arr_arr_a[n2][7], (int)var_int_arr_arr_a[n2][8]);
            h.var_javax_microedition_lcdui_Graphics_arr_arr_a[n2][0] = var_javax_microedition_lcdui_Image_arr_arr_a[n2][0].getGraphics();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static final boolean boolean_a(int n2, int n3) {
        return (var_int_arr_arr_a[n2][15] & n3) != 0;
    }

    private static final void b(int n2, int n3, boolean bl) {
        if (bl) {
            int[] nArray = var_int_arr_arr_a[n2];
            nArray[15] = nArray[15] | n3;
            return;
        }
        int[] nArray = var_int_arr_arr_a[n2];
        nArray[15] = nArray[15] & ~n3;
    }

    static void a(int n2, byte[] byArray, byte[] byArray2, byte[] byArray3, j j2, int n3, int n4, int n5, int n6) {
        int n7 = n2;
        n2 = 0;
        n6 = 0;
        n5 = 0;
        n4 = 16;
        n3 = 0;
        n2 = n7;
        if (var_boolean_d) {
            h.a(n2, false);
            h.var_byte_arr_arr_arr_a[n2][0] = byArray2;
            h.var_byte_arr_arr_arr_a[n2][1] = byArray3;
            h.var_int_arr_arr_a[n2][2] = p.short_a(byArray, 0);
            h.var_int_arr_arr_a[n2][3] = p.short_a(byArray, 2);
            h.var_int_arr_arr_a[n2][5] = var_int_arr_arr_a[n2][2] * var_int_arr_k[2];
            h.var_int_arr_arr_a[n2][6] = var_int_arr_arr_a[n2][3] * var_int_arr_k[5];
            h.var_j_arr_a[n2] = j2;
            if (n3 > -1) {
                int n8 = n2;
                int n9 = var_int_arr_k[0] % var_int_arr_k[2];
                int n10 = 1 + (n9 != 0 ? 1 : 0);
                h.var_int_arr_arr_a[n8][7] = var_int_arr_k[0] - n9 + n10 * var_int_arr_k[2];
                n9 = var_int_arr_k[1] % var_int_arr_k[5];
                n10 = 1 + (n9 != 0 ? 1 : 0);
                h.var_int_arr_arr_a[n8][8] = var_int_arr_k[1] - n9 + n10 * var_int_arr_k[5];
                if (n3 == n2) {
                    if (var_javax_microedition_lcdui_Image_arr_arr_a[n2][0] == null || var_javax_microedition_lcdui_Image_arr_arr_a[n2][0].getWidth() != var_int_arr_arr_a[n2][7] || var_javax_microedition_lcdui_Image_arr_arr_a[n2][0].getHeight() != var_int_arr_arr_a[n2][8]) {
                        h.m(n2);
                        h.b(n2, 64, true);
                    }
                } else {
                    h.var_javax_microedition_lcdui_Image_arr_arr_a[n2][0] = var_javax_microedition_lcdui_Image_arr_arr_a[n3][0];
                    h.var_javax_microedition_lcdui_Graphics_arr_arr_a[n2][0] = var_javax_microedition_lcdui_Graphics_arr_arr_a[n3][0];
                }
                h.b(n2, 4, true);
                if (h.boolean_a(n2, 64)) {
                    h.b(n2, 128, true);
                }
            }
            h.var_int_arr_arr_a[n2][9] = -1;
            h.var_int_arr_arr_a[n2][10] = -1;
            h.var_int_arr_arr_a[n2][11] = -1;
            h.var_int_arr_arr_a[n2][12] = -1;
            h.var_int_arr_arr_a[n2][0] = 1;
            h.var_int_arr_arr_a[n2][1] = 1;
            h.var_int_arr_arr_a[n2][13] = 0;
            h.var_int_arr_arr_a[n2][14] = 0;
            h.var_int_arr_arr_a[n2][16] = 0;
            h.var_int_arr_arr_a[n2][17] = 0;
            h.b(n2, 1, n5 == 1);
            h.b(n2, 16, n5 == 0);
            h.b(n2, 2, n6 == 1);
            h.b(n2, 32, n6 == 0);
            h.b(n2, 8, n4 == 32);
        }
    }

    static void i(int n2) {
        h.a(n2, true);
    }

    private static void a(int n2, boolean bl) {
        if (!var_boolean_d) {
            return;
        }
        h.var_int_arr_arr_a[n2] = new int[18];
        if (bl) {
            h.var_javax_microedition_lcdui_Image_arr_arr_a[n2] = new Image[1];
            h.var_javax_microedition_lcdui_Graphics_arr_arr_a[n2] = new Graphics[1];
        }
        h.var_byte_arr_arr_arr_a[n2] = new byte[2][];
        h.var_j_arr_a[n2] = null;
    }

    static final void a(Graphics graphics, int n2) {
        h.a(graphics, 0, 0, 0);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        block40: {
            block41: {
                int n9;
                int n10;
                int n11;
                int n12;
                int n13;
                int n14;
                int n15;
                int n16;
                int n17;
                int[] nArray;
                block47: {
                    block45: {
                        block46: {
                            block44: {
                                block42: {
                                    block43: {
                                        if (!var_boolean_d) {
                                            return;
                                        }
                                        n8 = var_int_arr_k[0];
                                        n7 = var_int_arr_k[1];
                                        if (n4 == -1) {
                                            for (int i2 = 0; i2 < o; ++i2) {
                                                h.a(graphics, n2, n3, i2);
                                            }
                                            return;
                                        }
                                        nArray = var_int_arr_arr_a[n4];
                                        if (nArray[0] != 1 || nArray[1] != 1) {
                                            return;
                                        }
                                        n6 = nArray[13] + nArray[16];
                                        n5 = nArray[14] + nArray[17];
                                        if (!h.boolean_a(n4, 4)) break block40;
                                        n17 = 0;
                                        n16 = 0;
                                        n15 = 0;
                                        n14 = 0;
                                        if (p.boolean_a(graphics)) {
                                            n17 = p.int_a(graphics);
                                            n16 = p.int_b(graphics);
                                            n15 = p.int_c(graphics);
                                            n14 = p.int_d(graphics);
                                        }
                                        if (h.boolean_a(n4, 128)) {
                                            t = 0;
                                        }
                                        n13 = n6;
                                        int n18 = n5;
                                        if (n6 < 0) {
                                            n13 = n6 - var_int_arr_k[2];
                                        }
                                        if (n5 < 0) {
                                            n18 = n5 - var_int_arr_k[5];
                                        }
                                        n12 = n13 / var_int_arr_k[2];
                                        n11 = n18 / var_int_arr_k[5];
                                        n10 = n12 + nArray[7] / var_int_arr_k[2] - 1;
                                        n9 = n11 + nArray[8] / var_int_arr_k[5] - 1;
                                        int n19 = 0;
                                        int n20 = 0;
                                        if (nArray[10] != n11 || nArray[12] != n9) {
                                            if (nArray[10] < n11 || nArray[12] < n9) {
                                                if (nArray[12] < n11) {
                                                    n19 = n11;
                                                    n20 = n9;
                                                } else {
                                                    n19 = nArray[12] + 1;
                                                    n20 = n9;
                                                }
                                            } else if (nArray[10] > n9) {
                                                n19 = n11;
                                                n20 = n9;
                                            } else {
                                                n19 = n11;
                                                n20 = nArray[10] - 1;
                                            }
                                        }
                                        if (nArray[9] != n12 || nArray[11] != n10) {
                                            if (nArray[9] < n12 || nArray[11] < n10) {
                                                if (nArray[11] < n12) {
                                                    n13 = n12;
                                                    n18 = n10;
                                                } else {
                                                    n13 = nArray[11] + 1;
                                                    n18 = n10;
                                                }
                                            } else if (nArray[9] > n10) {
                                                n13 = n12;
                                                n18 = n10;
                                            } else {
                                                n13 = n12;
                                                n18 = nArray[9] - 1;
                                            }
                                            int n21 = n9 - n11;
                                            int n22 = n11;
                                            if (nArray[10] != n11 || nArray[12] != n9) {
                                                if (nArray[10] < n11 || nArray[12] < n9) {
                                                    n21 -= n20 - n19 + 1;
                                                } else {
                                                    n21 -= n20 - n19 + 1;
                                                    n22 += n20 - n19 + 1;
                                                }
                                            }
                                            if (n21 >= 0) {
                                                h.a(var_javax_microedition_lcdui_Graphics_arr_arr_a[n4][0], n4, n13, n22, n18 - n13, n21, 0, 0);
                                            }
                                            nArray[9] = n12;
                                            nArray[11] = n10;
                                        }
                                        if (nArray[10] != n11 || nArray[12] != n9) {
                                            h.a(var_javax_microedition_lcdui_Graphics_arr_arr_a[n4][0], n4, n12, n19, n10 - n12, n20 - n19, 0, 0);
                                            nArray[10] = n11;
                                            nArray[12] = n9;
                                        }
                                        if (graphics == null) break block41;
                                        n12 = 0;
                                        if (h.boolean_a(n4, 273)) break block42;
                                        if (n6 >= 0) break block43;
                                        n2 -= n6;
                                        n6 = 0;
                                        n12 = 1;
                                        break block44;
                                    }
                                    if (n6 <= nArray[5] - n8) break block44;
                                    n2 -= n6 - (nArray[5] - n8);
                                    n6 = nArray[5] - n8;
                                    n12 = 1;
                                    break block44;
                                }
                                while (n6 < 0) {
                                    n6 += nArray[7];
                                }
                            }
                            if (h.boolean_a(n4, 290)) break block45;
                            if (n5 >= 0) break block46;
                            n3 -= n5;
                            n5 = 0;
                            n12 = 1;
                            break block47;
                        }
                        if (n5 <= nArray[6] - n7) break block47;
                        n3 -= n5 - (nArray[6] - n7);
                        n5 = nArray[6] - n7;
                        n12 = 1;
                        break block47;
                    }
                    while (n5 < 0) {
                        n5 += nArray[8];
                    }
                }
                n11 = n6 % nArray[7];
                n10 = n5 % nArray[8];
                n9 = (n6 + n8) % nArray[7];
                n13 = (n5 + n7) % nArray[8];
                p.c(graphics, n17, n16, n15, n14);
                if (n9 > n11) {
                    if (n13 > n10) {
                        h.a(graphics, n4, n11, n10, n8, n7, n2 + 0, n3 + 0, n12 != 0);
                    } else {
                        h.a(graphics, n4, n11, n10, n8, n7 - n13, n2 + 0, n3 + 0, n12 != 0);
                        p.c(graphics, n17, n16, n15, n14);
                        h.a(graphics, n4, n11, 0, n8, n13, n2 + 0, n7 - n13 + n3, n12 != 0);
                    }
                } else if (n13 > n10) {
                    h.a(graphics, n4, n11, n10, n8 - n9, n7, n2 + 0, n3 + 0, n12 != 0);
                    p.c(graphics, n17, n16, n15, n14);
                    h.a(graphics, n4, 0, n10, n9, n7, n8 - n9 + n2, n3 + 0, n12 != 0);
                } else {
                    h.a(graphics, n4, n11, n10, n8 - n9, n7 - n13, n2 + 0, n3 + 0, n12 != 0);
                    p.c(graphics, n17, n16, n15, n14);
                    h.a(graphics, n4, n11, 0, n8 - n9, n13, n2 + 0, n7 - n13 + n3, n12 != 0);
                    p.c(graphics, n17, n16, n15, n14);
                    h.a(graphics, n4, 0, n10, n9, n7 - n13, n8 - n9 + n2, n3 + 0, n12 != 0);
                    p.c(graphics, n17, n16, n15, n14);
                    h.a(graphics, n4, 0, 0, n9, n13, n8 - n9 + n2, n7 - n13 + n3, n12 != 0);
                }
                p.c(graphics, n17, n16, n15, n14);
            }
            return;
        }
        if (graphics != null) {
            int n23;
            int n24 = n6;
            int n25 = n5;
            if (n6 < 0) {
                n24 = n6 - var_int_arr_k[2];
            }
            if (n5 < 0) {
                n25 = n5 - var_int_arr_k[5];
            }
            int n26 = n24 / var_int_arr_k[2];
            int n27 = n25 / var_int_arr_k[5];
            int n28 = n8 / var_int_arr_k[2];
            if (n28 * var_int_arr_k[2] < n8) {
                ++n28;
            }
            if ((n23 = n7 / var_int_arr_k[5]) * var_int_arr_k[5] < n7) {
                ++n23;
            }
            int n29 = n26 * var_int_arr_k[2] - n6;
            int n30 = n27 * var_int_arr_k[5] - n5;
            h.a(graphics, n4, n26, n27, n28, n23, n29 + n2, n30 + n3);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
        int n9 = p.int_d();
        int n10 = p.int_e();
        if (bl) {
            if (n7 > n9 || n8 > n10 || n7 + n5 < 0 || n8 + n6 < 0) {
                return;
            }
            p.b(graphics, n7, n8, n5, n6);
            p.b(graphics, 0, 0, p.int_d(), p.int_e());
            p.a(graphics, var_javax_microedition_lcdui_Image_arr_arr_a[n2][0], n7 - n3, n8 - n4, 20);
            return;
        }
        p.b(graphics, n7, n8, n5, n6);
        p.a(graphics, var_javax_microedition_lcdui_Image_arr_arr_a[n2][0], n7 - n3, n8 - n4, 20);
    }

    static final void j(int n2) {
        h.a(null, 0, 0, n2);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9;
        int n10;
        int n11 = h.boolean_a(n2, 4);
        int n12 = h.boolean_a(n2, 1);
        boolean bl = h.boolean_a(n2, 2);
        int n13 = var_int_arr_arr_a[n2][2];
        int n14 = var_int_arr_arr_a[n2][3];
        int n15 = var_int_arr_k[2];
        int n16 = var_int_arr_k[5];
        int n17 = n13 * n14;
        if (n11 != 0) {
            n7 = n3 * var_int_arr_k[2] % var_int_arr_arr_a[n2][7] + n7;
            n8 = n4 * var_int_arr_k[5] % var_int_arr_arr_a[n2][8] + n8;
            if (n7 < 0) {
                n7 += var_int_arr_arr_a[n2][7];
            }
            if (n8 < 0) {
                n8 += var_int_arr_arr_a[n2][8];
            }
        }
        if (n12 != 0) {
            while (n3 < 0) {
                n3 += n13;
            }
            while (n3 >= n13) {
                n3 -= n13;
            }
        } else if (!h.boolean_a(n2, 16)) {
            if (n3 < 0) {
                n7 -= n3 * n15;
                n5 += n3;
                n3 = 0;
                if (n11 != 0 && n7 >= var_int_arr_arr_a[n2][7]) {
                    n7 = 0;
                }
            }
            if (n3 + n5 >= n13) {
                n5 = n13 - n3 - 1;
            }
            if (n5 < 0) {
                return;
            }
        }
        if (bl) {
            while (n4 < 0) {
                n4 += n14;
            }
            while (n4 >= n14) {
                n4 -= n14;
            }
        } else if (!h.boolean_a(n2, 32)) {
            if (n4 < 0) {
                n8 -= n4 * n16;
                n6 += n4;
                n4 = 0;
                if (n11 != 0 && n8 >= var_int_arr_arr_a[n2][8]) {
                    n8 = 0;
                }
            }
            if (n4 + n6 >= n14) {
                n6 = n14 - n4 - 1;
            }
            if (n6 < 0) {
                return;
            }
        }
        int n18 = n7;
        int n19 = n8;
        while (n6-- >= 0) {
            n18 = n7;
            int n20 = n5;
            int n21 = n3;
            while (n20-- >= 0) {
                int n22;
                int n23;
                int n24 = n21 + n4 * n13;
                if (n24 < n17 && (n10 = (n23 = h.a(n10 = n2, n9 = 0, n22 = n24, false)) == 255 ? 1 : 0) == 0) {
                    n9 = n24;
                    n10 = 1;
                    n10 = n2;
                    n22 = var_int_arr_arr_a[n10][2];
                    int n25 = n10;
                    n10 = n9 / n22;
                    n22 = n9 % n22;
                    n10 = n25;
                    n9 = 1;
                    if (var_byte_arr_arr_arr_a[n10][n9] == null) {
                        n24 = 0;
                    } else {
                        n22 = n24;
                        n9 = 1;
                        n10 = n2;
                        n24 = h.a(n10, n9, n22, false);
                    }
                    if (var_j_arr_a[n2].b() == 0) {
                        var_j_arr_a[n2].a(graphics, n23, n18, n19, n24);
                    } else {
                        n10 = n18;
                        n9 = n19;
                        if ((n24 & 1) != 0) {
                            n10 += n15;
                        }
                        if ((n24 & 2) != 0) {
                            n9 += n16;
                        }
                        var_j_arr_a[n2].b(graphics, n23, n10, n9, n24);
                    }
                }
                n18 += n15;
                if (++n21 >= n13) {
                    if (n12 == 0) break;
                    n21 = 0;
                }
                if (n11 == 0 || n18 < var_int_arr_arr_a[n2][7]) continue;
                n18 = 0;
            }
            n19 += n16;
            if (++n4 >= n14) {
                if (!bl) break;
                n4 = 0;
            }
            if (n11 == 0 || n19 < var_int_arr_arr_a[n2][8]) continue;
            n19 = 0;
        }
        if (h.boolean_a(n2, 128)) {
            int n26;
            if (n18 > n7) {
                n10 = n18;
                n9 = 0;
            } else {
                n10 = var_int_arr_arr_a[n2][7];
                n9 = n18;
            }
            if (n19 > n8) {
                n26 = n19;
                n3 = 0;
            } else {
                n26 = var_int_arr_arr_a[n2][8];
                n3 = n19;
            }
            for (n4 = 0; n4 < 4; ++n4) {
                if ((n4 == 1 || n4 == 3) && n9 == 0 || (n4 == 2 || n4 == 3) && n3 == 0) continue;
                n5 = n4 == 0 || n4 == 2 ? n7 : 0;
                n6 = n4 == 0 || n4 == 1 ? n8 : 0;
                n11 = n4 == 0 || n4 == 2 ? n10 - n7 : n9;
                n12 = n4 == 0 || n4 == 1 ? n26 - n8 : n3;
                h.b(n2, n5, n6, n11, n12);
            }
        }
    }

    private static final void b(int n2, int n3, int n4, int n5, int n6) {
        int[] nArray = var_int_arr_arr_arr_a[n2][t];
        int[] nArray2 = nArray;
        nArray[0] = n3;
        nArray2[1] = n4;
        nArray2[2] = n5;
        nArray2[3] = n6;
        ++t;
    }

    private static final int int_b(int n2, int n3) {
        if (h.boolean_a(n2, 8)) {
            return var_int_arr_arr_a[n2][6] - var_int_arr_k[1] - n3;
        }
        return n3;
    }

    static final void void_a(int n2, int n3, int n4) {
        h.var_int_arr_arr_a[n2][13] = n3;
        h.var_int_arr_arr_a[n2][14] = h.int_b(n2, n4);
        if (h.boolean_a(n2, 16)) {
            if (var_int_arr_arr_a[n2][13] < 0) {
                h.var_int_arr_arr_a[n2][13] = 0;
            } else if (var_int_arr_arr_a[n2][13] + var_int_arr_k[0] >= var_int_arr_arr_a[n2][5]) {
                h.var_int_arr_arr_a[n2][13] = var_int_arr_arr_a[n2][5] - var_int_arr_k[0] - 1;
            }
        }
        if (h.boolean_a(n2, 32)) {
            if (var_int_arr_arr_a[n2][14] < 0) {
                h.var_int_arr_arr_a[n2][14] = 0;
                return;
            }
            if (var_int_arr_arr_a[n2][14] + var_int_arr_k[1] >= var_int_arr_arr_a[n2][6]) {
                h.var_int_arr_arr_a[n2][14] = var_int_arr_arr_a[n2][6] - var_int_arr_k[1] - 1;
            }
        }
    }

    static final int int_a(int n2) {
        return var_int_arr_arr_a[0][5];
    }

    static final int int_b(int n2) {
        return var_int_arr_arr_a[0][6];
    }

    static final int int_a(int n2, int n3, int n4) {
        n4 = h.int_b(n2, n4);
        n2 = h.int_a(n2, 0, n3, n4);
        return n2;
    }

    static final int int_b(int n2, int n3, int n4) {
        int n5 = n4 = h.int_b(n2, n4);
        n5 = n3;
        n5 = n2;
        int n6 = 1;
        if (var_byte_arr_arr_arr_a[n5][n6] == null) {
            return 0;
        }
        return h.int_a(n2, 1, n3, n4);
    }

    static void k(int n2) {
        if (!var_boolean_d) {
            return;
        }
        h.var_int_arr_arr_a[n2][9] = -1;
        h.var_int_arr_arr_a[n2][10] = -1;
        h.var_int_arr_arr_a[n2][11] = -1;
        h.var_int_arr_arr_a[n2][12] = -1;
    }

    static final void a(int n2, j j2, int n3, int n4, int n5, int n6) {
        h.a(0, 0, j2, n3, n4, n5, 0, 0, n6, false);
    }

    private static void a(int n2, int n3, j j2, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl) {
        int n10;
        int n11;
        if (t == 0 && !bl) {
            return;
        }
        int[] nArray = var_int_arr_arr_a[n3];
        int n12 = 0;
        int n13 = 0;
        int n14 = 0;
        int n15 = 0;
        n12 = j2.int_e(n4);
        n13 = j2.int_f(n4);
        n14 = j2.int_c(n4);
        n15 = j2.int_d(n4);
        if ((n9 & 1) != 0) {
            n12 = -n12 - n14;
        }
        if ((n9 & 2) != 0) {
            n13 = -n13 - n15;
        }
        if ((n9 & 4) != 0) {
            n11 = n12;
            n12 = -n13 - n15;
            n13 = n11;
            n10 = n14;
            n14 = n15;
            n15 = n10;
        }
        n6 = h.int_b(n3, n6);
        n11 = nArray[13];
        n10 = nArray[14];
        int n16 = var_int_arr_k[2];
        int n17 = var_int_arr_k[5];
        int n18 = n11 % n16;
        int n19 = n10 % n17;
        if (n18 < 0) {
            n18 = n16 + n18;
        }
        if (n19 < 0) {
            n19 = n17 + n19;
        }
        n5 -= (n11 -= n18);
        n6 -= (n10 -= n19);
        if (h.boolean_a(n3, 273) && n11 < 0) {
            n11 = nArray[7] + n11 % nArray[7];
        }
        if (h.boolean_a(n3, 290) && n10 < 0) {
            n10 = nArray[8] + n10 % nArray[8];
        }
        n16 = nArray[7] - (n11 %= nArray[7]);
        n17 = nArray[8] - (n10 %= nArray[8]);
        Graphics graphics = var_javax_microedition_lcdui_Graphics_arr_arr_a[n3][0];
        n19 = p.int_a(graphics);
        int n20 = p.int_b(graphics);
        int n21 = p.int_c(graphics);
        int n22 = p.int_d(graphics);
        int n23 = 1;
        if (!bl) {
            n23 = t;
        }
        while (--n23 >= 0) {
            int[] nArray2 = null;
            if (!bl) {
                int n24;
                nArray2 = var_int_arr_arr_arr_a[n3][n23];
                int n25 = nArray2[0] - n11;
                if (nArray2[0] < n11) {
                    n25 += nArray[7];
                }
                if (n5 + n12 >= (n24 = n25 + nArray2[2]) || n5 + n12 + n14 < n25) continue;
                n25 = nArray2[1] - n10;
                if (nArray2[1] < n10) {
                    n25 += nArray[8];
                }
                if (n6 + n13 >= (n24 = n25 + nArray2[3]) || n6 + n13 + n15 < n25) continue;
            }
            if (n5 + n12 < n16) {
                if (n6 + n13 < n17) {
                    p.c(graphics, n19, n20, n21, n22);
                    p.b(graphics, n11, n10, n16, n17);
                    if (!bl) {
                        p.b(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
                    }
                    j2.a(graphics, n4, n11 + n5, n10 + n6, n9, n7, n8);
                }
                if (n6 + n13 + n15 >= n17 && n10 != 0) {
                    p.c(graphics, n19, n20, n21, n22);
                    p.b(graphics, n11, 0, n16, n10);
                    if (!bl) {
                        p.b(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
                    }
                    j2.a(graphics, n4, n11 + n5, n6 - n17, n9, n7, n8);
                }
            }
            if (n5 + n12 + n14 < n16 || n11 == 0) continue;
            if (n6 + n13 < n17) {
                p.c(graphics, n19, n20, n21, n22);
                p.b(graphics, 0, n10, n11, n17);
                if (!bl) {
                    p.b(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
                }
                j2.a(graphics, n4, n5 - n16, n10 + n6, n9, n7, n8);
            }
            if (n6 + n13 + n15 < n17 || n10 == 0) continue;
            p.c(graphics, n19, n20, n21, n22);
            p.b(graphics, 0, 0, n11, n10);
            if (!bl) {
                p.b(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
            }
            j2.a(graphics, n4, n5 - n16, n6 - n17, n9, n7, n8);
        }
        p.c(graphics, n19, n20, n21, n22);
    }

    private static int a(int n2, int n3, int n4, boolean bl) {
        if (bl) {
            return p.short_a(var_byte_arr_arr_arr_a[n2][n3], n4 << 1) & 0xFFFF;
        }
        return var_byte_arr_arr_arr_a[n2][n3][n4] & 0xFF;
    }

    private static final int int_a(int n2, int n3, int n4, int n5) {
        int n6 = n2;
        n2 = 0;
        n2 = n6;
        int n7 = var_int_arr_arr_a[n2][2];
        return h.a(n2, n3, n5 * n7 + n4, false);
    }

    static {
        var_int_i = 1;
        var_int_k = -1;
        l = 1;
        var_boolean_c = false;
        var_short_arr_a = new short[]{-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        var_short_arr_b = new short[]{7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, Short.MAX_VALUE};
        var_boolean_d = false;
        o = 4;
        p = -1;
        q = -1;
        r = 0;
        s = 6;
    }
}

