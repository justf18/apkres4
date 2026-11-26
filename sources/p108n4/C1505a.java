package p108n4;

import android.content.Context;
import android.graphics.Color;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p090l2.AbstractC1351a;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n4.a */
/* loaded from: classes.dex */
public final class C1505a {

    /* renamed from: f */
    public static final int f6831f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a */
    public final boolean f6832a;

    /* renamed from: b */
    public final int f6833b;

    /* renamed from: c */
    public final int f6834c;

    /* renamed from: d */
    public final int f6835d;

    /* renamed from: e */
    public final float f6836e;

    public C1505a(Context context) {
        boolean zM3769d0 = AbstractC1593j.m3769d0(context, R.attr.elevationOverlayEnabled, false);
        int iM2461F = AbstractC0836a.m2461F(context, R.attr.elevationOverlayColor, 0);
        int iM2461F2 = AbstractC0836a.m2461F(context, R.attr.elevationOverlayAccentColor, 0);
        int iM2461F3 = AbstractC0836a.m2461F(context, R.attr.colorSurface, 0);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f6832a = zM3769d0;
        this.f6833b = iM2461F;
        this.f6834c = iM2461F2;
        this.f6835d = iM2461F3;
        this.f6836e = f7;
    }

    /* renamed from: a */
    public final int m3602a(int i7, float f7) {
        int i8;
        if (!this.f6832a || AbstractC1351a.m3329e(i7, 255) != this.f6835d) {
            return i7;
        }
        float fMin = (this.f6836e <= 0.0f || f7 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f7 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i7);
        int iM2470Q = AbstractC0836a.m2470Q(AbstractC1351a.m3329e(i7, 255), fMin, this.f6833b);
        if (fMin > 0.0f && (i8 = this.f6834c) != 0) {
            iM2470Q = AbstractC1351a.m3327c(AbstractC1351a.m3329e(i8, f6831f), iM2470Q);
        }
        return AbstractC1351a.m3329e(iM2470Q, iAlpha);
    }
}
