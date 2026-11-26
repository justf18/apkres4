package p139r5;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p048g.AbstractC0836a;
import p087l.C1308r2;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r5.a */
/* loaded from: classes.dex */
public abstract class AbstractC1795a implements InterfaceC1634d, InterfaceC1798d, Serializable {

    /* renamed from: c */
    public final InterfaceC1634d f7692c;

    public AbstractC1795a(InterfaceC1634d interfaceC1634d) {
        this.f7692c = interfaceC1634d;
    }

    /* renamed from: a */
    public InterfaceC1798d mo2864a() {
        InterfaceC1634d interfaceC1634d = this.f7692c;
        if (interfaceC1634d instanceof InterfaceC1798d) {
            return (InterfaceC1798d) interfaceC1634d;
        }
        return null;
    }

    /* renamed from: e */
    public InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    /* renamed from: f */
    public StackTraceElement mo3562f() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iIntValue;
        String strM4102c;
        InterfaceC1799e interfaceC1799e = (InterfaceC1799e) getClass().getAnnotation(InterfaceC1799e.class);
        String str = null;
        if (interfaceC1799e == null) {
            return null;
        }
        int iM4106v = interfaceC1799e.m4106v();
        if (iM4106v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iM4106v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i7 = iIntValue >= 0 ? interfaceC1799e.m4104l()[iIntValue] : -1;
        C1308r2 c1308r2 = AbstractC1800f.f7697b;
        C1308r2 c1308r22 = AbstractC1800f.f7696a;
        if (c1308r2 == null) {
            try {
                C1308r2 c1308r23 = new C1308r2(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC1800f.f7697b = c1308r23;
                c1308r2 = c1308r23;
            } catch (Exception unused2) {
                AbstractC1800f.f7697b = c1308r22;
                c1308r2 = c1308r22;
            }
        }
        if (c1308r2 != c1308r22) {
            Method method = c1308r2.f6404a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = c1308r2.f6405b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = c1308r2.f6406c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strM4102c = interfaceC1799e.m4102c();
        } else {
            strM4102c = str + '/' + interfaceC1799e.m4102c();
        }
        return new StackTraceElement(strM4102c, interfaceC1799e.m4105m(), interfaceC1799e.m4103f(), i7);
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: g */
    public final void mo2562g(Object obj) {
        InterfaceC1634d interfaceC1634d = this;
        while (true) {
            AbstractC1795a abstractC1795a = (AbstractC1795a) interfaceC1634d;
            InterfaceC1634d interfaceC1634d2 = abstractC1795a.f7692c;
            AbstractC2326h.m5096b(interfaceC1634d2);
            try {
                obj = abstractC1795a.mo381h(obj);
                if (obj == EnumC1729a.f7419c) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC0836a.m2506t(th);
            }
            abstractC1795a.mo4101i();
            if (!(interfaceC1634d2 instanceof AbstractC1795a)) {
                interfaceC1634d2.mo2562g(obj);
                return;
            }
            interfaceC1634d = interfaceC1634d2;
        }
    }

    /* renamed from: h */
    public abstract Object mo381h(Object obj);

    public String toString() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objMo3562f = mo3562f();
        if (objMo3562f == null) {
            objMo3562f = getClass().getName();
        }
        sb.append(objMo3562f);
        return sb.toString();
    }

    /* renamed from: i */
    public void mo4101i() {
    }
}
