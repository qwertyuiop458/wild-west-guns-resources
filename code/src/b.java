/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 *  javax.microedition.rms.RecordStore
 */
import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class b
implements Runnable,
CommandListener {
    private static String var_java_lang_String_a;
    private static String var_java_lang_String_b;
    private static String var_java_lang_String_c;
    private static int var_int_a;
    private static String var_java_lang_String_d;
    private static Font var_javax_microedition_lcdui_Font_a;
    private static int var_int_b;
    private static int var_int_c;
    private static int var_int_d;
    private static int var_int_e;
    private static int var_int_f;
    private static int var_int_g;
    private static int var_int_h;
    private static int var_int_i;
    private static boolean[] var_boolean_arr_a;
    private static int[] var_int_arr_a;
    private static int var_int_j;
    private static int var_int_k;
    private static int var_int_l;
    private static int var_int_m;
    private static int var_int_n;
    private static int var_int_o;
    private static int var_int_p;
    private static int var_int_q;
    private static int var_int_r;
    private static int var_int_s;
    private static int var_int_t;
    private static int var_int_u;
    private static int v;
    private static int w;
    private static int x;
    private static int y;
    private static int z;
    private static int A;
    private static int B;
    private static int C;
    private static int D;
    private static int E;
    private static int F;
    private static int G;
    private static int H;
    private static int I;
    private static int J;
    private static int K;
    private static int L;
    private static int[] var_int_arr_b;
    private static byte[][] var_byte_arr_arr_a;
    private static int M;
    private static byte[] var_byte_arr_a;
    private static int N;
    private static int O;
    private static int P;
    private static int Q;
    private static int R;
    private static Image[] var_javax_microedition_lcdui_Image_arr_a;
    private static int S;
    private static int[] var_int_arr_c;
    private static int T;
    private static int U;
    private static boolean var_boolean_a;
    private static final String[] var_java_lang_String_arr_a;
    private static String var_java_lang_String_e;
    private static String var_java_lang_String_f;
    private static String var_java_lang_String_g;
    private static String var_java_lang_String_h;
    private static boolean var_boolean_b;
    private static boolean var_boolean_c;
    private static boolean var_boolean_d;
    private static String var_java_lang_String_i;
    private static String[] var_java_lang_String_arr_b;
    private static String[] var_java_lang_String_arr_c;
    private static String[] var_java_lang_String_arr_d;
    private static String[] var_java_lang_String_arr_e;
    private static int V;
    private static int W;
    private static String[] var_java_lang_String_arr_f;
    private static short[] var_short_arr_a;
    private static int X;
    private static boolean var_boolean_e;
    private static boolean var_boolean_f;
    private static boolean var_boolean_g;
    private static boolean var_boolean_h;
    private static long var_long_a;
    private static boolean var_boolean_i;
    private static MIDlet var_javax_microedition_midlet_MIDlet_a;
    private static Canvas var_javax_microedition_lcdui_Canvas_a;
    private static String var_java_lang_String_j;
    private static boolean var_boolean_j;
    private static CommandListener var_javax_microedition_lcdui_CommandListener_a;
    private static b var_b_a;
    private static boolean var_boolean_k;
    private static String var_java_lang_String_k;
    private static boolean var_boolean_l;
    private static boolean var_boolean_m;
    private static int Y;
    private static int Z;
    private static int aa;
    private static int ab;
    private static int ac;
    private static int ad;
    private static Image[] var_javax_microedition_lcdui_Image_arr_b;
    private static Image[] var_javax_microedition_lcdui_Image_arr_c;
    private static Image var_javax_microedition_lcdui_Image_a;
    private static Image var_javax_microedition_lcdui_Image_b;
    private static Image[] var_javax_microedition_lcdui_Image_arr_d;
    private static Image var_javax_microedition_lcdui_Image_c;
    private static Image var_javax_microedition_lcdui_Image_d;
    private static Image var_javax_microedition_lcdui_Image_e;
    private static Image var_javax_microedition_lcdui_Image_f;
    private static Image var_javax_microedition_lcdui_Image_g;
    private static Image var_javax_microedition_lcdui_Image_h;
    private static Image var_javax_microedition_lcdui_Image_i;
    private static Image var_javax_microedition_lcdui_Image_j;
    private static Image var_javax_microedition_lcdui_Image_k;
    private static Image var_javax_microedition_lcdui_Image_l;
    private static Image var_javax_microedition_lcdui_Image_m;
    private static Image var_javax_microedition_lcdui_Image_n;
    private static Image[] var_javax_microedition_lcdui_Image_arr_e;
    private static Image var_javax_microedition_lcdui_Image_o;
    private static Image var_javax_microedition_lcdui_Image_p;
    private static Image[][] var_javax_microedition_lcdui_Image_arr_arr_a;
    private static String[][] var_java_lang_String_arr_arr_a;
    private static int[][] var_int_arr_arr_a;
    private static int[][] var_int_arr_arr_b;
    private static int[] var_int_arr_d;
    private static int ae;
    private static int af;
    private static int ag;
    private static int ah;
    private static int ai;
    private static int aj;
    private static int ak;
    private static int al;
    private static int am;
    private static int an;
    private static int ao;
    private static String[] var_java_lang_String_arr_g;
    private static int[] var_int_arr_e;
    private static boolean[] var_boolean_arr_b;
    private static int ap;
    private static int aq;
    private static boolean var_boolean_n;
    private static byte var_byte_a;
    private static byte var_byte_b;
    private static int ar;
    private static boolean var_boolean_o;
    private static int as;
    private static int at;
    private static int au;
    private static int av;
    private static int aw;
    private static int ax;
    private static boolean var_boolean_p;
    private static String var_java_lang_String_l;
    private static String var_java_lang_String_m;
    private static String var_java_lang_String_n;
    private static String var_java_lang_String_o;
    private static String var_java_lang_String_p;
    private static boolean var_boolean_q;
    private static int ay;
    private static int az;
    private static int aA;
    private static int aB;
    private static int aC;
    private static int aD;
    private static Command var_javax_microedition_lcdui_Command_a;
    private static Command var_javax_microedition_lcdui_Command_b;
    private static int aE;
    private static boolean var_boolean_r;
    private static boolean var_boolean_s;
    private static int aF;
    private static int aG;
    private static int aH;
    private static int aI;
    private static int aJ;
    private static int aK;
    private static int aL;
    private static Hashtable var_java_util_Hashtable_a;
    private static boolean var_boolean_t;
    private static int aM;
    private static boolean var_boolean_u;
    private static short[] var_short_arr_b;

    private static boolean boolean_d() {
        b.void_b();
        try {
            InputStream inputStream = b.java_io_InputStream_a("/dataIGP");
            L = inputStream.read() & 0xFF;
            var_int_arr_b = new int[L += (inputStream.read() & 0xFF) << 8];
            int n2 = 0;
            while (n2 < L) {
                b.var_int_arr_b[n2] = inputStream.read() & 0xFF;
                int n3 = n2;
                var_int_arr_b[n3] = var_int_arr_b[n3] + ((inputStream.read() & 0xFF) << 8);
                int n4 = n2;
                var_int_arr_b[n4] = var_int_arr_b[n4] + ((inputStream.read() & 0xFF) << 16);
                int n5 = n2++;
                var_int_arr_b[n5] = var_int_arr_b[n5] + ((inputStream.read() & 0xFF) << 24);
            }
            inputStream.close();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private static void void_b() {
        var_int_arr_b = null;
        var_byte_arr_arr_a = null;
        L = 0;
        System.gc();
    }

    private static byte[] byte_arr_a(int n2) {
        if (n2 < 0 || n2 >= L - 1) {
            return null;
        }
        int n3 = var_int_arr_b[n2 + 1] - var_int_arr_b[n2];
        if (n3 == 0) {
            return null;
        }
        byte[] byArray = null;
        try {
            InputStream inputStream = b.java_io_InputStream_a("/dataIGP");
            inputStream.skip(2 + 4 * L + var_int_arr_b[n2]);
            byArray = new byte[n3];
            for (n2 = byArray.length; n2 > 0; n2 -= inputStream.read(byArray)) {
            }
            inputStream.close();
        }
        catch (Exception exception) {}
        return byArray;
    }

    private static int int_a(byte[] byArray) {
        return (byArray[M++] & 0xFF) + ((byArray[M++] & 0xFF) << 8);
    }

    private static byte[] byte_arr_a(byte[] byArray) {
        int n2 = b.int_a(byArray);
        byte[] byArray2 = new byte[n2];
        System.arraycopy(byArray, M, byArray2, 0, n2);
        M += n2;
        return byArray2;
    }

    private static Image javax_microedition_lcdui_Image_a(byte[] byArray) {
        byArray = b.byte_arr_a(byArray);
        return Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
    }

    private static String java_lang_String_a(int n2) {
        return "" + var_java_lang_String_arr_f[n2];
    }

    private static int int_a(int n2, int n3) {
        if (aM != 0) {
            if (n3 == 0 || n3 == P) {
                int n4 = var_byte_arr_a[n2 * 6 + n3] & 0xFF;
                n2 = var_byte_arr_a[n2 * 6 + n3 + 1] & 0xFF;
                n2 = 0 | (n2 & 0xFF) << 8;
                return n2 |= n4 & 0xFF;
            }
            int n5 = var_byte_arr_a[n2 * 6 + n3] & 0xFF;
            return n5;
        }
        return var_byte_arr_a[(n2 << 2) + n3] & 0xFF;
    }

    private static void a(int n2, Graphics graphics, int n3, int n4, int n5) {
        b.a(b.java_lang_String_a(n2), graphics, aA, n3, n4, n5);
    }

    private static void a(String string, Graphics graphics, int n2, int n3, int n4, int n5) {
        b.a(string, graphics, n3, n4, n5);
    }

    private static void a(String string, Graphics graphics, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        char[] cArray = string.toCharArray();
        b.var_int_arr_c[0] = 0;
        U = 0;
        int n9 = 0;
        int n10 = string.length();
        int n11 = 0;
        if (aA <= 176 && var_int_arr_e[aa] == 4) {
            n11 += 2;
        }
        for (n8 = 0; n8 < n10; ++n8) {
            char c2 = cArray[n8];
            n7 = n9 < 10 ? 1 : 0;
            boolean bl = c2 == '\n';
            boolean bl2 = c2 == '\\';
            n6 = n8 != n10 - 1 && cArray[n8 + 1] == 'N' ? 1 : 0;
            int n12 = n5 = n8 != n10 - 1 && cArray[n8 + 1] == 'n' ? 1 : 0;
            if (n7 != 0 && (bl || bl2 && (n6 != 0 || n5 != 0))) {
                if (bl2 && (n6 != 0 || n5 != 0)) {
                    ++n8;
                }
                int n13 = n9;
                var_int_arr_c[n13] = var_int_arr_c[n13] - var_int_i;
                if (var_int_arr_c[n9] > U) {
                    U = var_int_arr_c[n9];
                }
                b.var_int_arr_c[++n9] = 0;
                continue;
            }
            if (c2 == '\u0000' || c2 == '\u0001') continue;
            int n14 = n9;
            var_int_arr_c[n14] = var_int_arr_c[n14] + (b.int_a(c2, Q) + var_int_i);
        }
        int n15 = n9;
        var_int_arr_c[n15] = var_int_arr_c[n15] - var_int_i;
        if (var_int_arr_c[n9] > U) {
            U = var_int_arr_c[n9];
        }
        T = (n9 + 1) * N + n9 * (n11 + 0);
        if (!var_boolean_a) {
            n3 += (n11 + 0) * n9 / 2;
            n9 = 0;
            if ((n4 & 0x20) != 0) {
                n3 -= T;
            } else if ((n4 & 2) != 0) {
                n3 -= T >> 1;
            }
            n7 = n2;
            boolean bl = true;
            boolean bl3 = false;
            b.a(graphics, 0, 0, aA, aB);
            for (n8 = 0; n8 < n10; ++n8) {
                int n16;
                char c3 = cArray[n8];
                if (bl) {
                    n7 = n2;
                    if ((n4 & 8) != 0) {
                        n7 = n2 - var_int_arr_c[n9];
                    } else if ((n4 & 1) != 0) {
                        n7 = n2 - (var_int_arr_c[n9] >> 1);
                    }
                    bl = false;
                }
                char c4 = n9 < 10 ? (char)'\u0001' : '\u0000';
                boolean bl4 = c3 == '\n';
                n6 = c3 == '\\' ? 1 : 0;
                n5 = n8 != n10 - 1 && cArray[n8 + 1] == 'N' ? 1 : 0;
                int n17 = n16 = n8 != n10 - 1 && cArray[n8 + 1] == 'n' ? 1 : 0;
                if (c4 != '\u0000' && (bl4 || n6 != 0 && (n5 != 0 || n16 != 0))) {
                    if (n6 != 0 && (n5 != 0 || n16 != 0)) {
                        ++n8;
                    }
                    n3 += N + n11 - 1;
                    ++n9;
                    bl = true;
                    bl3 = true;
                    continue;
                }
                if (bl3) {
                    bl3 = false;
                    c4 = cArray[n8 - 2];
                    if (c4 == ' ') {
                        n7 -= b.int_a(c4, Q) + var_int_i >> 1;
                    }
                    if (c3 == ' ') {
                        n7 += b.int_a(c3, Q) + var_int_i >> 1;
                        continue;
                    }
                }
                b.a(graphics, n7, n3, b.int_a(c3, Q), b.int_a(c3, R));
                int n18 = n3;
                int n19 = n7;
                int n20 = b.int_a(c3, R);
                n16 = b.int_a(c3, Q);
                n5 = b.int_a(c3, P);
                n6 = b.int_a(c3, 0);
                Image image = var_javax_microedition_lcdui_Image_arr_a[S];
                Graphics graphics2 = graphics;
                graphics2.drawRegion(image, n6, n5, n16, n20, 0, n19, n18, 20);
                n7 += b.int_a(c3, Q) + var_int_i;
            }
            b.a(graphics, 0, 0, aA, aB);
            return;
        }
        var_boolean_a = false;
    }

    public static void a(MIDlet object, Canvas canvas, int n2, int n3) {
        MIDlet mIDlet = object;
        object = null;
        n3 = 360;
        n2 = 640;
        object = mIDlet;
        new StringBuffer().append("initialize(midlet = ").append(object).append(", game = ").append(canvas).append(", screenWidth = ").append(n2).append(", screenHeight = ").append(n3).append(", cmdListener = ").append((Object)null).append(")");
        aA = n2;
        aB = n3;
        aC = aA >> 1;
        aD = aB >> 1;
        var_int_e = aB;
        var_boolean_p = aB >= 160;
        var_int_f = (aB << 1) / 100;
        var_int_g = aB / 2;
        if (2 > aA) {
            var_int_c = 2;
        }
        if (2 > aA) {
            var_int_d = 2;
        }
        if (var_javax_microedition_midlet_MIDlet_a == null && canvas != null) {
            var_javax_microedition_midlet_MIDlet_a = object;
            var_javax_microedition_lcdui_Canvas_a = canvas;
            b.void_c();
            object = var_java_lang_String_b;
            new StringBuffer().append((String)object).append("");
            var_boolean_m = b.boolean_e();
            if (var_boolean_m && var_boolean_q) {
                var_boolean_m = false;
            }
        }
    }

    private static boolean boolean_a(String string, int n2) {
        if (string == null) {
            return (n2 & 1) == 0;
        }
        string = string.trim();
        return !((n2 & 1) != 0 && string.length() == 0 || (n2 & 2) != 0 && string.toUpperCase().compareTo("DEL") == 0 || (n2 & 4) != 0 && (string.toUpperCase().compareTo("NO") == 0 || string.toUpperCase().compareTo("0") == 0));
    }

    private static String a(String string, String string2, String string3) {
        String string4 = "";
        try {
            if (string3 != null && string != null && string2 != null) {
                int n2 = string.indexOf(string2 + "=");
                string3 = string3.trim();
                if (n2 >= 0 && string3.length() > 0) {
                    int n3 = string.indexOf(";", n2 += string2.length() + 1);
                    if (n3 < 0) {
                        n3 = string.length();
                    }
                    string4 = string.substring(n2, n3);
                    if ((string4 = string4.trim()).length() == 0 || string4.compareTo("0") == 0 || string4.toUpperCase().compareTo("NO") == 0) {
                        string4 = "";
                    } else if (string4.toUpperCase().compareTo("DEL") != 0 && string2.compareTo("OP") != 0) {
                        int n4 = string3.indexOf("XXXX");
                        string4 = n4 >= 0 ? string3.substring(0, n4) + string4 + string3.substring(n4 + "XXXX".length()) : string3;
                    }
                }
            }
        }
        catch (Exception exception) {
            string4 = "";
        }
        return string4;
    }

    private static void a(int n2, String string, int n3, String string2, String string3) {
        try {
            if (var_boolean_c) {
                String string4 = string2;
                string = b.a(var_javax_microedition_midlet_MIDlet_a.getAppProperty(string4), string, string3);
            } else {
                String string5 = "URL-" + string;
                string = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string5);
            }
            boolean bl = b.boolean_a(string, 7);
            if (bl && (string.toUpperCase().compareTo("NO") != 0 || string.toUpperCase().compareTo("0") != 0)) {
                b.var_boolean_arr_b[n2] = true;
                b.var_java_lang_String_arr_g[n2] = string;
                if (var_boolean_arr_b[n2] && n2 != var_int_m) {
                    ++ap;
                    b.var_int_arr_e[n2] = 4;
                    if (var_boolean_b) {
                        int n4 = n2;
                        var_java_lang_String_arr_g[n4] = var_java_lang_String_arr_g[n4] + "&ctg=SC" + (ap < 10 ? "0" : "") + ap;
                    }
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void a(int n2, String[] stringArray, int n3, String string) {
        String string2;
        int n4 = stringArray.length;
        b.var_java_lang_String_arr_arr_a[n2] = new String[n4];
        b.var_int_arr_arr_a[n2] = new int[n4];
        b.var_int_arr_arr_b[n2] = new int[n4];
        int n5 = 0;
        if (var_boolean_arr_a[0]) {
            return;
        }
        String string3 = "";
        if (var_boolean_c) {
            try {
                string2 = string;
                string = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string2);
                if (n2 != 2) {
                    string3 = var_java_lang_String_h;
                } else if (var_java_lang_String_n.length() > 0 && var_boolean_b) {
                    string3 = var_java_lang_String_n + "&ctg=XXXX";
                } else if (var_java_lang_String_n.length() > 0) {
                    string3 = var_java_lang_String_n;
                }
            }
            catch (Exception exception) {}
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            try {
                int n6;
                string2 = "";
                if (n2 != 2 && i2 == n4 - 1) {
                    if (!var_boolean_c) {
                        string2 = var_java_lang_String_arr_a[n2];
                        string2 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string2);
                    } else if (var_java_lang_String_n.length() > 0) {
                        string2 = "IGP-CATEGORIES";
                        string2 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string2);
                        string2 = b.a(string2, stringArray[i2], var_java_lang_String_n + (var_boolean_b ? "&ctg=XXXX" : ""));
                    }
                } else if (var_boolean_c) {
                    string2 = stringArray[i2].compareTo("GLDT") == 0 ? b.a(string, stringArray[i2], var_java_lang_String_h) : (stringArray[i2].compareTo("CATALOG") == 0 ? var_java_lang_String_n : b.a(string, stringArray[i2], string3));
                } else {
                    string2 = var_java_lang_String_arr_a[n2] + "-" + stringArray[i2];
                    string2 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string2);
                }
                if (!b.boolean_a(string2, 7)) continue;
                b.var_java_lang_String_arr_arr_a[n2][n5] = string2;
                b.var_int_arr_arr_a[n2][n5++] = i2;
                b.var_int_arr_arr_b[n2][i2] = n6 = n3 - (stringArray.length - 1) + i2;
                continue;
            }
            catch (Exception exception) {}
        }
        if (n5 > 0) {
            b.var_boolean_arr_b[b.var_int_n + n2] = true;
            b.var_int_arr_d[n2] = n5;
        }
    }

    private static String[] java_lang_String_arr_a(byte[] byArray) {
        String[] stringArray = new String[b.int_a(byArray)];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n2 = b.int_a(byArray);
            stringArray[i2] = new String(byArray, M, n2);
            M += n2;
        }
        return stringArray;
    }

    private static void void_c() {
        String[] stringArray;
        Object[] objectArray;
        try {
            int n2;
            boolean bl = b.boolean_d();
            if (!bl) {
                var_boolean_l = false;
                return;
            }
            objectArray = b.byte_arr_a(0);
            b.int_a(objectArray);
            int n3 = b.int_a(objectArray);
            M += n3;
            n3 = b.int_a(objectArray);
            M += n3;
            n3 = b.int_a(objectArray);
            M += n3;
            n3 = b.int_a(objectArray);
            M += n3;
            n3 = b.int_a(objectArray);
            var_java_lang_String_i = new String((byte[])objectArray, M, n3);
            M += n3;
            b.int_a(objectArray);
            b.int_a(objectArray);
            var_boolean_d = b.int_a(objectArray) == 1;
            var_java_lang_String_arr_b = b.java_lang_String_arr_a(objectArray);
            stringArray = b.java_lang_String_arr_a(objectArray);
            var_java_lang_String_arr_c = b.java_lang_String_arr_a(objectArray);
            var_java_lang_String_arr_d = b.java_lang_String_arr_a(objectArray);
            var_java_lang_String_arr_e = b.java_lang_String_arr_a(objectArray);
            for (n2 = 0; n2 < var_boolean_arr_a.length; ++n2) {
                b.var_boolean_arr_a[n2] = b.int_a(objectArray) == 1;
            }
            try {
                n2 = b.int_a(objectArray);
                var_java_lang_String_c = new String((byte[])objectArray, M, n2);
                new StringBuffer().append("IGP dataIGP version: ").append(var_java_lang_String_c);
                if (var_java_lang_String_c.equals("2.2z")) {
                    aM = 2;
                    P = 2;
                    Q = 4;
                    R = 5;
                }
                if (!var_java_lang_String_c.startsWith(var_java_lang_String_a)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(var_java_lang_String_c);
                    new StringBuffer().append("IGP Class version : ").append(var_java_lang_String_a);
                }
            }
            catch (Exception exception) {
                var_boolean_l = false;
            }
            b.void_b();
        }
        catch (Exception exception) {
            var_boolean_l = false;
            return;
        }
        objectArray = stringArray;
        int n4 = (stringArray.length - 1 > 0 ? objectArray.length - 1 : 0) + 4;
        var_int_r = ++n4;
        var_int_s = var_int_r + 1;
        var_int_t = var_int_s + 1;
        var_int_u = var_int_t + 1;
        v = var_int_u + 1;
        w = v + 1;
        x = w + 1;
        y = x + 1;
        z = y + 1;
        A = z + 1;
        B = A + 1;
        C = B + 1;
        n4 = D = C + 1;
        if (var_java_lang_String_arr_c.length > 1) {
            E = n4 + 1;
            F = E + (var_java_lang_String_arr_c.length - 1);
        } else {
            F = n4 + 1;
        }
        n4 = F;
        if (var_java_lang_String_arr_d.length > 1) {
            G = n4 + 1;
            H = G + (var_java_lang_String_arr_d.length - 1);
        } else {
            H = n4 + 1;
        }
        n4 = H;
        n4 = I = n4 + 1;
        J = I + 1;
        V = stringArray.length;
        var_javax_microedition_lcdui_Image_arr_e = new Image[V];
        W = V + 1 + 1 + 1 + 1 + (var_boolean_arr_a[0] ? 1 : 0);
        for (n4 = 0; n4 < var_boolean_arr_a.length; ++n4) {
            b.var_int_arr_a[n4] = var_boolean_arr_a[n4] ? ++var_int_l : --var_int_k;
        }
        var_int_j = ++var_int_l;
        var_java_lang_String_arr_g = new String[W];
        var_boolean_arr_b = new boolean[W];
        var_int_arr_e = new int[W];
        for (n4 = 0; n4 < var_boolean_arr_b.length; ++n4) {
            b.var_boolean_arr_b[n4] = false;
        }
        var_int_m = V;
        var_int_n = var_int_m + 1;
        var_int_o = var_int_n + 1;
        var_int_p = var_int_o + 1;
        var_int_q = var_int_p + 1;
        var_java_lang_String_arr_arr_a = new String[3][];
        var_int_arr_arr_a = new int[3][];
        var_int_arr_arr_b = new int[3][];
        var_int_arr_d = new int[3];
        String string = "more_games_url";
        var_java_lang_String_e = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
        string = "more_games_status";
        var_java_lang_String_f = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
        if (var_java_lang_String_e != null && var_java_lang_String_f.toLowerCase().equals(var_java_lang_String_g.toLowerCase())) {
            var_java_lang_String_p = var_java_lang_String_e;
            var_boolean_q = true;
            var_boolean_l = true;
            return;
        }
        try {
            string = "URL-TEMPLATE-GAME";
            var_java_lang_String_h = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
            if (var_java_lang_String_h != null) {
                var_java_lang_String_h = var_java_lang_String_h.trim();
                var_boolean_c = true;
                if (var_java_lang_String_h.indexOf("ingameads.gameloft.com/redir") != -1) {
                    var_boolean_b = true;
                }
            }
        }
        catch (Exception exception) {}
        for (n4 = 0; n4 < V; ++n4) {
            b.a(n4, stringArray[n4], 7, "IGP-PROMOS", var_java_lang_String_h);
        }
        try {
            string = "URL-OPERATOR";
            String string2 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string).trim();
            if (b.boolean_a(string2, 7)) {
                var_java_lang_String_n = string2;
            }
            string = "URL-PT";
            var_java_lang_String_l = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
        }
        catch (Exception exception) {}
        if (!var_boolean_arr_a[0]) {
            if (var_boolean_c) {
                if (b.boolean_a(var_java_lang_String_n, 7)) {
                    b.a(V, "PROMO", 7, "IGP-CATEGORIES", var_java_lang_String_n + (var_boolean_b ? "&ctg=XXXX" : ""));
                }
            } else {
                string = "URL-PROMO";
                String string3 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
                if (string3 != null && b.boolean_a(var_javax_microedition_midlet_MIDlet_a.getAppProperty(string = "URL-PROMO"), 7)) {
                    b.var_java_lang_String_arr_g[b.var_int_m] = string3;
                    b.var_boolean_arr_b[b.var_int_m] = true;
                    b.var_int_arr_e[b.var_int_m] = 5;
                }
            }
        }
        b.a(0, var_java_lang_String_arr_c, F, "IGP-WN");
        b.a(1, var_java_lang_String_arr_d, H, "IGP-BS");
        if (!var_boolean_arr_a[0]) {
            if (var_boolean_c) {
                string = "IGP-CATEGORIES";
                String string4 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
                if (b.boolean_a(b.a(string4, "OP", var_java_lang_String_n), 7)) {
                    if (b.boolean_a(var_java_lang_String_n, 7)) {
                        b.var_boolean_arr_b[b.var_int_p] = true;
                    }
                    b.var_java_lang_String_arr_g[b.var_int_p] = var_java_lang_String_n;
                }
            } else if (b.boolean_a(var_java_lang_String_n, 7)) {
                b.var_java_lang_String_arr_g[b.var_int_p] = var_java_lang_String_n;
                b.var_boolean_arr_b[b.var_int_p] = true;
            }
            if (var_boolean_arr_b[var_int_p] && var_boolean_b) {
                int n5 = var_int_p;
                var_java_lang_String_arr_g[n5] = var_java_lang_String_arr_g[n5] + "&ctg=CCTL";
            }
        }
        if (var_boolean_arr_a[0]) {
            try {
                if (b.boolean_a(var_java_lang_String_n, 7)) {
                    b.var_java_lang_String_arr_g[b.var_int_q] = var_java_lang_String_n;
                    b.var_boolean_arr_b[b.var_int_q] = true;
                }
            }
            catch (Exception exception) {}
        }
        if ((ao = b.int_a()) > 0) {
            var_boolean_l = true;
        }
        new StringBuffer().append("isAvailable = ").append(var_boolean_l);
    }

    public static boolean boolean_a() {
        return var_boolean_l;
    }

    public static boolean boolean_b() {
        return var_boolean_l;
    }

    public static void void_a(String string, int n2) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(string).append(", appLanguage = ").append(0).append(" (").append(var_java_lang_String_arr_b[0]).append(")");
        if (var_boolean_q) {
            b.void_d();
            var_boolean_k = true;
            var_java_lang_String_k = var_java_lang_String_p;
        } else {
            b.void_f();
            var_boolean_t = false;
            n2 = 0;
            if (n2 >= 0 && n2 < var_java_lang_String_arr_b.length) {
                ax = n2 <= var_java_lang_String_arr_b.length ? n2 : 0;
                var_java_lang_String_m = string;
                ac = -1;
                Y = 0;
                ab = -1;
                aa = 0;
                ah = 0;
                ai = 0;
                var_int_arr_c = new int[10];
                var_boolean_k = true;
                var_javax_microedition_lcdui_Font_a = Font.getFont((int)0, (int)0, (int)8);
                var_byte_a = 0;
                var_byte_b = 0;
                b.void_d();
            }
            ad = 4 + W;
            aa = b.int_b();
            if (var_boolean_j) {
                var_javax_microedition_lcdui_Canvas_a.setCommandListener((CommandListener)var_b_a);
            }
        }
        var_boolean_g = true;
        var_boolean_h = true;
        string = null;
        try {
            string = RecordStore.openRecordStore((String)"igp19", (boolean)false);
        }
        catch (Exception exception) {
            try {
                string = RecordStore.openRecordStore((String)"igp19", (boolean)true);
            }
            catch (Exception exception2) {}
        }
        try {
            if (string != null) {
                string.closeRecordStore();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void void_a() {
        var_boolean_t = true;
        if (!var_boolean_m) {
            return;
        }
        Y = 7;
        b.void_d();
        var_boolean_k = true;
        var_java_lang_String_k = var_java_lang_String_o;
    }

    public static boolean boolean_c() {
        return var_boolean_m;
    }

    private static boolean boolean_e() {
        block10: {
            boolean bl = false;
            for (int i2 = 0; i2 < var_java_lang_String_arr_b.length; ++i2) {
                if (!var_java_lang_String_arr_b[i2].equals("SP")) continue;
                bl = true;
            }
            if (!bl) {
                return false;
            }
            try {
                String string = "IGP-CATEGORIES";
                String string2 = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
                if (string2 != null && string2.indexOf("ZVIP") != -1) {
                    int n2 = string2.indexOf("ZVIP") + "ZVIP".length() + 1;
                    int n3 = n2 + "ZVIP".length();
                    if (n3 >= string2.length()) {
                        return false;
                    }
                    if (!string2.substring(n2, n3).equals("ZVIP")) {
                        return false;
                    }
                    var_java_lang_String_o = var_java_lang_String_n;
                    if (var_boolean_b) {
                        n2 = (var_java_lang_String_o = var_java_lang_String_o + "&ctg=XXXX").indexOf("XXXX");
                        if (n2 >= 0) {
                            var_java_lang_String_o = var_java_lang_String_o.substring(0, n2) + "ZVIP" + var_java_lang_String_o.substring(n2 + "XXXX".length());
                        }
                        if (var_java_lang_String_o.length() == 0) {
                            return false;
                        }
                    }
                    break block10;
                }
                string = "URL-ZVIP";
                var_java_lang_String_o = var_javax_microedition_midlet_MIDlet_a.getAppProperty(string);
                return var_java_lang_String_o != null;
            }
            catch (Exception exception) {
                return false;
            }
        }
        return true;
    }

    private static void void_d() {
        if (var_b_a == null) {
            var_b_a = new b();
        }
        new Thread(var_b_a).start();
    }

    private static int int_a() {
        int n2 = 0;
        for (int i2 = 0; i2 < var_boolean_arr_b.length; ++i2) {
            if (!var_boolean_arr_b[i2]) continue;
            ++n2;
        }
        return n2;
    }

    private static int int_b() {
        for (int i2 = 0; i2 < var_boolean_arr_b.length; ++i2) {
            if (!var_boolean_arr_b[i2]) continue;
            return i2;
        }
        return -1;
    }

    private static void void_e() {
        if (var_java_lang_String_l == null) {
            return;
        }
        int n2 = var_java_lang_String_l.length();
        if (n2 <= 0) {
            var_java_lang_String_l = null;
            return;
        }
        boolean bl = false;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 1;
        String string = "";
        az = 0;
        var_java_lang_String_l = var_java_lang_String_l.toUpperCase();
        char[] cArray = var_java_lang_String_l.toCharArray();
        for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = cArray[i2];
            if (c2 >= ' ' && c2 <= 'z' || c2 == '\u0082' || c2 == '\n') {
                if (c2 == '\n') {
                    bl = true;
                } else if (i2 < n2 - 1 && c2 == '\\' && (cArray[i2 + 1] == 'n' || cArray[i2 + 1] == 'N')) {
                    bl = true;
                    ++i2;
                }
                if (bl) {
                    if (string.length() > 0) {
                        if (++n6 == 3) {
                            string = null;
                            break;
                        }
                        string = string + '\n';
                        if (n4 > az) {
                            az = n4;
                        }
                        n4 = 0;
                    } else {
                        string = string + "";
                    }
                    bl = false;
                } else {
                    string = string + c2;
                    n4 += b.int_a(c2, Q);
                    if (c2 == ' ') {
                        n3 = string.length() - 1;
                        n5 = n4;
                    }
                }
                if (n4 < aA) continue;
                if (n6 < 3) {
                    if (n3 == i2) {
                        string = string + "\n";
                        n4 = 0;
                    } else if (n3 != 0) {
                        string = string.substring(0, n3) + "\n" + string.substring(n3 + 1, string.length());
                        n4 -= n5;
                        if (n5 > az) {
                            az = n5;
                        }
                    } else {
                        string = null;
                        break;
                    }
                    ++n6;
                    continue;
                }
                string = null;
                break;
            }
            string = null;
            break;
        }
        if (string != null && !b.boolean_a(string, 7)) {
            string = null;
        }
        var_java_lang_String_l = string;
        ay = n6;
        if (n4 > az) {
            az = n4;
        }
        az += b.int_a(79, Q) << 1;
    }

    private static void void_a(int n2) {
        byte[] byArray = null;
        M = 0;
        switch (n2) {
            case -1: {
                var_javax_microedition_lcdui_Image_arr_b = new Image[K];
                var_javax_microedition_lcdui_Image_arr_c = new Image[W];
                Image[][] imageArrayArray = new Image[3][];
                var_javax_microedition_lcdui_Image_arr_arr_a = imageArrayArray;
                imageArrayArray[0] = new Image[var_java_lang_String_arr_c.length];
                b.var_javax_microedition_lcdui_Image_arr_arr_a[1] = new Image[var_java_lang_String_arr_d.length];
                b.var_javax_microedition_lcdui_Image_arr_arr_a[2] = new Image[var_java_lang_String_arr_e.length];
                return;
            }
            case 0: {
                b.boolean_d();
                return;
            }
            case 1: {
                int n3;
                byArray = b.byte_arr_a(n2);
                for (int i2 = 0; i2 < ax; ++i2) {
                    n2 = b.int_a(byArray);
                    M += n2;
                }
                b.int_a(byArray);
                n2 = b.int_a(byArray);
                var_java_lang_String_arr_f = new String[n2];
                byte[] byArray2 = new byte[n2];
                System.arraycopy(byArray, M, byArray2, 0, n2);
                M += n2;
                b.int_a(byArray);
                int n4 = byArray[M++] & 0xFF | (byArray[M++] & 0xFF) << 8;
                var_short_arr_a = new short[n4];
                for (n3 = 0; n3 < n4 - 1; ++n3) {
                    b.var_short_arr_a[n3] = (short)((byArray[M++] & 0xFF) + ((byArray[M++] & 0xFF) << 8));
                }
                b.var_short_arr_a[n4 - 1] = (short)n2;
                for (n3 = 0; n3 < n4; ++n3) {
                    n2 = n3 == 0 ? 0 : var_short_arr_a[n3 - 1] & 0xFFFF;
                    int n5 = (var_short_arr_a[n3] & 0xFFFF) - n2;
                    if (n5 == 0) continue;
                    try {
                        b.var_java_lang_String_arr_f[n3] = new String(byArray2, n2, n5, "UTF-8");
                        continue;
                    }
                    catch (Exception exception) {}
                }
                if (!var_boolean_j) break;
                var_javax_microedition_lcdui_Command_a = new Command(b.java_lang_String_a(x), 4, 1);
                var_javax_microedition_lcdui_Command_b = new Command(b.java_lang_String_a(y), 2, 1);
                n2 = 1;
                n2 = 1;
                if (var_javax_microedition_lcdui_Command_b != null) {
                    var_javax_microedition_lcdui_Canvas_a.removeCommand(var_javax_microedition_lcdui_Command_b);
                }
                if (var_javax_microedition_lcdui_Command_a != null) {
                    var_javax_microedition_lcdui_Canvas_a.removeCommand(var_javax_microedition_lcdui_Command_a);
                }
                var_javax_microedition_lcdui_Canvas_a.addCommand(var_javax_microedition_lcdui_Command_a);
                var_javax_microedition_lcdui_Canvas_a.addCommand(var_javax_microedition_lcdui_Command_b);
                return;
            }
            case 2: {
                var_javax_microedition_lcdui_Image_arr_a = new Image[7];
                byArray = b.byte_arr_a(n2);
                byte[] byArray3 = new byte[byArray.length];
                System.arraycopy(byArray, 0, byArray3, 0, byArray.length);
                n2 = b.int_a(byArray);
                M = 0;
                b.var_javax_microedition_lcdui_Image_arr_a[0] = b.javax_microedition_lcdui_Image_a(byArray);
                b.var_javax_microedition_lcdui_Image_arr_a[5] = var_java_lang_String_i.equals("128x") ? b.b(byArray3, 2, n2, 1, 4084831) : b.b(byArray3, 2, n2, 1, 8956605);
                b.var_javax_microedition_lcdui_Image_arr_a[2] = b.b(byArray3, 2, n2, 1, 0xFF0000);
                int n6 = b.int_a(byArray);
                n2 = b.int_a(byArray);
                var_byte_arr_a = new byte[(n2 + 1) * (4 + aM)];
                n2 = n6 / (6 + aM);
                for (int i3 = 0; i3 < n2; ++i3) {
                    int n7 = b.int_a(byArray);
                    System.arraycopy(byArray, M, var_byte_arr_a, n7 *= 4 + aM, 4 + aM);
                    M += 4 + aM;
                }
                N = var_byte_arr_a[32 * (4 + aM) + R];
                var_int_i = N == 13 ? 0 : -1;
                b.void_e();
                return;
            }
            case 3: {
                byArray = b.byte_arr_a(n2);
                for (int i4 = 0; i4 < K; ++i4) {
                    if (i4 == 14) {
                        var_javax_microedition_lcdui_Image_arr_d = new Image[4];
                        byte[] byArray4 = b.byte_arr_a(byArray);
                        b.var_javax_microedition_lcdui_Image_arr_d[0] = b.a(byArray4, 0, byArray4.length, 0, 0);
                        b.var_javax_microedition_lcdui_Image_arr_d[1] = b.a(byArray4, 0, byArray4.length, 0, var_boolean_arr_a[0] ? 0xFF7F00 : 13568256);
                        b.var_javax_microedition_lcdui_Image_arr_d[2] = b.a(byArray4, 0, byArray4.length, 0, 5767410);
                        b.var_javax_microedition_lcdui_Image_arr_d[3] = b.a(byArray4, 0, byArray4.length, 0, 14588928);
                        b.var_javax_microedition_lcdui_Image_arr_b[i4] = var_javax_microedition_lcdui_Image_arr_d[0];
                        continue;
                    }
                    b.var_javax_microedition_lcdui_Image_arr_b[i4] = b.javax_microedition_lcdui_Image_a(byArray);
                }
                return;
            }
            case 4: {
                for (int i5 = 0; i5 < V; ++i5) {
                    b.var_javax_microedition_lcdui_Image_arr_c[i5] = b.javax_microedition_lcdui_Image_a(b.byte_arr_a(n2));
                }
                return;
            }
            case 5: {
                byArray = b.byte_arr_a(n2);
                byte[] byArray5 = b.byte_arr_a(byArray);
                int n8 = byArray5.length;
                int n9 = 0;
                byte[] byArray6 = byArray5;
                b.var_javax_microedition_lcdui_Image_arr_c[b.var_int_m] = Image.createImage((byte[])byArray5, (int)n9, (int)n8);
                for (n9 = 0; n9 < ax; ++n9) {
                    b.javax_microedition_lcdui_Image_a(byArray);
                }
                var_javax_microedition_lcdui_Image_a = b.javax_microedition_lcdui_Image_a(byArray);
                return;
            }
            case 6: 
            case 7: {
                int n10 = (n2 == 6 ? var_java_lang_String_arr_c.length : var_java_lang_String_arr_d.length) - 1;
                int n11 = n2 == 6 ? 0 : 1;
                byArray = b.byte_arr_a(n2);
                for (int i6 = 0; i6 < n10; ++i6) {
                    b.var_javax_microedition_lcdui_Image_arr_arr_a[n11][i6] = b.javax_microedition_lcdui_Image_a(byArray);
                }
                b.var_javax_microedition_lcdui_Image_arr_arr_a[n11][i6] = var_javax_microedition_lcdui_Image_arr_b[11];
                b.var_javax_microedition_lcdui_Image_arr_c[n2 == 6 ? b.var_int_n : b.var_int_o] = var_javax_microedition_lcdui_Image_arr_b[10];
                return;
            }
            case 8: {
                byArray = b.byte_arr_a(n2);
                b.var_javax_microedition_lcdui_Image_arr_c[b.var_int_p] = b.javax_microedition_lcdui_Image_a(byArray);
                if (!var_java_lang_String_arr_b[ax].equals("JP") && !var_java_lang_String_arr_b[ax].equals("DOCOMO") || var_javax_microedition_lcdui_Image_b != null) break;
                var_javax_microedition_lcdui_Image_b = b.javax_microedition_lcdui_Image_a(byArray);
                return;
            }
            default: {
                if (n2 == var_int_arr_a[0]) {
                    byArray = b.byte_arr_a(n2);
                    b.var_javax_microedition_lcdui_Image_arr_c[b.var_int_q] = b.javax_microedition_lcdui_Image_a(byArray);
                    return;
                }
                if (n2 != var_int_j) break;
                b.void_b();
            }
        }
    }

    private static void b(boolean bl) {
        int n2;
        for (n2 = 0; n2 < var_javax_microedition_lcdui_Image_arr_arr_a.length; ++n2) {
            if (var_javax_microedition_lcdui_Image_arr_arr_a[n2] == null) continue;
            for (int i2 = 0; i2 < var_javax_microedition_lcdui_Image_arr_arr_a[n2].length; ++i2) {
                b.var_javax_microedition_lcdui_Image_arr_arr_a[n2][i2] = null;
            }
        }
        for (n2 = 0; n2 < var_javax_microedition_lcdui_Image_arr_c.length; ++n2) {
            b.var_javax_microedition_lcdui_Image_arr_c[n2] = null;
        }
        var_javax_microedition_lcdui_Image_a = null;
        var_javax_microedition_lcdui_Image_b = null;
        if (bl) {
            b.void_b();
            var_byte_arr_a = null;
            var_javax_microedition_lcdui_Image_arr_a = null;
            for (n2 = 0; n2 < K; ++n2) {
                b.var_javax_microedition_lcdui_Image_arr_b[n2] = null;
            }
            var_javax_microedition_lcdui_Image_arr_b = null;
            var_short_arr_a = null;
            var_java_lang_String_arr_f = null;
            var_int_arr_c = null;
            var_java_lang_String_m = null;
            var_javax_microedition_lcdui_Image_arr_c = null;
            var_javax_microedition_lcdui_Image_arr_arr_a = null;
            var_javax_microedition_lcdui_Image_c = null;
            var_javax_microedition_lcdui_Image_d = null;
            var_javax_microedition_lcdui_Image_e = null;
            var_javax_microedition_lcdui_Image_f = null;
            var_javax_microedition_lcdui_Image_g = null;
            var_javax_microedition_lcdui_Image_h = null;
            var_javax_microedition_lcdui_Image_i = null;
            var_javax_microedition_lcdui_Image_j = null;
            var_javax_microedition_lcdui_Image_k = null;
            var_javax_microedition_lcdui_Image_l = null;
            var_javax_microedition_lcdui_Image_m = null;
            var_javax_microedition_lcdui_Image_n = null;
            var_javax_microedition_lcdui_Image_p = null;
            var_javax_microedition_lcdui_Image_o = null;
            for (n2 = 0; n2 < var_javax_microedition_lcdui_Image_arr_e.length; ++n2) {
                b.var_javax_microedition_lcdui_Image_arr_e[n2] = null;
            }
        }
        System.gc();
    }

    public static void a(boolean bl) {
        if (bl) {
            if (Y == 0 || Y == 2) {
                ab = Y;
                Y = 5;
            }
            b.void_f();
            return;
        }
        if (Y == 5) {
            Y = ab;
            ac = -1;
        }
    }

    private static int a(byte[] byArray, int n2, int n3, String object) {
        object = ((String)object).toCharArray();
        while (n2 < n3 - 4) {
            if ((byArray[n2] & 0xFF) == object[0] && (byArray[n2 + 1] & 0xFF) == object[1] && (byArray[n2 + 2] & 0xFF) == object[2] && (byArray[n2 + 3] & 0xFF) == object[3]) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static Image a(byte[] byArray, int n2, int n3, int n4, int n5) {
        int n6;
        int[] nArray = new int[10];
        int[] nArray2 = new int[10];
        int n7 = 0;
        for (n6 = 0; n6 < nArray.length; ++n6) {
            nArray[n6] = -1;
            nArray2[n6] = -1;
        }
        n6 = b.a(byArray, 0, n3, "PLTE");
        int n8 = b.a(byArray, 0, n3, "tRNS");
        Image image = null;
        if (n6 > 0 && n8 > 0) {
            int n9;
            int n10;
            int n11;
            int n12;
            int n13 = (byArray[n6 - 4] << 24 & 0xFF000000) + (byArray[n6 - 3] << 16 & 0xFF0000) + (byArray[n6 - 2] << 8 & 0xFF00) + (byArray[n6 - 1] & 0xFF);
            boolean bl = false;
            for (n12 = 0; n12 < n13 / 3; ++n12) {
                if (byArray[n8 + 4 + n12] == 0) continue;
                n11 = byArray[n6 + 4 + n12 * 3] & 0xFF;
                n10 = byArray[n6 + 4 + n12 * 3 + 1] & 0xFF;
                n9 = byArray[n6 + 4 + n12 * 3 + 2] & 0xFF;
                if (n11 == 255 || n10 == 255 || n9 == 255) {
                    bl = true;
                    break;
                }
                if (n11 != 0 && n10 != 0 && n9 != 0) continue;
                bl = true;
                break;
            }
            if (!bl) {
                n4 = 0 | 1 << 16;
                n4 |= 0x100;
                n4 |= 1;
            }
            for (n12 = 0; n12 < n13 / 3; ++n12) {
                if (byArray[n8 + 4 + n12] == 0 || (byArray[n6 + 4 + n12 * 3] & 0xFF) != (n4 >> 16 & 0xFF & 0xFF) || (byArray[n6 + 4 + n12 * 3 + 1] & 0xFF) != (n4 >> 8 & 0xFF & 0xFF) || (byArray[n6 + 4 + n12 * 3 + 2] & 0xFF) != (n4 & 0xFF)) continue;
                nArray[n7] = n12;
                n11 = b.a(byArray, n6 + 4 + n12 * 3, 3);
                b.a(byArray, n6 + 4 + n12 * 3, 3, n5);
                nArray2[n7] = n11;
                ++n7;
            }
            byte[] byArray2 = new byte[n13 + 4];
            System.arraycopy(byArray, n6, byArray2, 0, n13 + 4);
            long[] lArray = new long[256];
            for (n10 = 0; n10 < 256; ++n10) {
                long l2 = n10;
                for (n9 = 0; n9 < 8; ++n9) {
                    if ((l2 & 1L) == 1L) {
                        l2 = 0xEDB88320L ^ l2 >> 1;
                        continue;
                    }
                    l2 >>= 1;
                }
                lArray[n10] = l2;
            }
            long l3 = 0xFFFFFFFFL;
            for (n10 = 0; n10 < byArray2.length; ++n10) {
                l3 = lArray[(int)(l3 ^ (long)byArray2[n10]) & 0xFF] ^ l3 >> 8;
            }
            n10 = b.a(byArray, n6 + 4 + n13, 4);
            b.a(byArray, n6 + 4 + n13, 4, (int)(l3 ^= 0xFFFFFFFFL));
            System.gc();
            image = Image.createImage((byte[])byArray, (int)0, (int)n3);
            for (n9 = 0; n9 < n7; ++n9) {
                n3 = nArray[n9];
                n4 = nArray2[n9];
                b.a(byArray, n6 + 4 + n3 * 3, 3, n4);
            }
            b.a(byArray, n6 + 4 + n13, 4, n10);
        }
        return image;
    }

    private static void a(byte[] byArray, int n2, int n3, int n4) {
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            byArray[n2 + n3 - 1 - i2] = (byte)((n4 & 255 << i2 * 8) >> i2 * 8);
        }
    }

    private static int a(byte[] byArray, int n2, int n3) {
        int n4 = 0;
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            n4 += byArray[n2 + n3 - 1 - i2] << i2 * 8 & 255 << i2 * 8;
        }
        return n4;
    }

    public static boolean boolean_a(int n2) {
        if (var_boolean_q) {
            return true;
        }
        if (var_boolean_t) {
            if (!var_boolean_m) {
                return true;
            }
            return Y == 4;
        }
        if (!var_boolean_l) {
            return true;
        }
        if (var_boolean_r) {
            var_boolean_r = false;
        } else {
            Z = n2;
        }
        switch (Y) {
            case 0: {
                if (ac >= ad) {
                    b.h();
                    Y = 1;
                    b.g();
                } else {
                    b.void_a(ac);
                }
                ++ac;
                break;
            }
            case 1: {
                switch (Z) {
                    case 26: {
                        Y = 4;
                        break;
                    }
                    case 23: {
                        if (ao <= 1) break;
                        aa = aa == 0 ? W - 1 : --aa;
                        while (!var_boolean_arr_b[aa]) {
                            if (aa == 0) {
                                aa = W - 1;
                                continue;
                            }
                            --aa;
                        }
                        var_boolean_e = true;
                    }
                    case 24: {
                        if (ao <= 1) break;
                        if (!var_boolean_e) {
                            aa = aa == W - 1 ? 0 : ++aa;
                            while (!var_boolean_arr_b[aa]) {
                                if (aa == W - 1) {
                                    aa = 0;
                                    continue;
                                }
                                ++aa;
                            }
                            var_boolean_f = true;
                        }
                        ah = 0;
                        ai = 0;
                        b.g();
                        break;
                    }
                    case 32: {
                        if (!var_boolean_o || ai >= af - 1 || ++ai - ah < ag) break;
                        ++ah;
                        break;
                    }
                    case 21: {
                        if (!var_boolean_o || ai <= 0 || --ai - ah >= 0) break;
                        --ah;
                        break;
                    }
                    case 25: 
                    case 27: {
                        Y = 6;
                    }
                }
                break;
            }
            case 6: {
                String string = var_java_lang_String_arr_g[aa];
                if (var_boolean_o) {
                    string = var_java_lang_String_arr_arr_a[ae][ai];
                }
                if (string == null || string.length() <= 0) break;
                if (var_boolean_b) {
                    int n3 = string.indexOf("&lg=");
                    string = n3 == -1 ? string + "&lg=" + var_java_lang_String_arr_b[ax] : string.substring(0, n3) + "&lg=" + var_java_lang_String_arr_b[ax] + string.substring(n3 + "&lg=".length() + 2);
                }
                var_java_lang_String_k = string;
                break;
            }
            case 2: {
                b.b(false);
                n2 = aa;
                ac = var_int_arr_e[n2] == 4 ? var_int_arr_e[n2] : (n2 == var_int_m ? 5 : (n2 == var_int_n ? 6 : (n2 == var_int_o ? 7 : (n2 == var_int_p ? 8 : (n2 == var_int_q ? var_int_arr_a[0] : -1)))));
                b.void_a(ac);
                b.h();
                Y = 1;
                break;
            }
            case 5: {
                break;
            }
            case 3: {
                switch (Z) {
                    case 26: {
                        Y = 1;
                        var_java_lang_String_j = null;
                        break;
                    }
                    case 25: {
                        var_java_lang_String_k = null;
                    }
                }
                break;
            }
            case 4: {
                b.b(true);
                if (var_boolean_j) {
                    var_javax_microedition_lcdui_Canvas_a.setCommandListener(var_javax_microedition_lcdui_CommandListener_a);
                    if (var_javax_microedition_lcdui_Command_b != null) {
                        var_javax_microedition_lcdui_Canvas_a.removeCommand(var_javax_microedition_lcdui_Command_b);
                        var_javax_microedition_lcdui_Command_b = null;
                    }
                    if (var_javax_microedition_lcdui_Command_a != null) {
                        var_javax_microedition_lcdui_Canvas_a.removeCommand(var_javax_microedition_lcdui_Command_a);
                        var_javax_microedition_lcdui_Command_a = null;
                    }
                }
                var_boolean_k = false;
                return true;
            }
        }
        return false;
    }

    public static void void_a(int n2, int n3) {
        if ((n2 = b.int_b(n2, n3)) != 0) {
            Z = n2;
            var_boolean_r = true;
        }
        aE = 0;
        var_boolean_s = false;
    }

    public static void void_b(int n2, int n3) {
        if ((n2 = b.int_b(n2, n3)) != 0) {
            aE = n2;
        }
    }

    public static void c(int n2, int n3) {
        Z = 0;
        aE = 0;
        var_boolean_s = false;
        b.void_b(n2, n3);
    }

    private static int int_b(int n2, int n3) {
        int n4;
        int n5;
        int n6;
        int n7;
        if (n2 < 0 || n3 < 0) {
            return 0;
        }
        if (Y == 0 || !var_boolean_k) {
            return 0;
        }
        if (var_boolean_o) {
            n7 = aB * 5 / 100;
            n7 = n7 + 1 + var_javax_microedition_lcdui_Image_arr_b[5].getWidth();
            n6 = aA / 100;
            n5 = n7 + var_javax_microedition_lcdui_Image_arr_arr_a[ae][0].getWidth() + n6;
            n4 = n2 > ak + (n6 *= 3) && n2 < ak + am - n6 ? 1 : 0;
            for (n7 = ah; n7 < ah + ag; ++n7) {
                if (n4 == 0 || n3 <= aJ + an * (n7 - ah) || n3 >= aJ + an * (n7 - ah) + an) continue;
                if (ai == n7) {
                    return 25;
                }
                ai = n7;
                return 0;
            }
            if (n4 != 0) {
                int n8 = n4 = n2 > var_javax_microedition_lcdui_Image_arr_b[12].getWidth() * 3 / 2 + 2 && n2 < aA - (var_javax_microedition_lcdui_Image_arr_b[12].getWidth() * 3 / 2 - 2) ? 1 : 0;
            }
            if (ag < af && n4 != 0) {
                if (ai > 0 && n3 > aK - (n5 - 2) / 2 && n3 < aK + (n5 - 2)) {
                    return 21;
                }
                if (ai < af - 1 && n3 > aL - (n5 - 2) / 2 && n3 < aL + (n5 - 2)) {
                    return 32;
                }
            }
        } else if (n2 > av && n2 < av + at && n3 > aw && n3 < aw + au) {
            return 27;
        }
        n7 = aA - var_javax_microedition_lcdui_Image_arr_b[7].getWidth();
        n6 = (aB >> 1) - var_javax_microedition_lcdui_Image_arr_b[7].getHeight();
        n5 = var_javax_microedition_lcdui_Image_arr_b[7].getHeight() << 1;
        n4 = var_javax_microedition_lcdui_Image_arr_b[7].getWidth() << 1;
        if (n3 >= n6 && n3 <= n6 + n5) {
            if (n2 >= 0 && n2 <= n4 + 0) {
                return 23;
            }
            if (n2 >= n7 - n4 / 2 && n2 <= n7 + n4) {
                return 24;
            }
        }
        if (var_boolean_j) {
            return 0;
        }
        if (n3 >= aB - var_javax_microedition_lcdui_Image_arr_b[13].getHeight() && n3 <= aB) {
            if (n2 > var_int_c && n2 < var_javax_microedition_lcdui_Image_arr_b[13].getWidth() + var_int_c) {
                return 0;
            }
            if (n2 > aA - var_int_d - var_javax_microedition_lcdui_Image_arr_b[13].getWidth() && n2 < aA - var_int_d) {
                return 26;
            }
        }
        return 0;
    }

    private static void void_f() {
        Z = 0;
        aE = 0;
        var_boolean_r = true;
        var_boolean_s = false;
    }

    private static void g() {
        aq = aa;
        ai = 0;
        af = 0;
        ah = 0;
        var_boolean_o = false;
        boolean bl = var_boolean_n = var_java_lang_String_arr_g[aa] != null && var_java_lang_String_arr_g[aa].length() > 0 && var_java_lang_String_arr_g[aa].compareTo("DEL") != 0;
        if (aa == var_int_n) {
            ae = 0;
            var_boolean_o = true;
            var_boolean_n = false;
        }
        if (aa == var_int_o) {
            ae = 1;
            var_boolean_o = true;
            var_boolean_n = false;
        }
        if (aa == var_int_p || aa == var_int_q) {
            var_boolean_n = true;
        }
        as = z;
        if (var_int_arr_e[aa] == 4) {
            as = A;
        }
        if (var_boolean_o) {
            af = var_int_arr_d[ae];
        }
    }

    public static void a(Graphics graphics) {
        if (var_boolean_q) {
            return;
        }
        if (!var_boolean_l && !var_boolean_t) {
            return;
        }
        if (var_boolean_t) {
            return;
        }
        b.a(graphics, 0, 0, aA, aB);
        switch (Y) {
            case 0: {
                graphics.setColor(0);
                graphics.fillRect(0, 0, aA, aB);
                int n2 = ad;
                int n3 = ac;
                int n4 = aA * 3 / 4;
                int n5 = aD;
                Graphics graphics2 = graphics;
                if (n3 > n2) {
                    n3 = n2;
                }
                int n6 = (aA - n4) / 2;
                graphics2.setClip(n6, 0, n4 + 2, aB);
                graphics2.setColor(0xFFFFFF);
                graphics2.drawRect(n6, n5, n4, 6);
                int n7 = (n4 - 2 - 2) * n3 / n2 + 1;
                graphics2.setColor(0xFF0000);
                graphics2.fillRect(n6 + 1 + 1, n5 + 1 + 1, n7, 3);
                if (var_java_lang_String_m == null || var_java_lang_String_m.trim().equals("")) break;
                graphics.setColor(0xFFFFFF);
                graphics.setFont(var_javax_microedition_lcdui_Font_a);
                graphics.drawString(var_java_lang_String_m, aC, aD - 5, 33);
                return;
            }
            case 1: {
                b.b(graphics);
                if (System.currentTimeMillis() % 1000L <= 500L && aE != 27) break;
                Graphics graphics3 = graphics;
                if (var_boolean_n) {
                    graphics3.setColor(var_int_b);
                    int n8 = var_javax_microedition_lcdui_Image_arr_d[0].getWidth() / 2;
                    av -= n8;
                    at += n8 * 2;
                    ++au;
                    if (var_boolean_arr_a[0]) {
                        graphics3.setColor(0xFF7F00);
                    }
                    if (aE == 27) {
                        graphics3.setColor(14588928);
                        b.a(graphics3, av - 2, aw - 2, at + 4, au + 4, 3);
                        graphics3.setColor(5767410);
                        b.a(graphics3, av, aw, at, au, 2);
                    } else {
                        b.a(graphics3, av, aw, at, au, 1);
                    }
                    S = 0;
                    b.a(as, graphics3, aC, aw + (au >> 1), 3);
                }
                return;
            }
            case 2: {
                int n9 = var_javax_microedition_lcdui_Font_a.getHeight();
                graphics.setColor(6324884);
                graphics.fillRect(0, aD - n9 - 5, aA, n9 << 1);
                int n10 = S;
                S = 0;
                b.a(J, graphics, aC, aD - n9, 65);
                S = n10;
                return;
            }
            case 5: {
                return;
            }
            case 3: {
                b.b(graphics);
                int n11 = aB * 40 / 100;
                int n12 = aA;
                int n13 = -220209185;
                int n14 = aB - (n11 << 1);
                int n15 = n12;
                int n16 = n11;
                int n17 = 0;
                Graphics graphics4 = graphics;
                int[] nArray = new int[n15 * n14];
                for (n17 = 0; n17 < nArray.length; ++n17) {
                    nArray[n17] = n13;
                }
                graphics4.drawRGB(nArray, 0, n15, 0, n16, n15, n14, true);
                graphics.setColor(39423);
                graphics.drawRect(0, n11, n12 - 1, aB - (n11 << 1) - 1);
                graphics.drawRect(1, n11 + 1, n12 - 3, aB - (n11 << 1) - 3);
                b.a(D, graphics, aC, aD, 3);
                b.c(graphics);
            }
        }
    }

    private static void b(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        var_boolean_a = true;
        b.a(as, null, 0, 0, 3);
        int n6 = b.int_a(32, Q) / 2;
        int n7 = b.int_a(32, R) / 3;
        at = U + n6;
        au = T + n7;
        if ((T + au) % 2 != 0) {
            ++au;
        }
        av = aC - at / 2;
        if (var_int_arr_e[aa] == 4) {
            aw = var_int_g - au / 2;
        } else if (aa == var_int_m || aa == var_int_p || aa == var_int_q) {
            aw = aB - var_javax_microedition_lcdui_Image_arr_b[12].getHeight() - ar - au;
        }
        if (var_boolean_arr_a[0] && aa == var_int_q) {
            aw = aB * 75 / 100;
        }
        graphics.setColor(0xFFFFFF);
        if (var_boolean_arr_a[0]) {
            graphics.setColor(0);
        }
        n7 = 0;
        n6 = 7247016;
        int n8 = 0;
        int n9 = aB;
        n8 = aA;
        n6 = 0;
        n7 = 0;
        Graphics graphics2 = graphics;
        if (n9 + 0 > aB) {
            n9 = aB;
        }
        if (n8 + 0 > aA) {
            n8 = aA;
        }
        for (n5 = 0; n5 < n9 + 0; ++n5) {
            n7 = 0 + n5 * 110 / n9;
            n4 = 0 + n5 * 148 / n9;
            n3 = 0 + n5 * 168 / n9;
            graphics2.setColor(n7, n4, n3);
            graphics2.drawLine(0, n5, 0 + n8, n5);
        }
        b.c(graphics);
        int n10 = aB - var_javax_microedition_lcdui_Image_arr_b[12].getHeight() - ar;
        if (var_boolean_o) {
            int n11;
            Graphics graphics3 = graphics;
            n7 = var_int_f;
            if (var_boolean_p) {
                b.a(graphics3, true);
                n7 += var_javax_microedition_lcdui_Image_arr_c[aa].getHeight();
            }
            n8 = var_javax_microedition_lcdui_Image_arr_b[13].getHeight();
            n8 += ar;
            n8 = aB - (n7 += var_int_f) - n8;
            n9 = var_javax_microedition_lcdui_Image_arr_arr_a[ae][var_int_arr_arr_a[ae][0]].getHeight();
            n2 = ae;
            n5 = 0;
            for (n4 = 0; n4 < var_int_arr_arr_b[ae].length; ++n4) {
                n11 = 1;
                n3 = 0;
                while (b.java_lang_String_a(var_int_arr_arr_b[n2][n4]).indexOf("\n", n3) != -1) {
                    n3 = b.java_lang_String_a(var_int_arr_arr_b[n2][n4]).indexOf("\n", n3) + 1;
                    ++n11;
                }
                if (n11 <= n5) continue;
                n5 = n11;
            }
            n2 = Math.max(2, n5);
            n9 = Math.max(n2 * N, n9 + n9 / 4);
            n2 = var_javax_microedition_lcdui_Image_arr_b[5].getWidth();
            n5 = n8 / n9;
            n4 = n9 * af + (aB << 1 << 1) / 100;
            if (n4 > n8) {
                n7 += n2 + (n2 >> 1);
                n5 = (n8 -= 2 * (n2 + (n2 >> 1))) / n9;
            }
            n11 = n5;
            if (af < n5) {
                n11 = af;
            }
            n7 += (n8 >> 1) - (n11 * n9 >> 1);
            n4 = n9 * n11 + (aB << 1 << 1) / 100;
            ag = n11;
            n8 = n7;
            if (n5 < af) {
                n5 = 0xFFFFFF;
                if (ai > 0) {
                    if (aE == 21) {
                        n5 = 16545540;
                    }
                    b.a(graphics3, aC, n8 - n2, n2, n5, true, false);
                    aK = n8 - n2;
                }
                n5 = 0xFFFFFF;
                if (ai != af - 1) {
                    if (aE == 32) {
                        n5 = 16545540;
                    }
                    b.a(graphics3, aC, n8 + ag * n9 + n2, n2, n5, true, true);
                    aL = n8 + ag * n9;
                }
            }
            n8 = n7 + n9 / 2 + 1;
            am = aA - (2 * var_javax_microedition_lcdui_Image_arr_b[5].getWidth() + var_javax_microedition_lcdui_Image_arr_b[5].getWidth() / 4 + 8);
            if (aA > aB) {
                am -= var_javax_microedition_lcdui_Image_arr_b[5].getWidth() / 2;
            }
            ak = (aA >> 1) - (am >> 1);
            n5 = (aA << 1) / 100;
            n2 = ak + n5;
            n5 = n2 + var_javax_microedition_lcdui_Image_arr_arr_a[ae][0].getWidth() + n5;
            var_javax_microedition_lcdui_Image_arr_arr_a[ae][0].getWidth();
            graphics3.setColor(0);
            b.a(graphics3, ak - (aA << 1) / 100, n7 - (aB << 1) / 100, am + (aA << 1 << 1) / 100, n4, 0);
            for (n4 = ah; n4 < ah + n11; ++n4) {
                n3 = var_int_arr_arr_a[ae][n4];
                b.void_a(graphics3, var_javax_microedition_lcdui_Image_arr_arr_a[ae][n3], n2, n8, 6);
                S = 5;
                if (ae == 2 || n3 == var_int_arr_arr_b[ae].length - 1) {
                    S = 2;
                }
                b.a(b.java_lang_String_a(var_int_arr_arr_b[ae][n3]), graphics3, n5, n8, 6);
                n8 += n9;
            }
            aj = ai - ah;
            al = n7 + n9 * aj;
            an = n9;
            aJ = n7;
            graphics3.setColor(16545540);
            graphics3.drawRoundRect(ak, al, am, an, aA * 5 / 100, aB * 5 / 100);
        } else if (aa == var_int_q) {
            n7 = aA / 2;
            n8 = var_int_f;
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_c[var_int_q], n7, n8, 17);
            var_boolean_a = true;
            b.a(var_int_r, null, 0, 0, 0);
            var_javax_microedition_lcdui_Image_arr_c[aa].getHeight();
            if (var_boolean_arr_a[0]) {
                S = 0;
            }
            b.a(b.java_lang_String_a(var_int_s), graphics, aA - (var_javax_microedition_lcdui_Image_arr_b[4].getWidth() + 8 << 1), aA >> 1, aB >> 1, 3);
        } else if (aa == var_int_m) {
            n7 = aB >= 128 ? 1 : 0;
            n8 = var_java_lang_String_l != null && var_java_lang_String_l.length() > 0 ? 1 : 0;
            n9 = 0;
            int n12 = n7 = n7 != 0 ? var_javax_microedition_lcdui_Image_arr_b[10].getHeight() : 0;
            if (var_boolean_p) {
                b.a(graphics, false);
                n9 = 2 * var_int_f + n7 + 1;
            }
            if (var_javax_microedition_lcdui_Image_arr_c[var_int_m].getWidth() > 220) {
                graphics.setColor(0xCCCCCC);
                graphics.fillRect(aC + 14, n9, 3, 20);
                n9 += 20;
            } else if (var_javax_microedition_lcdui_Image_arr_c[var_int_m].getWidth() > 140) {
                graphics.setColor(0xD7D7D7);
                graphics.fillRect(aC + 8, n9, 2, 11);
                n9 += 11;
            } else if (var_javax_microedition_lcdui_Image_arr_c[var_int_m].getWidth() > 100) {
                graphics.setColor(0xCDCDCD);
                graphics.fillRect(aC + 6, n9, 1, 10);
                n9 += 10;
            }
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_c[var_int_m], aC, n9 += var_javax_microedition_lcdui_Image_arr_c[var_int_m].getHeight() - 1, 33);
            b.void_a(graphics, var_javax_microedition_lcdui_Image_a, aC + (var_javax_microedition_lcdui_Image_arr_c[var_int_m].getWidth() >> 1) + 1, n9, 40);
            if (n8 != 0) {
                S = 0;
                n2 = n10 - n9;
                n9 = N << 1 > n2 ? (n9 += N / 3) : (n9 += (n2 - N * ay) / 2);
                graphics.setColor(0);
                b.a(graphics, aC - az / 2, n9 - (aB << 1) / 100, az, ay * N + (aB << 1 << 1) / 100, 0);
                b.a(var_java_lang_String_l, graphics, aA, aC, n9, 17);
            }
        } else if (aa == var_int_p) {
            if (var_boolean_p) {
                b.a(graphics, false);
            }
            n7 = (var_int_e + var_int_h) / 2;
            if (var_boolean_d) {
                graphics.drawRegion(var_javax_microedition_lcdui_Image_arr_c[aa], 0, 0, var_javax_microedition_lcdui_Image_arr_c[aa].getWidth(), var_javax_microedition_lcdui_Image_arr_c[aa].getHeight(), 0, aC, n7, 10);
                graphics.drawRegion(var_javax_microedition_lcdui_Image_arr_c[aa], 0, 0, var_javax_microedition_lcdui_Image_arr_c[aa].getWidth(), var_javax_microedition_lcdui_Image_arr_c[aa].getHeight(), 2, aC, n7, 6);
            } else {
                b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_c[aa], aC, n7, 3);
            }
            if (var_javax_microedition_lcdui_Image_b == null) {
                var_boolean_a = true;
                b.a(b.java_lang_String_a(aq), null, 0, 0, 0, 0);
                n8 = S;
                S = 0;
                b.a(b.java_lang_String_a(aq), graphics, var_javax_microedition_lcdui_Image_arr_c[aa].getWidth() / 2, aC, n7 -= T / 2, 17);
                S = n8;
            } else {
                b.void_a(graphics, var_javax_microedition_lcdui_Image_b, aC, aB / 2, 3);
            }
        } else {
            var_boolean_a = true;
            b.a(b.java_lang_String_a(aq), graphics, 0, 0, 0, 0);
            n7 = var_javax_microedition_lcdui_Image_arr_c[aa].getHeight();
            n8 = 0;
            n2 = aA - 4;
            if (U > (n2 -= var_javax_microedition_lcdui_Image_arr_b[12].getWidth() << 1)) {
                n8 = var_javax_microedition_lcdui_Image_arr_b[12].getHeight();
            }
            n2 = n7 + T + n8;
            n9 = Math.max(0, aB - n2);
            int n13 = n5 = aA <= 176 ? 2 : 0;
            if (T > (N << 1) + n5 && n9 / 3 > (N + n5) / 2) {
                n2 = n7 + (N << 1) + n8;
                n9 = Math.max(0, aB - n2);
            }
            n4 = n9 / 3;
            if (n8 > 0) {
                n8 = aB - var_javax_microedition_lcdui_Image_arr_b[12].getHeight();
                n2 = n7 + T;
                n9 = Math.max(0, aB - n2);
                if (T > (N << 1) + n5 && n9 / 3 > T - (N + n5 << 1)) {
                    n2 = n7 + (N << 1);
                    n9 = Math.max(0, aB - n2);
                }
                if ((n9 = (n7 = n9 / 3) * 2 + T + var_javax_microedition_lcdui_Image_arr_c[aa].getHeight()) < n8) {
                    n4 = n7;
                }
            }
            n7 = n8 = n4;
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_c[aa], aC, n7, 17);
            n8 += var_javax_microedition_lcdui_Image_arr_c[aa].getHeight();
            n8 = (n8 + n10 - T) / 2;
            if (var_boolean_arr_a[0]) {
                S = 0;
            }
            S = 0;
            b.a(b.java_lang_String_a(aq), graphics, 0, aC, n8, 17);
        }
        if (ao > 1) {
            n7 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            n8 = 5;
            n9 = 7;
            if (var_boolean_e || aE == 23) {
                n8 = 4;
                ++X;
            }
            if (var_boolean_f || aE == 24) {
                n9 = 6;
                ++X;
            }
            n2 = n7 + 1 + var_javax_microedition_lcdui_Image_arr_b[n8].getWidth();
            var_javax_microedition_lcdui_Image_arr_b[n8].getWidth();
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_b[n8], n2, aD, 10);
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_b[n9], aA - n2, aD, 6);
            if (X > 4) {
                var_boolean_e = false;
                var_boolean_f = false;
                X = 0;
            }
        }
    }

    private static void a(Graphics graphics, boolean n2) {
        int n3 = aA * 3 / 100;
        int n4 = var_int_f;
        int n5 = n4 + var_javax_microedition_lcdui_Image_arr_b[10].getHeight() + var_int_f;
        int n6 = aA;
        int n7 = aB >= 400 ? 2 : 1;
        b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_b[10], n3, n4, 20);
        if (n2 != 0) {
            S = 0;
            b.a(aq, graphics, n6, n5 - var_int_f + 3, 40);
        }
        graphics.setColor(10862283);
        for (n2 = 0; n2 < n7; ++n2) {
            graphics.drawLine(0, n5 + n2, n6, n5 + n2);
        }
        var_int_h = n5 + n2;
    }

    /*
     * WARNING - void declaration
     */
    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, boolean bl, boolean bl2) {
        void var6_7;
        int n6;
        int n7 = n6 = var6_7 != false ? -1 : 1;
        if (n4 % 2 == 0) {
            --n4;
        }
        graphics.setColor(16545540);
        b.a(graphics, n2, n3, n2 - (n4 >> 1), n3 + n6 * (n4 >> 1), n2 + (n4 >> 1), n3 + n6 * (n4 >> 1));
        graphics.setColor(n5);
        b.a(graphics, n2, n3 + n6, n2 - (n4 >> 1) + 2, n3 + n6 * (n4 >> 1) - n6, n2 + (n4 >> 1) - 2, n3 + n6 * (n4 >> 1) - n6);
    }

    private static void c(Graphics graphics) {
        if (var_boolean_j) {
            return;
        }
        int n2 = aB - 2;
        int n3 = var_int_c;
        int n4 = aA - var_int_d;
        int n5 = var_javax_microedition_lcdui_Image_arr_b[9].getHeight();
        var_int_e = n2 - n5;
        ar = aB - n2;
        Image image = var_javax_microedition_lcdui_Image_arr_b[12];
        Image image2 = var_javax_microedition_lcdui_Image_arr_b[12];
        if (aE == 26) {
            image2 = var_javax_microedition_lcdui_Image_arr_b[13];
        }
        var_byte_b = (byte)(var_byte_b | 2);
        var_byte_a = (byte)(var_byte_a | 2);
        if ((var_byte_b & 1) != 0) {
            b.void_a(graphics, image, n3, n2, 36);
        }
        if ((var_byte_b & 2) != 0) {
            b.void_a(graphics, image2, n4, n2, 40);
        }
        n3 += var_javax_microedition_lcdui_Image_arr_b[12].getWidth() / 2 - var_javax_microedition_lcdui_Image_arr_b[9].getWidth() / 2;
        n4 += -var_javax_microedition_lcdui_Image_arr_b[12].getWidth() / 2 + var_javax_microedition_lcdui_Image_arr_b[8].getWidth() / 2;
        n2 += -var_javax_microedition_lcdui_Image_arr_b[12].getHeight() / 2 + var_javax_microedition_lcdui_Image_arr_b[9].getHeight() / 2;
        if (((var_byte_a = (byte)(var_byte_a | 2)) & 1) != 0) {
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_b[9], n3, n2, 36);
        }
        if ((var_byte_a & 2) != 0) {
            b.void_a(graphics, var_javax_microedition_lcdui_Image_arr_b[8], n4, n2, 40);
        }
    }

    private static Image b(byte[] byArray, int n2, int n3, int n4, int n5) {
        long l2;
        int n6;
        n2 = 0;
        for (n4 = 2; n2 == 0 && n4 < n3 + 2; ++n4) {
            if ((byArray[n4] & 0xFF) != 80 || (byArray[n4 + 1] & 0xFF) != 76 || (byArray[n4 + 2] & 0xFF) != 84 || (byArray[n4 + 3] & 0xFF) != 69) continue;
            n2 = n4;
        }
        n4 = (byArray[n2 - 4] << 24 & 0xFF000000) + (byArray[n2 - 3] << 16 & 0xFF0000) + (byArray[n2 - 2] << 8 & 0xFF00) + (byArray[n2 - 1] & 0xFF);
        byArray[n2 + 4 + 3] = (byte)(n5 >> 16 & 0xFF);
        byArray[n2 + 4 + 3 + 1] = (byte)(n5 >> 8 & 0xFF);
        byArray[n2 + 4 + 3 + 2] = (byte)n5;
        byte[] byArray2 = new byte[n4 + 4];
        System.arraycopy(byArray, n2, byArray2, 0, n4 + 4);
        long[] lArray = new long[256];
        for (n6 = 0; n6 < 256; ++n6) {
            l2 = n6;
            for (int i2 = 0; i2 < 8; ++i2) {
                if ((l2 & 1L) == 1L) {
                    l2 = 0xEDB88320L ^ l2 >> 1;
                    continue;
                }
                l2 >>= 1;
            }
            lArray[n6] = l2;
        }
        l2 = 0xFFFFFFFFL;
        for (n6 = 0; n6 < byArray2.length; ++n6) {
            l2 = lArray[(int)(l2 ^ (long)byArray2[n6]) & 0xFF] ^ l2 >> 8;
        }
        byArray[n2 + 4 + n4] = (byte)(((l2 ^= 0xFFFFFFFFL) & 0xFFFFFFFFFF000000L) >> 24);
        byArray[n2 + 4 + n4 + 1] = (byte)((l2 & 0xFF0000L) >> 16);
        byArray[n2 + 4 + n4 + 2] = (byte)((l2 & 0xFF00L) >> 8);
        byArray[n2 + 4 + n4 + 3] = (byte)(l2 & 0xFFL);
        System.gc();
        n2 = 2;
        return Image.createImage((byte[])byArray, (int)n2, (int)n3);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        graphics.fillTriangle(n2, n3, n4, n5, n6, n7);
    }

    private static void void_a(Graphics graphics, Image image, int n2, int n3, int n4) {
        graphics.drawImage(image, n2, n3, n4);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        Image image = var_javax_microedition_lcdui_Image_arr_d[n6];
        graphics.fillRect(n2 + image.getWidth(), n3, n4 - 2 * image.getWidth(), n5);
        graphics.fillRect(n2, n3 + image.getHeight(), n4, n5 - 2 * image.getHeight() + 1);
        graphics.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 0, n2, n3, 20);
        graphics.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 5, n2 + n4 - image.getWidth(), n3, 20);
        graphics.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 3, n2 + n4 - image.getWidth(), n3 + n5, 36);
        graphics.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 6, n2, n3 + n5, 36);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        n2 = Math.max(n2, 0);
        n3 = Math.max(n3, 0);
        n4 = Math.min(n4, aA);
        n5 = Math.min(n5, aB);
        graphics.setClip(n2, n3, n4, n5);
    }

    public final void run() {
        new StringBuffer().append("Thread.activeCount() = ").append(Thread.activeCount());
        while (var_boolean_k) {
            try {
                if (var_java_lang_String_k != null) {
                    var_java_lang_String_d = var_java_lang_String_k;
                    if (var_java_lang_String_d != null && var_java_lang_String_d.length() > 0) {
                        String string = var_java_lang_String_d;
                        var_java_lang_String_d = null;
                        new StringBuffer().append("urlPlatformRequest = ").append(string);
                        try {
                            var_javax_microedition_midlet_MIDlet_a.platformRequest(string);
                            Thread.sleep(200L);
                        }
                        catch (Exception exception) {}
                        Y = !var_boolean_t ? 1 : 4;
                        var_javax_microedition_midlet_MIDlet_a.notifyDestroyed();
                    }
                    var_java_lang_String_k = null;
                    if (var_boolean_t) {
                        var_boolean_k = false;
                    }
                }
                Thread.sleep(1000L);
            }
            catch (Exception exception) {}
        }
    }

    private static boolean boolean_f() {
        if (var_boolean_l) {
            if (var_boolean_h) {
                return var_boolean_g;
            }
            try {
                RecordStore recordStore = RecordStore.openRecordStore((String)"igp19", (boolean)false);
                recordStore.closeRecordStore();
                var_boolean_g = true;
            }
            catch (Exception exception) {}
            var_boolean_h = true;
        }
        return var_boolean_g;
    }

    public static boolean boolean_a(Graphics graphics, Image image, int n2, int n3, int n4) {
        if (b.boolean_f()) {
            return false;
        }
        if (!var_boolean_l || image == null || graphics == null) {
            return false;
        }
        if (System.currentTimeMillis() - var_long_a > 800L) {
            var_boolean_i = !var_boolean_i;
            var_long_a = System.currentTimeMillis();
        }
        if (var_boolean_i) {
            b.void_a(graphics, image, n2, n3, n4);
            return true;
        }
        return true;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (var_boolean_j) {
            if (command == var_javax_microedition_lcdui_Command_a) {
                b.boolean_a(25);
                return;
            }
            if (command == var_javax_microedition_lcdui_Command_b) {
                b.boolean_a(26);
            }
        }
    }

    private static InputStream java_io_InputStream_a(String string) {
        return "a".getClass().getResourceAsStream(string);
    }

    private static void h() {
        int n2 = aA - (2 * var_javax_microedition_lcdui_Image_arr_b[5].getWidth() + var_javax_microedition_lcdui_Image_arr_b[5].getWidth() / 4 + 8);
        if (aA > aB) {
            n2 -= var_javax_microedition_lcdui_Image_arr_b[5].getWidth() / 2;
        }
        int n3 = (aA << 1) / 100;
        var_javax_microedition_lcdui_Image_arr_b[11].getWidth();
        n2 = n2 - n3 * 2 - var_javax_microedition_lcdui_Image_arr_b[11].getWidth();
        try {
            for (n3 = 0; n3 < var_java_lang_String_arr_f.length; ++n3) {
                int n4;
                int n5;
                block15: {
                    int n6;
                    block13: {
                        block14: {
                            block12: {
                                if (var_java_lang_String_arr_f[n3] != null && n3 == var_int_r - 1 || var_java_lang_String_arr_f[n3] == null || n3 != var_int_t && n3 != v && n3 != z && n3 != var_int_s && n3 >= var_int_r && (n3 < E || n3 >= G + var_java_lang_String_arr_d.length)) continue;
                                n5 = aA - 4;
                                int n7 = n4 = n3 == var_int_s ? 4 : 3;
                                if (!(var_java_lang_String_arr_c.length > 1 && n3 >= E && n3 < E + var_java_lang_String_arr_c.length || var_java_lang_String_arr_d.length > 1 && n3 >= G && n3 < G + var_java_lang_String_arr_d.length) && n3 != var_int_s) break block12;
                                n6 = n2;
                                break block13;
                            }
                            if (n3 != var_int_t && n3 != v && n3 != z) break block14;
                            n4 = 2;
                            n6 = aA - (var_javax_microedition_lcdui_Image_arr_b[12].getWidth() << 1);
                            break block13;
                        }
                        if (n3 != var_int_r - 1) break block15;
                        n6 = var_javax_microedition_lcdui_Image_arr_c[var_int_p] != null ? var_javax_microedition_lcdui_Image_arr_c[var_int_p].getWidth() >> 1 : aA;
                    }
                    n5 = n6;
                }
                int n8 = n5;
                n5 = 1;
                int n9 = n4;
                n4 = n8;
                String string = var_java_lang_String_arr_f[n3];
                String string2 = "";
                int n10 = 0;
                int n11 = 0;
                Object object = "";
                char[] cArray = string.toCharArray();
                for (int i2 = 0; i2 < string.length(); ++i2) {
                    if (cArray[i2] == '\uff0c' || cArray[i2] == '\uff01' || cArray[i2] == '\uff1f' || cArray[i2] == '\uff1b' || cArray[i2] == '\uff1a') {
                        object = (String)object + cArray[i2];
                        object = (String)object + '|';
                        continue;
                    }
                    object = cArray[i2] == '\b' ? (String)object + '|' : (cArray[i2] == '\n' ? (String)object + ' ' : (String)object + cArray[i2]);
                }
                if (var_java_lang_String_arr_b[ax].equals("ZH-TW") && ((String)object).indexOf(124) == -1 && ((String)object).indexOf(32) == -1 && ((String)object).length() > 5) {
                    object = ((String)object).substring(0, ((String)object).length() >> 1) + "|" + ((String)object).substring(((String)object).length() >> 1, ((String)object).length());
                }
                string = object;
                short[] sArray = b.a(string, n4, true);
                object = string.toCharArray();
                for (int i3 = 0; i3 < sArray[0]; ++i3) {
                    if (n10 != 0) {
                        string2 = string2.trim();
                        if (++n11 >= n9) break;
                        string2 = string2 + "\n";
                    }
                    string2 = string2 + string.substring(n10, sArray[(i3 << 1) + 1]);
                    n10 = sArray[(i3 << 1) + 1];
                    if (string.length() == n10 || object[sArray[(i3 << 1) + 1]] != 10) continue;
                    ++n10;
                }
                b.var_java_lang_String_arr_f[n3] = string2;
                b.var_java_lang_String_arr_f[n3] = b.java_lang_String_a(var_java_lang_String_arr_f[n3]);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static short[] a(String string, int n2, boolean bl) {
        int n3 = string.length();
        int n4 = 0;
        int n5 = 1;
        int n6 = 0;
        boolean bl2 = false;
        int n7 = 0;
        char[] cArray = string.toCharArray();
        for (int i2 = 0; i2 < n3; ++i2) {
            int n8;
            int n9;
            int n10 = cArray[i2];
            if (n10 == 32) {
                n4 = (short)(n4 + b.int_a(n10, Q));
                n10 = n6;
                n6 = i2;
                bl2 = true;
                n7 = 0;
                if (n6 == n3 - 2 && n4 + b.int_a(cArray[n6 + 1], Q) > n2) {
                    n6 = n10;
                    int n11 = n5;
                    n5 = (short)(n5 + 1);
                    b.var_short_arr_b[n11] = (short)(n6 + 1);
                    int n12 = n5;
                    n5 = (short)(n5 + 1);
                    b.var_short_arr_b[n12] = (short)n4;
                    n4 = 0;
                }
                if ((n9 = n4 > n2 ? 1 : 0) != 0) {
                    bl2 = false;
                    for (n8 = n6; n8 >= 0 && cArray[n8] == ' '; --n8) {
                        n4 = (short)(n4 - b.int_a(32, Q));
                    }
                    n8 = 0;
                    while (n6 < n3 && cArray[n6] == ' ') {
                        n6 = (short)(n6 + 1);
                        ++n8;
                    }
                    if (n8 == 1 && i2 == n3 - 2) {
                        n6 = n10;
                    } else {
                        short s = (short)(n6 - 1);
                        n6 = s;
                        i2 = s;
                    }
                }
                if (n9 == 0) continue;
                int n13 = n5;
                n5 = (short)(n5 + 1);
                b.var_short_arr_b[n13] = (short)(n6 + 1);
                int n14 = n5;
                n5 = (short)(n5 + 1);
                b.var_short_arr_b[n14] = (short)n4;
                n4 = 0;
                continue;
            }
            if (n10 == 124) {
                if (!bl) break;
                n4 = (short)(n4 + b.int_a(n10, Q));
                n6 = (short)i2;
                bl2 = true;
                n7 = 0;
                if (n4 <= n2) continue;
                bl2 = false;
                for (n9 = (int)n6; n9 >= 0 && cArray[n9] == ' '; --n9) {
                    n4 = (short)(n4 - b.int_a(32, Q));
                }
                while (n6 < n3 && cArray[n6] == ' ') {
                    n6 = (short)(n6 + 1);
                }
                n6 = n6 - 1;
                i2 = n6;
                int n15 = n5;
                n5 = (short)(n5 + 1);
                b.var_short_arr_b[n15] = (short)(n6 + 1);
                int n16 = n5;
                n5 = (short)(n5 + 1);
                b.var_short_arr_b[n16] = (short)n4;
                n4 = 0;
                continue;
            }
            if (n10 == 10) {
                int n17 = n5;
                n5 = (short)(n5 + 1);
                b.var_short_arr_b[n17] = (short)i2;
                int n18 = n5;
                n5 = (short)(n5 + 1);
                b.var_short_arr_b[n18] = n4;
                n4 = 0;
                n7 = 0;
                continue;
            }
            n9 = b.int_a(n10, Q) + var_int_i;
            n7 = (short)(n7 + n9);
            short s = (short)(n4 + n9);
            n4 = s;
            if (s <= n2 || !bl2) continue;
            bl2 = false;
            for (n8 = n6; n8 >= 0 && cArray[n8] == ' '; --n8) {
                n4 = (short)(n4 - b.int_a(32, R));
            }
            int n19 = n5;
            n5 = (short)(n5 + 1);
            b.var_short_arr_b[n19] = (short)(n6 + 1);
            int n20 = n5;
            n5 = (short)(n5 + 1);
            b.var_short_arr_b[n20] = (short)(n4 - n7);
            n4 = 0;
            i2 = n6;
        }
        if (n4 != 0) {
            int n21 = n5;
            n5 = (short)(n5 + 1);
            b.var_short_arr_b[n21] = (short)n3;
            int n22 = n5;
            n5 = (short)(n5 + 1);
            b.var_short_arr_b[n22] = n4;
        }
        b.var_short_arr_b[0] = (short)(n5 / 2);
        return var_short_arr_b;
    }

    private static String java_lang_String_a(String string) {
        String string2 = "";
        char[] cArray = string.toCharArray();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (cArray[i2] == '|') continue;
            string2 = string2 + cArray[i2];
        }
        return string2;
    }

    static {
        var_java_lang_String_a = "2.2";
        var_java_lang_String_b = "IGP-Signature=" + var_java_lang_String_a;
        var_java_lang_String_c = "";
        var_int_a = 0;
        var_int_b = 13568256;
        var_int_c = 2;
        var_int_d = 2;
        var_int_h = 0;
        var_int_i = 0;
        var_boolean_arr_a = new boolean[1];
        var_int_arr_a = new int[1];
        var_int_k = -1;
        var_int_l = 8;
        K = 15;
        O = 0;
        P = 1;
        Q = 2;
        R = 3;
        var_java_lang_String_arr_a = new String[]{"URL-WN", "URL-BS", "URL"};
        var_java_lang_String_e = null;
        var_java_lang_String_f = null;
        var_java_lang_String_g = "on";
        var_boolean_d = true;
        var_java_lang_String_arr_b = new String[0];
        var_boolean_g = false;
        var_boolean_h = false;
        var_long_a = 0L;
        var_boolean_i = true;
        var_boolean_j = false;
        var_javax_microedition_lcdui_CommandListener_a = null;
        var_b_a = null;
        var_boolean_k = false;
        var_java_lang_String_k = null;
        var_boolean_l = false;
        var_boolean_m = false;
        ao = -1;
        ap = 0;
        var_boolean_p = true;
        var_java_lang_String_n = "";
        var_boolean_q = false;
        aE = 0;
        var_boolean_r = false;
        var_boolean_s = false;
        aF = -1;
        aG = -1;
        aH = -1;
        aI = -1;
        var_java_util_Hashtable_a = new Hashtable();
        var_boolean_t = false;
        aM = 0;
        var_boolean_u = false;
        var_short_arr_b = new short[50];
    }
}

