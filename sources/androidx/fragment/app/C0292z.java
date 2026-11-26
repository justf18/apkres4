package androidx.fragment.app;

import java.lang.reflect.InvocationTargetException;
import p126q.C1673t;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.z */
/* loaded from: classes.dex */
public final class C0292z {

    /* renamed from: b */
    public static final C1673t f1717b = new C1673t(0);

    /* renamed from: a */
    public final /* synthetic */ AbstractC0258f0 f1718a;

    public C0292z(AbstractC0258f0 abstractC0258f0) {
        this.f1718a = abstractC0258f0;
    }

    /* renamed from: b */
    public static Class m1011b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C1673t c1673t = f1717b;
        C1673t c1673t2 = (C1673t) c1673t.get(classLoader);
        if (c1673t2 == null) {
            c1673t2 = new C1673t(0);
            c1673t.put(classLoader, c1673t2);
        }
        Class cls = (Class) c1673t2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1673t2.put(str, cls2);
        return cls2;
    }

    /* renamed from: c */
    public static Class m1012c(ClassLoader classLoader, String str) {
        try {
            return m1011b(classLoader, str);
        } catch (ClassCastException e7) {
            throw new C0277p(AbstractC2233g0.m4895b("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e7);
        } catch (ClassNotFoundException e8) {
            throw new C0277p(AbstractC2233g0.m4895b("Unable to instantiate fragment ", str, ": make sure class name exists"), e8);
        }
    }

    /* renamed from: a */
    public final AbstractComponentCallbacksC0279q m1013a(String str) {
        try {
            return (AbstractComponentCallbacksC0279q) m1012c(this.f1718a.f1549n.f1703l.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e7) {
            throw new C0277p(AbstractC2233g0.m4895b("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e7);
        } catch (InstantiationException e8) {
            throw new C0277p(AbstractC2233g0.m4895b("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e8);
        } catch (NoSuchMethodException e9) {
            throw new C0277p(AbstractC2233g0.m4895b("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e9);
        } catch (InvocationTargetException e10) {
            throw new C0277p(AbstractC2233g0.m4895b("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e10);
        }
    }
}
