/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public class m {
    int r;
    int s;
    int t;
    int u;
    int v = -1;
    int w;
    int[] var_int_arr_a;
    static int[] b = new int[4];
    static int[] c = new int[2];
    short[] var_short_arr_a;
    int x;
    static int[] d = new int[4];
    private static int var_int_a;
    static int y;
    static int z;

    public void void_k() {
        switch (this.x) {
            case 6: {
                m m2 = this;
                if (m2.var_short_arr_a[3] == 6) {
                    m2.l(0x4000000);
                }
                if (!m2.boolean_b(0x4000000) || m2.boolean_b(8200)) break;
                m2.int_arr_a();
                m2.a(true);
                break;
            }
            case 51: {
                break;
            }
            case 25: {
                break;
            }
            case 4: {
                ((f)this).void_a();
                break;
            }
            case 14: {
                ((f)this).void_a();
                if (this.var_short_arr_a[4] <= 3) break;
                this.var_short_arr_a[4] = 3;
            }
        }
        this.int_arr_a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a_() {
        if ((m4.w & 0x400) == 0) {
            return;
        }
        switch (m4.x) {
            case 6: {
                if (m4.var_short_arr_a[7] == 7) {
                    if (!e.boolean_e()) return;
                }
                boolean bl = false;
                short s = m4.var_short_arr_a[3];
                switch (s) {
                    case 1: {
                        m m2 = e.m_a(m4.var_short_arr_a[4]);
                        if (!m4.b(m2)) break;
                        bl = true;
                        m4.d(false);
                        break;
                    }
                    case 0: 
                    case 5: 
                    case 8: {
                        c c2 = e.var_c_a;
                        if (!c2.boolean_a()) break;
                        m m2 = m4;
                        if (m2.b(e.var_c_a)) {
                            if (m4.v == 1) break;
                            bl = true;
                            m4.v = 1;
                            break;
                        }
                        if (m4.v != 1) break;
                        m4.v = 0;
                        break;
                    }
                    case 7: {
                        e.var_int_arr_b[0] = m4.var_int_arr_a[0];
                        e.var_int_arr_b[1] = m4.var_int_arr_a[1];
                        e.var_int_arr_b[2] = m4.var_int_arr_a[2];
                        e.var_int_arr_b[3] = m4.var_int_arr_a[3];
                    }
                }
                if (!bl) return;
                if (m4.boolean_d(15)) {
                    m4.l(8192);
                    m4.d(true);
                }
                switch (s) {
                    case 5: {
                        s = m4.var_short_arr_a[7];
                        m m3 = m4;
                        switch (s) {
                            case 1: {
                                e.var_boolean_g = true;
                                return;
                            }
                            case 5: {
                                if (e.var_c_a.j != null) return;
                                e.var_int_ab = 0;
                                e.void_a(20);
                                return;
                            }
                            case 6: {
                                if (e.var_c_a.j != null) return;
                                z = m3.r;
                                e.var_int_ab = 1;
                                e.void_a(20);
                                m m4 = e.m_b(m3.var_short_arr_a[5]);
                                if (m4 == null) return;
                                return;
                            }
                            case 4: {
                                e.void_b(1);
                                return;
                            }
                            case 8: {
                                short s2 = m3.var_short_arr_a[6];
                                i i2 = i.i_a(s2);
                                if (i2 == null) return;
                                i2.j();
                                return;
                            }
                            case 7: {
                                e.void_a(23);
                            }
                            default: {
                                return;
                            }
                        }
                    }
                    default: {
                        boolean bl2 = !m4.boolean_d(14);
                        e.b((int)m4.var_short_arr_a[5], bl2);
                        if (8 != s) return;
                        e.var_int_arr_arr_a[e.var_int_q - 1][3] = -1;
                        e.var_int_arr_arr_a[e.var_int_q - 1][2] = 0;
                        e.var_int_arr_arr_a[e.var_int_q - 1][1] = 0;
                        e.var_int_arr_arr_a[e.var_int_q - 1][0] = 0;
                    }
                }
                return;
            }
            case 51: {
                if (!e.boolean_b()) return;
                if (e.var_i_arr_b[2] == null) {
                    ++y;
                }
                m m5 = m4;
                if (e.var_i_arr_b[2] == null && m5.boolean_b(0x800000) && !e.boolean_a(m5.var_int_arr_a)) {
                    m5.k(0x800000);
                }
                for (int i3 = 0; i3 < e.var_i_arr_b.length; ++i3) {
                    if (e.var_i_arr_b[i3] == null) continue;
                    return;
                }
                boolean bl = false;
                if (bl) return;
                if (y < var_int_a) return;
                if (!e.boolean_a(m5.var_int_arr_a)) return;
                m m6 = m5;
                if (m6.boolean_b(0x800000)) {
                    return;
                }
                boolean bl3 = true;
                if (!bl3) return;
                if (m4.var_short_arr_a[5] == 1) {
                    m4.l(8192);
                    m4.d(true);
                }
                int n2 = 0;
                int[] nArray = new int[10];
                for (int i4 = 0; i4 < 9; ++i4) {
                    i i5 = i.i_a(m4.var_short_arr_a[i4 + 6]);
                    if (i5 == null || !i5.b()) continue;
                    nArray[n2++] = i4;
                }
                if (n2 <= 0) return;
                m4.l(0x800000);
                i.c(m4.r, m4.var_short_arr_a[6 + nArray[p.int_d(0, n2)]]);
            }
        }
    }

    public void c(Graphics graphics) {
    }

    int[] int_arr_a() {
        if (this.var_int_arr_a == null) {
            this.var_int_arr_a = new int[4];
            int n2 = -1;
            switch (this.x) {
                case 51: {
                    n2 = 1;
                    break;
                }
                case 6: {
                    n2 = 1;
                    break;
                }
                case 4: {
                    n2 = 1;
                    break;
                }
                case 14: 
                case 25: {
                    n2 = 1;
                }
            }
            if (n2 > -1) {
                this.var_int_arr_a[0] = this.s;
                this.var_int_arr_a[1] = this.t;
                this.var_int_arr_a[2] = this.s + (this.var_short_arr_a[1] << 8);
                this.var_int_arr_a[3] = this.t + (this.var_short_arr_a[2] << 8);
            }
        }
        return this.var_int_arr_a;
    }

    final void void_H() {
        if ((m3.w & 0x2400) == 0) {
            boolean bl;
            m3.w |= 0x400;
            m3.w &= 0xFFFFF7FF;
            m m2 = m3;
            switch (m2.x) {
                case 1: 
                case 100: 
                case 104: {
                    bl = false;
                    break;
                }
                default: {
                    bl = true;
                }
            }
            if (bl) {
                e.b(m3);
                if (m3 instanceof l && m3.boolean_b(16)) {
                    e.c(m3);
                }
                m3.a(m3, 6, 0, 0, 0);
                if (m3 instanceof l) {
                    m m3 = (l)m3;
                    v1.var_int_f = p.c_;
                }
            }
        }
    }

    final void d(boolean bl) {
        if (l.var_l_d == this) {
            l.var_l_d = null;
        }
        if (this.x == 5) {
            l l2 = (l)this;
            if (l2.var_l_c != null && !(l2.var_l_c instanceof c)) {
                l2.var_l_c.d(bl);
            }
        }
        if ((this.w & 0x400) != 0) {
            this.a(this, 7, 0, 0, 0);
        }
        if (bl) {
            this.l(2056);
            this.a(this, 10, 0, 0, 0);
            if ((this.w & 0x4000) != 0) {
                e.void_a(this);
            }
        }
        this.w &= 0xFFFFFBFF;
    }

    void void_a(int n2, int n3) {
        this.s = n2;
        this.t = n3;
        this.int_arr_a();
    }

    final void k(int n2) {
        this.w &= ~n2;
    }

    final void l(int n2) {
        this.w |= n2;
    }

    final boolean boolean_b(int n2) {
        return (this.w & n2) != 0;
    }

    public final boolean boolean_a(m m2) {
        return this.b(m2, 1);
    }

    public final boolean b(m m2, int n2) {
        return this.boolean_a(m2.s, m2.t, n2);
    }

    public final boolean boolean_f(int n2, int n3) {
        return this.boolean_a(n2, n3, 1);
    }

    public final boolean boolean_c(int n2) {
        return this.b(e.var_c_a, n2);
    }

    public final boolean boolean_v() {
        return this.boolean_c(2);
    }

    public final boolean boolean_a(int n2, int n3, int n4) {
        return e.int_a(this.s - n2 < 0 ? -(-(this.s - n2) >> 8) : this.s - n2 >> 8, this.t - n3 < 0 ? -(-(this.t - n3) >> 8) : this.t - n3 >> 8) <= n4 * 30;
    }

    private boolean b(m m2) {
        return m.a(m2, this.var_int_arr_a);
    }

    static boolean a(m m2, int[] nArray) {
        return m2 != null && e.a(m2.s, m2.t, nArray);
    }

    final int int_d(int n2) {
        return this.s + e.int_b(0, this.v, n2);
    }

    final int int_e(int n2) {
        return this.t + e.int_a(0, this.v, n2);
    }

    final void b(int[] nArray) {
        nArray[0] = this.s + (nArray[0] << 8);
        nArray[1] = this.t + (nArray[1] << 8);
        nArray[2] = this.s + (nArray[2] << 8);
        nArray[3] = this.t + (nArray[3] << 8);
    }

    final void void_I() {
        boolean bl = false;
        for (int i2 = 0; i2 < e.var_int_u; ++i2) {
            m m2 = e.var_m_arr_b[i2];
            if ((m2.w & 0x400) == 0 || !e.a(this.s, this.t, m2.var_int_arr_a)) continue;
            bl = true;
            break;
        }
        if (bl) {
            this.void_H();
            return;
        }
        if (!this.boolean_b(0x10102000)) {
            this.d(false);
        }
    }

    final boolean boolean_a(m m2, m m3) {
        return e.int_a(this.s - m3.s, this.t - m3.t) > e.int_a(this.s - m2.s, this.t - m2.t);
    }

    static boolean boolean_g(int n2, int n3) {
        return (n2 & n3) != 0;
    }

    final boolean boolean_d(int n2) {
        return m.boolean_g(this.var_short_arr_a[0], 1 << n2);
    }

    final void void_J() {
        this.w = this.var_short_arr_a[0] & 3;
        if (this.boolean_d(3)) {
            this.l(8);
        }
        if (this.boolean_d(13)) {
            this.l(8192);
        }
        if (this.boolean_d(11)) {
            this.l(0x200000);
        }
        if (this.boolean_d(6)) {
            this.l(0x8000000);
        }
        if (this.boolean_d(9)) {
            this.l(128);
        }
        if (this.boolean_d(2)) {
            this.l(4);
        }
        if (this.boolean_w()) {
            this.l(32);
        }
    }

    final boolean boolean_w() {
        switch (this.x) {
            case 1: {
                return !this.boolean_d(5) && !this.boolean_d(6) && !this.boolean_d(9);
            }
            case 8: {
                return !this.boolean_b(16384) && !this.boolean_d(5);
            }
        }
        return false;
    }

    final boolean boolean_e(int n2) {
        return this.x == 15 && (this.var_short_arr_a[2] & 1 << n2) != 0;
    }

    static int int_a(m m2, m m3) {
        if (m2 == null || m3 == null) {
            return 0;
        }
        return e.int_a(m3.s - m2.s, m3.t - m2.t);
    }

    static void a(int[] nArray, int n2) {
        e.b(nArray, n2, 1);
    }

    void a(boolean bl) {
        Object object;
        int n2 = 0;
        if (bl) {
            n2 = 20;
        }
        int n3 = n2;
        object = ((m)object).var_int_arr_a;
        e.b(((m)object).var_int_arr_a, n3, 1);
    }

    public final void e(boolean bl) {
        this.a(8192, false);
    }

    public final void f(boolean bl) {
        this.a(8, !bl);
    }

    final void a(int n2, boolean bl) {
        if (bl) {
            this.l(n2);
        } else {
            this.k(n2);
        }
        if (n2 == 8192) {
            this.a(null, 35, 0, 0, bl ? 1 : 0);
        }
        if (n2 == 8) {
            this.a(null, 34, 0, 0, bl ? 0 : 1);
        }
    }

    final boolean boolean_x() {
        switch (this.x) {
            case 10: 
            case 19: 
            case 22: 
            case 23: 
            case 24: 
            case 100: 
            case 104: {
                return false;
            }
        }
        return true;
    }

    static boolean boolean_f(int n2) {
        return (n2 = e.int_d(n2, 0, 360)) > 45 && n2 < 135 || n2 > 225 && n2 < 315;
    }

    public void a(m m2, int n2, int n3, int n4, int n5) {
        switch (n2) {
            case 12: {
                this.w |= 0x20000000;
                if (!e.boolean_a(this)) {
                    this.l(64);
                }
                if (!(this instanceof n)) break;
                n n6 = (n)this;
                ((n)this).B = 0;
                if (!(n6 instanceof c)) break;
                n6.void_f(0);
                break;
            }
            case 13: {
                this.w &= 0xDFFFFFFF;
                this.k(64);
                this.void_b(19);
                this.void_b(38);
                break;
            }
            case 34: {
                this.c(n5 == 1);
                return;
            }
            case 35: {
                this.g(n5 == 1);
                return;
            }
            case 6: {
                this.c_();
                break;
            }
            case 7: {
                this.b_();
            }
        }
        if (this instanceof l) {
            ((l)this).b(m2, n2, n3, n4, n5);
        }
    }

    void void_b(int n2) {
        this.a(null, n2, 0, 0, 0);
    }

    final void g(boolean bl) {
        if (bl) {
            this.d(false);
        } else {
            this.void_H();
        }
        if (this.x == 6 && this.boolean_b(0x4000000)) {
            this.a(!bl);
        }
    }

    void c(boolean bl) {
        if (this.boolean_b(0x4000000)) {
            this.a(bl);
        }
        if (this.x == 6) {
            if (bl) {
                this.d(false);
                return;
            }
            this.void_H();
        }
    }

    void c_() {
        switch (this.x) {
            case 6: {
                m m2 = this;
                if (this.b(e.var_c_a)) break;
                this.v = 0;
            }
        }
    }

    void b_() {
    }

    public void a(r r2) {
        int n2 = this.s;
        r r3 = r2;
        r3.a(n2, 4);
        n2 = this.t;
        r3 = r2;
        r3.a(n2, 4);
        n2 = this.w;
        r3 = r2;
        r3.a(n2, 4);
    }

    public void b(r r2) {
        boolean bl;
        r r3 = r2;
        int n2 = r3.int_a(4);
        r3 = r2;
        int n3 = r3.int_a(4);
        this.void_a(n2, n3);
        r r4 = r2;
        n2 = r4.int_a(4);
        this.w = n2 & 0xDFFFF7FF;
        boolean bl2 = bl = !this.boolean_b(8);
        if (this.x == 6 && this.boolean_b(8192)) {
            bl = false;
        }
        this.f(bl);
        if (this.boolean_b(1024)) {
            this.k(1024);
            this.void_H();
        }
        switch (this.x) {
            case 6: {
                v1.v = 0;
            }
        }
    }

    public final boolean boolean_y() {
        switch (this.x) {
            case 29: 
            case 36: {
                return false;
            }
        }
        return !this.boolean_b(16384) && !this.boolean_w();
    }

    static m m_a(int n2) {
        return e.m_a(e.var_m_arr_a, e.var_int_t, n2);
    }

    static int int_f(int n2) {
        m m2 = m.m_a(n2);
        if (m2 == null) {
            return 0;
        }
        return m2.s + (m2.var_short_arr_a[1] / 2 << 8);
    }

    static int int_g(int n2) {
        m m2 = m.m_a(n2);
        if (m2 == null) {
            return 0;
        }
        return m2.t + (m2.var_short_arr_a[2] / 2 << 8);
    }

    static {
        y = var_int_a = a.e * 120;
        z = -1;
    }
}

