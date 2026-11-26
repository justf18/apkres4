package p068i3;

import android.view.animation.Interpolator;
import androidx.activity.AbstractC0068h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i3.b */
/* loaded from: classes.dex */
public abstract class AbstractInterpolatorC1007b implements Interpolator {

    /* renamed from: a */
    public final float[] f5618a;

    /* renamed from: b */
    public final float f5619b;

    public AbstractInterpolatorC1007b(float[] fArr) {
        this.f5618a = fArr;
        this.f5619b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        if (f7 >= 1.0f) {
            return 1.0f;
        }
        if (f7 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f5618a;
        int iMin = Math.min((int) ((fArr.length - 1) * f7), fArr.length - 2);
        float f8 = this.f5619b;
        float f9 = (f7 - (iMin * f8)) / f8;
        float f10 = fArr[iMin];
        return AbstractC0068h.m144d(fArr[iMin + 1], f10, f9, f10);
    }
}
