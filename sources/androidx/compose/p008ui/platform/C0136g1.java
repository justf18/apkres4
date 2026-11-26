package androidx.compose.p008ui.platform;

import android.graphics.Matrix;
import android.view.View;
import p093l5.C1386i;
import p186y5.InterfaceC2212e;
import p187z.C2250m;
import p187z.InterfaceC2247l;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.g1 */
/* loaded from: classes.dex */
public final class C0136g1 extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: d */
    public static final C0136g1 f778d;

    /* renamed from: e */
    public static final C0136g1 f779e;

    /* renamed from: f */
    public static final C0136g1 f780f;

    /* renamed from: c */
    public final /* synthetic */ int f781c;

    static {
        int i7 = 2;
        f778d = new C0136g1(i7, 0);
        f779e = new C0136g1(i7, 1);
        f780f = new C0136g1(i7, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0136g1(int i7, int i8) {
        super(i7);
        this.f781c = i8;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f781c) {
            case 0:
                InterfaceC2247l interfaceC2247l = (InterfaceC2247l) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    C2250m c2250m = (C2250m) interfaceC2247l;
                    if (c2250m.m4946o()) {
                        c2250m.m4956z();
                    }
                }
                break;
            case 1:
                ((InterfaceC0149j1) obj).mo473K((Matrix) obj2);
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return C1386i.f6605a;
    }
}
