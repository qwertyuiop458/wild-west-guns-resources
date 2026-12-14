/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class c
extends n {
    static l var_l_a;
    public static boolean var_boolean_a;
    static boolean var_boolean_b;
    static int var_int_a;
    static int var_int_b;
    static l var_l_b;
    static boolean var_boolean_c;
    static short var_short_a;
    static short[][] var_short_arr_arr_a;
    static long var_long_a;
    static int var_int_c;
    private static int F;
    private static int G;
    static int d;

    public final void void_a() {
        c c2;
        if (this.var_int_e == 0 && !e.var_boolean_l && e.var_int_T != 1) {
            if (var_long_a == -1L) {
                var_long_a = System.currentTimeMillis();
            }
        } else {
            var_long_a = -1L;
        }
        if (e.var_int_T == 8) {
            if (this.var_int_e != 0) {
                this.void_f(0);
            }
            return;
        }
        if (e.var_boolean_n) {
            this.var_short_b = this.var_short_c;
        }
        if (!this.boolean_o()) {
            c2 = this;
            if ((e.a(e.var_boolean_v, 17) || e.boolean_b(19)) && c2.j == null && !c2.boolean_o() && c2.var_int_e != 1015) {
                c2.void_K();
            }
            if (e.var_boolean_o && c2.var_l_g != null && c2.var_short_arr_arr_c != null && c2.var_short_arr_arr_c[c2.A][0] <= 0) {
                c2.var_short_arr_arr_c[c2.A][0] = (short)c2.int_a(c2.var_l_g);
            }
            if (++var_int_a > a.e * 3 && this.var_short_b < this.var_short_c) {
                this.void_b(2000);
            }
        }
        switch (this.var_int_e) {
            case 0: {
                c2 = this;
                if (c2.boolean_P()) {
                    c2.ah();
                    break;
                }
                if (c2.var_l_g != null && e.boolean_b(11)) {
                    switch (c2.var_l_g.x) {
                        case 100: {
                            c2.T();
                            break;
                        }
                        case 104: {
                            c2.void_f(1052);
                            break;
                        }
                        case 27: 
                        case 32: {
                            c2.void_c(c2.var_l_h);
                        }
                    }
                }
                break;
            }
            case 2: {
                if (l.var_l_d != null && (l.var_l_d == null || !l.var_l_d.boolean_b(8))) break;
                this.void_f(0);
                break;
            }
            case 1002: {
                if (this.j == null || l.l <= 5000) break;
                this.void_f(1000);
                break;
            }
            case 1: {
                if (e.var_int_L != 3) {
                    e.var_int_L = 0;
                }
                this.void_g();
                break;
            }
            case 1000: {
                if (this.var_l_g == null || !e.boolean_b(11)) break;
                switch (this.var_l_g.x) {
                    case 100: {
                        this.T();
                    }
                }
                break;
            }
            case 1001: {
                c2 = this;
                if (!c2.boolean_P()) break;
                c2.ah();
                break;
            }
            case 1055: {
                c2 = this;
                if (c2.boolean_P()) {
                    c2.ah();
                    break;
                }
                if (!e.boolean_b(11)) break;
                if (c2.var_l_h != null && c2.var_l_h.x == 28) {
                    c2.var_l_h = null;
                }
                if (c2.var_l_h != null && c2.var_l_h.var_short_b >= 50 || c2.var_l_h == null || c2.var_l_h != null && !c2.b((m)c2.var_l_h, (int)c2.var_short_e)) {
                    c2.void_f(1052);
                } else {
                    c2.void_f(1053);
                }
                if (!c2.boolean_Q() || c2.var_byte_c == 17) break;
                c2.void_f(1054);
                break;
            }
            case 1005: {
                c2 = this;
                if (c2.boolean_P()) {
                    c2.ah();
                    break;
                }
                if (c2.var_l_g != null) {
                    switch (c2.var_l_g.x) {
                        case 100: {
                            if (!e.boolean_b(11)) break;
                            c2.T();
                            break;
                        }
                        case 27: 
                        case 32: {
                            if (!e.boolean_a(11)) break;
                            c2.void_c(c2.var_l_h);
                            break;
                        }
                        case 104: {
                            if (!e.boolean_b(11)) break;
                            if (c2.var_l_h != null && c2.var_l_h.x == 28) {
                                c2.var_l_h = null;
                            }
                            if (c2.var_l_h != null && c2.var_l_h.var_short_b > 50) {
                                c2.void_f(1052);
                            } else {
                                c2.void_f(1053);
                            }
                            if (!c2.boolean_Q()) break;
                            c2.void_f(1054);
                            break;
                        }
                        case 102: {
                            if (c2.var_l_h == null || c2.i == null || !c2.b((m)c2.var_l_h, (int)c2.var_short_e)) break;
                            c2.void_M();
                        }
                    }
                }
                break;
            }
            case 1018: {
                c2 = this;
                if (c2.boolean_P()) {
                    c2.ah();
                    break;
                }
                if (c2.var_l_g != null) {
                    if (p.int_b() == -1 && c2.j == null) {
                        c2.void_b((m)c2.var_l_h);
                        e.void_h(2);
                    }
                    switch (c2.var_l_g.x) {
                        case 100: {
                            if (!e.boolean_a(11)) break;
                            c2.T();
                            break;
                        }
                        case 102: {
                            if (c2.var_l_h == null || c2.i == null || !c2.b((m)c2.var_l_h, (int)c2.var_short_e)) break;
                            c2.void_M();
                        }
                    }
                }
                break;
            }
            case 1006: {
                c2 = this;
                if (l.l <= 7) break;
                c2.boolean_A();
                if (!c2.boolean_E()) {
                    c2.void_f(1018);
                    break;
                }
                c2.void_f(1005);
                break;
            }
            case 6: {
                var_int_a = 0;
                break;
            }
            case 1009: {
                c2 = this;
                if (c2.boolean_P()) {
                    c2.var_int_g = c2.int_c(3) << 8;
                    break;
                }
                c2.var_int_g = 0;
                break;
            }
            case 1012: {
                c2 = this;
                if (!c2.boolean_P()) break;
                c2.ah();
                break;
            }
            case 1013: {
                c2 = this;
                if (c2.var_l_h == null || c2.var_l_h.boolean_o() || !c2.b((m)c2.var_l_h, (int)c2.var_short_e)) {
                    c2.ag();
                    break;
                }
                if (c2.boolean_P()) {
                    c2.ah();
                    break;
                }
                if (e.boolean_a(11)) {
                    c2.void_f(1014);
                    break;
                }
                if (p.int_b() != -1 || c2.j != null) break;
                c2.void_b((m)c2.var_l_h);
                break;
            }
            case 1014: {
                c2 = this;
                switch (c2.var_l_g.var_int_e) {
                    case 0: {
                        c2.void_R();
                        break;
                    }
                    case 2001: {
                        c2.void_f(1015);
                        break;
                    }
                    case 2002: {
                        c2.void_f(0);
                    }
                }
                if (e.var_l_d != c2) break;
                e.void_k();
                break;
            }
            case 1015: {
                c2 = this;
                c2.var_l_g.b(c2);
                if (!c2.b((m)c2.var_l_h, (int)c2.var_short_e)) {
                    c2.ag();
                    break;
                }
                if (c2.boolean_P()) {
                    c2.void_f(1016);
                }
                l.a((m)c2.var_l_h, true);
                if (c2.var_l_h == null || l.var_l_e == null) break;
                if (e.boolean_b(11)) {
                    G = (G += 7) > 50 ? 50 : G;
                    e.void_d(36);
                } else {
                    --G;
                }
                if (G >= 50) {
                    switch (c2.var_l_h.x) {
                        case 9: {
                            c2.void_f(1017);
                            c2.var_l_h.a(c2, 1007, 0, 0, 0);
                            break;
                        }
                        case 5: {
                            c2.var_l_h.void_i(1);
                            c2.void_b(c2.var_l_h);
                            i.var_boolean_a = true;
                        }
                    }
                    if (l.var_l_e != null) {
                        l.var_l_e.void_f(-2);
                        l.var_l_e = null;
                    }
                    if ((this = c2).boolean_C()) {
                        this.void_b(1002);
                        this.var_l_g.void_f(0);
                        G = 25;
                    }
                }
                if (G >= 0) break;
                c2.void_i();
                break;
            }
            case 1016: {
                c2 = this;
                c2.var_l_g.b(c2);
                l.a((m)c2.var_l_h, true);
                if (!c2.b((m)c2.var_l_h, (int)c2.var_short_e)) {
                    c2.ag();
                } else if (!c2.boolean_P()) {
                    if (c2.j == null) {
                        c2.void_b((m)c2.var_l_h);
                    }
                    c2.void_f(1015);
                }
                if (G <= 0 || --G != 0) break;
                c2.void_i();
                break;
            }
            case 1017: {
                c2 = this;
                if (!c2.var_h_a.boolean_a()) break;
                c2.var_l_h.a(c2, 31, 0, 0, 0);
                c2.var_l_h.void_f(-2);
                break;
            }
            case 1041: {
                c2 = this;
                if (!c2.boolean_P()) break;
                c2.void_f(1);
            }
        }
        for (int i2 = 0; i2 < e.var_i_arr_b.length; ++i2) {
            if (e.var_i_arr_b[i2] == null) continue;
            e.var_i_arr_b[i2].void_a(0);
        }
    }

    static void void_b() {
        e.p();
        var_int_b -= 10;
    }

    public final void void_c() {
        this.var_short_arr_arr_b = o.var_short_arr_arr_b;
        this.void_H();
        e.a((l)this, true, 0);
        e.var_c_a = this;
        this.void_n();
        this.var_short_c = this.var_short_b = this.var_short_arr_a[4];
        this.void_P();
        this.void_f(0);
    }

    final void a(Graphics graphics) {
        if ((this.var_int_e == 1015 || this.var_int_e == 1016) && this.var_l_h != null) {
            e.var_j_arr_arr_a[1][4].b(graphics, 261, (this.var_l_h.s - e.var_int_M < 0 ? -(-(this.var_l_h.s - e.var_int_M) >> 8) : this.var_l_h.s - e.var_int_M >> 8) + 25, (this.var_l_h.t - e.var_int_N < 0 ? -(-(this.var_l_h.t - e.var_int_N) >> 8) : this.var_l_h.t - e.var_int_N >> 8) - 50, 0);
            p.void_i(0xFF0000);
            p.c((this.var_l_h.s - e.var_int_M < 0 ? -(-(this.var_l_h.s - e.var_int_M) >> 8) : this.var_l_h.s - e.var_int_M >> 8) + 27, (this.var_l_h.t - e.var_int_N < 0 ? -(-(this.var_l_h.t - e.var_int_N) >> 8) : this.var_l_h.t - e.var_int_N >> 8) - 50 * G / 50 - 1, 9, 50 * G / 50 + 25);
        }
    }

    final void void_d() {
        if (var_boolean_b && var_int_c > 0) {
            if (this.var_h_e == null) {
                this.var_h_e = new h(e.var_j_arr_arr_a[1][6], 0, 0);
                this.var_h_e.void_b(8, -1);
            }
            if (this.var_h_e != null) {
                if (--var_int_c < 0) {
                    var_boolean_b = false;
                    var_int_c = 0;
                }
                if (e.var_boolean_m) {
                    ++var_int_c;
                    return;
                }
                g.a(this.var_h_e, this.var_h_a.var_int_a, this.var_h_a.var_int_b);
                return;
            }
        } else if (!var_boolean_b && this.var_h_e != null) {
            this.var_h_e = null;
        }
    }

    final void void_e() {
        this.var_short_arr_a[5] = var_short_a;
        if (this.var_short_arr_arr_c == null) {
            this.var_short_arr_arr_c = new short[9][2];
        }
        for (int i2 = 0; i2 < this.var_short_arr_arr_c.length; ++i2) {
            System.arraycopy(var_short_arr_arr_a[i2], 0, this.var_short_arr_arr_c[i2], 0, 2);
        }
    }

    final boolean boolean_a() {
        return this.var_short_b > 0 && !this.boolean_b(0x20000000) && (this.var_int_e == 1009 || !this.boolean_o());
    }

    private boolean boolean_P() {
        if (this.j != null) {
            return false;
        }
        int n2 = e.int_a(255);
        boolean bl = n2 != -1;
        if (bl) {
            this.var_int_g = 2304;
        }
        this.void_q();
        if (n2 != F) {
            e.var_int_Q = 0;
            F = n2;
        }
        if (n2 != -1) {
            this.v = n2;
        }
        return bl;
    }

    static void void_f() {
        var_boolean_a = false;
    }

    static boolean boolean_b() {
        return var_boolean_a;
    }

    final void void_g() {
        if (this.boolean_L()) {
            return;
        }
        if (this.boolean_P()) {
            this.ah();
            return;
        }
        this.void_f(0);
    }

    final void void_h() {
        if (e.boolean_b(11)) {
            this.T();
            return;
        }
        if (this.boolean_P()) {
            this.ah();
            return;
        }
        if (this.j == null && p.int_b() == -1 && p.c_ % 5 == 0) {
            this.void_b((m)this.var_l_h);
            return;
        }
        if (l.l > 100 && this.boolean_K()) {
            this.U();
        }
    }

    final void void_i() {
        G = 25;
        this.ag();
        this.var_l_h.void_g(3);
    }

    private boolean boolean_Q() {
        return this.var_l_h != null && this.b((m)this.var_l_h, (int)this.var_short_e) && !this.boolean_G() && this.var_l_h.x != 28;
    }

    private void ag() {
        this.void_f(1005);
        if (l.var_l_e != null) {
            l.var_l_e.void_f(-2);
            l.var_l_e = null;
        }
        if (this.var_l_g.var_l_c != null && this.var_l_g.x == 102) {
            this.var_l_g.void_b(1002);
            this.var_l_g.var_l_c.void_b(28);
        }
    }

    private void ah() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6 = n5 = this.var_boolean_f && this.var_byte_c == 17 ? 1034 : 1;
        if (this.var_byte_c == 17 && (n4 = e.int_c(n3 = (this.int_d(7680) < 0 ? -(-this.int_d(7680) >> 8) : this.int_d(7680) >> 8) / 30, n2 = (this.int_e(7680) < 0 ? -(-this.int_e(7680) >> 8) : this.int_e(7680) >> 8) / 30)) != 17) {
            if (this.boolean_b(n3, n2)) {
                if (this.boolean_M()) {
                    e.void_e(44);
                }
                return;
            }
            n5 = 1;
        }
        if (n5 != this.var_int_e) {
            this.void_f(n5);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void void_a(m m2, int n2) {
        switch (n2) {
            case 2000: {
                this.var_short_b = (short)(this.var_short_b + 2);
                if (this.var_short_b <= this.var_short_c) return;
                this.var_short_b = this.var_short_c;
                return;
            }
            case 2001: {
                this.void_f(1009);
                return;
            }
            case 2002: {
                this.void_f(0);
                this.void_l();
                return;
            }
            case 21: {
                e.void_c(42);
                return;
            }
            case 1010: {
                short s;
                m2 = (l)m2;
                switch (m2.var_short_arr_a[4]) {
                    case 0: {
                        short s2 = m2.var_short_arr_a[5];
                        if (s2 <= 0) {
                            s2 = m2.var_short_arr_a[5] = (short)p.int_d(40, 100);
                        }
                        var_int_b += s2;
                        s = s2;
                        return;
                    }
                    case 2: {
                        n2 = 2;
                        break;
                    }
                    case 6: {
                        n2 = 6;
                        break;
                    }
                    case 5: {
                        n2 = 5;
                        break;
                    }
                    case 7: {
                        n2 = 7;
                        break;
                    }
                    case 8: {
                        n2 = 8;
                        break;
                    }
                    case 4: {
                        n2 = 4;
                        break;
                    }
                    case 3: {
                        n2 = 3;
                        break;
                    }
                    case 1: {
                        n2 = 2;
                        break;
                    }
                    default: {
                        return;
                    }
                }
                short s3 = m2.var_short_arr_a[5];
                if (s3 <= 0) {
                    if (7 == n2 || n2 == 8) {
                        m2.var_short_arr_a[5] = 1;
                        s3 = 1;
                    } else {
                        s3 = e.var_int_q == 0 ? (m2.var_short_arr_a[5] = (short)p.int_d(2, 5)) : (m2.var_short_arr_a[5] = (short)p.int_d(5, 10));
                    }
                }
                this.void_g(n2, s3);
                s = s3;
                return;
            }
            case 1012: {
                m2 = (l)m2;
                n2 = -1;
                switch (m2.var_short_arr_a[4]) {
                    case 0: {
                        n2 = 2;
                        break;
                    }
                    case 4: {
                        n2 = 6;
                        break;
                    }
                    case 5: {
                        n2 = 7;
                        break;
                    }
                    case 2: {
                        n2 = 4;
                        break;
                    }
                    case 6: {
                        n2 = 8;
                        break;
                    }
                    case 1: {
                        n2 = 3;
                        break;
                    }
                    case 7: {
                        d = 100;
                        break;
                    }
                    default: {
                        return;
                    }
                }
                if (n2 == -1) return;
                if (n2 == 7 || 8 == n2) {
                    this.void_g(n2, 1);
                    return;
                }
                this.void_g(n2, 10);
                return;
            }
        }
    }

    static {
        var_boolean_b = false;
        var_int_a = 0;
        var_int_b = 0;
        var_l_b = null;
        var_boolean_c = false;
        var_long_a = -1L;
        var_int_c = 0;
        F = -1;
        G = 25;
        d = 0;
    }
}

