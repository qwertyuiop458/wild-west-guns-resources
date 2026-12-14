/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class l
extends g {
    int var_int_e = -1;
    private int var_int_a = -1;
    int var_int_f;
    short var_short_b = (short)100;
    short var_short_c = (short)100;
    short var_short_d = 0;
    int var_int_g;
    int h;
    int i = 100;
    l var_l_c;
    int j;
    int k;
    short[][] var_short_arr_arr_b;
    private int var_int_b = -1;
    static int l;
    i var_i_a = null;
    byte var_byte_b = 0;
    public int m;
    Object var_java_lang_Object_a = null;
    byte var_byte_c = 0;
    static int n;
    static int o;
    private static boolean var_boolean_a;
    boolean var_boolean_e = false;
    private h var_h_e;
    static h var_h_b;
    static h var_h_c;
    static h var_h_d;
    static l var_l_d;
    private g var_g_a = null;
    static l var_l_e;
    private static int[] var_int_arr_e;
    private byte var_byte_d = 1;
    private static boolean var_boolean_b;
    private static int var_int_c;
    private boolean var_boolean_c = false;
    private static int[] var_int_arr_f;
    private static int[] var_int_arr_g;
    l var_l_f = null;
    private long var_long_a = 0L;
    private boolean var_boolean_f = true;
    private static short[][] var_short_arr_arr_a;
    private static short[][] var_short_arr_arr_c;
    private static short[][] var_short_arr_arr_d;
    private static short[][] var_short_arr_arr_e;
    private static short[][] var_short_arr_arr_f;
    private static boolean var_boolean_g;
    static int p;
    static int q;

    final void void_d(int n2, int n3) {
        if (this.boolean_a(p.int_e(p.int_e(n2 - this.s, n3 - this.t))) && this.var_int_b != -1) {
            this.void_q();
        }
    }

    final int int_b(int n2) {
        return this.int_c(this.v, n2);
    }

    private int int_c(int n2, int n3) {
        n2 += n3 >> 1;
        n2 = e.int_d(this.int_e() + n2, 0, 360);
        return n2 / n3;
    }

    final int int_a(int n2, int n3) {
        n2 += 22;
        n2 = e.int_d(this.int_e() + n2, 0, 360);
        return n2 / 45;
    }

    private int int_e() {
        switch (this.x) {
            case 11: {
                return -45;
            }
        }
        return 0;
    }

    final void void_d(int n2) {
        this.boolean_a(this.int_b(n2) * n2);
    }

    private boolean boolean_a() {
        return !(this.var_int_b != -1 && this.int_c(4) != -1);
    }

    final void void_q() {
        this.void_e(this.int_c(1));
    }

    final void void_e(int n2) {
        this.b(n2, this.boolean_a() ? -1 : 1, false);
    }

    final boolean boolean_h() {
        return 1008 == this.var_int_e || 1009 == this.var_int_e || 1010 == this.var_int_e;
    }

    final boolean boolean_i() {
        return this.var_int_e == 1013 || this.var_int_e == 1014 || this.var_int_e == 1015;
    }

    /*
     * Unable to fully structure code
     */
    private void b(int var1_1, int var2_2, boolean var3_3) {
        if (this.var_h_a == null) {
            return;
        }
        var4_4 = 90;
        var5_5 = this.v;
        block0 : switch (this.x) {
            case 5: {
                var4_4 = 45;
                if (this.var_int_e != 1010 && this.var_int_e != 1009 && this.var_int_e != 1008 && this.var_g_a != null) {
                    this.var_g_a.a(16 + this.int_b(45), -1, false);
                }
                if (!(this.var_l_c instanceof n)) break;
                ((n)this.var_l_c).c(var2_2, false);
                break;
            }
            case 21: {
                var4_4 = 45;
                break;
            }
            case 2: 
            case 3: 
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                var6_7 = (n)this;
                if (!var6_7.boolean_D()) ** GOTO lbl55
                var1_1 = 8;
                if (this.var_int_g != 0) break;
                var5_6 = this;
                var6_8 = (var5_6.s < 0 ? -(-var5_6.s >> 8) : var5_6.s >> 8) / 30;
                var7_9 = (var5_6.t < 0 ? -(-var5_6.t >> 8) : var5_6.t >> 8) / 30;
                var8_10 = false;
                var9_11 = 0;
                for (var10_12 = var6_8 - 1; var10_12 <= var6_8 + 1; ++var10_12) {
                    for (var11_13 = var7_9 - 1; var11_13 <= var7_9 + 1; ++var11_13) {
                        if (var10_12 != var6_8 && var11_13 != var7_9) continue;
                        if (e.int_c(var10_12, var11_13) == 21) {
                            var8_10 = true;
                            break;
                        }
                        ++var9_11;
                    }
                    if (var8_10) break;
                }
                var10_12 = var5_6.v;
                if (!var8_10) ** GOTO lbl-1000
                switch (var9_11) {
                    case 0: {
                        v0 = 180;
                        break;
                    }
                    case 1: {
                        v0 = 270;
                        break;
                    }
                    case 2: {
                        v0 = 90;
                        break;
                    }
                    case 3: {
                        v0 = 0;
                        break;
                    }
                    default: lbl-1000:
                    // 2 sources

                    {
                        v0 = var10_12;
                    }
                }
                var5_5 = v0;
                break;
lbl55:
                // 1 sources

                if (var6_7.j != null) {
                    var6_7.c(var2_2, var3_3);
                    return;
                }
                if (var6_7.boolean_B()) {
                    var1_1 = var6_7.int_j(var1_1);
                }
                switch (this.var_int_e) {
                    case 1010: 
                    case 1011: 
                    case 1046: {
                        var4_4 = 360;
                        break block0;
                    }
                    case 1026: 
                    case 1043: {
                        var4_4 = 45;
                        break block0;
                    }
                    case 1001: 
                    case 1002: 
                    case 1004: 
                    case 1012: 
                    case 1013: 
                    case 1014: 
                    case 1015: 
                    case 1018: 
                    case 1027: 
                    case 1028: 
                    case 1029: 
                    case 1032: {
                        var4_4 = 45;
                        break block0;
                    }
                    case 1024: 
                    case 1025: 
                    case 1037: 
                    case 1038: 
                    case 1039: 
                    case 1040: {
                        var4_4 = 45;
                        break block0;
                    }
                    case 1050: 
                    case 1052: 
                    case 1053: 
                    case 1054: 
                    case 1055: 
                    case 1056: {
                        var4_4 = 180;
                        break block0;
                    }
                }
                var4_4 = 90;
                break;
            }
            case 11: 
            case 37: {
                var4_4 = 90;
                break;
            }
            default: {
                var4_4 = 360;
            }
        }
        this.var_h_a.var_int_c = this.w & 3;
        this.a(var1_1 + this.int_c(var5_5, var4_4), var2_2, var3_3);
    }

    public final void void_n() {
        if (this.var_h_a == null) {
            return;
        }
        int n2 = 360;
        switch (this.x) {
            case 5: {
                if (this.var_h_a.int_a() >= 168 && this.var_h_a.int_a() <= 171 && this.var_g_a != null) {
                    this.var_g_a.void_b(66 + (171 - this.var_h_a.int_a() - 1) % 4, -1);
                }
            }
            case 21: {
                n2 = 45;
                break;
            }
            case 2: 
            case 3: 
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                n2 = 90;
            }
        }
        this.v = e.int_d(this.var_h_a.int_a() * n2, 0, 360);
    }

    public final boolean boolean_d() {
        switch (this.x) {
            case 100: 
            case 101: 
            case 102: 
            case 104: {
                return false;
            }
            case 12: {
                return this.var_short_arr_a[11] == 5;
            }
            case 1001: {
                switch (this.var_short_arr_a[4]) {
                    case 1: {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    final boolean boolean_j() {
        return this.var_h_a == null || this.boolean_q();
    }

    final boolean boolean_a(int n2) {
        boolean bl = true;
        switch (this.x) {
            case 5: {
                int n3 = n2;
                l l2 = this;
                boolean bl2 = m.boolean_f(l2.v);
                boolean bl3 = m.boolean_f(n3);
                bl2 = !bl2 && bl3 || bl2 && !bl3;
                bl3 = true;
                if (bl2) {
                    l2.int_arr_a(l2.s, l2.t, n3, m.b);
                    if (l2.boolean_a(m.b)) {
                        bl3 = false;
                    }
                }
                bl = bl3;
            }
        }
        if (bl) {
            this.v = n2;
            if (this.x == 5 && this.var_l_c instanceof n) {
                this.var_l_c.v = this.v;
            }
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    final void void_r() {
        block28: {
            if (this.boolean_b(32)) {
                return;
            }
            if (this instanceof n && ((n)this).j != null) {
                return;
            }
            l.n = this.s;
            l.o = this.t;
            if (this.var_int_g != 0 || this.h != 0) {
                this.var_int_g += this.h;
                if (this.i < 100) {
                    this.var_int_g = this.var_int_g * this.i / 100;
                }
                l.n = this.int_d(this.var_int_g);
                l.o = this.int_e(this.var_int_g);
            }
            var1_1 = 0;
            if (this.x == 2 || this.x == 5 && this.boolean_f() || e.var_c_a.var_n_a != null && this.r == e.var_c_a.var_n_a.r) {
                var1_1 = 1;
            }
            if (var1_1 != 0) {
                var4_2 = l.o;
                var3_3 = l.n;
                var2_4 = this;
                v0 = new int[4];
                var5_5 = v0;
                v0[0] = var2_4.var_int_arr_a[0] + var3_3 - var2_4.s;
                var5_5[1] = var2_4.var_int_arr_a[1] + var4_2 - var2_4.t;
                var5_5[2] = var2_4.var_int_arr_a[2] + var3_3 - var2_4.s;
                var5_5[3] = var2_4.var_int_arr_a[3] + var4_2 - var2_4.t;
                l.var_boolean_a = e.a(var2_4.var_int_arr_a, e.var_int_arr_b);
            }
            if (this.var_int_g == 0 || !this.boolean_b(16) || var1_1 != 0 && this.var_int_e == 1009) break block28;
            if (this.var_boolean_e) {
                if (e.a(l.n - this.s + this.var_int_arr_a[0], l.o - this.t + this.var_int_arr_a[1], e.var_int_arr_b) == false && this.boolean_b((l.n - this.s + this.var_int_arr_a[0] < 0 ? -(-(l.n - this.s + this.var_int_arr_a[0]) >> 8) : l.n - this.s + this.var_int_arr_a[0] >> 8) / 30, (l.o - this.t + this.var_int_arr_a[1] < 0 ? -(-(l.o - this.t + this.var_int_arr_a[1]) >> 8) : l.o - this.t + this.var_int_arr_a[1] >> 8) / 30) != false || e.a(l.n - this.s + this.var_int_arr_a[0], l.o - this.t + this.var_int_arr_a[3], e.var_int_arr_b) == false && this.boolean_b((l.n - this.s + this.var_int_arr_a[0] < 0 ? -(-(l.n - this.s + this.var_int_arr_a[0]) >> 8) : l.n - this.s + this.var_int_arr_a[0] >> 8) / 30, (l.o - this.t + this.var_int_arr_a[3] < 0 ? -(-(l.o - this.t + this.var_int_arr_a[3]) >> 8) : l.o - this.t + this.var_int_arr_a[3] >> 8) / 30) != false || e.a(l.n - this.s + this.var_int_arr_a[2], l.o - this.t + this.var_int_arr_a[1], e.var_int_arr_b) == false && this.boolean_b((l.n - this.s + this.var_int_arr_a[2] < 0 ? -(-(l.n - this.s + this.var_int_arr_a[2]) >> 8) : l.n - this.s + this.var_int_arr_a[2] >> 8) / 30, (l.o - this.t + this.var_int_arr_a[1] < 0 ? -(-(l.o - this.t + this.var_int_arr_a[1]) >> 8) : l.o - this.t + this.var_int_arr_a[1] >> 8) / 30) != false || !e.a(l.n - this.s + this.var_int_arr_a[2], l.o - this.t + this.var_int_arr_a[3], e.var_int_arr_b) && this.boolean_b((l.n - this.s + this.var_int_arr_a[2] < 0 ? -(-(l.n - this.s + this.var_int_arr_a[2]) >> 8) : l.n - this.s + this.var_int_arr_a[2] >> 8) / 30, (l.o - this.t + this.var_int_arr_a[3] < 0 ? -(-(l.o - this.t + this.var_int_arr_a[3]) >> 8) : l.o - this.t + this.var_int_arr_a[3] >> 8) / 30)) {
                    l.n = this.s;
                    l.o = this.t;
                }
            } else {
                var2_4 = this;
                var3_3 = var2_4 instanceof n != false && var2_4.var_int_e == 1035 ? 1 : 0;
                if (var3_3 == 0) {
                    var2_4 = this;
                    var3_3 = var2_4.int_f();
                    var4_2 = (var3_3 & 1) != 0 ? 1 : 0;
                    v1 = var5_6 = (var3_3 & 2) != 0;
                    if (!(var4_2 == 0 && l.n != var2_4.s || !var5_6 && l.o != var2_4.t)) {
                        var2_4.boolean_z();
                    }
                    if (var4_2 != 0 || var5_6) {
                        if (var2_4.x == 5 && var2_4.var_l_c instanceof c && (double)var2_4.var_int_g >= (double)var2_4.var_short_arr_a[10] * 1.5 && !((n)var2_4.var_l_c).boolean_N()) {
                            var2_4.h = 0;
                            var2_4.var_int_g = 0;
                            var2_4.void_f(1013);
                            e.void_e(41);
                        }
                        if (!e.boolean_d()) {
                            var2_4.var_int_g = 0;
                        }
                        var2_4.void_b(17);
                    }
                }
            }
            var2_4 = this;
            if (!e.boolean_b()) ** GOTO lbl-1000
            switch (var2_4.x) {
                case 2: {
                    if (((n)var2_4).j == null) {
                        v2 = true;
                        break;
                    }
                    v2 = false;
                    break;
                }
                case 5: {
                    v2 = true;
                    break;
                }
                default: lbl-1000:
                // 2 sources

                {
                    v2 = false;
                }
            }
            if (v2 && this.boolean_b() && this instanceof c) {
                this.boolean_z();
                this.boolean_b();
            }
        }
        if (this.s != l.n || this.t != l.o) {
            if (var1_1 != 0) {
                var1_1 = this.x == 5 && this.var_int_e == 1006 ? 1 : 0;
                if (var1_1 == 0) {
                    this.u = this.boolean_d(l.n, l.o) != false ? 25600 : 0;
                }
                this.var_boolean_e = l.var_boolean_a;
            }
            v3 = var1_1 = this.x == 5 ? 23040 : 19200;
            if (l.o < var1_1) {
                l.o = var1_1;
            }
            this.void_a(l.n, l.o);
            if (this instanceof c) {
                e.var_boolean_t = false;
                return;
            }
        } else if (this.var_int_g != 0) {
            this.void_b(17);
            if (this instanceof c) {
                e.var_boolean_t = true;
            }
        }
    }

    final boolean boolean_a(int n2, int n3) {
        if (e.var_c_a.j != null && e.var_c_a.j.var_boolean_e && l.boolean_c(n2, n3)) {
            return false;
        }
        this.a(n2, n3, m.b);
        if (m.b != null) {
            n2 = m.b[0] < 0 ? -(-m.b[0] >> 8) : m.b[0] >> 8;
            n3 = m.b[1] < 0 ? -(-m.b[1] >> 8) : m.b[1] >> 8;
            int n4 = m.b[2] < 0 ? -(-m.b[2] >> 8) : m.b[2] >> 8;
            int n5 = m.b[3] < 0 ? -(-m.b[3] >> 8) : m.b[3] >> 8;
            return this.boolean_b(n2 /= 30, n3 /= 30) || this.boolean_b(n4 /= 30, n3) || this.boolean_b(n4, n5 /= 30) || this.boolean_b(n2, n5);
        }
        return true;
    }

    private int int_f() {
        int n2;
        int n3;
        int n4 = 0;
        if (this.v < 0 || this.v >= 360) {
            this.v = e.int_d(this.v, 0, 360);
        }
        int n5 = this.v < 90 || this.v > 270 ? 1 : 0;
        int n6 = this.v > 90 && this.v < 270 ? 1 : 0;
        int n7 = this.v > 180 ? 1 : 0;
        int n8 = this.v < 180 && this.v > 0 ? 1 : 0;
        int n9 = (this.var_int_arr_a[0] < 0 ? -(-this.var_int_arr_a[0] >> 8) : this.var_int_arr_a[0] >> 8) / 30;
        int n10 = (this.var_int_arr_a[1] < 0 ? -(-this.var_int_arr_a[1] >> 8) : this.var_int_arr_a[1] >> 8) / 30;
        int n11 = (this.var_int_arr_a[2] < 0 ? -(-this.var_int_arr_a[2] >> 8) : this.var_int_arr_a[2] >> 8) / 30;
        int n12 = (this.var_int_arr_a[3] < 0 ? -(-this.var_int_arr_a[3] >> 8) : this.var_int_arr_a[3] >> 8) / 30;
        int n13 = this.var_int_arr_a[2] - this.s;
        int n14 = this.var_int_arr_a[3] - this.t;
        if (n6 != 0 || n5 != 0) {
            if (this.var_int_g < 0) {
                n3 = n6;
                n6 = n5;
                n5 = n3;
            }
            n3 = n6 != 0 ? n9 - 1 : n11 + 1;
            for (n2 = n10; n2 <= n12; ++n2) {
                if (!this.boolean_b(n3, n2)) continue;
                if (n6 != 0) {
                    if (this.s - (n13 = ((n3 + 1) * 30 << 8) + n13) < 256) {
                        n4 = 1;
                        break;
                    }
                    if (n >= n13) break;
                    n = n13;
                    break;
                }
                if ((n13 = (n3 * 30 << 8) - n13 - 256) - this.s < 256) {
                    n4 = 1;
                    break;
                }
                if (n <= n13) break;
                n = n13;
                break;
            }
        }
        if (n7 != 0 || n8 != 0) {
            if (this.var_int_g < 0) {
                n3 = n7;
                n7 = n8;
                n8 = n3;
            }
            n2 = n7 != 0 ? n10 - 1 : n12 + 1;
            for (n3 = n9; n3 <= n11; ++n3) {
                if (!this.boolean_b(n3, n2)) continue;
                if (n7 != 0) {
                    n13 = ((n2 + 1) * 30 << 8) + n14;
                    if (this.t - n13 < 256) {
                        n4 |= 2;
                        break;
                    }
                    if (o >= n13) break;
                    o = n13;
                    break;
                }
                n13 = (n2 * 30 << 8) - n14 - 256;
                if (n13 - this.t < 256) {
                    n4 |= 2;
                    break;
                }
                if (o <= n13) break;
                o = n13;
                break;
            }
        }
        if (!(n4 != 0 || n6 == 0 && n5 == 0 || n7 == 0 && n8 == 0)) {
            this.a(n, o, m.b);
            if (this.boolean_a(m.b)) {
                n4 |= 3;
            }
        }
        if (n4 & true) {
            n = this.s;
        }
        if ((n4 & 2) != 0) {
            o = this.t;
        }
        return n4;
    }

    public final boolean boolean_a(int[] nArray) {
        int n2 = (nArray[0] < 0 ? -(-nArray[0] >> 8) : nArray[0] >> 8) / 30;
        int n3 = (nArray[1] < 0 ? -(-nArray[1] >> 8) : nArray[1] >> 8) / 30;
        int n4 = (nArray[2] < 0 ? -(-nArray[2] >> 8) : nArray[2] >> 8) / 30;
        int n5 = (nArray[3] < 0 ? -(-nArray[3] >> 8) : nArray[3] >> 8) / 30;
        while (n2 <= n4) {
            for (int i2 = n3; i2 <= n5; ++i2) {
                if (!this.boolean_b(n2, i2)) continue;
                return true;
            }
            ++n2;
        }
        return false;
    }

    public final boolean boolean_b(int n2, int n3) {
        int n4 = 0;
        switch (this.x) {
            case 5: {
                if (this.var_int_e != 1006) break;
                n4 = 1;
                break;
            }
            default: {
                if (!(this instanceof n) || this.var_int_e != 1035) break;
                n4 = 1;
            }
        }
        return this.boolean_b(n2, n3, n4);
    }

    private boolean boolean_b(int n2, int n3, int n4) {
        if ((n2 = e.int_b(n2, n3)) == 254) {
            return true;
        }
        n3 = (byte)(n2 == 255 ? n2 : n2 & 0x3F);
        byte by = (byte)(n2 == 255 ? n2 : (n2 & 0xFF) >> 6);
        boolean bl = false;
        switch (n4) {
            case 6: {
                break;
            }
            case 1: {
                bl = n3 == 20;
                break;
            }
            case 3: {
                bl = n3 != 17;
                break;
            }
            case 4: {
                bl = n3 == 17;
                break;
            }
            case 7: {
                bl = by != this.var_byte_a || n3 == 20;
                break;
            }
            case 5: {
                bl = n3 != 21;
                break;
            }
            case 2: {
                bl = n3 == 20 || n3 == 21;
                break;
            }
            default: {
                bl = n3 < 16 ? this.var_byte_c != 22 && by != this.var_byte_a : n2 == 255 || n3 == 20 || n3 == 21;
            }
        }
        return bl;
    }

    static boolean boolean_c(int n2, int n3) {
        return e.a(n2, n3, e.var_int_arr_b);
    }

    final boolean boolean_d(int n2, int n3) {
        l[] lArray = e.var_l_arr_a;
        int n4 = e.var_int_x;
        boolean bl = false;
        super.int_arr_a();
        int[] nArray = new int[4];
        int[] nArray2 = nArray;
        nArray[0] = this.var_int_arr_a[0] + n2 - this.s;
        nArray2[1] = this.var_int_arr_a[1] + n3 - this.t;
        nArray2[2] = this.var_int_arr_a[2] + n2 - this.s;
        nArray2[3] = this.var_int_arr_a[3] + n3 - this.t;
        for (n3 = 0; n3 < n4; ++n3) {
            l l2 = lArray[n3];
            if (l2.x != 30 || l2.var_byte_a != this.var_byte_a || !e.a(nArray2, l2.var_int_arr_a)) continue;
            bl = true;
            break;
        }
        return bl;
    }

    final boolean boolean_e(int n2, int n3) {
        n = n2;
        o = n3;
        return this.boolean_b();
    }

    private boolean boolean_b() {
        boolean bl = false;
        Object object = e.var_l_arr_b;
        int n2 = e.var_int_y;
        this.a(n, o, m.b);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            l l2 = object[i2];
            if (l2 == this || l2 == this.var_l_c || l2.boolean_b(8) || this.var_l_c instanceof c && e.var_c_a.var_n_a == l2 || l2.boolean_o() || this.var_byte_a != l2.var_byte_a || l2.x == 3 || l2.x == 30 || l2.x == 22 || l2.x == 19 || l2.x == 13 || l2.x == 31 || e.a(this.var_int_arr_a, l2.var_int_arr_a) || !e.a(m.b, l2.var_int_arr_a)) continue;
            object = l2;
            l2 = this;
            n2 = 1;
            i2 = object instanceof n;
            boolean bl2 = l2.var_l_c instanceof c;
            if (((l)object).boolean_o()) {
                n3 = 0;
            } else {
                switch (l2.x) {
                    case 5: {
                        if (i2 != 0 || l2.var_int_e == 1006) {
                            n2 = 0;
                        }
                        if (i2 != 0) {
                            n n4 = (n)object;
                            if (n4.j == null) {
                                if (!(l2.var_l_c instanceof n) && l2 == e.var_l_c && n4 instanceof c) {
                                    n2 = 1;
                                    break;
                                }
                                super.void_b(l2);
                            }
                        } else if (((m)object).x == 5) {
                            int n5 = n2 = bl2 || ((l)object).var_l_c instanceof c ? 1 : 0;
                        }
                        if (((m)object).x != 11) break;
                        super.void_b(l2);
                        n2 = 0;
                    }
                }
                n3 = n2;
            }
            if (n3 == 0) break;
            n = this.s;
            o = this.t;
            bl = true;
            break;
        }
        return bl;
    }

    final void void_f(int n2) {
        this.var_int_a = -1;
        this.m(n2);
        if (this.var_int_b != -1) {
            n2 = this.boolean_a() ? -1 : 1;
            int n3 = this.int_c(1);
            if (n3 == -2) {
                this.w |= 8;
            } else if (n3 == -3) {
                this.w &= 0xFFFFFFF7;
            } else if (n3 != -4 && n3 != -1) {
                int n4 = n2;
                l l2 = this;
                l2.b(n3, n4, true);
            }
        }
        if (this.var_int_e == -2) {
            this.d(true);
            return;
        }
        this.int_arr_a();
    }

    public final void void_a(m m2) {
        if (m2 != null) {
            this.void_a(m2.s, m2.t, m2.u);
        }
    }

    public final void void_e(int n2, int n3) {
        this.void_a(n2, n3, this.u);
    }

    public final void void_a(int n2, int n3, int n4) {
        this.j = n2;
        this.k = n3;
        this.void_d(this.j, this.k);
        if (this.var_int_e != 2) {
            this.void_f(2);
        }
    }

    public final void void_b(m m2) {
        if (m2 != null) {
            int n2 = m2.t;
            int n3 = m2.s;
            this.void_d(n3, n2);
        }
    }

    public final void void_f(int n2, int n3) {
        this.void_d(n2, n3);
    }

    public final void c(m m2) {
        int n2 = p.int_e(p.int_e(m2.s - this.s, m2.t - this.t));
        this.v = e.int_d(n2 + 180, 0, 360);
        if (this.var_int_b != -1) {
            this.void_q();
        }
    }

    public final void void_s() {
        this.v = p.int_d(0, 360);
        if (this.var_int_b != -1) {
            this.void_q();
        }
    }

    final void void_g(int n2) {
        n2 *= 30;
        n2 = p.int_d(n2 >> 1, n2) << 8;
        this.v = p.int_d(0, 360);
        int n3 = this.int_d(n2);
        n2 = this.int_e(n2);
        this.void_e(n3, n2);
    }

    private boolean boolean_z() {
        switch (this.x) {
            case 5: 
            case 11: {
                return this.boolean_k();
            }
            case 2: 
            case 20: {
                return this.boolean_k();
            }
        }
        return false;
    }

    boolean boolean_k() {
        int n2 = this.v;
        this.v = e.int_d(this.v - 90, 0, 360);
        this.var_int_g >>= 1;
        this.s = n;
        this.t = o;
        n = this.int_d(this.var_int_g);
        o = this.int_e(this.var_int_g);
        boolean bl = this.int_f() == 0;
        this.v = n2;
        return bl;
    }

    public final void void_k() {
        this.m(this.var_int_e);
        super.void_k();
        if (this.var_short_arr_arr_b != null) {
            this.void_f(0);
        }
    }

    private void void_b(l l2) {
        if (this.var_int_e == 18) {
            this.var_int_g = 0;
            this.void_q();
        } else {
            this.void_f(18);
        }
        this.a(l2, 1013, 0, 0, 0);
    }

    public final void void_j() {
        switch (this.x) {
            case 1001: {
                l l2 = this;
                switch (l2.var_short_arr_a[4]) {
                    case 2: {
                        l2.m = l2.var_short_arr_a[5];
                        l2.var_short_arr_arr_b = o.h;
                        break;
                    }
                    case 1: {
                        l2.a((int)l2.var_short_arr_a[3], 1, true);
                    }
                }
                break;
            }
            case 33: {
                break;
            }
            case 7: {
                break;
            }
            case 19: {
                l l3 = this;
                l3.void_f(0);
                if (l3.var_h_a.int_a() != 54 || e.var_c_a.A != 1) break;
                l3.var_h_a.void_b(141, 1);
                break;
            }
            case 5: {
                this.void_D();
                break;
            }
            case 2: {
                ((c)this).void_c();
                break;
            }
            case 18: {
                ((n)this).aa();
                break;
            }
            case 20: {
                ((n)this).ac();
                break;
            }
            case 3: {
                ((n)this).Y();
                break;
            }
            case 9: {
                ((n)this).Z();
                break;
            }
            case 34: {
                ((n)this).af();
                break;
            }
            case 11: {
                l l4 = this;
                this.var_short_arr_arr_b = new short[o.g.length][o.g[0].length];
                for (int i2 = 0; i2 < l4.var_short_arr_arr_b.length; ++i2) {
                    System.arraycopy(o.g[i2], 0, l4.var_short_arr_arr_b[i2], 0, o.g[i2].length);
                }
                l4.var_short_c = l4.var_short_b = l4.var_short_arr_a[11];
                l4.var_short_d = l4.var_short_arr_a[14];
                l4.void_f();
                l4.var_short_arr_arr_b[l4.int_h((int)1)][3] = l4.var_short_arr_a[16];
                l4.var_short_arr_arr_b[l4.int_h((int)2)][3] = l4.var_short_arr_a[16];
                l4.var_short_arr_arr_b[l4.int_h((int)1002)][3] = l4.var_short_arr_a[16];
                l4.void_f(0);
                l4.var_l_f = null;
                l4.var_java_lang_Object_a = null;
                l4.var_long_a = 0L;
                l4.var_boolean_f = true;
                break;
            }
            case 12: {
                l l5 = this;
                this.u = 25600;
                break;
            }
            case 100: {
                l l6 = this;
                this.var_short_arr_arr_b = o.i;
                l6.void_f(0);
                break;
            }
            case 104: {
                break;
            }
            case 101: {
                l l7 = this;
                this.m = Math.max(l7.var_short_arr_a[1] / 30, 1);
                break;
            }
            case 13: {
                l l8 = this;
                this.var_short_b = l8.var_short_c = l8.var_short_arr_a[5];
                e.void_a(l8);
                break;
            }
            case 22: {
                l l9 = this;
                m m2 = e.m_a(l9.var_short_arr_a[4]);
                if (m2 instanceof l) {
                    l9.var_l_c = (l)m2;
                }
                if (l9.boolean_b(8)) {
                    l9.l(8192);
                    break;
                }
                l9.void_f(0);
                break;
            }
            case 27: 
            case 32: {
                l l10 = this;
                this.var_short_arr_arr_b = o.p;
                break;
            }
            case 28: {
                l l11 = this;
                this.var_short_b = l11.var_short_c = l11.var_short_arr_a[7];
                l11.var_short_d = (short)1000;
                l11.void_f(0);
                break;
            }
            case 30: {
                l l12 = this;
                this.var_byte_a = (byte)l12.var_short_arr_a[4];
                l12.u = l12.var_byte_a << 8;
                l12.void_f(0);
                break;
            }
            case 31: {
                l l13 = this;
                this.var_short_arr_arr_b = o.q;
                break;
            }
            case 37: {
                l l14 = this;
                this.var_short_arr_arr_b = o.s;
            }
        }
        if (this instanceof n && ((n)(this = (n)this)).boolean_J()) {
            ((n)this).boolean_I();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void a_() {
        var1_3 = this;
        var2_4 = false;
        l.l = (p.c_ - var1_3.var_int_f) * a.f;
        if (var1_3.var_int_b != -1 && var1_3.int_c(2) != 0) {
            if (l.l >= var1_3.int_c(2)) {
                var2_4 = true;
            } else if (var1_3.int_c(2) == 32767 && var1_3.var_int_g == 0) {
                var2_4 = true;
            }
        } else if (var1_3.var_h_a != null && var1_3.var_h_a.boolean_a()) {
            var2_4 = true;
        }
        if (var2_4 && var1_3.var_int_a != -1) {
            var1_3.void_f(var1_3.var_int_a);
            l.l = (p.c_ - var1_3.var_int_f) * a.f;
        } else if (var2_4 && var1_3.var_int_b != -1 && var1_3.int_c(4) != -1) {
            var1_3.void_f(var1_3.int_c(4));
            l.l = (p.c_ - var1_3.var_int_f) * a.f;
        }
        if (this.boolean_b(4) && !this.boolean_f() && !this.boolean_b(8) && this.var_i_a == null) {
            e.a((m)this, 8, true);
        }
        block0 : switch (this.x) {
            case 33: {
                var1_3 = this;
                switch (var1_3.var_short_arr_a[4]) {
                    case 1: {
                        if (var1_3.b(e.var_c_a, 2) && !var1_3.boolean_b(8)) {
                            e.var_c_a.void_a((m)var1_3, 1010);
                            e.a((m)var1_3, 8, true);
                            var1_3.m = 0;
                        }
                        if (!var1_3.boolean_b(8)) break;
                        ++var1_3.m;
                        if (var1_3.m != a.e * 10) break;
                        e.a((m)var1_3, 8, false);
                    }
                }
                if (var1_3.b(e.var_c_a, 2) && !var1_3.boolean_b(8) && !(var2_5 = var1_3).boolean_b(8) && var2_5.var_h_a.int_a() != 76 && var2_5.var_h_a.int_a() != -1) {
                    c.var_l_a = var2_5;
                    e.var_c_a.void_a((m)var2_5, 1010);
                    var0_1 = (var2_5.s >> 8) - (e.var_int_M >> 8);
                    var3_19 = (var2_5.t >> 8) - (e.var_int_N >> 8);
                    e.void_m();
                    if (var2_5.var_h_a.int_a() == 20 || var2_5.var_h_a.int_a() == 100) {
                        e.void_d(49);
                    } else {
                        e.void_d(48);
                    }
                    var2_5.var_h_a = new h(e.var_j_arr_arr_a[1][4], var0_1, var3_19);
                    var2_5.var_h_a.void_b(76, 1);
                }
                if (var1_3.var_h_a.boolean_a() && var1_3.var_h_a.int_a() == 76) {
                    var1_3.void_f(-2);
                }
                switch (var1_3.var_int_e) {
                    case 0: {
                        if (l.l <= 30000) break;
                        var1_3.void_f(7);
                        break block0;
                    }
                    case 7: {
                        if (!var1_3.boolean_b(16384)) break;
                        var1_3.void_x();
                    }
                }
                return;
            }
            case 35: {
                var1_3 = this;
                if (var1_3.var_short_arr_a[4] != 7) {
                    if (e.var_c_a.var_short_arr_arr_c != null && e.var_c_a.boolean_g(2 + var1_3.var_short_arr_a[4])) {
                        if (var1_3.boolean_b(8) && !var1_3.boolean_f()) {
                            e.a((m)var1_3, 8, false);
                        }
                    } else if (!var1_3.boolean_b(8)) {
                        e.a((m)var1_3, 8, true);
                    }
                }
                switch (var1_3.var_short_arr_a[4]) {
                    case 0: 
                    case 1: 
                    case 2: 
                    case 4: 
                    case 5: 
                    case 6: 
                    case 7: {
                        if (!var1_3.b(e.var_c_a, 2) || var1_3.boolean_b(8)) break;
                        c.var_l_a = var2_6 = var1_3;
                        if (var2_6.boolean_b(8) || var2_6.var_h_a.int_a() == 76 || var2_6.var_h_a.int_a() == -1) break;
                        e.var_c_a.void_a((m)var2_6, 1012);
                        var0_2 = (var2_6.s >> 8) - (e.var_int_M >> 8);
                        var3_20 = (var2_6.t >> 8) - (e.var_int_N >> 8);
                        if (var2_6.var_short_arr_a[4] == 7) {
                            ++l.p;
                        }
                        e.void_m();
                        if (var2_6.var_h_a.int_a() == 20 || var2_6.var_h_a.int_a() == 100) {
                            e.void_d(49);
                        } else {
                            e.void_d(48);
                        }
                        var2_6.var_h_a = new h(e.var_j_arr_arr_a[1][4], var0_2, var3_20);
                        var2_6.var_h_a.void_b(76, 1);
                    }
                }
                if (var1_3.var_h_a.boolean_a() && var1_3.var_h_a.int_a() == 76) {
                    var1_3.void_f(-2);
                }
                return;
            }
            case 7: {
                var1_3 = this;
                if (var1_3.b(e.var_c_a, 2)) {
                    c.var_l_a = var2_7 = var1_3;
                    if (var2_7.var_i_a != null && var2_7.var_i_a.var_short_arr_a[8] == var2_7.var_short_arr_a[3]) {
                        this = e.java_lang_String_a(118);
                        new StringBuffer().append((String)this).append(e.java_lang_String_a(119));
                        var2_7.var_i_a.a(var2_7);
                        e.a((m)var2_7, 8, true);
                        var2_7.b(false);
                    }
                }
                return;
            }
            case 19: {
                var1_3 = this;
                if (!e.boolean_a(var1_3.var_int_arr_a) && e.var_boolean_i && e.var_int_E == -1) {
                    var1_3.void_G();
                }
                if (e.var_l_f == var1_3 && !var1_3.boolean_f()) {
                    if (e.boolean_e()) {
                        if (var1_3.boolean_b(8)) {
                            e.a((m)var1_3, 8, false);
                            e.a(e.var_m_b, 8192, false);
                        }
                    } else if (!var1_3.boolean_b(8)) {
                        e.a((m)var1_3, 8, true);
                        e.a(e.var_m_b, 8192, true);
                    }
                }
                this = var1_3;
                if (this.var_h_a == null || this.boolean_b(8) || !e.boolean_c()) {
                    v0 = false;
                } else {
                    var3_21 = this.var_h_a.int_a();
                    var2_4 = this.int_b();
                    var5_32 = e.var_c_a.j != null;
                    block28 : switch (var2_4 ? 1 : 0) {
                        case 12: {
                            var4_35 = var3_21 == 3;
                            break;
                        }
                        default: {
                            switch (var3_21) {
                                case 82: 
                                case 84: 
                                case 117: {
                                    v1 = var5_32;
                                    break;
                                }
                                case 118: {
                                    var4_35 = var5_32 != false && e.var_c_a.j != null && e.var_c_a.j.var_int_g == 0;
                                    break block28;
                                }
                                case 45: 
                                case 46: 
                                case 47: 
                                case 48: 
                                case 49: 
                                case 50: 
                                case 51: 
                                case 52: 
                                case 112: 
                                case 113: 
                                case 114: 
                                case 116: {
                                    v1 = true;
                                    break;
                                }
                                default: {
                                    v1 = var5_32 == false;
                                }
                            }
                            var4_35 = v1;
                        }
                    }
                    v0 = var4_35;
                }
                if (v0) {
                    var1_3.void_a(m.b);
                    var2_4 = m.a((m)e.var_c_a, m.b);
                    if (var1_3 == e.var_l_e && var2_4 && var1_3.var_short_arr_a[5] == 1 && !var1_3.boolean_b(8) && 8 != e.var_int_T) {
                        e.var_int_G = 1;
                        e.var_c_a.o(2);
                        e.void_a(8, 6, 7);
                        break;
                    }
                    var1_3.i(var2_4);
                }
                return;
            }
            case 5: {
                var1_3 = this;
                if (var1_3.var_l_c instanceof n && var1_3.var_l_c.boolean_b(0x20000000)) {
                    var1_3.h = 0;
                    var1_3.var_int_g = 0;
                    var1_3.void_f(1000);
                    break;
                }
                this = var1_3;
                if (e.boolean_b() && !((double)this.var_int_g < (double)this.var_short_arr_a[9] * 1.5) && !this.boolean_D()) ** GOTO lbl159
                v2 = false;
                ** GOTO lbl172
lbl159:
                // 1 sources

                if (this.int_i(3) != 21) ** GOTO lbl-1000
                super.c(m.c);
                if (!this.boolean_a(m.c[0], m.c[1], 7, null)) ** GOTO lbl-1000
                this.a(m.c[0], m.c[1], m.b);
                if (!this.boolean_a(m.b)) {
                    this.void_f(1006);
                    if (this.var_l_c instanceof n) {
                        var3_22 = (n)this.var_l_c;
                        var3_22.void_f(1036);
                    }
                    v2 = true;
                } else lbl-1000:
                // 3 sources

                {
                    v2 = false;
                }
lbl172:
                // 3 sources

                if (v2) ** GOTO lbl-1000
                this = var1_3;
                if (this.boolean_b(1024) && this.var_l_c != null && !this.var_l_c.boolean_b(1024)) {
                    this.var_l_c.void_H();
                }
                this = var1_3;
                if (this.var_h_a.boolean_a() || l.l >= p.int_d(3500, 6500)) {
                    var3_23 = -1;
                    switch (this.var_int_e) {
                        case 1001: {
                            if (this.v == 90) {
                                var3_23 = l.var_int_arr_f[p.int_d(0, l.var_int_arr_f.length / 2)];
                                break;
                            }
                            if (this.v != 270) break;
                            var3_23 = l.var_int_arr_f[p.int_d(l.var_int_arr_f.length / 2, l.var_int_arr_f.length)];
                            break;
                        }
                        case 1002: {
                            if (this.v == 90) {
                                var3_23 = l.var_int_arr_g[p.int_d(0, l.var_int_arr_f.length / 2)];
                                break;
                            }
                            if (this.v != 270) break;
                            var3_23 = l.var_int_arr_g[p.int_d(l.var_int_arr_g.length / 2, l.var_int_arr_g.length)];
                        }
                    }
                    if (var3_23 != -1) {
                        this.void_f(this.var_int_e);
                        if (this.var_l_c != null && this.var_l_c instanceof n && (var4_36 = (var2_8 = (n)this.var_l_c).int_i(var3_23)) != -1) {
                            var2_8.void_b(var4_36, 1);
                        }
                        this.void_b(var3_23, 1);
                    }
                }
                this = var1_3;
                var2_9 = this;
                if ((!(this.var_l_c instanceof c) || l.var_boolean_b) && (!var2_9.var_boolean_c || !(var2_9.var_l_c instanceof n)) || !e.boolean_b()) ** GOTO lbl210
                e.var_boolean_c = true;
                l.var_boolean_b = true;
                var2_9.var_boolean_c = false;
                var2_9.h = 0;
                var2_9.var_int_g = 0;
                var2_9.void_f(1013);
                e.void_e(41);
                v3 = 0;
                ** GOTO lbl449
lbl210:
                // 1 sources

                if (var2_9.var_l_c instanceof c || var2_9.var_l_f == null || var2_9.var_l_c == null) ** GOTO lbl230
                if (var2_9.boolean_u()) ** GOTO lbl-1000
                if (var2_9.var_int_e == 1020 || ((n)var2_9.var_l_c).i != null) ** GOTO lbl216
                var2_9.var_int_g = 1792;
                var2_9.void_a((m)var2_9.var_l_f);
                ** GOTO lbl-1000
lbl216:
                // 1 sources

                if (((n)var2_9.var_l_c).i != null) {
                    var2_9.h = 0;
                    var2_9.void_f(1021);
                    v3 = 0;
                } else lbl-1000:
                // 3 sources

                {
                    if (var2_9.var_l_c != null) {
                        var2_9.var_l_c.v = var2_9.v;
                        var4_36 = var2_9.var_l_c.int_b();
                        if (var4_36 == 7) {
                            var2_9.var_l_c.void_q();
                        } else {
                            ((n)var2_9.var_l_c).c(-1, false);
                        }
                    }
                    v3 = 1;
                }
                ** GOTO lbl449
lbl230:
                // 1 sources

                var4_36 = 0;
                var3_24 = var2_9;
                var5_33 = 0;
                if (!var3_24.boolean_D()) ** GOTO lbl236
                v4 = 0;
                ** GOTO lbl343
lbl236:
                // 1 sources

                switch (var3_24.var_short_arr_a[17]) {
                    case 2: {
                        if (!e.var_boolean_a) ** GOTO lbl288
                        var6_38 = e.int_a(255);
                        if (var6_38 != -1) ** GOTO lbl244
                        var3_24.var_short_arr_a[21] = 0;
                        v4 = 0;
                        ** GOTO lbl343
lbl244:
                        // 1 sources

                        var7_40 = var3_24.int_b(45) * 45;
                        if (p.int_g(p.int_d(var6_38 = e.int_d(var6_38 - var7_40, 0, 360))) <= p.int_g(p.int_d(45))) ** GOTO lbl249
                        if (e.var_int_Y == -1 && p.int_c() == -1) break;
                        v5 = 1;
                        ** GOTO lbl341
lbl249:
                        // 1 sources

                        if (var6_38 != 180) ** GOTO lbl252
                        v5 = var3_24.var_int_g == 0 && var3_24.var_short_arr_a[21] != 1 ? 16 : (var3_24.var_int_g == 0 && var3_24.var_short_arr_a[21] == 1 ? 32 : 2);
                        ** GOTO lbl341
lbl252:
                        // 1 sources

                        if (var6_38 == 45 && var3_24.var_int_g >= 0) {
                            if (var3_24.var_int_g == 0) {
                                var3_24.boolean_a(var3_24.v + 45);
                            }
                            if (var3_24.var_l_c != null) {
                                if (var3_24.var_int_g == 0) {
                                    var3_24.var_l_c.v = var3_24.v;
                                    var3_24.var_l_c.void_q();
                                } else if (var3_24.var_int_g > 0) {
                                    var5_33 = 4;
                                }
                            }
                            var3_24.void_q();
                            var3_24.var_short_arr_a[21] = 0;
                            break;
                        }
                        if (var6_38 == 315 && var3_24.var_int_g >= 0) {
                            if (var3_24.var_int_g == 0) {
                                var3_24.boolean_a(var3_24.v - 45);
                            }
                            if (var3_24.var_l_c != null) {
                                if (var3_24.var_int_g == 0) {
                                    var3_24.var_l_c.v = var3_24.v;
                                    var3_24.var_l_c.void_q();
                                } else if (var3_24.var_int_g > 0) {
                                    var5_33 = 8;
                                }
                            }
                            var3_24.void_q();
                            var3_24.var_short_arr_a[21] = 0;
                            break;
                        }
                        if (var6_38 < 180 && var3_24.var_int_g >= 0) {
                            var5_33 = 4;
                            var3_24.var_short_arr_a[21] = 0;
                            break;
                        }
                        if (var3_24.var_int_g < 0) break;
                        var5_33 = 8;
                        var3_24.var_short_arr_a[21] = 0;
                        break;
lbl288:
                        // 1 sources

                        var6_39 = e.int_a();
                        if (e.boolean_b(8) || e.boolean_a(8, (int)var3_24.var_short_arr_a[16]) || e.boolean_a(1, (int)var3_24.var_short_arr_a[16])) {
                            var6_39 |= 64;
                            e.void_e();
                        }
                        if ((var6_39 & 64) != 0) {
                            var5_33 = 1;
                        } else if ((var6_39 & 4) != 0) {
                            var5_33 = var3_24.var_int_g == 0 && var3_24.var_short_arr_a[21] != 1 ? 16 : (var3_24.var_int_g == 0 && var3_24.var_short_arr_a[21] == 1 ? 32 : 2);
                        }
                        if ((var6_39 & 16) != 0) {
                            var5_33 |= 8;
                        }
                        if ((var6_39 & 1) != 0) {
                            var5_33 |= 4;
                        }
                        if (var3_24.var_short_arr_a[21] != 1 || e.boolean_a(14)) break;
                        var3_24.var_short_arr_a[21] = 0;
                        break;
                    }
                    case 1: {
                        var5_33 = 0;
                        switch (var3_24.m) {
                            case 1003: {
                                v5 = 0;
                                break;
                            }
                            default: {
                                if (var3_24.boolean_b(16384) && var3_24.boolean_c(3) && (double)var3_24.var_int_g > (double)var3_24.var_short_arr_a[9] * 1.5) {
                                    var3_24.var_int_g = (int)((double)(var3_24.var_short_arr_a[9] >> 2) * 1.5);
                                }
                                switch (var3_24.var_int_e) {
                                    case 1011: {
                                        var5_33 = 4;
                                        break;
                                    }
                                    case 1012: {
                                        var5_33 = 8;
                                        break;
                                    }
                                    case 1008: {
                                        break;
                                    }
                                    case 13: {
                                        break;
                                    }
                                    default: {
                                        var5_33 = p.int_e(var3_24.j - var3_24.s, var3_24.k - var3_24.t);
                                        var6_38 = var5_33 - p.int_d(var3_24.v);
                                        var7_40 = p.int_g(var6_38);
                                        if (var7_40 > 0) {
                                            var5_33 = 1;
                                            if (var7_40 >= 248) break;
                                            var5_33 = 1 | (p.int_f(var6_38) > 0 ? 4 : 8);
                                            break;
                                        }
                                        var5_33 = 1;
                                        if (p.c_ % 8 != 0) break;
                                        var3_24.boolean_a(var3_24.v + 180);
                                        if (var3_24.var_l_c instanceof n) {
                                            var3_24.var_l_c.v = var3_24.v;
                                        }
                                        var3_24.void_q();
                                    }
                                }
                                v5 = var5_33;
                            }
                        }
lbl341:
                        // 4 sources

                        var5_33 = v5;
                    }
                }
                v4 = var5_33 = var5_33;
lbl343:
                // 3 sources

                if (v4 == 0 && var2_9.var_int_g > 0 && p.int_b() == -1 && var2_9.var_l_c == e.var_c_a) {
                    if (l.var_int_c < 12) {
                        ++l.var_int_c;
                    }
                    if (l.var_int_c == 12) {
                        var2_9.h -= var2_9.var_short_arr_a[6] >> 1;
                        v6 = var2_9.h = var2_9.h < 0 ? 0 : var2_9.h;
                    }
                }
                if ((var5_33 & 1024) == 0 && (var5_33 & 2048) == 0) ** GOTO lbl354
                var2_9.h = var2_9.var_short_arr_a[6];
                var2_9.var_int_g = 2048;
                v3 = 1;
                ** GOTO lbl449
lbl354:
                // 1 sources

                if ((var5_33 & 512) == 0) ** GOTO lbl357
                v3 = 1;
                ** GOTO lbl449
lbl357:
                // 1 sources

                if (var5_33 == 0 || var2_9.var_int_e != 1014) ** GOTO lbl363
                if (var2_9.var_l_c != null) {
                    var2_9.var_l_c.void_f(1029);
                }
                var2_9.void_f(1015);
                v3 = 0;
                ** GOTO lbl449
lbl363:
                // 1 sources

                if ((var5_33 & 1) != 0) {
                    if (var2_9.var_l_c instanceof c && (double)var2_9.var_int_g <= (double)var2_9.var_short_arr_a[9] * 1.5) {
                        l.var_int_c = 0;
                        var3_25 = var2_9.var_int_g == 0 ? 100 : var2_9.int_g();
                    } else {
                        var3_25 = var2_9.int_g();
                    }
                    if (var2_9.h <= var3_25) {
                        var2_9.h += var3_25;
                    }
                    if (var2_9.var_l_c instanceof c) {
                        e.void_e();
                    }
                    var4_36 = 1;
                } else if ((var5_33 & 2) != 0 && var2_9.var_int_g > 0) {
                    var2_9.h -= var2_9.var_short_arr_a[6] << 1;
                } else if (var2_9.var_int_g > 0) {
                    var2_9.h -= var2_9.var_short_arr_a[5];
                }
                if ((var5_33 & 32) == 0) ** GOTO lbl386
                var2_9.var_short_arr_a[21] = 0;
                var2_9.void_f(1013);
                e.void_e(41);
                v3 = 1;
                ** GOTO lbl449
lbl386:
                // 1 sources

                if ((var5_33 & 16) == 0) ** GOTO lbl394
                if (var2_9.var_l_c instanceof n && var2_9.var_l_c.var_int_e != 1004) {
                    if (var2_9.boolean_a(var2_9.v + 180)) {
                        var2_9.var_l_c.v = var2_9.v;
                        var2_9.void_f(1008);
                    }
                    var2_9.var_byte_d = 0;
                }
                v3 = 1;
                ** GOTO lbl449
lbl394:
                // 1 sources

                if ((var5_33 & 12) == 0) ** GOTO lbl446
                var3_26 = var2_9.var_short_arr_a[8];
                if ((var5_33 & 8) != 0) {
                    var3_26 = -var3_26;
                }
                if (var2_9.var_int_g == 0 && var2_9.h == 0) {
                    if ((var5_33 & 8) != 0) {
                        if (var2_9.var_l_c != null && !var2_9.boolean_D()) {
                            if (var2_9.boolean_a(var2_9.v - 90)) {
                                var2_9.var_l_c.v = var2_9.v;
                                var2_9.void_f(1010);
                            }
                            var2_9.var_byte_d = 0;
                        }
                    } else if (var2_9.var_l_c != null && !var2_9.boolean_D()) {
                        if (var2_9.boolean_a(var2_9.v + 90)) {
                            var2_9.var_l_c.v = var2_9.v;
                            var2_9.void_f(1009);
                        }
                        var2_9.var_byte_d = 0;
                    }
                }
                if (var2_9.var_int_e == 1010 || var2_9.var_int_e == 1009) ** GOTO lbl444
                if (var2_9.var_int_g <= 0) ** GOTO lbl441
                var4_36 = var2_9.v + var3_26;
                if (var2_9.int_a(var2_9.v, 45) != var2_9.int_a(var4_36, 45)) {
                    if ((var5_33 & 8) != 0) {
                        if ((double)var2_9.var_int_g >= (double)var2_9.var_short_arr_a[10] * 1.5) {
                            var2_9.void_f(1026);
                            var2_9.var_byte_d = 1;
                        } else {
                            var2_9.void_f(1024);
                            var2_9.var_byte_d = 1;
                        }
                        if (var2_9.var_l_c != null) {
                            var2_9.var_l_c.v = var2_9.v + var3_26;
                        }
                    } else if ((var5_33 & 4) != 0) {
                        if ((double)var2_9.var_int_g >= (double)var2_9.var_short_arr_a[10] * 1.5) {
                            var2_9.void_f(1027);
                            var2_9.var_byte_d = 1;
                        } else {
                            var2_9.void_f(1025);
                            var2_9.var_byte_d = 1;
                        }
                        if (var2_9.var_l_c != null) {
                            var2_9.var_l_c.v = var2_9.v + var3_26;
                        }
                    }
                }
                var2_9.boolean_a(var2_9.v + var3_26);
                var2_9.h += var2_9.var_short_arr_a[15];
                if (var2_9.var_g_a != null) {
                    var2_9.var_g_a.a(16 + var2_9.int_b(45), -1, false);
                }
                v3 = 1;
                ** GOTO lbl449
lbl441:
                // 1 sources

                var2_9.boolean_a(var2_9.v + var3_26);
                var2_9.h += var2_9.var_short_arr_a[15];
lbl444:
                // 2 sources

                var2_9.h(false);
                ** GOTO lbl448
lbl446:
                // 1 sources

                if (p.c_ % 5 == 0) {
                    var2_9.h(true);
                }
lbl448:
                // 4 sources

                v3 = var3_26 = var4_36;
lbl449:
                // 10 sources

                if (this.h <= 0 && this.var_int_g < 512) {
                    this.h = 0;
                    this.var_int_g = 0;
                }
                this.var_int_g = Math.min(this.var_int_g, (int)((double)this.var_short_arr_a[11] * 1.5));
                if (this.var_l_c instanceof n) {
                    this.var_l_c.void_a(this.s, this.t + 1);
                    this.var_l_c.u = this.u;
                }
                var2_10 = var3_26;
                var1_3.void_a();
                this = var1_3;
                if (!e.var_boolean_c || e.var_c_a.var_int_e == 1057 || e.var_c_a.var_int_e == 1043) ** GOTO lbl-1000
                var3_27 = this;
                if (var3_27.var_h_a.int_a() >= 168 && var3_27.var_h_a.int_a() <= 171 || this.var_l_c instanceof n && this.var_l_c.var_short_d == e.var_c_a.var_short_d) lbl-1000:
                // 2 sources

                {
                    if (!e.var_boolean_c && l.var_l_d == this) {
                        l.var_l_d = null;
                    }
                } else {
                    if (e.var_c_a.j == null && (this.var_short_arr_a[4] == 1 || this.var_short_arr_a[4] == 2)) {
                        if (!this.boolean_b(8)) {
                            if (l.var_l_d != null && l.var_l_d != this && m.int_a((m)this, e.var_c_a) < m.int_a((m)l.var_l_d, e.var_c_a)) {
                                l.var_l_d = this;
                            }
                            if (l.var_l_d == null) {
                                l.var_l_d = this;
                            }
                        } else if (l.var_l_d == this) {
                            l.var_l_d = null;
                        }
                    }
                    if (e.var_c_a.j == null && this == l.var_l_d && (!l.var_l_d.boolean_f() || l.var_l_d.boolean_b(8))) {
                        l.var_l_d = null;
                        if (e.var_int_Z != 50) {
                            e.var_boolean_w = true;
                        }
                    }
                    if (l.var_l_d == this && this.boolean_b(8)) {
                        l.var_l_d = null;
                    }
                    if (e.var_c_a.j != null) {
                        l.var_l_d = null;
                    }
                }
                switch (var1_3.var_int_e) {
                    case 0: {
                        this = var1_3;
                        if (!this.boolean_C()) ** GOTO lbl488
                        this.void_f(1017);
                        ** GOTO lbl661
lbl488:
                        // 1 sources

                        if (l.var_l_d == this && e.var_int_Z != 20) {
                            e.var_boolean_w = true;
                        }
                        if (!(this.var_l_c instanceof n)) ** GOTO lbl493
                        this.void_f(1000);
                        ** GOTO lbl661
lbl493:
                        // 1 sources

                        var3_28 = this;
                        if (var3_28.var_l_f != null) {
                            var3_28.void_f(2);
                        }
                        super.void_c();
                        break block0;
                    }
                    case 1001: {
                        if (var1_3.var_int_g == 0) {
                            var1_3.void_f(0);
                            break block0;
                        }
                        if ((double)var1_3.var_int_g >= (double)var1_3.var_short_arr_a[9] * 1.5) {
                            var1_3.void_f(1002);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1009: {
                        if (var1_3.var_short_arr_a[17] == 1) {
                            var1_3.void_f(13);
                        }
                        if (var1_3.var_g_a != null) {
                            var1_3.var_g_a.a(346 + (var1_3.int_a(var1_3.v, 45) << 3) + var1_3.var_byte_d, -1, false);
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d + 1);
                        if (var1_3.var_byte_d == 8) {
                            var1_3.void_f(1000);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1010: {
                        if (var1_3.var_short_arr_a[17] == 1) {
                            var1_3.void_f(13);
                        }
                        if (var1_3.var_g_a != null) {
                            var1_3.var_g_a.a(178 + (var1_3.int_a(var1_3.v, 45) << 3) + var1_3.var_byte_d, -1, false);
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d + 1);
                        if (var1_3.var_byte_d == 8) {
                            var1_3.void_f(1000);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1014: {
                        break block0;
                    }
                    case 1008: {
                        if (var1_3.var_g_a != null) {
                            var1_3.var_g_a.a(74 + var1_3.int_b(45) * 13 + var1_3.var_byte_d, -1, false);
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d + 1);
                        if (var1_3.var_byte_d % 13 == 0) {
                            var1_3.void_f(1000);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1002: {
                        if ((double)var1_3.var_int_g < (double)var1_3.var_short_arr_a[9] * 1.5) {
                            var1_3.void_f(1001);
                        } else if ((double)var1_3.var_int_g >= (double)var1_3.var_short_arr_a[10] * 1.5) {
                            var1_3.void_f(1003);
                        }
                        var1_3.var_short_arr_a[21] = 1;
                        break block0;
                    }
                    case 1024: {
                        if (!(var1_3.var_l_c instanceof c) && var1_3.var_h_a.int_b() == var1_3.var_h_a.int_e() - 1) {
                            var1_3.void_f(1001);
                            break block0;
                        }
                        if (var1_3.var_byte_d == 0) {
                            var1_3.void_f(1001);
                            break block0;
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d - 1);
                        break block0;
                    }
                    case 1025: {
                        if (!(var1_3.var_l_c instanceof c) && var1_3.var_h_a.int_b() == var1_3.var_h_a.int_e() - 1) {
                            var1_3.void_f(1001);
                            break block0;
                        }
                        if (var1_3.var_byte_d == 0) {
                            var1_3.void_f(1001);
                            break block0;
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d - 1);
                        break block0;
                    }
                    case 1027: {
                        if (!(var1_3.var_l_c instanceof c) && var1_3.var_h_a.int_b() == var1_3.var_h_a.int_e() - 1) {
                            var1_3.void_f(1002);
                            break block0;
                        }
                        if (var1_3.var_byte_d == 0) {
                            var1_3.void_f(1002);
                            break block0;
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d - 1);
                        break block0;
                    }
                    case 1013: {
                        if (var1_3.var_h_a.int_b() == var1_3.var_h_a.int_e() - 1) {
                            var1_3.void_f(1014);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1026: {
                        if (!(var1_3.var_l_c instanceof c) && var1_3.var_h_a.int_b() == var1_3.var_h_a.int_e() - 1) {
                            var1_3.void_f(1002);
                            break block0;
                        }
                        if (var1_3.var_byte_d == 0) {
                            var1_3.void_f(1002);
                            break block0;
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d - 1);
                        break block0;
                    }
                    case 1003: {
                        if ((double)var1_3.var_int_g < (double)var1_3.var_short_arr_a[10] * 1.5) {
                            var1_3.void_f(1002);
                        }
                        var1_3.var_short_arr_a[21] = 1;
                        break block0;
                    }
                    case 1000: {
                        this = var1_3;
                        if (this.var_short_arr_a[17] != 1) ** GOTO lbl598
                        if (this.boolean_u()) {
                            this.void_f(13);
                        }
                        if (this.var_int_g <= 0) break block0;
                        this.void_f(1001);
                        ** GOTO lbl661
lbl598:
                        // 1 sources

                        if (this.var_int_g > 0) {
                            this.void_f(1001);
                        }
                        if (this.var_int_g != 0) break block0;
                        super.void_c();
                        break block0;
                    }
                    case 1004: {
                        break block0;
                    }
                    case 2: {
                        var1_3.void_a();
                        break block0;
                    }
                    case 1011: {
                        this = var1_3;
                        if (this.boolean_A()) break block0;
                        this.void_e(this.j, this.k);
                        if (!this.boolean_a(this.j, this.k, 3)) break block0;
                        this.void_E();
                        break block0;
                    }
                    case 1012: {
                        this = var1_3;
                        if (this.boolean_A()) break block0;
                        this.void_e(this.j, this.k);
                        if (!this.boolean_a(this.j, this.k, 3)) break block0;
                        this.void_E();
                        break block0;
                    }
                    case 13: {
                        var3_29 = var2_10;
                        this = var1_3;
                        if (!this.boolean_u()) ** GOTO lbl632
                        if (var3_29 == 0) break block0;
                        if (p.int_d(0, 100) < 40) {
                            this.void_e(this.j, this.k);
                        } else {
                            this.void_f(2);
                        }
                        ** GOTO lbl661
lbl632:
                        // 1 sources

                        if (var3_29 == 0) break block0;
                        var2_11 = this;
                        if (e.var_c_a != var2_11.var_l_c) {
                            var2_11.var_int_g = 2048;
                        }
                        var2_11.void_f(1001);
                        break block0;
                    }
                    case 1017: {
                        if (var1_3.b(e.var_c_a, 5)) {
                            var1_3.void_f(1018);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1018: {
                        if (!var1_3.b(e.var_c_a, 5)) {
                            var1_3.void_f(1017);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1020: {
                        var1_3.var_int_g = 1792;
                        if (var1_3.var_l_f != null) {
                            var1_3.void_b((m)var1_3.var_l_f);
                            break block0;
                        }
                        ** GOTO lbl661
                    }
                    case 1006: {
                        this = var1_3;
                        if (!this.boolean_j()) break block0;
                        this.void_f(1002);
                        break block0;
                    }
                    case 1015: {
                        var1_3.void_u();
                    }
lbl661:
                    // 15 sources

                    default: lbl-1000:
                    // 2 sources

                    {
                        return;
                    }
                }
            }
            case 11: {
                var1_3 = this;
                if (!(e.boolean_b() && 8 != e.var_int_T || var1_3.var_short_b <= 0)) {
                    this = var1_3;
                    if (this.var_l_f == null || !e.boolean_b(this.j, this.k) || (var3_30 = e.int_arr_a((l)this)) == null) break;
                    this.void_e(var3_30[0], var3_30[1]);
                    break;
                }
                if (!var1_3.boolean_f() && var1_3.var_short_b > 0) {
                    if (var1_3.var_l_f != null) {
                        var1_3.void_b(1000);
                        break;
                    }
                    if (var1_3.var_short_arr_a[12] != -1) {
                        var1_3.var_l_f = (l)e.m_c(var1_3.var_short_arr_a[12]);
                    }
                }
                switch (var1_3.var_int_e) {
                    case 0: {
                        this = var1_3;
                        if (this.var_l_f != null) ** GOTO lbl694
                        if (this.var_short_arr_a[12] != -1) {
                            var3_31 = e.m_a(this.var_short_arr_a[12]);
                            this.var_l_f = (l)var3_31;
                            this.void_b(1000);
                            break;
                        }
                        if (this.b(e.var_c_a, this.var_short_arr_a[9]) && this.var_l_f != e.var_c_a) {
                            this.var_l_f = e.var_c_a;
                            this.void_b(1000);
                            break;
                        }
                        if (this.var_java_lang_Object_a != null && ((l)this.var_java_lang_Object_a).var_short_b > 0) {
                            this.var_l_f = (l)this.var_java_lang_Object_a;
                        } else {
                            this.void_b(1001);
                            break;
lbl694:
                            // 1 sources

                            if (this.var_short_arr_a[12] != -1) {
                                this.var_l_f = (l)e.m_a(this.var_short_arr_a[12]);
                                this.void_b(1000);
                                break;
                            }
                        }
                        this.void_b(24);
                        break;
                    }
                    case 5: {
                        if (!var1_3.boolean_q()) break;
                        var1_3.void_f(1004);
                        e.void_c(57);
                        var1_3.var_byte_d = 0;
                        break;
                    }
                    case 1004: {
                        if (var1_3.var_l_f == null) {
                            var1_3.void_f(0);
                        }
                        if (var1_3.var_l_f != null) {
                            if (var1_3.var_byte_d > 3) {
                                var1_3.void_f(1003);
                                break block0;
                            }
                            if (var1_3.var_byte_d == 2 && var1_3.boolean_a((m)var1_3.var_l_f)) {
                                ((n)var1_3.var_l_f).b(var1_3, 21, 0, 0, 0);
                            }
                        }
                        var1_3.var_byte_d = (byte)(var1_3.var_byte_d + 1);
                        break;
                    }
                    case 1: {
                        this = var1_3;
                        if (!this.b(e.var_c_a, this.var_short_arr_a[9])) break;
                        this.var_l_f = e.var_c_a;
                        this.void_b(1000);
                        break;
                    }
                    case 2: {
                        this = var1_3;
                        if (this.b(e.var_c_a, this.var_short_arr_a[9]) && this.var_l_f != e.var_c_a) {
                            this.var_l_f = e.var_c_a;
                            this.var_java_lang_Object_a = null;
                            this.void_b(1000);
                            break;
                        }
                        if (this.var_l_f != null) {
                            if (l.l < this.m) {
                                if (this.var_l_f.var_int_e == 1 || this.var_l_f.var_int_e == 2) {
                                    this.void_a((m)this.var_l_f);
                                }
                            } else {
                                this.m = 0;
                            }
                            if (this.b(this.var_l_f, this.var_short_arr_a[10])) {
                                this.void_b(1003);
                                break;
                            }
                            if (this.var_l_f.var_int_e != 1 && this.var_l_f.var_int_e != 2) break;
                            this.void_a((m)this.var_l_f);
                            break;
                        }
                        var3_31 = this;
                        if (p.int_h(var3_31.s - var3_31.j) < e.int_b(0, var3_31.v, var3_31.var_int_g) && p.int_h(var3_31.t - var3_31.k) < e.int_a(0, var3_31.v, var3_31.var_int_g)) {
                            this.void_f(0);
                            break;
                        }
                        this.void_b(1002);
                        break;
                    }
                    case 6: {
                        break;
                    }
                    case 7: {
                        this = var1_3;
                        var1_3.var_l_f = null;
                        e.void_d(58);
                        this.void_f(17);
                        break;
                    }
                    case 17: {
                        var1_3.void_x();
                        break;
                    }
                    case 13: 
                    case 1006: {
                        this = var1_3;
                        if (!this.boolean_q() && !this.boolean_E()) break;
                        this.void_b(1000);
                        break;
                    }
                    case 1002: {
                        this = var1_3;
                        if (this.var_l_f == null) {
                            this.void_f(0);
                            break;
                        }
                        if (l.l > p.int_d(2500, this.var_short_arr_a[15]) || super.boolean_E()) {
                            switch (p.int_d(0, 3)) {
                                case 0: {
                                    this.void_b(1000);
                                    break;
                                }
                                case 1: {
                                    this.void_f(1006);
                                    break;
                                }
                                case 2: {
                                    this.void_f(13);
                                }
                            }
                            break;
                        }
                        if (this.boolean_m()) {
                            switch (p.int_d(0, 3)) {
                                case 0: {
                                    this.void_b(1000);
                                    break;
                                }
                                case 1: {
                                    this.void_f(1006);
                                    break;
                                }
                                case 2: {
                                    this.void_f(13);
                                }
                            }
                        }
                        break;
                    }
                    case 1003: {
                        var1_3.m = (short)p.int_d(0, 4);
                        this = var1_3;
                        var2_12 = this;
                        var3_31 = this;
                        v7 = new int[4];
                        var4_37 = v7;
                        v7[0] = e.var_c_a.s - (var3_31.var_short_arr_a[17] << 8);
                        var4_37[1] = e.var_c_a.t - (var3_31.var_short_arr_a[17] << 8);
                        var4_37[2] = e.var_c_a.s + (var3_31.var_short_arr_a[17] << 8);
                        var4_37[3] = e.var_c_a.t + (var3_31.var_short_arr_a[17] << 8);
                        if (var2_12.m > 3) {
                            var2_12.m = 0;
                        }
                        var5_34 = new int[4][2];
                        var5_34[0][0] = var4_37[0];
                        var5_34[0][1] = var4_37[1];
                        var5_34[1][0] = var4_37[2];
                        var5_34[1][1] = var4_37[1];
                        var5_34[2][0] = var4_37[2];
                        var5_34[2][1] = var4_37[3];
                        var5_34[3][0] = var4_37[0];
                        var5_34[3][1] = var4_37[3];
                        var3_31 = var5_34[var2_12.m];
                        this.void_e((int)var3_31[0], (int)var3_31[1]);
                        this.void_f(1002);
                        ++this.m;
                        if (this.m > 3) {
                            this.m = 0;
                        }
                        var1_3.void_f(1002);
                    }
                }
                this = var1_3;
                if (this.var_i_a != null && this.var_l_f != null && (var3_31 = (n)e.m_c(this.var_short_arr_a[12])) != null && e.var_c_a == this.var_l_f && var3_31.x == 3 && var3_31.var_short_arr_a[5] == 2) {
                    var3_31.void_b(1011);
                }
                return;
            }
            case 12: {
                var1_3 = this;
                switch (var1_3.var_int_e) {
                    case 0: {
                        var1_3.void_h();
                    }
                }
                return;
            }
            case 100: {
                var1_3 = this;
                switch (var1_3.var_int_e) {
                    case 0: {
                        break block0;
                    }
                    case 1000: {
                        var2_13 = var1_3;
                        if (l.l < var2_13.var_short_arr_a[6]) break block0;
                        var2_13.void_f(0);
                        break block0;
                    }
                    case 1001: {
                        var2_14 = var1_3;
                        if (l.l >= var2_14.var_short_arr_a[8]) {
                            var2_14.void_f(0);
                        }
                    }
                    default: {
                        return;
                    }
                }
            }
            case 101: {
                var1_3 = this;
                switch (var1_3.var_int_e) {
                    case 1: {
                        if (var1_3.var_l_c != null && var1_3.var_l_c.x == 104) {
                            var2_15 = var1_3;
                            if (var2_15.var_java_lang_Object_a instanceof l) {
                                ((l)var2_15.var_java_lang_Object_a).a(var2_15, 20, ((l)var2_15.var_java_lang_Object_a).s, ((l)var2_15.var_java_lang_Object_a).t - 7680, var2_15.var_short_arr_a[2]);
                            } else {
                                var2_15.a(var2_15, 1001, var2_15.s, var2_15.t, 0);
                            }
                            if (l.l <= 500) break block0;
                            var2_15.a(var2_15, 1001, var2_15.s, var2_15.t, 0);
                            break block0;
                        }
                        var2_16 = var1_3;
                        if (!e.a(var2_16.s, var2_16.t, e.var_int_arr_e) || var2_16.boolean_a(var2_16.j, var2_16.k, var2_16.m)) {
                            var2_16.void_a(var2_16.j, var2_16.k);
                            if (var2_16.var_java_lang_Object_a instanceof l) {
                                ((l)var2_16.var_java_lang_Object_a).a(var2_16, 20, var2_16.s, var2_16.t, var2_16.var_short_arr_a[2]);
                            } else {
                                var2_16.a(var2_16, 1001, var2_16.s, var2_16.t, 0);
                            }
                        }
                        if (l.l <= 200) break block0;
                        var2_16.a(var2_16, 1001, var2_16.s, var2_16.t, 0);
                        break block0;
                    }
                    case 7: {
                        var1_3.void_f(-2);
                    }
                    default: {
                        return;
                    }
                }
            }
            case 1001: {
                var1_3 = this;
                switch (var1_3.var_int_e) {
                    case 0: {
                        var1_3.void_i();
                        break block0;
                    }
                    case 1: {
                        var2_17 = var1_3;
                        switch (var2_17.var_short_arr_a[4]) {
                            case 2: {
                                if (!var2_17.boolean_a(var2_17.j, var2_17.k, 1)) break;
                                var2_17.void_f(7);
                            }
                        }
                        break block0;
                    }
                    case 7: {
                        var1_3.void_f(-2);
                    }
                }
                return;
            }
            case 13: {
                var1_3 = this;
                switch (var1_3.var_int_e) {
                    case 6: {
                        var1_3.K();
                    }
                }
                return;
            }
            case 22: {
                var1_3 = this;
                var1_3.L();
                return;
            }
            case 102: {
                this.M();
                return;
            }
            case 27: 
            case 32: {
                this.N();
                return;
            }
            case 26: {
                var1_3 = this;
                switch (var1_3.var_int_e) {
                    case 0: {
                        var1_3.P();
                        break block0;
                    }
                    case 7: {
                        var2_18 = var1_3;
                        var2_18.void_f(-2);
                    }
                }
                return;
            }
            case 28: {
                this.Q();
            }
        }
    }

    public final void b(Graphics graphics) {
        Object object = graphics;
        l l2 = this;
        switch (l2.x) {
            case 5: {
                object = l2;
                if (e.var_int_T == 17) break;
                if (((l)object).var_int_g > 0) {
                    int n2;
                    switch (((l)object).var_int_e) {
                        case 1001: {
                            n2 = 188;
                            break;
                        }
                        case 1002: {
                            n2 = 180;
                            break;
                        }
                        default: {
                            n2 = 172;
                        }
                    }
                    ((l)object).var_h_e.var_j_a.void_e(0);
                    ((l)object).var_h_e.a(n2 + ((l)object).int_b(45), -1, false);
                    g.a(((l)object).var_h_e, ((g)object).var_h_a.var_int_a, ((g)object).var_h_a.var_int_b);
                    break;
                }
                if ((1015 != ((l)object).var_int_e || ((g)object).var_h_a.int_b() <= 4) && (((l)object).var_h_e.int_a() != 196 + ((l)object).int_b(45) || ((l)object).var_h_e.int_b() == ((l)object).var_h_e.int_e() - 1)) break;
                ((l)object).var_h_e.var_j_a.void_e(0);
                ((l)object).var_h_e.a(196 + ((l)object).int_b(45), -1, false);
                g.a(((l)object).var_h_e, ((g)object).var_h_a.var_int_a, ((g)object).var_h_a.var_int_b);
                break;
            }
            case 2: 
            case 3: 
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                ((n)l2).S();
            }
        }
        object = graphics;
        l2 = this;
        block8 : switch (l2.x) {
            case 2: 
            case 3: 
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                ((n)l2).e((Graphics)object);
                break;
            }
            case 101: {
                int n3;
                l l3 = l2;
                l2 = object;
                object = l3;
                if (l3.var_l_c == null || ((l)object).var_l_c.x == 104) break;
                switch (((m)object).var_short_arr_a[5]) {
                    case 1: {
                        n3 = 15820821;
                        break;
                    }
                    default: {
                        n3 = 15820821;
                    }
                }
                l2.setColor(n3);
                n3 = ((m)object).var_short_arr_a[3] << 8;
                int n4 = ((m)object).var_short_arr_a[4] << 8;
                if (e.int_a(n3 - ((m)object).s, n4 - ((m)object).t) < 17920) break;
                int n5 = ((m)object).v;
                int n6 = n4;
                n4 = n3;
                Object object2 = object;
                ((l)object2).void_d(n4, n6);
                n6 = ((m)object).int_d(17920);
                int n7 = ((m)object).int_e(17920);
                ((m)object).v = n5;
                p.d((Graphics)l2, n6 - e.var_int_M < 0 ? -(-(n6 - e.var_int_M) >> 8) : n6 - e.var_int_M >> 8, n7 - e.var_int_N < 0 ? -(-(n7 - e.var_int_N) >> 8) : n7 - e.var_int_N >> 8, ((m)object).s - e.var_int_M < 0 ? -(-(((m)object).s - e.var_int_M) >> 8) : ((m)object).s - e.var_int_M >> 8, ((m)object).t - e.var_int_N < 0 ? -(-(((m)object).t - e.var_int_N) >> 8) : ((m)object).t - e.var_int_N >> 8);
                break;
            }
            case 102: {
                l l4 = l2;
                l2 = object;
                object = l4;
                if (l4.var_int_e == 0 || e.var_c_a.boolean_b(0x20000000)) break;
                l l5 = ((l)object).var_l_c;
                l5.int_arr_a(0);
                ((g)object).void_a(m.c[0], m.c[1]);
                e.a((Graphics)l2, ((m)object).s - e.var_int_M, ((m)object).t - e.var_int_N, (((m)object).var_short_arr_a[5] << 8) - e.var_int_M, (((m)object).var_short_arr_a[6] << 8) - e.var_int_N);
                break;
            }
            case 27: 
            case 32: {
                l l6 = l2;
                l2 = object;
                object = l6;
                if (l6.var_int_e == 0) break;
                l l7 = l2;
                Object object3 = object;
                ((g)object3).var_h_a.void_a(((m)object3).s - e.var_int_M < 0 ? -(-(((m)object3).s - e.var_int_M) >> 8) : ((m)object3).s - e.var_int_M >> 8, ((m)object3).t - e.var_int_N - (((m)object3).u >> 1) < 0 ? -(-(((m)object3).t - e.var_int_N - (((m)object3).u >> 1)) >> 8) : ((m)object3).t - e.var_int_N - (((m)object3).u >> 1) >> 8);
                ((g)object3).d((Graphics)l7);
                break;
            }
            case 12: {
                l l8 = l2;
                l2 = object;
                object = l8;
                if (!e.boolean_b() && ((m)object).var_short_arr_a[11] != 5 || e.var_int_U >= a.p && ((m)object).var_short_arr_a[11] == 5 || ((l)object).var_l_c != null && e.var_c_a.var_l_g != null && e.var_c_a.var_l_g.x == 104 && ((l)object).var_l_c.x != 9) break;
                int n8 = 0;
                int n9 = 0;
                if (((l)object).var_l_c != null) {
                    n8 = ((l)object).var_l_c.s + ((m)object).var_short_arr_a[6] - e.var_int_M < 0 ? -(-(((l)object).var_l_c.s + ((m)object).var_short_arr_a[6] - e.var_int_M) >> 8) : ((l)object).var_l_c.s + ((m)object).var_short_arr_a[6] - e.var_int_M >> 8;
                    int n10 = n9 = ((l)object).var_l_c.t + ((m)object).var_short_arr_a[7] - (((m)object).var_short_arr_a[5] >> 1) - e.var_int_N < 0 ? -(-(((l)object).var_l_c.t + ((m)object).var_short_arr_a[7] - (((m)object).var_short_arr_a[5] >> 1) - e.var_int_N) >> 8) : ((l)object).var_l_c.t + ((m)object).var_short_arr_a[7] - (((m)object).var_short_arr_a[5] >> 1) - e.var_int_N >> 8;
                }
                if (e.var_c_a.i == object && ((l)object).var_l_c != null && ((l)object).var_l_c.var_short_b <= 0) {
                    ((m)object).d(true);
                    e.var_c_a.i = null;
                    break;
                }
                switch (((m)object).var_short_arr_a[11]) {
                    case 3: {
                        e.var_j_arr_arr_a[1][4].b((Graphics)l2, 153, n8, n9, 0);
                        break block8;
                    }
                    case 0: 
                    case 2: {
                        int n11 = n9;
                        int n12 = n8;
                        l l9 = l2;
                        Object object4 = object;
                        int n13 = -16711936;
                        int n14 = -16777216;
                        if (((l)object4).var_l_c != null) {
                            int n15 = ((l)object4).var_l_c.var_short_b * 100 / ((l)object4).var_l_c.var_short_c;
                            if (e.var_c_a.var_int_e == 1004) {
                                n13 = -1;
                                if (var_short_arr_arr_f == var_short_arr_arr_a && var_boolean_g) {
                                    var_short_arr_arr_f = var_short_arr_arr_c;
                                } else if (var_short_arr_arr_f == var_short_arr_arr_c && var_boolean_g) {
                                    var_short_arr_arr_f = var_short_arr_arr_d;
                                } else if (var_short_arr_arr_f == var_short_arr_arr_d && var_boolean_g) {
                                    var_short_arr_arr_f = var_short_arr_arr_a;
                                    var_boolean_g = false;
                                }
                            } else {
                                var_short_arr_arr_f = var_short_arr_arr_a;
                                var_boolean_g = true;
                                if (n15 < 50) {
                                    n13 = -65536;
                                } else if (n15 < 80) {
                                    n13 = -256;
                                }
                            }
                        }
                        for (int i2 = 0; i2 < var_short_arr_arr_f.length; ++i2) {
                            int n16 = var_short_arr_arr_f[i2][0] + n12;
                            int n17 = var_short_arr_arr_f[i2][1] + n11;
                            short[] sArray = var_short_arr_arr_e[i2];
                            l9.setColor(n13);
                            p.c(sArray[0] + n16, sArray[1] + n17, sArray[2] + n16, sArray[3] + n17, sArray[4] + n16, sArray[5] + n17);
                            l9.setColor(n14);
                            p.d((Graphics)l9, sArray[0] + n16, sArray[1] + n17, sArray[2] + n16, sArray[3] + n17);
                            p.d((Graphics)l9, sArray[2] + n16, sArray[3] + n17, sArray[4] + n16, sArray[5] + n17);
                            p.d((Graphics)l9, sArray[4] + n16, sArray[5] + n17, sArray[0] + n16, sArray[1] + n17);
                        }
                        break block8;
                    }
                    default: {
                        ((g)object).var_h_a.void_a(((m)object).s < 0 ? -(-((m)object).s >> 8) : ((m)object).s >> 8, ((m)object).t < 0 ? -(-((m)object).t >> 8) : ((m)object).t >> 8);
                        ((g)object).d((Graphics)l2);
                    }
                }
                break;
            }
            case 1001: {
                l l10 = l2;
                l2 = object;
                object = l10;
                switch (l10.var_short_arr_a[4]) {
                    case 2: {
                        e.void_a(0, ((l)object).m);
                        e.a(0, (String)((l)object).var_java_lang_Object_a, ((m)object).s < 0 ? -(-((m)object).s >> 8) : ((m)object).s >> 8, ((m)object).t < 0 ? -(-((m)object).t >> 8) : ((m)object).t >> 8, 3);
                        break;
                    }
                    case 1: {
                        ((g)object).d((Graphics)l2);
                    }
                }
                break;
            }
            default: {
                l2.d((Graphics)object);
            }
        }
        Object object5 = graphics;
        l l11 = this;
        switch (l11.x) {
            case 2: 
            case 3: 
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                ((n)l11).f((Graphics)object5);
                break;
            }
            case 7: {
                object5 = l11;
                if (var_h_d == null) break;
                var_h_d.void_a(object5.var_h_a.var_int_a, object5.var_h_a.var_int_b + 10);
                var_h_d.void_b(1);
                var_h_d.void_a();
                break;
            }
            case 5: {
                object5 = l11;
                if (!object5.boolean_B() || var_l_d != object5 || !e.boolean_b() || e.var_c_a.var_int_e == 1015) break;
                g.a(var_h_b, object5.var_h_a.var_int_a, object5.var_h_a.var_int_b);
            }
        }
        if (e.var_boolean_p && l11.x != 8 && l11.var_h_a != null) {
            e.a(0, String.valueOf(l11.r) + ", " + l11.var_int_e, l11.var_h_a.var_int_a, l11.var_h_a.var_int_b, 0);
        }
    }

    public final void void_t() {
        this.var_short_b = 0;
        this.void_f(7);
    }

    public final void void_b(int n2, int n3, int n4) {
        this.void_e((n2 < 0 ? -(-n2 >> 8) : n2 >> 8) / 30 * 30 + 15 << 8, (n3 < 0 ? -(-n3 >> 8) : n3 >> 8) / 30 * 30 + 15 << 8);
        this.void_f(n4);
        n2 = Math.max(1, this.int_a());
        this.var_int_g = e.int_a(this.j - this.s, this.k - this.t) / n2;
    }

    final boolean boolean_c() {
        switch (this.x) {
            case 5: {
                if (this.var_int_e != 1006) break;
                return true;
            }
        }
        return false;
    }

    final void void_u() {
        if (this.var_h_a.int_b() == this.var_h_a.int_e() - 1) {
            int n2 = this.int_c(4);
            if (n2 != -1) {
                this.void_f(n2);
                return;
            }
            this.void_f(0);
        }
    }

    private void m(int n2) {
        if (this.var_int_e != n2) {
            this.n(4);
        }
        if (this.var_int_a != -1) {
            n2 = this.var_int_a;
        }
        this.var_int_b = this.int_h(n2);
        if (this.var_int_b != -1) {
            int n3 = this.int_c(3);
            if (n3 != Short.MIN_VALUE) {
                this.var_int_g = n3 << 8;
            } else if (this.int_c(2) == Short.MAX_VALUE) {
                this.h = 768;
            }
        } else {
            this.var_int_g = 0;
        }
        this.var_int_e = n2;
        this.var_int_f = p.c_;
        this.n(1);
    }

    private void n(int n2) {
        switch (n2) {
            case 1: {
                this.void_v();
                return;
            }
            case 4: {
                this.void_w();
            }
        }
    }

    void void_v() {
        switch (this.x) {
            case 5: {
                switch (this.var_int_e) {
                    case 1006: {
                        this.void_b(39);
                        break;
                    }
                    case 1009: 
                    case 1010: 
                    case 1022: 
                    case 1023: {
                        this.h = 0;
                    }
                }
                if (!this.boolean_D() || !(this.var_l_c instanceof n)) break;
                this.var_l_c.void_f(0);
            }
        }
    }

    void void_w() {
        switch (this.x) {
            case 5: {
                switch (this.var_int_e) {
                    case 1006: {
                        this.void_b(40);
                    }
                }
            }
        }
    }

    final int int_c(int n2) {
        int n3 = n2;
        n2 = this.var_int_b;
        if (n2 < 0) {
            return -1;
        }
        return this.var_short_arr_arr_b[n2][n3];
    }

    final boolean boolean_l() {
        if (this instanceof n && ((n)this).j != null) {
            return ((n)this).j.var_int_e == 1001 || ((n)this).j.var_int_e == 1002 || ((n)this).j.var_int_e == 1003;
        }
        return this.var_int_e == 1 || this.var_int_e == 2 || this.var_int_e == 16;
    }

    private int int_h(int n2) {
        if (this.var_short_arr_arr_b == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.var_short_arr_arr_b.length; ++i2) {
            if (this.var_short_arr_arr_b[i2][0] != n2) continue;
            return i2;
        }
        return -1;
    }

    final boolean boolean_m() {
        return this.boolean_f(this.j, this.k);
    }

    final boolean boolean_n() {
        return e.int_a(this.s - this.j < 0 ? -(-(this.s - this.j) >> 8) : this.s - this.j >> 8, this.t - this.k < 0 ? -(-(this.t - this.k) >> 8) : this.t - this.k >> 8) < (this.var_int_g < 0 ? -(-this.var_int_g >> 8) : this.var_int_g >> 8);
    }

    private boolean a(m m2, int n2, int n3) {
        if (m2.boolean_b(8) || !this.b(m2, n2)) {
            return false;
        }
        n2 = p.int_e(m2.s - this.s, m2.t - this.t);
        n2 = p.int_g(n2 -= p.int_d(this.v)) >= p.int_g(n3) ? 1 : 0;
        return (n2 & this.boolean_a(m2, 1)) != 0;
    }

    final boolean a(l l2, int n2, int n3, boolean bl) {
        if (bl && (this.x != 18 || l2.x != 18) && this.var_short_d == l2.var_short_d || l2.var_short_b <= 0) {
            return false;
        }
        return this.a((m)l2, n2, n3);
    }

    public final void void_x() {
        if (l > 10000 && e.boolean_b()) {
            this.f(p.c_ % 8 > 4);
            if (l > 4000) {
                this.l(8);
                this.d(true);
            }
        }
    }

    final boolean boolean_a(l l2) {
        return l2.x == 28 && this instanceof c || l2.x != 28;
    }

    final boolean boolean_a(m m2, int n2) {
        return this.boolean_a(m2.s, m2.t, n2, null);
    }

    final boolean boolean_a(int n2, int n3, int n4, int[] nArray) {
        return this.a(n2, n3, n4, nArray, false);
    }

    private boolean a(int n2, int n3, int n4, int[] nArray, boolean n5) {
        int n6 = this.s;
        int n7 = this.t;
        int n8 = n2;
        int n9 = n3;
        if (n5 != 0) {
            n8 = n2 ^ (n6 ^= n2);
            n6 ^= n8;
            n9 = n3 ^ (n7 ^= n3);
            n7 ^= n9;
        }
        if (nArray != null) {
            nArray[0] = n8;
            nArray[1] = n9;
        }
        n2 = n8 - n6;
        n3 = n9 - n7;
        n5 = n2 / 7680;
        if (Math.abs(n3) > Math.abs(n2)) {
            n5 = n3 / 7680;
        }
        if ((n5 = Math.abs(n5) + 1) < 1) {
            return true;
        }
        n2 /= n5;
        n3 /= n5;
        n8 = 1;
        if (n4 == 5) {
            n8 = 2;
        }
        while (n8 <= n5) {
            if (this.boolean_b((n6 + n2 * n8 < 0 ? -(-(n6 + n2 * n8) >> 8) : n6 + n2 * n8 >> 8) / 30, (n7 + n3 * n8 < 0 ? -(-(n7 + n3 * n8) >> 8) : n7 + n3 * n8 >> 8) / 30, n4)) {
                if (nArray != null) {
                    nArray[0] = n6 + n2 * n8;
                    nArray[1] = n7 + n3 * n8;
                }
                return false;
            }
            ++n8;
        }
        return true;
    }

    final m m_a(int n2, int n3) {
        return this.m_a(n2, n3, 45);
    }

    final m m_a(int n2, int n3, int n4) {
        Vector vector = n2 == 3 && e.var_m_a != null ? ((f)e.var_m_a).var_java_util_Vector_a : e.var_java_util_Vector_d;
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            m m2 = (m)vector.elementAt(i2);
            if (n2 != -1 && !m2.boolean_e(n2) || !this.b(m2, n3, 45)) continue;
            return m2;
        }
        return null;
    }

    private boolean b(m m2, int n2, int n3) {
        return m2.s != this.j && m2.t != this.k && this.a(m2, n2, n3);
    }

    public final int int_b(int n2, int n3) {
        return e.int_a(n2 - this.s, n3 - this.t);
    }

    boolean boolean_o() {
        return this.var_int_e == 7 || this.var_int_e == 6 || this.var_int_e == 18 || this.var_int_e == 19 || this.var_int_e == 20 || this.var_int_e == 17 || this.var_int_e == 20;
    }

    final int[] int_arr_c() {
        return this.int_arr_a(0);
    }

    final int[] int_arr_a(int n2) {
        m.c[0] = this.s;
        m.c[1] = this.t;
        j j2 = this.var_h_a.var_j_a;
        int n3 = this.var_h_a.int_a();
        int n4 = this.var_h_a.int_b();
        int[] nArray = j2.int_arr_a(this.var_h_a.int_c());
        if (nArray == null) {
            return m.c;
        }
        if (n2 << 1 > nArray.length) {
            return m.c;
        }
        int[] nArray2 = j2.a(this.var_h_a.int_c(), n2, m.c);
        if (nArray2 != null) {
            int n5 = j2.int_b(n3, n4);
            if ((n5 & 1) != 0) {
                nArray2[0] = -nArray2[0];
            }
            if ((n5 & 2) != 0) {
                nArray2[1] = -nArray2[1];
            }
            nArray2[0] = nArray2[0] + j2.int_c(n3, n4);
            nArray2[1] = nArray2[1] + j2.int_d(n3, n4);
            m.c[0] = this.s + (nArray2[0] << 8);
            m.c[1] = this.t + (nArray2[1] << 8);
        }
        return m.c;
    }

    final l l_a() {
        return this;
    }

    static void void_y() {
        l.a(null, false);
    }

    static void a(m m2, boolean bl) {
        if (m2 != null && bl) {
            if (var_l_e == null) {
                var_l_e = e.l_c();
            }
            if (m2.x == 5) {
                var_l_e.void_a(m2.s, m2.t);
            } else if (m2 instanceof n) {
                var_l_e.void_a(m2.s, m2.t - 6400);
            }
            var_l_e.void_H();
            var_l_e.k(8);
            return;
        }
        if (var_l_e != null) {
            var_l_e.d(true);
            var_l_e = null;
        }
    }

    final int int_d() {
        return this.int_i(1);
    }

    private int int_i(int n2) {
        int n3 = this.int_d(n2 * 30 << 8) < 0 ? -(-this.int_d(n2 * 30 << 8) >> 8) : this.int_d(n2 * 30 << 8) >> 8;
        int n4 = this.int_e(n2 * 30 << 8) < 0 ? -(-this.int_e(n2 * 30 << 8) >> 8) : this.int_e(n2 * 30 << 8) >> 8;
        return e.int_c(n3 / 30, n4 / 30);
    }

    static boolean boolean_b(l l2) {
        boolean bl = false;
        int n2 = l2.v;
        for (int i2 = 0; i2 < 2; ++i2) {
            l2.v = i2 == 0 ? 0 : 180;
            for (int i3 = 1; i3 <= 2; ++i3) {
                if (l2.int_i(i3) == 16 || l2.int_i(i3) == 20 || l2.int_i(i3) == 17) {
                    l2.v = n2;
                    return false;
                }
                bl = true;
            }
        }
        l2.v = n2;
        return bl;
    }

    final boolean boolean_c(l l2) {
        int n2 = p.int_e(l2.s - this.s, l2.t - this.t);
        int n3 = n2 - p.int_d(this.v);
        return p.int_f(n3) > 0;
    }

    final int[] int_arr_a() {
        this.var_int_arr_a = this.a(this.s, this.t, this.var_int_arr_a);
        return this.var_int_arr_a;
    }

    final int[] a(int n2, int n3, int[] nArray) {
        return this.int_arr_a(n2, n3, this.v, nArray);
    }

    private int[] int_arr_a(int n2, int n3, int n4, int[] nArray) {
        if (nArray == null) {
            nArray = new int[4];
        }
        switch (this.x) {
            case 2: 
            case 3: 
            case 5: 
            case 9: 
            case 11: 
            case 18: 
            case 20: 
            case 21: 
            case 23: 
            case 24: 
            case 34: {
                nArray[0] = nArray[2] = n2;
                nArray[1] = nArray[3] = n3;
                n2 = 3584;
                n3 = 3072;
                if (this.x == 5) {
                    n2 = 10496;
                    n3 = 4096;
                    if (m.boolean_f(n4)) {
                        n3 = 10496;
                        n2 = 4096;
                    }
                }
                e.a(nArray, n2, n3);
                break;
            }
            case 12: 
            case 1001: {
                break;
            }
            default: {
                this.int_arr_a(nArray);
            }
        }
        return nArray;
    }

    final boolean boolean_p() {
        return this.var_short_b > 0;
    }

    final boolean boolean_q() {
        return l > this.int_a() * 1000 / a.e;
    }

    final void void_z() {
        if (this.boolean_b(0x40000000)) {
            boolean bl = true;
            if (this instanceof n && ((n)this).j != null) {
                bl = false;
            }
            this.b(bl);
        }
    }

    void void_A() {
        if (this.var_g_a != null) {
            this.var_g_a.void_a(this.s, this.t + -10);
            this.var_g_a.u = this.u;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    void b(boolean bl) {
        if (bl && !this.boolean_b(8)) {
            if (this.var_g_a == null) {
                if (!this.boolean_b(0x40000000)) return;
                this.var_g_a = e.g_a(this);
                return;
            }
            this.var_g_a.k(8);
            return;
        }
        this.void_B();
    }

    public void void_B() {
        if (this.var_g_a != null) {
            this.var_g_a.d(true);
            this.var_g_a = null;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void b(m var1_7, int var2_18, int var3_22, int var4_27, int var5_38) {
        switch (var2_18) {
            case 20: {
                v0 = this;
                var2_18 = var4_27;
                var1_8 = var3_22;
                this = (l)var1_7;
                var6_42 = v0;
                var3_22 = this.var_short_arr_a[2];
                this.a(var6_42, 1000, var1_8, var2_18, 0);
                if (!(var6_42 instanceof n)) {
                    var6_42.var_short_b = (short)Math.max(0, var6_42.var_short_b - var3_22);
                }
                switch (var6_42.x) {
                    case 11: {
                        var5_39 = this;
                        var4_28 = var6_42;
                        var6_42.var_java_lang_Object_a = var5_39.l_c();
                        if (var4_28.var_short_b <= 0) {
                            if (var5_39.l_c() != null && var5_39.l_c().var_l_f == var4_28) {
                                var5_39.l_c().var_l_f = null;
                            }
                            var4_28.var_java_lang_Object_a = null;
                            var4_28.var_short_b = 0;
                            var4_28.void_t();
                            var4_28.void_a((l)((n)var4_28.var_java_lang_Object_a));
                            break;
                        }
                        if (System.currentTimeMillis() - var4_28.var_long_a <= (long)var4_28.var_short_arr_a[18] && !var4_28.var_boolean_f) break;
                        var4_28.var_long_a = System.currentTimeMillis();
                        var4_28.var_boolean_f = false;
                        var4_28.void_f(6);
                        break;
                    }
                    case 2: 
                    case 9: 
                    case 18: 
                    case 20: 
                    case 34: {
                        ((n)var6_42).b((l)this, var3_22);
                        break;
                    }
                    case 28: {
                        var4_29 = var6_42;
                        if (var4_29.var_short_b > 0) break;
                        var4_29.R();
                        break;
                    }
                    case 13: {
                        var4_30 = var6_42;
                        var4_30.void_f(6);
                    }
                }
                if (var6_42.var_short_b > 0) {
                    var4_31 = var6_42;
                    var5_38 = -1;
                    switch (var4_31.x) {
                        case 2: 
                        case 9: 
                        case 11: 
                        case 18: 
                        case 20: 
                        case 34: {
                            var5_38 = 4;
                            break;
                        }
                        case 13: {
                            var5_38 = 6;
                        }
                    }
                    var0_1 = var5_38;
                    if (var0_1 != -1) {
                        e.a(1, var1_8, var2_18, 7, var0_1, null);
                    }
                }
                return;
            }
            case 19: {
                var6_43 = this;
                var6_43.void_I();
                switch (var6_43.x) {
                    case 11: {
                        var6_43.void_f();
                        return;
                    }
                    case 3: 
                    case 9: {
                        ((n)var6_43).X();
                    }
                }
                return;
            }
            case 18: {
                if (!this.boolean_o()) {
                    this.void_f(0);
                    if (this instanceof n) {
                        this = (n)this;
                        if (this.j != null) {
                            this.j.void_f(0);
                        }
                    }
                }
                p.s();
                return;
            }
            case 13: {
                this.void_n();
                if (e.var_int_H == 19 && this.var_short_arr_arr_b != null) {
                    this.void_f(this.var_int_e);
                }
                return;
            }
            case 17: {
                var6_44 = this;
                switch (var6_44.x) {
                    case 2: {
                        if (var6_44.var_int_e == 1057) {
                            var6_44.void_f(0);
                        }
                        c.void_f();
                        return;
                    }
                    case 5: {
                        var6_44.h = 0;
                        var6_44.var_int_g = 0;
                        if (var6_44.var_l_c instanceof c || var6_44.var_long_a > 0L) break;
                        var0_2 = p.int_d(0, 100);
                        if (var0_2 < 30) {
                            var6_44.boolean_a(var6_44.v + 180);
                        } else if (var0_2 < 60) {
                            var6_44.boolean_a(var6_44.v - 45);
                        } else {
                            var6_44.boolean_a(var6_44.v + 45);
                        }
                        var6_44.h(false);
                        var6_44.var_long_a = 5L;
                        return;
                    }
                    case 21: {
                        var6_44.var_l_c.h = 0;
                        var6_44.var_l_c.var_int_g = 0;
                        ((l)var6_44.var_java_lang_Object_a).h = 0;
                        ((l)var6_44.var_java_lang_Object_a).var_int_g = 0;
                        return;
                    }
                    default: {
                        if (var6_44 instanceof n) {
                            var1_7 = (n)var6_44;
                            if (var1_7.boolean_J()) {
                                var6_44.v = p.int_d(0, 100) < 50 ? (var6_44.v += 45) : (var6_44.v -= 45);
                                var6_44.void_q();
                                return;
                            }
                            var0_3 = true;
                            if (var6_44.var_int_e == 2 && var1_7.boolean_M()) {
                                var0_3 = false;
                            }
                        } else {
                            var0_3 = true;
                        }
                        if (!var0_3 || var6_44.var_l_f != null && var6_44.var_int_e == 2) break;
                        var6_44.v = p.int_d(0, 360);
                        var6_44.void_f(0);
                    }
                }
                return;
            }
            case 28: {
                if (this instanceof n) {
                    ((n)this).i(-1, -1);
                }
                if (l.var_l_e != null) {
                    l.var_l_e.void_f(-2);
                    l.var_l_e = null;
                }
                this.void_f(0);
                return;
            }
            case 33: {
                this.void_h(var5_38);
                return;
            }
            case 32: {
                var6_45 = this;
                switch (var6_45.x) {
                    case 5: {
                        var6_45.var_byte_c;
                        var6_45.i = 96;
                    }
                }
                break;
            }
            case 10: {
                this.void_C();
                return;
            }
            case 39: {
                ++this.u;
                this.void_A();
                return;
            }
            case 40: {
                --this.u;
                this.void_A();
                return;
            }
        }
        block35 : switch (this.x) {
            case 100: {
                v1 = this;
                v2 = var2_18;
                v3 = var3_22;
                var3_22 = var4_27;
                var2_18 = v3;
                var1_9 = v2;
                this = var1_7;
                var6_45 = v1;
                switch (var1_9) {
                    case 1000: {
                        if (var6_45.var_int_e != 0) break;
                        var6_45.void_a((l)this, var2_18, var3_22);
                        var6_45.void_f(1000);
                        break block35;
                    }
                    case 1001: {
                        var6_45.void_f(1001);
                    }
                }
                return;
            }
            case 104: {
                v4 = this;
                var1_10 = var2_18;
                this = var1_7;
                var6_45 = v4;
                switch (var1_10) {
                    case 1000: {
                        e.b(var6_45, 0, 0, (l)this);
                        var6_45.void_f(1052);
                    }
                }
                return;
            }
            case 101: {
                var0_4 = var2_18;
                var6_45 = this;
                switch (var0_4) {
                    case 1000: {
                        var6_45.void_f(7);
                        break block35;
                    }
                    case 1001: {
                        var6_45.void_f(7);
                    }
                }
                return;
            }
            case 11: {
                v5 = this;
                v6 = var2_18;
                var2_18 = var5_38;
                var1_11 = v6;
                this = var1_7;
                var6_45 = v5;
                switch (var1_11) {
                    case 15: {
                        switch (var2_18) {
                            case 3: 
                            case 4: {
                                var6_45.var_java_lang_Object_a = null;
                                var6_45.var_l_f = null;
                                var6_45.var_short_b = 0;
                                var6_45.void_t();
                                var6_45.void_a((l)((n)this));
                            }
                        }
                        break block35;
                    }
                    case 1000: {
                        if (var6_45.var_l_f != null && var6_45.boolean_q()) {
                            var6_45.void_b((m)var6_45.var_l_f);
                            var6_45.void_a((m)var6_45.var_l_f);
                            break block35;
                        }
                        ** GOTO lbl259
                    }
                    case 24: {
                        switch (var6_45.var_short_arr_a[4]) {
                            case 0: {
                                this = e.var_l_arr_b;
                                var4_27 = e.var_int_y;
                                for (var5_38 = 0; var5_38 < var4_27; ++var5_38) {
                                    var3_23 = this[var5_38];
                                    if (var3_23.x != 11 || var6_45.boolean_b(8) || var3_23.var_short_b <= 0) continue;
                                    var6_45.var_l_f = (l)var6_45.var_java_lang_Object_a;
                                    var6_45.var_java_lang_Object_a = (l)var6_45.var_java_lang_Object_a;
                                    var6_45.void_b(1000);
                                }
                                ** GOTO lbl259
                            }
                            case 1: {
                                var6_45.var_l_f = (l)var6_45.var_java_lang_Object_a;
                                var6_45.void_b(1000);
                                break;
                            }
                        }
                        break block35;
                    }
                    case 1001: {
                        var2_19 = var6_45;
                        if (l.l < p.int_d(2000, 6000)) break block35;
                        var3_24 = var2_19;
                        m.b[0] = var3_24.var_short_arr_a[5] << 8;
                        m.b[1] = var3_24.var_short_arr_a[6] << 8;
                        m.b[2] = m.b[0] + (var3_24.var_short_arr_a[7] << 8);
                        m.b[3] = m.b[1] + (var3_24.var_short_arr_a[8] << 8);
                        this = m.b;
                        var2_19.void_e(p.int_d((int)this[0], (int)this[2]), p.int_d((int)this[1], (int)this[3]));
                        var2_19.void_f(2);
                        break block35;
                    }
                    case 1002: {
                        var2_20 = var6_45;
                        if (l.l < p.int_d(2000, 6000)) break block35;
                        var2_20.void_f(0);
                        break block35;
                    }
                    case 1003: {
                        if (!var6_45.boolean_b(8)) {
                            var6_45.void_f(5);
                        }
                    }
lbl259:
                    // 6 sources

                    default: {
                        return;
                    }
                }
            }
            case 5: {
                v7 = this;
                v8 = var2_18;
                v9 = var3_22;
                var3_22 = var4_27;
                var2_18 = v9;
                var1_12 = v8;
                this = var1_7;
                var6_45 = v7;
                switch (var1_12) {
                    case 1000: {
                        var4_32 = (n)this;
                        this = var6_45;
                        if (l.var_l_d == this) {
                            l.var_l_d = null;
                        }
                        this.var_l_c = var4_32;
                        this.var_short_arr_a[17] = (short)(var4_32 == e.var_c_a ? 2 : 1);
                        if (!this.boolean_b(0x20000000)) {
                            this.void_f(1001);
                        }
                        super.h(false);
                        if (this.var_short_arr_a[4] == 2) {
                            var5_40 = this;
                            if (var5_40.var_l_c != null) {
                                var5_40.var_l_c.v = var5_40.v;
                                var5_40.var_l_c.void_q();
                            }
                        }
                        if (this.var_i_a != null || var4_32.var_i_a != null) {
                            if (this.var_i_a != null && this.var_i_a.var_int_a != 4) {
                                if (this.var_i_a.var_short_arr_a[1] == 6) {
                                    c.var_l_b = this;
                                    e.void_f();
                                }
                                this.var_i_a.void_b(1013);
                            }
                            if (var4_32.var_i_a != null && var4_32.var_i_a.var_int_a != 4) {
                                var4_32.var_i_a.void_b(1013);
                            }
                        }
                        var4_32.void_a(this.s, this.t + 1);
                        if (!this.boolean_b(0x200000)) break;
                        this.k(0x200000);
                        break;
                    }
                    case 1001: {
                        var4_33 = (n)this;
                        this = var6_45;
                        var6_45.var_l_c = null;
                        if (var4_33 == e.var_c_a) {
                            l.var_l_d = this;
                        }
                        this.var_short_arr_a[17] = 0;
                        this.var_short_arr_a[19] = 0;
                        this.var_l_f = null;
                        var5_41 = this;
                        var3_25 = e.var_l_arr_b;
                        var4_34 = e.var_int_y;
                        var7_46 = 0;
                        while (var7_46 < var4_34) {
                            var2_21 = var3_25[var7_46];
                            switch (var2_21.x) {
                                case 3: 
                                case 9: 
                                case 11: 
                                case 20: {
                                    if (!var5_41.boolean_a(var2_21) || var2_21.boolean_b(8)) ** GOTO lbl318
                                    v10 = true;
                                    ** GOTO lbl323
                                }
lbl318:
                                // 2 sources

                                default: {
                                    ++var7_46;
                                    break;
                                }
                            }
                        }
                        v10 = false;
lbl323:
                        // 2 sources

                        if (v10) {
                            this.void_f(1001);
                            this.h = super.int_g();
                            this.var_int_g = 512;
                            break;
                        }
                        this.var_int_g = 0;
                        this.h = 0;
                        this.void_f(0);
                        break;
                    }
                    case 1003: {
                        var6_45.m = 1003;
                        break;
                    }
                    case 1002: {
                        var6_45.m = 1002;
                        break;
                    }
                    case 1004: {
                        var6_45.void_g(var2_18, var3_22);
                        break;
                    }
                    case 27: {
                        var6_45.void_f(1016);
                        break;
                    }
                    case 25: {
                        if (var6_45.var_l_c == null || !((n)var6_45.var_l_c).boolean_g(2)) break;
                        var6_45.var_l_f = (l)this;
                        var6_45.void_g(var2_18, var3_22);
                        break;
                    }
                    case 29: {
                        this = var6_45;
                        this.var_short_arr_a[17] = 0;
                        this.var_short_arr_a[19] = 0;
                        this.void_f(0);
                        if (this.var_l_c == null) break;
                        this.var_l_c.void_b(29);
                        break;
                    }
                    case 1006: {
                        var4_35 = this;
                        this = var6_45;
                        if (!(this.var_l_c instanceof n)) break;
                        super.void_b((l)var4_35);
                    }
                }
                var4_36 = var1_12;
                this = var6_45;
                if (this.var_i_a != null) {
                    switch (var4_36) {
                        case 1000: {
                            if (!i.boolean_a(this.var_i_a) || this.var_i_a.var_short_arr_a[1] != 19) break;
                            this.var_i_a.void_a((m)i.l_a(this.var_i_a.var_short_arr_a[13]));
                            e.var_boolean_w = true;
                            e.var_boolean_c = false;
                            break block35;
                        }
                        case 29: {
                            if (this.var_i_a.var_short_arr_a[1] != 22) break;
                            this.var_i_a.h();
                        }
                    }
                }
                return;
            }
            case 2: 
            case 3: 
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                ((n)this).c(var1_7, var2_18, var3_22, var4_27, var5_38);
                return;
            }
            case 22: {
                var0_5 = var2_18;
                var6_45 = this;
                switch (var0_5) {
                    case 1000: {
                        var6_45.k(8192);
                        if (!e.var_boolean_f || !l.boolean_F()) {
                            var6_45.k(8);
                        } else {
                            var6_45.l(8);
                        }
                        var6_45.void_f(0);
                        var6_45.void_H();
                        var6_45.var_boolean_e = false;
                        e.var_l_a = var6_45;
                        e.var_java_util_Vector_b.addElement(var6_45);
                        break block35;
                    }
                    case 1001: {
                        if (var6_45 == e.var_l_a) {
                            e.var_l_a = null;
                            e.var_java_util_Vector_b.removeElement(var6_45);
                        }
                        if (l.boolean_F() && var6_45.var_l_c != null) {
                            var6_45.var_l_c.void_b(1000);
                            ++e.D;
                        } else {
                            e.a(true);
                        }
                        var6_45.d(false);
                        var6_45.l(8200);
                    }
                }
                return;
            }
            case 102: {
                v11 = this;
                v12 = var2_18;
                v13 = var3_22;
                var3_22 = var4_27;
                var2_18 = v13;
                var1_13 = v12;
                this = var1_7;
                var6_45 = v11;
                switch (var1_13) {
                    case 1000: {
                        var6_45.void_e(var2_18, var3_22);
                        var6_45.void_f(1000);
                        e.void_c(55);
                        var6_45.var_int_g = var6_45.var_short_arr_a[4] << 8;
                        var6_45.var_l_c = (l)this;
                        break block35;
                    }
                    case 1002: {
                        var6_45.void_f(0);
                    }
                }
                return;
            }
            case 31: {
                v14 = this;
                v15 = var2_18;
                var2_18 = var5_38;
                var1_14 = v15;
                this = var1_7;
                var6_45 = v14;
                switch (var1_14) {
                    case 15: {
                        var4_27 = var2_18;
                        var3_26 = var6_45;
                        switch (var4_27) {
                            case 3: {
                                var3_26.var_short_b = (short)Math.max(0, var3_26.var_short_b - this.var_short_arr_a[4]);
                                if (var3_26.var_short_b <= 0) {
                                    var3_26.a(false);
                                    var3_26.void_f(10);
                                    var3_26.d(false);
                                } else {
                                    ** GOTO lbl446
                                }
                            }
                        }
                    }
                }
lbl446:
                // 5 sources

                return;
            }
            case 28: {
                var1_15 = var5_38;
                var0_6 = var2_18;
                var6_45 = this;
                switch (var0_6) {
                    case 15: {
                        if (var1_15 != 3) break;
                        var6_45.R();
                    }
                }
                return;
            }
            case 27: 
            case 32: {
                v16 = this;
                v17 = var2_18;
                v18 = var3_22;
                var3_22 = var4_27;
                var2_18 = v18;
                var1_16 = v17;
                this = var1_7;
                var6_45 = v16;
                switch (var1_16) {
                    case 1000: {
                        v19 = var2_18;
                        var2_18 = var3_22;
                        var5_38 = v19;
                        var4_37 = this;
                        this = var6_45;
                        var6_45.var_l_c = (l)var4_37;
                        this.j = var5_38;
                        this.k = var2_18;
                        var1_17 = this.var_l_c;
                        var1_17.int_arr_a(0);
                        this.void_a(m.c[0], this.var_l_c.t);
                        this.v = this.var_l_c.v;
                        this.m = 5120;
                        this.u = this.var_l_c.t - m.c[1] << 1;
                        this.void_f(2001);
                        switch (this.x) {
                            case 27: {
                                this.void_a(7);
                                break;
                            }
                            case 32: {
                                this.void_a(8);
                            }
                        }
                        var3_22 = e.int_e(this.u, 5120, -1200);
                        this.var_int_g = e.int_a(this.j - this.s, this.k - this.t) / var3_22;
                        return;
                    }
                    case 1002: {
                        var6_45.void_f(1001);
                        return;
                    }
                    case 1001: {
                        var6_45.void_f(2003);
                    }
                }
            }
        }
    }

    void void_C() {
        switch (this.x) {
            case 5: {
                l l2 = this;
                if (l2.var_l_c == null || l2.var_l_c.x != 9 || l2.var_l_c.var_short_arr_a[11] != 8) break;
                l2.var_l_c.void_f(-2);
                l2.var_l_c = null;
            }
        }
        this.var_l_c = null;
        this.var_java_lang_Object_a = null;
        this.var_l_f = null;
        this.var_h_e = null;
        this.void_B();
    }

    void void_h(int n2) {
        byte by = this.var_byte_c;
        this.var_byte_c = (byte)(n2 == 255 ? n2 : n2 & 0x3F);
        if (by != this.var_byte_c) {
            this.a(this, 32, 0, 0, by);
        }
        switch (this.x) {
            case 5: {
                if (this.var_l_c instanceof n) {
                    this.var_l_c.void_a(this.s, this.t + 1);
                    this.var_l_c.u = this.u;
                }
                this.h(false);
            }
        }
    }

    final void c(boolean bl) {
        super.c(bl);
        this.b(bl);
    }

    final void b_() {
        if (this == c.var_l_b && !(this.var_l_c instanceof n)) {
            this.f(false);
        }
    }

    public void a(r r2) {
        if (this.boolean_b(16384)) {
            return;
        }
        super.a(r2);
        short s = this.var_short_b;
        r r3 = r2;
        r3.a(s, 2);
        s = (short)this.var_int_e;
        r3 = r2;
        r3.a(s, 2);
    }

    public void b(r r2) {
        if (this.boolean_b(16384)) {
            return;
        }
        super.b(r2);
        Object object = r2;
        this.var_short_b = (short)((r)object).int_a(2);
        object = r2;
        short s = (short)((r)object).int_a(2);
        if (this instanceof n) {
            object = (n)this;
            if (this instanceof c) {
                s = 0;
            }
            ((n)object).void_P();
        }
        this.void_f(s);
    }

    final void void_D() {
        this.var_h_e = new h(e.var_j_arr_arr_a[0][2], 0, 0);
        this.var_short_arr_arr_b = o.c;
        this.i = 96;
        if (this.var_short_b == 0 && this.boolean_b(0x201000)) {
            this.var_short_c = (short)100;
            this.var_short_b = (short)100;
        }
        this.void_i(this.var_short_arr_a[4]);
    }

    private int int_g() {
        if (this.var_short_arr_a[17] == 1) {
            if (this.boolean_b(16384)) {
                return (int)((double)this.var_short_arr_a[12] * 1.5) >> 1;
            }
            return (int)((double)this.var_short_arr_a[12] * 1.5);
        }
        int n2 = (int)((double)this.var_short_arr_a[12] * 1.5);
        if (this.var_int_e == 1002) {
            n2 = (int)((double)this.var_short_arr_a[13] * 1.5);
        } else if (this.var_int_e == 1003) {
            n2 = (int)((double)this.var_short_arr_a[14] * 1.5);
        }
        return n2;
    }

    private void void_g(int n2, int n3) {
        this.j = n2;
        this.k = n3;
        if (this.var_int_e != 2) {
            this.void_f(2);
        }
    }

    private void void_a() {
        if (this.m == 1003 || this.var_l_f != null) {
            return;
        }
        if (this.var_int_e == 2 && this.boolean_C()) {
            this.void_f(1017);
        }
        if (this.var_short_arr_a[17] != 1) {
            return;
        }
        if (this.boolean_a(this.j, this.k, 2)) {
            if (this.var_short_arr_a[19] == 4) {
                this.var_short_arr_a[17] = 0;
                this.var_short_arr_a[19] = 0;
                this.h = 0;
                e.void_c(41);
                this.void_f(0);
            } else if (this.boolean_u() && !this.boolean_A()) {
                this.void_E();
            } else {
                m m2 = this.m_a(0, 26, 45);
                if (m2 != null) {
                    this.void_a(m2);
                } else if (this.var_int_e != 13 && this.var_int_e != 1024 && this.var_int_e != 1025 && this.var_int_e != 1026 && this.var_int_e != 1027) {
                    // empty if block
                }
            }
        } else if (this.var_int_g > 0 && (double)this.var_int_g < (double)this.var_short_arr_a[9] * 1.5 && 1001 != this.var_int_e) {
            this.void_f(1001);
        } else if ((double)this.var_int_g >= (double)this.var_short_arr_a[9] * 1.5 && (double)this.var_int_g < (double)this.var_short_arr_a[10] * 1.5 && 1002 != this.var_int_e) {
            this.void_f(1002);
        } else if ((double)this.var_int_g >= (double)this.var_short_arr_a[10] * 1.5 && 1003 != this.var_int_e) {
            this.void_f(1003);
        }
        if (this.var_long_a > 0L) {
            --this.var_long_a;
            return;
        }
        if (p.c_ % 5 == 0 && this.boolean_u()) {
            int n2 = this.k;
            int n3 = this.j;
            this.void_d(n3, n2);
        }
    }

    final void void_E() {
        m m2 = null;
        int n2 = -1;
        int n3 = 26;
        if (this.var_l_c instanceof n) {
            n n4 = (n)this.var_l_c;
            if (n4.x != 2 && n4.var_short_arr_a[5] == 11) {
                if (n4.boolean_t()) {
                    m2 = n4.l_b();
                } else {
                    this.void_b(29);
                }
            } else if (n4.boolean_O()) {
                n2 = 3;
                n3 = 150;
            }
        } else if (this.var_l_c != null && this.var_l_c.x == 22) {
            if (this.boolean_t()) {
                m2 = this.l_b();
            } else {
                this.void_b(29);
                return;
            }
        }
        if (m2 == null) {
            m2 = this.m_a(n2, n3, 45);
        }
        if (m2 != null) {
            if (this.var_l_c instanceof n) {
                this.var_l_c.j = m2.s;
                this.var_l_c.k = m2.t;
            }
            this.void_a(m2);
        }
    }

    private boolean boolean_A() {
        if (this.boolean_a(this.j, this.k, 3)) {
            if (this.var_l_c instanceof n) {
                n n2 = (n)this.var_l_c;
                if (n2.x != 2 && n2.int_h() == 11 && !n2.boolean_t()) {
                    this.void_b(29);
                    return true;
                }
            } else if (this.var_short_arr_a[19] == 2 && !this.boolean_t()) {
                this.void_b(29);
                return true;
            }
        }
        return false;
    }

    private void h(boolean bl) {
        if (!this.boolean_b(0x20000000)) {
            if (bl) {
                this.void_d(45);
            } else {
                this.void_q();
            }
        }
        l l2 = this;
        if (l2.var_l_c instanceof n) {
            l2.var_l_c.v = l2.v;
            l2.var_l_c.void_q();
        }
        if (this.var_int_e != 1010 && this.var_int_e != 1009 && this.var_int_e != 1008 && this.var_g_a != null) {
            if (this.var_h_a.int_a() >= 168 && this.var_h_a.int_a() <= 171) {
                this.var_g_a.void_a(66 + this.int_b(90));
                return;
            }
            this.var_g_a.a(16 + this.int_b(45), -1, false);
        }
    }

    final boolean boolean_r() {
        return this.var_short_arr_a[4] == 1 || this.var_short_arr_a[4] == 2 || this.var_short_arr_a[4] == 3;
    }

    final boolean boolean_s() {
        return this.boolean_r() && this.var_short_arr_a[4] != 3;
    }

    private void void_c() {
        if (l > p.int_d(3000, 6000)) {
            this.void_f(13);
            int n2 = var_int_arr_e[p.int_d(0, var_int_arr_e.length)] + this.int_b(45);
            this.a(n2, 1, true);
        }
    }

    final void void_i(int n2) {
        this.var_short_arr_a[4] = (short)n2;
        if (this.var_short_arr_a[4] == 3) {
            this.void_f(1018);
            return;
        }
        this.void_f(0);
    }

    private boolean boolean_B() {
        return this.var_short_arr_a[4] == 1 || this.var_short_arr_a[4] == 3;
    }

    void void_j(int n2) {
        l l2 = (l)e.m_a(n2);
        if (l2 != null) {
            switch (this.x) {
                case 5: {
                    if (this.var_l_c instanceof c) break;
                    if (this.var_l_c instanceof n) {
                        this.var_short_arr_a[17] = 1;
                        ((n)this.var_l_c).d((m)l2);
                        this.var_boolean_c = true;
                        return;
                    }
                    this.var_l_c = l2;
                    this.var_short_arr_a[18] = 0;
                    this.var_short_arr_a[17] = 1;
                    this.var_short_arr_a[19] = 2;
                    if (e.C == 0) {
                        e.a((m)l2, 0, 0, 0);
                    }
                    this.void_E();
                }
            }
        }
    }

    boolean boolean_t() {
        switch (this.x) {
            case 5: {
                return this.var_l_c != null && this.var_short_arr_a[18] < e.C;
            }
        }
        return false;
    }

    l l_b() {
        l l2 = null;
        switch (this.x) {
            case 5: {
                l2 = this.var_l_c;
                this.var_short_arr_a[18] = (short)(this.var_short_arr_a[18] + 1);
                this.var_l_c = this.var_l_c.var_l_c;
            }
        }
        return l2;
    }

    private boolean boolean_C() {
        return this.var_short_arr_a[4] == 3 && this.var_short_arr_a[19] == 0 && !this.boolean_t();
    }

    private boolean boolean_D() {
        switch (this.var_int_e) {
            case 1006: 
            case 1008: 
            case 1009: 
            case 1010: 
            case 1013: 
            case 1014: 
            case 1015: {
                return true;
            }
        }
        return false;
    }

    final boolean boolean_u() {
        if (l2.var_short_arr_a[19] == 2) {
            return true;
        }
        if (l2.var_l_c != e.var_c_a && l2.var_l_c instanceof n) {
            l l2 = (n)l2.var_l_c;
            return ((n)l2).int_h() == 11;
        }
        return false;
    }

    final short short_a() {
        this.var_short_arr_a[20] = (short)p.int_d(0, 2);
        if (this.var_short_arr_a[20] == 1) {
            this.var_short_arr_a[20] = 0;
        }
        return this.var_short_arr_a[20];
    }

    private void c(int[] nArray) {
        int n2 = this.int_a(204);
        int n3 = this.s;
        int n4 = this.t;
        int n5 = this.var_int_g;
        while (n2-- > 0) {
            this.var_int_g += this.h;
            if (this.i < 100) {
                this.var_int_g = this.var_int_g * this.i / 100;
            }
            this.s = this.int_d(this.var_int_g);
            this.t = this.int_e(this.var_int_g);
        }
        nArray[0] = this.s;
        nArray[1] = this.t;
        this.s = n3;
        this.t = n4;
        this.var_int_g = n5;
    }

    private boolean boolean_E() {
        if (l2.var_l_f instanceof n) {
            l l2 = (n)l2.var_l_f;
            if (((n)l2).j == null) {
                return l2.var_int_g != 0;
            }
            return ((n)l2).j.var_int_g != 0;
        }
        return true;
    }

    private void void_f() {
        this.var_short_arr_a[5] = (short)((this.s >> 8) + this.var_short_arr_a[5]);
        this.var_short_arr_a[6] = (short)((this.t >> 8) + this.var_short_arr_a[6]);
    }

    final void void_a(l l2, int n2) {
        this.var_l_c = l2;
        this.void_g();
        this.var_int_g = this.var_short_arr_a[10] << 8;
        this.var_short_arr_a[11] = (short)n2;
        this.v = this.var_short_arr_a[5] > this.var_short_arr_a[4] ? 270 : 180;
        this.void_h();
    }

    private void void_g() {
        int n2;
        if (this.var_l_c == null || this.var_l_c.boolean_b(8)) {
            if (this == e.var_c_a.i) {
                e.var_c_a.a(this.var_l_c, 1002, 0, 0, 0);
                this.d(true);
            }
            return;
        }
        switch (this.var_l_c.x) {
            case 5: {
                n2 = 90;
                break;
            }
            case 11: 
            case 28: {
                n2 = 60;
                break;
            }
            default: {
                n2 = 75;
                if (!(this.var_l_c instanceof n)) break;
                n n3 = (n)this.var_l_c;
                if (n3.var_boolean_g) break;
                n2 = 63;
            }
        }
        this.var_short_arr_a[4] = 256;
        this.var_short_arr_a[5] = (short)(n2 << 8);
        this.var_short_arr_a[6] = 0;
        this.var_short_arr_a[7] = (short)(-(this.var_short_arr_a[5] >> 1));
        switch (this.var_l_c.x) {
            case 11: {
                this.var_short_arr_a[7] = (short)(this.var_short_arr_a[7] + 3840);
                this.var_short_arr_a[6] = (short)(this.var_short_arr_a[6] + -512);
            }
        }
    }

    static l l_a(l l2, int n2) {
        l l3 = e.l_b(n2);
        if (l3 != null) {
            l3.void_a(l2, n2);
        }
        return l3;
    }

    /*
     * Unable to fully structure code
     */
    private void void_h() {
        switch (this.var_short_arr_a[11]) {
            case 0: 
            case 3: {
                if (!this.boolean_b(8)) {
                    this.void_g();
                }
                if (this.var_l_c == null) break;
                var1_1 = this;
                var2_4 = false;
                if (var1_1.var_short_arr_a[5] > var1_1.var_short_arr_a[4]) {
                    var1_1.var_short_arr_a[9] = (short)e.int_a((int)var1_1.var_short_arr_a[9], var1_1.v, var1_1.var_int_g);
                    var1_1.var_short_arr_a[9] = (short)e.int_d((int)var1_1.var_short_arr_a[9], -(var1_1.var_short_arr_a[5] >> 3), var1_1.var_short_arr_a[5] >> 3);
                } else {
                    var1_1.var_short_arr_a[8] = (short)e.int_b((int)var1_1.var_short_arr_a[8], var1_1.v, var1_1.var_int_g);
                    if (var1_1.var_short_arr_a[8] <= -(var1_1.var_short_arr_a[4] >> 3) || var1_1.var_short_arr_a[8] >= var1_1.var_short_arr_a[4] >> 3) {
                        var2_4 = true;
                    }
                }
                if (var2_4) {
                    var1_1.v = e.int_d(var1_1.v + 180, 0, 360);
                }
                this.void_a(this.var_l_c.s + this.var_short_arr_a[6] + this.var_short_arr_a[8], this.var_l_c.t + this.var_short_arr_a[7] + this.var_short_arr_a[9]);
                return;
            }
            case 2: {
                var1_2 = this.var_l_c;
                var1_2.int_arr_a(0);
                this.void_a(m.c[0], m.c[1]);
                return;
            }
            case 5: {
                var1_3 = e.int_a(255);
                if (var1_3 == -1) ** GOTO lbl-1000
                var2_5 = this.int_b(45) * 45;
                var2_5 = e.int_d(var1_3 - var2_5, 0, 360);
                if (this.var_int_g < 512) {
                    this.v = var1_3;
                    this.h = 375;
                } else if (var2_5 == 0) {
                    this.h = Math.min(this.h + 375, 750);
                } else if (var2_5 != 180) {
                    this.v = var2_5 < 180 ? (this.v += 5) : (this.v -= 5);
                } else lbl-1000:
                // 2 sources

                {
                    this.h = Math.max(this.h - 375, 0);
                }
                if (this != e.var_l_g) break;
                e.var_l_g.s = e.int_c(e.var_l_g.s, e.var_int_arr_f[0] << 8, e.var_int_arr_f[2] << 8);
                e.var_l_g.t = e.int_c(e.var_l_g.t, e.var_int_arr_f[1] << 8, e.var_int_arr_f[3] << 8);
            }
        }
    }

    final void a(n n2) {
        this.var_l_c = n2;
        this.void_a(n2.s, n2.t);
    }

    final void void_a(l l2, int n2, int n3) {
        e.a(this, n2 < 0 ? -(-n2 >> 8) : n2 >> 8, n3 < 0 ? -(-n3 >> 8) : n3 >> 8, l2);
    }

    final void b(l object, int n2, int n3) {
        this.var_java_lang_Object_a = object;
        this.j = n2 << 8;
        int n4 = this.k = n3 << 8;
        n3 = this.j;
        l l2 = this;
        l2.void_d(n3, n4);
        this.var_short_arr_a[3] = (short)(this.s < 0 ? -(-this.s >> 8) : this.s >> 8);
        this.var_short_arr_a[4] = (short)(this.t < 0 ? -(-this.t >> 8) : this.t >> 8);
        this.void_f(1);
        this.var_int_g = this.var_short_arr_a[1] << 8;
        if (object == null) {
            return;
        }
        if (this.var_java_lang_Object_a == null || !(this.var_java_lang_Object_a instanceof n)) {
            return;
        }
        object = (n)this.var_java_lang_Object_a;
        if (((n)object).boolean_D()) {
            int n5 = this.var_short_arr_a[3] << 8;
            n3 = this.var_short_arr_a[4] << 8;
            n4 = ((m)object).s;
            int n6 = ((m)object).t;
            boolean bl = this.a(n4, n6, 2, m.c, true);
            if (!bl && ((Vector)(object = e.a(13, (l)object))).size() > 0) {
                for (int i2 = 0; i2 < ((Vector)object).size(); ++i2) {
                    l l3 = (l)((Vector)object).elementAt(i2);
                    if (l3 == null || l3.var_short_b <= 0 && l3.var_short_b != -1 || !e.a(l3.var_int_arr_a, n5, n3, n4, n6)) continue;
                    this.var_java_lang_Object_a = l3;
                    System.arraycopy(l3.var_int_arr_a, 0, m.b, 0, 4);
                    int n7 = m.b[2] - m.b[0] >> 2;
                    n5 = m.b[3] - m.b[1] >> 2;
                    this.j = (m.b[2] + m.b[0] >> 1) + p.int_d(-n7, n7);
                    this.k = (m.b[3] + m.b[1] >> 1) + p.int_d(-n5, n5);
                    return;
                }
            }
        }
    }

    final void c(l l2, int n2, int n3) {
        this.var_java_lang_Object_a = l2;
        this.j = n2 << 8;
        int n4 = this.k = n3 << 8;
        n3 = this.j;
        l l3 = this;
        l3.void_d(n3, n4);
        this.void_f(1);
        this.var_int_g = this.var_short_arr_a[1] << 8;
        if (l2 == null) {
            return;
        }
    }

    final l l_c() {
        if (this.var_l_c != null && (this.var_l_c.x == 100 || this.var_l_c.x == 104)) {
            return this.var_l_c.var_l_c;
        }
        return null;
    }

    private void void_i() {
        switch (this.var_short_arr_a[4]) {
            case 2: {
                this.void_e(this.s, this.t + -6400);
                this.void_f(1);
                return;
            }
            case 1: {
                if (this.var_h_a.boolean_a()) {
                    this.void_f(7);
                    this.var_java_lang_Object_a = null;
                    return;
                }
                if (this.var_java_lang_Object_a instanceof n) {
                    n n2 = (n)this.var_java_lang_Object_a;
                    if (n2.j != null) {
                        int n3 = n2.j.int_b(45);
                        if (n3 == 0 || n3 == 4) {
                            this.void_a(((m)this.var_java_lang_Object_a).s - 1280, ((m)this.var_java_lang_Object_a).t - 3840);
                            return;
                        }
                        this.void_a(((m)this.var_java_lang_Object_a).s, ((m)this.var_java_lang_Object_a).t);
                        return;
                    }
                    this.void_a(((m)this.var_java_lang_Object_a).s, ((m)this.var_java_lang_Object_a).t);
                    return;
                }
                if (this.var_java_lang_Object_a == null) break;
                this.void_a(((m)this.var_java_lang_Object_a).s, ((m)this.var_java_lang_Object_a).t);
            }
        }
    }

    private void K() {
        int n2 = this.var_short_arr_a[4];
        if (n2 > 0) {
            if (this.var_short_b <= 0) {
                this.var_short_b = 0;
            }
            n2 = (this.var_short_c - this.var_short_b) * n2 / this.var_short_c;
            n2 = this.var_short_arr_a[3] + n2;
            if (this.var_h_a.int_a() != n2) {
                l l2 = this;
                m.b = l2.int_arr_b();
                int n3 = m.b[0] + m.b[2] >> 1;
                int n4 = m.b[1];
                e.a(1, n3, n4, 0, 23, 172, null);
            }
            this.void_a(n2);
            this.void_f(this.var_short_b <= 0 ? 7 : 0);
        } else {
            this.var_short_b = this.var_short_c;
        }
        this.void_f(0);
        e.void_d(29);
    }

    private void L() {
        boolean bl = e.var_c_a.j != null;
        switch (this.var_h_a.int_a()) {
            case 117: {
                boolean bl2 = bl;
                break;
            }
            case 118: {
                bl = bl && e.var_c_a.j != null && e.var_c_a.j.var_int_g == 0;
                break;
            }
            case 45: 
            case 46: 
            case 47: 
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 112: 
            case 113: 
            case 114: 
            case 116: {
                boolean bl2 = true;
                break;
            }
            default: {
                boolean bl2 = bl = !bl;
            }
        }
        if (e.boolean_a(this.var_int_arr_a)) {
            this.var_boolean_e = true;
        }
        if (this.boolean_b(8)) {
            this.var_boolean_e = false;
            bl = false;
        }
        boolean bl3 = this.var_boolean_e && this.var_i_a == null && this != e.var_l_b && !e.a(this.s, this.t, e.var_int_arr_c);
        this.void_a(m.b);
        boolean bl4 = m.a((m)e.var_c_a, m.b);
        if (bl3 || bl && bl4) {
            this.void_b(1001);
            this.i(bl);
            e.void_c(30);
        }
    }

    private static boolean boolean_F() {
        return e.D + 1 < e.C;
    }

    private void M() {
        switch (this.var_int_e) {
            case 0: {
                return;
            }
            case 1000: {
                m.b[0] = m.b[2] = this.s;
                m.b[1] = m.b[3] = this.t;
                e.a(m.b, 3840);
                this.var_l_c.void_b(27);
                this.void_f(2001);
                e.var_c_a.void_f(1015);
                return;
            }
            case 2001: {
                this.void_f(2003);
                return;
            }
            case 2002: {
                this.void_f(0);
            }
        }
    }

    final void b(n n2) {
        n2.int_arr_d();
        this.var_short_arr_a[5] = (short)(m.c[0] < 0 ? -(-m.c[0] >> 8) : m.c[0] >> 8);
        this.var_short_arr_a[6] = (short)(m.c[1] < 0 ? -(-m.c[1] >> 8) : m.c[1] >> 8);
    }

    private void N() {
        switch (this.var_int_e) {
            case 0: {
                return;
            }
            case 2001: {
                if (this.m < 0 && this.u <= 0) {
                    this.u = 0;
                    if (this.x == 27) {
                        this.void_f(2002);
                        int n2 = p.int_d(0, 10);
                        this.void_a(n2 + 12);
                    } else {
                        this.O();
                    }
                } else {
                    this.u += this.m;
                    this.m += -1200;
                }
                if (this.var_g_a != null) {
                    this.var_g_a.u = this.var_l_c.u;
                }
                return;
            }
            case 2002: {
                if (l > 2000) {
                    this.O();
                }
                return;
            }
            case 2003: {
                e.b(this);
                this.void_f(-2);
                return;
            }
            case 2004: {
                return;
            }
            case 7: {
                this.void_x();
                return;
            }
            case 1001: {
                if (l < this.var_short_arr_a[6]) break;
                this.void_f(0);
            }
        }
    }

    private void O() {
        this.void_f(2003);
        this.void_a(-1);
    }

    static l a(l l2, l l3, int n2) {
        l l4 = null;
        int n3 = 6;
        switch (n2) {
            case 7: {
                l4 = e.l_a();
                n3 = l4.var_short_arr_a[7];
                break;
            }
            case 8: {
                l4 = e.l_b();
                n3 = l4.var_short_arr_a[7];
            }
        }
        n2 = n3 * 30 << 8;
        if (l3 != null) {
            n2 = Math.min(n2, m.int_a((m)l2, l3));
        }
        if (l4 != null) {
            l4.a(l2, 1000, l2.int_d(n2), l2.int_e(n2), 0);
        }
        return l4;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void P() {
        int n2 = this.var_h_a.int_b();
        if (n2 == this.var_h_a.int_e() - 1) {
            if (this.var_short_arr_a[6] == 1) {
                if (l <= 2000) return;
                this.var_short_arr_a[6] = 2;
                this.a(10, 1, true);
                return;
            }
            this.void_f(7);
            return;
        }
        if (n2 == 1) {
            if (this.var_short_arr_a[6] == 3) return;
            l[] lArray = e.var_l_arr_b;
            int n3 = e.var_int_y;
            int n4 = this.var_short_arr_a[6] == 1 ? 4 : 3;
            short s = this.var_short_arr_a[5];
            for (int i2 = 0; i2 < n3; ++i2) {
                boolean bl;
                l l2;
                l l3 = l2 = lArray[i2];
                l l4 = this;
                if (l3.boolean_b(0x20000008)) {
                    bl = false;
                } else if (l4.var_java_lang_Object_a instanceof c && l3 instanceof n && l3.var_short_d == e.var_c_a.var_short_d && l3 != l4.var_java_lang_Object_a) {
                    bl = false;
                } else {
                    switch (l3.x) {
                        case 11: 
                        case 13: 
                        case 28: 
                        case 31: {
                            bl = true;
                            break;
                        }
                        case 3: {
                            bl = false;
                            break;
                        }
                        default: {
                            bl = l3 instanceof n;
                        }
                    }
                }
                if (!bl || l2.boolean_o() || !this.b(l2, (int)s)) continue;
                l2.var_short_b = (short)Math.max(0, l2.var_short_b - this.var_short_arr_a[4]);
                if ((m)this.var_java_lang_Object_a != null) {
                    l2.a((m)this.var_java_lang_Object_a, 15, this.s, this.t, n4);
                    continue;
                }
                l2.a(this, 15, this.s, this.t, n4);
            }
            return;
        }
        if (n2 != 4 || this.var_short_arr_a[6] != 3) return;
        e.b(this);
    }

    /*
     * Enabled aggressive block sorting
     */
    private void Q() {
        switch (this.var_int_e) {
            case 0: {
                switch (this.var_short_arr_a[6]) {
                    case 2: {
                        boolean bl;
                        l[] lArray = e.var_l_arr_b;
                        boolean bl2 = e.var_int_y;
                        short s = this.var_short_arr_a[5];
                        for (bl = false; bl < bl2; bl += 1) {
                            l l2 = lArray[bl];
                            if (!(l2 instanceof n) || l2.boolean_o() || !this.b(l2, (int)s) || l2.x == 3) continue;
                            this.var_l_c = l2;
                            break;
                        }
                        if (this.var_l_c == null) return;
                        boolean bl3 = this.b(this.var_l_c, (int)s);
                        bl = bl3;
                        if (bl3) {
                            this.R();
                            bl = false;
                        } else {
                            this.var_l_c = null;
                        }
                        l.a((m)this, bl);
                    }
                }
                return;
            }
        }
    }

    private void R() {
        this.a(false);
        e.b(this);
        e.void_d(35);
        this.void_f(-2);
    }

    private void i(boolean bl) {
        if (this.var_i_a == null) {
            return;
        }
        if (bl) {
            switch (this.var_i_a.var_int_a) {
                case 1: {
                    if (this.r != this.var_i_a.var_short_arr_a[5]) break;
                    this.var_i_a.void_b(1003);
                    e.void_c(30);
                    return;
                }
                case 2: {
                    if (this.var_i_a.var_short_arr_a[1] == 19 && this.r == this.var_i_a.var_short_arr_a[13]) {
                        this.var_i_a.void_b(1004);
                    }
                    if (this.r != this.var_i_a.var_short_arr_a[12]) break;
                    this.var_i_a.void_b(1002);
                    return;
                }
                case 3: {
                    if (this.r != this.var_i_a.var_short_arr_a[13]) break;
                    this.var_i_a.void_b(1004);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    void a(j j2) {
        int n2 = this.int_c();
        int n3 = this.int_b();
        if (n2 != 0) return;
        if (n3 != 2) {
            if (n3 != 32) return;
            j2.void_e(this.var_short_arr_a[20]);
            return;
        }
        n2 = this.boolean_B() ? 1 : 2;
        j2.void_a(n2);
        if (this.var_short_arr_a[20] == 3 || this.var_short_arr_a[20] == 6) {
            j2.void_e(1);
            return;
        }
        if (this.var_short_arr_a[20] == 4 || this.var_short_arr_a[20] == 5) {
            j2.void_e(0);
            return;
        }
        if (this.var_short_arr_a[20] != 7 && this.var_short_arr_a[20] != 8) {
            j2.void_e(this.var_short_arr_a[20]);
            return;
        }
        j2.void_e(3);
    }

    final void void_F() {
        short s = -1;
        if (this.x == 9) {
            s = 17;
        }
        if (s == -1) {
            return;
        }
        s = this.var_short_arr_a[17];
        if (s <= 0 || this.var_i_a != null && this.var_i_a.var_int_a == 5) {
            return;
        }
        l[] lArray = e.var_l_arr_b;
        int n2 = e.var_int_y;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(lArray[i2] instanceof l)) continue;
            l l2 = lArray[i2];
            if (l2.x != this.x || l2.var_short_arr_a[17] != s || l2.var_short_b <= 0) continue;
            return;
        }
        e.void_g(s);
    }

    final void void_a(l l2) {
        if (this.var_i_a != null) {
            this.var_i_a.b(this);
        }
    }

    final void void_G() {
        Vector vector = e.var_java_util_Vector_e;
        int n2 = vector.size();
        --n2;
        while (n2 >= 0) {
            i i2 = (i)vector.elementAt(n2);
            if (i2 != null && i2.var_int_a == -1 && i2.var_short_arr_a[5] == this.r) {
                i2.void_b(1000);
                e.void_j();
            }
            --n2;
        }
    }

    static {
        var_int_arr_e = new int[]{48, 32, 40};
        var_boolean_b = false;
        var_int_c = 0;
        var_int_arr_f = new int[]{56, 57, 60, 61};
        var_int_arr_g = new int[]{58, 59, 62, 63};
        byte[] byArray = new byte[]{6, -33, 9, -24, 7, -21, 4, -23, -11, -28};
        var_short_arr_arr_a = new short[][]{{-12, 0}, {12, 0}, {0, -10}};
        var_short_arr_arr_c = new short[][]{{-7, 0}, {7, 0}, {0, -5}};
        var_short_arr_arr_d = new short[][]{{-4, 0}, {4, 0}, {0, -3}};
        var_short_arr_arr_e = new short[][]{{-4, -4, -4, 4, 0, 0}, {0, 0, 4, 4, 4, -4}, {0, 0, 4, -4, -4, -4}};
        var_short_arr_arr_f = var_short_arr_arr_a;
        var_boolean_g = false;
        p = 0;
        q = 0;
    }
}

