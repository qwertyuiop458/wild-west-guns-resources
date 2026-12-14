/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class k {
    public int var_int_a;
    public int b;
    public int c;
    public int d;
    public int e;
    private int g;
    private int h;
    public int f;
    public boolean var_boolean_a;

    k(int n2, int n3, int n4, int n5, int n6) {
        this.var_int_a = n2;
        this.b = n3;
        this.c = n5;
        this.d = n4;
        this.e = n6;
        this.f = -1;
        this.var_boolean_a = false;
    }

    k(j j2, int n2, int n3, int n4, int n5) {
        int[] nArray = new int[4];
        if (j2.int_g(n4) > 0) {
            j2.a(n4, 0, nArray, 0);
            this.var_int_a = n2 + nArray[0];
            this.b = n3 + nArray[1];
            this.d = nArray[2];
            this.c = nArray[3];
        } else {
            j2.a(nArray, n4, n2, n3, 0);
            this.var_int_a = nArray[0];
            this.b = nArray[1];
            this.d = nArray[2] - nArray[0];
            this.c = nArray[3] - nArray[1];
        }
        this.g = n2;
        this.h = n3;
        this.f = n4;
        this.e = n5;
        this.var_boolean_a = false;
    }

    public final boolean a(int n2, int n3) {
        return n2 > this.var_int_a && n2 < this.var_int_a + this.d && n3 > this.b && n3 < this.b + this.c;
    }

    public final void a(Graphics graphics, j j2, boolean bl) {
        if (j2 == null || this.f == -1) {
            return;
        }
        if (!this.var_boolean_a) {
            j2.b(graphics, this.f, this.g, this.h, 0);
        } else {
            j2.b(graphics, this.f + 1, this.g, this.h, 0);
        }
        if (bl) {
            e.var_j_arr_a[1].void_e(0);
            if (this.var_boolean_a) {
                e.var_j_arr_a[1].void_e(1);
            }
            e.var_j_arr_a[1].a(graphics, e.java_lang_String_a(this.e), this.g, this.h, 3);
        }
    }
}

