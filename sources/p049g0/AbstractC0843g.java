package p049g0;

import java.util.ArrayList;
import p187z.C2225d1;
import p187z.C2244k;
import p187z.C2250m;
import p187z.C2265r;
import p187z.InterfaceC2247l;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.g */
/* loaded from: classes.dex */
public abstract class AbstractC0843g {

    /* renamed from: a */
    public static final C0842f f5210a = new C0842f(0, new long[0], new Object[0]);

    /* renamed from: a */
    public static final int m2529a(int i7, int i8) {
        return i7 << (((i8 % 10) * 3) + 1);
    }

    /* renamed from: b */
    public static final C0838b m2530b(InterfaceC2247l interfaceC2247l, int i7, AbstractC2327i abstractC2327i) {
        C0838b c0838b;
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4918A(Integer.rotateLeft(i7, 1), null, null);
        Object objM4954w = c2250m.m4954w();
        if (objM4954w == C2244k.f9192a) {
            c0838b = new C0838b(i7, true, abstractC2327i);
            c2250m.m4929L(c0838b);
        } else {
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl", objM4954w);
            c0838b = (C0838b) objM4954w;
            if (!c0838b.f5196e.equals(abstractC2327i)) {
                c0838b.f5196e = abstractC2327i;
                if (c0838b.f5195d) {
                    C2225d1 c2225d1 = c0838b.f5197f;
                    if (c2225d1 != null) {
                        C2265r c2265r = c2225d1.f9104b;
                        if (c2265r != null) {
                            c2265r.m5013n(c2225d1, null);
                        }
                        c0838b.f5197f = null;
                    }
                    ArrayList arrayList = c0838b.f5198g;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            C2225d1 c2225d12 = (C2225d1) arrayList.get(i8);
                            C2265r c2265r2 = c2225d12.f9104b;
                            if (c2265r2 != null) {
                                c2265r2.m5013n(c2225d12, null);
                            }
                        }
                        arrayList.clear();
                    }
                }
            }
        }
        c2250m.m4941j();
        return c0838b;
    }

    /* renamed from: c */
    public static final boolean m2531c(C2225d1 c2225d1, C2225d1 c2225d12) {
        if (c2225d1 == null) {
            return true;
        }
        if (c2225d1 instanceof C2225d1) {
            return !c2225d1.m4887a() || c2225d1.equals(c2225d12) || AbstractC2326h.m5095a(c2225d1.f9105c, c2225d12.f9105c);
        }
        return false;
    }
}
