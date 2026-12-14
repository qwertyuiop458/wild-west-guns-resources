/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class d
extends j {
    int var_int_a;
    j[][] var_j_arr_arr_a;
    byte[] var_byte_arr_a;
    byte[] b;
    int[] var_int_arr_a;
    private byte var_byte_a;

    d() {
    }

    final void a(byte[] byArray, byte[] byArray2, byte by) {
        this.var_byte_arr_a = byArray;
        this.b = byArray2;
        this.var_byte_a = by;
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (this.int_b(n2) != 0) {
            super.a(graphics, n2, n3, n4, n5);
            return;
        }
        byte by = this.var_byte_arr_c[n2];
        if (by >= this.var_int_a) {
            return;
        }
        byte by2 = this.var_byte_arr_a[by];
        if (by2 < 0) {
            return;
        }
        j j2 = this.var_j_arr_arr_a[by][by2];
        if (j2 == null) {
            return;
        }
        j2.void_e(this.b[by]);
        j2.a(graphics, n2 -= this.var_int_arr_a[by], n3, n4, n5);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (g.var_boolean_d) {
            super.a(graphics, n2, n3, n4, n5, n6, n7);
            return;
        }
        if (e.var_boolean_z && n2 < e.var_javax_microedition_lcdui_Image_arr_arr_a[this.var_byte_a].length && e.var_boolean_arr_arr_a[this.var_byte_a][n2]) {
            int n8 = (n5 & 1) != 0 ? -(this.int_e(n2) + this.int_c(n2)) : this.int_e(n2);
            if (n5 == 0) {
                if (e.var_int_I != 3) return;
                p.a(e.var_javax_microedition_lcdui_Image_arr_arr_a[this.var_byte_a][n2], n3 + n8, n4 + this.int_f(n2), 20);
                return;
            }
            p.a(e.var_javax_microedition_lcdui_Image_arr_arr_a[this.var_byte_a][n2], 0, 0, this.int_c(n2), this.int_d(n2), j.var_int_arr_c[n5 & 7], n3 + n8, n4 + this.int_f(n2), 20);
            return;
        }
        super.a(graphics, n2, n3, n4, n5, n6, n7);
    }
}

