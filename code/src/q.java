/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class q {
    private static j var_j_a;
    private int var_int_a = 0;
    private Image var_javax_microedition_lcdui_Image_a;
    private Image[] var_javax_microedition_lcdui_Image_arr_a;
    private String var_java_lang_String_a;
    private int var_int_b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean var_boolean_a;
    private boolean var_boolean_b;
    private short[] var_short_arr_a;
    private int l;
    private int m;
    private Graphics var_javax_microedition_lcdui_Graphics_a;

    public final void a(String string, int n2, int n3, int n4, int n5, int n6, j j2, boolean bl, boolean bl2) {
        this.var_java_lang_String_a = string;
        this.var_int_b = n2;
        this.c = 50;
        this.d = 25;
        this.e = n5;
        this.f = 325;
        var_j_a = j2;
        this.k = 0;
        this.var_boolean_a = true;
        this.var_boolean_b = false;
        this.var_short_arr_a = var_j_a.a(this.var_java_lang_String_a, this.e, 0);
        this.var_int_a = this.var_short_arr_a[0];
        this.g = (this.f + this.d / 2) / this.d;
        this.h = this.g + 1;
        this.i = this.h * this.d;
        this.a();
        if (!this.var_boolean_b) {
            this.var_javax_microedition_lcdui_Image_a = Image.createImage((int)this.e, (int)this.i);
            this.var_javax_microedition_lcdui_Graphics_a = this.var_javax_microedition_lcdui_Image_a.getGraphics();
            this.var_javax_microedition_lcdui_Graphics_a.setColor(0);
            this.var_javax_microedition_lcdui_Graphics_a.fillRect(0, 0, this.e, this.i);
            return;
        }
        this.var_javax_microedition_lcdui_Image_arr_a = new Image[this.h];
        for (int i2 = 0; i2 < this.h; ++i2) {
            this.b(i2);
        }
    }

    public final void a(int n2) {
        this.m += n2;
        if (this.m < 0) {
            this.m = this.var_boolean_a ? 0 : 0;
        } else if (this.m > (this.var_int_a + this.g) * this.d) {
            if (this.var_boolean_a) {
                this.a();
            } else {
                this.m = (this.var_int_a + this.g) * this.d;
            }
        }
        n2 = this.m / this.d;
        this.j = n2 % this.h;
        if (n2 > this.l) {
            if (n2 < this.var_int_a && n2 >= 0) {
                this.a(n2, this.j);
            } else {
                this.b(this.j);
            }
        } else if (n2 < this.l) {
            if (n2 >= this.h - 1 && n2 <= this.var_int_a + this.h) {
                this.a(n2 - this.h + 1, (this.j + 1) % this.h);
            } else {
                this.b((this.j + 1) % this.h);
            }
        }
        this.l = n2;
    }

    public final void a(Graphics graphics) {
        int n2;
        int n3 = this.m % this.d;
        graphics.setClip(this.var_int_b, this.c, this.e, this.f);
        if (!this.var_boolean_b) {
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_a, this.var_int_b, this.c + this.f - this.j * this.d - n3, 0);
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_a, this.var_int_b, this.c + this.f - this.i - this.j * this.d - n3, 0);
            return;
        }
        for (n2 = 0; n2 <= this.j; ++n2) {
            if (this.var_javax_microedition_lcdui_Image_arr_a[n2] == null) continue;
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_arr_a[n2], this.var_int_b, this.c + this.f + (n2 - this.j) * this.d - n3, 0);
        }
        for (n2 = this.j + 1; n2 < this.h; ++n2) {
            if (this.var_javax_microedition_lcdui_Image_arr_a[n2] == null) continue;
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_arr_a[n2], this.var_int_b, this.c + this.f - this.i + (n2 - this.j) * this.d - n3, 0);
        }
    }

    private void a(int n2, int n3) {
        this.b(n3);
        if (!this.var_boolean_b) {
            var_j_a.a(this.var_javax_microedition_lcdui_Graphics_a, this.var_java_lang_String_a, this.var_short_arr_a, this.e / 2, n3 * this.d, n2, 1, 17);
            return;
        }
        Image image = Image.createImage((int)this.e, (int)this.d);
        Graphics graphics = image.getGraphics();
        graphics.setColor(0);
        graphics.fillRect(0, 0, this.e, this.d);
        var_j_a.a(graphics, this.var_java_lang_String_a, this.var_short_arr_a, this.e / 2, this.d / 2, n2, 1, 3);
        int[] nArray = new int[this.e * this.d];
        image.getRGB(nArray, 0, this.e, 0, 0, this.e, this.d);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if ((nArray[i2] & 0xFFFFFF) != 0) continue;
            nArray[i2] = 0;
        }
        this.var_javax_microedition_lcdui_Image_arr_a[n3] = Image.createRGBImage((int[])nArray, (int)this.e, (int)this.d, (boolean)true);
    }

    private void b(int n2) {
        if (!this.var_boolean_b) {
            this.var_javax_microedition_lcdui_Graphics_a.setColor(0);
            this.var_javax_microedition_lcdui_Graphics_a.fillRect(0, n2 * this.d, this.e, this.d);
            return;
        }
        this.var_javax_microedition_lcdui_Image_arr_a[n2] = null;
    }

    private void a() {
        if (this.var_javax_microedition_lcdui_Graphics_a != null) {
            this.var_javax_microedition_lcdui_Graphics_a.setColor(0);
            this.var_javax_microedition_lcdui_Graphics_a.fillRect(0, 0, this.e, this.i);
        }
        this.j = 0;
        this.l = -1;
        this.m = 0;
    }

    static {
        var_j_a = null;
    }
}

