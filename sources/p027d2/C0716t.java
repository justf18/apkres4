package p027d2;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.t */
/* loaded from: classes.dex */
public final class C0716t {

    /* renamed from: a */
    public HashMap f4607a;

    /* renamed from: a */
    public final void m2283a(int i7, InterfaceC0715s interfaceC0715s) {
        HashMap map = this.f4607a;
        HashSet hashSet = (HashSet) map.get(Integer.valueOf(i7));
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(Integer.valueOf(i7), hashSet);
        }
        hashSet.add(new WeakReference(interfaceC0715s));
    }
}
