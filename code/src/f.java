/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class f
extends m {
    Vector var_java_util_Vector_a = null;
    private m[] var_m_arr_b;
    private int c;
    private static int d;
    private static int e;
    private int f = a.n;
    static m[] var_m_arr_a;
    static int var_int_a;
    private short var_short_a = (short)-1;
    private static int g;
    static int var_int_b;
    private static int h;

    final void void_a() {
        this.int_arr_a();
        this.var_java_util_Vector_a = e.java_util_Vector_a(this.var_int_arr_a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void a_() {
        block0 : switch (this.x) {
            case 14: 
            case 25: {
                if (!e.boolean_b()) break;
                var1_5 = this;
                for (var3_8 = this.c - 1; var3_8 >= 0; --var3_8) {
                    var2_11 = (l)var1_5.var_m_arr_b[var3_8];
                    if (var2_11.boolean_b(1024) && e.a(var2_11.var_int_arr_a, e.var_int_arr_d)) continue;
                    var1_5.void_c(var3_8);
                    if (var2_11 instanceof n) {
                        var4_17 /* !! */  = (n)var2_11;
                        if (var4_17 /* !! */ .j != null) {
                            var5_18 = var4_17 /* !! */ .j;
                            var1_5.void_b(var4_17 /* !! */ .j);
                            var4_17 /* !! */ .void_Q();
                            var5_18.void_f(-2);
                        }
                    } else if (var2_11.x == 5 && var2_11.var_l_c instanceof n) {
                        var1_5.void_b(var2_11.var_l_c);
                        var2_11.var_l_c.void_f(-2);
                    }
                    if (var2_11.x == 20 && var2_11.var_short_b > 0 && --f.var_int_b < 0) {
                        f.var_int_b = 0;
                    }
                    var2_11.void_f(-2);
                }
                var1_5.c;
                var1_5 = this;
                var2_12 = var1_5.f > 0 && --var1_5.f == 0 ? 1 : 0;
                var3_8 = var1_5.x == 25 ? 10 : 1;
                if (var2_12 != 0) {
                    var1_5.f = a.n * var3_8;
                }
                if (var2_12 == 0 || !e.a(e.var_int_arr_d, this.var_int_arr_a)) break;
                var1_6 = this.var_short_arr_a[3];
                if (var1_6 == -1) {
                    this.d(false);
                    return;
                }
                if (this.c >= this.var_short_arr_a[4] && !this.boolean_c() || this.c >= 15) break;
                var2_12 = var1_6;
                var1_7 /* !! */  = this;
                var4_17 /* !! */  = null;
                if (15 == var2_12) {
                    var2_12 = 9;
                    this = var1_7 /* !! */ ;
                    var3_8 = 0;
                    for (var5_19 = 0; var5_19 < this.c; ++var5_19) {
                        var6_24 = (l)this.var_m_arr_b[var5_19];
                        if (var6_24.x != 9) continue;
                        ++var3_8;
                    }
                    var2_12 = var3_8 < var1_7 /* !! */ .var_short_arr_a[4] / 2 ? 13 : 14;
                }
                switch (var2_12) {
                    case 1: 
                    case 2: 
                    case 5: 
                    case 7: 
                    case 9: 
                    case 10: 
                    case 12: 
                    case 13: 
                    case 14: 
                    case 16: {
                        if (!(var2_12 != 7 && var2_12 != 12 || e.var_boolean_c && e.var_boolean_d)) {
                            v0 = null;
                            break block0;
                        }
                        if (var2_12 != 5 && e.var_int_X > 0) {
                            v0 = null;
                            break block0;
                        }
                        if (!var1_7 /* !! */ .boolean_a()) break;
                        this = var1_7 /* !! */ ;
                        if (!(this.c < this.var_short_arr_a[4] && this.c < 15)) break;
                        v1 = e.l_a(var2_12, f.d, f.e);
                        break;
                    }
                    case 17: {
                        if (n.E > 2 || !e.var_boolean_j) {
                            v0 = null;
                            break block0;
                        }
                        var1_7 /* !! */ .boolean_b((m)null);
                        this = var1_7 /* !! */ ;
                        if (f.h <= 0) ** GOTO lbl74
                        --f.h;
                        v2 = null;
                        ** GOTO lbl84
lbl74:
                        // 1 sources

                        f.h = 3;
                        var2_13 = null;
                        if (!this.boolean_c()) ** GOTO lbl83
                        if (!this.boolean_a()) {
                            v2 = null;
                        } else {
                            var2_13 = e.l_a(f.d, f.e);
                            if (var2_13 != null) {
                                ++f.var_int_b;
                            }
lbl83:
                            // 4 sources

                            v2 = var2_13;
                        }
lbl84:
                        // 3 sources

                        var4_17 /* !! */  = v2;
                        break;
                    }
                    case 11: {
                        if (n.E > 2 || !e.var_boolean_j) {
                            v0 = null;
                            break block0;
                        }
                        var4_17 /* !! */  = var1_7 /* !! */ .n_a((m)null);
                        if (var4_17 /* !! */  != null || e.var_int_X != 0) break;
                        var5_20 = p.int_d(0, 6);
                        if (var5_20 == 5) {
                            var5_20 = 1;
                        }
                        if (var5_20 == 2) {
                            var5_20 = 4;
                        }
                        if (!(e.var_boolean_c && e.var_boolean_d || var5_20 != 4)) {
                            var5_20 = 0;
                        }
                        if (var5_20 != 4) {
                            if (!var1_7 /* !! */ .boolean_a()) {
                                v0 = null;
                                break block0;
                            }
                        } else if (!var1_7 /* !! */ .boolean_b((m)null)) {
                            v0 = null;
                            break block0;
                        }
                        var3_8 = var5_20;
                        var2_12 = f.e;
                        var0_1 = f.d;
                        if (p.c_ - f.g < a.e << 1 && var3_8 == 4) {
                            v3 = null;
                        } else {
                            var5_21 = (n)f.l_a(var3_8);
                            if (var5_21 != null) {
                                var5_21.void_a(var0_1, var2_12);
                                if (var3_8 == 4) {
                                    f.g = p.c_;
                                    var6_24 = e.l_c(1);
                                    e.l_c(1).j = var0_1;
                                    var6_24.k = var2_12;
                                    var6_24.void_a(var0_1, var2_12);
                                    var6_24.var_short_arr_a[20] = (short)p.int_d(0, 2);
                                    var5_21.void_b((l)var6_24);
                                }
                            }
                            v3 = var5_21;
                        }
                        var4_17 /* !! */  = v3;
                        break;
                    }
                    case 4: {
                        var4_17 /* !! */  = var1_7 /* !! */ .n_a((m)null);
                        if (!e.var_boolean_c || !e.var_boolean_d) {
                            v0 = var4_17 /* !! */ ;
                            break block0;
                        }
                        if (var4_17 /* !! */  != null || e.var_int_X != 0 || !var1_7 /* !! */ .boolean_b((m)null)) break;
                        var2_12 = f.e;
                        var0_2 = f.d;
                        if (p.c_ - f.g < a.e << 1) {
                            v1 = null;
                            break;
                        }
                        f.g = p.c_;
                        var3_9 = (n)f.l_a(4);
                        if (var3_9 == null) {
                            v1 = var3_9;
                            break;
                        }
                        var3_9.void_a(var0_2, var2_12);
                        var5_22 = e.l_c(1);
                        e.l_c(1).j = var0_2;
                        var5_22.k = var2_12;
                        var5_22.void_a(var0_2, var2_12);
                        var5_22.var_short_arr_a[20] = (short)p.int_d(0, 2);
                        var3_9.void_b(var5_22);
                        v1 = var4_17 /* !! */  = var3_9;
                    }
                }
                if (var4_17 /* !! */  == null) ** GOTO lbl201
                var0_3 = var1_7 /* !! */ .var_short_arr_a[8];
                if (var0_3 == -1) {
                    var0_3 = p.int_d(0, 360);
                }
                switch (var4_17 /* !! */ .x) {
                    case 5: {
                        if (var1_7 /* !! */ .var_short_a == -1) {
                            var1_7 /* !! */ .var_short_a = var4_17 /* !! */ .short_a();
                            break;
                        }
                        var4_17 /* !! */ .var_short_arr_a[20] = var1_7 /* !! */ .var_short_a;
                        break;
                    }
                    case 18: {
                        var4_17 /* !! */ .ab();
                        if (!var4_17 /* !! */ .var_boolean_g || (var2_14 = p.int_d(6, 10)) == 6) break;
                        var4_17 /* !! */ .m(var2_14);
                    }
                }
                var4_17 /* !! */ .boolean_a(var0_3);
                var4_17 /* !! */ .void_q();
                var1_7 /* !! */ .void_a(var4_17 /* !! */ );
                if (var4_17 /* !! */  instanceof n) {
                    var2_15 = var4_17 /* !! */ ;
                    var4_17 /* !! */ .var_f_a = var1_7 /* !! */ ;
                    if (var2_15.j != null) {
                        var1_7 /* !! */ .void_a(var2_15.j);
                    }
                }
                var2_16 = var4_17 /* !! */ ;
                var0_4 = var1_7 /* !! */ ;
                for (var5_23 = var0_4.c - 1; var5_23 >= 0; --var5_23) {
                    if (var2_16 != (l)var0_4.var_m_arr_b[var5_23]) continue;
                    var3_10 = (l)var0_4.var_m_arr_b[var5_23];
                    var6_24 = var3_10.var_int_arr_a;
                    if (!(var3_10 instanceof n)) ** GOTO lbl193
                    var1_7 /* !! */  = (n)var3_10;
                    if (var1_7 /* !! */ .j == null) ** GOTO lbl-1000
                    var6_24 = var1_7 /* !! */ .j.var_int_arr_a;
                    if (e.a(var1_7 /* !! */ .j.var_int_arr_a, e.var_int_arr_e)) {
                        var0_4.a(var3_10, var5_23);
                        v4 = null;
                    } else lbl-1000:
                    // 2 sources

                    {
                        if (!e.a((int[])var6_24, e.var_int_arr_e)) continue;
                        var0_4.a(var3_10, var5_23);
                        v4 = null;
                    }
                    ** GOTO lbl198
lbl193:
                    // 1 sources

                    if (!e.a((int[])var6_24, e.var_int_arr_e)) continue;
                    var0_4.a(var3_10, var5_23);
                    v4 = null;
                    ** GOTO lbl198
                }
                v4 = var2_16;
lbl198:
                // 4 sources

                if (v4 == null) {
                    v0 = null;
                    break;
                }
lbl201:
                // 3 sources

                v0 = var4_17 /* !! */ ;
            }
        }
    }

    private boolean boolean_b(m m2) {
        m2 = e.a(this.var_java_util_Vector_a, 0, e.var_c_a);
        if (m2 == null) {
            return false;
        }
        d = m2.s;
        e = m2.t;
        return true;
    }

    private boolean boolean_a() {
        int[] nArray = new int[4];
        System.arraycopy(e.var_int_arr_d, 0, nArray, 0, 4);
        if (nArray[0] < this.var_int_arr_a[0]) {
            nArray[0] = this.var_int_arr_a[0];
        }
        if (nArray[1] < this.var_int_arr_a[1]) {
            nArray[1] = this.var_int_arr_a[1];
        }
        if (nArray[2] > this.var_int_arr_a[2]) {
            nArray[2] = this.var_int_arr_a[2];
        }
        if (nArray[3] > this.var_int_arr_a[3]) {
            nArray[3] = this.var_int_arr_a[3];
        }
        d = p.int_d(nArray[0], nArray[2]);
        e = p.int_d(nArray[1], nArray[3]);
        if (f.b()) {
            return true;
        }
        int n2 = d;
        int n3 = e;
        for (int i2 = -1; i2 < 2; i2 += 2) {
            for (int i3 = -1; i3 < 2; i3 += 2) {
                d = n2 + (i2 * 30 << 8);
                e = n3 + (i3 * 30 << 8);
                if (!f.b()) continue;
                return true;
            }
        }
        return false;
    }

    final void a(Vector vector, int[] nArray) {
        if (this.var_java_util_Vector_a != null) {
            for (int i2 = 0; i2 < this.var_java_util_Vector_a.size(); ++i2) {
                m m2 = (m)this.var_java_util_Vector_a.elementAt(i2);
                if (!e.a(m2.s, m2.t, nArray)) continue;
                vector.addElement(m2);
            }
        }
    }

    public static void void_a(int n2) {
        l[] lArray = e.var_l_arr_a;
        int n3 = e.var_int_x;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (lArray[i2].x != n2 || !lArray[i2].boolean_b(16384)) continue;
            n n4 = (n)lArray[i2];
            if (n4.j != null) {
                l l2 = n4.j;
                n4.void_Q();
                l2.void_f(-2);
            }
            n4.void_f(-2);
        }
    }

    private static boolean b() {
        if (e.boolean_b(d, e)) {
            return false;
        }
        int n2 = e.int_c((d < 0 ? -(-d >> 8) : d >> 8) / 30, (e < 0 ? -(-e >> 8) : e >> 8) / 30);
        return n2 != 20 && n2 != 21;
    }

    static void void_c() {
        for (int i2 = 0; i2 < var_int_a; ++i2) {
            l l2 = (l)var_m_arr_a[i2];
            if (e.a(l2.var_int_arr_a, e.var_int_arr_d)) continue;
            int n2 = i2;
            var_int_a = e.int_a(var_m_arr_a, var_int_a, n2);
            if (l2 instanceof n && ((n)l2).j != null) {
                ((n)l2).j.void_f(-2);
                ((n)l2).j = null;
            }
            l2.void_f(-2);
        }
    }

    private void a(l l2, int n2) {
        this.void_c(n2);
        if (l2 instanceof n) {
            n n3 = (n)l2;
            if (n3.j != null) {
                l l3 = n3.j;
                this.void_b(n3.j);
                n3.void_Q();
                l3.void_f(-2);
            }
        } else if (l2.x == 5 && l2.var_l_c instanceof n) {
            this.void_b(l2.var_l_c);
            l2.var_l_c.void_f(-2);
        }
        if (l2.x == 20 && l2.var_short_b > 0 && --var_int_b < 0) {
            var_int_b = 0;
        }
        l2.void_f(-2);
    }

    private void void_a(m m2) {
        if (this.c < this.var_m_arr_b.length - 1) {
            this.c = e.b(this.var_m_arr_b, this.c, m2);
        }
    }

    private void void_b(m m2) {
        int n2 = e.a(this.var_m_arr_b, this.c, m2);
        if (n2 != -1) {
            this.void_c(n2);
        }
    }

    private void void_c(int n2) {
        this.c = e.int_a(this.var_m_arr_b, this.c, n2);
    }

    public final void a(m m2, int n2, int n3, int n4, int n5) {
        switch (n2) {
            case 6: {
                this.c_();
                return;
            }
            case 7: {
                this.b_();
                return;
            }
            case 35: {
                if (n5 == 1) {
                    this.g(true);
                    this.b_();
                    return;
                }
                this.g(false);
                this.c_();
                return;
            }
            case 1000: {
                m2 = (l)m2;
                this.void_b(m2);
            }
        }
    }

    final void void_b(int n2) {
        super.void_b(n2);
        this.a(this, n2, 0, 0, 0);
    }

    final void c_() {
        switch (this.x) {
            case 14: 
            case 25: {
                this.var_m_arr_b = new m[15];
                this.c = 0;
                if (this.x == 25 && !e.var_boolean_c) {
                    this.d(false);
                    return;
                }
                this.f = a.n;
                this.var_java_util_Vector_a = e.java_util_Vector_a(this.var_int_arr_a);
            }
        }
    }

    final void b_() {
        switch (this.x) {
            case 14: 
            case 25: {
                m m2;
                f f2 = this;
                for (int i2 = 0; i2 < f2.c; ++i2) {
                    m2 = (l)f2.var_m_arr_b[i2];
                    var_int_a = e.b(var_m_arr_a, var_int_a, m2);
                }
                m2 = f2;
                f2.c = e.int_a(m2.var_m_arr_b, m2.c);
                this.var_m_arr_b = null;
                if (this.var_java_util_Vector_a == null) break;
                this.var_java_util_Vector_a.removeAllElements();
            }
        }
    }

    public static l l_a(int n2) {
        l l2 = e.l_a(18, n2);
        if (l2 != null) {
            return (l)e.m_a((m)l2);
        }
        return null;
    }

    static int int_a() {
        return e.var_int_X;
    }

    private boolean boolean_c() {
        return e.var_int_X > 0 && var_int_b < e.var_int_X + 1 && (11 == this.var_short_arr_a[3] || 4 == this.var_short_arr_a[3] || 17 == this.var_short_arr_a[3]);
    }

    private n n_a(m m2) {
        if (h > 0) {
            --h;
            return null;
        }
        h = 3;
        m2 = null;
        if (this.boolean_c()) {
            if (e.var_c_a.j != null) {
                if (!this.boolean_b((m)null)) {
                    return null;
                }
                m2 = e.l_a(d, e);
            } else {
                if (!this.boolean_a()) {
                    return null;
                }
                m2 = (n)e.l_a(5);
                ((g)m2).void_a(d, e);
            }
            if (m2 != null) {
                ++var_int_b;
            }
        }
        return m2;
    }

    static {
        g = 0;
        var_int_b = 0;
        h = 0;
    }
}

