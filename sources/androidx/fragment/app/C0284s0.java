package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import p122p2.C1603f;
import p122p2.InterfaceC1602e;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.s0 */
/* loaded from: classes.dex */
public final class C0284s0 {

    /* renamed from: a */
    public int f1694a;

    /* renamed from: b */
    public int f1695b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC0279q f1696c;

    /* renamed from: d */
    public final ArrayList f1697d;

    /* renamed from: e */
    public final HashSet f1698e;

    /* renamed from: f */
    public boolean f1699f;

    /* renamed from: g */
    public boolean f1700g;

    /* renamed from: h */
    public final C0272m0 f1701h;

    public C0284s0(int i7, int i8, C0272m0 c0272m0, C1603f c1603f) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
        this.f1697d = new ArrayList();
        this.f1698e = new HashSet();
        this.f1699f = false;
        this.f1700g = false;
        this.f1694a = i7;
        this.f1695b = i8;
        this.f1696c = abstractComponentCallbacksC0279q;
        c1603f.m3827a(new C0253d(2, this));
        this.f1701h = c0272m0;
    }

    /* renamed from: a */
    public final void m1006a() {
        HashSet hashSet = this.f1698e;
        if (this.f1699f) {
            return;
        }
        this.f1699f = true;
        if (hashSet.isEmpty()) {
            m1007b();
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C1603f c1603f = (C1603f) obj;
            synchronized (c1603f) {
                try {
                    if (!c1603f.f7015a) {
                        c1603f.f7015a = true;
                        c1603f.f7017c = true;
                        InterfaceC1602e interfaceC1602e = c1603f.f7016b;
                        if (interfaceC1602e != null) {
                            try {
                                interfaceC1602e.onCancel();
                            } catch (Throwable th) {
                                synchronized (c1603f) {
                                    c1603f.f7017c = false;
                                    c1603f.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (c1603f) {
                            c1603f.f7017c = false;
                            c1603f.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public final void m1007b() {
        if (!this.f1700g) {
            if (AbstractC0258f0.m910z(2)) {
                toString();
            }
            this.f1700g = true;
            ArrayList arrayList = this.f1697d;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((Runnable) obj).run();
            }
        }
        this.f1701h.m983k();
    }

    /* renamed from: c */
    public final void m1008c(int i7, int i8) {
        int iM4899f = AbstractC2233g0.m4899f(i8);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1696c;
        if (iM4899f == 0) {
            if (this.f1694a != 1) {
                if (AbstractC0258f0.m910z(2)) {
                    Objects.toString(abstractComponentCallbacksC0279q);
                }
                this.f1694a = i7;
                return;
            }
            return;
        }
        if (iM4899f != 1) {
            if (iM4899f != 2) {
                return;
            }
            if (AbstractC0258f0.m910z(2)) {
                Objects.toString(abstractComponentCallbacksC0279q);
            }
            this.f1694a = 1;
            this.f1695b = 3;
            return;
        }
        if (this.f1694a == 1) {
            if (AbstractC0258f0.m910z(2)) {
                Objects.toString(abstractComponentCallbacksC0279q);
            }
            this.f1694a = 2;
            this.f1695b = 2;
        }
    }

    /* renamed from: d */
    public final void m1009d() {
        if (this.f1695b == 2) {
            C0272m0 c0272m0 = this.f1701h;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
            View viewFindFocus = abstractComponentCallbacksC0279q.f1652G.findFocus();
            if (viewFindFocus != null) {
                abstractComponentCallbacksC0279q.m992b().f1633k = viewFindFocus;
                if (AbstractC0258f0.m910z(2)) {
                    viewFindFocus.toString();
                    abstractComponentCallbacksC0279q.toString();
                }
            }
            View viewM1002v = this.f1696c.m1002v();
            if (viewM1002v.getParent() == null) {
                c0272m0.m974b();
                viewM1002v.setAlpha(0.0f);
            }
            if (viewM1002v.getAlpha() == 0.0f && viewM1002v.getVisibility() == 0) {
                viewM1002v.setVisibility(4);
            }
            C0275o c0275o = abstractComponentCallbacksC0279q.f1655J;
            viewM1002v.setAlpha(c0275o == null ? 1.0f : c0275o.f1632j);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Operation {");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} {mFinalState = ");
        int i7 = this.f1694a;
        sb.append(i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED");
        sb.append("} {mLifecycleImpact = ");
        int i8 = this.f1695b;
        sb.append(i8 != 1 ? i8 != 2 ? i8 != 3 ? "null" : "REMOVING" : "ADDING" : "NONE");
        sb.append("} {mFragment = ");
        sb.append(this.f1696c);
        sb.append("}");
        return sb.toString();
    }
}
