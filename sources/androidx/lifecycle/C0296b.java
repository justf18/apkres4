package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.b */
/* loaded from: classes.dex */
public final class C0296b {

    /* renamed from: a */
    public final HashMap f1730a = new HashMap();

    /* renamed from: b */
    public final HashMap f1731b;

    public C0296b(HashMap map) {
        this.f1731b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0318m enumC0318m = (EnumC0318m) entry.getValue();
            List arrayList = (List) this.f1730a.get(enumC0318m);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1730a.put(enumC0318m, arrayList);
            }
            arrayList.add((C0298c) entry.getKey());
        }
    }

    /* renamed from: a */
    public static void m1018a(List list, InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0298c c0298c = (C0298c) list.get(size);
                Method method = c0298c.f1733b;
                try {
                    int i7 = c0298c.f1732a;
                    if (i7 == 0) {
                        method.invoke(obj, null);
                    } else if (i7 == 1) {
                        method.invoke(obj, interfaceC0332t);
                    } else if (i7 == 2) {
                        method.invoke(obj, interfaceC0332t, enumC0318m);
                    }
                } catch (IllegalAccessException e7) {
                    throw new RuntimeException(e7);
                } catch (InvocationTargetException e8) {
                    throw new RuntimeException("Failed to call observer method", e8.getCause());
                }
            }
        }
    }
}
