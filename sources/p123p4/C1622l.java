package p123p4;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.activity.AbstractC0068h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.l */
/* loaded from: classes.dex */
public final class C1622l implements TypeEvaluator {

    /* renamed from: a */
    public final float[] f7063a = new float[9];

    /* renamed from: b */
    public final float[] f7064b = new float[9];

    /* renamed from: c */
    public final Matrix f7065c = new Matrix();

    /* renamed from: d */
    public final /* synthetic */ AbstractC1628r f7066d;

    public C1622l(AbstractC1628r abstractC1628r) {
        this.f7066d = abstractC1628r;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f7, Object obj, Object obj2) {
        this.f7066d.f7112p = f7;
        float[] fArr = this.f7063a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f7064b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i7 = 0; i7 < 9; i7++) {
            float f8 = fArr2[i7];
            float f9 = fArr[i7];
            fArr2[i7] = AbstractC0068h.m144d(f8, f9, f7, f9);
        }
        Matrix matrix = this.f7065c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
