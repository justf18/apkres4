package p077j4;

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j4.b */
/* loaded from: classes.dex */
public final class C1128b implements TypeEvaluator {

    /* renamed from: b */
    public static final C1128b f5879b = new C1128b();

    /* renamed from: a */
    public final C1131e f5880a = new C1131e();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f7, Object obj, Object obj2) {
        C1131e c1131e = (C1131e) obj;
        C1131e c1131e2 = (C1131e) obj2;
        float f8 = c1131e.f5883a;
        float f9 = 1.0f - f7;
        float f10 = (c1131e2.f5883a * f7) + (f8 * f9);
        float f11 = c1131e.f5884b;
        float f12 = (c1131e2.f5884b * f7) + (f11 * f9);
        float f13 = c1131e.f5885c;
        float f14 = (f7 * c1131e2.f5885c) + (f9 * f13);
        C1131e c1131e3 = this.f5880a;
        c1131e3.f5883a = f10;
        c1131e3.f5884b = f12;
        c1131e3.f5885c = f14;
        return c1131e3;
    }
}
