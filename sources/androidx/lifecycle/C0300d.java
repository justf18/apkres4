package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.d */
/* loaded from: classes.dex */
public final class C0300d {

    /* renamed from: c */
    public static final C0300d f1734c = new C0300d();

    /* renamed from: a */
    public final HashMap f1735a = new HashMap();

    /* renamed from: b */
    public final HashMap f1736b = new HashMap();

    /* renamed from: b */
    public static void m1020b(HashMap map, C0298c c0298c, EnumC0318m enumC0318m, Class cls) {
        EnumC0318m enumC0318m2 = (EnumC0318m) map.get(c0298c);
        if (enumC0318m2 == null || enumC0318m == enumC0318m2) {
            if (enumC0318m2 == null) {
                map.put(c0298c, enumC0318m);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0298c.f1733b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0318m2 + ", new value " + enumC0318m);
    }

    /* renamed from: a */
    public final C0296b m1021a(Class cls, Method[] methodArr) throws SecurityException {
        int i7;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f1735a;
        if (superclass != null) {
            C0296b c0296bM1021a = (C0296b) map2.get(superclass);
            if (c0296bM1021a == null) {
                c0296bM1021a = m1021a(superclass, null);
            }
            map.putAll(c0296bM1021a.f1731b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0296b c0296bM1021a2 = (C0296b) map2.get(cls2);
            if (c0296bM1021a2 == null) {
                c0296bM1021a2 = m1021a(cls2, null);
            }
            for (Map.Entry entry : c0296bM1021a2.f1731b.entrySet()) {
                m1020b(map, (C0298c) entry.getKey(), (EnumC0318m) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e7) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e7);
            }
        }
        boolean z6 = false;
        for (Method method : methodArr) {
            InterfaceC0295a0 interfaceC0295a0 = (InterfaceC0295a0) method.getAnnotation(InterfaceC0295a0.class);
            if (interfaceC0295a0 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i7 = 0;
                } else {
                    if (!InterfaceC0332t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i7 = 1;
                }
                EnumC0318m enumC0318mValue = interfaceC0295a0.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0318m.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0318mValue != EnumC0318m.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i7 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m1020b(map, new C0298c(i7, method), enumC0318mValue, cls);
                z6 = true;
            }
        }
        C0296b c0296b = new C0296b(map);
        map2.put(cls, c0296b);
        this.f1736b.put(cls, Boolean.valueOf(z6));
        return c0296b;
    }
}
