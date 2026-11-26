package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p095m.C1419a;
import p103n.C1481a;
import p103n.C1483c;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.v */
/* loaded from: classes.dex */
public final class C0335v extends AbstractC0322o {

    /* renamed from: a */
    public final boolean f1792a;

    /* renamed from: b */
    public C1481a f1793b;

    /* renamed from: c */
    public EnumC0320n f1794c;

    /* renamed from: d */
    public final WeakReference f1795d;

    /* renamed from: e */
    public int f1796e;

    /* renamed from: f */
    public boolean f1797f;

    /* renamed from: g */
    public boolean f1798g;

    /* renamed from: h */
    public final ArrayList f1799h;

    public C0335v(InterfaceC0332t interfaceC0332t) {
        new AtomicReference();
        this.f1792a = true;
        this.f1793b = new C1481a();
        this.f1794c = EnumC0320n.f1772d;
        this.f1799h = new ArrayList();
        this.f1795d = new WeakReference(interfaceC0332t);
    }

    @Override // androidx.lifecycle.AbstractC0322o
    /* renamed from: a */
    public final void mo1038a(InterfaceC0330s interfaceC0330s) {
        InterfaceC0328r reflectiveGenericLifecycleObserver;
        Object obj;
        InterfaceC0332t interfaceC0332t;
        AbstractC2326h.m5099e("observer", interfaceC0330s);
        m1044d("addObserver");
        EnumC0320n enumC0320n = this.f1794c;
        EnumC0320n enumC0320n2 = EnumC0320n.f1771c;
        if (enumC0320n != enumC0320n2) {
            enumC0320n2 = EnumC0320n.f1772d;
        }
        C0334u c0334u = new C0334u();
        HashMap map = AbstractC0336w.f1800a;
        boolean z6 = interfaceC0330s instanceof InterfaceC0328r;
        boolean z7 = interfaceC0330s instanceof InterfaceC0302e;
        if (z6 && z7) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((InterfaceC0302e) interfaceC0330s, (InterfaceC0328r) interfaceC0330s);
        } else if (z7) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((InterfaceC0302e) interfaceC0330s, null);
        } else if (z6) {
            reflectiveGenericLifecycleObserver = (InterfaceC0328r) interfaceC0330s;
        } else {
            Class<?> cls = interfaceC0330s.getClass();
            if (AbstractC0336w.m1050b(cls) == 2) {
                Object obj2 = AbstractC0336w.f1801b.get(cls);
                AbstractC2326h.m5096b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC0336w.m1049a((Constructor) list.get(0), interfaceC0330s);
                    throw null;
                }
                int size = list.size();
                InterfaceC0308h[] interfaceC0308hArr = new InterfaceC0308h[size];
                if (size > 0) {
                    AbstractC0336w.m1049a((Constructor) list.get(0), interfaceC0330s);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(interfaceC0308hArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(interfaceC0330s);
            }
        }
        c0334u.f1791b = reflectiveGenericLifecycleObserver;
        c0334u.f1790a = enumC0320n2;
        C1481a c1481a = this.f1793b;
        C1483c c1483cMo3579a = c1481a.mo3579a(interfaceC0330s);
        if (c1483cMo3579a != null) {
            obj = c1483cMo3579a.f6778d;
        } else {
            HashMap map2 = c1481a.f6773g;
            C1483c c1483c = new C1483c(interfaceC0330s, c0334u);
            c1481a.f6787f++;
            C1483c c1483c2 = c1481a.f6785d;
            if (c1483c2 == null) {
                c1481a.f6784c = c1483c;
                c1481a.f6785d = c1483c;
            } else {
                c1483c2.f6779e = c1483c;
                c1483c.f6780f = c1483c2;
                c1481a.f6785d = c1483c;
            }
            map2.put(interfaceC0330s, c1483c);
            obj = null;
        }
        if (((C0334u) obj) == null && (interfaceC0332t = (InterfaceC0332t) this.f1795d.get()) != null) {
            boolean z8 = this.f1796e != 0 || this.f1797f;
            EnumC0320n enumC0320nM1043c = m1043c(interfaceC0330s);
            this.f1796e++;
            while (c0334u.f1790a.compareTo(enumC0320nM1043c) < 0 && this.f1793b.f6773g.containsKey(interfaceC0330s)) {
                EnumC0320n enumC0320n3 = c0334u.f1790a;
                ArrayList arrayList = this.f1799h;
                arrayList.add(enumC0320n3);
                C0314k c0314k = EnumC0318m.Companion;
                EnumC0320n enumC0320n4 = c0334u.f1790a;
                c0314k.getClass();
                AbstractC2326h.m5099e("state", enumC0320n4);
                int iOrdinal = enumC0320n4.ordinal();
                EnumC0318m enumC0318m = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : EnumC0318m.ON_RESUME : EnumC0318m.ON_START : EnumC0318m.ON_CREATE;
                if (enumC0318m == null) {
                    throw new IllegalStateException("no event up from " + c0334u.f1790a);
                }
                c0334u.m1042a(interfaceC0332t, enumC0318m);
                arrayList.remove(arrayList.size() - 1);
                enumC0320nM1043c = m1043c(interfaceC0330s);
            }
            if (!z8) {
                m1048h();
            }
            this.f1796e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0322o
    /* renamed from: b */
    public final void mo1039b(InterfaceC0330s interfaceC0330s) {
        AbstractC2326h.m5099e("observer", interfaceC0330s);
        m1044d("removeObserver");
        this.f1793b.mo3580b(interfaceC0330s);
    }

    /* renamed from: c */
    public final EnumC0320n m1043c(InterfaceC0330s interfaceC0330s) {
        C0334u c0334u;
        HashMap map = this.f1793b.f6773g;
        C1483c c1483c = map.containsKey(interfaceC0330s) ? ((C1483c) map.get(interfaceC0330s)).f6780f : null;
        EnumC0320n enumC0320n = (c1483c == null || (c0334u = (C0334u) c1483c.f6778d) == null) ? null : c0334u.f1790a;
        ArrayList arrayList = this.f1799h;
        EnumC0320n enumC0320n2 = arrayList.isEmpty() ? null : (EnumC0320n) arrayList.get(arrayList.size() - 1);
        EnumC0320n enumC0320n3 = this.f1794c;
        AbstractC2326h.m5099e("state1", enumC0320n3);
        if (enumC0320n == null || enumC0320n.compareTo(enumC0320n3) >= 0) {
            enumC0320n = enumC0320n3;
        }
        return (enumC0320n2 == null || enumC0320n2.compareTo(enumC0320n) >= 0) ? enumC0320n : enumC0320n2;
    }

    /* renamed from: d */
    public final void m1044d(String str) {
        if (this.f1792a) {
            ((C1419a) C1419a.m3404k0().f6698a).getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC2233g0.m4895b("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* renamed from: e */
    public final void m1045e(EnumC0318m enumC0318m) {
        AbstractC2326h.m5099e("event", enumC0318m);
        m1044d("handleLifecycleEvent");
        m1046f(enumC0318m.m1034a());
    }

    /* renamed from: f */
    public final void m1046f(EnumC0320n enumC0320n) {
        EnumC0320n enumC0320n2 = this.f1794c;
        if (enumC0320n2 == enumC0320n) {
            return;
        }
        EnumC0320n enumC0320n3 = EnumC0320n.f1772d;
        EnumC0320n enumC0320n4 = EnumC0320n.f1771c;
        if (enumC0320n2 == enumC0320n3 && enumC0320n == enumC0320n4) {
            throw new IllegalStateException(("no event down from " + this.f1794c + " in component " + this.f1795d.get()).toString());
        }
        this.f1794c = enumC0320n;
        if (this.f1797f || this.f1796e != 0) {
            this.f1798g = true;
            return;
        }
        this.f1797f = true;
        m1048h();
        this.f1797f = false;
        if (this.f1794c == enumC0320n4) {
            this.f1793b = new C1481a();
        }
    }

    /* renamed from: g */
    public final void m1047g() {
        m1044d("setCurrentState");
        m1046f(EnumC0320n.f1773e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r12.f1798g = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        return;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1048h() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0335v.m1048h():void");
    }
}
