/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public abstract class p
extends Canvas
implements Runnable {
    public static Graphics var_javax_microedition_lcdui_Graphics_a;
    private static Graphics var_javax_microedition_lcdui_Graphics_b;
    private static Graphics var_javax_microedition_lcdui_Graphics_c;
    static boolean var_boolean_A;
    private static int j;
    private static long var_long_b;
    static boolean var_boolean_B;
    private static int k;
    private static int l;
    static Display var_javax_microedition_lcdui_Display_a;
    private static boolean var_boolean_a;
    static MIDlet var_javax_microedition_midlet_MIDlet_a;
    private static int m;
    private long var_long_c;
    private static int n;
    private static Image var_javax_microedition_lcdui_Image_a;
    private static Graphics var_javax_microedition_lcdui_Graphics_d;
    private static boolean var_boolean_b;
    static int a_;
    private static long var_long_d;
    static int b_;
    static int c_;
    static p var_p_a;
    private static byte[] var_byte_arr_a;
    private static byte[] var_byte_arr_b;
    static long var_long_a;
    private static int o;
    private static int p;
    private static Hashtable var_java_util_Hashtable_a;
    private static Hashtable var_java_util_Hashtable_b;
    private static int q;
    private static int r;
    private static Random var_java_util_Random_a;
    static int d_;
    static int e_;
    private static int[] var_int_arr_a;
    private static int[] var_int_arr_b;
    static final int f_;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int w;
    private static String var_java_lang_String_a;
    private static InputStream var_java_io_InputStream_a;
    private static int x;
    private static byte[] var_byte_arr_c;
    private static int y;
    private static int z;
    private static short var_short_a;
    private static int[] var_int_arr_c;
    private static short var_short_b;
    private static short[] var_short_arr_a;
    private static int var_int_A;
    static int g_;
    private static boolean var_boolean_c;
    private static byte[] var_byte_arr_d;
    private static byte[][] var_byte_arr_arr_a;
    private static byte[] var_byte_arr_e;
    private static int var_int_B;
    private static long var_long_e;
    private static long var_long_f;
    private static byte[] var_byte_arr_f;
    private static int var_int_C;
    private static short[] var_short_arr_b;
    private static int var_int_D;
    private static int E;
    private static String var_java_lang_String_b;
    private static byte[] g;
    private static int[] var_int_arr_d;
    private static String[] var_java_lang_String_arr_a;
    private static int F;
    private static int[] var_int_arr_e;
    private static Image var_javax_microedition_lcdui_Image_b;
    private static boolean var_boolean_d;
    static final boolean var_boolean_C;
    private static boolean var_boolean_e;
    private static int G;
    private static int[][] var_int_arr_arr_a;
    static boolean var_boolean_D;
    static int h_;
    static int i_;
    private static Image var_javax_microedition_lcdui_Image_c;
    private static Graphics var_javax_microedition_lcdui_Graphics_e;
    private static int H;
    private static int I;
    private static int J;
    private static int K;
    private static int L;

    abstract void void_a();

    public p(Object object, Object object2) {
        var_p_a = this;
        j = -1;
        var_boolean_a = true;
        var_javax_microedition_midlet_MIDlet_a = (MIDlet)object;
        var_javax_microedition_lcdui_Display_a = (Display)object2;
        this.void_e();
        var_java_util_Hashtable_b = new Hashtable();
        var_java_util_Hashtable_a = new Hashtable<Integer, Integer>();
        var_java_util_Hashtable_a.put(new Integer(48), new Integer(6));
        var_java_util_Hashtable_a.put(new Integer(49), new Integer(7));
        var_java_util_Hashtable_a.put(new Integer(50), new Integer(1));
        var_java_util_Hashtable_a.put(new Integer(51), new Integer(9));
        var_java_util_Hashtable_a.put(new Integer(52), new Integer(3));
        var_java_util_Hashtable_a.put(new Integer(53), new Integer(5));
        var_java_util_Hashtable_a.put(new Integer(54), new Integer(4));
        var_java_util_Hashtable_a.put(new Integer(55), new Integer(13));
        var_java_util_Hashtable_a.put(new Integer(56), new Integer(2));
        var_java_util_Hashtable_a.put(new Integer(57), new Integer(15));
        var_java_util_Hashtable_a.put(new Integer(35), new Integer(17));
        var_java_util_Hashtable_a.put(new Integer(42), new Integer(16));
        var_java_util_Hashtable_a.put(new Integer(-6), new Integer(18));
        var_java_util_Hashtable_a.put(new Integer(-7), new Integer(19));
        var_java_util_Hashtable_b.put(new Integer(-5), new Integer(5));
        var_java_util_Hashtable_b.put(new Integer(-1), new Integer(1));
        var_java_util_Hashtable_b.put(new Integer(-2), new Integer(2));
        var_java_util_Hashtable_b.put(new Integer(-3), new Integer(3));
        var_java_util_Hashtable_b.put(new Integer(-4), new Integer(4));
        this.var_long_c = var_long_d = System.currentTimeMillis();
    }

    protected void void_b() {
        if (j >= 0) {
            return;
        }
        k = 640;
        l = 360;
        var_byte_arr_a = new byte[q];
        var_byte_arr_b = new byte[q];
        long l2 = System.currentTimeMillis();
        if (var_java_util_Random_a == null) {
            var_java_util_Random_a = new Random(l2);
        } else {
            var_java_util_Random_a.setSeed(l2);
        }
        j = 0;
        new Thread(this).start();
    }

    protected void void_c() {
        if (!var_boolean_A) {
            var_boolean_A = true;
            h.void_e();
        }
    }

    protected void void_d() {
        if (var_boolean_A) {
            long l2;
            var_long_b = l2 = System.currentTimeMillis();
            var_long_d = l2;
            this.var_long_c = l2;
            var_boolean_A = false;
            this.void_e();
            var_boolean_B = true;
            if (!var_boolean_a) {
                this.repaint();
            }
            p.s();
        }
    }

    public void hideNotify() {
        this.void_c();
    }

    public void showNotify() {
        this.void_d();
    }

    public void sizeChanged(int n2, int n3) {
        k = n2;
        l = n3;
    }

    private void void_e() {
        this.setFullScreenMode(true);
        if (var_javax_microedition_lcdui_Display_a != null && var_javax_microedition_lcdui_Display_a.getCurrent() != this) {
            var_javax_microedition_lcdui_Display_a.setCurrent((Displayable)this);
        }
    }

    protected static final void r() {
        j = -1;
    }

    public void run() {
        try {
            this.void_e();
            var_boolean_a = false;
            while (j >= 0) {
                if (!var_boolean_A) {
                    this.repaint();
                    this.serviceRepaints();
                    var_boolean_B = false;
                    long l2 = System.currentTimeMillis();
                    this.var_long_c = Math.min(this.var_long_c, l2);
                    Thread.sleep(Math.max(1L, (long)m - (l2 - this.var_long_c)));
                    this.var_long_c = System.currentTimeMillis();
                    continue;
                }
                this.var_long_c = Math.min(this.var_long_c, System.currentTimeMillis());
                Thread.sleep(1L);
            }
        }
        catch (Exception exception) {
            j = -1;
        }
        var_byte_arr_a = null;
        var_byte_arr_b = null;
        var_byte_arr_arr_a = null;
        System.gc();
        var_javax_microedition_midlet_MIDlet_a.notifyDestroyed();
    }

    public void paint(Graphics graphics) {
        var_javax_microedition_lcdui_Graphics_c = graphics;
        if (var_boolean_A || var_boolean_a) {
            return;
        }
        var_boolean_a = true;
        for (int i2 = 0; i2 < q; ++i2) {
            p.var_byte_arr_a[i2] = var_byte_arr_b[i2];
            if (var_byte_arr_b[i2] == 0) continue;
            if (var_byte_arr_b[i2] < 0) {
                p.var_byte_arr_b[i2] = 0;
                continue;
            }
            if (var_byte_arr_b[i2] >= 126) continue;
            if (var_byte_arr_b[i2] == 1) {
                var_long_a = var_long_b;
            }
            int n2 = i2;
            var_byte_arr_b[n2] = (byte)(var_byte_arr_b[n2] + 1);
            if (i2 < 18) continue;
            int n3 = i2;
            var_byte_arr_b[n3] = -var_byte_arr_b[n3];
        }
        if (p > 0) {
            if (p != Integer.MAX_VALUE) {
                p -= a_;
            }
            p.s();
        }
        if ((a_ = (int)((var_long_b = System.currentTimeMillis()) - var_long_d)) < 0) {
            a_ = 0;
        }
        if (a_ > 1000) {
            a_ = 1000;
        }
        var_long_d = var_long_b;
        b_ += a_;
        ++c_;
        try {
            var_javax_microedition_lcdui_Graphics_a = var_javax_microedition_lcdui_Graphics_b = graphics;
            this.void_a();
        }
        catch (Exception exception) {
            j = -1;
        }
        var_boolean_a = false;
        var_javax_microedition_lcdui_Graphics_c = null;
    }

    protected void keyPressed(int n2) {
        byte by = p.byte_a(n2);
        if (var_byte_arr_b == null) {
            return;
        }
        if (var_byte_arr_b[by] > 0) {
            return;
        }
        if (var_byte_arr_b[by] < 0) {
            p.var_byte_arr_b[by] = 0;
        }
        if (var_byte_arr_b[by] < 126) {
            byte by2 = by;
            var_byte_arr_b[by2] = (byte)(var_byte_arr_b[by2] + 1);
        }
    }

    protected void keyReleased(int n2) {
        byte by = p.byte_a(n2);
        if (var_byte_arr_b == null) {
            return;
        }
        if (var_byte_arr_b[by] > 0) {
            byte by2 = by;
            var_byte_arr_b[by2] = -var_byte_arr_b[by2];
        }
    }

    public static void a(boolean bl, int n2, int n3) {
        Hashtable hashtable = var_java_util_Hashtable_a;
        Integer n4 = new Integer(n2);
        Integer n5 = (Integer)hashtable.get(n4);
        if (n5 != null) {
            hashtable.remove(n4);
        }
        hashtable.put(n4, new Integer(n3));
    }

    private static byte byte_a(int n2) {
        Integer n3 = new Integer(n2);
        if (var_java_util_Hashtable_a == null) {
            return 0;
        }
        Integer n4 = (Integer)var_java_util_Hashtable_a.get(n3);
        if (n4 != null) {
            return n4.byteValue();
        }
        n4 = (Integer)var_java_util_Hashtable_b.get(n3);
        if (n4 != null) {
            return n4.byteValue();
        }
        return 0;
    }

    public static void s() {
        if (var_byte_arr_a != null && var_byte_arr_b != null) {
            for (int i2 = 0; i2 < q; ++i2) {
                p.var_byte_arr_a[i2] = 0;
                p.var_byte_arr_b[i2] = 0;
            }
        }
    }

    public static int int_b() {
        int n2 = q;
        while (--n2 >= 0) {
            if (var_byte_arr_a[n2] <= 0) continue;
            return n2;
        }
        return -1;
    }

    public static boolean boolean_e(int n2) {
        return var_byte_arr_a[n2] > 0;
    }

    public static int int_c() {
        int n2 = q;
        while (--n2 >= 0) {
            if (var_byte_arr_a[n2] != 1) continue;
            return n2;
        }
        return -1;
    }

    public static boolean boolean_c(int n2) {
        return var_byte_arr_a[n2] == 1;
    }

    static void a(String string, int n2, int n3) {
        p.void_a(string);
        var_int_arr_a = (int[])p.java_lang_Object_a(0);
        p.java_lang_Object_a(1);
        p.t();
    }

    static final int int_c(int n2) {
        return n2 << 8;
    }

    private static boolean a(long l2, long l3) {
        return (l2 ^ l3) >= 0L;
    }

    static int int_d(int n2, int n3) {
        if (n3 != n2) {
            int n4 = var_java_util_Random_a.nextInt();
            if (n4 < 0) {
                n4 = -n4;
            }
            return n2 + n4 % (n3 - n2);
        }
        return n3;
    }

    static final int int_d(int n2) {
        return n2 * f_ / 360;
    }

    static final int int_e(int n2) {
        return n2 * 360 >> 8;
    }

    static final int int_f(int n2) {
        return p.int_g(s - n2);
    }

    static int int_g(int n2) {
        if (n2 < 0) {
            n2 = -n2;
        }
        if ((n2 &= v - 1) <= s) {
            return var_int_arr_a[n2];
        }
        if (n2 < t) {
            n2 = t - n2;
            return -var_int_arr_a[n2];
        }
        if (n2 <= u) {
            return -var_int_arr_a[n2 -= t];
        }
        n2 = v - n2;
        return var_int_arr_a[n2];
    }

    private static int int_a(int n2) {
        int n3 = p.int_g(n2);
        if (n3 == 0) {
            return Integer.MAX_VALUE;
        }
        n2 = p.int_f(n2);
        return (n2 << 8) / n3;
    }

    private static int int_a(int n2, int n3, int n4) {
        while (n2 + 1 < n3) {
            int n5 = n2 + n3 >> 1;
            if (n4 > p.int_a(n5)) {
                n2 = n5;
                continue;
            }
            n3 = n5;
        }
        if (n4 >= p.int_a(n3)) {
            return n3;
        }
        return n2;
    }

    static int int_e(int n2, int n3) {
        int n4;
        if (var_int_arr_b == null) {
            var_int_arr_b = new int[r + 1];
            for (n4 = 0; n4 < r + 1; ++n4) {
                int n5 = n4;
                int n6 = r;
                p.var_int_arr_b[n4] = n6 > 0 ? (n5 > 0 ? p.int_a(0, s, n5 * r / n6) : (n5 == 0 ? 0 : p.int_a(u, v, n5 * r / n6))) : (n6 == 0 ? (n5 > 0 ? s : (n5 == 0 ? 0 : u)) : (n5 > 0 ? p.int_a(s, t, n5 * r / n6) : (n5 == 0 ? t : p.int_a(t, u, n5 * r / n6))));
            }
        }
        if (n2 == 0) {
            if (n3 > 0) {
                return s;
            }
            if (n3 == 0) {
                return 0;
            }
            return u;
        }
        if (n2 > 0) {
            if (n3 >= 0) {
                if (n2 >= n3) {
                    n4 = n3 * r / n2;
                    return var_int_arr_b[n4];
                }
                n4 = n2 * r / n3;
                return s - var_int_arr_b[n4];
            }
            if (n2 >= (n3 = -n3)) {
                n4 = n3 * r / n2;
                return v - var_int_arr_b[n4];
            }
            n4 = n2 * r / n3;
            return u + var_int_arr_b[n4];
        }
        n2 = -n2;
        if (n3 >= 0) {
            if (n2 >= n3) {
                n4 = n3 * r / n2;
                return t - var_int_arr_b[n4];
            }
            n4 = n2 * r / n3;
            return s + var_int_arr_b[n4];
        }
        if (n2 >= (n3 = -n3)) {
            n4 = n3 * r / n2;
            return t + var_int_arr_b[n4];
        }
        n4 = n2 * r / n3;
        return u - var_int_arr_b[n4];
    }

    static int a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        int n10;
        long l2 = n4 - n2;
        long l3 = n6 - n8;
        if (l2 < 0L) {
            n10 = n2;
        } else {
            n10 = n4;
            n4 = n2;
        }
        if (l3 > 0L ? n10 < n8 || n6 < n4 : n10 < n6 || n8 < n4) {
            return 0;
        }
        long l4 = n5 - n3;
        long l5 = n7 - n9;
        if (l4 < 0L) {
            n4 = n5;
            n5 = n3;
        } else {
            n4 = n3;
        }
        if (l5 > 0L ? n5 < n9 || n7 < n4 : n5 < n7 || n9 < n4) {
            return 0;
        }
        long l6 = n2 - n6;
        long l7 = n3 - n7;
        long l8 = l5 * l6 - l3 * l7;
        long l9 = l4 * l3 - l2 * l5;
        if (l9 > 0L ? l8 < 0L || l8 > l9 : l8 > 0L || l8 < l9) {
            return 0;
        }
        long l10 = l2 * l7 - l4 * l6;
        if (l9 > 0L ? l10 < 0L || l10 > l9 : l10 > 0L || l10 < l9) {
            return 0;
        }
        if (l9 == 0L) {
            return -1;
        }
        long l11 = l8 * l2;
        long l12 = p.a(l11, l9) ? l9 >> 1 : -l9 >> 1;
        d_ = (int)((long)n2 + (l11 + l12) / l9);
        l11 = l8 * l4;
        l12 = p.a(l11, l9) ? l9 >> 1 : -l9 >> 1;
        e_ = (int)((long)n3 + (l11 + l12) / l9);
        return 1;
    }

    static final int int_h(int n2) {
        return Math.abs(n2);
    }

    static final int int_f(int n2, int n3) {
        return Math.max(n2, n3);
    }

    static final int int_g(int n2, int n3) {
        return Math.min(n2, n3);
    }

    private static byte[] byte_arr_b(int n2) {
        n2 = p.int_b(n2);
        byte[] byArray = null;
        if (var_boolean_c) {
            try {
                int n3 = n2;
                InputStream inputStream = var_java_io_InputStream_a;
                byte[] byArray2 = new byte[n3 + 1];
                p.a(inputStream, byArray2, 0, n3);
                int n4 = 0;
                for (n3 = 0; n3 < 4; ++n3) {
                    n4 += (byArray2[n3 + 5] & 0xFF) << (n3 << 3);
                }
                n3 = byArray2[0] & 0xFF;
                int n5 = n3 / 45;
                int n6 = (n3 %= 45) / 9;
                int n7 = 1846 + (768 << (n3 %= 9) + n6);
                var_byte_arr_f = new byte[n4];
                var_short_arr_b = new short[n7];
                int n8 = n7 << 1;
                int n9 = n6;
                n7 = n4;
                byte[] byArray3 = byArray2;
                n6 = n5;
                int n10 = n9;
                n4 = n8;
                int n11 = 1846 + (768 << n3 + n10);
                short[] sArray = var_short_arr_b;
                int n12 = 0;
                boolean bl = false;
                int n13 = 0;
                int n14 = 1;
                int n15 = 1;
                int n16 = 1;
                int n17 = 1;
                int n18 = 0;
                n6 = (1 << n6) - 1;
                n10 = (1 << n10) - 1;
                if (n4 >= n11 << 1) {
                    int n19;
                    for (n4 = 0; n4 < n11; ++n4) {
                        sArray[n4] = 1024;
                    }
                    int n20 = byArray3.length;
                    var_byte_arr_e = byArray3;
                    var_int_B = n20;
                    var_int_C = 13;
                    var_long_f = 0L;
                    var_long_e = 0xFFFFFFFFL;
                    byArray3[p.var_int_B - 1] = -1;
                    for (n19 = 0; n19 < 5; ++n19) {
                        var_long_f = var_long_f << 8 | (long)(var_byte_arr_e[var_int_C++] & 0xFF);
                    }
                    while (n18 < n7) {
                        n4 = n18 & n6;
                        if (p.int_j(0 + (n12 << 4) + n4) == 0) {
                            int n21 = 1846 + 768 * (((n18 & n10) << n3) + ((n13 & 0xFF) >> 8 - n3));
                            n12 = n12 < 4 ? 0 : (n12 < 10 ? (n12 -= 3) : (n12 -= 6));
                            if (bl) {
                                n20 = n11 = var_byte_arr_f[n18 - n14];
                                n19 = 1;
                                do {
                                    int n22 = n20 >> 7 & 1;
                                    n20 = (byte)(n20 << 1);
                                    int n23 = p.int_j(n21 + (n22 + 1 << 8) + n19);
                                    n19 = n19 << 1 | n23;
                                    if (n22 == n23) continue;
                                    while (n19 < 256) {
                                        n19 = n19 << 1 | p.int_j(n21 + n19);
                                    }
                                    break;
                                } while (n19 < 256);
                                n13 = n19 & 0xFF;
                                bl = false;
                            } else {
                                n20 = 1;
                                while ((n20 = n20 << 1 | p.int_j(n21 + n20)) < 256) {
                                }
                                n13 = n20 & 0xFF;
                            }
                            p.var_byte_arr_f[n18++] = (byte)n13;
                            continue;
                        }
                        bl = true;
                        if (p.int_j(n12 + 192) == 1) {
                            if (p.int_j(n12 + 204) == 0) {
                                if (p.int_j(240 + (n12 << 4) + n4) == 0) {
                                    n12 = n12 < 7 ? 9 : 11;
                                    n13 = var_byte_arr_f[n18 - n14] & 0xFF;
                                    p.var_byte_arr_f[n18++] = (byte)n13;
                                    continue;
                                }
                            } else {
                                int n24;
                                if (p.int_j(n12 + 216) == 0) {
                                    n24 = n15;
                                } else {
                                    if (p.int_j(n12 + 228) == 0) {
                                        n24 = n16;
                                    } else {
                                        n24 = n17;
                                        n17 = n16;
                                    }
                                    n16 = n15;
                                }
                                n15 = n14;
                                n14 = n24;
                            }
                            n4 = p.b(1332, n4);
                            n12 = n12 < 7 ? 8 : 11;
                        } else {
                            n17 = n16;
                            n16 = n15;
                            n15 = n14;
                            n12 = n12 < 7 ? 7 : 10;
                            int n25 = p.int_a(432 + (((n4 = p.b(818, n4)) < 4 ? n4 : 3) << 6), 6);
                            if (n25 >= 4) {
                                n11 = (n25 >> 1) - 1;
                                n14 = (2 | n25 & 1) << n11;
                                if (n25 < 14) {
                                    n14 += p.c(n14 + 688 - n25 - 1, n11);
                                } else {
                                    n25 = n11 - 4;
                                    long l2 = var_long_e;
                                    long l3 = var_long_f;
                                    n11 = 0;
                                    while (n25 > 0) {
                                        n11 <<= 1;
                                        if (l3 >= (l2 >>= 1)) {
                                            l3 -= l2;
                                            n11 |= 1;
                                        }
                                        if (l2 < 0x1000000L) {
                                            l2 <<= 8;
                                            l3 = l3 << 8 | (long)(var_byte_arr_e[var_int_C++] & 0xFF);
                                        }
                                        --n25;
                                    }
                                    var_long_e = l2;
                                    var_long_f = l3;
                                    n14 += n11 << 4;
                                    n14 += p.c(802, 4);
                                }
                            } else {
                                n14 = n25;
                            }
                            ++n14;
                        }
                        n4 += 2;
                        do {
                            n13 = var_byte_arr_f[n18 - n14] & 0xFF;
                            p.var_byte_arr_f[n18++] = (byte)n13;
                        } while (--n4 > 0 && n18 < n7);
                    }
                }
                var_short_arr_b = null;
                var_byte_arr_e = null;
                System.gc();
                z += n2;
                byArray = var_byte_arr_f;
                var_byte_arr_f = null;
            }
            catch (Exception exception) {}
        } else {
            byArray = new byte[n2];
            p.int_a(byArray, 0, byArray.length);
        }
        return byArray;
    }

    private static void void_f() {
        int n2 = var_int_A == var_short_b - 1 ? var_short_a - var_short_arr_a[var_int_A] : var_short_arr_a[var_int_A + 1] - var_short_arr_a[var_int_A];
        var_int_arr_c = new int[n2 + 1];
        for (int i2 = 0; i2 < n2 + 1; ++i2) {
            p.var_int_arr_c[i2] = p.int_a() & 0xFF | (p.int_a() & 0xFF) << 8 | ((p.int_a() & 0xFF) << 16 | (p.int_a() & 0xFF) << 24);
        }
    }

    static final void void_a(String string) {
        x = 1;
        boolean bl = false;
        String string2 = null;
        string2 = string;
        if (var_java_lang_String_a == null || string2 == null || string2.compareTo(var_java_lang_String_a) != 0) {
            p.t();
            var_java_lang_String_a = string2;
            var_byte_arr_c = null;
            y = 0;
            var_java_io_InputStream_a = p.java_io_InputStream_a(var_java_lang_String_a);
            var_short_a = (short)p.int_i();
            var_short_b = (short)p.int_i();
            var_short_arr_a = new short[var_short_b];
            for (int i2 = 0; i2 < var_short_b; ++i2) {
                p.var_short_arr_a[i2] = (short)p.int_i();
            }
            var_int_A = 0;
            p.void_f();
        }
    }

    private static InputStream java_io_InputStream_a(String object) {
        InputStream inputStream = null;
        if (x == 3) {
            inputStream = new ByteArrayInputStream(var_byte_arr_c, y, var_byte_arr_c.length - y);
        } else if (x != 2 && x == 1) {
            object = "".getClass().getResourceAsStream((String)object);
            inputStream = object;
        }
        return inputStream;
    }

    static final void t() {
        p.void_g();
        if (x == 3) {
            var_byte_arr_c = null;
        }
        System.gc();
    }

    private static final void void_g() {
        if (var_java_io_InputStream_a != null) {
            try {
                var_java_io_InputStream_a.close();
            }
            catch (Exception exception) {}
            var_java_io_InputStream_a = null;
        }
        z = 0;
    }

    private static int int_b(int n2) {
        int n3;
        for (n3 = var_short_b - 1; n3 >= 0 && var_short_arr_a[n3] > n2; --n3) {
        }
        if (var_int_A != n3) {
            var_int_A = n3;
            p.t();
            if (var_int_A == 0) {
                String string = var_java_lang_String_a;
                var_java_lang_String_a = null;
                p.void_a(string);
            } else {
                var_java_io_InputStream_a = p.java_io_InputStream_a(var_java_lang_String_a + "." + var_int_A);
                p.void_f();
            }
        } else if (var_java_io_InputStream_a == null) {
            if (var_int_A == 0) {
                String string = var_java_lang_String_a;
                var_java_lang_String_a = null;
                p.void_a(string);
            } else {
                var_java_io_InputStream_a = p.java_io_InputStream_a(var_java_lang_String_a + "." + var_int_A);
            }
        }
        int n4 = var_int_arr_c[n2 -= var_short_arr_a[var_int_A]];
        n2 = var_int_arr_c[n2 + 1] - var_int_arr_c[n2];
        if (z != n4) {
            if (z > n4) {
                p.void_g();
                var_java_io_InputStream_a = var_int_A == 0 ? p.java_io_InputStream_a(var_java_lang_String_a) : p.java_io_InputStream_a(var_java_lang_String_a + "." + var_int_A);
            } else {
                n4 -= z;
            }
            p.void_b(n4);
        }
        var_boolean_c = false;
        if (n2 > 0) {
            p.void_a(p.int_a() & 0xFF);
            --n2;
        }
        return n2;
    }

    private static void void_a(int n2) {
        g_ = n2;
        if (g_ >= 127) {
            g_ -= 127;
            var_boolean_c = true;
        }
    }

    static final byte[] byte_arr_a(int n2) {
        return p.byte_arr_b(n2);
    }

    private static void void_b(int n2) {
        if (n2 == 0) {
            return;
        }
        if (x == 3) {
            z += n2;
            try {
                while (n2 > 0) {
                    n2 = (int)((long)n2 - var_java_io_InputStream_a.skip(n2));
                }
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        if (var_byte_arr_d == null) {
            var_byte_arr_d = new byte[256];
        }
        while (n2 > 256) {
            p.int_a(var_byte_arr_d, 0, 256);
            n2 -= 256;
        }
        if (n2 > 0) {
            p.int_a(var_byte_arr_d, 0, n2);
        }
    }

    private static int int_a() {
        int n2 = 0;
        try {
            n2 = var_java_io_InputStream_a.read();
        }
        catch (Exception exception) {}
        ++z;
        return n2;
    }

    private static int int_i() {
        return p.int_a() & 0xFF | (p.int_a() & 0xFF) << 8;
    }

    private static int int_a(byte[] byArray, int n2, int n3) {
        n2 = 0;
        int n4 = n3;
        try {
            while (n4 > 0) {
                int n5 = var_java_io_InputStream_a.read(byArray, n2, n4);
                n4 -= n5;
                n2 += n5;
            }
        }
        catch (Exception exception) {}
        z += n3;
        return n3;
    }

    static final Object java_lang_Object_a(int n2) {
        Object object;
        p.int_b(n2);
        var_int_D = 0;
        if (var_boolean_c) {
            object = p.byte_arr_b(n2);
            object = new ByteArrayInputStream((byte[])object);
            object = p.java_lang_Object_a((InputStream)object);
        } else {
            object = p.java_lang_Object_a(var_java_io_InputStream_a);
            z += var_int_D;
        }
        return object;
    }

    static void b(String string) {
        if (var_byte_arr_arr_a == null) {
            InputStream inputStream = var_java_io_InputStream_a;
            var_java_io_InputStream_a = p.java_io_InputStream_a(string);
            int n2 = p.int_a();
            var_byte_arr_arr_a = new byte[n2][];
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = p.int_a();
                p.var_byte_arr_arr_a[i2] = new byte[n3];
                p.int_a(var_byte_arr_arr_a[i2], 0, n3);
            }
            try {
                var_java_io_InputStream_a.close();
            }
            catch (Exception exception) {}
            var_java_io_InputStream_a = inputStream;
        }
    }

    static String java_lang_String_b(int n2) {
        if (n2 >= var_byte_arr_arr_a.length) {
            return "";
        }
        try {
            return new String(var_byte_arr_arr_a[n2], "UTF-8");
        }
        catch (Exception exception) {
            return "";
        }
    }

    private static int int_j(int n2) {
        long l2 = (var_long_e >> 11) * (long)var_short_arr_b[n2];
        if (var_long_f < l2) {
            var_long_e = l2;
            int n3 = n2;
            var_short_arr_b[n3] = (short)(var_short_arr_b[n3] + (2048 - var_short_arr_b[n2] >> 5));
            if (var_long_e < 0x1000000L) {
                var_long_f = var_long_f << 8 | (long)(var_byte_arr_e[var_int_C++] & 0xFF);
                var_long_e <<= 8;
            }
            return 0;
        }
        var_long_f -= l2;
        int n4 = n2;
        var_short_arr_b[n4] = (short)(var_short_arr_b[n4] - (var_short_arr_b[n2] >> 5));
        if ((var_long_e -= l2) < 0x1000000L) {
            var_long_f = var_long_f << 8 | (long)(var_byte_arr_e[var_int_C++] & 0xFF);
            var_long_e <<= 8;
        }
        return 1;
    }

    private static int int_a(int n2, int n3) {
        int n4 = 1;
        for (int i2 = n3; i2 > 0; --i2) {
            n4 = (n4 << 1) + p.int_j(n2 + n4);
        }
        return n4 - (1 << n3);
    }

    private static int b(int n2, int n3) {
        if (p.int_j(n2) == 0) {
            return p.int_a(n2 + 2 + (n3 << 3), 3);
        }
        if (p.int_j(n2 + 1) == 0) {
            return 8 + p.int_a(n2 + 130 + (n3 << 3), 3);
        }
        return 16 + p.int_a(n2 + 258, 8);
    }

    private static int c(int n2, int n3) {
        int n4 = 1;
        int n5 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n6 = p.int_j(n2 + n4);
            n4 = (n4 << 1) + n6;
            n5 |= n6 << i2;
        }
        return n5;
    }

    static final int int_d() {
        return k;
    }

    static final int int_e() {
        return l;
    }

    static final void u() {
        System.gc();
    }

    static final void void_i(int n2) {
        var_javax_microedition_lcdui_Graphics_a.setColor(n2);
    }

    private static void void_a(int n2, int n3, int n4) {
        var_javax_microedition_lcdui_Graphics_a.setColor(0xFF000000 | n2 << 16 | n3 << 8 | n4);
    }

    static final void void_a(int n2, int n3, int n4, int n5) {
        p.c(var_javax_microedition_lcdui_Graphics_a, n2, n3, n4, n5);
    }

    static final int int_a(Graphics graphics) {
        return graphics.getClipX();
    }

    static final int int_b(Graphics graphics) {
        return graphics.getClipY();
    }

    static final int int_c(Graphics graphics) {
        return graphics.getClipWidth();
    }

    static final int int_d(Graphics graphics) {
        return graphics.getClipHeight();
    }

    static final void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.clipRect(n2, n3, n4, n5);
    }

    static final void c(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setClip(n2, n3, n4, n5);
    }

    static final boolean boolean_a(Graphics graphics) {
        return graphics != null;
    }

    static final void b(int n2, int n3, int n4, int n5) {
        p.d(var_javax_microedition_lcdui_Graphics_a, n2, n3, n4, n5);
    }

    static final void d(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.drawLine(n2, n3, n4, n5);
    }

    static final void c(int n2, int n3, int n4, int n5) {
        p.e(var_javax_microedition_lcdui_Graphics_a, n2, n3, n4, n5);
    }

    static final void e(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.fillRect(n2, n3, n4, n5);
    }

    static final void d(int n2, int n3, int n4, int n5) {
        int n6 = n5;
        n5 = n4;
        n4 = n3;
        n3 = n2;
        Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
        graphics.drawRect(n3, n4, n5, n6);
    }

    static final void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = n7;
        n7 = n6;
        n6 = n5;
        n5 = n4;
        n4 = n3;
        n3 = n2;
        Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
        graphics.fillArc(n3, n4, n5, n6, n7, n8);
    }

    static final void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = n7;
        n7 = n6;
        n6 = n5;
        n5 = n4;
        n4 = n3;
        n3 = n2;
        Graphics graphics = var_javax_microedition_lcdui_Graphics_a;
        graphics.drawArc(n3, n4, n5, n6, n7, n8);
    }

    static final void a(Image image, int n2, int n3, int n4) {
        p.a(var_javax_microedition_lcdui_Graphics_a, image, n2, n3, 20);
    }

    static final void a(Graphics graphics, Image image, int n2, int n3, int n4) {
        boolean bl = true;
        Graphics graphics2 = graphics;
        try {
            graphics2.drawImage(image, n2, n3, n4);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static final void a(Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        boolean bl = true;
        n9 = 20;
        n3 = 0;
        n2 = 0;
        Image image2 = image;
        if (n2 < 0) {
            n4 += n2;
            n2 = 0;
        }
        if (n2 + n4 >= image2.getWidth()) {
            n4 += image2.getWidth() - (n2 + n4);
        }
        if (n3 < 0) {
            n5 += n3;
            n3 = 0;
        }
        if (n3 + n5 >= image2.getHeight()) {
            n5 += image2.getHeight() - (n3 + n5);
        }
        if (n5 <= 0 || n4 <= 0) {
            return;
        }
        try {
            var_javax_microedition_lcdui_Graphics_a.drawRegion(image2, n2, n3, n4, n5, n6, n7, n8, n9);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static final void c(int n2, int n3, int n4, int n5, int n6, int n7) {
        var_javax_microedition_lcdui_Graphics_a.fillTriangle(n2, n3, n4, n5, n6, n7);
    }

    static final Image a(int[] object, int n2, int n3, boolean bl) {
        Image image = Image.createRGBImage((int[])object, (int)n2, (int)n3, (boolean)bl);
        object = image;
        return image;
    }

    static final void a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl) {
        p.a(graphics, nArray, n2, n3, n4, n5, n6, n7, bl, true, 0);
    }

    static final void a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl, boolean bl2, int n8) {
        int n9 = -1;
        Graphics graphics2 = graphics;
        p.a(graphics2, nArray, n2, n3, n4, n5, n6, n7, bl, bl2, n8, -1, true);
    }

    static final void a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl, boolean bl2, int n8, int n9, boolean bl3) {
        int n10;
        if (n10 != 0) {
            if ((n10 & 4) != 0) {
                n3 = n6;
                n6 = n7;
                n7 = n3;
                n3 = n6;
            }
            nArray = j.a(nArray, n6, n7, n10);
        }
        int n11 = graphics.getTranslateX();
        n10 = graphics.getTranslateY();
        graphics.translate(-n11, -n10);
        graphics.drawRGB(nArray, n2, n3, n4 + n11, n5 + n10, n6, n7, bl);
        graphics.translate(n11, n10);
    }

    static final int int_i(int n2) {
        return var_javax_microedition_lcdui_Graphics_a.getDisplayColor(n2);
    }

    public static final Image javax_microedition_lcdui_Image_a(byte[] byArray, int n2, int n3) {
        return Image.createImage((byte[])byArray, (int)0, (int)n3);
    }

    public static final Image javax_microedition_lcdui_Image_a(int n2, int n3) {
        return Image.createImage((int)n2, (int)n3);
    }

    public static final Graphics a(Image image) {
        return image.getGraphics();
    }

    public static final void a(Image image, int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7) {
        image.getRGB(nArray, n2, n3, n4, n5, n6, n7);
    }

    static byte byte_a(byte[] byArray, int n2) {
        return byArray[n2];
    }

    static short short_a(byte[] byArray, int n2) {
        return (short)(byArray[n2++] & 0xFF | (byArray[n2] & 0xFF) << 8);
    }

    private static Object java_lang_Object_a(InputStream inputStream) {
        Object[] objectArray = null;
        try {
            int n2 = p.int_a(inputStream);
            int n3 = n2 >> 4;
            int n4 = n2 & 7;
            n2 = (n2 & 8) != 0 ? p.b(inputStream) : p.int_a(inputStream);
            switch (n4) {
                case 0: {
                    byte[] byArray = new byte[n2];
                    for (n3 = 0; n3 < n2; ++n3) {
                        byArray[n3] = (byte)p.int_a(inputStream);
                    }
                    objectArray = byArray;
                    break;
                }
                case 1: {
                    short[] sArray = new short[n2];
                    if (n3 == 0) {
                        for (n3 = 0; n3 < n2; ++n3) {
                            sArray[n3] = (byte)p.int_a(inputStream);
                        }
                    } else {
                        for (n3 = 0; n3 < n2; ++n3) {
                            sArray[n3] = (short)p.b(inputStream);
                        }
                    }
                    objectArray = sArray;
                    break;
                }
                case 2: {
                    int[] nArray = new int[n2];
                    if (n3 == 0) {
                        for (n3 = 0; n3 < n2; ++n3) {
                            nArray[n3] = (byte)p.int_a(inputStream);
                        }
                    } else if (n3 == 1) {
                        for (n3 = 0; n3 < n2; ++n3) {
                            nArray[n3] = (short)p.b(inputStream);
                        }
                    } else {
                        for (n3 = 0; n3 < n2; ++n3) {
                            nArray[n3] = p.c(inputStream);
                        }
                    }
                    objectArray = nArray;
                    break;
                }
                default: {
                    Object[] objectArray2;
                    switch (n4 &= 3) {
                        case 0: {
                            Object object;
                            if (n3 == 2) {
                                object = new byte[n2][];
                                objectArray2 = (Object[])object;
                                break;
                            }
                            byte[][][] byArrayArray = new byte[n2][][];
                            object = byArrayArray;
                            objectArray2 = (Object[])byArrayArray;
                            break;
                        }
                        case 1: {
                            Object object;
                            if (n3 == 2) {
                                short[][] sArrayArray = new short[n2][];
                                object = sArrayArray;
                                objectArray2 = (Object[])sArrayArray;
                                break;
                            }
                            short[][][] sArrayArray = new short[n2][][];
                            object = sArrayArray;
                            objectArray2 = (Object[])sArrayArray;
                            break;
                        }
                        default: {
                            Object object;
                            if (n3 == 2) {
                                int[][] nArrayArray = new int[n2][];
                                object = nArrayArray;
                                objectArray2 = (Object[])nArrayArray;
                                break;
                            }
                            int[][][] nArrayArray = new int[n2][][];
                            object = nArrayArray;
                            objectArray2 = (Object[])nArrayArray;
                        }
                    }
                    for (int i2 = 0; i2 < n2; ++i2) {
                        objectArray2[i2] = p.java_lang_Object_a(inputStream);
                    }
                    objectArray = objectArray2;
                    break;
                }
            }
        }
        catch (Exception exception) {}
        return objectArray;
    }

    private static int int_a(InputStream inputStream) {
        int n2 = inputStream.read();
        if (n2 >= 0) {
            ++var_int_D;
        }
        return n2;
    }

    private static int b(InputStream inputStream) {
        return p.int_a(inputStream) & 0xFF | (p.int_a(inputStream) & 0xFF) << 8;
    }

    private static int c(InputStream inputStream) {
        return p.int_a(inputStream) & 0xFF | (p.int_a(inputStream) & 0xFF) << 8 | ((p.int_a(inputStream) & 0xFF) << 16 | (p.int_a(inputStream) & 0xFF) << 24);
    }

    private static int a(InputStream inputStream, byte[] byArray, int n2, int n3) {
        n2 = 0;
        int n4 = n3;
        try {
            while (n4 > 0) {
                int n5 = inputStream.read(byArray, n2, n4);
                n4 -= n5;
                n2 += n5;
            }
        }
        catch (Exception exception) {}
        var_int_D += n3;
        return n3;
    }

    private static int d(InputStream inputStream) {
        try {
            E = p.c(inputStream);
            var_int_arr_d = new int[E + 1];
            for (int i2 = 1; i2 < E + 1; ++i2) {
                p.var_int_arr_d[i2] = p.c(inputStream);
            }
            g = new byte[var_int_arr_d[E]];
            p.a(inputStream, g, 0, g.length);
        }
        catch (Exception exception) {}
        return g.length + (E + 1 << 2);
    }

    static void a(String string, int n2) {
        n2 = 0;
        p.void_i();
        p.void_a(string);
        p.int_b(n2);
        if (var_boolean_c) {
            int n3 = n2;
            Object object = p.byte_arr_b(n3);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
            object = byteArrayInputStream;
            p.d(byteArrayInputStream);
        } else {
            p.d(var_java_io_InputStream_a);
        }
        p.t();
        p.void_h();
    }

    static void b(String object, int n2, int n3) {
        int n4;
        n2 = 0;
        p.void_i();
        p.void_a((String)object);
        p.int_b(n2);
        if (var_boolean_c) {
            n4 = n2;
            object = new ByteArrayInputStream(p.byte_arr_b(n4));
            p.d((InputStream)object);
        } else {
            z += p.d(var_java_io_InputStream_a);
        }
        int n5 = E;
        int[] nArray = var_int_arr_d;
        byte[] byArray = g;
        p.void_i();
        p.int_b(n3);
        if (var_boolean_c) {
            n4 = n3;
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(p.byte_arr_b(n4));
            p.d(byteArrayInputStream);
        } else {
            z += p.d(var_java_io_InputStream_a);
        }
        int n6 = E;
        int[] nArray2 = var_int_arr_d;
        byte[] byArray2 = g;
        int n7 = 1;
        while (n7 < n6 + 1) {
            int n8 = n7++;
            nArray2[n8] = nArray2[n8] + nArray[n5];
        }
        p.void_i();
        p.t();
        E = n5 + n6;
        var_int_arr_d = new int[E + 1];
        System.arraycopy(nArray, 0, var_int_arr_d, 0, nArray.length);
        System.arraycopy(nArray2, 1, var_int_arr_d, nArray.length, nArray2.length - 1);
        g = new byte[var_int_arr_d[E]];
        System.arraycopy(byArray, 0, g, 0, byArray.length);
        System.arraycopy(byArray2, 0, g, byArray.length, byArray2.length);
        p.void_h();
    }

    static final void c(String string) {
        var_java_lang_String_b = string;
    }

    private static String java_lang_String_a(byte[] byArray, int n2, int n3) {
        char[] cArray = new char[n3];
        int n4 = 0;
        int n5 = n2;
        n2 += n3;
        while (n5 < n2) {
            if ((byArray[n5] & 0x80) == 0) {
                cArray[n4++] = (char)byArray[n5++];
                continue;
            }
            if ((byArray[n5] & 0xE0) == 224 && n5 + 2 < n2 && (byArray[n5 + 1] & 0xC0) == 128 && (byArray[n5 + 2] & 0xC0) == 128) {
                cArray[n4++] = (char)((byArray[n5] & 0xF) << 12 | (byArray[n5 + 1] & 0x3F) << 6 | byArray[n5 + 2] & 0x3F);
                n5 += 3;
                continue;
            }
            if ((byArray[n5] & 0xC0) == 192 && n5 + 1 < n2 && (byArray[n5 + 1] & 0xC0) == 128) {
                cArray[n4++] = (char)((byArray[n5] & 0x1F) << 6 | byArray[n5 + 1] & 0x3F);
                n5 += 2;
                continue;
            }
            return "";
        }
        return new String(cArray, 0, n4);
    }

    static String java_lang_String_a(int n2) {
        if (var_java_lang_String_arr_a != null) {
            return var_java_lang_String_arr_a[n2];
        }
        try {
            int n3 = var_int_arr_d[n2 + 1] - var_int_arr_d[n2];
            if (n3 == 0) {
                return null;
            }
            String string = !var_java_lang_String_b.equals("UTF-8") ? new String(g, var_int_arr_d[n2], n3, var_java_lang_String_b) : p.java_lang_String_a(g, var_int_arr_d[n2], n3);
            return string;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static void void_h() {
        String[] stringArray = new String[E];
        for (int i2 = 0; i2 < E; ++i2) {
            stringArray[i2] = p.java_lang_Object_a(i2);
        }
        var_java_lang_String_arr_a = stringArray;
        var_int_arr_d = null;
        g = null;
        System.gc();
    }

    private static void void_i() {
        if (var_java_lang_String_arr_a != null) {
            for (int i2 = 0; i2 < E; ++i2) {
                p.var_java_lang_String_arr_a[i2] = null;
            }
            var_java_lang_String_arr_a = null;
        }
        var_int_arr_d = null;
        g = null;
        E = 0;
    }

    static String java_lang_String_a(int n2, int n3) {
        String string = " ";
        n3 = 0;
        if (n2 < 1000) {
            return "" + n2;
        }
        String string2 = "";
        switch (n3) {
            case 0: 
            case 7: 
            case 8: 
            case 9: {
                string2 = ",";
                break;
            }
            case 1: 
            case 3: 
            case 5: {
                string2 = ".";
                break;
            }
            case 12: 
            case 13: {
                string2 = string;
                break;
            }
            case 2: 
            case 4: 
            case 6: 
            case 10: {
                if (n2 < 10000) break;
                string2 = string;
                break;
            }
            case 11: 
            case 14: {
                if (n2 < 10000) break;
                string2 = ".";
                break;
            }
            default: {
                return "" + n2;
            }
        }
        String string3 = "";
        int n4 = n2 % 1000 < 0 ? -(n2 % 1000) : n2 % 1000;
        n2 /= 1000;
        while (n4 != 0 || n2 != 0) {
            string3 = n4 < 10 ? "00" + (n4 < 0 ? -n4 : n4) + string3 : (n4 < 100 ? "0" + (n4 < 0 ? -n4 : n4) + string3 : (n4 < 0 ? -n4 : n4) + string3);
            n4 = n2 % 1000;
            if ((n2 /= 1000) != 0) {
                string3 = string2 + string3;
                continue;
            }
            if (n4 == 0) continue;
            string3 = n4 + string2 + string3;
            n4 = 0;
        }
        return string3;
    }

    public static void void_j(int n2) {
        if (n2 != F || var_javax_microedition_lcdui_Image_b == null) {
            F = n2;
            var_int_arr_e = j.var_int_arr_b;
            if (j.var_int_arr_b == null) {
                var_int_arr_e = new int[4096];
            }
            int n3 = 4096;
            while (n3 > 0) {
                p.var_int_arr_e[--n3] = n2;
            }
            var_javax_microedition_lcdui_Image_b = p.a(var_int_arr_e, 64, 64, true);
        }
    }

    public static void f(Graphics graphics, int n2, int n3, int n4, int n5) {
        Graphics graphics2 = graphics;
        int n6 = graphics2.getClipX();
        graphics2 = graphics;
        int n7 = graphics2.getClipY();
        graphics2 = graphics;
        int n8 = graphics2.getClipWidth();
        graphics2 = graphics;
        int n9 = graphics2.getClipHeight();
        int n10 = n2 > n6 ? n2 : n6;
        int n11 = n3 > n7 ? n3 : n7;
        n4 = (n2 + n4 < n6 + n8 ? n2 + n4 : n6 + n8) - n10;
        n5 = (n3 + n5 < n7 + n9 ? n3 + n5 : n7 + n9) - n11;
        if (n4 <= 0 || n5 <= 0) {
            return;
        }
        p.c(graphics, n10, n11, n4, n5);
        n4 += n10;
        n5 += n11;
        for (n2 = n10; n2 < n4; n2 += 64) {
            for (n3 = n11; n3 < n5; n3 += 64) {
                p.a(graphics, var_javax_microedition_lcdui_Image_b, n2, n3, 20);
            }
        }
        p.c(graphics, n6, n7, n8, n9);
    }

    private static final void b(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl) {
        p.a(graphics, nArray, 0, n3, n4, n5, n6, n7, bl);
    }

    static final void v() {
        G = 0;
        L = 0;
        J = k;
        K = l;
        int[][] nArrayArray = new int[14][];
        var_int_arr_arr_a = nArrayArray;
        nArrayArray[11] = new int[5];
        int n2 = 11;
        switch (11) {
            case 0: {
                break;
            }
            case 1: {
                break;
            }
            case 7: {
                break;
            }
            case 8: {
                break;
            }
            case 9: {
                break;
            }
            case 10: {
                break;
            }
            case 11: {
                p.var_int_arr_arr_a[11][1] = 100;
                p.var_int_arr_arr_a[11][2] = -1;
                p.var_int_arr_arr_a[11][0] = -1;
                p.var_int_arr_arr_a[11][3] = 100;
                p.var_int_arr_arr_a[11][4] = 100;
            }
        }
        H = 0;
        var_boolean_e = true;
    }

    static final Image javax_microedition_lcdui_Image_a() {
        return var_javax_microedition_lcdui_Image_c;
    }

    static final void w() {
        I = 1;
    }

    static final boolean boolean_f() {
        return I != 0 || H != 0;
    }

    static final void void_k(int n2) {
        n2 = 0;
        n2 = 11;
        G |= 1 << n2;
        if ((1 << n2 & 0x27F) != 0) {
            G &= 0xFFFFFD80;
        }
        if ((1 << n2 & 0x1F) != 0) {
            H |= 1 << n2;
        }
    }

    static final boolean boolean_f(int n2) {
        return (G & 1 << n2) != 0;
    }

    static final int int_f() {
        return G & 0x3DE0;
    }

    static final void x() {
        G &= 0xFFFFC21F;
    }

    static final void void_b(int n2, int n3, int n4) {
        p.var_int_arr_arr_a[11][n3] = n4;
    }

    static final int int_h(int n2, int n3) {
        return var_int_arr_arr_a[11][n3];
    }

    static final void void_l(int n2) {
        L += n2;
    }

    static final int int_g() {
        int n2 = p.int_h(11, 1);
        if (n2 != 100) {
            return n2;
        }
        return p.int_h(11, 3);
    }

    static final int int_h() {
        int n2 = p.int_h(11, 1);
        if (n2 != 100) {
            return n2;
        }
        return p.int_h(11, 4);
    }

    static final void void_m(int n2) {
        p.void_b(11, 1, n2);
        p.void_b(11, 3, n2);
        p.void_b(11, 4, n2);
    }

    private static final boolean a(boolean bl, int n2) {
        if (n2 == 1) {
            return false;
        }
        if (n2 == 2) {
            return true;
        }
        return bl;
    }

    static final int[] a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, boolean bl, boolean bl2) {
        int[] nArray = j.a(null);
        p.a(image, nArray, 0, n4, 0, 0, n4, n5);
        return p.a(graphics, nArray, n2, n3, n4, n5, n6, bl, bl2);
    }

    static final int[] a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, boolean n7, boolean n8) {
        block31: {
            block33: {
                int n9;
                int n10;
                int n11;
                int n12;
                int n13;
                int n14;
                int n15;
                int n16;
                int[] nArray2;
                int n17;
                boolean bl;
                int n18;
                int n19;
                block35: {
                    block34: {
                        block32: {
                            var_boolean_D = n7;
                            h_ = n4;
                            i_ = n5;
                            if ((G & 0x1580) != 0) {
                                if ((n6 & 4) != 0) {
                                    h_ = n5;
                                    i_ = n4;
                                    n4 = h_;
                                    n5 = i_;
                                }
                                nArray = j.a(nArray, n4, n5, n6);
                            }
                            int[] nArray3 = j.a(nArray, n4, n5);
                            if ((G & 0x800) == 0) break block31;
                            n8 = p.a(n8 != 0, var_int_arr_arr_a[11][0]) ? 1 : 0;
                            n19 = n6;
                            n18 = n8;
                            bl = n7;
                            n17 = var_int_arr_arr_a[11][2];
                            n8 = p.int_h();
                            n7 = p.int_g();
                            n6 = n5;
                            n5 = n4;
                            n4 = n3;
                            n3 = n2;
                            nArray2 = nArray3;
                            n16 = 0;
                            n15 = n19 & 0xFFFFFFFE;
                            if (n15 != 0) {
                                if ((n15 & 4) != 0) {
                                    h_ = n6;
                                    i_ = n5;
                                    n5 = h_;
                                    n6 = i_;
                                }
                                nArray = j.a(nArray, n5, n6, n15);
                                nArray2 = j.a(nArray, n5, n6);
                            }
                            n7 = n5 * n7 / 100 + (n5 * n7 % 100 != 0 ? 1 : 0);
                            n8 = n6 * n8 / 100 + (n6 * n8 % 100 != 0 ? 1 : 0);
                            if (n7 <= 0 || n8 <= 0) {
                                return null;
                            }
                            n15 = (n5 << 8) / n7;
                            n14 = (n6 << 8) / n8;
                            n6 = j.var_int_e;
                            n13 = j.var_int_f;
                            n12 = n7;
                            n11 = 0;
                            n10 = n7;
                            n9 = 0;
                            if (n3 >= 0) break block32;
                            if ((n7 += n3) <= 0) break block33;
                            n11 = -n3;
                            n3 = 0;
                        }
                        if (n4 >= 0) break block34;
                        if ((n8 += n4) <= 0) break block33;
                        n9 = -n4;
                        n4 = 0;
                    }
                    if (n3 + n7 <= n6) break block35;
                    n7 = n6 - n3;
                    if (n7 <= 0) break block33;
                    n10 = n11 + n7;
                }
                if ((n4 + n8 <= n13 || (n8 = n13 - n4) > 0) && (n13 = nArray2.length / n7) > 0) {
                    int n20 = n13;
                    int n21 = n4;
                    if (n17 < 0) {
                        int n22 = n13 * n7;
                        if ((n19 & 1) != 0) {
                            n19 = (n12 - n10) * n15;
                            n18 = n15;
                        } else {
                            n19 = (n10 - 1) * n15;
                            n18 = -n15;
                        }
                        n20 = n8 - n8 / n13 * n13;
                        if (n20 == 0) {
                            n20 = n13;
                        }
                        n15 = n20;
                        n16 = n20 * n7;
                        n21 = n4 + n8 - n20;
                        n12 = n8;
                        n9 = (n12 + n9) * n14;
                        while (--n12 >= 0) {
                            n6 = (((n9 -= n14) >> 8) * n5 << 8) + n19;
                            int n23 = n10;
                            while (--n23 >= n11) {
                                nArray2[--n16] = nArray[n6 >> 8];
                                n6 += n18;
                            }
                            if (--n20 != 0) continue;
                            p.b(graphics, nArray2, 0, n7, n3, n21, n7, n15, bl);
                            n15 = n13;
                            n21 -= n13;
                            n20 = n13;
                            n16 = n22;
                        }
                    } else {
                        int n24;
                        if ((n19 & 1) != 0) {
                            n24 = (n12 - n11 - 1) * n15;
                            n19 = -n15;
                        } else {
                            n24 = n11 * n15;
                            n19 = n15;
                        }
                        if (n18 == 0 && !bl) {
                            n17 = (n17 & 0xFF) << 24;
                            n18 = 0;
                            n15 = n9 * n14;
                            while (n18 < n8) {
                                n4 = (n15 >> 8) * n5;
                                n12 = 0;
                                n9 = n24;
                                while (n12 < n7) {
                                    n6 = n4 + (n9 >> 8);
                                    nArray2[n16++] = n17 | nArray[n6] & 0xFFFFFF;
                                    ++n12;
                                    n9 += n19;
                                }
                                if (--n20 == 0) {
                                    p.b(graphics, nArray2, 0, n7, n3, n21, n7, n13, true);
                                    n21 += n13;
                                    n20 = n13;
                                    n16 = 0;
                                }
                                ++n18;
                                n15 += n14;
                            }
                        } else if (n18 == 0 && bl) {
                            n17 = (n17 & 0xFF) << 24;
                            n18 = 0;
                            n15 = n9 * n14;
                            while (n18 < n8) {
                                n4 = (n15 >> 8) * n5;
                                n12 = 0;
                                n9 = n24;
                                while (n12 < n7) {
                                    n6 = n4 + (n9 >> 8);
                                    int n25 = nArray[n6] & 0xFFFFFF;
                                    nArray2[n16++] = n25 != 0xFF00FF ? n17 | n25 : 0;
                                    ++n12;
                                    n9 += n19;
                                }
                                if (--n20 == 0) {
                                    p.b(graphics, nArray2, 0, n7, n3, n21, n7, n13, true);
                                    n21 += n13;
                                    n20 = n13;
                                    n16 = 0;
                                }
                                ++n18;
                                n15 += n14;
                            }
                        } else {
                            n18 = 0;
                            n15 = n9 * n14;
                            while (n18 < n8) {
                                n4 = (n15 >> 8) * n5;
                                n12 = 0;
                                n9 = n24;
                                while (n12 < n7) {
                                    n6 = n4 + (n9 >> 8);
                                    int n26 = nArray[n6] >>> 24;
                                    n26 = n26 * n17 >> 8;
                                    n26 = (n26 & 0xFF & 0xFF) << 24;
                                    nArray2[n16++] = n26 | nArray[n6] & 0xFFFFFF;
                                    ++n12;
                                    n9 += n19;
                                }
                                if (--n20 == 0) {
                                    p.b(graphics, nArray2, 0, n7, n3, n21, n7, n13, true);
                                    n21 += n13;
                                    n20 = n13;
                                    n16 = 0;
                                }
                                ++n18;
                                n15 += n14;
                            }
                        }
                        if (n20 != n13) {
                            p.b(graphics, nArray2, 0, n7, n3, n21, n7, n13 - n20, true);
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9 = n6 >> 16 & 0xFF;
        int n10 = n6 >> 8 & 0xFF;
        n6 &= 0xFF;
        int n11 = n7 >> 16 & 0xFF;
        int n12 = n7 >> 8 & 0xFF;
        n7 &= 0xFF;
        n11 -= n9;
        n12 -= n10;
        n7 -= n6;
        n4 = n2 + n4 - 1;
        n5 = n3 + n5 - 1;
        n9 <<= 16;
        n10 <<= 16;
        n6 <<= 16;
        if (n8 == 4) {
            n8 = n4 - n2;
            n11 = (n11 << 16) / n8;
            n12 = (n12 << 16) / n8;
            n7 = (n7 << 16) / n8;
            for (n8 = n4; n8 >= n2; --n8) {
                p.void_a(n9 >> 16, n10 >> 16, n6 >> 16);
                p.b(n8, n3, n8, n5);
                n9 += n11;
                n10 += n12;
                n6 += n7;
            }
            return;
        }
        if (n8 == 8) {
            n8 = n4 - n2;
            n11 = (n11 << 16) / n8;
            n12 = (n12 << 16) / n8;
            n7 = (n7 << 16) / n8;
            for (n8 = n2; n8 <= n4; ++n8) {
                p.void_a(n9 >> 16, n10 >> 16, n6 >> 16);
                p.b(n8, n3, n8, n5);
                n9 += n11;
                n10 += n12;
                n6 += n7;
            }
            return;
        }
        if (n8 == 16) {
            n8 = n5 - n3;
            n11 = (n11 << 16) / n8;
            n12 = (n12 << 16) / n8;
            n7 = (n7 << 16) / n8;
            for (n8 = n5; n8 >= n3; --n8) {
                p.void_a(n9 >> 16, n10 >> 16, n6 >> 16);
                p.b(n2, n8, n4, n8);
                n9 += n11;
                n10 += n12;
                n6 += n7;
            }
            return;
        }
        if (n8 == 32) {
            n8 = n5 - n3;
            n11 = (n11 << 16) / n8;
            n12 = (n12 << 16) / n8;
            n7 = (n7 << 16) / n8;
            for (n8 = n3; n8 <= n5; ++n8) {
                p.void_a(n9 >> 16, n10 >> 16, n6 >> 16);
                p.b(n2, n8, n4, n8);
                n9 += n11;
                n10 += n12;
                n6 += n7;
            }
        }
    }

    protected void pointerReleased(int n2, int n3) {
    }

    protected void pointerPressed(int n2, int n3) {
    }

    protected void pointerDragged(int n2, int n3) {
    }

    static {
        var_javax_microedition_lcdui_Graphics_a = null;
        var_javax_microedition_lcdui_Graphics_b = null;
        var_javax_microedition_lcdui_Graphics_c = null;
        k = 640;
        l = 360;
        m = 62;
        n = -1;
        var_javax_microedition_lcdui_Image_a = null;
        var_javax_microedition_lcdui_Graphics_d = null;
        var_boolean_b = true;
        o = -9999;
        q = 24;
        r = 256;
        f_ = 256;
        s = p.int_d(90);
        t = p.int_d(180);
        u = p.int_d(270);
        v = p.int_d(360);
        w = 804;
        var_int_D = 0;
        var_java_lang_String_b = "UTF-8";
        var_boolean_d = false;
        var_boolean_C = true;
        var_boolean_e = false;
        G = 0;
        var_int_arr_arr_a = null;
        var_javax_microedition_lcdui_Image_c = null;
        var_javax_microedition_lcdui_Graphics_e = null;
        H = 0;
        I = 0;
    }
}

