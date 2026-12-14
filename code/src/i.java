/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class i
extends m {
    int var_int_a = -1;
    int var_int_b = 0;
    int var_int_c = 0;
    private int f = 0;
    private boolean var_boolean_b = false;
    private boolean var_boolean_c = false;
    private int g = -1;
    private int h;
    m var_m_a = null;
    static int d = 0;
    static boolean var_boolean_a;
    private int i = -1;
    static String var_java_lang_String_a;
    static int e;
    static l var_l_a;
    static i var_i_a;

    private void n() {
        this.var_int_b = 0;
        this.var_int_c = 0;
        this.var_boolean_b = false;
        this.var_boolean_c = false;
        this.h = 0;
    }

    final void void_a(m m2) {
        if (m2 == null) {
            this.var_m_a = null;
            return;
        }
        this.var_m_a = m2;
    }

    final void void_a() {
        short s = 0;
        switch (this.var_short_arr_a[1]) {
            case 0: 
            case 23: {
                short s2 = this.var_boolean_b;
                break;
            }
            case 9: {
                short s2 = this.var_boolean_c;
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 5: {
                i i2 = this;
                s = i2.var_int_b >= i2.var_short_arr_a[9] ? (short)1 : 0;
                break;
            }
            case 4: {
                s = this.var_int_c >= this.var_short_arr_a[11] ? (short)1 : 0;
                break;
            }
            case 14: {
                s = this.var_short_arr_a[24];
                n n2 = (n)i.l_a(s);
                s = (short)((n2 != null ? n2.boolean_F() : 0) ? 1 : 0);
                break;
            }
            case 7: {
                short s2 = this.d();
                break;
            }
            case 17: {
                short s2 = this.e();
                break;
            }
            case 10: {
                s = this.e() || !this.d() ? (short)1 : 0;
                break;
            }
            case 19: {
                l l2 = e.var_c_a.j;
                s = this.var_boolean_b && l2 != null && l2.r == this.var_short_arr_a[24] ? (short)1 : 0;
                break;
            }
            case 18: 
            case 20: {
                break;
            }
            case 24: {
                short s2 = s = this.var_int_b >= this.var_short_arr_a[9] && this.var_int_c >= this.var_short_arr_a[11] ? (short)1 : 0;
            }
        }
        if (s != 0) {
            this.void_b(1007);
        }
    }

    /*
     * Unable to fully structure code
     */
    final void void_a(int var1_1) {
        if (this.var_int_a != 2) {
            return;
        }
        var2_3 = false;
        switch (this.var_short_arr_a[23]) {
            case 1: {
                var1_1 = this.var_short_arr_a[4];
                if (var1_1 <= 0 || var1_1 > this.int_a()) break;
                ** GOTO lbl18
            }
            case 0: {
                if (!this.boolean_c()) break;
                ** GOTO lbl18
            }
            case 2: {
                var1_2 = i.l_a(this.var_short_arr_a[24]);
                if (var1_2 == null || (var1_2 = var1_2.l_a()) == null || var1_2.var_short_b > 0) break;
                ** GOTO lbl18
            }
            case 3: {
                if (var1_1 != 1011 && !this.boolean_c()) break;
lbl18:
                // 4 sources

                var2_3 = true;
            }
        }
        if (var2_3) {
            this.void_b(1009);
        }
    }

    private boolean boolean_c() {
        l l2 = i.l_a(this.var_short_arr_a[24]);
        if (l2 == null) {
            return true;
        }
        switch (this.var_short_arr_a[1]) {
            case 14: {
                if (((n)l2).j == null) break;
                return !e.var_c_a.b((m)l2, (int)this.var_short_arr_a[26]);
            }
            default: {
                return !e.var_c_a.b((m)l2, (int)this.var_short_arr_a[26]);
            }
        }
        return false;
    }

    private boolean d() {
        m m2 = i.l_a(m2.var_short_arr_a[24]);
        if (m2 == null) {
            return false;
        }
        return ((l)m2).boolean_p();
    }

    final int int_a() {
        return (e.var_int_r - this.h) / a.e;
    }

    private boolean e() {
        m m2 = i.l_b(m2.var_short_arr_a[24]);
        if (m2 instanceof n && (m2 = (n)m2) != null) {
            return ((n)m2).boolean_H();
        }
        return false;
    }

    static void void_a(i i2) {
        if (i2 != null) {
            int n2 = 6;
            i i3 = i2;
            i2.var_int_a = 6;
            i3.void_b(1016);
        }
    }

    final void void_b(int n2) {
        super.void_b(n2);
        switch (n2) {
            case 1000: {
                if (this.b()) {
                    this.var_int_a = 1;
                    e.var_int_O = m.int_f(this.g);
                    e.var_int_P = m.int_g(this.g);
                    if (this.var_short_arr_a[1] == 6) {
                        e.var_boolean_c = true;
                    }
                    this.void_a(e.var_java_util_Vector_b, (int)this.var_short_arr_a[5]);
                    this.q();
                    e.var_boolean_s = false;
                    e.void_g(this.var_short_arr_a[20]);
                }
                return;
            }
            case 1001: {
                this.c_();
                return;
            }
            case 1020: {
                n n3;
                if (this.var_short_arr_a[1] != 26 || (n3 = (n)i.l_b(this.var_short_arr_a[24])) == null || n3.var_short_b > n3.var_short_c * this.var_short_arr_a[29] / 100 || n3.var_short_b <= 0) break;
                this.void_b(1007);
                return;
            }
            case 1019: {
                if (this.var_short_arr_a[1] != 25) break;
                this.void_b(1007);
                return;
            }
            case 1003: {
                if (this.var_int_a == 1) {
                    this.void_b(1001);
                }
                return;
            }
            case 1002: {
                this.void_f();
                return;
            }
            case 1004: {
                this.void_c();
                return;
            }
            case 1013: {
                if (this.var_short_arr_a[1] != 6 && this.var_short_arr_a[1] != 14 && this.var_short_arr_a[1] != 11) break;
                this.p();
                return;
            }
            case 1007: {
                this.p();
                return;
            }
            case 1008: {
                this.j();
                return;
            }
            case 1018: {
                this.void_a(n2);
                return;
            }
            case 1010: 
            case 1011: 
            case 1012: {
                this.void_a(n2);
                return;
            }
            case 1009: {
                this.o();
                return;
            }
            case 1015: {
                c.void_b();
                this.void_a();
                return;
            }
            case 1017: {
                return;
            }
            case 1016: {
                e.void_n();
                this.q();
                this.a(e.var_java_util_Vector_b, true);
            }
        }
    }

    private void o() {
        this.var_int_a = 5;
        var_boolean_a = false;
        this.q();
        this.a(e.var_java_util_Vector_b, false);
        if (this.var_short_arr_a[1] == 25) {
            e.o();
        }
        e.o();
        if (this.var_short_arr_a[22] != 2) {
            e.void_n();
        }
        if (this.var_short_arr_a[18] > 0) {
            e.var_int_O = m.int_f(this.g);
            e.var_int_P = m.int_g(this.g);
            e.void_g(this.var_short_arr_a[18]);
        }
        if (this.var_short_arr_a[22] != -1) {
            e.var_i_arr_b[this.var_short_arr_a[22]] = null;
        }
        if (!i.boolean_f()) {
            i.b(true);
        }
        this.n();
        if (this.var_short_arr_a[22] == 2) {
            m.y = 0;
            this.var_int_a = -1;
            return;
        }
        e.void_a(7, false);
        if (e.var_c_a.j != null) {
            e.var_c_a.j.var_int_g = 0;
            e.var_c_a.void_Q();
        }
        e.void_b(1);
    }

    final void b(m m2) {
        if (this.var_short_arr_a[24] == m2.r && ((n)m2).var_short_arr_a[5] == 2 && (this.var_short_arr_a[1] == 7 || this.var_short_arr_a[1] == 4)) {
            this.void_b(1007);
        }
    }

    final void void_c() {
        switch (this.var_int_a) {
            case 3: {
                this.void_b(1008);
                return;
            }
            case 2: {
                if (this.var_short_arr_a[1] != 19) break;
                this.var_boolean_b = true;
                this.void_a();
            }
        }
    }

    final void void_f() {
        if (this.var_int_a == 2) {
            switch (this.var_short_arr_a[1]) {
                case 0: 
                case 23: {
                    this.var_boolean_b = true;
                    this.void_a();
                    return;
                }
                case 22: {
                    if (this.f <= this.var_short_arr_a[4]) {
                        this.p();
                        return;
                    }
                    this.o();
                }
            }
        }
    }

    final void g() {
        if (this.var_short_arr_a[1] == 9 && c.var_int_b >= 10) {
            this.var_boolean_c = true;
            this.void_b(1015);
        }
    }

    final void a(l l2) {
        e.var_boolean_u = true;
        e.var_int_R = e.var_int_S;
        ++this.var_int_b;
        this.c(l2);
        this.void_a();
    }

    final void h() {
        ++this.f;
    }

    final void b(l l2) {
        boolean bl = l2.r == this.var_short_arr_a[24];
        switch (this.var_short_arr_a[1]) {
            case 4: 
            case 24: {
                if (l2.var_short_d != this.r && (l2.var_i_a != this || l2.x != 18)) break;
                ++this.var_int_c;
                this.c(l2);
                this.void_a();
                return;
            }
            case 17: {
                if (!bl) break;
                this.void_b(1009);
                return;
            }
            case 10: {
                if (!bl) break;
                this.void_b(1007);
                return;
            }
            default: {
                if (!bl) break;
                this.void_a(1011);
            }
        }
    }

    final void i() {
        if (e.var_int_W <= 0) {
            l l2 = i.l_a(this.var_short_arr_a[24]);
            if (l2 instanceof n) {
                l2.void_t();
            }
            this.void_b(1007);
            return;
        }
        e.var_c_a.void_t();
        this.void_b(1009);
    }

    private void p() {
        this.var_int_a = 3;
        var_boolean_a = false;
        this.q();
        short s = this.var_short_arr_a[24];
        Vector vector = e.var_java_util_Vector_b;
        i i2 = this;
        i2.a(vector, e.m_a(s), false);
        e.b((int)this.var_short_arr_a[13], 8, false);
        if (this.var_short_arr_a[13] <= 0) {
            this.void_b(1008);
        }
    }

    private static boolean boolean_f() {
        for (int i2 = 0; i2 < e.var_i_arr_b.length; ++i2) {
            if (e.var_i_arr_b[i2] == null) continue;
            return true;
        }
        return false;
    }

    final void j() {
        switch (this.var_short_arr_a[1]) {
            case 1: 
            case 24: {
                var_l_a = null;
                var_i_a = null;
            }
        }
        if (this.var_short_arr_a[22] != 2) {
            e.void_n();
        }
        var_boolean_a = false;
        this.var_int_a = 4;
        if (this.var_short_arr_a[22] == 1) {
            ++d;
        } else if (this.var_short_arr_a[22] == 2) {
            m.y = 0;
            this.var_int_a = -1;
        }
        if (this.var_short_arr_a[22] != -1) {
            e.var_i_arr_b[this.var_short_arr_a[22]] = null;
        }
        if (!i.boolean_f()) {
            i.b(true);
        }
        this.q();
        this.a(e.var_java_util_Vector_b, false);
        if (this.var_short_arr_a[1] == 18 && e.var_int_V > 0) {
            e.var_boolean_r = true;
            e.var_int_K = 2;
            e.var_int_J = 3 * e.var_int_V - 1;
        }
        e.void_g(this.var_short_arr_a[19]);
        this.n();
        if (this.var_short_arr_a[16] > 0 || this.var_short_arr_a[14] > 0) {
            int n2;
            i i2 = this;
            int n3 = 1;
            if (i2.var_short_arr_a[1] == 10 && !i2.e()) {
                n3 = 2;
            }
            if ((n2 = i2.var_short_arr_a[16] / n3) > 0) {
                e = n2;
                e.var_int_F += e;
                e.var_boolean_h = true;
            }
            if (this.var_short_arr_a[22] == 2) {
                e.void_l();
            }
        }
        e.var_boolean_b = true;
    }

    final void c_() {
        boolean bl;
        Object object;
        Object object2 = this;
        int n2 = ((m)object2).var_short_arr_a[22];
        if (n2 != -1) {
            object = e.var_i_arr_b;
            for (int i2 = 0; i2 < ((i[])object).length; ++i2) {
                if (n2 != i2 || !i.boolean_a(object[i2])) continue;
                bl = true;
                break;
            }
        } else {
            bl = false;
        }
        if (bl) {
            return;
        }
        i.b(false);
        if (this.var_short_arr_a[22] != -1) {
            e.var_i_arr_b[this.var_short_arr_a[22]] = this;
        }
        if (e.var_java_util_Vector_e.contains(this)) {
            e.var_java_util_Vector_e.removeElement(this);
        }
        this.var_int_a = 2;
        this.var_int_b = 0;
        this.var_int_c = 0;
        this.f = 0;
        this.var_boolean_b = false;
        this.var_boolean_c = false;
        switch (this.var_short_arr_a[1]) {
            case 0: 
            case 23: {
                break;
            }
            case 9: {
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 24: {
                if (this.var_short_arr_a[1] != 1) break;
                var_i_a = this;
                break;
            }
            case 22: {
                break;
            }
            case 4: {
                break;
            }
            case 6: {
                e.var_boolean_c = true;
                e.var_boolean_w = true;
                if (e.var_boolean_x) break;
                e.var_boolean_x = true;
                e.var_int_aa = 30;
            }
        }
        this.h = e.var_int_r = 0;
        e.var_int_O = m.int_f(this.g);
        e.var_int_P = m.int_g(this.g);
        if (this.var_short_arr_a[22] != 2) {
            object2 = e.var_java_util_Vector_e;
            n2 = ((Vector)object2).size();
            for (int i3 = n2 - 1; i3 >= 0; --i3) {
                i i4 = (i)((Vector)object2).elementAt(i3);
                i.void_a(i4);
            }
        }
        if (e.var_i_arr_b[2] != null && this != e.var_i_arr_b[2]) {
            e.var_i_arr_b[2].void_b(1009);
            e.var_i_arr_b[2] = null;
        }
        if (this.var_short_arr_a[22] == 2) {
            this.i = 2;
        }
        object2 = this;
        for (n2 = 0; n2 < e.var_int_v; ++n2) {
            if (e.var_i_arr_a[n2] == null || e.var_i_arr_a[n2].var_short_arr_a[22] != 2 || object2 == e.var_i_arr_a[n2] || e.var_i_arr_a[n2].var_int_a == 2) continue;
            object = e.var_i_arr_a[n2];
            if (object.var_short_arr_a[22] != 2 || object.i <= 0) continue;
            --object.i;
        }
        this.void_a(e.var_java_util_Vector_b, (int)this.var_short_arr_a[12]);
        this.void_a(e.var_java_util_Vector_b, (int)this.var_short_arr_a[13]);
        this.void_a(e.var_java_util_Vector_b, (int)this.var_short_arr_a[24]);
        this.q();
        this.void_a();
        e.void_g(this.var_short_arr_a[17]);
        e.var_boolean_k = true;
    }

    final void l() {
        this.void_b(1007);
    }

    final void m() {
        Object object = new short[]{((m)object).var_short_arr_a[12], ((m)object).var_short_arr_a[24]};
        for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
            m m2 = e.m_a((int)object[i2]);
            if (m2 == null || m2.r == 1839 && e.var_int_q == 0) continue;
            m2.f(true);
            m2.e(false);
        }
    }

    public static i i_a(int n2) {
        return (i)e.m_a((m[])e.var_i_arr_a, e.var_int_v, n2);
    }

    private static void b(boolean bl) {
        if (bl) {
            if (f.int_a() > 0) {
                e.a((m)e.var_l_e, 8, false);
                return;
            }
        } else {
            e.a((m)e.var_l_e, 8, true);
        }
    }

    final boolean boolean_a() {
        if (this.var_short_arr_a[26] > 0) {
            l l2 = i.l_a(this.var_short_arr_a[24]);
            if (l2 == null) {
                return false;
            }
            if (m.int_a((m)e.var_c_a, l2) >> 8 > this.var_short_arr_a[26] * 30 - 200) {
                return true;
            }
        }
        return false;
    }

    public static void b(int n2, int n3) {
        i i2 = i.i_a(n3);
        if (i2 != null) {
            e.void_a(n2, (int)i2.var_short_arr_a[3], n3);
        }
    }

    public static void c(int n2, int n3) {
        i i2 = i.i_a(n3);
        if (i2 != null && i2.b()) {
            if (m.m_a(n2) != null) {
                i2.g = n2;
            }
            if (i2.var_int_a != -1 && i2.var_int_a != 1) {
                return;
            }
            i2.void_b(1001);
        }
    }

    final boolean b() {
        boolean bl = false;
        if (e.var_boolean_q) {
            return true;
        }
        if (this.var_short_arr_a[22] == 2 && this.i > 0) {
            return false;
        }
        new StringBuffer().append("check SECONDARY_TASK_FINISH_TOTAL: ").append(this.var_short_arr_a[28]).append(", current = ").append(d);
        bl = true & this.var_short_arr_a[28] <= d;
        switch (this.var_short_arr_a[21]) {
            case 1: {
                bl &= e.var_c_a.j != null;
                break;
            }
            case 0: {
                new StringBuffer().append("check REQUIRED_LEVEL: ").append(this.var_short_arr_a[7]).append(", current = ").append(e.var_int_q);
                bl &= this.var_short_arr_a[7] <= e.var_int_q;
                break;
            }
            case 3: {
                bl &= this.var_short_arr_a[27] < c.var_int_b;
            }
        }
        if (bl && (this = i.i_a(this.var_short_arr_a[6])) != null) {
            bl &= this.var_int_a == 4;
        }
        return bl;
    }

    private void void_a(Vector vector, int n2) {
        this.a(vector, e.m_a(n2));
    }

    final void a(Vector object, m m2) {
        if (m2 instanceof l) {
            new StringBuffer().append("AddToTaskActorList: ").append(m2.r);
            m2 = (l)m2;
            if (((l)m2).var_i_a != m3) {
                ((l)m2).var_byte_b = (byte)(((l)m2).var_byte_b + 1);
            }
            if (!((Vector)object).contains(m2)) {
                ((Vector)object).addElement(m2);
            }
            object = m3;
            if (((m)object).var_short_arr_a[22] == 2) {
                ((l)m2).void_k();
            }
            i i2 = m3;
            m m3 = m2;
            object = i2;
            new StringBuffer().append("OnActorBeAdded: ").append(m3.r);
            ((l)m3).var_i_a = object;
            switch (((m)object).var_short_arr_a[1]) {
                case 20: {
                    if (m3.r != ((m)object).var_short_arr_a[24]) break;
                    m3.k(4096);
                    if (!(m3 instanceof n)) break;
                    object = (n)m3;
                    ((n)m3).var_boolean_f = false;
                    break;
                }
                case 23: {
                    e.a(m3, 1);
                }
            }
            m3.l(0x10000000);
            if (!((g)m3).boolean_f()) {
                m3.void_H();
            }
        }
    }

    private void a(Vector vector, boolean bl) {
        for (int i2 = vector.size() - 1; i2 >= 0; --i2) {
            l l2 = (l)vector.elementAt(i2);
            if (l2.var_i_a != this) continue;
            this.a(vector, l2, bl);
        }
    }

    private void a(Vector vector, m m2, boolean bl) {
        if (m2 instanceof l) {
            m2 = (l)m2;
            new StringBuffer().append("OnActorBeRemoved: ").append(m2.r);
            switch (this.var_short_arr_a[1]) {
                case 20: {
                    if (m2.r != this.var_short_arr_a[24] || m2.x != 9) break;
                    m2.l(4096);
                    break;
                }
                case 23: {
                    if (m2.r == this.var_short_arr_a[5] || m2.r == this.var_short_arr_a[12] || m2.r == this.var_short_arr_a[13]) break;
                    e.a(m2, 0);
                }
            }
            if (this.var_m_a == m2) {
                this.var_m_a = null;
            }
            if ((((l)m2).var_byte_b = (byte)(((l)m2).var_byte_b - 1)) <= 0) {
                ((l)m2).var_byte_b = 0;
                if (!bl) {
                    ((l)m2).var_i_a = null;
                }
                vector.removeElement(m2);
                if (!bl) {
                    m2.k(0x10000000);
                }
            }
        }
    }

    private static l l_b(int n2) {
        for (int i2 = 0; i2 < e.var_java_util_Vector_b.size(); ++i2) {
            l l2 = (l)e.var_java_util_Vector_b.elementAt(i2);
            if (l2 == null || n2 != l2.r) continue;
            return l2;
        }
        return null;
    }

    public static l l_a(int n2) {
        Vector vector = e.var_java_util_Vector_b;
        int n3 = vector.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            m m2 = (m)vector.elementAt(i2);
            if (m2.r != n2) continue;
            return (l)m2;
        }
        return null;
    }

    private void q() {
        switch (this.var_int_a) {
            case 1: {
                i i2 = this;
                l l2 = i.l_a(i2.var_short_arr_a[5]);
                i2.void_a((m)l2);
                i.a(l2, 29);
                return;
            }
            case 2: {
                Object object = e.var_java_util_Vector_b;
                i i3 = this;
                m[] mArray = e.var_m_arr_a;
                int n2 = e.var_int_t;
                for (int i4 = 0; i4 < n2; ++i4) {
                    m m2 = mArray[i4];
                    if (!(m2 instanceof l)) continue;
                    m2 = (l)m2;
                    boolean bl = false;
                    switch (i3.var_short_arr_a[1]) {
                        case 1: {
                            if (m2.x != 7) break;
                            bl = m2.var_short_arr_a[3] == i3.var_short_arr_a[8] && m2.var_short_arr_a[4] == i3.r;
                            break;
                        }
                        case 4: 
                        case 23: {
                            bl = ((l)m2).var_short_d == i3.r;
                            break;
                        }
                        case 24: {
                            boolean bl2 = bl = m2.x == 7 && m2.var_short_arr_a[3] == i3.var_short_arr_a[8] || ((l)m2).var_short_d == i3.r;
                        }
                    }
                    if (!bl) continue;
                    i3.a((Vector)object, m2);
                }
                i3 = this;
                switch (i3.var_short_arr_a[1]) {
                    case 1: 
                    case 4: 
                    case 24: {
                        i3.c((l)null);
                        break;
                    }
                    case 0: 
                    case 23: {
                        object = i.l_a(i3.var_short_arr_a[12]);
                        i3.void_a((m)object);
                        i.a((l)object, 31);
                        break;
                    }
                    case 9: 
                    case 10: 
                    case 17: 
                    case 19: 
                    case 20: {
                        i3.void_a((m)i.l_a(i3.var_short_arr_a[24]));
                    }
                }
                i.a(i.l_a(i3.var_short_arr_a[5]), -1);
                i.a(i.l_a(i3.var_short_arr_a[13]), 30);
                return;
            }
            case 3: {
                i i5 = this;
                l l3 = i.l_a(i5.var_short_arr_a[13]);
                i5.void_a((m)l3);
                i.a(i.l_a(i5.var_short_arr_a[24]), -1);
                i.a(i.l_a(i5.var_short_arr_a[5]), -1);
                i.a(i.l_a(i5.var_short_arr_a[12]), -1);
                i.a(l3, 31);
                return;
            }
            case 4: 
            case 5: {
                i i6 = this;
                i.a(i.l_a(i6.var_short_arr_a[24]), -1);
                i.a(i.l_a(i6.var_short_arr_a[5]), -1);
                i.a(i.l_a(i6.var_short_arr_a[12]), -1);
                i.a(i.l_a(i6.var_short_arr_a[13]), -1);
                return;
            }
            case 6: {
                i i7 = this;
                i.a(i.l_a(i7.var_short_arr_a[5]), -1);
            }
        }
    }

    private l l_a(Vector vector, int n2) {
        l l2 = null;
        for (int i2 = vector.size() - 1; i2 >= 0; --i2) {
            l l3 = (l)vector.elementAt(i2);
            if (l3.var_i_a != this || l3.x != n2) continue;
            if (l2 == null) {
                l2 = l3;
                continue;
            }
            if (!e.var_c_a.boolean_a((m)l3, l2)) continue;
            l2 = l3;
        }
        return l2;
    }

    private void c(l l2) {
        this.a(e.var_java_util_Vector_b, l2, false);
        if (this.var_int_a == 3) {
            return;
        }
        switch (this.var_short_arr_a[1]) {
            case 1: {
                this.void_a((m)this.l_a(e.var_java_util_Vector_b, 7));
                return;
            }
            case 4: {
                short s = this.var_short_arr_a[10];
                this.void_a((m)this.l_a(e.var_java_util_Vector_b, e.int_b(s)));
                return;
            }
            case 24: {
                l2 = this.l_a(e.var_java_util_Vector_b, 7);
                if (l2 != null) {
                    this.void_a((m)l2);
                    return;
                }
                short s = this.var_short_arr_a[10];
                this.void_a((m)this.l_a(e.var_java_util_Vector_b, e.int_b(s)));
            }
        }
    }

    private static void a(l l2, int n2) {
        if (l2 instanceof n) {
            n n3 = (n)l2;
            if (n2 > -1) {
                h h2 = n3.var_h_e;
                j j2 = e.var_j_arr_arr_a[1][4];
                if (h2 == null || h2.var_j_a != j2) {
                    n3.var_h_e = new h(j2, 0, 0);
                }
                n3.var_h_e.void_b(n2, -1);
            } else {
                n3.var_h_e = null;
            }
        }
        if (l2 != null && l2.x == 19) {
            if (30 == n2 || n2 == -1) {
                l2.l(8);
                return;
            }
            if (n2 > -1) {
                l2.k(8);
            }
        }
    }

    static boolean boolean_a(i i2) {
        return i2 != null && i2.var_int_a == 2;
    }

    static boolean a(i i2, int n2, int n3) {
        return i.boolean_a(i2) && i2.var_short_arr_a[n2] == n3;
    }

    final l l_a() {
        if (this.var_m_a != null && this.var_m_a.x == 7 && var_l_a == null) {
            if (this.var_m_a.var_short_arr_a[2] == 13) {
                return null;
            }
            var_l_a = (l)e.m_a(this.var_m_a);
        }
        return var_l_a;
    }

    public final void a(r r2) {
        int n2 = ((i)((Object)r3)).var_int_a;
        r r3 = r2;
        r3.a(n2, 4);
    }

    public final void b(r r2) {
        i i2 = r3;
        r r3 = r2;
        i2.var_int_a = r3.int_a(4);
    }

    static {
        var_boolean_a = false;
        var_java_lang_String_a = "";
        e = 0;
        var_l_a = null;
        var_i_a = null;
    }
}

