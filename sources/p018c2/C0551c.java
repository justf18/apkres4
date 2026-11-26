package p018c2;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c2.c */
/* loaded from: classes.dex */
public final class C0551c {

    /* renamed from: a */
    public final float[] f3017a = new float[20];

    /* renamed from: b */
    public final ColorMatrix f3018b = new ColorMatrix();

    /* renamed from: c */
    public final ColorMatrix f3019c = new ColorMatrix();

    /* renamed from: d */
    public float f3020d = 1.0f;

    /* renamed from: e */
    public float f3021e = 1.0f;

    /* renamed from: f */
    public float f3022f = 1.0f;

    /* renamed from: g */
    public float f3023g = 1.0f;

    /* renamed from: a */
    public final void m1789a(ImageView imageView) {
        boolean z6;
        float f7;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        float f8;
        char c13;
        float fLog;
        float fPow;
        char c14;
        float f9;
        float fLog2;
        ColorMatrix colorMatrix = this.f3018b;
        colorMatrix.reset();
        float f10 = this.f3021e;
        float[] fArr = this.f3017a;
        boolean z7 = true;
        if (f10 != 1.0f) {
            float f11 = 1.0f - f10;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            fArr[0] = f12 + f10;
            fArr[1] = f13;
            fArr[2] = f14;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f13 + f10;
            fArr[7] = f14;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f12;
            fArr[11] = f13;
            fArr[12] = f14 + f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            z6 = true;
        } else {
            z6 = false;
        }
        float f15 = this.f3022f;
        ColorMatrix colorMatrix2 = this.f3019c;
        if (f15 != 1.0f) {
            colorMatrix2.setScale(f15, f15, f15, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            z6 = true;
        }
        float f16 = this.f3023g;
        if (f16 != 1.0f) {
            if (f16 <= 0.0f) {
                f16 = 0.01f;
            }
            float f17 = (5000.0f / f16) / 100.0f;
            f7 = 1.0f;
            if (f17 > 66.0f) {
                f8 = 66.0f;
                c7 = 16;
                c8 = 15;
                double d7 = f17 - 60.0f;
                c9 = 14;
                c10 = '\r';
                fPow = ((float) Math.pow(d7, -0.13320475816726685d)) * 329.69873f;
                c13 = '\f';
                c12 = 11;
                fLog = ((float) Math.pow(d7, 0.07551484555006027d)) * 288.12216f;
            } else {
                f8 = 66.0f;
                c7 = 16;
                c8 = 15;
                c9 = 14;
                c10 = '\r';
                c13 = '\f';
                c12 = 11;
                fLog = (((float) Math.log(f17)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f17 >= f8) {
                c14 = c13;
                f9 = 305.0448f;
                fLog2 = 255.0f;
            } else if (f17 > 19.0f) {
                c14 = c13;
                f9 = 305.0448f;
                fLog2 = (((float) Math.log(f17 - 10.0f)) * 138.51773f) - 305.0448f;
            } else {
                c14 = c13;
                f9 = 305.0448f;
                fLog2 = 0.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            c11 = c14;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - f9;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[c12] = 0.0f;
            fArr[c11] = fMin6;
            fArr[c10] = 0.0f;
            fArr[c9] = 0.0f;
            fArr[c8] = 0.0f;
            fArr[c7] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
            z6 = true;
        } else {
            f7 = 1.0f;
            c7 = 16;
            c8 = 15;
            c9 = 14;
            c10 = '\r';
            c11 = '\f';
            c12 = 11;
        }
        float f18 = this.f3020d;
        if (f18 != f7) {
            fArr[0] = f18;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f18;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[c12] = 0.0f;
            fArr[c11] = f18;
            fArr[c10] = 0.0f;
            fArr[c9] = 0.0f;
            fArr[c8] = 0.0f;
            fArr[c7] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = f7;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
        } else {
            z7 = z6;
        }
        if (z7) {
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        } else {
            imageView.clearColorFilter();
        }
    }
}
