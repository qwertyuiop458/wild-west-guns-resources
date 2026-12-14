/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class n
extends l {
    static int[][] var_int_arr_arr_a;
    boolean var_boolean_f;
    private int var_int_a;
    private int var_int_b = -1;
    private byte[] var_byte_arr_a;
    private byte[] var_byte_arr_b;
    boolean var_boolean_g = true;
    h var_h_e = null;
    int A = -1;
    l var_l_g = null;
    l var_l_h = null;
    l i = null;
    private short var_short_a = (short)12;
    short var_short_e = (short)3;
    short[][] var_short_arr_arr_c = null;
    l j = null;
    private boolean var_boolean_a = false;
    private byte var_byte_d;
    private l var_l_a = null;
    private byte var_byte_e = 0;
    private l var_l_b = null;
    private static h var_h_g;
    static h var_h_f;
    public static Vector var_java_util_Vector_a;
    private static Vector var_java_util_Vector_b;
    f var_f_a = null;
    private boolean var_boolean_b = false;
    n var_n_a = null;
    private int var_int_c = 0;
    int B = 0;
    private boolean var_boolean_c = true;
    private int var_int_d = -1;
    private static short[] var_short_arr_b;
    public static int C;
    private static int F;
    private static int G;
    private static int[][] var_int_arr_arr_b;
    static int[] var_int_arr_e;
    static int[] var_int_arr_f;
    static int D;
    static int E;
    private static int[] var_int_arr_g;
    private static int[] var_int_arr_h;
    static boolean var_boolean_h;
    private String var_java_lang_String_a = null;
    private short[] var_short_arr_c;
    short var_short_f;
    private static int H;
    private m var_m_a = null;
    private m var_m_b = null;

    final void m(int n2) {
        if (this.var_int_b == n2) {
            return;
        }
        this.var_int_b = n2;
        this.void_a();
    }

    private void void_a() {
        Object object = e.var_m_arr_e[this.var_int_b];
        if (this.var_byte_arr_a == null) {
            this.var_byte_arr_a = new byte[19];
            this.var_byte_arr_b = new byte[19];
        }
        object = ((m)object).var_short_arr_a;
        int n2 = 0;
        for (int i2 = 0; i2 < 19; ++i2) {
            byte by = (byte)object[n2++];
            this.var_byte_arr_b[i2] = (byte)object[n2++];
            switch (i2) {
                case 12: {
                    by = this.A == 4 ? (byte)0 : 1;
                    break;
                }
                case 14: {
                    by = this.A == 4 ? (byte)0 : 1;
                    break;
                }
                case 11: {
                    by = this.A == 6 ? (byte)1 : 0;
                    break;
                }
                case 18: {
                    by = this.A == 7 ? (byte)0 : 1;
                }
            }
            this.var_byte_arr_a[i2] = by;
        }
    }

    final int int_e() {
        return this.int_h(this.A);
    }

    final int int_h(int n2) {
        if (this.var_short_arr_arr_c == null || this.var_short_arr_arr_c[n2] == null) {
            return -1;
        }
        if (n2 == 5) {
            return this.var_short_arr_arr_c[2][0] + this.var_short_arr_arr_c[5][1];
        }
        return this.var_short_arr_arr_c[n2][0] + this.var_short_arr_arr_c[n2][1];
    }

    private void p(int n2) {
        if (this instanceof c && c.var_boolean_c || n2 == this.A) {
            return;
        }
        if (this instanceof c && e.var_h_b != null) {
            e.var_h_b.void_a(93);
        }
        if (19 == e.var_int_H && n2 != this.A) {
            e.void_d(48);
        }
        if (this.var_l_g != null) {
            this.var_l_g.void_f(-2);
            this.void_b(1002);
        }
        if (this instanceof c && this.var_n_a != null) {
            n2 = 1;
        }
        this.A = n2;
        switch (this.A) {
            case 0: {
                this.var_l_g = e.b(this, this.A);
                break;
            }
            case 2: 
            case 5: 
            case 6: {
                this.var_l_g = e.a(this, this.A);
                break;
            }
            case 3: 
            case 4: {
                this.var_l_g = e.a(this, this.A);
                break;
            }
            case 1: {
                this.var_l_g = e.l_d();
                break;
            }
            case 7: {
                this.var_l_g = e.l_a();
                break;
            }
            case 8: {
                this.var_l_g = e.l_b();
            }
        }
        this.var_l_h = null;
        n n3 = this;
        if (n3.var_l_g != null) {
            if (n3.var_short_arr_arr_c == null) {
                n3.var_short_arr_arr_c = new short[9][2];
            }
            switch (n3.var_l_g.x) {
                case 100: {
                    int n4;
                    n3.var_short_e = n3.var_l_g.var_short_arr_a[5];
                    n3.var_short_a = (short)12;
                    if (n3 instanceof c && n3.A == 2 && n3.boolean_g(5) && C != n3.A && n3.var_short_arr_arr_c[5] != null) {
                        n4 = n3.var_short_arr_arr_c[2][0] + n3.var_short_arr_arr_c[5][1];
                        if (n4 > n3.var_short_arr_arr_c[2][1]) {
                            n3.var_short_arr_arr_c[2][0] = (short)(n4 - n3.var_short_arr_arr_c[2][1]);
                        } else {
                            n3.var_short_arr_arr_c[2][1] = (short)(n3.var_short_arr_arr_c[2][0] + n3.var_short_arr_arr_c[5][1]);
                            n3.var_short_arr_arr_c[2][0] = 0;
                        }
                        if (n3.var_short_arr_arr_c[2][0] < 0) {
                            short[] sArray = n3.var_short_arr_arr_c[2];
                            sArray[1] = (short)(sArray[1] + n3.var_short_arr_arr_c[2][0]);
                        }
                    }
                    if (n3 instanceof c && n3.A == 5 && n3.boolean_g(2) && C != n3.A && n3.var_short_arr_arr_c[2] != null) {
                        n4 = n3.var_short_arr_arr_c[2][0] + n3.var_short_arr_arr_c[2][1];
                        if (n4 > n3.var_short_arr_arr_c[5][1]) {
                            n3.var_short_arr_arr_c[2][0] = (short)(n4 - n3.var_short_arr_arr_c[5][1]);
                        } else {
                            n3.var_short_arr_arr_c[5][1] = (short)(n3.var_short_arr_arr_c[2][0] + n3.var_short_arr_arr_c[2][1]);
                            n3.var_short_arr_arr_c[2][0] = 0;
                        }
                        if (n3.var_short_arr_arr_c[2][0] < 0) {
                            short[] sArray = n3.var_short_arr_arr_c[5];
                            sArray[1] = (short)(sArray[1] + n3.var_short_arr_arr_c[2][0]);
                        }
                    }
                    if (!(n3 instanceof c) || n3.A != 5 && n3.A != 2) break;
                    C = n3.A;
                    break;
                }
                case 104: {
                    n3.var_short_e = n3.var_l_g.var_short_arr_a[3];
                    break;
                }
                case 102: {
                    n3.var_short_a = (short)12;
                    n3.var_short_e = n3.var_l_g.var_short_arr_a[2];
                    break;
                }
                case 27: 
                case 32: {
                    n3.var_short_a = (short)12;
                    n3.var_short_e = (short)6;
                }
            }
        }
        this.void_a();
        this.void_b(1006);
    }

    final void void_g(int n2, int n3) {
        if (this.var_short_arr_arr_c != null && this.var_short_arr_arr_c[n2] != null && this instanceof c) {
            if (n2 != 5 && n2 != 2) {
                if (this.var_short_arr_arr_c[n2][0] + this.var_short_arr_arr_c[n2][1] + n3 > 200) {
                    if (this.var_l_g.x == 100) {
                        this.var_short_arr_arr_c[n2][1] = var_short_arr_b[n2];
                        this.var_short_arr_arr_c[n2][0] = (short)(200 - this.var_short_arr_arr_c[n2][1]);
                        return;
                    }
                    this.var_short_arr_arr_c[n2][1] = (short)(200 - this.var_short_arr_arr_c[n2][0]);
                    return;
                }
                short[] sArray = this.var_short_arr_arr_c[n2];
                sArray[0] = (short)(sArray[0] + n3);
                return;
            }
            if (this.var_short_arr_arr_c[2][0] + this.var_short_arr_arr_c[C][1] + n3 > 200) {
                this.var_short_arr_arr_c[n.C][1] = var_short_arr_b[C];
                this.var_short_arr_arr_c[2][0] = (short)(200 - this.var_short_arr_arr_c[C][1]);
                return;
            }
            short[] sArray = this.var_short_arr_arr_c[2];
            sArray[0] = (short)(sArray[0] + n3);
        }
    }

    final void void_K() {
        int n2 = 0;
        int n3 = this.A;
        boolean bl = false;
        while (n2++ < 9) {
            if ((n3 = e.int_d(n3 + 1, 0, 9)) == 1) {
                boolean bl2;
                block6: {
                    l[] lArray = e.var_l_arr_b;
                    int n4 = e.var_int_y;
                    for (int i2 = 0; i2 < n4; ++i2) {
                        l l2 = lArray[i2];
                        if (!l2.boolean_b(0x200000) || l2.boolean_b(8)) continue;
                        bl2 = true;
                        break block6;
                    }
                    bl2 = false;
                }
                if (!bl2) continue;
            }
            if (this.boolean_g(n3)) {
                this.p(n3);
                bl = true;
            } else if (e.var_boolean_o) {
                this.n(n3);
                bl = true;
            }
            if (!bl) continue;
            this.void_b(1002);
            break;
        }
    }

    final void void_L() {
        int n2 = 0;
        int n3 = this.A;
        while (n2++ < 9) {
            if (!this.boolean_g(n3 = e.int_d(n3 + 1, 0, 9))) continue;
            this.p(n3);
        }
    }

    final boolean boolean_z() {
        for (int i2 = 1; i2 < 9; ++i2) {
            int n2 = this.int_f();
            if (n2 == -1 || !m.boolean_g(this.var_short_arr_a[n2], (short)(1 << (n2 = i2)))) continue;
            return true;
        }
        return false;
    }

    final boolean boolean_g(int n2) {
        if (this instanceof c && n2 == 0) {
            return true;
        }
        int n3 = this.int_f();
        if (n3 == -1) {
            return false;
        }
        int n4 = n2;
        return m.boolean_g(this.var_short_arr_a[n3], (short)(1 << n4));
    }

    static short short_a(int n2) {
        return (short)(1 << n2);
    }

    final void n(int n2) {
        boolean bl = !this.boolean_g(n2);
        int n3 = this.int_f();
        if (n3 != -1 && n2 >= 0) {
            int n4 = n3;
            n3 = n2;
            this.var_short_arr_a[n4] = (short)(this.var_short_arr_a[n4] | (short)(1 << n3));
            if (this.x == 2 && n2 >= 2 && n2 < 6) {
                if (e.var_byte_arr_a[4 * (n2 - 2)] < 1) {
                    e.var_byte_arr_a[4 * (n2 - 2)] = 1;
                    l l2 = e.l_d(n2);
                    if (l2 != null) {
                        e.var_byte_arr_a[4 * (n2 - 2) + 1] = (byte)l2.var_short_arr_a[2];
                        e.var_byte_arr_a[4 * (n2 - 2) + 2] = (byte)l2.var_short_arr_a[5];
                        e.var_byte_arr_a[4 * (n2 - 2) + 3] = (byte)l2.var_short_arr_a[9];
                        e.void_b(0, n2);
                    }
                } else if (e.var_byte_arr_a[4 * (n2 - 2)] < 3 && e.var_int_H == 20) {
                    int n5 = 4 * (n2 - 2);
                    e.var_byte_arr_a[n5] = (byte)(e.var_byte_arr_a[n5] + 1);
                    int n6 = 4 * (n2 - 2) + 1;
                    e.var_byte_arr_a[n6] = (byte)(e.var_byte_arr_a[n6] + e.var_int_arr_arr_b[n2 - 2][1 + e.var_byte_arr_a[4 * (n2 - 2)] - 2]);
                    int n7 = 4 * (n2 - 2) + 2;
                    e.var_byte_arr_a[n7] = (byte)(e.var_byte_arr_a[n7] + e.var_int_arr_arr_b[n2 - 2][3 + e.var_byte_arr_a[4 * (n2 - 2)] - 2]);
                    int n8 = 4 * (n2 - 2) + 3;
                    e.var_byte_arr_a[n8] = (byte)(e.var_byte_arr_a[n8] + e.var_int_arr_arr_b[n2 - 2][5 + e.var_byte_arr_a[4 * (n2 - 2)] - 2]);
                }
            }
        }
        this.p(n2);
        if (bl) {
            this.var_short_arr_arr_c[n2][0] = (short)this.int_a(this.var_l_g);
            this.boolean_A();
        }
    }

    final int int_f() {
        int n2;
        switch (this.x) {
            case 9: {
                n2 = 14;
                break;
            }
            case 20: {
                n2 = 12;
                break;
            }
            case 2: {
                n2 = 5;
                break;
            }
            case 34: {
                n2 = 5;
                break;
            }
            case 18: {
                n2 = 13;
                break;
            }
            default: {
                n2 = -1;
            }
        }
        return n2;
    }

    private int int_j() {
        switch (this.x) {
            case 20: {
                return this.var_short_arr_a[17];
            }
            case 9: {
                return this.var_short_arr_a[21];
            }
            case 2: {
                return this.var_short_arr_a[8];
            }
        }
        return 999;
    }

    final int int_a(l l2) {
        switch (l2.x) {
            case 100: {
                switch (this.x) {
                    case 20: {
                        return this.int_j() * l2.var_short_arr_a[4];
                    }
                    case 9: {
                        return this.int_j() * l2.var_short_arr_a[4];
                    }
                    case 2: {
                        return this.int_j() * l2.var_short_arr_a[4];
                    }
                }
                return this.int_j();
            }
            case 16: 
            case 102: {
                return 999;
            }
            case 27: 
            case 32: {
                return this.int_j();
            }
        }
        return 999;
    }

    private int int_k() {
        switch (this.x) {
            case 9: {
                return this.var_short_arr_a[16];
            }
            case 20: {
                return this.var_short_arr_a[13];
            }
            case 18: {
                return 600;
            }
            case 34: {
                return 200;
            }
        }
        return 0;
    }

    final boolean boolean_A() {
        boolean bl = true;
        switch (this.var_l_g.x) {
            case 100: {
                int n2 = this.A;
                if (n2 == -1) break;
                short[] sArray = this.var_short_arr_arr_c[n2];
                short s = this.var_l_g.var_short_arr_a[4];
                int n3 = sArray[0];
                short s2 = sArray[1];
                if (n2 == 5) {
                    n3 = this.var_short_arr_arr_c[2][0];
                }
                if (n3 >= (n2 = s - s2)) {
                    n3 -= n2;
                } else {
                    n2 = n3;
                    n3 = 0;
                }
                if (this.x == 2 && e.var_h_b != null) {
                    switch (n2) {
                        case 12: {
                            e.var_h_b.void_b(130, 1);
                            break;
                        }
                        case 10: {
                            e.var_h_b.void_b(131, 1);
                            break;
                        }
                        case 8: {
                            e.var_h_b.void_b(132, 1);
                        }
                        case 6: {
                            e.var_h_b.void_b(94, 1);
                        }
                    }
                    if (n2 > 0 && n2 < 6) {
                        e.var_h_b.void_b(n2 + 133 - 1, 1);
                    }
                }
                sArray[1] = (short)(sArray[1] + n2);
                if (this instanceof c) {
                    if (this.A == 5) {
                        this.var_short_arr_arr_c[2][0] = (short)n3;
                    } else {
                        sArray[0] = (short)n3;
                    }
                }
                bl = n2 > 0;
            }
        }
        return bl;
    }

    private boolean boolean_h(int n2) {
        return this.var_l_g != null && this.var_l_g.x == n2;
    }

    final boolean boolean_B() {
        return this.boolean_h(100);
    }

    final boolean boolean_C() {
        return this.boolean_h(102);
    }

    private void void_d(l l2) {
        n n2 = this;
        if ((n2.boolean_h(100) || (n2 = this).boolean_h(102)) && l2 == null) {
            this.void_f();
        }
        this.var_l_h = l2;
    }

    private void void_c() {
        if (this.var_l_h != null && this.i == null) {
            this.i = l.l_a(this.var_l_h, this.int_l());
            if (this.i == null) {
                return;
            }
            if (this.var_l_h == e.var_c_a || this.x != 2) {
                this.i.l(8);
            }
        }
        if (!(this instanceof c) && this.var_l_h != null && this.var_int_e == 1057) {
            this.a(this.var_l_h, 1000, 0, 0, 0);
        }
    }

    private int int_l() {
        int n2;
        block4: {
            int n3;
            switch (this.var_l_g.x) {
                case 27: 
                case 32: {
                    n3 = 4;
                    break;
                }
                case 102: {
                    n2 = this.int_b(this.var_l_h) == 0 ? 3 : 2;
                    break block4;
                }
                default: {
                    n3 = this.int_b(this.var_l_h) == 0 ? 3 : 0;
                }
            }
            n2 = n3;
        }
        return n2;
    }

    private void void_f() {
        if (this.i != null) {
            this.i.void_f(-2);
            this.i = null;
            this.void_d(90);
        }
        if (!(this instanceof c)) {
            this.var_l_h = null;
        }
    }

    final void o(int n2) {
        this.b(n2, false);
    }

    final void b(int n2, boolean n3) {
        if (e.var_int_q >= 5) {
            return;
        }
        this.var_boolean_a = false;
        if (n2 == 0) {
            n2 = this.j == null ? 1 : 2;
        }
        switch (n2) {
            case 1: {
                l l2 = l.var_l_d;
                n n4 = this;
                if (n4.j == null && n4 instanceof c) {
                    e.a(n4, l2);
                }
                return;
            }
            case 2: {
                if (i.var_boolean_a) break;
                this.i(n3 != 0);
                this.void_f(0);
                if (this != e.var_c_a) break;
                e.a((l)this, false, 0);
                return;
            }
            case 3: {
                l[] lArray = e.var_l_arr_b;
                n3 = e.var_int_y;
                for (int i2 = 0; i2 < n3; ++i2) {
                    l l3 = lArray[i2];
                    if (l3.x != 5 || !l3.boolean_r() || l3.var_l_c != null || !l3.boolean_s()) continue;
                    l l4 = l3;
                    n n5 = this;
                    if (!((l4.var_short_arr_a[4] == 1 || l4.var_short_arr_a[4] == 3) && n5.b((m)l4, 2))) continue;
                    this.void_b(l3);
                    return;
                }
                break;
            }
        }
    }

    final boolean boolean_D() {
        return this.j == null && this.var_boolean_f && this.var_byte_c == 17 && this.var_int_c <= 0 && (this.var_int_e == 1005 || this.var_int_e == 1 || this.var_int_e == 1001 || this.var_int_e == 1002 || this.var_int_e == 1018 || this.var_int_e == 0 || this.var_int_e == 1006);
    }

    final int[] int_arr_d() {
        return this.int_arr_c();
    }

    final void void_M() {
        block9: {
            block8: {
                this.void_b((m)this.var_l_h);
                if (!(this instanceof c)) break block8;
                switch (this.var_l_g.x) {
                    case 100: {
                        this.i.var_short_arr_a[11] = 0;
                        break block9;
                    }
                    case 102: {
                        if (this.var_l_h.boolean_b(0x200000)) {
                            this.ah();
                        }
                    }
                    default: {
                        return;
                    }
                }
            }
            n n2 = this;
            if (!n2.boolean_h(100)) {
                if (this.var_l_h != null && this instanceof n) {
                    this.void_f(1055);
                    return;
                }
            } else {
                this.void_f(1001);
            }
        }
    }

    final int int_g() {
        int n2;
        switch (this.var_int_e) {
            case 1004: 
            case 1005: 
            case 1006: 
            case 1014: 
            case 1015: 
            case 1016: {
                if (this.var_l_h != null) {
                    n2 = 2;
                    break;
                }
                n2 = 8;
                break;
            }
            case 1002: {
                n2 = 9;
                break;
            }
            default: {
                n2 = 0;
            }
        }
        if (!e.boolean_b()) {
            n2 = 6;
        }
        return n2;
    }

    final boolean boolean_E() {
        if (this.i == null) {
            return true;
        }
        switch (this.var_l_g.x) {
            case 100: {
                return e.var_c_a == this && this.i != null && this.i.var_short_arr_a[11] == 3;
            }
        }
        return true;
    }

    final boolean boolean_F() {
        return this.var_int_e == 1000;
    }

    final void void_j(int n2) {
        this.d(e.m_a(n2));
    }

    final void d(m m2) {
        if (m2 instanceof l) {
            this.var_l_a = (l)m2;
            int n2 = 11;
            n n3 = this;
            switch (n3.x) {
                case 18: {
                    n3.var_short_arr_a[12] = 11;
                }
            }
            n3.var_short_arr_a[5] = 11;
            this.var_byte_e = 0;
            if (e.C == 0) {
                e.a(m2, 0, 0, 0);
            }
            if (this.j != null) {
                this.j.void_E();
                return;
            }
            this.boolean_I();
        }
    }

    final boolean boolean_t() {
        return this.var_l_a != null && this.var_byte_e < e.C;
    }

    final l l_b() {
        l l2 = this.var_l_a;
        if (l2 != null) {
            this.var_byte_e = (byte)(this.var_byte_e + 1);
            this.var_l_a = this.var_l_a.var_l_c;
        }
        return l2;
    }

    final boolean boolean_o() {
        boolean bl = super.boolean_o();
        if (this.j != null) {
            return this.boolean_N();
        }
        switch (this.var_int_e) {
            case 18: 
            case 1009: 
            case 1014: 
            case 1033: 
            case 1035: 
            case 1036: 
            case 1045: 
            case 1047: 
            case 1050: {
                bl = true;
                break;
            }
            case 2: 
            case 1008: 
            case 1043: 
            case 1044: {
                if (!(this instanceof c)) break;
                bl = true;
            }
        }
        return bl;
    }

    private boolean boolean_a(l l2, int n2, int n3) {
        if (this.var_l_g == null) {
            return false;
        }
        switch (this.var_l_g.x) {
            case 27: 
            case 32: 
            case 100: 
            case 104: {
                return this.a(l2, n2, 45, true);
            }
            case 102: {
                return this.a(l2, n2, 45, false);
            }
        }
        return false;
    }

    private boolean boolean_a() {
        boolean bl;
        if (this.var_l_g == null) {
            return false;
        }
        int n2 = this.var_h_a.int_b();
        block0 : switch (this.var_l_g.x) {
            case 100: {
                if (this.j != null) {
                    bl = n2 == 0;
                    break;
                }
                switch (this.A) {
                    case 2: 
                    case 6: {
                        bl = n2 == 0;
                        break block0;
                    }
                    case 5: {
                        bl = n2 == 1 || n2 == 5;
                        break block0;
                    }
                }
                bl = n2 == 1;
                break;
            }
            case 104: {
                switch (this.var_int_e) {
                    case 1052: {
                        bl = n2 == 1;
                        break block0;
                    }
                    case 1053: {
                        bl = n2 == 4;
                        break block0;
                    }
                }
                bl = n2 == 2;
                break;
            }
            case 102: {
                bl = n2 == this.var_h_a.int_e() - 1;
                break;
            }
            case 27: 
            case 32: {
                bl = n2 == 6;
                break;
            }
            default: {
                bl = n2 == 1;
            }
        }
        return bl;
    }

    private boolean boolean_b() {
        return this.var_l_g != null && (this.var_l_g.x == 27 || this.var_l_g.x == 32);
    }

    final int int_h() {
        switch (this.x) {
            case 18: {
                return this.var_short_arr_a[12];
            }
        }
        return this.var_short_arr_a[5];
    }

    final int int_i() {
        int n2 = -1;
        switch (this.x) {
            case 3: {
                n2 = 11;
                break;
            }
            case 34: {
                n2 = 10;
                break;
            }
            case 9: {
                n2 = 18;
            }
        }
        if (n2 == -1) {
            return -1;
        }
        return this.var_short_arr_a[n2];
    }

    final void c(n n2) {
        if (this.var_n_a != null) {
            this.var_n_a.void_f(0);
        }
        this.var_n_a = n2;
        this.var_n_a.void_f(1050);
        this.p(1);
    }

    final void void_N() {
        this.void_f(0);
        if (this.var_n_a != null) {
            this.var_n_a.void_f(0);
        }
        this.var_n_a = null;
        this.p(2);
    }

    final void void_O() {
        short s;
        switch (this.x) {
            case 2: 
            case 34: {
                s = this.var_short_arr_a[6];
                break;
            }
            default: {
                s = this.var_short_arr_a[4];
            }
        }
        this.m(s);
    }

    final void void_P() {
        int n2 = 0;
        int n3 = 2;
        while (n2++ < 9) {
            if (this.boolean_g(n3)) {
                this.p(n3);
                break;
            }
            n3 = e.int_d(n3 + 1, 0, 9);
        }
        if (this.var_l_g != null && !(this instanceof c)) {
            if (this.var_short_arr_arr_c != null && this.var_short_arr_arr_c[n3][0] <= 0) {
                this.var_short_arr_arr_c[n3][0] = (short)this.int_a(this.var_l_g);
            }
            this.boolean_A();
        }
    }

    final void void_A() {
        super.void_A();
        if (this.var_l_b != null) {
            this.var_l_b.void_a(this.s, this.t + -5);
            this.var_l_b.u = this.u;
        }
    }

    final void b(boolean bl) {
        if (this.var_int_e == 1050) {
            bl = false;
        }
        super.b(bl);
        if (!bl || this.boolean_b(8)) {
            this.h(false);
        }
    }

    public final void void_B() {
        super.void_B();
        this.void_g();
    }

    final void h(boolean bl) {
        if (bl) {
            if (this.var_l_b != null) {
                this.var_l_b.d(true);
                this.var_l_b = null;
            }
            if (this.var_l_b == null) {
                this.var_l_b = e.l_a(this);
                return;
            }
            this.var_l_b.k(8);
            return;
        }
        this.void_g();
    }

    private void void_g() {
        if (this.var_l_b != null) {
            this.var_l_b.d(true);
            this.var_l_b = null;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void a_() {
        block311: {
            block307: {
                block308: {
                    block310: {
                        block309: {
                            block306: {
                                super.a_();
                                if (this.var_int_d > 0) {
                                    --this.var_int_d;
                                }
                                var1_1 = this;
                                if (var1_1.var_l_f == null) {
                                    var2_2 = 0;
                                    switch (var1_1.x) {
                                        case 9: {
                                            var2_2 = 15;
                                            break;
                                        }
                                        case 20: {
                                            var2_2 = 14;
                                        }
                                    }
                                    if (var2_2 > 0) {
                                        var1_1.var_l_f = (l)e.m_a(var1_1.var_short_arr_a[var2_2]);
                                    }
                                }
                                this.var_boolean_b = false;
                                if (this.var_int_e == 1057 && this instanceof c && !this.boolean_o()) {
                                    this.void_i();
                                }
                                if (!(e.boolean_b() != false && e.var_int_T != 8)) break block306;
                                if (this.boolean_o()) break block307;
                                var1_1 = this;
                                if (var1_1.x != 18) ** GOTO lbl27
                                if (var1_1.var_l_f != null) {
                                    v0 = true;
                                } else {
                                    if (var1_1.var_short_arr_a[12] == 5) {
                                        var1_1.var_l_f = e.var_c_a;
                                    }
lbl27:
                                    // 4 sources

                                    v0 = true;
                                }
                                var1_1 = this;
                                var2_2 = 0;
                                if (var1_1.var_l_g != null) {
                                    switch (var1_1.var_l_g.x) {
                                        case 100: 
                                        case 104: {
                                            v1 = 1;
                                            break;
                                        }
                                        case 102: {
                                            var2_2 = var1_1.var_l_g.var_int_e == 0 ? 1 : 0;
                                            break;
                                        }
                                        case 27: 
                                        case 32: {
                                            v1 = var2_2 = var1_1.var_int_e != 13 ? 1 : 0;
                                        }
                                    }
                                }
                                if (var2_2 != 0) {
                                    var1_1 = this;
                                    v2 = var2_2 = var1_1.boolean_b(8) == false && e.boolean_a(var1_1.var_int_arr_a) != false ? 1 : 0;
                                    if (var1_1.var_l_h == null) {
                                        if (var2_2 != 0) {
                                            super.void_h();
                                        } else if (var1_1.var_l_f != null) {
                                            if (var1_1.j != null) {
                                                var1_1.j.void_a((m)var1_1.var_l_f);
                                            } else {
                                                var1_1.void_a((m)var1_1.var_l_f);
                                            }
                                        }
                                    } else {
                                        var3_33 = var2_2 != 0 && var1_1.var_l_h.var_short_b > 0 && var1_1.var_l_h.var_int_e != 7 && var1_1.var_l_h.var_int_e != 17 && var1_1.var_l_h.var_int_e != -2 && var1_1.b(var1_1.var_l_h, (int)var1_1.var_short_a) != false && var1_1.boolean_a((m)var1_1.var_l_h, 1) != false && super.boolean_e(var1_1.var_l_h) != false ? 1 : 0;
                                        if (var3_33 == 0) {
                                            if (var1_1 instanceof c) {
                                                var1_1.a(var1_1.var_l_h, 1002, 0, 0, 0);
                                            } else {
                                                super.void_f();
                                            }
                                        } else {
                                            var1_1.var_int_a = a.j;
                                            var4_53 = var3_33 != 0 && super.boolean_b((m)var1_1.var_l_h) != false ? 1 : 0;
                                            if (var4_53 != 0) {
                                                super.void_c();
                                            } else {
                                                super.void_f();
                                            }
                                        }
                                        if (var1_1 instanceof c) {
                                            var4_54 = var1_1.var_l_h;
                                            super.void_h();
                                            if (var4_54 != var1_1.var_l_h) {
                                                if (var1_1.i == null) {
                                                    super.void_c();
                                                } else {
                                                    var1_1.i.void_a(var1_1.var_l_h, super.int_l());
                                                }
                                            }
                                        }
                                    }
                                }
                                this.a(2, null);
                                this.void_i();
                                break block307;
                            }
                            if (this instanceof c || this.var_int_e == 7 || this.var_int_e == 17) break block307;
                            var1_1 = this;
                            if (var1_1.var_l_g == null) break block308;
                            if (var1_1.j == null) break block309;
                            if (!e.a(var1_1.j.j, var1_1.j.k, e.var_int_arr_e) && var1_1.var_l_h == null) {
                                return;
                            }
                            break block310;
                        }
                        if (!e.a(var1_1.j, var1_1.k, e.var_int_arr_e) && var1_1.var_l_h == null) break block308;
                    }
                    var1_1.void_b(1002);
                    var2_3 = var1_1;
                    var3_34 = e.int_arr_a(var2_3);
                    if (var3_34 != null) {
                        var1_1.var_l_f = null;
                        var2_3.void_e(var3_34[0], var3_34[1]);
                        if (var1_1.j != null) {
                            var1_1.j.var_l_f = null;
                            var1_1.j.void_e(var3_34[0], var3_34[1]);
                        }
                    }
                }
                return;
            }
            if (this.boolean_b(4) && !this.boolean_f() && !this.boolean_b(8) && this.var_i_a == null) {
                e.a((m)this, 8, true);
            }
            if (this.var_l_b != null) {
                this.var_l_b.v = this.v;
                this.var_l_b.void_q();
            }
            block9 : switch (this.var_int_e) {
                case 1006: {
                    var1_1 = this;
                    var2_2 = p.int_d(10, 15);
                    if (l.l <= var2_2) break;
                    var1_1.boolean_A();
                    var1_1.void_f(1005);
                    break;
                }
                case 1043: 
                case 1044: {
                    if (l.var_l_d != null && l.var_l_d.var_l_c instanceof n && !this.boolean_d(l.var_l_d)) {
                        this.void_f(0);
                        break;
                    }
                    if (this.var_h_a.int_b() != this.var_h_a.int_e() - 1) break;
                    var1_1 = this;
                    var2_4 = (n)l.var_l_d.var_l_c;
                    if (var2_4 != null) {
                        if (var2_4.j != null) {
                            var2_4.h = 0;
                            var2_4.j.var_int_g = 0;
                        }
                        var4_53 = 2;
                        var3_35 = var2_4;
                        var3_35.b(var4_53, false);
                        var2_4.void_f(18);
                        var2_4.var_l_h = var1_1;
                        var2_4.var_l_f = var1_1;
                        if (var2_4.var_l_g == null) {
                            var2_4.n(p.int_d(2, 5));
                        }
                        if (var1_1 instanceof c && n.var_boolean_h) {
                            e.q();
                        }
                    }
                    if (var1_1.x == 2) {
                        e.void_c(44);
                    }
                    var1_1.void_b(l.var_l_d);
                    if (var1_1.i != null) {
                        if (!super.boolean_P()) break;
                        var1_1.void_M();
                        break;
                    }
                    if (var1_1.var_l_h != null) {
                        var1_1.j.a(var1_1.var_l_h, 25, 0, 0, 0);
                    }
                    if (var1_1.var_l_f == null) break;
                    var1_1.j.a(var1_1.var_l_f, 25, 0, 0, 0);
                    break;
                }
                case 0: {
                    if (this.var_boolean_f) {
                        this.void_f(1005);
                        break;
                    }
                    if (this instanceof c || !this.boolean_R()) break;
                    this.void_f(13);
                    break;
                }
                case 1001: {
                    var1_1 = this;
                    if (!var1_1.boolean_D()) ** GOTO lbl159
                    var1_1.void_f(1002);
                    ** GOTO lbl162
lbl159:
                    // 1 sources

                    if (var1_1 instanceof c) ** GOTO lbl162
                    var2_5 = var1_1;
                    if (!(var2_5.var_l_h != null && var2_5.var_l_g != null && e.boolean_a(var2_5.var_int_arr_a) != false && var2_5.b(var2_5.var_l_h, (int)var2_5.var_short_e) != false)) ** GOTO lbl165
lbl162:
                    // 3 sources

                    if (!e.boolean_a(var1_1.var_int_arr_a)) {
                        var1_1.void_f(0);
                        break;
                    }
lbl165:
                    // 3 sources

                    var1_1.void_f(1002);
                    break;
                }
                case 1055: {
                    var1_1 = this;
                    if (var1_1 instanceof c) break;
                    if (var1_1.var_l_h != null && n.F <= 0 && var1_1 instanceof n) {
                        var1_1.void_b((m)var1_1.var_l_h);
                        if (var1_1.b(e.var_c_a, 1)) {
                            var1_1.void_f(1052);
                        } else {
                            var1_1.void_a((m)var1_1.var_l_h);
                        }
                        n.F = 500;
                        break;
                    }
                    n.F -= p.a_;
                    break;
                }
                case 1005: {
                    var1_1 = this;
                    if (var1_1.var_int_a <= 0 || --var1_1.var_int_a == 0) {
                        var1_1.a(null, 1002, 0, 0, 0);
                    }
                    if (var1_1 instanceof c || var1_1.var_l_g == null) break;
                    switch (var1_1.var_l_g.x) {
                        case 27: 
                        case 32: {
                            var1_1.void_c(var1_1.var_l_h);
                        }
                    }
                    break;
                }
                case 1002: {
                    var1_1 = this;
                    block37 : switch (var1_1.x) {
                        case 2: {
                            ((c)var1_1).void_h();
                            break;
                        }
                        case 9: {
                            var2_6 = var1_1;
                            if (var2_6.i == null) {
                                var2_6.void_f(1005);
                                break;
                            }
                            if (var2_6.var_short_arr_a[20] == 5) {
                                var3_36 = e.var_c_a;
                                if (var3_36.var_int_e == 1004) break block9;
                                if (var3_36.var_int_e == 1002) break;
                            }
                            if (var2_6.var_boolean_c) {
                                var2_6.T();
                                var2_6.var_boolean_c = false;
                                break;
                            }
                            if (l.l < var2_6.int_k()) break block9;
                            var4_55 = var2_6;
                            var4_55.var_byte_d = (byte)(var4_55.var_byte_d + 1);
                            var5_62 /* !! */  = var4_55;
                            if (var4_55.var_byte_d > n.var_int_arr_e[var5_62 /* !! */ .var_short_arr_a[11]]) {
                                var4_55.var_byte_d = 0;
                                v3 = false;
                            } else {
                                v3 = true;
                            }
                            if (v3) {
                                var2_6.T();
                                break;
                            }
                            switch (var2_6.var_short_arr_a[11]) {
                                case 7: {
                                    var2_6.void_R();
                                    var2_6.ap();
                                    break block37;
                                }
                            }
                            var2_6.void_f(13);
                            break;
                        }
                        case 34: {
                            var1_1.av();
                            break;
                        }
                        case 20: {
                            var2_7 = var1_1;
                            if (var2_7.i == null) {
                                var2_7.void_f(1005);
                                break;
                            }
                            if (l.l >= var2_7.int_k() || var2_7.var_boolean_c) {
                                var2_7.T();
                                var2_7.var_boolean_c = false;
                            } else {
                                break;
                            }
                        }
                    }
                    break;
                }
                case 1052: 
                case 1053: 
                case 1054: 
                case 1056: {
                    if (this.boolean_q()) {
                        this.void_f(1055);
                        break;
                    }
                    this.void_R();
                    break;
                }
                case 1004: {
                    if (this.boolean_q()) {
                        this.void_f(1002);
                        break;
                    }
                    this.void_R();
                    break;
                }
                case 3: {
                    if (this.i != null && this.boolean_P()) {
                        this.void_f(1005);
                        return;
                    }
                    if (this.var_l_h != null) {
                        this.void_a((m)this.var_l_h);
                    }
                    if (this.var_l_f == null) break;
                    this.void_a((m)this.var_l_f);
                    break;
                }
                case 4: {
                    var1_1 = this;
                    var2_2 = l.l >= p.int_d(2000, 6000) ? 1 : 0;
                    if (var2_2 != 0) {
                        if (var1_1.var_l_h != null) {
                            var1_1.void_b((m)var1_1.var_l_h);
                        }
                        var1_1.void_f(0);
                    }
                    if (var1_1.var_l_f == null) break;
                    var1_1.void_f(0);
                    break;
                }
                case 6: {
                    if (!this.boolean_j()) break;
                    this.void_f(0);
                    var1_1 = this;
                    switch (var1_1.x) {
                        case 9: {
                            var3_37 = var2_8 = var1_1;
                            if (!(var2_8.var_short_b < var3_37.var_short_c / 3) || var2_8.var_short_arr_a[11] == 0 || super.boolean_h(104)) break block9;
                            super.aj();
                            break;
                        }
                        case 18: {
                            var2_9 = var1_1;
                            if (var2_9.var_l_g == null) {
                                super.aj();
                                break;
                            }
                            var2_9.void_f(1005);
                        }
                    }
                    break;
                }
                case 1000: {
                    if (this == e.var_c_a) break;
                    if (this.i != null) {
                        if (!this.boolean_P()) break;
                        this.void_M();
                        break;
                    }
                    if (this.var_l_h != null) {
                        this.j.a(this.var_l_h, 25, 0, 0, 0);
                    }
                    if (this.var_l_f == null) break;
                    this.j.a(this.var_l_f, 25, 0, 0, 0);
                    break;
                }
                case 2: {
                    var1_1 = this;
                    if (var1_1.var_int_g == 0) {
                        var1_1.var_int_g = var1_1.int_c(3) << 8;
                    }
                    if (var1_1.boolean_m()) {
                        var1_1.void_f(13);
                    } else if (var1_1.var_l_f != null && !super.boolean_h(104)) {
                        if (!var1_1.b(var1_1.var_l_f, 20)) {
                            var1_1.void_f(13);
                            break;
                        }
                        if (p.c_ % a.l != 0) {
                            var1_1.void_b((m)var1_1.var_l_f);
                            break;
                        }
                    }
                    if (var1_1.var_l_f != null && super.boolean_h(104) && p.c_ % 50 == 0) {
                        var1_1.void_a((m)var1_1.var_l_f);
                    }
                    v4 = var2_2 = var1_1.boolean_J() != false ? a.l : a.m;
                    if (p.c_ % var2_2 != 0) break;
                    var1_1.void_f(var1_1.j, var1_1.k);
                    switch (var1_1.x) {
                        case 9: {
                            var3_40 = var1_1;
                            switch (var3_40.var_short_arr_a[5]) {
                                case 7: {
                                    if (!var3_40.b(var3_40.var_l_f, 1)) break block9;
                                    var3_40.void_f(0);
                                    break;
                                }
                                case 12: {
                                    if (var3_40.var_l_h == null) {
                                        var3_40.void_f(0);
                                        break;
                                    }
                                    if (!var3_40.b(var3_40.var_l_h, (int)var3_40.var_short_e)) break block9;
                                    var3_40.void_f(13);
                                    break;
                                }
                                default: {
                                    if (var3_40.var_l_f != null && var3_40.var_l_f.boolean_l()) {
                                        var3_40.void_a((m)var3_40.var_l_f);
                                    }
                                    super.ao();
                                    break;
                                }
                            }
                            break block9;
                        }
                        case 3: {
                            var3_41 = var1_1;
                            if (var3_41.var_l_f != null && (var3_41.var_l_f.var_int_e == 1 || var3_41.var_l_f.var_int_e == 2)) {
                                var3_41.void_a((m)var3_41.var_l_f);
                            }
                            super.ao();
                            break;
                        }
                        case 20: {
                            var3_42 = var1_1;
                            if (var3_42.var_l_f != null && (var3_42.var_l_f.var_int_e == 1 || var3_42.var_l_f.var_int_e == 2)) {
                                var3_42.void_a((m)var3_42.var_l_f);
                            } else {
                                break;
                            }
                        }
                    }
                    break;
                }
                case 1057: {
                    if (p.c_ % a.e == 0) {
                        this.void_f(this.j, this.k);
                    }
                    var1_1 = l.var_l_d;
                    if (this.boolean_a(this.j, this.k, 2) && this.boolean_d(var1_1)) {
                        if (this.boolean_Q()) {
                            this.v = l.var_l_d.v;
                            var1_1 = l.var_l_d;
                            this.h = 0;
                            this.var_int_g = 0;
                            this.void_a(var1_1.s, var1_1.t);
                            if (var1_1.boolean_c(this)) {
                                this.void_f(1043);
                                break;
                            }
                            this.void_f(1044);
                            break;
                        }
                        this.void_f(13);
                        break;
                    }
                    if (!this.boolean_Q()) break;
                    this.j = l.var_l_d.s;
                    this.k = l.var_l_d.t;
                    break;
                }
                case 13: {
                    var1_1 = this;
                    if (!(var1_1 instanceof c)) {
                        var3_43 = var1_1;
                        if (super.boolean_b()) {
                            v5 = 2000;
                        } else {
                            switch (var3_43.x) {
                                case 9: {
                                    var4_56 = var3_43;
                                    v5 = n.var_int_arr_f[var4_56.var_short_arr_a[11]] * 1000 / a.e;
                                    break;
                                }
                                case 34: {
                                    var4_57 = var3_43;
                                    if (var4_57.var_m_b != null && var4_57.var_m_b.var_short_arr_a[0] == 3) {
                                        v5 = 65535;
                                        break;
                                    }
                                    v5 = 0;
                                    break;
                                }
                                default: {
                                    v5 = n.int_n();
                                }
                            }
                        }
                        if (l.l <= v5) {
                            if (super.boolean_R()) {
                                if (var1_1.boolean_d(4) || p.c_ % a.e != 8) break;
                                var1_1.void_s();
                                break;
                            }
                            block63 : switch (var1_1.x) {
                                case 9: {
                                    var3_43 = var1_1;
                                    if (p.c_ % 8 != 0) break block9;
                                    switch (var3_43.var_short_arr_a[11]) {
                                        case 2: 
                                        case 6: 
                                        case 7: {
                                            if (var3_43.var_byte_c != 17) {
                                                super.ag();
                                                break block63;
                                            }
                                            super.ap();
                                            break block63;
                                        }
                                    }
                                    if (p.int_d(0, 100) < 50) {
                                        super.ag();
                                        break;
                                    }
                                    super.ap();
                                    break;
                                }
                                case 18: {
                                    super.ar();
                                    break;
                                }
                                case 34: {
                                    super.au();
                                    break;
                                }
                                default: {
                                    var1_1.void_f(0);
                                    break;
                                }
                            }
                            break;
                        }
                        var2_2 = var1_1.int_h();
                        switch (var2_2) {
                            case 11: 
                            case 13: {
                                if (var1_1.j == 0 && var1_1.k == 0 || var1_1.boolean_m()) {
                                    var3_43 = var1_1;
                                    var3_43.boolean_I();
                                    break block9;
                                }
                                var1_1.void_a(var1_1.j, var1_1.k, 0);
                                break block9;
                            }
                        }
                    }
                    var1_1.void_f(0);
                    break;
                }
                case 1032: {
                    this.ai();
                    break;
                }
                case 1033: {
                    var1_1 = this;
                    var2_2 = e.int_a(var1_1.j - var1_1.s, var1_1.k - var1_1.t);
                    if (var2_2 >= var1_1.var_int_g) break;
                    var1_1.var_int_g = var2_2;
                    e.void_e();
                    break;
                }
                case 1034: {
                    var1_1 = this;
                    var2_2 = var1_1 instanceof c;
                    if (var2_2 != 0) {
                        ((c)var1_1).void_g();
                    }
                    if (var1_1.var_byte_c != 17) {
                        if (var2_2 != 0) {
                            var1_1.void_f(1);
                            break;
                        }
                        var1_1.void_f(2);
                        break;
                    }
                    var3_33 = (var1_1.int_d(7680) < 0 ? -(-var1_1.int_d(7680) >> 8) : var1_1.int_d(7680) >> 8) / 30;
                    var5_63 = e.int_c(var3_33, var4_53 = (var1_1.int_e(7680) < 0 ? -(-var1_1.int_e(7680) >> 8) : var1_1.int_e(7680) >> 8) / 30);
                    if (var5_63 == 17 || !var1_1.boolean_b(var3_33, var4_53)) break;
                    var1_1.void_f(0);
                    break;
                }
                case 1035: {
                    var1_1 = this;
                    var1_1.void_u();
                    break;
                }
                case 1047: {
                    var1_1 = this;
                    if (l.l >= 2000) {
                        var1_1.void_f(0);
                        break;
                    }
                    if (p.c_ % 8 != 0) break;
                    var1_1.var_short_b = (short)Math.max(0, var1_1.var_short_b - 20);
                    if (var1_1.var_short_b > 0) break;
                    if (var1_1.var_java_lang_Object_a != null && ((l)var1_1.var_java_lang_Object_a).x == 1001) {
                        ((l)var1_1.var_java_lang_Object_a).void_f(-2);
                        var1_1.var_java_lang_Object_a = null;
                    }
                    super.a((l)((n)var1_1.var_java_lang_Object_a), false);
                    break;
                }
                case 18: {
                    if (this.var_l_h != null) {
                        this.void_b((m)this.var_l_h);
                    }
                    this.void_u();
                    break;
                }
                case 1045: {
                    var1_1 = this;
                    if (var1_1.var_h_a.int_b() == var1_1.var_h_a.int_e() - 1) {
                        var3_44 = var1_1;
                        var5_64 = e.var_l_arr_b;
                        var2_2 = e.var_int_y;
                        var6_65 /* !! */  = null;
                        for (var7_67 = 0; var7_67 < var2_2; ++var7_67) {
                            var4_58 = var5_64[var7_67];
                            if (var4_58 == var3_44 || var4_58 == var3_44.var_l_c || var4_58.x != 5 || var4_58.boolean_b(8) || var4_58.boolean_o() || var3_44.var_byte_a != var4_58.var_byte_a || !e.a(var3_44.var_int_arr_a, var4_58.var_int_arr_a)) continue;
                            var6_65 /* !! */  = var4_58.var_l_c instanceof n != false ? (n)var4_58.var_l_c : e.var_c_a;
                        }
                        var2_10 = var6_65 /* !! */ ;
                        if (var2_10 != null) {
                            var1_1.var_short_b = (short)(var1_1.var_short_b - 40);
                            if (var1_1.var_short_b > 0) {
                                var1_1.void_f(1045);
                                break;
                            }
                            super.a(var2_10, false);
                            break;
                        }
                    }
                    if (!var1_1.boolean_q()) break;
                    if (var1_1.var_i_a != null) {
                        var1_1.void_f(0);
                        break;
                    }
                    var1_1.void_f(var1_1.int_c(4));
                }
            }
            block74 : switch (this.x) {
                case 2: {
                    ((c)this).void_a();
                    break;
                }
                case 18: {
                    var1_1 = this;
                    if (var1_1.var_java_lang_Object_a != null && ((l)var1_1.var_java_lang_Object_a).x == 1001) {
                        ((l)var1_1.var_java_lang_Object_a).void_a(var1_1.s, var1_1.t);
                    }
                    if (!var1_1.boolean_b(8) && var1_1.boolean_f()) {
                        ++n.E;
                    }
                    block82 : switch (var1_1.var_int_e) {
                        case 0: {
                            var2_11 = var1_1;
                            switch (var2_11.var_short_arr_a[5]) {
                                case 2: 
                                case 5: {
                                    break block82;
                                }
                            }
                            if (l.l <= n.int_n()) break block74;
                            p.int_d(0, 3);
                            var2_11.void_f(13);
                            break;
                        }
                        case 2: {
                            var2_12 = var1_1;
                            if (var2_12.var_short_arr_arr_b == o.k) break block74;
                            var3_45 = var2_12;
                            if (var3_45.var_l_g != null) break block74;
                            if (var2_12.boolean_a(e.var_c_a.s, e.var_c_a.t, 1) && p.int_d(1000, 3000) < 1100 && !e.var_c_a.boolean_b(64)) {
                                var2_12.void_f(8);
                                e.a(1, var2_12.s, var2_12.t, 4, 3, var2_12);
                                var2_12.var_l_c = e.var_c_a;
                                break;
                            }
                            var3_45 = var2_12;
                            var5_62 /* !! */  = e.var_l_arr_b;
                            var2_13 = e.var_int_y;
                            for (var6_66 = 0; var6_66 < var2_13; ++var6_66) {
                                if (var5_62 /* !! */ [var6_66].x != 18 || var5_62 /* !! */ [var6_66] == var3_45 || (var4_59 = (n)var5_62 /* !! */ [var6_66]).boolean_b(0x20000000)) continue;
                                var7_67 = m.int_a((m)var3_45, var4_59);
                                if (var4_59.var_short_b <= 0 || var7_67 > 11520 || var7_67 <= 5632 || var4_59.var_l_g != null || var4_59.var_l_c != null || p.int_d(1000, 3000) >= 1060) continue;
                                var3_45.void_f(8);
                                e.a(1, var3_45.s, var3_45.t, 4, n.var_int_arr_h[p.int_d(0, n.var_int_arr_h.length)], var3_45);
                                var3_45.var_l_c = var4_59;
                                ((n)var3_45.var_l_c).var_l_c = var3_45;
                                ((n)var3_45.var_l_c).void_b((m)var3_45);
                                ((n)var3_45.var_l_c).void_f(8);
                                v6 = true;
                                break block74;
                            }
                            v6 = false;
                            break;
                        }
                        case 8: {
                            var2_14 = var1_1;
                            if (var2_14.var_l_g != null) break block74;
                            if (var2_14.var_l_c == null) {
                                var2_14.void_f(13);
                                break;
                            }
                            if (p.c_ / var2_14.r % 2 != 0) {
                                var2_14.void_f(13);
                                break;
                            }
                            if (var2_14.var_l_c != null) {
                                var2_14.void_b((m)var2_14.var_l_c);
                            }
                            if (var2_14.var_l_c instanceof c) {
                                if (p.int_d(1000, 3000) < 1030 && var2_14.var_l_c instanceof c) {
                                    e.a(1, var2_14.s, var2_14.t, 4, n.var_int_arr_h[p.int_d(0, n.var_int_arr_h.length)], var2_14);
                                }
                            } else if (p.int_d(1000, 3000) < 1015) {
                                e.a(1, var2_14.s, var2_14.t, 4, n.var_int_arr_g[p.int_d(0, n.var_int_arr_g.length)], var2_14);
                            }
                            if (var2_14.boolean_a(var2_14.var_l_c.s, var2_14.var_l_c.t, 2) && l.l <= 5000) break block74;
                            var2_14.var_l_c.void_f(13);
                            var2_14.var_l_c = null;
                            super.ar();
                            break;
                        }
                        case 1005: {
                            var2_15 = var1_1;
                            if (var2_15.var_l_h == null || var2_15.var_l_g == null || super.boolean_P()) break block74;
                            var2_15.a(var2_15.var_l_h, 25, 0, 0, 0);
                            break;
                        }
                        case 7: {
                            var2_16 = var1_1;
                            var2_16.void_x();
                            break;
                        }
                        case 1000: {
                            break;
                        }
                        case 1002: {
                            var2_17 = var1_1;
                            if (var2_17.i == null) {
                                var2_17.void_f(1005);
                                break;
                            }
                            if (l.l >= super.int_k()) {
                                var3_46 = var2_17;
                                if (super.boolean_h(100)) {
                                    var2_17.T();
                                    break;
                                }
                                var2_17.void_f(1052);
                            } else {
                                break;
                            }
                        }
                    }
                    break;
                }
                case 20: {
                    var1_1 = this;
                    switch (var1_1.var_int_e) {
                        case 0: {
                            var2_18 = var1_1;
                            if (var2_18.var_l_h != null) {
                                var2_18.a(var2_18.var_l_h, 25, 0, 0, 0);
                                break;
                            }
                            if (var2_18.var_l_f != null && var2_18.var_l_f.var_int_e != 7) {
                                var2_18.a(var2_18.var_l_f, 25, 0, 0, 0);
                                break;
                            }
                            switch (var2_18.var_short_arr_a[5]) {
                                case 5: {
                                    var3_47 = e.m_a(var2_18.var_short_arr_a[14]);
                                    if (var3_47 == null || var2_18.b(var3_47, (int)var2_18.var_short_e) || !(var3_47 instanceof l) || ((l)var3_47).var_int_e == 7) break;
                                    var2_18.a(var3_47, 25, 0, 0, 0);
                                }
                            }
                            break;
                        }
                        case 1: {
                            break;
                        }
                        case 1005: {
                            var2_19 = var1_1;
                            if (var2_19.var_l_h == null || super.boolean_P()) break block74;
                            var2_19.a(var2_19.var_l_h, 25, 0, 0, 0);
                            break;
                        }
                        case 7: {
                            var2_20 = var1_1;
                            var2_20.void_x();
                            break;
                        }
                        case 13: {
                            var2_21 = var1_1;
                            var2_21.void_f(0);
                        }
                    }
                    break;
                }
                case 9: {
                    var1_1 = this;
                    switch (var1_1.var_int_e) {
                        case 0: {
                            var2_22 = var1_1;
                            switch (var2_22.var_short_arr_a[5]) {
                                case 0: {
                                    if (var2_22.b(e.var_c_a, 5)) {
                                        var2_22.void_b((m)e.var_c_a);
                                        break;
                                    }
                                    if (var2_22.var_h_a.int_a() < 28 || var2_22.var_h_a.int_a() >= 36 || var2_22.var_h_a.int_b() != 1) break;
                                    e.void_d(50);
                                    break;
                                }
                                case 1: {
                                    super.an();
                                    break;
                                }
                                case 2: {
                                    super.am();
                                    break;
                                }
                                case 7: {
                                    var4_60 = var2_22;
                                    var5_62 /* !! */  = (l[])e.m_a(var4_60.var_short_arr_a[15]);
                                    var4_60.var_l_f = var5_62 /* !! */ ;
                                    if (((n)var4_60.var_l_f).j != null) {
                                        if (var4_60.b(var4_60.var_l_f, 1)) {
                                            var4_60.void_f(1007);
                                            break;
                                        }
                                        var4_60.void_a((m)var4_60.var_l_f);
                                        break;
                                    }
                                    if (var4_60.j == null) break;
                                    var4_60.void_f(1);
                                    break;
                                }
                                case 5: {
                                    var3_48 = e.m_a(var2_22.var_short_arr_a[15]);
                                    if (var3_48 == null || var2_22.b(var3_48, (int)var2_22.var_short_e)) break;
                                    var2_22.a(var3_48, 25, 0, 0, 0);
                                    break;
                                }
                                case 11: {
                                    if (!var2_22.boolean_t() || var2_22.boolean_m()) {
                                        var2_22.void_f(13);
                                        break;
                                    }
                                    var2_22.void_e(var2_22.j, var2_22.k);
                                    break;
                                }
                                case 13: {
                                    var3_49 = var2_22;
                                    var3_49.boolean_I();
                                }
                            }
                            super.ao();
                            break;
                        }
                        case 1: {
                            var2_23 = var1_1;
                            super.ao();
                            break;
                        }
                        case 7: {
                            var2_24 = var1_1;
                            var2_24.void_x();
                            break;
                        }
                        case 1007: {
                            super.al();
                            break;
                        }
                        case 1008: {
                            super.ak();
                            break;
                        }
                        case 1005: {
                            var2_25 = var1_1;
                            if (var2_25.var_l_h == null || super.boolean_P()) break block74;
                            if (var2_25.var_short_arr_a[5] == 2) {
                                var2_25.void_f(16);
                                break;
                            }
                            var3_50 = var2_25;
                            switch (var3_50.var_short_arr_a[11]) {
                                case 0: {
                                    break;
                                }
                                case 1: 
                                case 5: 
                                case 10: {
                                    var3_50.a(var3_50.var_l_h, 25, 0, 0, 0);
                                    break;
                                }
                                case 2: 
                                case 6: 
                                case 7: {
                                    if (!var3_50.boolean_m()) {
                                        var4_61 = var3_50;
                                        if (l.l > p.int_d(10, 15)) {
                                            var5_62 /* !! */  = var4_61.m_a(1, (int)var4_61.var_short_a);
                                            if (var5_62 /* !! */  != null) {
                                                var4_61.void_a((m)var5_62 /* !! */ );
                                                var4_61.void_f(1042);
                                                break;
                                            }
                                            if (p.int_d(0, 3) == 0) {
                                                var4_61.v = p.int_d(0, 360);
                                                var4_61.void_q();
                                                break;
                                            }
                                            var4_61.void_f(0);
                                            break;
                                        }
                                        if (l.l <= 15) break block74;
                                        var4_61.void_f(0);
                                        break;
                                    }
                                    break block311;
                                }
                                case 3: {
                                    super.aj();
                                }
                            }
                            break block74;
                        }
                        case 1042: {
                            var2_26 = var1_1;
                            if (var2_26.boolean_n()) {
                                var2_26.void_a(var2_26.j, var2_26.k);
                                if (var2_26.var_l_h != null && var2_26.j == null) {
                                    var2_26.void_b((m)var2_26.var_l_h);
                                }
                                var2_26.void_f(13);
                            } else {
                                break;
                            }
                        }
                    }
                    break;
                }
                case 3: {
                    var1_1 = this;
                    switch (var1_1.var_int_e) {
                        case 0: {
                            var2_27 = var1_1;
                            if (var2_27.var_short_arr_a[5] != 2) {
                                if (var2_27.var_short_arr_a[5] != -1) {
                                    var2_27.void_b((m)e.var_c_a);
                                }
                                if (var2_27.var_i_a != null && (var2_27.r == var2_27.var_i_a.var_short_arr_a[12] || var2_27.r == var2_27.var_i_a.var_short_arr_a[13]) && var2_27.b(e.var_c_a, 3) || var2_27.boolean_v()) {
                                    if (e.boolean_b(11)) {
                                        var3_51 = var2_27;
                                        if (var3_51.var_short_arr_a[5] != 3 && var3_51.var_short_arr_a[12] > 0 && var3_51.var_i_a == null) {
                                            var3_51.var_short_arr_a[12] = -1;
                                        }
                                    }
                                    super.ao();
                                }
                            }
                            switch (var2_27.var_short_arr_a[5]) {
                                case 3: {
                                    var2_27.void_f(1051);
                                    break;
                                }
                                case 0: {
                                    break;
                                }
                                case 1: {
                                    super.an();
                                    break;
                                }
                                case 2: {
                                    super.am();
                                }
                            }
                            if (e.boolean_a(var2_27.var_int_arr_a)) break block74;
                            var2_27.void_G();
                            break;
                        }
                        case 1051: {
                            if (var1_1.boolean_v() && var1_1.var_i_a != null && e.var_c_a.j == null && e.var_int_G != 2) {
                                e.var_int_G = 2;
                                e.var_n_a = var1_1;
                                e.void_a(8, 6, 7);
                                break;
                            }
                            break block311;
                        }
                        case 1: {
                            var2_28 = var1_1;
                            super.ao();
                            break;
                        }
                        case 1046: {
                            if (var1_1.var_i_a == null) {
                                var1_1.void_f(0);
                                break;
                            }
                            break block311;
                        }
                        case 8: {
                            var2_29 = var1_1;
                            if (e.boolean_a()) {
                                e.void_h();
                                var2_29.void_f(0);
                            }
                            e.void_g();
                            break;
                        }
                        case 16: {
                            var2_30 = var1_1;
                            super.ao();
                            break;
                        }
                        case 1007: {
                            super.al();
                            break;
                        }
                        case 1008: {
                            super.ak();
                            break;
                        }
                        case 6: {
                            if (var1_1.var_short_arr_a[5] == 2) {
                                var1_1.void_f(16);
                            } else {
                                break;
                            }
                        }
                    }
                    break;
                }
                case 34: {
                    var1_1 = this;
                    switch (var1_1.var_int_e) {
                        case 0: 
                        case 13: {
                            super.au();
                            break;
                        }
                        case 7: {
                            var1_1.void_x();
                            break;
                        }
                        case 1005: {
                            var2_31 = var1_1;
                            super.boolean_P();
                            break;
                        }
                        case 1002: {
                            super.av();
                        }
                    }
                    if (var1_1.var_m_b == null) break;
                    var2_32 = var1_1;
                    var3_52 = var2_32.var_m_b.var_short_arr_a[0];
                    var4_53 = var2_32.var_m_b.var_short_arr_a[1];
                    switch (var3_52) {
                        case 0: {
                            super.as();
                            break block74;
                        }
                        case 1: {
                            if (var2_32.var_boolean_b) {
                                ++var2_32.m;
                            }
                            if (var2_32.m < var4_53) break block74;
                            break;
                        }
                        case 3: {
                            if (l.l <= var4_53 * 1000) break block74;
                            break;
                        }
                        case 4: 
                        case 5: {
                            if (!var2_32.boolean_m()) break block74;
                        }
                    }
                    super.as();
                }
            }
        }
        if (this.var_int_c > 0 && --this.var_int_c <= 0) {
            this.void_q();
        }
        if (this.B > 0) {
            --this.B;
        }
        if (this.var_l_g != null) {
            this.var_l_g.a_();
        }
    }

    final void e(Graphics object) {
        if (this.B > 0 && p.c_ % 4 < 2) {
            return;
        }
        if (this.int_c() == 2) {
            e.var_d_a.a(this.var_byte_arr_a, this.var_byte_arr_b, (byte)this.var_int_b);
            this.d((Graphics)object);
            if (this.var_int_e == 1050) {
                Object object2 = object;
                object = this;
                c c2 = e.var_c_a;
                if (c2.var_n_a == object) {
                    c2.int_arr_c();
                    e.a(object2, m.c[0] - e.var_int_M, m.c[1] - e.var_int_N, object.s - e.var_int_M, object.t - e.var_int_N);
                }
            }
        } else if (this.var_h_a != null) {
            this.d((Graphics)object);
        }
        if (this.var_boolean_b && this instanceof c && (object = this).boolean_h(100) && e.boolean_b()) {
            int n2 = 0 + this.int_b(45);
            var_h_f.void_b(n2, -1);
            g.a(var_h_f, this.var_l_g.s < 0 ? -(-this.var_l_g.s >> 8) : this.var_l_g.s >> 8, this.var_l_g.t < 0 ? -(-this.var_l_g.t >> 8) : this.var_l_g.t >> 8);
        }
    }

    final void f(Graphics object) {
        switch (this.x) {
            case 3: {
                object = this;
                g.a(object.var_h_e, object.var_h_a.var_int_a, object.var_h_a.var_int_b + -60);
                if (object.var_short_arr_a[5] == 3) {
                    e.var_h_a.void_b(1, -1);
                    e.var_h_a.void_a(object.var_h_a.var_int_a - 3, object.var_h_a.var_int_b);
                    e.var_h_a.void_b(1);
                    e.var_h_a.void_a();
                }
            }
            case 9: {
                break;
            }
            case 2: {
                ((c)this).void_d();
            }
        }
        if (this.var_int_e == 1006) {
            g.a(this.var_h_e, this.var_h_a.var_int_a, this.var_h_a.var_int_b);
        }
    }

    private boolean boolean_d(l l2) {
        block9: {
            block8: {
                boolean bl;
                block7: {
                    if (l2 != null && !e.boolean_b()) break block8;
                    if (l2.var_byte_a != n2.var_byte_a || !n2.boolean_a((m)l2, 0)) break block9;
                    if (!(l2.var_l_c instanceof n)) break block8;
                    if (!(l2.var_l_c instanceof n)) break block9;
                    n n2 = (n)l2.var_l_c;
                    if (n2.j == null) {
                        bl = true;
                    } else {
                        int n3 = n2.j.v;
                        n2.j.v -= 90;
                        while (n2.j.v <= n3 + 90) {
                            l.n = n2.j.int_d(10752);
                            if (!n2.boolean_a(l.n, l.o = n2.j.int_e(10752))) {
                                n2.j.v = n3;
                                bl = true;
                                break block7;
                            }
                            n2.j.v += 180;
                        }
                        n2.j.v = n3;
                        bl = false;
                    }
                }
                if (!bl) break block9;
            }
            return true;
        }
        return false;
    }

    final void void_b(l l2) {
        if (!this.boolean_d(l2) && e.boolean_b()) {
            return;
        }
        if (l2.boolean_b(8)) {
            return;
        }
        if (e.var_boolean_y && this instanceof c) {
            if (l2 != null) {
                c.var_l_b = l2;
                e.void_f();
            }
            e.var_boolean_y = false;
        }
        this.void_e(l2);
        this.v = this.j.v;
        this.j.a(this, 1000, this.s, this.t, 0);
        if (this instanceof c && this.j.var_i_a != null && this.j.var_i_a.var_short_arr_a[1] == 19) {
            this.j.var_i_a.void_b(1007);
        }
        this.void_f(1000);
        this.void_q();
        this.void_b(1002);
        l2 = this;
        m m2 = null;
        switch (l2.x) {
            case 9: {
                m2 = e.m_a(l2.var_short_arr_a[15]);
                break;
            }
            case 20: {
                m2 = e.m_a(l2.var_short_arr_a[14]);
            }
        }
        if (m2 instanceof l) {
            l2.a(m2, 1000, 0, 0, 0);
        }
        if (this.boolean_g(2)) {
            this.p(2);
        }
        if (this == e.var_c_a) {
            e.a(this.j, false, 0);
        }
    }

    final void void_Q() {
        this.i(false);
    }

    final void i(boolean bl) {
        if (this.j != null) {
            if (!e.boolean_b() && this.j.var_int_g > 0) {
                this.j.var_int_g = 0;
            }
            if (this.j.var_int_g > 0 && !bl) {
                return;
            }
            bl = false;
            int n2 = this.j.v;
            this.j.v -= 90;
            while (this.j.v <= n2 + 90) {
                l.n = this.j.int_d(10752);
                if (!this.boolean_a(l.n, l.o = this.j.int_e(10752))) {
                    this.j.v = n2;
                    bl = true;
                    break;
                }
                this.j.v += 180;
            }
            this.j.v = n2;
            if (bl || this.var_short_b <= 0 && this.x != 3) {
                this.j.a(this, 1001, this.s, this.t, 0);
                this.var_boolean_e = this.j.var_boolean_e;
                this.var_byte_a = this.j.var_byte_a;
                this.void_e((l)null);
                if (this == e.var_c_a) {
                    e.var_boolean_l = false;
                    e.void_i();
                }
                this.void_a(l.n, l.o);
                if (this.var_short_b > 0) {
                    this.void_f(0);
                }
            }
        }
        if (this == e.var_c_a) {
            e.a((l)this, false, 0);
        }
    }

    private void void_e(l l2) {
        this.j = l2;
        this.b(this.j == null);
        e.var_boolean_w = true;
    }

    private boolean boolean_e(l l2) {
        if (this.A == 2 || this.A == 6 || this.A == 3 || this.A == 4 || this.A == 5) {
            return this.var_l_g.var_short_arr_a[5] * 30 >= (m.int_a((m)l2, this) < 0 ? -(-m.int_a((m)l2, this) >> 8) : m.int_a((m)l2, this) >> 8);
        }
        return true;
    }

    private void void_h() {
        if (this.var_l_f != null && this.var_l_f.var_short_b > 0 && this.var_l_f.boolean_b(1024) && this.var_l_f.boolean_f()) {
            if (this.boolean_e(this.var_l_f) && this.var_l_f != this.var_l_h && this.var_l_f.boolean_b(4096) && this.boolean_f(this.var_l_f) && this.boolean_a(this.var_l_f, (int)this.var_short_a, 45)) {
                this.a(this.var_l_f, 1000, 0, 0, 0);
                return;
            }
            if (p.c_ % a.m == 0 && this.var_l_f != null) {
                if (this.j != null) {
                    this.j.void_a((m)this.var_l_f);
                    return;
                }
                this.void_a((m)this.var_l_f);
            }
            return;
        }
        if (this.x == 18) {
            return;
        }
        if (this.var_l_g.x == 102 && this.j != null) {
            this.void_f();
        }
        l[] lArray = e.var_l_arr_b;
        int n2 = e.var_int_y;
        for (int i2 = 0; i2 < n2; ++i2) {
            l l2;
            n n3;
            l l3 = lArray[i2];
            if (l3 == this.var_l_h || !this.boolean_b((m)l3) || !((n3 = this).boolean_f(l2 = l3) && n3.boolean_a(l2, (int)n3.var_short_a, 45))) continue;
            this.var_boolean_f = true;
            this.var_int_a = a.j;
            if (!this.boolean_e(l3)) continue;
            this.a(l3, 1000, 0, 0, 0);
            return;
        }
        if (this.var_l_f != null) {
            if (this.j != null) {
                this.j.void_a((m)this.var_l_f);
                return;
            }
            this.void_a((m)this.var_l_f);
        }
    }

    private boolean boolean_b(m m2) {
        if (this.var_l_g == null) {
            return false;
        }
        if (m2 != this && !m2.boolean_b(0x20000000) && m2 instanceof l && e.boolean_a(m2.var_int_arr_a)) {
            m2 = (l)m2;
            switch (this.var_l_g.x) {
                case 104: {
                    return m2.boolean_b(4096);
                }
                case 100: {
                    return m2.boolean_b(4096);
                }
                case 102: {
                    return m2.boolean_b(0x200000) && m2 != this.var_n_a;
                }
                case 27: 
                case 32: {
                    return m2.boolean_b(0x201000);
                }
            }
        }
        return false;
    }

    private boolean boolean_f(l l2) {
        int n2;
        l l3;
        if (l2 == null) {
            return false;
        }
        if (this.x == 9 && l2.x == 18) {
            return false;
        }
        if (!this.boolean_a(l2)) {
            return false;
        }
        if (this.x == 9 && !((l3 = l2) != null)) {
            return false;
        }
        int n3 = this.int_b(l2);
        if (n3 == -1) {
            return false;
        }
        if (this.var_l_h == null) {
            return true;
        }
        n3 = this.int_b(this.var_l_h);
        if (n3 > (n2 = this.int_b(l2))) {
            return false;
        }
        if (n3 < n2) {
            return true;
        }
        if (this.var_int_e == 1002) {
            return false;
        }
        return this.boolean_a((m)l2, (m)this.var_l_h);
    }

    private int int_b(l l2) {
        int n2 = 1;
        if (l2.x == 18) {
            n2 = 0;
        }
        if (this.x == 20) {
            l l3 = l2;
            n n3 = this;
            if (!(n3.var_short_arr_a[15] == 3 ? true : n3.var_l_f != null && l3 == n3.var_l_f)) {
                n2 = -1;
            }
        }
        if (l2.x == 28) {
            n2 = 2;
        }
        if (this.boolean_h(104)) {
            n2 = 1;
        }
        return n2;
    }

    final void void_R() {
        this.var_boolean_b = this.boolean_a();
        if (this.var_l_g.x == 104 && this.j == null) {
            if ((this.var_l_h == null || !this.b((m)this.var_l_h, this.var_short_e - 1)) && this.var_h_a.int_b() == 0 && this instanceof c) {
                e.var_c_a.v = e.var_c_a.int_b(180) == 0 ? 0 : 180;
                e.var_int_L = 10;
                e.var_c_a.var_int_g = 256;
            }
            if (this.var_l_h != null && this.var_l_h != e.var_c_a && this.var_l_h.x != 28 && this.var_l_h.x != e.var_c_a.x && ++G <= 3 && !this.boolean_G() && !this.var_boolean_b && this.b((m)this.var_l_h, (int)this.var_short_e)) {
                e.var_c_a.void_b(this.var_l_h.s + 7680, this.var_l_h.t, 1056);
            }
        }
        if (this.var_boolean_b) {
            switch (this.var_l_g.x) {
                case 100: {
                    int n2;
                    int n3;
                    boolean bl;
                    n n4 = this;
                    if (n4.var_l_h == null || !(n4.var_l_h instanceof n) || n4.var_l_h instanceof n && ((n)n4.var_l_h).var_boolean_g) {
                        if (n4 instanceof c) {
                            if (n4.var_short_arr_arr_c[n4.A][1] > 0) {
                                if (n4.A == 4 || n4.A == 3) {
                                    e.void_c(51);
                                } else {
                                    e.void_c(50);
                                }
                            }
                        } else if (n4.A == 4 || n4.A == 3) {
                            e.void_d(51);
                        } else {
                            e.void_d(50);
                        }
                    }
                    n n5 = n4;
                    if (n5.var_short_arr_arr_c[n5.A][1] > 0) {
                        short[] sArray = n5.var_short_arr_arr_c[n5.A];
                        sArray[1] = (short)(sArray[1] - 1);
                        bl = true;
                    } else {
                        bl = false;
                    }
                    if (!bl) break;
                    if (n4.var_l_h != null && n4.j == null) {
                        n4.void_b((m)n4.var_l_h);
                        if (n4.i == null) {
                            n4.void_c();
                        } else {
                            n4.i.void_a(n4.var_l_h, n4.int_l());
                        }
                    }
                    n n6 = n4;
                    n6.int_arr_c();
                    if (m.c[0] == n4.s && m.c[1] == n4.t) break;
                    n4.var_l_g.void_a(m.c[0], m.c[1]);
                    l l2 = n4.var_l_h;
                    if (n4.i == null) {
                        l2 = null;
                    }
                    if (l2 != null) {
                        n3 = n4.i.s;
                        n2 = n4.i.t;
                    } else {
                        n3 = e.int_b(m.c[0], n4.v, 92160);
                        if (!n4.boolean_a(n3, n2 = e.int_a(m.c[1], n4.v, 92160), 2, m.c)) {
                            n3 = m.c[0];
                            n2 = m.c[1];
                        }
                    }
                    if (n4.x == 2 && n4.A == 3) {
                        int n7;
                        n5 = n4;
                        l[] lArray = e.var_l_arr_b;
                        int n8 = e.var_int_y;
                        int n9 = 1;
                        for (n7 = 0; n7 < n8; ++n7) {
                            l l3 = lArray[n7];
                            if (l3 == n5.var_l_h || !n5.boolean_b((m)l3) || !n5.boolean_a(l3, (int)n5.var_short_e, 45)) continue;
                            l3.int_arr_a(m.b);
                            n5.var_l_g.void_a(l3, m.b[0] + m.b[2] >> 1, m.b[1] + m.b[3] >> 1);
                            if (++n9 > 3) break;
                        }
                        n7 = n5.v;
                        n5.v -= 22;
                        while (n9 < 3) {
                            int n10 = e.int_b(m.c[0], n5.v, 92160);
                            int n11 = e.int_a(m.c[1], n5.v, 92160);
                            n5.var_l_g.void_a(null, n10, n11);
                            n5.v += 45;
                            ++n9;
                        }
                        n5.v = n7;
                    }
                    n4.var_l_g.a(l2, 1000, n3, n2, 0);
                    break;
                }
                case 104: {
                    int n12;
                    n n13 = this;
                    if (n13.i == null || n13.j != null || n13.var_l_h == null || !n13.b((m)n13.var_l_h, (int)n13.var_short_e) || n13.var_l_h.x == 28 || n13.var_l_h != null && n13.var_l_h.x != 28 && n13.var_l_h.x != 11 && n13.var_l_h.var_int_e == 4) break;
                    n13.void_b((m)n13.var_l_h);
                    int n14 = n12 = e.var_c_a.s > n13.var_l_h.s ? 1 : -1;
                    if (n13.var_l_h != e.var_c_a && l.boolean_b(n13.var_l_h) && n13.var_byte_c != 17 && e.var_c_a.t != n13.var_l_h.t) {
                        e.var_c_a.void_a(n13.var_l_h.s + n12 * 7680, n13.var_l_h.t);
                    }
                    if (n13.var_int_e == 1053 && l.boolean_b(e.var_c_a)) {
                        n13.var_l_h.void_a(e.var_c_a.s - n12 * 8960, e.var_c_a.t);
                    }
                    if (n13.var_l_h != e.var_c_a && n13.var_int_e == 1052 && l.boolean_b(e.var_c_a)) {
                        n13.var_l_h.void_a(e.var_c_a.s - n12 * 7680, e.var_c_a.t);
                    }
                    if (n13.var_l_h instanceof n && ((n)n13.var_l_h).var_boolean_g) {
                        e.void_e(p.int_d(38, 40));
                    }
                    if (n13.var_l_h != e.var_c_a && l.boolean_b(n13.var_l_h) && n13.var_int_e == 1052) {
                        n13.var_l_h.var_int_g = -100;
                    }
                    if (l.boolean_b(e.var_c_a) || n13.boolean_G()) {
                        n13.var_l_g.a(n13.var_l_h, 1000, n13.i.s, n13.i.t, 0);
                    }
                    G = 0;
                    break;
                }
                case 102: {
                    if (!(this instanceof c)) break;
                    int n15 = this.i.t;
                    int n16 = this.i.s;
                    n n17 = this;
                    n17.void_b((m)n17.var_l_h);
                    n n18 = n17;
                    n18.int_arr_c();
                    n17.var_l_g.void_a(m.c[0], m.c[1]);
                    n17.var_l_g.b(n17);
                    n17.var_l_g.a(n17.var_l_h, 1000, n16, n15, 0);
                    n17.i.void_f(-2);
                    n17.i = null;
                    break;
                }
                case 27: 
                case 32: {
                    this.ai();
                }
            }
            if (e.var_l_d == this) {
                e.void_k();
            }
        }
        boolean cfr_ignored_0 = this instanceof c;
        this.var_int_c = 3;
    }

    final boolean boolean_G() {
        return Math.abs(e.var_c_a.s - this.var_l_h.s) >> 8 <= 35 && Math.abs(e.var_c_a.t - this.var_l_h.t) >> 8 <= 35;
    }

    private boolean boolean_P() {
        boolean bl = false;
        if (this.var_l_h != null && this.var_l_g != null && e.boolean_a(this.var_int_arr_a) && this.b((m)this.var_l_h, (int)this.var_short_a)) {
            switch (this.var_l_g.x) {
                case 100: 
                case 104: {
                    this.void_M();
                }
                case 27: 
                case 32: {
                    bl = true;
                }
            }
            return bl;
        }
        return false;
    }

    private void void_i() {
        if (this instanceof c && e.boolean_b(6)) {
            if (this.var_int_e == 1057) {
                this.void_f(0);
                if (l.var_l_d != null) {
                    l.var_l_d.void_f(1001);
                }
                p.s();
                return;
            }
            this.var_boolean_a = true;
            if (this.var_int_e == 1015 || this.var_int_e == 1016) {
                e.var_c_a.void_i();
            }
        }
        if (this.var_boolean_a) {
            int n2 = 0;
            this.b(n2, false);
        }
    }

    final boolean boolean_H() {
        return this.var_int_e == 1011 || this.var_int_e == 1010;
    }

    final boolean boolean_I() {
        m m2 = null;
        if (this.int_h() == 11) {
            if (this.boolean_t()) {
                m2 = this.l_b();
            } else {
                this.void_b(29);
            }
        } else if (this.var_short_arr_a[5] == 13) {
            m2 = e.m_b(this.var_short_arr_a[15]);
            if (m2 != null) {
                this.var_short_arr_a[15] = m2.var_short_arr_a[3];
            }
        } else {
            m2 = this.m_a(-1, 26, 45);
        }
        if (m2 != null) {
            this.void_e(m2.s, m2.t);
        }
        return m2 != null;
    }

    private boolean boolean_Q() {
        return this instanceof c && l.var_l_d != null && !l.var_l_d.boolean_b(8);
    }

    final boolean boolean_J() {
        int n2 = this.int_h();
        n2 = n2 == 13 || n2 == 11 ? 1 : 0;
        if (!n2) {
            block0 : switch (this.x) {
                case 9: {
                    n n3 = this;
                    switch (n3.var_short_arr_a[11]) {
                        case 1: 
                        case 5: {
                            int n4 = 1;
                            break block0;
                        }
                        default: {
                            int n4 = n2 = 0;
                        }
                    }
                }
            }
        }
        if (!n2 && this.j != null) {
            n2 = this.j.boolean_u();
        }
        return n2 != 0;
    }

    private boolean boolean_R() {
        return this.boolean_J() || this.boolean_b();
    }

    private void ag() {
        boolean bl = false;
        n n2 = this;
        if (p.c_ % a.e <= 0) {
            m m2 = n2.m_a(-1, (int)n2.var_short_a);
            if (m2 != null) {
                n2.void_a(m2);
                return;
            }
            if (p.int_d(0, 100) < 50) {
                n2.void_g(4);
                return;
            }
            n2.void_s();
        }
    }

    final void S() {
        if (this.var_l_b != null && this.j == null) {
            m m2 = e.m_a();
            if (this == m2 && this.x == 3 && ((n)m2).j == null) {
                e.a(this.var_h_a.var_int_a, this.var_h_a.var_int_b, true);
            }
            if (this == (m2 = e.m_b()) && this.x == 3 && ((n)m2).j == null) {
                e.a(this.var_h_a.var_int_a, this.var_h_a.var_int_b, false);
            }
        }
    }

    private void ah() {
        if (this.var_l_h != null) {
            this.void_b((m)this.var_l_h);
        }
        switch (this.var_l_g.x) {
            case 102: {
                this.void_f(1012);
                return;
            }
            case 27: 
            case 32: {
                return;
            }
        }
        this.void_f(1001);
    }

    private void ai() {
        this.var_boolean_b = this.boolean_a();
        if (this.var_boolean_b) {
            boolean bl;
            n n2 = this;
            if (!(n2 instanceof c)) {
                n2.var_short_arr_arr_c[n2.A][0] = 999;
            }
            if (n2.var_short_arr_arr_c[n2.A][1] > 0) {
                short[] sArray = n2.var_short_arr_arr_c[n2.A];
                sArray[1] = (short)(sArray[1] - 1);
                bl = true;
            } else if (n2.var_short_arr_arr_c[n2.A][0] > 0) {
                short[] sArray = n2.var_short_arr_arr_c[n2.A];
                sArray[0] = (short)(sArray[0] - 1);
                bl = true;
            } else {
                bl = false;
            }
            if (bl) {
                l.a(this, this.var_l_h, this.A);
                e.void_c(55);
                this.var_l_g.void_b(1002);
            }
        }
        if (this.boolean_q()) {
            this.void_f(this.x == 2 ? 0 : 13);
        }
    }

    public final boolean boolean_k() {
        if (this.var_byte_c == 17) {
            return false;
        }
        return super.boolean_k();
    }

    private void aj() {
        if (this.var_l_h != null) {
            this.c((m)this.var_l_h);
        }
        this.void_f(4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void void_c(l l2) {
        boolean bl;
        n n2 = this;
        if (n2.var_int_e == 1032) return;
        if (!n2.boolean_b()) return;
        if (n2.var_l_g.var_int_e != 0) return;
        if (n2.var_l_g == null) return;
        switch (n2.var_l_g.x) {
            case 100: {
                if (n2.var_short_arr_arr_c[n2.A][1] <= 0) {
                    return;
                }
                bl = false;
                break;
            }
            case 27: 
            case 32: {
                if (n2.var_short_arr_arr_c[n2.A][0] <= 0) {
                    return;
                }
                bl = false;
                break;
            }
            default: {
                bl = false;
                break;
            }
        }
        if (bl) return;
        boolean bl2 = true;
        if (!bl2) {
            return;
        }
        if (l2 != null) {
            this.void_b((m)l2);
        }
        this.void_f(1032);
    }

    public final void T() {
        if (this.var_int_d > 0) {
            return;
        }
        if (this.j != null && this.boolean_N()) {
            return;
        }
        n n2 = this;
        if (n2.boolean_h(100)) {
            boolean bl;
            n2 = this;
            if (n2.var_short_arr_arr_c[n2.A][1] <= 0) {
                n2.var_l_g.void_b(1001);
                n2.U();
                bl = true;
            } else {
                bl = false;
            }
            if (bl || this.var_l_g.var_int_e != 0) {
                return;
            }
            this.void_f(1004);
            if (this.var_l_h != null && this.j == null) {
                this.void_b((m)this.var_l_h);
            }
        }
    }

    final boolean boolean_K() {
        return this.var_short_arr_arr_c[this.A][1] <= 0 && this.var_short_arr_arr_c[this.A][0] > 0;
    }

    final void U() {
        this.void_f(1006);
        if (this.int_e() > 0) {
            this.var_int_d = 7;
            e.a(1, this.s, this.t, 4, 139, this);
        }
    }

    final boolean boolean_L() {
        int n2;
        if (!this.var_boolean_f) {
            return false;
        }
        if (this.var_byte_c == 17) {
            if (this.var_int_e == 1 || this.var_int_e == 2) {
                this.void_f(1034);
            }
            return false;
        }
        int n3 = this.int_d(11520);
        if (!this.boolean_a(n3, n2 = this.int_e(11520), 4, m.c)) {
            this.void_b(m.c[0], m.c[1], 1033);
            return true;
        }
        return false;
    }

    final boolean boolean_M() {
        int n2;
        int n3;
        if (this.var_byte_c != 17 || !e.a(this.var_int_arr_a, e.var_int_arr_e)) {
            return false;
        }
        if (this instanceof c) {
            n3 = this.var_boolean_f ? 700 : 400;
            if (!e.boolean_d(n3)) {
                return false;
            }
            e.void_e();
        }
        if (this.int_d() != 21) {
            return false;
        }
        n3 = this.int_d(15360);
        if (!this.boolean_a(n3, n2 = this.int_e(15360), 5, m.c)) {
            this.a(m.c[0], m.c[1], m.b);
            if (!this.boolean_a(m.b) && !this.boolean_e(m.c[0], m.c[1])) {
                this.void_b(m.c[0], m.c[1], 1035);
                return true;
            }
        }
        return false;
    }

    final void V() {
        int n2;
        if (this.var_n_a instanceof n && (n2 = m.int_a((m)this.var_n_a, this)) > 15360) {
            this.var_n_a.void_b((m)this);
            n2 = Math.abs(15360 - n2);
            this.var_n_a.void_a(this.var_n_a.int_d(n2), this.var_n_a.int_e(n2));
        }
    }

    final void W() {
        this.void_k();
    }

    public final void h(int n2, int n3) {
        ((l)this).j = n2;
        this.k = n3;
        this.void_d(((l)this).j, this.k);
        if (this.var_int_e != 1057) {
            this.void_f(1057);
        }
    }

    public final void e(m m2) {
        if (m2 != null) {
            this.h(m2.s, m2.t);
        }
    }

    final boolean boolean_N() {
        switch (this.j.var_int_e) {
            case 1006: 
            case 1008: 
            case 1009: 
            case 1010: 
            case 1013: 
            case 1014: 
            case 1015: 
            case 1024: 
            case 1025: 
            case 1026: 
            case 1027: {
                return true;
            }
        }
        return false;
    }

    final void c(int n2, boolean bl) {
        if (this.j == null) {
            return;
        }
        this.v = this.j.v;
        this.v = this.int_b(45) * 45;
        if (!this.boolean_N()) {
            switch (this.var_int_e) {
                case 6: {
                    this.a(64 + this.int_b(45), n2, bl);
                    return;
                }
            }
        }
        switch (this.j.var_int_e) {
            case 1026: {
                this.a(476 + this.int_b(45), n2, bl);
                return;
            }
            case 1027: {
                this.a(484 + this.int_b(45), n2, bl);
                return;
            }
            case 1024: {
                this.a(460 + this.int_b(45), n2, bl);
                return;
            }
            case 1025: {
                this.a(468 + this.int_b(45), n2, bl);
                return;
            }
            case 1008: {
                this.a(360 + this.int_b(45), n2, bl);
                return;
            }
            case 1013: {
                this.a(288 + this.int_b(45), n2, bl);
                return;
            }
            case 1014: {
                this.a(296 + this.int_b(45), n2, bl);
                return;
            }
            case 1015: {
                this.a(304 + this.int_b(45), n2, bl);
                return;
            }
            case 1009: {
                this.a(384 + this.int_b(45), n2, bl);
                return;
            }
            case 1010: {
                this.a(368 + this.int_b(45), n2, bl);
                return;
            }
        }
        int n3 = this.int_m();
        switch (this.var_int_e) {
            case 1001: 
            case 1002: 
            case 1004: {
                n n4 = this;
                int n5 = n4.int_m();
                switch (n4.var_int_e) {
                    case 1002: {
                        if (n4.A != 2) break;
                        n5 = 104;
                        break;
                    }
                    case 1001: {
                        if (n4.A != 2) break;
                        n5 = 96;
                        break;
                    }
                    case 1004: {
                        if (n4.A != 2) break;
                        n5 = 112;
                    }
                }
                int n6 = n5;
                n6 += this.int_b(45) * 24;
                n5 = this.var_l_h != null ? p.int_e(p.int_e(this.var_l_h.s - this.s, this.var_l_h.t - this.t)) : this.v;
                this.a(n6 += this.int_a(n5, 45), n2, bl);
                return;
            }
        }
        this.a(n3 + this.int_b(45), n2, bl);
    }

    private int int_m() {
        if (this.j.boolean_h() || this.j.boolean_i()) {
            return -1;
        }
        if (this.j.var_int_e == 1006) {
            return 541;
        }
        boolean bl = this.j.var_int_g == 0;
        int n2 = this.int_i(this.j.var_h_a.int_a());
        if (n2 != -1) {
            return n2;
        }
        if (bl) {
            return 76;
        }
        if (this.j.var_int_g > 0 && (double)this.j.var_int_g < (double)this.j.var_short_arr_a[9] * 1.5) {
            return 84;
        }
        if ((double)this.j.var_int_g <= (double)this.j.var_short_arr_a[10] * 1.5) {
            return 432;
        }
        if ((double)this.j.var_int_g > (double)this.j.var_short_arr_a[10] * 1.5) {
            return 440;
        }
        return 0;
    }

    final void a(j object) {
        if (this.int_c() == 2) {
            if (this.var_int_e == 1004 && ((n)(object = this)).boolean_h(100)) {
                this.j(this.var_boolean_b);
                return;
            }
        } else {
            int n2 = this.int_b();
            switch (n2) {
                case 12: {
                    short s;
                    n2 = -1;
                    if (this.x == 18 && this.var_short_arr_a[5] == 3) {
                        n2 = 0;
                    }
                    if (this.x == 3 && this.var_short_arr_a[14] == 7) {
                        n2 = 0;
                    }
                    ((j)object).void_a(n2);
                    switch (this.x) {
                        case 18: {
                            s = this.var_short_arr_a[4];
                            break;
                        }
                        default: {
                            s = this.var_short_arr_a[5] == 3 ? (short)0 : this.var_short_arr_a[4];
                        }
                    }
                    ((j)object).void_e(s);
                }
            }
        }
    }

    public final int int_i(int n2) {
        if (this instanceof c) {
            switch (n2) {
                case 56: {
                    return 448;
                }
                case 57: {
                    return 453;
                }
                case 60: {
                    return 452;
                }
                case 61: {
                    return 453;
                }
                case 58: {
                    return 450;
                }
                case 59: {
                    return 451;
                }
                case 62: {
                    return 454;
                }
                case 63: {
                    return 454;
                }
            }
        } else {
            switch (n2) {
                case 56: {
                    return 448;
                }
                case 57: {
                    return 453;
                }
                case 60: {
                    return 452;
                }
                case 61: {
                    return 453;
                }
                case 58: {
                    return 450;
                }
                case 59: {
                    return 451;
                }
                case 62: {
                    return 454;
                }
                case 63: {
                    return 454;
                }
            }
        }
        return -1;
    }

    final int int_j(int n2) {
        int n3;
        switch (this.A) {
            case 3: 
            case 4: {
                n3 = 2;
                break;
            }
            case 5: {
                n3 = 1;
                break;
            }
            default: {
                n3 = 0;
            }
        }
        int[] nArray = var_int_arr_arr_b[n3];
        switch (this.var_int_e) {
            case 1001: {
                n2 = nArray[0];
                break;
            }
            case 1002: 
            case 1003: 
            case 1018: {
                n2 = nArray[1];
                break;
            }
            case 1004: {
                n2 = nArray[2];
            }
        }
        return n2;
    }

    /*
     * Unable to fully structure code
     */
    private void j(boolean var1_1) {
        if (!var1_1) {
            this.void_a();
            return;
        }
        var1_2 = e.var_m_arr_e[this.var_int_b];
        var1_2 = var1_2.var_short_arr_a;
        var2_3 = this.v > 180 ? 1 : 0;
        var2_3 = var2_3 != 0 ? 3 : 9;
        for (var3_4 = 0; var3_4 <= var2_3; ++var3_4) {
            var6_9 = var3_4;
            var5_8 = var1_2;
            var4_6 = this;
            var5_7 = var5_8[1];
            var4_5 = var4_6.var_byte_arr_a[var6_9];
            block0 : switch (var6_9) {
                case 0: {
                    switch (var4_5) {
                        case 0: {
                            if (var5_7 != 2) break;
                            v0 = 4;
                            break block0;
                        }
                        case 1: {
                            if (var5_7 != 3) break;
                            v0 = 5;
                            break block0;
                        }
                    }
                    ** GOTO lbl84
                }
                case 2: {
                    switch (var4_5) {
                        case 0: {
                            if (var5_7 != 2) break;
                            v0 = 4;
                            break block0;
                        }
                        case 1: {
                            if (var5_7 == 2) {
                                v0 = 5;
                                break block0;
                            }
                            if (var5_7 == 3) {
                                v0 = 6;
                                break block0;
                            }
                            if (var5_7 != 4) break;
                            v0 = 7;
                            break block0;
                        }
                    }
                    ** GOTO lbl84
                }
                case 6: {
                    switch (var4_5) {
                        case 0: {
                            if (var5_7 != 2) break;
                            v0 = 4;
                            break block0;
                        }
                        case 1: {
                            if (var5_7 == 2) {
                                v0 = 5;
                                break block0;
                            }
                            if (var5_7 != 3) break;
                            v0 = 6;
                            break block0;
                        }
                    }
                    ** GOTO lbl84
                }
                case 7: {
                    switch (var4_5) {
                        case 0: {
                            if (var5_7 != 2) break;
                            v0 = 4;
                            break block0;
                        }
                        case 1: {
                            if (var5_7 == 2) {
                                v0 = 5;
                                break block0;
                            }
                            if (var5_7 != 3) break;
                            v0 = 6;
                            break block0;
                        }
                    }
                    ** GOTO lbl84
                }
                case 8: {
                    switch (var4_5) {
                        case 0: {
                            if (var5_7 != 2) break;
                            v0 = 4;
                            break block0;
                        }
                        case 1: {
                            if (var5_7 == 2) {
                                v0 = 5;
                                break block0;
                            }
                            if (var5_7 != 3) break;
                            v0 = 6;
                            break block0;
                        }
                    }
                }
lbl84:
                // 8 sources

                default: {
                    v0 = 1;
                }
            }
            this.var_byte_arr_b[var3_4] = (byte)v0;
        }
        this.var_byte_arr_b[11] = 1;
        this.var_byte_arr_b[12] = 1;
    }

    final void X() {
        this.var_short_arr_a[6] = (short)((this.s < 0 ? -(-this.s >> 8) : this.s >> 8) + this.var_short_arr_a[6]);
        this.var_short_arr_a[7] = (short)((this.t < 0 ? -(-this.t >> 8) : this.t >> 8) + this.var_short_arr_a[7]);
    }

    public final void Y() {
        this.X();
        this.void_n();
        this.i(this.var_short_arr_a[17], -1);
        this.var_short_f = (short)4;
        switch (this.var_short_arr_a[14]) {
            case 3: {
                this.void_D();
                break;
            }
            case 6: {
                this.var_short_arr_arr_b = o.e;
                break;
            }
            default: {
                if (this.var_short_arr_a[5] == -1) break;
                this.var_short_arr_arr_b = o.d;
            }
        }
        this.var_short_c = this.var_short_b = this.var_short_arr_a[15];
    }

    private void ak() {
        int n2 = 0;
        n n3 = this;
        n3.b(n2, false);
        this.j.void_b(1002);
        this.j.void_f(1);
    }

    private void al() {
        if (this.var_l_f.x == 3 || this.var_l_f.x == 9 || this.var_l_f.x == 2) {
            int n2 = 0;
            n n3 = (n)this.var_l_f;
            n3.b(n2, false);
            this.var_l_f.void_f(18);
        }
        if (this.var_short_arr_a[5] == 7) {
            this.void_f(1008);
            return;
        }
        this.void_f(0);
    }

    private void void_f(l l2) {
        if (this.var_short_b > 0) {
            this.var_short_b = (short)(this.var_short_b - l2.var_short_arr_a[13]);
            if (this instanceof c) {
                c.var_int_a = 0;
            }
            if (this.var_short_b <= 0) {
                this.a(l2, 31, 0, 0, 0);
                return;
            }
            this.var_java_lang_Object_a = l2;
            if (this instanceof c && (this.var_int_e == 1015 || this.var_int_e == 1016)) {
                e.var_c_a.void_i();
            }
            this.void_f(6);
        }
    }

    private void am() {
        int n2 = -1;
        Object object = this;
        int[] nArray = new int[4];
        object = nArray;
        nArray[0] = 90;
        object[1] = 180;
        object[2] = 270;
        object[3] = false;
        this.v = (int)object[p.int_d(0, ((Object)object).length)];
        this.void_f(16);
    }

    private void an() {
        if (l.l >= p.int_d(2000, 6000)) {
            Object object = this;
            m.b[0] = ((m)object).var_short_arr_a[6] << 8;
            m.b[1] = ((m)object).var_short_arr_a[7] << 8;
            m.b[2] = m.b[0] + (((m)object).var_short_arr_a[8] << 8);
            m.b[3] = m.b[1] + (((m)object).var_short_arr_a[9] << 8);
            object = m.b;
            this.void_e(p.int_d((int)object[0], (int)object[2]), p.int_d((int)object[1], (int)object[3]));
        }
    }

    private void ao() {
        n n2 = this;
        if (!(n2.var_i_a != null && p.c_ % a.k == 0) || this.var_i_a == null) {
            return;
        }
        block0 : switch (this.var_int_e) {
            case 0: {
                switch (this.var_i_a.var_int_a) {
                    case 1: {
                        if (this.r != this.var_i_a.var_short_arr_a[5] || this.var_i_a.var_short_arr_a[1] == 7) break;
                        this.var_i_a.void_b(1003);
                        break block0;
                    }
                    case 2: {
                        if (this.var_i_a.var_short_arr_a[1] == 19 && this.r == this.var_i_a.var_short_arr_a[13]) {
                            this.var_i_a.void_b(1004);
                        }
                        if (this.r != this.var_i_a.var_short_arr_a[12]) break;
                        this.var_i_a.void_b(1002);
                        break block0;
                    }
                    case 3: {
                        if (this.r != this.var_i_a.var_short_arr_a[13]) break;
                        this.var_i_a.void_b(1004);
                    }
                }
                return;
            }
            case 2: {
                if (this.r != this.var_i_a.var_short_arr_a[24]) break;
                this.var_i_a.void_b(1010);
                return;
            }
            case 1: {
                if (this.r != this.var_i_a.var_short_arr_a[24]) break;
                this.var_i_a.void_b(1010);
                return;
            }
            case 16: {
                if (this.r != this.var_i_a.var_short_arr_a[24]) break;
                this.var_i_a.void_b(1010);
            }
        }
    }

    public final void Z() {
        this.X();
        this.void_n();
        this.var_short_arr_arr_b = o.f;
        this.var_short_c = this.var_short_b = this.var_short_arr_a[12];
        this.var_short_d = this.var_short_arr_a[13];
        this.var_short_a = this.var_short_arr_a[10];
        this.var_byte_d = 0;
        this.void_P();
    }

    private void ap() {
        int n2 = (this.s < 0 ? -(-this.s >> 8) : this.s >> 8) / 30;
        int n3 = (this.t < 0 ? -(-this.t >> 8) : this.t >> 8) / 30;
        e.a((Object[])var_int_arr_arr_a);
        for (int i2 = 0; i2 < var_int_arr_arr_a.length; ++i2) {
            int n4 = n2 + var_int_arr_arr_a[i2][0];
            int n5 = n3 + var_int_arr_arr_a[i2][1];
            if (e.int_c(n4, n5) != 17) continue;
            this.boolean_a(this.s + ((n4 - n2) * 150 << 8), this.t + ((n5 - n3) * 150 << 8), 3, m.c);
            this.void_e(m.c[0], m.c[1]);
            this.void_f(1042);
            return;
        }
        this.void_f(0);
    }

    private void aq() {
        if (this.var_short_b <= 0) {
            return;
        }
        switch (this.var_short_arr_a[20]) {
            case 1: {
                this.aj();
                return;
            }
            case 2: {
                this.void_g(3);
                return;
            }
            case 0: {
                this.ag();
                return;
            }
            case 3: {
                this.n(7);
                this.void_c(this.var_l_h);
                return;
            }
            case 4: {
                this.n(8);
                this.void_c(this.var_l_h);
            }
        }
    }

    public final void aa() {
        this.X();
        this.void_n();
        switch (this.var_short_arr_a[5]) {
            case 1: {
                this.var_short_arr_arr_b = o.m;
                this.var_boolean_g = false;
                break;
            }
            case 3: {
                this.var_boolean_g = false;
                this.var_short_arr_arr_b = o.n;
                break;
            }
            case 2: {
                this.var_boolean_g = false;
                this.var_short_arr_arr_b = o.o;
                break;
            }
            default: {
                this.var_short_arr_arr_b = o.j;
            }
        }
        this.var_short_c = this.var_short_b = this.var_short_arr_a[11];
        this.var_short_a = this.var_short_arr_a[10];
        this.var_short_d = (short)100;
        if (this.var_short_arr_a[13] != 0) {
            this.void_P();
        }
    }

    private void ar() {
        switch (this.var_short_arr_a[5]) {
            case 2: 
            case 5: {
                this.void_f(0);
                return;
            }
        }
        if (this.var_short_arr_a[12] == 5 && this.boolean_P() && p.int_d(0, 100) < 50) {
            this.a(e.var_c_a, 25, 0, 0, 0);
            return;
        }
        this.ag();
    }

    private static int int_n() {
        return p.int_d(1200, 4000);
    }

    final void ab() {
        if (this.int_c() == 2) {
            return;
        }
        boolean bl = false;
        switch (this.var_short_arr_a[5]) {
            case 1: {
                bl = p.int_d(0, 100) >= 50;
            }
        }
        this.var_short_arr_a[4] = (short)(bl ? 1 : 0);
    }

    final void ac() {
        this.X();
        this.void_n();
        this.var_short_arr_arr_b = o.l;
        this.var_short_c = this.var_short_b = this.var_short_arr_a[11];
        this.var_short_a = this.var_short_arr_a[10];
        this.var_short_d = this.var_short_arr_a[16];
        this.void_P();
    }

    final boolean boolean_O() {
        return this.x == 20 && this.var_short_arr_a[15] == 2;
    }

    public final void c(m m2, int n2, int n3, int n4, int n5) {
        block0 : switch (n2) {
            case 7: {
                n n6 = this;
                n6.void_d((l)null);
                break;
            }
            case 1000: {
                l l2 = (l)m2;
                n n7 = this;
                n7.void_d(l2);
                n7.var_boolean_f = true;
                n7.var_int_a = a.j;
                if (n7.var_l_g != null) {
                    switch (n7.var_l_g.x) {
                        case 100: {
                            if (e.var_c_a == n7) {
                                if (n7.boolean_E()) {
                                    n7.void_f(1005);
                                    break;
                                }
                                n7.void_f(1018);
                                break;
                            }
                            if (n7.j == null) {
                                n7.void_f(1005);
                                break;
                            }
                            n7.a(l2, 25, 0, 0, 0);
                            break;
                        }
                        case 104: {
                            break;
                        }
                        case 102: {
                            if (n7.j != null || !n7.var_l_h.boolean_b(0x200000)) break;
                            n7.ah();
                        }
                    }
                }
                break;
            }
            case 1002: {
                n n8 = this;
                this.var_boolean_f = false;
                l.void_y();
                n8.void_d((l)null);
                if (n8.j == null) {
                    n8.void_f(0);
                    break;
                }
                n8.void_f(1000);
                break;
            }
            case 1011: {
                if (this.var_int_e == 1046) break;
                this.void_f(1046);
                break;
            }
            case 1006: {
                if (this instanceof c) break;
            }
            case 25: {
                boolean bl;
                if (this.boolean_J()) {
                    return;
                }
                if (m2 == null) break;
                l l3 = (l)m2;
                n n9 = this;
                switch (n9.x) {
                    case 9: {
                        if (n9.var_short_arr_a[15] == l3.r && n9.var_short_arr_a[15] > 0 || n9.var_short_arr_a[15] <= 0 || l3.var_short_b <= 0) {
                            bl = true;
                            break;
                        }
                        bl = false;
                        break;
                    }
                    case 20: {
                        if (n9.var_short_arr_a[14] == l3.r && n9.var_short_arr_a[14] > 0 || n9.var_short_arr_a[14] <= 0 || l3.var_short_b <= 0) {
                            bl = true;
                            break;
                        }
                        bl = false;
                        break;
                    }
                    case 11: {
                        if (n9.var_short_arr_a[12] == l3.r && n9.var_short_arr_a[12] > 0 || n9.var_short_arr_a[12] <= 0 || l3.var_short_b <= 0) {
                            bl = true;
                            break;
                        }
                        bl = false;
                        break;
                    }
                    default: {
                        bl = true;
                    }
                }
                if (!bl) break;
                this.var_l_f = this.var_l_h = (l)m2;
                if (this.j == null) {
                    this.void_f(3);
                    break;
                }
                this.j.a(this.var_l_f, 25, 0, 0, 0);
                break;
            }
            case 38: {
                break;
            }
            case 1003: {
                n n10 = this;
                n10.void_f(1006);
                break;
            }
            case 1005: {
                this.var_l_f = this.var_l_h = ((l)m2).l_c();
                for (n3 = 0; n3 < e.var_java_util_Vector_c.size(); ++n3) {
                    l l4 = (l)e.var_java_util_Vector_c.elementAt(n3);
                    l4 = (n)l4.var_l_c;
                    if (l4 == null) continue;
                    int n11 = 0;
                    l l5 = l4;
                    ((n)l5).b(n11, false);
                    l4.a(this.var_l_h, 25, 0, 0, 0);
                }
                break;
            }
            case 27: {
                if (this.j != null) {
                    int n12 = 2;
                    n n13 = this;
                    n13.b(n12, false);
                    this.void_f(1011);
                    break;
                }
                this.i(122, 10);
                this.void_f(1010);
                break;
            }
            case 26: {
                m m3 = m2;
                m m4 = this;
                switch (m4.x) {
                    case 18: {
                        n n14 = m4;
                        m4 = m3;
                        n n15 = n14;
                        if (!(m4 instanceof n) || (m3 = m4.var_l_h) != n15.var_l_h && !n15.boolean_f((l)m3)) break block0;
                        n15.a(m3, 1000, 0, 0, 0);
                        if (n15.var_l_g != null) break block0;
                        n15.aj();
                        break;
                    }
                    case 9: {
                        n n16 = m4;
                        m4 = m3;
                        n n17 = n16;
                        if (m4 instanceof n && n17.boolean_f((l)(m3 = m4.var_l_h))) {
                            boolean bl = false;
                            switch (n17.var_short_arr_a[19]) {
                                case 0: 
                                case 5: {
                                    boolean bl2 = true;
                                    break;
                                }
                                case 4: {
                                    bl = m4.var_short_b * 100 <= m4.var_short_c * 50;
                                    break;
                                }
                                case 3: {
                                    boolean bl2 = bl = m4.var_short_b <= 0;
                                }
                            }
                            if (bl) {
                                n17.a(m3, 1000, 0, 0, 0);
                                n17.aq();
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                break;
            }
            case 1008: {
                int n18 = n5;
                n n19 = this;
                n19.b(n18, false);
                break;
            }
            case 29: {
                n n20 = this;
                switch (n20.x) {
                    case 3: 
                    case 9: 
                    case 20: {
                        n20.var_short_arr_a[5] = 0;
                    }
                }
                int n21 = 2;
                n n22 = n20;
                n22.b(n21, false);
                break;
            }
            case 30: {
                l l6 = (l)m2;
                n n23 = this;
                if (n23.boolean_o()) break;
                n23.void_d((l)null);
                n23.void_b((m)l6);
                n23.void_f(19);
                break;
            }
            case 31: {
                this.a((l)m2, false);
                break;
            }
            case 15: {
                this.c((l)m2, n5);
                break;
            }
            case 32: {
                n4 = n5;
                n n24 = this;
                if (n24.var_byte_c != 17 || n4 == 17) break;
                e.void_e();
                break;
            }
            case 1007: {
                n n25 = this;
                n25.i(-1, -1);
                n25.var_short_b = 0;
                n25.void_F();
                n25.void_f(-2);
                break;
            }
            case 37: {
                l l7 = (l)m2;
                n n26 = this;
                if (n26.boolean_o()) break;
                n26.void_d((l)null);
                n26.c((m)l7);
                n26.var_java_lang_Object_a = l7;
                if (n26.j != null) {
                    n26.c(l7, 3);
                    break;
                }
                switch (n26.x) {
                    case 18: {
                        switch (n26.var_short_arr_a[5]) {
                            case 1: 
                            case 3: {
                                n26.a(l7, false);
                                break block0;
                            }
                        }
                        n26.void_f(1047);
                        break block0;
                    }
                }
                n26.void_f(1047);
            }
        }
        if (this.x == 20) {
            n5 = n2;
            m m5 = m2;
            n n27 = this;
            switch (n5) {
                case 21: {
                    n27.void_f((l)m5);
                }
            }
        } else if (m2 instanceof l && this.var_short_d != ((l)m2).var_short_d) {
            n5 = n2;
            m m6 = m2;
            n n28 = this;
            switch (n5) {
                case 7: {
                    if (n28.var_short_b <= 0) break;
                    ((i)m6).b((m)n28);
                    break;
                }
                case 21: {
                    n28.void_f((l)m6);
                }
            }
        }
        if (this instanceof c) {
            ((c)this).void_a(m2, n2);
        }
        this.a(n2, m2);
    }

    private void a(l l2, boolean bl) {
        int n2;
        Object object;
        this.var_short_b = 0;
        switch (this.x) {
            case 18: {
                if (l2 == e.var_c_a) {
                    e.q();
                }
                if (l2.x != 18) break;
                l2.var_short_arr_arr_b = o.j;
                l2.void_f(13);
                l2.var_l_f = null;
                if (((n)l2).var_l_g == null) break;
                ((n)l2).var_l_g.d(true);
                ((n)l2).var_l_g = null;
                ((n)l2).A = -1;
                break;
            }
            case 20: {
                if (!e.var_boolean_e) break;
                if (l2 == e.var_c_a) {
                    e.q();
                }
                --f.var_int_b;
            }
        }
        if (this.x != 2) {
            n n3 = this;
            if (n3.var_boolean_g) {
                object = new int[7];
                n2 = 0;
                if (e.var_c_a.var_short_arr_arr_c != null) {
                    for (int i2 = 2; i2 < 9; ++i2) {
                        if (!e.var_c_a.boolean_g(i2) || e.var_c_a.var_short_arr_arr_c[i2] == null) continue;
                        object[n2] = i2 + 2 - 2;
                        ++n2;
                    }
                }
                if (p.int_d(0, 10) < 6) {
                    if (n2 == 0) {
                        e.a((g)n3, 0);
                    } else if (object[0] == 2 && ((int[])object).length > 1) {
                        if (p.int_d(0, 5 + ((int[])object).length - 1) < 5) {
                            e.a((g)n3, object[0]);
                        } else {
                            e.a((g)n3, object[p.int_d(1, n2)]);
                        }
                    } else {
                        e.a((g)n3, object[p.int_d(0, n2)]);
                    }
                } else {
                    e.a((g)n3, 0);
                }
            } else {
                e.a((g)n3, 0);
            }
        }
        this.void_d((l)null);
        l l3 = this;
        switch (l3.x) {
            case 20: {
                if (((n)l3).j == null || l3.var_short_arr_a[15] != 1) break;
                ((n)l3).j.void_f(0);
                break;
            }
            case 18: {
                if (((n)l3).j == null || l3.var_short_arr_a[5] != 4) break;
                ((n)l3).j.void_f(0);
            }
        }
        this.var_l_f = null;
        this.var_java_lang_Object_a = null;
        if (this.j != null) {
            l3 = this.j;
            this.j.var_l_f = null;
            n n4 = this;
            n2 = 2;
            object = n4;
            n4.b(n2, false);
            if (l3.boolean_b(16384)) {
                l3.void_f(-2);
            }
        }
        e.a((m)this, 0);
        this.void_t();
        this.void_a(l2);
        this.void_F();
        if (this.x == 2) {
            e.o();
            e.void_c(43);
            return;
        }
        if (this.var_boolean_g) {
            e.void_d(53 + p.c_ % 2);
        }
    }

    private void c(l l2, int n2) {
        int n3;
        l l3;
        if (this.B > 0) {
            return;
        }
        if (this instanceof c) {
            c.var_int_a = 0;
            if (e.var_c_a.var_int_e == 1015 || e.var_c_a.var_int_e == 1016) {
                e.var_c_a.void_i();
            }
        }
        switch (n2) {
            case 2: {
                if (this.var_short_b <= 0) {
                    this.a(l2, 31, 0, 0, 0);
                    break;
                }
                if (this.boolean_f(l2)) {
                    this.a(l2, 1000, 0, 0, 0);
                }
                if (this.boolean_o()) break;
                this.void_f(6);
                break;
            }
            case 3: {
                if (this.var_short_b <= 0) {
                    this.a(l2, 31, 0, 0, 0);
                    break;
                }
                this.a(l2, 30, 0, 0, 0);
                break;
            }
            case 4: {
                this.a(l2, 37, 0, 0, 0);
                if (!this.var_boolean_g) break;
                if (this instanceof c) {
                    e.void_d(42);
                    break;
                }
                e.void_d(53 + p.c_ % 2);
            }
        }
        if (this.var_i_a != null) {
            this.var_i_a.void_b(1020);
        }
        if (l2.boolean_f() && (l3 = l2) != null) {
            n3 = e.var_int_y;
            l[] lArray = e.var_l_arr_b;
            for (int i2 = 0; i2 < n3; ++i2) {
                l l4;
                if (!(lArray[i2] instanceof n) || !(l4 = (n)lArray[i2]).boolean_f() || l4.var_short_b <= 0 || l4.var_l_g != null && l4.var_l_h == l3) continue;
                n n4 = l4;
                if (n4.x == 18 && (n4.var_short_arr_a[5] == 0 || n4.var_short_arr_a[5] == 4) && l3 instanceof c) {
                    boolean bl;
                    block44: {
                        for (int i3 = 0; i3 < 4; ++i3) {
                            if (e.var_i_arr_b[i3] == null) continue;
                            bl = true;
                            break block44;
                        }
                        bl = false;
                    }
                    if (!bl) {
                        n n5 = l4;
                        l4 = l3;
                        n4 = n5;
                        if (n5.var_l_g == null) {
                            if (n4.j != null) {
                                n4.n(2);
                            } else if (l4 instanceof n) {
                                l l5 = l4;
                                if (l4.x == 18 && n4.x == 18) {
                                    if (l5.A == 0) {
                                        n4.n(2);
                                    } else {
                                        n4.n(p.int_d(2, 5));
                                    }
                                } else {
                                    n4.n(p.int_d(2, 5));
                                }
                            }
                        }
                        n4.var_l_f = l4;
                        n4.void_b((m)n4.var_l_f);
                        n4.var_short_arr_arr_b = o.k;
                        n4.a(l4, 1000, 0, 0, 0);
                        continue;
                    }
                }
                if (l4.x != 18 || l4.var_l_g != null) continue;
                l4.aj();
            }
        }
        if (l2 instanceof c && this.x == 18) {
            for (int i4 = 0; i4 < e.var_i_arr_b.length; ++i4) {
                i i5 = e.var_i_arr_b[i4];
                if (i5 == null || i5.var_short_arr_a[1] != 20) continue;
                i5.void_b(1009);
            }
        }
        switch (this.x) {
            case 9: {
                l l6 = l2;
                n n6 = this;
                n3 = 0;
                if (n6.var_short_b <= 0 || !n6.boolean_f(l6)) break;
                switch (n6.var_short_arr_a[19]) {
                    case 0: {
                        int n7 = 1;
                        break;
                    }
                    case 1: {
                        n3 = n6.var_short_b * 100 <= n6.var_short_c * 70 ? 1 : 0;
                        break;
                    }
                    case 2: {
                        int n7 = n3 = n6.var_short_b * 100 <= n6.var_short_c * 50 ? 1 : 0;
                    }
                }
                if (n3 == 0) break;
                n6.a(l6, 1000, 0, 0, 0);
                n6.aq();
                break;
            }
            case 34: {
                n n8 = this;
                switch (n8.var_m_a.u) {
                    case 0: {
                        if (n8.var_short_b * 100 >= n8.var_short_c * 70) break;
                        n8.at();
                        e.void_g(n8.var_short_arr_a[11]);
                        break;
                    }
                    case 1: {
                        if (n8.var_short_b * 100 >= n8.var_short_c * 30) break;
                        n8.at();
                        e.void_g(n8.var_short_arr_a[12]);
                    }
                }
                if (n8.var_i_a != null && n8.var_i_a.var_short_arr_a[1] == 27 && n8.var_short_b * 100 < n8.var_short_c * 15) {
                    n8.var_i_a.l();
                }
                n8.B = a.o;
            }
        }
        if (!(this instanceof c) && !this.var_boolean_g) {
            if (((n)l2).var_l_g.x == 104) {
                e.void_d(37);
                return;
            }
            e.void_d(52);
        }
    }

    final void b(l l2, int n2) {
        if (this.boolean_o()) {
            return;
        }
        l l3 = this.l_a();
        if (l3.var_short_b != 9999) {
            l3.var_short_b = (short)Math.max(0, l3.var_short_b - n2);
        }
        if (this.x == 2 && this.var_short_b > 0) {
            e.void_c(42);
        }
        if ((l2 = l2.l_c()) != null) {
            this.a(l2, 15, 0, 0, 2);
        }
    }

    final void void_C() {
        super.void_C();
        if (this.var_l_g != null) {
            this.var_l_g.d(true);
            this.var_l_g = null;
        }
        this.A = -1;
        this.var_l_h = null;
        this.i = null;
        this.var_l_a = null;
        this.var_l_b = null;
        this.j = null;
        this.var_short_arr_arr_c = null;
        this.var_h_e = null;
        if (this.var_f_a != null) {
            this.var_f_a.a(this, 1000, 0, 0, 0);
            this.var_f_a = null;
        }
    }

    final void void_v() {
        switch (this.var_int_e) {
            case 1035: {
                return;
            }
            case 1006: {
                this.var_h_e = new h(e.var_j_arr_arr_a[1][4], 0, 0);
                this.var_h_e.void_b(139, -1);
                return;
            }
            case 18: {
                if (this.var_boolean_g) {
                    e.void_c(38 + p.c_ % 2);
                    return;
                }
                e.void_c(37);
                return;
            }
            case 7: {
                if (!(this instanceof c)) break;
                if (e.var_int_s != 13) {
                    e.void_f(0);
                    e.void_a(13, false);
                }
                e.void_b(1);
                return;
            }
            case 1050: {
                this.f(false);
            }
        }
    }

    final void void_w() {
        switch (this.var_int_e) {
            case 1035: {
                return;
            }
            case 1004: {
                n n2;
                if (this.int_c() != 2 || !(n2 = this).boolean_h(100)) break;
                this.var_boolean_b = false;
                this.j(false);
                return;
            }
            case 1006: {
                this.var_h_e = null;
                return;
            }
            case 1050: {
                this.f(true);
            }
        }
    }

    final void void_h(int n2) {
        super.void_h(n2);
        if (this.var_n_a != null) {
            this.V();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void a(int var1_2, m var2_4) {
        if (this.var_i_a == null) {
            return;
        }
        block0 : switch (var1_2) {
            case 2: 
            case 15: 
            case 1013: {
                switch (this.var_i_a.var_short_arr_a[1]) {
                    case 20: {
                        this.b(var1_2, var2_4);
                        break block0;
                    }
                    case 23: {
                        if (i.a(this.var_i_a, 12, this.r) || i.a(this.var_i_a, 5, this.r) || i.a(this.var_i_a, 13, this.r) || i.a(this.var_i_a, 24, this.r)) break block0;
                        var3_5 = false;
                        var4_6 /* !! */  = e.var_c_a;
                        switch (var1_2) {
                            case 2: {
                                if (var4_6 /* !! */  instanceof n) {
                                    var1_3 = var4_6 /* !! */ ;
                                    if (var1_3.j != null) {
                                        var4_6 /* !! */  = var1_3.j;
                                    }
                                }
                                if (!this.g(var4_6 /* !! */ )) break;
                                ** GOTO lbl23
                            }
                            case 1013: {
                                if (var2_4 != var4_6 /* !! */  && var2_4 != e.var_c_a.j) break;
lbl23:
                                // 2 sources

                                var3_5 = true;
                            }
                        }
                        if (var3_5) {
                            this.var_i_a.void_b(1009);
                        }
                    }
                    default: {
                        return;
                    }
                }
            }
            case 29: {
                switch (this.var_i_a.var_short_arr_a[1]) {
                    case 20: {
                        this.b(var1_2, null);
                        break block0;
                    }
                    case 22: {
                        var0_1 = var1_2;
                        var2_4 = this;
                        switch (var0_1) {
                            case 29: {
                                var2_4.var_i_a.h();
                            }
                        }
                    }
                }
                return;
            }
            case 1007: {
                if (this.r != this.var_i_a.var_short_arr_a[24] || this.var_i_a.var_int_a != 2) break;
                this.var_i_a.void_b(1007);
            }
        }
    }

    private void b(int n2, m m2) {
        if (this.r != this.var_i_a.var_short_arr_a[24]) {
            return;
        }
        c c2 = e.var_c_a;
        boolean bl = false;
        switch (n2) {
            case 2: {
                if (this.var_int_e == 4 && l.l > a.e) {
                    bl = true;
                    break;
                }
                if (!this.b((m)c2, (int)this.var_i_a.var_short_arr_a[26])) {
                    bl = true;
                    break;
                }
                if (!this.g(c2)) break;
                bl = true;
                break;
            }
            case 1013: {
                if (m2 != c2 && m2 != c2.j) break;
                bl = true;
                break;
            }
            case 15: {
                if (!(m2 instanceof c)) break;
                bl = true;
                break;
            }
            case 29: {
                if (this.var_i_a.var_int_a == 2) {
                    this.var_i_a.void_b(1007);
                }
                return;
            }
        }
        if (bl) {
            this.var_i_a.void_b(1009);
        }
    }

    private boolean g(l l2) {
        int n2 = this.v;
        this.void_d(90);
        boolean bl = this.a(l2, 4, 30, false);
        this.v = n2;
        return bl;
    }

    final void i(int n2, int n3) {
        if (n2 == -1) {
            this.var_java_lang_String_a = null;
            var_h_g = null;
            return;
        }
        if (e.java_lang_String_a(n2) == this.var_java_lang_String_a) {
            return;
        }
        if (n3 == 10) {
            var_java_util_Vector_a.addElement(this);
        } else {
            var_java_util_Vector_b.addElement(this);
        }
        this.var_java_lang_String_a = e.java_lang_String_a(n2);
        e.var_j_arr_a[0].void_e(3);
    }

    private void a(Graphics graphics) {
        if (this.var_java_lang_String_a == null) {
            return;
        }
        this.var_short_arr_c = e.a(e.var_j_arr_a[0], this.var_java_lang_String_a, 330);
        e.var_j_arr_a[0].a(this.var_java_lang_String_a);
        int n2 = j.var_int_b + 6;
        int n3 = e.var_j_arr_a[0].f() + e.var_j_arr_a[0].g();
        int n4 = e.var_j_arr_arr_a[1][4].int_c(136);
        int n5 = e.var_j_arr_arr_a[1][4].int_d(136);
        int n6 = e.var_j_arr_arr_a[1][4].int_c(144);
        int n7 = e.var_j_arr_arr_a[1][4].int_d(144);
        int n8 = e.var_j_arr_arr_a[1][4].int_c(145);
        if (this.var_short_arr_c[0] > 1) {
            n2 = (n6 + 330 - 1) / n6;
        } else if ((n2 = (n2 + n6 + 30) / n6) * n6 < (n8 << 1) + n4 * 2) {
            n2 = ((n8 << 1) + n4 * 2 + n6 - 1) / n6;
        }
        n3 = (this.var_short_arr_c[0] * n3 + n7 - 1) / n7 + 2;
        int n9 = n2;
        int n10 = n3;
        int n11 = this.var_h_a.var_int_a - n2 * n6 / 2;
        int n12 = this.var_h_a.var_int_b - n3 * n7 - 57;
        for (int i2 = 0; i2 < n9; ++i2) {
            for (int i3 = 0; i3 < n10; ++i3) {
                n8 = i2 == 0 && i3 == 0 ? 136 : (i2 == n9 - 1 && i3 == 0 ? 137 : (i2 == 0 && i3 == n10 - 1 ? 139 : (i2 == n9 - 1 && i3 == n10 - 1 ? 138 : (i2 == 0 && i3 > 0 && i3 < n10 - 1 ? 140 : (i2 == n9 - 1 && i3 > 0 && i3 < n10 - 1 ? 142 : (i3 == 0 && i2 > 0 && i2 < n9 - 1 ? 141 : (i3 == n10 - 1 && i2 > 0 && i2 < n9 - 1 ? 143 : 144)))))));
                e.var_j_arr_arr_a[1][4].b(graphics, n8, n11 + i2 * n4, n12 + i3 * n5, 0);
            }
        }
        e.var_j_arr_arr_a[1][4].b(graphics, 145, n11 + n2 * n6 / 2, n12 + (n10 - 1) * n5, 0);
        if (e.var_int_T == 10) {
            if (var_h_g == null) {
                var_h_g = new h(e.var_j_arr_arr_a[1][4], 0, 0);
                var_h_g.void_b(36, -1);
            } else {
                var_h_g.void_a(n11 + (n9 - 3) * n4, n12 + (n10 - 1) * n5);
                var_h_g.void_a();
                var_h_g.void_b(1);
            }
        }
        e.var_j_arr_a[0].void_e(0);
        e.var_j_arr_a[0].a(graphics, this.var_java_lang_String_a, this.var_short_arr_c, n11 + n2 * n6 / 2, n12 + n3 * n7 / 2, 0, this.var_short_arr_c[0], 3, -1);
    }

    private void h(Graphics graphics) {
        switch (this.var_short_f) {
            case 4: {
                if (H > 22) {
                    this.a(graphics);
                    --H;
                    return;
                }
                if (H == 0) {
                    H = 45;
                    return;
                }
                --H;
                return;
            }
        }
        this.a(graphics);
    }

    static void a(m m2, int n2, int n3, int n4) {
        if (m2 instanceof n) {
            m2 = (n)m2;
            v0.var_short_f = (short)n3;
            switch (n3) {
                case 1: {
                    m m3 = m2;
                    if (((n)m3).var_java_lang_String_a != null) break;
                    ((n)m2).i(n2, -1);
                    break;
                }
                case 0: {
                    ((n)m2).i(n2, -1);
                    break;
                }
                case 2: {
                    e.var_int_A = -1;
                    ((n)m2).i(-1, -1);
                }
            }
            if (m2 instanceof n) {
                H = 45;
            }
        }
    }

    static void ad() {
        for (int i2 = 0; i2 < var_java_util_Vector_a.size(); ++i2) {
            n n2 = (n)var_java_util_Vector_a.elementAt(i2);
            n2.i(-1, -1);
        }
        var_java_util_Vector_a.removeAllElements();
    }

    static void g(Graphics graphics) {
        n n2;
        int n3;
        for (n3 = 0; n3 < var_java_util_Vector_a.size(); ++n3) {
            n2 = (n)var_java_util_Vector_a.elementAt(n3);
            n2.h(graphics);
        }
        for (n3 = 0; n3 < var_java_util_Vector_b.size(); ++n3) {
            n2 = (n)var_java_util_Vector_b.elementAt(n3);
            n2.h(graphics);
        }
    }

    static void ae() {
        var_h_g = null;
        var_java_util_Vector_b.removeAllElements();
    }

    final void af() {
        this.var_short_d = 1;
        this.var_short_arr_arr_b = o.r;
        this.var_short_b = this.var_short_c = this.var_short_arr_a[4];
        this.void_P();
        v0.var_m_a = null;
        this.at();
    }

    private void as() {
        if (this.var_m_a == null) {
            return;
        }
        int n2 = -1;
        if (this.var_m_b != null) {
            n2 = this.var_m_b.u;
        }
        if (this.var_m_a.var_short_arr_a[++n2 + 0] <= 0) {
            n2 = 0;
        }
        short s = this.var_m_a.var_short_arr_a[n2 + 0];
        this.var_m_b = e.m_e(s);
        if (this.var_m_b != null) {
            this.var_m_b.u = n2;
            n2 = this.var_m_b.var_short_arr_a[0];
            s = this.var_m_b.var_short_arr_a[1];
            this.var_byte_d = 0;
            switch (n2) {
                case 0: {
                    this.n(s);
                    return;
                }
                case 4: {
                    n2 = p.int_d(0, e.var_int_z);
                    m m2 = e.var_m_arr_d[n2];
                    if (m2 != null) {
                        m2 = e.m_b(m2.var_short_arr_a[1]);
                        this.void_a(m2);
                    }
                    return;
                }
                case 5: {
                    this.void_g(s);
                    return;
                }
                case 1: {
                    this.var_l_h = e.var_c_a;
                }
            }
            this.m = 0;
        }
    }

    private void at() {
        int n2 = -1;
        if (this.var_m_a != null) {
            n2 = this.var_m_a.u;
        }
        if (this.var_short_arr_a[++n2 + 7] <= 0) {
            n2 = 0;
        }
        short s = this.var_short_arr_a[n2 + 7];
        this.var_m_a = e.m_d(s);
        if (this.var_m_a != null) {
            this.var_m_a.u = n2;
            v0.var_m_b = null;
            this.as();
        }
    }

    private void au() {
        if (this.var_m_b != null) {
            short s = this.var_m_b.var_short_arr_a[0];
            block0 : switch (s) {
                case 1: {
                    if (this.var_l_g != null) {
                        switch (this.var_l_g.x) {
                            case 100: 
                            case 104: {
                                this.T();
                                break block0;
                            }
                            case 27: 
                            case 32: {
                                this.void_c(this.var_l_h);
                            }
                        }
                    }
                    return;
                }
                case 4: 
                case 5: {
                    byte by = this.var_byte_d;
                    this.var_byte_d = (byte)(by + 1);
                    if (by > 3) {
                        this.as();
                        return;
                    }
                    if (p.c_ % 8 != 0 || this.boolean_m()) break;
                    this.void_e(((l)this).j, this.k);
                }
            }
        }
    }

    private void av() {
        if (this.var_m_b != null && this.var_m_b.var_short_arr_a[0] != 1) {
            this.void_f(13);
            return;
        }
        if (l.l >= this.int_k()) {
            this.T();
        }
    }

    public final void a(r r2) {
        super.a(r2);
        short s = ((l)((Object)r3)).var_short_d;
        r r3 = r2;
        r3.a(s, 2);
    }

    public final void b(r r2) {
        super.b(r2);
        n n2 = r3;
        r r3 = r2;
        n2.var_short_d = (short)r3.int_a(2);
    }

    static {
        var_int_arr_arr_a = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        var_java_util_Vector_a = new Vector(10);
        var_java_util_Vector_b = new Vector(10);
        var_short_arr_b = new short[]{0, 0, 6, 2, 4, 12, 2, 3, 3};
        C = -1;
        F = 500;
        G = 0;
        var_int_arr_arr_b = new int[][]{{12, 20, 28}, {508, 516, 524}, {344, 336, 352}};
        E = -1;
        var_int_arr_g = new int[]{1, 2, 3};
        var_int_arr_h = new int[]{1, 3};
        var_boolean_h = false;
        H = 0;
    }
}

