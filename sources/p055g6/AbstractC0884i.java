package p055g6;

import androidx.compose.p008ui.platform.C0140h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p101m5.AbstractC1445k;
import p101m5.C1454t;
import p186y5.InterfaceC2210c;

/* renamed from: g6.i */
/* loaded from: classes.dex */
public abstract class AbstractC0884i extends AbstractC0885j {
    /* renamed from: k0 */
    public static InterfaceC0882g m2563k0(Object obj, InterfaceC2210c interfaceC2210c) {
        return obj == null ? C0879d.f5303a : new C0881f(new C0140h0(7, obj), interfaceC2210c);
    }

    /* renamed from: l0 */
    public static List m2564l0(InterfaceC0882g interfaceC0882g) {
        Iterator it = interfaceC0882g.iterator();
        if (!it.hasNext()) {
            return C1454t.f6719c;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC1445k.m3484C(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
