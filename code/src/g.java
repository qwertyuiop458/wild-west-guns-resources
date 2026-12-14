/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class g
extends m {
    h var_h_a = null;
    byte var_byte_a = 0;
    public static boolean var_boolean_d;
    private static int var_int_a;
    private static short[] b;
    private static short[] c;
    private static short[] var_short_arr_d;

    public void a_() {
    }

    void b(Graphics graphics) {
        switch (this.x) {
            case 29: 
            case 36: {
                return;
            }
        }
        this.d(graphics);
    }

    public final void c(Graphics graphics) {
        if (this.var_h_a != null) {
            this.var_h_a.void_a(this.s - e.var_int_M >> 8, this.t - e.var_int_N >> 8);
        }
        this.b(graphics);
        if (this.boolean_b(Integer.MIN_VALUE)) {
            if (this instanceof n || this.x == 5) {
                var_boolean_d = true;
                this.int_arr_a(m.b);
                var_boolean_d = false;
            } else {
                this.int_arr_a(m.b);
            }
            Vector vector = e.var_java_util_Vector_a;
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                g g2 = (g)vector.elementAt(i2);
                if (g2.boolean_b(256) || !e.a((m)this, g2) || !e.a(m.b, g2.var_int_arr_a)) continue;
                int[] nArray = g2.var_int_arr_a;
                int[] nArray2 = m.b;
                Graphics graphics2 = graphics;
                int n2 = Math.max(nArray2[0], nArray[0]);
                int n3 = Math.max(nArray2[1], nArray[1]);
                int n4 = Math.min(nArray2[2], nArray[2]);
                int n5 = Math.min(nArray2[3], nArray[3]);
                p.c(graphics2, n2 - e.var_int_M < 0 ? -(-(n2 - e.var_int_M) >> 8) : n2 - e.var_int_M >> 8, n3 - e.var_int_N < 0 ? -(-(n3 - e.var_int_N) >> 8) : n3 - e.var_int_N >> 8, n4 - n2 < 0 ? -(-(n4 - n2) >> 8) : n4 - n2 >> 8, n5 - n3 < 0 ? -(-(n5 - n3) >> 8) : n5 - n3 >> 8);
                g2.c(graphics);
                e.void_a(graphics);
            }
            e.a(graphics, m.b);
        }
    }

    int[] int_arr_a() {
        if (this.var_int_arr_a == null) {
            this.var_int_arr_a = new int[4];
        }
        switch (this.x) {
            case 8: {
                if (this.boolean_b(16384)) {
                    this.var_int_arr_a[0] = this.var_int_arr_a[2] = this.s;
                    this.var_int_arr_a[1] = this.var_int_arr_a[3] = this.t;
                    break;
                }
                this.var_int_arr_a = this.int_arr_a(this.var_int_arr_a);
                break;
            }
            default: {
                if (this.var_h_a == null) break;
                this.var_int_arr_a = this.int_arr_a(this.var_int_arr_a);
            }
        }
        return this.var_int_arr_a;
    }

    final int[] int_arr_b() {
        return this.int_arr_a(m.b);
    }

    final int[] int_arr_a(int[] nArray) {
        if (this.var_h_a == null) {
            return m.d;
        }
        if (nArray == null) {
            nArray = m.b;
        }
        if (this.var_h_a.int_a() == -1) {
            return nArray;
        }
        Object object = this.var_h_a.var_j_a;
        this.a((j)object);
        var_boolean_d = true;
        int[] nArray2 = nArray;
        object = this;
        object = ((g)object).var_h_a;
        j j2 = ((h)object).var_j_a;
        int n2 = ((h)object).int_a();
        int n3 = ((h)object).int_b();
        j2.a(nArray2, n2, n3, 0, 0, 0);
        var_boolean_d = false;
        this.b(nArray);
        return nArray;
    }

    void void_j() {
        switch (this.x) {
            case 29: 
            case 36: {
                this.int_arr_a();
            }
        }
    }

    public void void_k() {
        g g2 = this;
        if (g2.boolean_d()) {
            int n2 = g2.int_c();
            int n3 = g2.int_b();
            if (n2 != 2) {
                try {
                    g2.var_h_a = new h(e.var_j_arr_arr_a[n2][n3], 0, 0);
                    g g3 = g2;
                    n3 = g2.var_short_arr_a[3];
                    g g4 = g3;
                    int n4 = -1;
                    g4 = g3;
                    g3.a(n3, n4, false);
                    g2.void_n();
                }
                catch (Exception exception) {
                    g2.var_h_a = null;
                }
            } else if (g2 instanceof n) {
                ((n)g2).void_O();
                g2.var_h_a = new h(e.var_d_a, 0, 0);
                g g5 = g2;
                n3 = g2.var_short_arr_a[3];
                g g6 = g5;
                int n5 = -1;
                g6 = g5;
                g5.a(n3, n5, false);
            }
        }
        g2 = this;
        int n6 = 0;
        switch (g2.x) {
            case 1: {
                if (g2.boolean_b(16)) break;
                n6 = 0x4000000;
                break;
            }
            case 19: {
                n6 = 65536;
                break;
            }
            case 8: {
                if (g2.boolean_b(16384)) break;
                n6 = 256;
                break;
            }
            case 7: {
                n6 = 0x40010000;
                break;
            }
            case 12: 
            case 26: 
            case 101: 
            case 102: 
            case 1001: {
                n6 = 32896;
                break;
            }
            case 13: 
            case 30: {
                n6 = 16;
                break;
            }
            case 21: {
                n6 = -2147483632;
                break;
            }
            case 22: {
                n6 = 65808;
                break;
            }
            case 9: 
            case 18: 
            case 20: 
            case 34: {
                n6 = -1073672176;
                break;
            }
            case 11: {
                n6 = -1073672176;
                break;
            }
            case 33: 
            case 35: {
                break;
            }
            case 3: 
            case 5: {
                n6 = -1073676272;
                break;
            }
            case 2: {
                n6 = -1073672176;
                break;
            }
            case 28: {
                n6 = 0x4001010;
                break;
            }
            case 31: {
                n6 = 0x4000010;
                break;
            }
            case 27: 
            case 32: {
                n6 = 0x40000000;
            }
        }
        g2.l(n6);
        this.void_j();
        this.void_l();
        if (this.boolean_b(0x4000000) && !this.boolean_b(8)) {
            this.a(true);
        }
        if (this.boolean_b(128)) {
            this.u = 25600;
        } else if (this.boolean_b(256)) {
            this.u = -25600;
        }
        if (this.boolean_b(48)) {
            this.int_arr_a();
        }
    }

    final void void_l() {
        this.void_a(this.s, this.t);
    }

    final void void_a(int n2, int n3) {
        super.void_a(n2, n3);
        if (this instanceof l) {
            l l2 = (l)this;
            l2.void_A();
            if (l2.var_boolean_e) {
                if (e.var_c_a != null && e.var_c_a.var_n_a != null && (l2 instanceof c || e.var_c_a.j != null && e.var_c_a.j.r == this.r)) {
                    e.var_c_a.var_n_a.u = l2.u;
                    e.var_c_a.V();
                }
                return;
            }
            if (e.var_c_a != null && e.var_c_a.var_n_a != null && (l2 instanceof c || e.var_c_a.j != null && e.var_c_a.j.r == this.r) && !e.var_c_a.var_n_a.boolean_d(e.var_c_a.var_n_a.s, e.var_c_a.var_n_a.t)) {
                e.var_c_a.var_n_a.u = l2.u;
                e.var_c_a.V();
            }
        }
        switch (this.x) {
            case 27: 
            case 30: 
            case 32: 
            case 33: 
            case 35: 
            case 37: {
                return;
            }
            case 5: {
                if (((l)this).var_int_e == 1006) break;
            }
            default: {
                if (this.boolean_c()) break;
                n2 = e.int_b((this.s < 0 ? -(-this.s >> 8) : this.s >> 8) / 30, (this.t < 0 ? -(-this.t >> 8) : this.t >> 8) / 30);
                this.var_byte_a = (byte)(n2 == 255 ? n2 : (n2 & 0xFF) >> 6);
                this.a(this, 33, 0, 0, n2);
            }
        }
    }

    boolean boolean_c() {
        switch (this.x) {
            case 8: {
                if (!this.boolean_b(16384)) break;
                return true;
            }
        }
        return false;
    }

    final void void_a(int n2) {
        int n3 = -1;
        this.a(n2, n3, false);
    }

    final void void_b(int n2, int n3) {
        this.a(n2, n3, false);
    }

    final void a(int n2, int n3, boolean bl) {
        if (this.var_h_a != null) {
            if (n2 < -1 || n2 >= this.var_h_a.int_d()) {
                n2 = -1;
            }
            this.var_h_a.var_int_c = this.w & 3;
            this.var_h_a.a(n2, n3, bl);
        }
    }

    boolean boolean_d() {
        return true;
    }

    static boolean boolean_e() {
        return e.boolean_b() && e.var_int_B == -1 && e.var_int_T == 1;
    }

    final void void_m() {
        if (e.var_boolean_m) {
            return;
        }
        if (this.var_h_a != null && this.boolean_b(1024)) {
            this.var_h_a.void_b(1);
        }
    }

    void void_n() {
    }

    final void d(Graphics graphics) {
        if (this.var_h_a != null) {
            if (e.var_int_T == 17) {
                if (!(this instanceof n) && this.x != 24 && this.x != 23 && this.x != 11 && this.x != 5 && this.x != 8) {
                    this.a(this.var_h_a.var_j_a);
                    if (this.boolean_b(0x8000000)) {
                        e.void_a(this.var_h_a);
                        return;
                    }
                    this.var_h_a.void_a();
                    return;
                }
            } else {
                this.a(this.var_h_a.var_j_a);
                if (this.boolean_b(0x8000000)) {
                    e.void_a(this.var_h_a);
                    return;
                }
                this.var_h_a.void_a();
            }
        }
    }

    static void a(h h2, int n2, int n3) {
        if (h2 != null) {
            h2.void_a(n2, n3);
            h2.void_a();
            if (e.var_boolean_m) {
                return;
            }
            h2.void_b(1);
        }
    }

    void a(j j2) {
    }

    final int int_a() {
        return this.int_a(this.var_h_a.int_a());
    }

    final int int_a(int n2) {
        return e.int_a(this.var_h_a.var_j_a, n2);
    }

    final int int_b() {
        short s = this.var_short_arr_a[2];
        if (this instanceof n) {
            if (s == 1) {
                return 12;
            }
            return 0;
        }
        return s;
    }

    final int int_c() {
        if (this instanceof n) {
            if (this.var_short_arr_a[2] == 1) {
                return 0;
            }
            return 2;
        }
        return this.var_short_arr_a[1];
    }

    final boolean boolean_f() {
        return e.boolean_a(this.var_int_arr_a);
    }

    final void a(boolean n2) {
        int n3;
        int n4;
        if (this.var_h_a == null) {
            return;
        }
        j j2 = this.var_h_a.var_j_a;
        if (this.var_h_a.int_c() < 0) {
            return;
        }
        if (j2.int_g(this.var_h_a.int_c()) < 1) {
            return;
        }
        int n5 = this.var_h_a.int_a();
        int n6 = j2.int_c(n5, 0);
        int n7 = j2.int_d(n5, 0);
        j2.a(n5, this.var_h_a.int_b(), 0, m.b, this.var_h_a.var_int_c);
        m.b[0] = this.s + (m.b[0] + n6 << 8);
        m.b[1] = this.t + (m.b[1] + n7 << 8);
        m.b[2] = m.b[0] + (m.b[2] << 8);
        m.b[3] = m.b[1] + (m.b[3] << 8);
        if (n2 != 0) {
            n2 = this.int_b();
            int n8 = this.int_c();
            switch (this.x) {
                case 13: 
                case 28: {
                    n4 = 21;
                    break;
                }
                default: {
                    n4 = 20;
                    if (n8 != 0 || n2 != 18) break;
                    n4 = 21;
                }
            }
            n3 = n4;
        } else {
            n3 = 0;
        }
        n4 = n3;
        m.a(m.b, n4);
    }

    final void void_a(int[] nArray) {
        int[] nArray2 = nArray;
        boolean bl = false;
        h h2 = this.var_h_a;
        j j2 = h2.var_j_a;
        int n2 = h2.int_a();
        int n3 = h2.int_b();
        j2.a(n2, n3, 0, nArray2, h2.var_int_c, true);
        nArray[0] = this.s + (nArray[0] << 8);
        nArray[1] = this.t + (nArray[1] << 8);
        nArray[2] = nArray[0] + (nArray[2] << 8);
        nArray[3] = nArray[1] + (nArray[3] << 8);
    }

    public void a(r r2) {
        super.a(r2);
        short s = (short)(((g)((Object)r3)).var_h_a == null ? -1 : ((g)((Object)r3)).var_h_a.int_a());
        r r3 = r2;
        r3.a(s, 2);
    }

    public void b(r r2) {
        super.b(r2);
        try {
            r r3 = r2;
            ((g)((Object)r3)).var_h_a.void_b((short)r3.int_a(2), -1);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void void_o() {
        j j2 = this.var_h_a.j_a();
        int n2 = this.var_h_a.int_a();
        int n3 = this.var_h_a.int_b();
        int n4 = j2.int_c(n2, 0);
        int n5 = j2.int_d(n2, 0);
        int n6 = this.var_h_a.var_int_c;
        if ((n6 & 1) != 0) {
            n4 = -n4;
        }
        if ((n6 & 2) != 0) {
            n5 = -n5;
        }
        h.a(0, j2, this.var_h_a.int_c(), (this.s < 0 ? -(-this.s >> 8) : this.s >> 8) + n4, (this.t < 0 ? -(-this.t >> 8) : this.t >> 8) + n5, j2.a(n2, n3, this.var_h_a.var_int_c));
    }

    final boolean boolean_g() {
        return this.var_short_arr_a[4] == 1;
    }

    static void void_p() {
        block5: for (int i2 = 0; i2 < var_int_a; ++i2) {
            switch (c[i2]) {
                case 1: {
                    int n2 = i2;
                    var_short_arr_d[n2] = (short)(var_short_arr_d[n2] + 5);
                    if (var_short_arr_d[i2] <= 255) continue block5;
                    g.var_short_arr_d[i2] = 255;
                    g.void_d(i2);
                    continue block5;
                }
                case 2: {
                    int n3 = i2;
                    var_short_arr_d[n3] = (short)(var_short_arr_d[n3] - 5);
                    if (var_short_arr_d[i2] >= 0) continue block5;
                    g.var_short_arr_d[i2] = 0;
                    g.void_d(i2);
                    continue block5;
                }
                case 3: {
                    int n4 = i2;
                    var_short_arr_d[n4] = (short)(var_short_arr_d[n4] - 5);
                    if (var_short_arr_d[i2] >= 0) continue block5;
                    g.var_short_arr_d[i2] = 0;
                    g.c[i2] = 1;
                }
            }
        }
    }

    private static int int_b(int n2) {
        for (int i2 = 0; i2 < var_int_a; ++i2) {
            if (b[i2] != n2) continue;
            return i2;
        }
        return -1;
    }

    static void void_c(int n2, int n3) {
        if (var_int_a > 9) {
            return;
        }
        m m2 = e.m_a(n2);
        if (!(m2 instanceof g)) {
            return;
        }
        m2.l(0x8000000);
        m2.k(8);
        g.b[g.var_int_a] = (short)n2;
        g.c[g.var_int_a] = (short)n3;
        g.var_short_arr_d[g.var_int_a] = (short)(n3 == 1 ? 0 : 255);
        ++var_int_a;
    }

    static void void_c(int n2) {
        n2 = g.int_b(n2);
        g.void_d(n2);
    }

    private static void void_d(int n2) {
        m m2;
        if (var_int_a < 1) {
            return;
        }
        if (c[n2] == 2 && (m2 = e.m_a(b[n2])) instanceof g) {
            m2.k(0x8000000);
            m2.f(false);
        }
        int n3 = var_int_a - 1;
        g.b[n2] = b[n3];
        g.c[n2] = c[n3];
        g.var_short_arr_d[n2] = var_short_arr_d[n3];
        --var_int_a;
    }

    static {
        var_boolean_d = false;
        b = new short[10];
        c = new short[10];
        var_short_arr_d = new short[10];
    }
}

