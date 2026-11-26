package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements InterfaceC0328r {

    /* renamed from: c */
    public final Object f1724c;

    /* renamed from: d */
    public final C0296b f1725d;

    public ReflectiveGenericLifecycleObserver(InterfaceC0330s interfaceC0330s) {
        this.f1724c = interfaceC0330s;
        C0300d c0300d = C0300d.f1734c;
        Class<?> cls = interfaceC0330s.getClass();
        C0296b c0296b = (C0296b) c0300d.f1735a.get(cls);
        this.f1725d = c0296b == null ? c0300d.m1021a(cls, null) : c0296b;
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMap map = this.f1725d.f1730a;
        List list = (List) map.get(enumC0318m);
        Object obj = this.f1724c;
        C0296b.m1018a(list, interfaceC0332t, enumC0318m, obj);
        C0296b.m1018a((List) map.get(EnumC0318m.ON_ANY), interfaceC0332t, enumC0318m, obj);
    }
}
