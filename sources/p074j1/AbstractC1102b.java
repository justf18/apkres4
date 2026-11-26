package p074j1;

import android.content.Context;
import android.os.Build;
import p015b5.C0525f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j1.b */
/* loaded from: classes.dex */
public abstract class AbstractC1102b {
    /* renamed from: a */
    public static final C1107g m2969a(Context context) {
        C0525f c0525f = new C0525f(20);
        context.getApplicationContext();
        return new C1107g(c0525f, new C1101a(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0));
    }

    /* renamed from: b */
    public static final int m2970b(C1111k c1111k, int i7) {
        boolean z6 = AbstractC2326h.m5100f(c1111k.f5861c, C1111k.f5858d.f5861c) >= 0;
        boolean z7 = i7 == 1;
        if (z7 && z6) {
            return 3;
        }
        if (z6) {
            return 1;
        }
        return z7 ? 2 : 0;
    }
}
