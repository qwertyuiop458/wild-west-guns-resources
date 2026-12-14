/*
 * Decompiled with CFR 0.152.
 */
final class r {
    byte[] var_byte_arr_a;
    int var_int_a;
    private boolean var_boolean_a;

    public r(byte[] byArray) {
        this(byArray, true);
    }

    public r(byte[] byArray, boolean bl) {
        this.var_byte_arr_a = byArray;
        this.var_int_a = 0;
        this.var_boolean_a = bl;
    }

    public final void void_a(int n2) {
        this.var_int_a += n2;
    }

    public final int int_a() {
        return this.var_byte_arr_a[this.var_int_a++] & 0xFF;
    }

    public final int int_a(int n2) {
        int n3 = n2;
        int n4 = 0;
        while (n3-- > 0) {
            n4 |= this.int_a() << ((this.var_boolean_a ? n3 : n2 - 1 - n3) << 3);
        }
        return n4;
    }

    public final void a(byte by) {
        this.var_byte_arr_a[this.var_int_a++] = by;
    }

    public final void a(int n2, int n3) {
        int n4 = n3;
        while (n4-- > 0) {
            this.a((byte)(n2 >> ((this.var_boolean_a ? n4 : n3 - 1 - n4) << 3)));
        }
    }

    public final boolean boolean_a() {
        return this.var_byte_arr_a == null || this.var_int_a >= this.var_byte_arr_a.length;
    }
}

