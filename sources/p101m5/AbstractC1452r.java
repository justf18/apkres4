package p101m5;

import java.util.Collection;
import java.util.Iterator;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.r */
/* loaded from: classes.dex */
public abstract class AbstractC1452r extends AbstractC1451q {
    /* renamed from: a0 */
    public static void m3549a0(Collection collection, Iterable iterable) {
        AbstractC2326h.m5099e("<this>", collection);
        AbstractC2326h.m5099e("elements", iterable);
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }
}
