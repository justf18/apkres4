package androidx.compose.p008ui.platform;

import java.util.Comparator;
import p011b1.C0453s;
import p042f1.C0806f;
import p042f1.C0810j;
import p042f1.C0813m;
import p042f1.C0816p;
import p187z.C2230f0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.u */
/* loaded from: classes.dex */
public final /* synthetic */ class C0191u implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f925a;

    public /* synthetic */ C0191u(int i7) {
        this.f925a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f925a) {
            case 0:
                int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.f641Q;
                C0810j c0810j = (C0810j) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                C0806f c0806fM2429h = ((C0810j) obj).m2429h();
                C0816p c0816p = C0813m.f5117n;
                Object obj3 = c0806fM2429h.f5080c.get(c0816p);
                if (obj3 == null) {
                    obj3 = objValueOf;
                }
                float fFloatValue = ((Number) obj3).floatValue();
                Object obj4 = c0810j.m2429h().f5080c.get(c0816p);
                if (obj4 != null) {
                    objValueOf = obj4;
                }
                return Float.compare(fFloatValue, ((Number) objValueOf).floatValue());
            case 1:
                C0453s c0453s = (C0453s) obj;
                C0453s c0453s2 = (C0453s) obj2;
                float f7 = c0453s.f2498x.f2345n.f2555w;
                float f8 = c0453s2.f2498x.f2345n.f2555w;
                return f7 == f8 ? AbstractC2326h.m5100f(c0453s.m1567n(), c0453s2.m1567n()) : Float.compare(f7, f8);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i7 = 0; i7 < bArr.length; i7++) {
                    byte b6 = bArr[i7];
                    byte b7 = bArr2[i7];
                    if (b6 != b7) {
                        return b6 - b7;
                    }
                }
                return 0;
            default:
                return AbstractC2326h.m5100f(((C2230f0) obj).f9126b, ((C2230f0) obj2).f9126b);
        }
    }
}
