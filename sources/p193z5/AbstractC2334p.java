package p193z5;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import p007a6.InterfaceC0051a;
import p007a6.InterfaceC0052b;
import p007a6.InterfaceC0053c;
import p007a6.InterfaceC0054d;
import p049g0.C0838b;
import p093l5.InterfaceC1378a;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p186y5.InterfaceC2213f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.p */
/* loaded from: classes.dex */
public abstract class AbstractC2334p {
    /* renamed from: a */
    public static Collection m5107a(Object obj) {
        if ((obj instanceof InterfaceC0051a) && !(obj instanceof InterfaceC0052b)) {
            m5111e("kotlin.collections.MutableCollection", obj);
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e7) {
            AbstractC2326h.m5101g(e7, AbstractC2334p.class.getName());
            throw e7;
        }
    }

    /* renamed from: b */
    public static List m5108b(Object obj) {
        if ((obj instanceof InterfaceC0051a) && !(obj instanceof InterfaceC0053c)) {
            m5111e("kotlin.collections.MutableList", obj);
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e7) {
            AbstractC2326h.m5101g(e7, AbstractC2334p.class.getName());
            throw e7;
        }
    }

    /* renamed from: c */
    public static Map m5109c(Object obj) {
        if ((obj instanceof InterfaceC0051a) && !(obj instanceof InterfaceC0054d)) {
            m5111e("kotlin.collections.MutableMap", obj);
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e7) {
            AbstractC2326h.m5101g(e7, AbstractC2334p.class.getName());
            throw e7;
        }
    }

    /* renamed from: d */
    public static void m5110d(int i7, Object obj) {
        int arity;
        if (obj != null) {
            if (obj instanceof InterfaceC1378a) {
                if (obj instanceof InterfaceC2324f) {
                    arity = ((InterfaceC2324f) obj).getArity();
                } else if (obj instanceof InterfaceC2208a) {
                    arity = 0;
                } else if (obj instanceof InterfaceC2210c) {
                    arity = 1;
                } else if (obj instanceof InterfaceC2212e) {
                    arity = 2;
                } else if (obj instanceof InterfaceC2213f) {
                    arity = 3;
                } else {
                    boolean z6 = obj instanceof C0838b;
                    arity = z6 ? 4 : z6 ? 5 : z6 ? 6 : z6 ? 7 : z6 ? 8 : z6 ? 9 : z6 ? 10 : z6 ? 11 : z6 ? 13 : z6 ? 14 : z6 ? 15 : z6 ? 16 : z6 ? 17 : z6 ? 18 : z6 ? 19 : z6 ? 20 : z6 ? 21 : -1;
                }
                if (arity == i7) {
                    return;
                }
            }
            m5111e("kotlin.jvm.functions.Function" + i7, obj);
            throw null;
        }
    }

    /* renamed from: e */
    public static void m5111e(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        AbstractC2326h.m5101g(classCastException, AbstractC2334p.class.getName());
        throw classCastException;
    }
}
