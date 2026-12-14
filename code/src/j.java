/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class j {
    private static byte[] var_byte_arr_a;
    private static byte[] var_byte_arr_b;
    private static byte[] var_byte_arr_d;
    private static byte[] var_byte_arr_e;
    private static byte[] var_byte_arr_f;
    private static byte[] var_byte_arr_g;
    private static byte[] var_byte_arr_h;
    private static byte[] var_byte_arr_i;
    private static int[] var_int_arr_a;
    public static boolean var_boolean_a;
    private static boolean var_boolean_c;
    private static int var_int_a;
    private static int var_int_g;
    private int var_int_h = -1;
    static short[][] var_short_arr_arr_a;
    private static int[] var_int_arr_d;
    private static int[] var_int_arr_e;
    static j[][] var_j_arr_arr_b;
    private int var_int_i = -1;
    private int var_int_j = -1;
    private static final boolean var_boolean_d;
    private static int[] var_int_arr_f;
    private boolean var_boolean_e = false;
    private static int var_int_k;
    public static int var_int_b;
    private static int var_int_l;
    private boolean var_boolean_f = false;
    private int var_int_m;
    private int var_int_n;
    private int var_int_o;
    private int var_int_p = 0;
    private int var_int_q;
    private boolean var_boolean_g = false;
    private boolean var_boolean_h = false;
    private byte[] var_byte_arr_j = null;
    private short[][] var_short_arr_arr_b;
    private short var_short_a;
    private int var_int_r = -1;
    private int[] var_int_arr_g = new int[4];
    private static short[] var_short_arr_a;
    private static int var_int_s;
    private static int var_int_t;
    private static int var_int_u;
    private boolean var_boolean_i = false;
    private static int var_int_v;
    private static int var_int_w;
    private static int var_int_x;
    static int[] var_int_arr_b;
    private static short[] var_short_arr_b;
    private static byte[] var_byte_arr_k;
    private static int[] var_int_arr_h;
    public int var_int_c;
    private byte[] var_byte_arr_l;
    private byte[] var_byte_arr_m;
    private short[] var_short_arr_c;
    private short[] var_short_arr_d;
    private short[] var_short_arr_e;
    private short[] var_short_arr_f;
    private short[] var_short_arr_g;
    private short[] var_short_arr_h;
    private byte[] var_byte_arr_n;
    private short[] var_short_arr_i;
    private short[] var_short_arr_j;
    private byte[] var_byte_arr_o;
    private short[] var_short_arr_k;
    private byte[] var_byte_arr_p;
    private short[] var_short_arr_l;
    private short[] var_short_arr_m;
    private byte[] var_byte_arr_q;
    private short[] var_short_arr_n;
    private byte[] var_byte_arr_r;
    private short[] var_short_arr_o;
    private short[] var_short_arr_p;
    private byte[] var_byte_arr_s;
    private byte[] var_byte_arr_t;
    private short[] var_short_arr_q;
    private byte[] var_byte_arr_u;
    private short[] var_short_arr_r;
    private byte[] var_byte_arr_v;
    private short[] var_short_arr_s;
    private short[] var_short_arr_t;
    private byte[] var_byte_arr_w;
    private short[][] var_short_arr_arr_c;
    private int var_int_y;
    private byte[] var_byte_arr_x;
    private int[] var_int_arr_i;
    private byte[][] var_byte_arr_arr_a;
    private int var_int_z;
    private short[][] var_short_arr_arr_d;
    int[][] var_int_arr_arr_a;
    private byte[] var_byte_arr_y;
    public int var_int_d;
    private int A;
    private int B;
    private boolean var_boolean_j;
    private boolean var_boolean_k;
    private int C;
    private short var_short_b;
    private int D;
    private int E;
    static int var_int_e;
    static int var_int_f;
    private static int F;
    private int[][][] var_int_arr_arr_arr_a;
    private Image[][] var_javax_microedition_lcdui_Image_arr_arr_a;
    private static boolean var_boolean_l;
    static final int[] var_int_arr_c;
    private static int[] var_int_arr_j;
    private static int[] var_int_arr_k;
    private static int[] var_int_arr_l;
    private byte[] var_byte_arr_z;
    byte[] var_byte_arr_c;
    private int[] var_int_arr_m;
    private byte var_byte_a;
    private byte[][] var_byte_arr_arr_b;
    private int[] var_int_arr_n;
    private static int G;
    private static int H;
    private static int I;
    private static int J;
    private static int[] var_int_arr_o;
    private static boolean var_boolean_m;
    static boolean var_boolean_b;
    static char var_char_a;
    private int K = -1;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(byte[] byArray, int n2) {
        j j2 = j3;
        j j3 = null;
        boolean bl = true;
        int n3 = 0xFFFFFF;
        n2 = 0;
        j j4 = j2;
        if (byArray == null) {
            return;
        }
        try {
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            int n10;
            int n11;
            ++n2;
            int n12 = ++n2;
            int n13 = ++n2;
            int n14 = ++n2;
            int n15 = ++n2;
            j4.var_int_z = (byArray[n12] & 0xFF) + ((byArray[n13] & 0xFF) << 8) + ((byArray[n14] & 0xFF) << 16) + ((byArray[n15] & 0xFF) << 24);
            byte[] byArray2 = byArray;
            int n16 = ++n2;
            j j5 = j4;
            j4.var_int_c = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
            if (j5.var_int_c > 0) {
                int n17;
                if ((j5.var_int_z & 0x20) != 0) {
                    j5.var_short_arr_c = new short[j5.var_int_c];
                    j5.var_short_arr_d = new short[j5.var_int_c];
                } else if ((j5.var_int_z & 2) != 0) {
                    j5.var_byte_arr_l = new byte[j5.var_int_c];
                    j5.var_byte_arr_m = new byte[j5.var_int_c];
                }
                j5.var_short_arr_e = new short[j5.var_int_c];
                j5.var_short_arr_f = new short[j5.var_int_c];
                n11 = 0;
                n10 = 0;
                short[][] sArrayArray = null;
                if ((j5.var_int_z & 4) != 0) {
                    j5.var_byte_arr_c = new byte[j5.var_int_c];
                }
                n9 = 0;
                n8 = 0;
                n7 = 0;
                for (n6 = 0; n6 < j5.var_int_c; ++n6) {
                    n5 = 0;
                    n4 = 0;
                    boolean bl2 = false;
                    if ((byArray2[n16] & 0xFF) == 0) {
                        ++n16;
                        n9 = 0;
                        n8 = 1;
                        n7 = 1;
                        if ((j5.var_int_z & 4) != 0) {
                            j5.var_byte_arr_c[n6] = byArray2[n16++];
                        }
                    } else if ((byArray2[n16] & 0xFF) == 255) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 1;
                        n9 = 1;
                        n8 = 0;
                        n7 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 254) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 2;
                        n9 = 1;
                        n8 = 0;
                        n7 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 253) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 5;
                        n9 = 0;
                        n8 = 0;
                        n7 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 252) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 3;
                        n9 = 1;
                        n8 = 0;
                        n7 = 1;
                        n5 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 251) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 4;
                        n9 = 1;
                        n8 = 0;
                        n7 = 1;
                        n5 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 250) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 6;
                        n9 = 1;
                        n8 = 0;
                        n7 = 0;
                        n4 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 249) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 7;
                        n9 = 1;
                        n8 = 0;
                        n7 = 0;
                        n4 = 1;
                    } else if ((byArray2[n16] & 0xFF) == 248) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 8;
                        n9 = 1;
                        n8 = 0;
                        n7 = 1;
                        n4 = 0;
                    } else if ((byArray2[n16] & 0xFF) == 247) {
                        ++n16;
                        j5.void_g(j5.var_int_c);
                        j5.var_byte_arr_z[n6] = 9;
                        n9 = 1;
                        bl2 = true;
                        n8 = 0;
                        n7 = 1;
                        n4 = 0;
                    }
                    if (n9 != 0) {
                        j5.var_int_arr_m[n6] = (byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8) + ((byArray2[n16++] & 0xFF) << 16) + ((byArray2[n16++] & 0xFF) << 24);
                    }
                    if (bl2) {
                        if (sArrayArray == null) {
                            sArrayArray = new short[j5.var_int_c][];
                        }
                        short[] sArray = new short[3];
                        n17 = (byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8) + ((byArray2[n16++] & 0xFF) << 16) + ((byArray2[n16++] & 0xFF) << 24);
                        sArray[0] = (short)n17;
                        sArray[1] = (short)(n17 >> 16);
                        sArray[2] = byArray2[n16++];
                        sArrayArray[n6] = sArray;
                        ++n11;
                        n10 += 3;
                    }
                    if (n8 != 0) {
                        if ((j5.var_int_z & 0x20) != 0) {
                            j5.var_short_arr_c[n6] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                            j5.var_short_arr_d[n6] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        } else if ((j5.var_int_z & 2) != 0) {
                            j5.var_byte_arr_l[n6] = byArray2[n16++];
                            j5.var_byte_arr_m[n6] = byArray2[n16++];
                        }
                    }
                    if (n7 != 0) {
                        if ((j5.var_int_z & 0x10) == 0) {
                            j5.var_short_arr_e[n6] = (short)(byArray2[n16++] & 0xFF);
                            j5.var_short_arr_f[n6] = (short)(byArray2[n16++] & 0xFF);
                        } else {
                            j5.var_short_arr_e[n6] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                            j5.var_short_arr_f[n6] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        }
                    }
                    if (n5 != 0) {
                        if (sArrayArray == null) {
                            sArrayArray = new short[j5.var_int_c][];
                        }
                        short[] sArray = new short[2];
                        short[] sArray2 = sArray;
                        sArray[0] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        sArray2[1] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        sArrayArray[n6] = sArray2;
                        ++n11;
                        n10 += 2;
                    }
                    if (n4 == 0) continue;
                    if (sArrayArray == null) {
                        sArrayArray = new short[j5.var_int_c][];
                    }
                    short[] sArray = new short[4];
                    short[] sArray3 = sArray;
                    sArray[0] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    sArray3[1] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    sArray3[2] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    sArray3[3] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    sArrayArray[n6] = sArray3;
                    ++n11;
                    n10 += 4;
                }
                if (n11 > 0) {
                    j5.var_short_arr_g = new short[n10];
                    j5.var_short_arr_h = new short[n11 << 1];
                    n6 = 0;
                    short s = 0;
                    for (int n18 = 0; n18 < j5.var_int_c; n18 = (int)((short)(n18 + 1))) {
                        n17 = j5.var_byte_arr_z[n18] == 3 || j5.var_byte_arr_z[n18] == 4 ? 2 : (j5.var_byte_arr_z[n18] == 6 || j5.var_byte_arr_z[n18] == 7 ? 4 : (j5.var_byte_arr_z[n18] == 9 ? 3 : -1));
                        if (n17 <= 0) continue;
                        j5.var_short_arr_h[n6 << 1] = n18;
                        j5.var_short_arr_h[(n6 << 1) + 1] = s;
                        for (n11 = 0; n11 < n17; ++n11) {
                            j5.var_short_arr_g[s] = sArrayArray[n18][n11];
                            s = (short)(s + 1);
                        }
                        sArrayArray[n18] = null;
                        ++n6;
                    }
                }
            }
            int n19 = n16;
            byArray2 = byArray;
            n16 = n19;
            j j6 = j4;
            if ((n11 = (int)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8))) > 0) {
                if ((j6.var_int_z & 0x100000) != 0) {
                    j6.var_short_arr_n = new short[n11];
                } else {
                    j6.var_byte_arr_q = new byte[n11];
                }
                j6.var_short_arr_o = new short[n11];
                j6.var_short_arr_p = new short[n11];
                j6.var_byte_arr_r = new byte[n11];
                if ((j6.var_int_z & 0x4000) != 0) {
                    j6.var_byte_arr_s = new byte[n11];
                }
                for (n10 = 0; n10 < n11; ++n10) {
                    if ((j6.var_int_z & 0x100000) != 0) {
                        j6.var_short_arr_n[n10] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    } else {
                        j6.var_byte_arr_q[n10] = byArray2[n16++];
                    }
                    if ((j6.var_int_z & 0x400) == 0) {
                        j6.var_short_arr_o[n10] = byArray2[n16++];
                        j6.var_short_arr_p[n10] = byArray2[n16++];
                    } else {
                        j6.var_short_arr_o[n10] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        j6.var_short_arr_p[n10] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    }
                    if ((j6.var_int_z & 0x4000) != 0) {
                        j6.var_byte_arr_s[n10] = byArray2[n16++];
                    }
                    j6.var_byte_arr_r[n10] = byArray2[n16++];
                }
            }
            int n20 = n16;
            byArray2 = byArray;
            n16 = n20;
            j j7 = j4;
            if ((j7.var_int_z & 0x8000) != 0) {
                n11 = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                if ((j7.var_int_z & 0x400) == 0) {
                    j7.var_byte_arr_p = new byte[n11 << 2];
                    System.arraycopy(byArray2, n16, j7.var_byte_arr_p, 0, n11 << 2);
                    n16 += n11 << 2;
                } else {
                    j7.var_short_arr_l = new short[n11 << 2];
                    n16 = j.a(byArray2, n16, j7.var_short_arr_l, 0, n11 << 2, false);
                }
            }
            if ((n11 = (int)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8))) > 0) {
                if ((j7.var_int_z & 0x800) != 0) {
                    j7.var_short_arr_i = new short[n11];
                } else {
                    j7.var_byte_arr_n = new byte[n11];
                }
                j7.var_short_arr_j = new short[n11];
                if ((j7.var_int_z & 0x8000) != 0) {
                    j7.var_short_arr_m = new short[n11 + 1];
                }
                short s = 0;
                for (n9 = 0; n9 < n11; ++n9) {
                    if ((j7.var_int_z & 0x800) != 0) {
                        j7.var_short_arr_i[n9] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    } else {
                        j7.var_byte_arr_n[n9] = byArray2[n16++];
                    }
                    j7.var_short_arr_j[n9] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    if ((j7.var_int_z & 0x8000) == 0 || (j7.var_int_z & 0x8000) == 0) continue;
                    j7.var_short_arr_m[n9] = s;
                    s = (short)(s + byArray2[n16++]);
                }
                if ((j7.var_int_z & 0x8000) != 0) {
                    j7.var_short_arr_m[j7.var_short_arr_m.length - 1] = s;
                }
                if ((j7.var_int_z & 0x1000) == 0) {
                    n9 = n11 << 2;
                    if ((j7.var_int_z & 0x400) == 0) {
                        j7.var_byte_arr_o = new byte[n9];
                        for (n8 = 0; n8 < n9; ++n8) {
                            j7.var_byte_arr_o[n8] = byArray2[n16++];
                        }
                    } else {
                        j7.var_short_arr_k = new short[n9];
                        for (n8 = 0; n8 < n9; ++n8) {
                            j7.var_short_arr_k[n8] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        }
                    }
                }
            }
            int n21 = n16;
            byArray2 = byArray;
            n16 = n21;
            j j8 = j4;
            if ((n11 = (int)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8))) > 0) {
                if ((j8.var_int_z & 0x200000) != 0) {
                    j8.var_short_arr_r = new short[n11];
                } else {
                    j8.var_byte_arr_u = new byte[n11];
                }
                j8.var_byte_arr_v = new byte[n11];
                j8.var_short_arr_s = new short[n11];
                j8.var_short_arr_t = new short[n11];
                j8.var_byte_arr_w = new byte[n11];
                for (n10 = 0; n10 < n11; ++n10) {
                    if ((j8.var_int_z & 0x200000) != 0) {
                        j8.var_short_arr_r[n10] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    } else {
                        j8.var_byte_arr_u[n10] = byArray2[n16++];
                    }
                    j8.var_byte_arr_v[n10] = byArray2[n16++];
                    if ((j8.var_int_z & 0x40000) == 0) {
                        j8.var_short_arr_s[n10] = byArray2[n16++];
                        j8.var_short_arr_t[n10] = byArray2[n16++];
                    } else {
                        j8.var_short_arr_s[n10] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        j8.var_short_arr_t[n10] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    }
                    j8.var_byte_arr_w[n10] = byArray2[n16++];
                }
            }
            int n22 = n16;
            byArray2 = byArray;
            n16 = n22;
            j j9 = j4;
            short s = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
            n11 = s;
            if (s > 0) {
                j9.var_byte_arr_t = new byte[n11];
                j9.var_short_arr_q = new short[n11];
                for (int i2 = 0; i2 < n11; ++i2) {
                    j9.var_byte_arr_t[i2] = byArray2[n16++];
                    j9.var_short_arr_q[i2] = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                }
            }
            int n23 = n16;
            if (j4.var_int_c <= 0) {
                return;
            }
            if ((j4.var_int_z & 0x1000000) != 0) {
                n10 = 1;
                n11 = n3;
                byArray2 = byArray;
                n16 = n23;
                j j10 = j4;
                if ((j10.var_int_z & 0x1000000) != 0 && n16 < byArray2.length) {
                    short s2 = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    j10.var_int_d = byArray2[n16++] & 0xFF;
                    j10.A = byArray2[n16++] & 0xFF;
                    if (j10.A == 0) {
                        j10.A = 256;
                    }
                    if (j10.var_int_arr_arr_a == null) {
                        j10.var_int_arr_arr_a = new int[16][];
                    }
                    for (n9 = 0; n9 < j10.var_int_d; ++n9) {
                        j10.var_int_arr_arr_a[n9] = new int[j10.A];
                        if (s2 != -30584) continue;
                        for (n8 = 0; n8 < j10.A; ++n8) {
                            if (((n7 = (byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8) + ((byArray2[n16++] & 0xFF) << 16) + ((byArray2[n16++] & 0xFF) << 24)) & 0xFF000000) != -16777216) {
                                j10.var_boolean_j = true;
                                if ((n7 & 0xFF000000) != 0) {
                                    j10.var_boolean_k = true;
                                }
                            }
                            j10.var_int_arr_arr_a[n9][n8] = n7;
                        }
                    }
                    j10.var_short_b = (short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                    if (j10.var_short_b == -23978) {
                        j10.var_boolean_j = true;
                        j10.var_boolean_k = true;
                    }
                    if (j10.var_short_b == 25840 || j10.var_short_b == -22976) {
                        n9 = j10.A - 1;
                        j10.D = 1;
                        j10.E = 0;
                        while (n9 != 0) {
                            n9 >>= 1;
                            j10.D <<= 1;
                            ++j10.E;
                        }
                        --j10.D;
                    }
                    if (j10.var_int_c > 0) {
                        j10.var_int_arr_i = new int[j10.var_int_c];
                        n9 = 0;
                        n8 = n16;
                        for (n7 = 0; n7 < j10.var_int_c; ++n7) {
                            n5 = (j10.var_int_z & 0x80) != 0 ? (byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8) + ((byArray2[n16++] & 0xFF) << 16) + ((byArray2[n16++] & 0xFF) << 24) : (int)((short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8)));
                            j10.var_int_arr_i[n7] = n9;
                            n9 += n5;
                            n16 += n5;
                        }
                        n16 = n8;
                        j10.var_byte_arr_x = new byte[n9];
                        n9 = 0;
                        while (n9 < j10.var_int_c) {
                            n8 = (j10.var_int_z & 0x80) != 0 ? (byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8) + ((byArray2[n16++] & 0xFF) << 16) + ((byArray2[n16++] & 0xFF) << 24) : (int)((short)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8)));
                            j j11 = j10;
                            n10 = n9;
                            j j12 = j11;
                            n10 = n9++;
                            j12 = j10;
                            System.arraycopy(byArray2, n16, j11.var_byte_arr_x, j12.var_int_arr_i[n10], n8);
                            n16 += n8;
                        }
                    }
                }
                n23 = n16;
            }
            if ((j4.var_int_z & 0x20000000) != 0) {
                n11 = n3;
                byArray2 = byArray;
                n16 = n23;
                j j13 = j4;
                if ((j13.var_int_z & 0x20000000) != 0) {
                    if ((j13.var_int_z & 0x40000000) != 0) {
                        j13.var_byte_a = byArray2[n16++];
                        j13.var_byte_arr_arr_a = new byte[j13.var_byte_a][];
                        j13.var_byte_arr_arr_b = new byte[j13.var_byte_a][];
                        j13.var_int_arr_n = new int[j13.var_byte_a];
                    } else {
                        j13.var_byte_a = 1;
                    }
                    for (n10 = 0; n10 < j13.var_byte_a; ++n10) {
                        if ((j13.var_int_z & 0x40000000) != 0) {
                            ++n16;
                            ++n16;
                            ++n16;
                            ++n16;
                        }
                        int n24 = (j13.var_int_z & 0x80) != 0 ? (byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8) + ((byArray2[n16++] & 0xFF) << 16) + ((byArray2[n16++] & 0xFF) << 24) : (int)((byArray2[n16++] & 0xFF) + ((byArray2[n16++] & 0xFF) << 8));
                        if ((j13.var_int_z & 0x40000000) != 0) {
                            j13.var_byte_arr_arr_a[n10] = new byte[n24];
                            System.arraycopy(byArray2, n16, j13.var_byte_arr_arr_a[n10], 0, n24);
                            n16 += n24;
                        } else {
                            j13.var_byte_arr_x = new byte[n24];
                            System.arraycopy(byArray2, n16, j13.var_byte_arr_x, 0, n24);
                            n16 += n24;
                        }
                        j13.var_int_d = byArray2[n16++] & 0xFF;
                        if ((j13.var_int_z & 0x40000000) != 0) {
                            j13.var_int_arr_n[n10] = byArray2[n16++] & 0xFF;
                            if (j13.var_int_arr_n[n10] == 0) {
                                j13.var_int_arr_n[n10] = 256;
                            }
                            n8 = j13.var_int_arr_n[n10] * 3 + 4;
                            n7 = j13.var_int_arr_n[n10] + 4;
                            n5 = n8 + n7;
                            j13.var_byte_arr_arr_b[n10] = new byte[j13.var_int_d * n5];
                            System.arraycopy(j13.var_byte_arr_arr_a[n10], 41, j13.var_byte_arr_arr_b[n10], 0, n8);
                            System.arraycopy(j13.var_byte_arr_arr_a[n10], n8 + 41 + 8, j13.var_byte_arr_arr_b[n10], n8, n7);
                            System.arraycopy(byArray2, n16, j13.var_byte_arr_arr_b[n10], n5, (j13.var_int_d - 1) * n5);
                            n16 += (j13.var_int_d - 1) * n5;
                            continue;
                        }
                        j13.A = byArray2[n16++] & 0xFF;
                        if (j13.A == 0) {
                            j13.A = 256;
                        }
                        n8 = j13.A * 3 + 4;
                        n7 = j13.A + 4;
                        n5 = n8 + n7;
                        j13.var_byte_arr_y = new byte[j13.var_int_d * n5];
                        System.arraycopy(j13.var_byte_arr_x, 41, j13.var_byte_arr_y, 0, n8);
                        System.arraycopy(j13.var_byte_arr_x, n8 + 41 + 8, j13.var_byte_arr_y, n8, n7);
                        System.arraycopy(byArray2, n16, j13.var_byte_arr_y, n5, (j13.var_int_d - 1) * n5);
                        n16 += (j13.var_int_d - 1) * n5;
                        n4 = n8;
                        for (int i3 = 0; i3 < j13.var_int_d; ++i3) {
                            for (int i4 = 0; i4 < j13.A; ++i4) {
                                n6 = j13.var_byte_arr_y[n4] & 0xFF;
                                if (n6 != 255) {
                                    j13.var_boolean_j = true;
                                    if (n6 != 0) {
                                        j13.var_boolean_k = true;
                                    }
                                }
                                ++n4;
                            }
                            n4 += n8 + 4;
                        }
                    }
                }
            }
            j4.var_short_arr_arr_c = new short[16][];
            j4.var_int_y = -1;
            if ((j4.var_int_z & 0x1000) != 0) {
                int n25 = j4.b();
                if (n25 <= 0) return;
                int n26 = 0;
                if ((j4.var_int_z & 0x400) == 0 && (j4.C & 4) == 0) {
                    j4.var_byte_arr_o = new byte[n25 << 2];
                    for (n3 = 0; n3 < n25; ++n3) {
                        j4.a(var_int_arr_o, n3, 0, 0, 0);
                        j4.var_byte_arr_o[n26++] = (byte)var_int_arr_o[0];
                        j4.var_byte_arr_o[n26++] = (byte)var_int_arr_o[1];
                        j4.var_byte_arr_o[n26++] = (byte)(var_int_arr_o[2] - var_int_arr_o[0]);
                        j4.var_byte_arr_o[n26++] = (byte)(var_int_arr_o[3] - var_int_arr_o[1]);
                    }
                    return;
                }
                j4.var_short_arr_k = new short[n25 << 2];
                for (n3 = 0; n3 < n25; ++n3) {
                    j4.a(var_int_arr_o, n3, 0, 0, 0);
                    j4.var_short_arr_k[n26++] = (short)var_int_arr_o[0];
                    j4.var_short_arr_k[n26++] = (short)var_int_arr_o[1];
                    j4.var_short_arr_k[n26++] = (short)(var_int_arr_o[2] - var_int_arr_o[0]);
                    j4.var_short_arr_k[n26++] = (short)(var_int_arr_o[3] - var_int_arr_o[1]);
                }
                return;
            }
            if ((j4.C & 4) == 0) return;
            n16 = 0;
            j j14 = j4;
            j14.C &= 0xFFFFFFFB;
            return;
        }
        catch (Exception exception) {}
    }

    private void void_g(int n2) {
        if (this.var_byte_arr_z == null) {
            this.var_byte_arr_z = new byte[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                this.var_byte_arr_z[i2] = 0;
            }
        }
        if (this.var_int_arr_m == null) {
            this.var_int_arr_m = new int[n2];
        }
    }

    final void void_a() {
        boolean bl = true;
        j j2 = this;
        if ((j2.var_int_z & 0x20000000) != 0) {
            j2.var_byte_arr_y = null;
        }
        j2.var_byte_arr_y = null;
        j2.var_short_arr_arr_d = null;
        j2.var_int_arr_arr_a = null;
        j2.var_byte_arr_x = null;
        j2.var_int_arr_i = null;
    }

    final void a(int n2, byte[] byArray) {
        int n3;
        if (this.var_short_arr_arr_c[n2] == null) {
            this.var_short_arr_arr_c[n2] = new short[this.var_int_c];
            for (n3 = 0; n3 < this.var_int_c; ++n3) {
                this.var_short_arr_arr_c[n2][n3] = (short)n3;
            }
        }
        if (byArray == null) {
            return;
        }
        n3 = 0;
        while (n3 < byArray.length) {
            int n4 = (byArray[n3++] & 0xFF) + ((byArray[n3++] & 0xFF) << 8);
            int n5 = (byArray[n3++] & 0xFF) + ((byArray[n3++] & 0xFF) << 8);
            this.var_short_arr_arr_c[n2][n4] = (short)n5;
        }
    }

    final void void_a(int n2) {
        this.var_int_y = n2;
    }

    public final int int_a(int n2, int n3) {
        return this.var_byte_arr_v[this.var_short_arr_q[n2] + n3] & 0xFF;
    }

    final int int_b(int n2, int n3) {
        return this.var_byte_arr_w[this.var_short_arr_q[n2] + n3] & 0xF;
    }

    final int a(int n2, int n3, int n4) {
        int n5 = this.var_byte_arr_w[this.var_short_arr_q[n2] + n3] & 0xF;
        return n5 ^= n4;
    }

    public final int int_a(int n2) {
        return this.var_byte_arr_t[n2] & 0xFF;
    }

    private int int_h(int n2) {
        if ((this.var_int_z & 0x800) != 0) {
            return this.var_short_arr_i[n2];
        }
        return this.var_byte_arr_n[n2] & 0xFF;
    }

    final int int_b(int n2) {
        if (this.var_byte_arr_z != null) {
            return this.var_byte_arr_z[n2];
        }
        return 0;
    }

    private int i(int n2) {
        return this.var_short_arr_e[n2] & 0xFFFF;
    }

    private int j(int n2) {
        return this.var_short_arr_f[n2] & 0xFFFF;
    }

    final int int_c(int n2, int n3) {
        n2 = this.var_short_arr_q[n2] + n3;
        return this.var_short_arr_s[n2];
    }

    final int int_d(int n2, int n3) {
        n2 = this.var_short_arr_q[n2] + n3;
        return this.var_short_arr_t[n2];
    }

    final int int_c(int n2) {
        if ((this.var_int_z & 0x400) == 0 && (this.C & 4) == 0) {
            return this.var_byte_arr_o[(n2 << 2) + 2] & 0xFF;
        }
        return this.var_short_arr_k[(n2 << 2) + 2] & 0xFFFF;
    }

    final int int_d(int n2) {
        if ((this.var_int_z & 0x400) == 0 && (this.C & 4) == 0) {
            return this.var_byte_arr_o[(n2 << 2) + 3] & 0xFF;
        }
        return this.var_short_arr_k[(n2 << 2) + 3] & 0xFFFF;
    }

    final int int_e(int n2) {
        if ((this.var_int_z & 0x400) == 0 && (this.C & 4) == 0) {
            return this.var_byte_arr_o[n2 << 2];
        }
        return this.var_short_arr_k[n2 << 2];
    }

    final int int_f(int n2) {
        if ((this.var_int_z & 0x400) == 0 && (this.C & 4) == 0) {
            return this.var_byte_arr_o[(n2 << 2) + 1];
        }
        return this.var_short_arr_k[(n2 << 2) + 1];
    }

    private int f(int n2, int n3) {
        n2 = this.var_short_arr_j[n2] + n3;
        return this.var_short_arr_o[n2];
    }

    private int g(int n2, int n3) {
        n2 = this.var_short_arr_j[n2] + n3;
        return this.var_short_arr_p[n2];
    }

    final int int_e(int n2, int n3) {
        n3 = this.var_short_arr_q[n2] + n3;
        n2 = (this.var_int_z & 0x200000) != 0 ? this.var_short_arr_r[n3] : this.var_byte_arr_u[n3] & 0xFF;
        if ((this.var_int_z & 0x200000) == 0) {
            n2 |= (this.var_byte_arr_w[n3] & 0xC0) << 2;
        }
        return n2;
    }

    public final void a(int[] nArray, int n2, int n3, int n4, int n5) {
        boolean bl = false;
        j j2 = this;
        j2.a(nArray, n2, n3, n4, n5, false, true);
    }

    /*
     * WARNING - void declaration
     */
    private void a(int[] nArray, int n2, int n3, int n4, int n5, boolean bl, boolean bl2) {
        void var7_11;
        if (var7_11 == false) {
            int n6;
            int n7;
            int n8;
            int n9;
            int n10 = this.int_e(n2);
            int n11 = this.int_f(n2);
            int n12 = this.int_c(n2);
            int n72 = this.int_d(n2);
            if ((n5 & 1) != 0) {
                n9 = -n10 - n12;
            }
            if ((n5 & 2) != 0) {
                n8 = -n11 - n72;
            }
            if ((n5 & 4) != 0) {
                n2 = n9;
                n7 = -n8 - n72;
                n6 = n2;
                n2 = n12;
                n12 = n72;
                n72 = n2;
            }
            G = n3 + n7;
            H = n4 + n6;
            I = G + n12;
            J = H + n72;
        } else {
            G = Integer.MAX_VALUE;
            H = Integer.MAX_VALUE;
            I = Integer.MIN_VALUE;
            J = Integer.MIN_VALUE;
            var_int_x = 1;
            this.b(null, n2, n3, n4, n5);
            var_int_x = 0;
        }
        nArray[0] = G;
        nArray[1] = H;
        nArray[2] = I;
        nArray[3] = J;
    }

    final void a(int[] nArray, int n2, int n3, int n4, int n5, int n6) {
        n4 = this.a(n2, n3, 0);
        n5 = this.int_e(n2, n3);
        n6 = this.int_c(n2, n3);
        n2 = this.int_d(n2, n3);
        this.a(nArray, n5, n6 + 0, n2 + 0, n4, false, false);
    }

    final int int_a() {
        if (this.var_byte_arr_t == null) {
            return 0;
        }
        return this.var_byte_arr_t.length;
    }

    final int b() {
        if ((this.var_int_z & 0x800) != 0) {
            if (this.var_short_arr_i == null) {
                return 0;
            }
            return this.var_short_arr_i.length;
        }
        if (this.var_byte_arr_n == null) {
            return 0;
        }
        return this.var_byte_arr_n.length;
    }

    private boolean boolean_a(int n2) {
        if (this.var_int_arr_i == null) {
            return false;
        }
        return this.var_byte_arr_x != null;
    }

    public final int[] int_arr_a(int n2) {
        return this.a(n2, null, 0, -1);
    }

    public final int[] a(int n2, int n3, int[] nArray) {
        return this.a(n2, nArray, 0, n3);
    }

    private int[] a(int n2, int[] nArray, int n3, int n4) {
        int n5;
        int n6 = n4;
        int n7 = n2;
        j j2 = this;
        int n8 = j2.int_h(n7);
        int n9 = 0;
        for (int i2 = 0; i2 < n8; ++i2) {
            n5 = j2.var_short_arr_j[n7] + i2;
            int n10 = j2.var_byte_arr_r[n5] & 0xFF;
            n5 = (j2.var_int_z & 0x100000) != 0 ? j2.var_short_arr_n[n5] : j2.var_byte_arr_q[n5] & 0xFF;
            if ((j2.var_int_z & 0x100000) == 0) {
                n5 |= (n10 & 0xC0) << 2;
            }
            if ((n10 & 0x10) != 0 || j2.int_b(n5) != 5 || n6 != -1 && n6 != n5) continue;
            ++n9;
        }
        int n11 = n9;
        if (n11 > 0) {
            n7 = 0;
            n11 <<= 1;
            if (nArray == null || nArray.length < n11) {
                nArray = new int[n11];
            }
            n11 = this.int_h(n2);
            for (n9 = 0; n9 < n11; ++n9) {
                n6 = this.var_short_arr_j[n2] + n9;
                n8 = this.var_byte_arr_r[n6] & 0xFF;
                n6 = (this.var_int_z & 0x100000) != 0 ? this.var_short_arr_n[n6] : this.var_byte_arr_q[n6] & 0xFF;
                if ((this.var_int_z & 0x100000) == 0) {
                    n6 |= (n8 & 0xC0) << 2;
                }
                if ((n8 & 0x10) != 0 || this.int_b(n6) != 5 || n4 != -1 && n4 != (n5 = n6)) continue;
                nArray[n7] = this.f(n2, n9);
                nArray[n7 + 1] = this.g(n2, n9);
                n7 += 2;
            }
            return nArray;
        }
        return null;
    }

    final int int_g(int n2) {
        if (this.var_short_arr_m != null) {
            return this.var_short_arr_m[n2 + 1] - this.var_short_arr_m[n2];
        }
        return 0;
    }

    final void a(int n2, int n3, int[] nArray, int n4) {
        if (this.var_short_arr_m != null && nArray != null) {
            int n5 = this.var_short_arr_m[n2];
            n2 = this.var_short_arr_m[n2 + 1];
            if ((n2 -= n5) > 0 && n3 < n2) {
                n5 = n5 + n3 << 2;
                if ((this.var_int_z & 0x400) != 0) {
                    if (this.var_short_arr_l != null) {
                        nArray[0] = this.var_short_arr_l[n5];
                        nArray[1] = this.var_short_arr_l[n5 + 1];
                        nArray[2] = this.var_short_arr_l[n5 + 2] & 0xFFFF;
                        nArray[3] = this.var_short_arr_l[n5 + 3] & 0xFFFF;
                    }
                } else if (this.var_byte_arr_p != null) {
                    nArray[0] = this.var_byte_arr_p[n5];
                    nArray[1] = this.var_byte_arr_p[n5 + 1];
                    nArray[2] = this.var_byte_arr_p[n5 + 2] & 0xFF;
                    nArray[3] = this.var_byte_arr_p[n5 + 3] & 0xFF;
                }
                if ((n4 & 1) != 0) {
                    nArray[0] = -nArray[0] - nArray[2];
                }
                if ((n4 & 2) != 0) {
                    nArray[1] = -nArray[1] - nArray[3];
                    return;
                }
            } else {
                nArray[0] = 0;
                nArray[1] = 0;
                nArray[2] = 0;
                nArray[3] = 0;
            }
        }
    }

    final void a(int n2, int n3, int n4, int[] nArray, int n5) {
        this.a(n2, n3, 0, nArray, n5, false);
    }

    final void a(int n2, int n3, int n4, int[] nArray, int n5, boolean bl) {
        n2 = this.var_short_arr_q[n2] + n3;
        n3 = (this.var_int_z & 0x200000) != 0 ? this.var_short_arr_r[n2] : this.var_byte_arr_u[n2] & 0xFF;
        if ((this.var_int_z & 0x200000) == 0) {
            n3 |= (this.var_byte_arr_w[n2] & 0xC0) << 2;
        }
        this.a(n3, n4, nArray, n5 ^ this.var_byte_arr_w[n2] & 0xF);
        if (bl) {
            n4 = n2;
            j j2 = this;
            nArray[0] = nArray[0] + j2.var_short_arr_s[n4];
            n4 = n2;
            j2 = this;
            nArray[1] = nArray[1] + j2.var_short_arr_t[n4];
        }
    }

    public static int[] a(int[] nArray) {
        if (nArray == null || nArray != var_int_arr_b) {
            if (var_int_arr_b == null) {
                var_int_arr_b = new int[256000];
            }
            return var_int_arr_b;
        }
        if (nArray == null || nArray != var_int_arr_h) {
            if (var_int_arr_h == null) {
                var_int_arr_h = new int[256000];
            }
            return var_int_arr_h;
        }
        return null;
    }

    public final int c() {
        return this.var_int_d;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        this.a(graphics, n2, n3, n4, n5, n6, 0, 0);
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9;
        j j2;
        int n10;
        n2 = this.var_short_arr_q[n2] + n3;
        n3 = (this.var_int_z & 0x200000) != 0 ? this.var_short_arr_r[n2] : this.var_byte_arr_u[n2] & 0xFF;
        if ((this.var_int_z & 0x200000) == 0) {
            n3 |= (this.var_byte_arr_w[n2] & 0xC0) << 2;
        }
        if ((n6 & 1) != 0) {
            n10 = n2;
            j2 = this;
            n7 = 0 + j2.var_short_arr_s[n10];
        } else {
            n10 = n2;
            j2 = this;
            n7 = 0 - j2.var_short_arr_s[n10];
        }
        if ((n6 & 2) != 0) {
            n10 = n2;
            j2 = this;
            n9 = 0 + j2.var_short_arr_t[n10];
        } else {
            n10 = n2;
            j2 = this;
            n9 = 0 - j2.var_short_arr_t[n10];
        }
        this.b(graphics, n3, n4 - n7, n5 - n9, n6 ^ this.var_byte_arr_w[n2] & 0xF, n7, n9);
    }

    public final void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        this.b(graphics, n2, n3, n4, n5, 0, 0);
    }

    private void b(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        this.a(graphics, n2, n3, n4, n5, n6, n7);
    }

    void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        j j2;
        int n8;
        int n9 = -1;
        if (var_int_x == 0) {
            n8 = this.B;
            int n10 = n2;
            j2 = this;
        }
        if ((n9 = this.int_h(n2)) > 0) {
            for (int i2 = 0; i2 < n9; ++i2) {
                j j3;
                int n11;
                int n12;
                int n13 = n7;
                int n14 = n6;
                int n15 = n5;
                int n16 = n4;
                int n17 = n3;
                int n18 = i2;
                n8 = n2;
                Graphics graphics2 = graphics;
                j2 = this;
                n8 = j2.var_short_arr_j[n8] + n18;
                n18 = j2.var_byte_arr_r[n8] & 0xFF;
                int n19 = (j2.var_int_z & 0x100000) != 0 ? j2.var_short_arr_n[n8] : j2.var_byte_arr_q[n8] & 0xFF;
                if ((j2.var_int_z & 0x100000) == 0) {
                    n19 |= (n18 & 0xC0) << 2;
                }
                if ((j2.var_int_z & 0x4000) != 0 && (j2.C & 0x10) == 0) {
                    j2.B = j2.var_byte_arr_s[n8] & 0xFF;
                }
                int n20 = n19;
                if ((n18 & 0x10) == 0 && j2.var_int_y >= 0) {
                    n19 = j2.var_short_arr_arr_c[j2.var_int_y][n19];
                }
                int n21 = 0;
                int n22 = 0;
                if ((n18 & 0x10) == 0) {
                    n21 = j2.i(n19);
                    n22 = j2.j(n19);
                }
                if (((n18 = n15 ^ n18) & 4) != 0) {
                    n12 = n21;
                    n21 = n22;
                    n22 = n12;
                }
                if ((n15 & 1) != 0) {
                    n11 = n8;
                    j3 = j2;
                    n12 = -(j3.var_short_arr_o[n11] + n21);
                } else {
                    n11 = n8;
                    j3 = j2;
                    n12 = j3.var_short_arr_o[n11];
                }
                if ((n15 & 2) != 0) {
                    n11 = n8;
                    j3 = j2;
                    n8 = -(j3.var_short_arr_p[n11] + n22);
                } else {
                    n11 = n8;
                    j3 = j2;
                    n8 = j3.var_short_arr_p[n11];
                }
                if (p.boolean_f(11)) {
                    n15 = p.int_g();
                    n21 = p.int_h();
                    n12 = n15 * n12 / 100;
                    n8 = n21 * n8 / 100;
                }
                n17 += n12;
                n16 += n8;
                if ((n18 & 0x10) != 0) {
                    j2.b(graphics2, n19, n17, n16, n18 & 0xF, n14, n13);
                    continue;
                }
                j2.a(graphics2, n20, n17, n16, n18 & 0xF);
            }
        }
    }

    public final void a(int n2, int n3, int n4, int n5) {
        block17: {
            int n6;
            this.void_h(n2);
            if (this.var_int_c == 0) {
                return;
            }
            if (n4 == -1) {
                n4 = this.var_int_c - 1;
            }
            if ((this.var_int_z & 0x1000008) != 0) {
                if (n5 >= 0) {
                    for (n3 = 0; n3 <= n4; ++n3) {
                        this.var_javax_microedition_lcdui_Image_arr_arr_a[n2][n3] = this.var_javax_microedition_lcdui_Image_arr_arr_a[n5][n3];
                    }
                } else {
                    n3 = this.B;
                    this.B = n2;
                    for (n5 = 0; n5 <= n4; ++n5) {
                        int[] nArray;
                        if (this.int_b(n5) != 0) continue;
                        n6 = this.i(n5);
                        int n7 = this.j(n5);
                        if (n6 <= 0 || n7 <= 0 || (nArray = this.int_arr_b(n5)) == null) continue;
                        int n8 = n5;
                        int n9 = n2;
                        int n10 = n7;
                        int n11 = n6;
                        int[] nArray2 = nArray;
                        j j2 = this;
                        int n12 = n11 * n10;
                        boolean bl = false;
                        for (int i2 = 0; i2 < n12; ++i2) {
                            if ((nArray2[i2] & 0xFF000000) == -16777216) continue;
                            bl = true;
                            break;
                        }
                        j2.var_javax_microedition_lcdui_Image_arr_arr_a[n9][n8] = p.a(nArray2, n11, n10, bl);
                    }
                    this.B = n3;
                }
            }
            if ((this.var_int_z & 0x20000000) != 0) {
                try {
                    if (this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] == null) {
                        this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] = (this.var_int_z & 0x40000000) != 0 ? new Image[this.var_byte_a] : new Image[1];
                    }
                    n3 = 0;
                    Object object = this;
                    object = ((j)object).var_byte_arr_x;
                    if ((this.var_int_z & 0x40000000) != 0) {
                        for (n4 = 0; n4 < this.var_byte_a; ++n4) {
                            n5 = this.var_int_arr_n[n4] * 3 + 4;
                            n6 = this.var_int_arr_n[n4] + 4;
                            System.arraycopy(this.var_byte_arr_arr_b[n4], n2 * (n5 + n6), this.var_byte_arr_arr_a[n4], 41, n5);
                            System.arraycopy(this.var_byte_arr_arr_b[n4], n2 * (n5 + n6) + n5, this.var_byte_arr_arr_a[n4], n5 + 41 + 8, n6);
                        }
                    } else {
                        n4 = this.A * 3 + 4;
                        n5 = this.A + 4;
                        System.arraycopy(this.var_byte_arr_y, n2 * (n4 + n5), object, 41, n4);
                        System.arraycopy(this.var_byte_arr_y, n2 * (n4 + n5) + n4, object, n4 + 41 + 8, n5);
                    }
                    if ((this.var_int_z & 0x40000000) != 0) {
                        for (n4 = 0; n4 < this.var_byte_a; ++n4) {
                            this.var_javax_microedition_lcdui_Image_arr_arr_a[n2][n4] = p.javax_microedition_lcdui_Image_a(this.var_byte_arr_arr_a[n4], 0, this.var_byte_arr_arr_a[n4].length);
                        }
                        break block17;
                    }
                    this.var_javax_microedition_lcdui_Image_arr_arr_a[n2][0] = p.javax_microedition_lcdui_Image_a((byte[])object, 0, ((Object)object).length);
                    return;
                }
                catch (Exception exception) {}
            }
        }
    }

    private void void_h(int n2) {
        if (this.var_javax_microedition_lcdui_Image_arr_arr_a == null) {
            this.var_javax_microedition_lcdui_Image_arr_arr_a = new Image[this.var_int_d][];
        }
        if (this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] == null) {
            this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] = new Image[this.var_int_c];
        }
    }

    final void void_a(int n2, int n3) {
        if (this.var_javax_microedition_lcdui_Image_arr_arr_a != null && n2 < this.var_javax_microedition_lcdui_Image_arr_arr_a.length) {
            if (n3 == -1) {
                this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] = null;
                return;
            }
            if (this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] != null) {
                this.var_javax_microedition_lcdui_Image_arr_arr_a[n2][n3] = null;
            }
        }
    }

    private int k(int n2) {
        if (this.var_short_arr_h != null) {
            for (int i2 = 0; i2 < this.var_short_arr_h.length; i2 += 2) {
                if (this.var_short_arr_h[i2] != n2) continue;
                return this.var_short_arr_h[i2 + 1];
            }
        }
        return -1;
    }

    public void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        int n8;
        int n9;
        int n10 = n3;
        int n11 = n4;
        if (this.var_int_y >= 0) {
            n2 = this.var_short_arr_arr_c[this.var_int_y][n2];
        }
        int n12 = this.i(n2);
        int n13 = this.j(n2);
        int n14 = n12;
        int n15 = n13;
        if ((n5 & 4) != 0) {
            n9 = n12;
            n12 = n13;
            n13 = n9;
        }
        if (this.int_b(n2) != 0 && graphics != null) {
            int n16;
            graphics.setColor(this.var_int_arr_m[n2]);
            if (p.boolean_f(11)) {
                n9 = p.int_g();
                n16 = p.int_h();
                n12 = n12 * n9 / 100;
                n13 = n13 * n16 / 100;
            }
            switch (this.var_byte_arr_z[n2]) {
                case 2: {
                    if ((this.var_int_arr_m[n2] & 0xFF000000) == -16777216 || (this.var_int_arr_m[n2] & 0xFF000000) == 0) {
                        p.e(graphics, n3, n4, n12, n13);
                        return;
                    }
                    p.void_j(this.var_int_arr_m[n2]);
                    p.f(graphics, n3, n4, n12, n13);
                    return;
                }
                case 1: {
                    p.d(n3, n4, --n12, --n13);
                    return;
                }
                case 3: 
                case 4: {
                    n9 = this.k(n2);
                    if (n9 != -1) {
                        n16 = this.var_short_arr_g[n9];
                        short s = this.var_short_arr_g[n9 + 1];
                        if ((n5 & 1) != 0) {
                            n16 = 90 - n16;
                        }
                        if ((n5 & 2) != 0) {
                            n16 = -n16;
                            s = -s;
                        }
                        if ((n5 & 4) != 0) {
                            n16 -= 90;
                        }
                        if (this.var_byte_arr_z[n2] == 3) {
                            p.b(n3, n4, n12, n13, n16, s);
                            break;
                        }
                        p.a(n3, n4, n12, n13, n16, s);
                    }
                    return;
                }
                case 6: 
                case 7: {
                    n9 = this.k(n2);
                    if (n9 != -1) {
                        n16 = this.var_short_arr_g[n9];
                        int n17 = this.var_short_arr_g[n9 + 1];
                        int n18 = this.var_short_arr_g[n9 + 2];
                        int n19 = this.var_short_arr_g[n9 + 3];
                        if ((n5 & 1) != 0) {
                            n16 = -n16;
                            n18 = -n18;
                            n3 += p.int_h(n16) > p.int_h(n18) ? p.int_h(n16) : p.int_h(n18);
                        }
                        if ((n5 & 2) != 0) {
                            n17 = -n17;
                            n19 = -n19;
                            n4 += p.int_h(n17) > p.int_h(n19) ? p.int_h(n17) : p.int_h(n19);
                        }
                        if ((n5 & 4) != 0) {
                            int n20 = p.int_h(n17) > p.int_h(n19) ? p.int_h(n17) : p.int_h(n19);
                            int n21 = n4 - n11;
                            n4 = n11 + (n3 - n10);
                            n3 = n10 - n21 + n20;
                            int n22 = n16;
                            n16 = -n17;
                            n17 = n22;
                            n22 = n18;
                            n18 = -n19;
                            n19 = n22;
                        }
                        if (this.var_byte_arr_z[n2] == 6) {
                            p.b(n3, n4, n3 + n16, n4 + n17);
                            p.b(n3 + n16, n4 + n17, n3 + n18, n4 + n19);
                            p.b(n3, n4, n3 + n18, n4 + n19);
                            break;
                        }
                        p.c(n3, n4, n3 + n16, n4 + n17, n3 + n18, n4 + n19);
                    }
                    return;
                }
                case 8: {
                    n9 = n3;
                    n16 = n3 + n12;
                    int n23 = n4;
                    int n24 = n4 + n13;
                    if ((n5 & 1) != 0) {
                        n9 = n16;
                        n16 = n10;
                    }
                    if ((n5 & 2) != 0) {
                        n23 = n24;
                        n24 = n11;
                    }
                    if ((n5 & 4) != 0) {
                        int n25 = n9;
                        n9 = n16;
                        n16 = n25;
                    }
                    p.d(graphics, n9, n23, n16, n24);
                    return;
                }
                case 9: {
                    int n26;
                    n9 = this.k(n2);
                    if (n9 == -1) break;
                    n16 = this.var_int_arr_m[n2];
                    int n27 = this.var_short_arr_g[n9] & 0xFFFF;
                    n27 |= this.var_short_arr_g[n9 + 1] << 16 & 0xFFFF0000;
                    int n28 = this.var_short_arr_g[n9 + 2];
                    int n29 = n12;
                    int n30 = n13;
                    if ((n5 & 1) != 0 && n28 < 2) {
                        n26 = n16;
                        n16 = n27;
                        n27 = n26;
                    }
                    if ((n5 & 2) != 0 && n28 > 1) {
                        n26 = n16;
                        n16 = n27;
                        n27 = n26;
                    }
                    n28 = n28 == 0 ? 4 : (n28 == 1 ? 8 : (n28 == 2 ? 16 : 32));
                    if ((n5 & 4) != 0) {
                        if (n28 == 4) {
                            n28 = 16;
                        } else if (n28 == 8) {
                            n28 = 32;
                        } else if (n28 == 16) {
                            n28 = 8;
                        } else if (n28 == 32) {
                            n28 = 4;
                        }
                    }
                    p.a(n3, n4, n29, n30, n16, n27, n28);
                }
            }
            return;
        }
        if (var_int_x == 1) {
            if (this.int_b(n2) == 5) {
                n3 -= n12 >> 1;
                n4 -= n13 >> 1;
            }
            if (n3 < G) {
                G = n3;
            }
            if (n4 < H) {
                H = n4;
            }
            if (n3 + n12 > I) {
                I = n3 + n12;
            }
            if (n4 + n13 > J) {
                J = n4 + n13;
            }
            return;
        }
        if (n12 <= 0 || n13 <= 0) {
            return;
        }
        if (p.boolean_a(graphics)) {
            n9 = p.int_a(graphics);
            int n31 = p.int_b(graphics);
            int n32 = p.int_c(graphics);
            n8 = p.int_d(graphics);
            n7 = n12;
            int n33 = n13;
            if (p.boolean_f(11)) {
                int n34 = p.int_g();
                int n35 = p.int_h();
                n6 = n7 * n34 / 100;
                n7 = n33 * n35 / 100;
                if (n10 + n6 < n9 || n11 + n7 < n31 || n10 >= n9 + n32 || n11 >= n31 + n8) {
                    return;
                }
            } else if (n10 + n7 < n9 || n11 + n33 < n31 || n10 >= n9 + n32 || n11 >= n31 + n8) {
                return;
            }
        }
        int[] nArray = null;
        Image image = null;
        if ((this.var_int_z & 0x20000000) != 0) {
            if ((n5 & 4) != 0) {
                n8 = n12;
                n12 = n13;
                n13 = n8;
            }
            if ((this.var_int_z & 0x20000000) != 0) {
                if (this.var_javax_microedition_lcdui_Image_arr_arr_a == null || this.var_javax_microedition_lcdui_Image_arr_arr_a[this.B] == null) {
                    this.a(this.B, 0, 0, 0);
                }
                n8 = 0;
                n6 = 0;
                if ((this.var_int_z & 0x20) != 0) {
                    n8 = this.var_short_arr_c[n2];
                    n6 = this.var_short_arr_d[n2];
                } else if ((this.var_int_z & 2) != 0) {
                    n8 = this.var_byte_arr_l[n2] & 0xFF;
                    n6 = this.var_byte_arr_m[n2] & 0xFF;
                }
                image = (this.var_int_z & 0x40000000) != 0 ? this.var_javax_microedition_lcdui_Image_arr_arr_a[this.B][this.var_byte_arr_c[n2]] : this.var_javax_microedition_lcdui_Image_arr_arr_a[this.B][0];
                if (p.var_boolean_C && p.int_f() != 0) {
                    n7 = this.var_boolean_j ? 1 : 0;
                    int[] nArray2 = j.a(null);
                    p.a(image, nArray2, 0, n12, n8, n6, n12, n13);
                    int[] nArray3 = p.a(graphics, nArray2, n3, n4, n14, n15, n5, n7 != 0, this.var_boolean_k);
                    if (nArray3 == null) {
                        return;
                    }
                    n12 = p.h_;
                    n13 = p.i_;
                    n5 = 0;
                    n14 = n12;
                    n15 = n13;
                    p.a(graphics, nArray3, 0, n14, n3, n4, n14, n15, n7 != 0);
                } else {
                    n10 = n6;
                    n10 = n8;
                    n10 = var_int_arr_c[n5 & 7];
                    n10 = n13;
                    n10 = n12;
                    n10 = n4;
                    n10 = n3;
                    Image image2 = image;
                    j j2 = this;
                    if (image2 != null) {
                        graphics.drawRegion(image, n8, n6, n12, n13, var_int_arr_c[n5 & 7], n3, n4, 0);
                    }
                }
            }
        }
        if ((this.var_int_z & 0x1000008) != 0) {
            if (this.var_javax_microedition_lcdui_Image_arr_arr_a != null && this.var_javax_microedition_lcdui_Image_arr_arr_a[this.B] != null) {
                image = this.var_javax_microedition_lcdui_Image_arr_arr_a[this.B][n2];
            }
            if (this.var_int_arr_arr_arr_a != null && this.var_int_arr_arr_arr_a[this.B] != null) {
                nArray = this.var_int_arr_arr_arr_a[this.B][n2];
            }
            n8 = this.var_boolean_j ? 1 : 0;
            if (image == null) {
                int[] nArray4 = nArray;
                if (nArray == null) {
                    nArray4 = this.int_arr_b(n2);
                }
                if (nArray4 == null) {
                    return;
                }
                if (p.var_boolean_C && p.int_f() != 0) {
                    if ((nArray4 = p.a(graphics, nArray4, n3, n4, n14, n15, n5, n8 != 0, this.var_boolean_k)) == null) {
                        return;
                    }
                    n8 = p.var_boolean_D ? 1 : 0;
                    n12 = p.h_;
                    n13 = p.i_;
                    n5 = 0;
                    n14 = n12;
                    n15 = n13;
                }
                if (this.var_int_h >= 0) {
                    if (this.var_javax_microedition_lcdui_Image_arr_arr_a == null) {
                        this.var_javax_microedition_lcdui_Image_arr_arr_a = new Image[this.var_int_d][];
                        for (n10 = 0; n10 < this.var_int_d; ++n10) {
                            this.var_javax_microedition_lcdui_Image_arr_arr_a[n10] = new Image[this.var_int_c];
                        }
                    }
                    image = (n5 & 4) != 0 ? p.a(nArray4, n13, n12, this.var_boolean_j) : p.a(nArray4, n12, n13, this.var_boolean_j);
                    this.a(n2, image);
                    n10 = 0;
                    n10 = 0;
                    n10 = var_int_arr_c[n5 & 7];
                    n10 = n13;
                    n10 = n12;
                    n10 = n4;
                    n10 = n3;
                    Image image3 = image;
                    j j3 = this;
                    if (image3 != null) {
                        if (var_int_arr_c[n5 & 7] == 0) {
                            graphics.drawImage(image, n3, n4, 0);
                            return;
                        }
                        if ((n5 & 4) != 0) {
                            graphics.drawRegion(image, 0, 0, n13, n12, var_int_arr_c[n5 & 7], n3, n4, 0);
                            return;
                        }
                        graphics.drawRegion(image, 0, 0, n12, n13, var_int_arr_c[n5 & 7], n3, n4, 0);
                    }
                    return;
                }
                p.a(graphics, nArray4, 0, n14, n3, n4, n14, n15, n8 != 0, n8 != 0, n5);
                return;
            }
            if (p.var_boolean_C && p.int_f() != 0) {
                int[] nArray5 = p.a(graphics, image, n3, n4, n14, n15, n5, n8 != 0, this.var_boolean_k);
                if (nArray5 == null) {
                    return;
                }
                n8 = p.var_boolean_D ? 1 : 0;
                n12 = p.h_;
                n13 = p.i_;
                n14 = n12;
                n15 = n13;
                p.a(graphics, nArray5, 0, n14, n3, n4, n14, n15, n8 != 0);
                return;
            }
            n12 = this.i(n2);
            n13 = this.j(n2);
            this.a(n2, image);
            n10 = 0;
            n10 = 0;
            n10 = var_int_arr_c[n5 & 7];
            n10 = n13;
            n10 = n12;
            n10 = n4;
            n10 = n3;
            Image image4 = image;
            j j4 = this;
            if (image4 != null) {
                if (var_int_arr_c[n5 & 7] == 0) {
                    graphics.drawImage(image, n3, n4, 0);
                    return;
                }
                graphics.drawRegion(image, 0, 0, n12, n13, var_int_arr_c[n5 & 7], n3, n4, 0);
            }
        }
    }

    public static void void_b(int n2) {
        var_short_arr_arr_a = new short[4][];
        var_j_arr_arr_b = new j[4][];
        var_int_arr_d = new int[4];
        var_int_arr_e = new int[4];
    }

    public static void void_b(int n2, int n3) {
        j.var_int_arr_e[n2] = n3;
        j.var_short_arr_arr_a[n2] = new short[n3];
        j.var_j_arr_arr_b[n2] = new j[n3];
        for (n3 = 0; n3 < var_short_arr_arr_a[n2].length; ++n3) {
            j.var_short_arr_arr_a[n2][n3] = -1;
        }
    }

    public static void void_c(int n2) {
        j.var_short_arr_arr_a[n2] = null;
        j.var_j_arr_arr_b[n2] = null;
        j.var_int_arr_d[n2] = 0;
        j.var_int_arr_e[n2] = 0;
    }

    public final void void_d(int n2) {
        this.var_int_h = n2;
        if (this.var_javax_microedition_lcdui_Image_arr_arr_a == null) {
            this.var_javax_microedition_lcdui_Image_arr_arr_a = new Image[this.var_int_d][];
            for (n2 = 0; n2 < this.var_int_d; ++n2) {
                this.var_javax_microedition_lcdui_Image_arr_arr_a[n2] = new Image[this.var_int_c];
            }
        }
    }

    private final void a(int n2, Object object) {
        boolean bl = false;
        j j2 = this;
        if (j2.var_int_h >= 0 && j2.var_javax_microedition_lcdui_Image_arr_arr_a[j2.B][n2] == null) {
            j j3;
            int n3 = var_int_arr_d[j2.var_int_h];
            short s = var_short_arr_arr_a[j2.var_int_h][n3];
            int n4 = s >> 10;
            int n5 = s & 0x3FF;
            if (s >= 0 && (j3 = var_j_arr_arr_b[j2.var_int_h][n3]) != null) {
                j3.var_javax_microedition_lcdui_Image_arr_arr_a[n4][n5] = null;
            }
            j.var_short_arr_arr_a[j2.var_int_h][n3] = s = (short)((n2 & 0x3FF) + (j2.B << 10));
            j.var_j_arr_arr_b[j2.var_int_h][n3] = j2;
            j.var_int_arr_d[j2.var_int_h] = (var_int_arr_d[j2.var_int_h] + 1) % var_int_arr_e[j2.var_int_h];
            j2.var_javax_microedition_lcdui_Image_arr_arr_a[j2.B][n2] = (Image)object;
        }
    }

    final Image javax_microedition_lcdui_Image_a(int n2, int n3) {
        Object object;
        int n4;
        int n5;
        n3 = j3.int_c(n2);
        int n6 = j3.int_d(n2);
        if (n3 == 0 || n6 == 0) {
            return null;
        }
        j j2 = j3;
        int n7 = 0;
        j j3 = j2;
        j3 = null;
        j3 = j2;
        int n8 = 2;
        int[] nArray = null;
        Object object2 = j2;
        boolean bl = false;
        int n9 = ((j)object2).int_c(n2);
        int n10 = ((j)object2).int_d(n2);
        int n11 = -((j)object2).int_e(n2);
        int n12 = -((j)object2).int_f(n2);
        if (p.boolean_f(11)) {
            n5 = p.int_g();
            n4 = p.int_h();
            n9 = n9 * n5 / 100;
            n10 = n10 * n4 / 100;
            n11 = n11 * n5 / 100;
            n12 = n12 * n4 / 100;
        }
        n5 = n9 * n10;
        if (n9 == 0 || n10 == 0) {
            object = nArray;
        } else {
            if (nArray == null || nArray.length < n5) {
                nArray = new int[n5];
            }
            n4 = ((j)object2).B;
            ((j)object2).B = n7;
            Image image = p.javax_microedition_lcdui_Image_a(n9, n10);
            Graphics graphics = p.a(image);
            graphics.setColor(-65281);
            graphics.fillRect(0, 0, n9, n10);
            ((j)object2).b(graphics, n2, n11, n12, 0);
            p.a(image, nArray, 0, n9, 0, 0, n9, n10);
            n2 = p.int_i(0xFF00FF);
            while (n5 > 0) {
                if ((nArray[--n5] & 0xFFFFFF) != n2) continue;
                nArray[n5] = 0xFF00FF;
                bl = true;
            }
            var_boolean_l = bl;
            ((j)object2).B = n4;
            object2 = nArray;
            object = object2;
        }
        if (object == null) {
            return null;
        }
        return p.a((int[])object2, n3, n6, var_boolean_l);
    }

    private int[] int_arr_b(int n2) {
        if (this.boolean_a(n2)) {
            j j2;
            int n3 = n2;
            j j3 = this;
            n3 = n2;
            j3 = this;
            if (this.a(j2.var_byte_arr_x, j3.var_int_arr_i[n3], this.i(n2), this.j(n2))) {
                return var_int_arr_b;
            }
        }
        return null;
    }

    private boolean a(byte[] byArray, int n2, int n3, int n4) {
        block24: {
            int n5;
            int n6;
            int[] nArray;
            int n7;
            block30: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                block25: {
                                    block23: {
                                        n7 = 0;
                                        n3 *= n4;
                                        if (var_int_arr_b == null) {
                                            var_int_arr_b = new int[256000];
                                        }
                                        nArray = null;
                                        if (this.var_int_arr_arr_a == null) {
                                            return false;
                                        }
                                        nArray = this.var_int_arr_arr_a[this.B];
                                        if (nArray == null) {
                                            return false;
                                        }
                                        n6 = 0;
                                        if (this.var_short_b != 25840) break block23;
                                        while (n7 < n3) {
                                            int n8 = byArray[n2++] & 0xFF;
                                            n6 = nArray[n8 & this.D];
                                            n8 >>= this.E;
                                            while (n8-- >= 0) {
                                                j.var_int_arr_b[n7++] = n6;
                                            }
                                        }
                                        break block24;
                                    }
                                    if (this.var_short_b != 10225) break block25;
                                    while (n7 < n3) {
                                        int n9;
                                        if ((n9 = byArray[n2++] & 0xFF) > 127) {
                                            int n10 = byArray[n2++] & 0xFF;
                                            n6 = nArray[n10];
                                            n9 -= 128;
                                            while (n9-- > 0) {
                                                j.var_int_arr_b[n7++] = n6;
                                            }
                                            continue;
                                        }
                                        j.var_int_arr_b[n7++] = nArray[n9];
                                    }
                                    break block24;
                                }
                                if (this.var_short_b != 22258) break block26;
                                --n2;
                                --n7;
                                --n3;
                                while (n7 < n3) {
                                    int n11;
                                    if ((n11 = byArray[++n2]) < 0) {
                                        n11 += 128;
                                        do {
                                            j.var_int_arr_b[++n7] = nArray[byArray[++n2] & 0xFF];
                                        } while (--n11 > 0);
                                        continue;
                                    }
                                    n6 = nArray[byArray[++n2] & 0xFF];
                                    do {
                                        j.var_int_arr_b[++n7] = n6;
                                    } while (--n11 > 0);
                                }
                                break block24;
                            }
                            if (this.var_short_b != 5632) break block27;
                            n3 += (n3 & 1) == 0 ? 0 : 2;
                            n3 >>= 1;
                            while (--n3 >= 0) {
                                byte by = byArray[n2++];
                                j.var_int_arr_b[n7++] = nArray[by >> 4 & 0xF];
                                j.var_int_arr_b[n7++] = nArray[by & 0xF];
                            }
                            break block24;
                        }
                        if (this.var_short_b != 1024) break block28;
                        n3 += (n3 & 3) == 0 ? 0 : 4;
                        n3 >>= 2;
                        while (--n3 >= 0) {
                            byte by = byArray[n2++];
                            j.var_int_arr_b[n7++] = nArray[by >> 6 & 3];
                            j.var_int_arr_b[n7++] = nArray[by >> 4 & 3];
                            j.var_int_arr_b[n7++] = nArray[by >> 2 & 3];
                            j.var_int_arr_b[n7++] = nArray[by & 3];
                        }
                        break block24;
                    }
                    if (this.var_short_b != 512) break block29;
                    n3 += (n3 & 7) == 0 ? 0 : 8;
                    n3 >>= 3;
                    while (--n3 >= 0) {
                        byte by = byArray[n2++];
                        j.var_int_arr_b[n7++] = nArray[by >> 7 & 1];
                        j.var_int_arr_b[n7++] = nArray[by >> 6 & 1];
                        j.var_int_arr_b[n7++] = nArray[by >> 5 & 1];
                        j.var_int_arr_b[n7++] = nArray[by >> 4 & 1];
                        j.var_int_arr_b[n7++] = nArray[by >> 3 & 1];
                        j.var_int_arr_b[n7++] = nArray[by >> 2 & 1];
                        j.var_int_arr_b[n7++] = nArray[by >> 1 & 1];
                        j.var_int_arr_b[n7++] = nArray[by & 1];
                    }
                    break block24;
                }
                if (this.var_short_b != 22018) break block30;
                while (--n3 >= 0) {
                    j.var_int_arr_b[n7++] = nArray[byArray[n2++] & 0xFF];
                }
                break block24;
            }
            if (this.var_short_b != -23978) break block24;
            while (n7 < n3) {
                if ((n5 = byArray[n2++] & 0xFF) > 127) {
                    n5 -= 128;
                    while (n5-- > 0) {
                        j.var_int_arr_b[n7++] = nArray[byArray[n2++] & 0xFF];
                    }
                    continue;
                }
                n6 = nArray[byArray[n2++] & 0xFF];
                while (n5-- > 0) {
                    j.var_int_arr_b[n7++] = n6;
                }
            }
            n7 = 0;
            while (n7 < n3) {
                if ((n5 = byArray[n2++] & 0xFF) == 254) {
                    int n12 = byArray[n2++] & 0xFF;
                    n5 = byArray[n2++] & 0xFF;
                    while (n12-- > 0) {
                        j.var_int_arr_b[n7] = n5 << 24 | var_int_arr_b[n7] & 0xFFFFFF;
                        ++n7;
                    }
                    continue;
                }
                j.var_int_arr_b[n7] = n5 << 24 | var_int_arr_b[n7] & 0xFFFFFF;
                ++n7;
            }
        }
        return true;
    }

    public static void a(Object object) {
        if (object instanceof int[]) {
            var_int_arr_b = (int[])object;
            return;
        }
        if (object instanceof short[]) {
            var_short_arr_b = (short[])object;
            return;
        }
        var_byte_arr_k = (byte[])object;
    }

    static final int d() {
        return var_int_b;
    }

    static final int e() {
        return var_int_l;
    }

    public final void a(short[] sArray) {
        int n2;
        this.var_short_a = sArray[0];
        this.var_short_arr_arr_b = new short[this.var_short_a][];
        int n3 = 1;
        for (n2 = 0; n2 < this.var_short_a; ++n2) {
            this.var_short_arr_arr_b[n2] = new short[2];
            this.var_short_arr_arr_b[n2][0] = sArray[n3++];
            this.var_short_arr_arr_b[n2][1] = sArray[n3++];
        }
        n2 = n3;
        while (n2 < sArray.length) {
            n3 = sArray[n2++];
            int n4 = sArray[n2++];
            short[] sArray2 = new short[(n4 << 1) + 2];
            short[] sArray3 = sArray2;
            sArray2[0] = this.var_short_arr_arr_b[n3][0];
            sArray3[1] = this.var_short_arr_arr_b[n3][1];
            for (int i2 = 0; i2 < n4; ++i2) {
                sArray3[(i2 << 1) + 2] = sArray[n2++];
                sArray3[(i2 << 1) + 3] = sArray[n2++];
            }
            this.var_short_arr_arr_b[n3] = sArray3;
        }
        v1.var_int_q = -this.g(0, 0);
        int n5 = this.g(0, 1);
        this.var_int_m = this.var_int_q + n5;
        j j2 = this;
        this.var_int_n = j2.g(0, 2) - j2.g(0, 1);
        j2 = this;
        this.var_int_o = j2.f(j2.l(32), 0);
    }

    private int l(int n2) {
        int n3;
        if (this.var_short_arr_arr_b == null) {
            return 0;
        }
        int n4 = n2 % this.var_short_a;
        if (this.var_short_arr_arr_b[n4][0] == n2) {
            return this.var_short_arr_arr_b[n4][1];
        }
        int n5 = this.var_short_arr_arr_b[n4].length;
        for (n3 = 2; n3 < n5 && this.var_short_arr_arr_b[n4][n3] != n2; n3 += 2) {
        }
        if (n3 >= n5) {
            return 1;
        }
        return this.var_short_arr_arr_b[n4][n3 + 1];
    }

    final int f() {
        if (this.var_int_r >= 0) {
            return this.var_int_n * this.var_int_r >> 8;
        }
        return this.var_int_n;
    }

    private int i() {
        if (this.var_int_r >= 0) {
            return this.var_int_o * this.var_int_r >> 8;
        }
        return this.var_int_o;
    }

    private int j() {
        if (this.var_int_r >= 0) {
            return 0 * this.var_int_r >> 8;
        }
        return 0;
    }

    final int g() {
        if (this.var_int_r >= 0) {
            return this.var_int_m * this.var_int_r >> 8;
        }
        return this.var_int_m;
    }

    private static final int a(short[] sArray, int n2) {
        n2 = (n2 << 1) + 1;
        return sArray[n2];
    }

    private static final int b(short[] sArray, int n2) {
        n2 = (n2 << 1) + 2;
        return sArray[n2];
    }

    public final short[] a(String string, int n2, int n3) {
        boolean bl = false;
        j j2 = this;
        if (var_short_arr_a == null) {
            var_short_arr_a = new short[250];
        }
        n3 = string.length();
        short s = 0;
        int n4 = 1;
        short s2 = 0;
        boolean bl2 = false;
        short s3 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n5 = string.charAt(i2);
            if (n5 == 32) {
                s = (short)(s + (short)j2.i());
                s2 = (short)i2;
                bl2 = true;
                s3 = 0;
                if (s <= n2) continue;
                bl2 = false;
                for (n5 = (int)s2; n5 >= 0 && string.charAt(n5) == ' '; --n5) {
                    s = (short)(s - (short)j2.i());
                }
                while (s2 < n3 && string.charAt(s2) == ' ') {
                    s2 = (short)(s2 + 1);
                }
                s2 = (short)(s2 - 1);
                i2 = s2;
                int n6 = n4;
                n4 = (short)(n4 + 1);
                j.var_short_arr_a[n6] = (short)(s2 + 1);
                int n7 = n4;
                n4 = (short)(n4 + 1);
                j.var_short_arr_a[n7] = s;
                s = 0;
                continue;
            }
            if (n5 == 92) {
                ++i2;
                continue;
            }
            if (n5 == 10) {
                int n8 = n4;
                n4 = (short)(n4 + 1);
                j.var_short_arr_a[n8] = (short)i2;
                int n9 = n4;
                n4 = (short)(n4 + 1);
                j.var_short_arr_a[n9] = s;
                s = 0;
                s3 = 0;
                continue;
            }
            if (n5 < 32) {
                if (n5 == 1) {
                    ++i2;
                    continue;
                }
                if (n5 != 2) continue;
                n5 = string.charAt(++i2);
            } else {
                n5 = j2.l(n5);
            }
            if (n5 > j2.b()) {
                n5 = 0;
            }
            n5 = j2.m(n5) + j2.j();
            s3 = (short)(s3 + (short)n5);
            if ((s = (short)(s + (short)n5)) <= n2 || !bl2) continue;
            bl2 = false;
            for (i2 = (int)s2; i2 >= 0 && string.charAt(i2) == ' '; --i2) {
                s = (short)(s - (short)j2.i());
            }
            int n10 = n4;
            n4 = (short)(n4 + 1);
            j.var_short_arr_a[n10] = (short)(s2 + 1);
            int n11 = n4;
            n4 = (short)(n4 + 1);
            j.var_short_arr_a[n11] = (short)(s - s3);
            s = 0;
            i2 = s2;
        }
        int n12 = n4;
        n4 = (short)(n4 + 1);
        j.var_short_arr_a[n12] = (short)n3;
        int n13 = n4;
        n4 = (short)(n4 + 1);
        j.var_short_arr_a[n13] = s;
        j.var_short_arr_a[0] = (short)(n4 / 2);
        return var_short_arr_a;
    }

    final String a(String string, int n2) {
        String string2 = "";
        Object object = 0;
        Object object2 = ((j)object2).a(string, 640, 0);
        for (int i2 = 0; i2 < object2[0]; ++i2) {
            if (object != 0 && (object >= string.length() || string.charAt((int)object) != '\n')) {
                string2 = string2 + "\n";
            }
            string2 = string2 + string.substring((int)object, (int)object2[(i2 << 1) + 1]);
            object = object2[(i2 << 1) + 1];
        }
        return string2;
    }

    public final void a(Graphics graphics, String string, short[] sArray, int n2, int n3, int n4, int n5, int n6) {
        this.a(graphics, string, sArray, n2, n3, n4, n5, n6, -1);
    }

    public final void a(Graphics graphics, String string, short[] sArray, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = sArray[0];
        int n9 = this.g();
        if (n5 == -1) {
            n5 = n8;
        }
        if (n4 + n5 > n8) {
            n5 = n8 - n4;
        }
        n9 = this.f() + n9;
        if ((n6 & 0x20) != 0) {
            n3 -= n9 * (n5 - 1);
        } else if ((n6 & 2) != 0) {
            n3 -= n9 * (n5 - 1) >> 1;
        }
        var_int_k = this.B;
        if (n7 >= 0) {
            var_int_u = n4 > 0 ? j.a(sArray, n4 - 1) : 0;
            var_int_u = var_int_u + n7;
        }
        for (n7 = 0; n4 < n8 && n7 <= n5 - 1; ++n4, ++n7) {
            var_int_s = n4 > 0 ? j.a(sArray, n4 - 1) : 0;
            var_int_t = j.a(sArray, n4);
            if (var_int_s < string.length() && string.charAt(var_int_s) == '\n') {
                ++var_int_s;
            }
            int n10 = n2;
            int n11 = n3 + n7 * n9;
            if ((n6 & 0x2B) != 0) {
                if (this.var_int_r >= 0) {
                    if ((n6 & 8) != 0) {
                        n10 = n2 - (j.b(sArray, n4) * this.var_int_r >> 8);
                    } else if ((n6 & 1) != 0) {
                        n10 = n2 - (j.b(sArray, n4) * this.var_int_r >> 9);
                    }
                } else if ((n6 & 8) != 0) {
                    n10 = n2 - j.b(sArray, n4);
                } else if ((n6 & 1) != 0) {
                    n10 = n2 - (j.b(sArray, n4) >> 1);
                }
                if ((n6 & 0x20) != 0) {
                    n11 -= this.g();
                } else if ((n6 & 2) != 0) {
                    n11 -= this.g() >> 1;
                }
            }
            this.a(graphics, string, n10, n11, 0, false);
        }
        var_int_s = -1;
        var_int_t = -1;
        var_int_u = -1;
        this.B = var_int_k;
    }

    public final void a(String string) {
        this.a(string, null);
    }

    private void a(String string, char[] cArray) {
        int n2;
        int n3;
        if (string == null && cArray == null) {
            return;
        }
        var_int_b = 0;
        var_int_l = this.g();
        int n4 = 0;
        boolean bl = string != null;
        int n5 = n3 = var_int_s >= 0 ? var_int_s : 0;
        if (bl) {
            n2 = var_int_t >= 0 ? var_int_t : string.length();
        } else {
            int n6 = n2 = var_int_t >= 0 ? var_int_t : cArray.length;
        }
        while (n3 < n2) {
            block13: {
                int n7;
                int n8;
                block15: {
                    block19: {
                        block18: {
                            block17: {
                                block16: {
                                    block14: {
                                        block12: {
                                            n8 = bl ? string.charAt(n3) : cArray[n3];
                                            if (n8 != 92) break block12;
                                            if ((bl ? string.charAt(n3) : cArray[++n3]) == '^') {
                                                // empty if block
                                            }
                                            break block13;
                                        }
                                        if (n8 <= 32) break block14;
                                        n7 = this.l(n8);
                                        break block15;
                                    }
                                    if (n8 != 32) break block16;
                                    n4 += this.i();
                                    break block13;
                                }
                                if (n8 != 32) break block17;
                                n4 += this.i();
                                break block13;
                            }
                            if (n8 != 10) break block18;
                            if (n4 > var_int_b) {
                                var_int_b = n4;
                            }
                            n4 = 0;
                            var_int_l += this.f() + this.g();
                            break block13;
                        }
                        if (n8 != 1) break block19;
                        ++n3;
                        break block13;
                    }
                    if (n8 != 2) break block13;
                    ++n3;
                    n7 = bl ? (int)string.charAt(n3) : cArray[n3];
                }
                n8 = n7;
                n4 += this.m(n8) + this.j();
            }
            ++n3;
        }
        if (n4 > var_int_b) {
            var_int_b = n4;
        }
        if (var_int_b > 0) {
            var_int_b -= this.j();
        }
    }

    public final void a(Graphics graphics, String string, int n2, int n3, int n4) {
        this.a(graphics, string, n2, n3, n4, true);
    }

    private void a(Graphics graphics, String string, int n2, int n3, int n4, boolean bl) {
        block20: {
            int n5;
            int n6;
            boolean bl2 = true;
            j j2 = null;
            j2 = this;
            if (string == null) break block20;
            n3 = j2.var_int_r >= 0 ? (n3 += j2.var_int_q * j2.var_int_r >> 8) : (n3 += j2.var_int_q);
            boolean bl3 = string != null;
            j2.a(string, null);
            if ((n4 & 0x2B) != 0) {
                if ((n4 & 8) != 0) {
                    n2 -= var_int_b;
                } else if ((n4 & 1) != 0) {
                    n2 -= var_int_b >> 1;
                }
                if ((n4 & 0x20) != 0) {
                    n3 -= var_int_l;
                } else if ((n4 & 2) != 0) {
                    n3 -= var_int_l >> 1;
                }
            }
            n4 = n2;
            if (bl) {
                var_int_k = j2.B;
            }
            int n7 = n6 = var_int_s >= 0 ? var_int_s : 0;
            if (bl3) {
                n5 = var_int_t >= 0 ? var_int_t : string.length();
            } else {
                int n8 = n5 = var_int_t >= 0 ? var_int_t : (null).length;
            }
            if (var_int_u >= 0 && n5 > var_int_u) {
                n5 = var_int_u;
            }
            while (n6 < n5) {
                block22: {
                    int n9;
                    int n10;
                    block24: {
                        block27: {
                            block26: {
                                block25: {
                                    block23: {
                                        block21: {
                                            n10 = bl3 ? string.charAt(n6) : null[n6];
                                            if (n10 != 92) break block21;
                                            n10 = bl3 ? string.charAt(n6) : null[++n6];
                                            if (n10 != 95 && n10 != 94) {
                                                j2.void_e((n10 &= 0xFF) - 48);
                                            }
                                            break block22;
                                        }
                                        if (n10 <= 32) break block23;
                                        n9 = j2.l(n10);
                                        break block24;
                                    }
                                    if (n10 != 32) break block25;
                                    n4 += j2.i();
                                    break block22;
                                }
                                if (n10 != 10) break block26;
                                n4 = n2;
                                n3 += j2.f() + j2.g();
                                break block22;
                            }
                            if (n10 != 1) break block27;
                            char c2 = bl3 ? string.charAt(n6) : null[++n6];
                            n10 = c2;
                            if (c2 < j2.var_int_d) {
                                j2.void_e(n10);
                            }
                            if (n10 == 255) {
                                j2.B = var_int_k;
                            }
                            break block22;
                        }
                        if (n10 != 2) break block22;
                        ++n6;
                        n9 = bl3 ? (int)string.charAt(n6) : null[n6];
                    }
                    n10 = n9;
                    j2.b(graphics, n10, n4, n3, 0);
                    n4 += j2.m(n10) + j2.j();
                }
                ++n6;
            }
            if (bl) {
                j2.B = var_int_k;
            }
        }
    }

    final void b(Graphics graphics, String string, int n2, int n3, int n4) {
        int n5 = string.length();
        boolean bl = false;
        j j2 = this;
        int n6 = 2;
        for (int i2 = 0; i2 < n5; ++i2) {
            if (string.charAt(i2) != '\n') continue;
            ++n6;
        }
        int[] nArray = new int[n6];
        int n7 = n5;
        int[] nArray2 = nArray;
        n5 = 10;
        int n8 = n7;
        n6 = 0;
        String string2 = string;
        int n9 = 0;
        nArray2[0] = n6 - 1;
        while (n6 < n8) {
            if (string2.charAt(n6) == '\n') {
                nArray2[++n9] = n6;
            }
            ++n6;
        }
        nArray2[++n9] = n8;
        n6 = n9;
        int n10 = j2.f() + j2.g();
        if ((n4 & 0x20) != 0) {
            n3 -= n10 * (n6 - 1);
        } else if ((n4 & 2) != 0) {
            n3 -= n10 * (n6 - 1) >> 1;
        }
        for (n8 = 0; n8 < n6; ++n8) {
            var_int_s = nArray[n8] + 1;
            var_int_t = nArray[n8 + 1];
            j2.a(graphics, string, n2, n3 + n8 * n10, n4, false);
        }
        var_int_s = -1;
        var_int_t = -1;
    }

    private final int m(int n2) {
        if (this.var_int_r >= 0) {
            return this.f(n2, 0) * this.var_int_r >> 8;
        }
        return this.f(n2, 0);
    }

    public final void void_e(int n2) {
        if (n2 < this.var_int_d && n2 >= 0) {
            this.B = n2;
            return;
        }
    }

    final int h() {
        return this.B;
    }

    final void void_c(int n2, int n3) {
        int n4 = this.var_boolean_k;
        int n5 = this.var_boolean_j;
        n3 = 127;
        n2 = 0;
        int n6 = this.var_int_arr_arr_a[n2].length;
        if (n4 != 0) {
            for (n5 = n6 - 1; n5 >= 0; --n5) {
                n4 = this.var_int_arr_arr_a[n2][n5] >>> 24;
                n4 = n4 * n3 >> 8;
                n4 = (n4 & 0xFF) << 24;
                this.var_int_arr_arr_a[n2][n5] = n4 | this.var_int_arr_arr_a[n2][n5] & 0xFFFFFF;
            }
            return;
        }
        if (n5 != 0) {
            n3 = (n3 & 0xFF) << 24;
            for (n5 = n6 - 1; n5 >= 0; --n5) {
                if ((this.var_int_arr_arr_a[n2][n5] & 0xFFFFFF) == 0xFF00FF || this.var_int_arr_arr_a[n2][n5] >> 24 == 0) continue;
                this.var_int_arr_arr_a[n2][n5] = n3 | this.var_int_arr_arr_a[n2][n5] & 0xFFFFFF;
            }
            return;
        }
        n3 = (n3 & 0xFF) << 24;
        for (n5 = n6 - 1; n5 >= 0; --n5) {
            this.var_int_arr_arr_a[n2][n5] = n3 | this.var_int_arr_arr_a[n2][n5] & 0xFFFFFF;
        }
    }

    final void void_d(int n2, int n3) {
        this.var_boolean_j = true;
        this.var_boolean_k = true;
        for (int i2 = 0; i2 < this.var_int_arr_arr_a[n2].length; ++i2) {
            if ((this.var_int_arr_arr_a[n2][i2] & 0xFFFFFF) == 0xFF00FF || this.var_int_arr_arr_a[n2][i2] >> 24 == 0) continue;
            int[] nArray = this.var_int_arr_arr_a[n2];
            int n4 = i2;
            nArray[n4] = nArray[n4] & 0xFFFFFF;
            int[] nArray2 = this.var_int_arr_arr_a[n2];
            int n5 = i2;
            nArray2[n5] = nArray2[n5] | (this.var_int_arr_arr_a[n3][i2] & 0xFF0000) << 8;
        }
    }

    final void void_f(int n2) {
        this.void_d(n2, this.var_int_d - 1);
    }

    public final void void_e(int n2, int n3) {
        System.arraycopy(this.var_int_arr_arr_a[n2], 0, this.var_int_arr_arr_a[n3], 0, this.var_int_arr_arr_a[n2].length);
    }

    private static int a(byte[] byArray, int n2, short[] sArray, int n3, int n4, boolean bl) {
        for (n3 = 0; n3 < n4; ++n3) {
            sArray[n3] = bl ? (short)byArray[n2++] : (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
        }
        return n2;
    }

    static final int[] a(int[] nArray, int n2, int n3, int n4) {
        int[] nArray2 = nArray;
        nArray = null;
        nArray = nArray2;
        if ((n4 & 7) == 0) {
            return nArray;
        }
        int[] nArray3 = j.a(nArray, n2, n3);
        int n5 = 0;
        int n6 = 0;
        switch (n4 & 7) {
            case 1: {
                n5 = n2 * n3;
                n6 = n2 * (n3 - 1);
                int n7 = n3;
                while (--n7 >= 0) {
                    n4 = n2;
                    while (--n4 >= 0) {
                        nArray3[--n5] = nArray[n6++];
                    }
                    n6 -= n2 << 1;
                }
                break;
            }
            case 2: {
                n5 = (n3 - 1) * n2;
                int n8 = n3;
                while (--n8 >= 0) {
                    System.arraycopy(nArray, n6, nArray3, n5, n2);
                    n5 -= n2;
                    n6 += n2;
                }
                break;
            }
            case 3: {
                n6 = n2 * n3 - 1;
                while (n6 >= 0) {
                    nArray3[n5++] = nArray[n6--];
                }
                break;
            }
            case 4: {
                n5 = n2 * n3;
                int n9 = n3;
                while (--n9 >= 0) {
                    n6 = n9;
                    n4 = n2;
                    while (--n4 >= 0) {
                        nArray3[--n5] = nArray[n6];
                        n6 += n3;
                    }
                }
                break;
            }
            case 5: {
                n5 = n2 * n3;
                int n10 = n3;
                while (--n10 >= 0) {
                    n6 = n3 - 1 - n10;
                    n4 = n2;
                    while (--n4 >= 0) {
                        nArray3[--n5] = nArray[n6];
                        n6 += n3;
                    }
                }
                break;
            }
            case 6: {
                n5 = n2 * n3;
                int n11 = n5 - 1;
                int n12 = n3;
                while (--n12 >= 0) {
                    n6 = n11--;
                    n4 = n2;
                    while (--n4 >= 0) {
                        nArray3[--n5] = nArray[n6];
                        n6 -= n3;
                    }
                }
                break;
            }
            case 7: {
                n5 = n2 * n3;
                int n13 = n5 - n3;
                int n14 = n3;
                while (--n14 >= 0) {
                    n6 = n13++;
                    n4 = n2;
                    while (--n4 >= 0) {
                        nArray3[--n5] = nArray[n6];
                        n6 -= n3;
                    }
                }
                break;
            }
        }
        return nArray3;
    }

    static final int[] a(int[] nArray, int n2, int n3) {
        int[] nArray2 = j.a(null);
        if (nArray2 == nArray) {
            nArray2 = new int[n2 * n3];
        }
        return nArray2;
    }

    static {
        var_byte_arr_a = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        var_byte_arr_b = new byte[]{73, 72, 68, 82};
        var_byte_arr_d = new byte[]{80, 76, 84, 69};
        var_byte_arr_e = new byte[]{116, 82, 78, 83};
        var_byte_arr_f = new byte[]{73, 68, 65, 84};
        byte[] byArray = new byte[]{73, 69, 78, 68};
        byte[] byArray2 = new byte[]{8, 6, 0, 0, 0};
        var_byte_arr_g = new byte[]{8, 3, 0, 0, 0};
        var_byte_arr_h = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
        var_byte_arr_i = new byte[]{120, -100, 1};
        var_int_arr_a = new int[256];
        for (int i2 = 0; i2 < 256; ++i2) {
            int n2 = i2;
            for (int i3 = 8; i3 > 0; --i3) {
                if ((n2 & 1) == 1) {
                    n2 = n2 >>> 1 ^ 0xEDB88320;
                    continue;
                }
                n2 >>>= 1;
            }
            j.var_int_arr_a[i2] = n2;
        }
        var_boolean_a = false;
        var_boolean_c = false;
        var_int_a = 0;
        var_int_g = 0;
        var_boolean_d = false;
        var_int_arr_f = null;
        var_int_s = -1;
        var_int_t = -1;
        var_int_u = -1;
        var_int_v = -1;
        var_int_w = -1;
        var_int_x = 0;
        var_int_e = 640;
        var_int_f = 360;
        F = 0;
        var_int_arr_c = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
        var_int_arr_j = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
        var_int_arr_k = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
        var_int_arr_l = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
        var_int_arr_o = new int[4];
        var_boolean_m = true;
        var_boolean_b = false;
        var_char_a = (char)124;
    }
}

