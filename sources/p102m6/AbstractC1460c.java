package p102m6;

import androidx.emoji2.text.C0239s;
import p110n6.AbstractC1507a;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.c */
/* loaded from: classes.dex */
public abstract class AbstractC1460c {

    /* renamed from: a */
    public static final InterfaceC1634d[] f6727a = new InterfaceC1634d[0];

    /* renamed from: b */
    public static final C0239s f6728b = new C0239s("NULL", 1);

    /* renamed from: a */
    public static final Object m3557a(InterfaceC1639i interfaceC1639i, Object obj, Object obj2, InterfaceC2212e interfaceC2212e, InterfaceC1634d interfaceC1634d) {
        Object objM3623l = AbstractC1507a.m3623l(interfaceC1639i, obj2);
        try {
            C1479v c1479v = new C1479v(interfaceC1634d, interfaceC1639i);
            AbstractC2334p.m5110d(2, interfaceC2212e);
            Object objInvoke = interfaceC2212e.invoke(obj, c1479v);
            AbstractC1507a.m3617f(interfaceC1639i, objM3623l);
            EnumC1729a enumC1729a = EnumC1729a.f7419c;
            return objInvoke;
        } catch (Throwable th) {
            AbstractC1507a.m3617f(interfaceC1639i, objM3623l);
            throw th;
        }
    }
}
