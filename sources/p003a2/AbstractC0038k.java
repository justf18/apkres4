package p003a2;

import android.view.View;
import java.text.DecimalFormat;
import java.util.Arrays;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.k */
/* loaded from: classes.dex */
public abstract class AbstractC0038k {

    /* renamed from: a */
    public AbstractC1593j f70a;

    /* renamed from: b */
    public int[] f71b = new int[10];

    /* renamed from: c */
    public float[] f72c = new float[10];

    /* renamed from: d */
    public int f73d;

    /* renamed from: e */
    public String f74e;

    /* renamed from: a */
    public final float m122a(float f7) {
        return (float) this.f70a.mo3797B(f7);
    }

    /* renamed from: b */
    public void mo120b(int i7, float f7) {
        int[] iArr = this.f71b;
        if (iArr.length < this.f73d + 1) {
            this.f71b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f72c;
            this.f72c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f71b;
        int i8 = this.f73d;
        iArr2[i8] = i7;
        this.f72c[i8] = f7;
        this.f73d = i8 + 1;
    }

    /* renamed from: c */
    public abstract void mo119c(View view, float f7);

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo121d(int r18) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p003a2.AbstractC0038k.mo121d(int):void");
    }

    public final String toString() {
        String str = this.f74e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i7 = 0; i7 < this.f73d; i7++) {
            str = str + "[" + this.f71b[i7] + " , " + decimalFormat.format(this.f72c[i7]) + "] ";
        }
        return str;
    }
}
