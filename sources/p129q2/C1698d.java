package p129q2;

import androidx.compose.p008ui.platform.C0170o2;
import java.util.ArrayList;
import p126q.C1673t;
import p144s2.InterfaceC1840a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.d */
/* loaded from: classes.dex */
public final class C1698d implements InterfaceC1840a {

    /* renamed from: a */
    public final /* synthetic */ int f7312a;

    /* renamed from: b */
    public final /* synthetic */ Object f7313b;

    public /* synthetic */ C1698d(int i7, Object obj) {
        this.f7312a = i7;
        this.f7313b = obj;
    }

    @Override // p144s2.InterfaceC1840a
    public final void accept(Object obj) {
        switch (this.f7312a) {
            case 0:
                C1699e c1699e = (C1699e) obj;
                if (c1699e == null) {
                    c1699e = new C1699e(-3);
                }
                ((C0170o2) this.f7313b).m586R(c1699e);
                return;
            default:
                C1699e c1699e2 = (C1699e) obj;
                synchronized (AbstractC1700f.f7318c) {
                    try {
                        C1673t c1673t = AbstractC1700f.f7319d;
                        ArrayList arrayList = (ArrayList) c1673t.get((String) this.f7313b);
                        if (arrayList == null) {
                            return;
                        }
                        c1673t.remove((String) this.f7313b);
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            ((InterfaceC1840a) arrayList.get(i7)).accept(c1699e2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
