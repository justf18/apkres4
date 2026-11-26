package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import p005a4.RunnableC0049c;
import p015b5.C0525f;
import p122p2.C1603f;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.i */
/* loaded from: classes.dex */
public final class C0263i {

    /* renamed from: a */
    public final ViewGroup f1573a;

    /* renamed from: b */
    public final ArrayList f1574b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f1575c = new ArrayList();

    /* renamed from: d */
    public boolean f1576d = false;

    /* renamed from: e */
    public boolean f1577e = false;

    public C0263i(ViewGroup viewGroup) {
        this.f1573a = viewGroup;
    }

    /* renamed from: f */
    public static C0263i m952f(ViewGroup viewGroup, C0525f c0525f) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0263i) {
            return (C0263i) tag;
        }
        c0525f.getClass();
        C0263i c0263i = new C0263i(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, c0263i);
        return c0263i;
    }

    /* renamed from: a */
    public final void m953a(int i7, int i8, C0272m0 c0272m0) {
        synchronized (this.f1574b) {
            try {
                C1603f c1603f = new C1603f();
                C0284s0 c0284s0M956d = m956d(c0272m0.f1618c);
                if (c0284s0M956d != null) {
                    c0284s0M956d.m1008c(i7, i8);
                    return;
                }
                C0284s0 c0284s0 = new C0284s0(i7, i8, c0272m0, c1603f);
                this.f1574b.add(c0284s0);
                c0284s0.f1697d.add(new RunnableC0282r0(this, c0284s0, 0));
                c0284s0.f1697d.add(new RunnableC0282r0(this, c0284s0, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m954b(ArrayList arrayList, boolean z6) throws Resources.NotFoundException {
        int i7;
        int i8;
        ViewGroup viewGroup;
        int size = arrayList.size();
        boolean z7 = false;
        C0284s0 c0284s0 = null;
        int i9 = 0;
        C0284s0 c0284s02 = null;
        while (true) {
            i7 = 2;
            if (i9 >= size) {
                break;
            }
            Object obj = arrayList.get(i9);
            i9++;
            C0284s0 c0284s03 = (C0284s0) obj;
            int iM143c = AbstractC0068h.m143c(c0284s03.f1696c.f1652G);
            int iM4899f = AbstractC2233g0.m4899f(c0284s03.f1694a);
            if (iM4899f != 0) {
                if (iM4899f != 1) {
                    if (iM4899f == 2 || iM4899f == 3) {
                    }
                } else if (iM143c != 2) {
                    c0284s02 = c0284s03;
                }
            }
            if (iM143c == 2 && c0284s0 == null) {
                c0284s0 = c0284s03;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(arrayList);
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            C0284s0 c0284s04 = (C0284s0) obj2;
            C1603f c1603f = new C1603f();
            c0284s04.m1009d();
            HashSet hashSet = c0284s04.f1698e;
            hashSet.add(c1603f);
            C0259g c0259g = new C0259g(c0284s04, c1603f);
            c0259g.f1563d = z7;
            c0259g.f1562c = z6;
            arrayList2.add(c0259g);
            C1603f c1603f2 = new C1603f();
            c0284s04.m1009d();
            hashSet.add(c1603f2);
            boolean z8 = (!z6 ? c0284s04 == c0284s02 : c0284s04 == c0284s0) ? z7 : true;
            C0261h c0261h = new C0261h(c0284s04, c1603f2);
            int i11 = c0284s04.f1694a;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0284s04.f1696c;
            if (i11 == 2) {
                if (z6) {
                    abstractComponentCallbacksC0279q.getClass();
                } else {
                    abstractComponentCallbacksC0279q.getClass();
                }
                if (z6) {
                    abstractComponentCallbacksC0279q.getClass();
                } else {
                    abstractComponentCallbacksC0279q.getClass();
                }
            } else if (z6) {
                abstractComponentCallbacksC0279q.getClass();
            } else {
                abstractComponentCallbacksC0279q.getClass();
            }
            if (z8) {
                if (z6) {
                    abstractComponentCallbacksC0279q.getClass();
                } else {
                    abstractComponentCallbacksC0279q.getClass();
                }
            }
            arrayList3.add(c0261h);
            c0284s04.f1697d.add(new RunnableC0049c(this, arrayList4, c0284s04));
            z7 = false;
        }
        HashMap map = new HashMap();
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList3.get(i12);
            i12++;
            C0284s0 c0284s05 = (C0284s0) ((C0261h) obj3).f728a;
            AbstractC0068h.m143c(c0284s05.f1696c.f1652G);
            int i13 = c0284s05.f1694a;
        }
        int size4 = arrayList3.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj4 = arrayList3.get(i14);
            i14++;
            C0261h c0261h2 = (C0261h) obj4;
            map.put((C0284s0) c0261h2.f728a, Boolean.FALSE);
            c0261h2.m364d();
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup2 = this.f1573a;
        Context context = viewGroup2.getContext();
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList2.size();
        boolean z9 = false;
        int i15 = 0;
        while (i15 < size5) {
            Object obj5 = arrayList2.get(i15);
            i15++;
            C0259g c0259g2 = (C0259g) obj5;
            C0284s0 c0284s06 = (C0284s0) c0259g2.f728a;
            int iM143c2 = AbstractC0068h.m143c(c0284s06.f1696c.f1652G);
            int i16 = c0284s06.f1694a;
            if (iM143c2 == i16 || !(iM143c2 == i7 || i16 == i7)) {
                viewGroup = viewGroup2;
                i8 = i7;
                c0259g2.m364d();
                viewGroup2 = viewGroup;
                i7 = i8;
            } else {
                C0170o2 c0170o2M951n = c0259g2.m951n(context);
                if (c0170o2M951n == null) {
                    c0259g2.m364d();
                } else {
                    Animator animator = (Animator) c0170o2M951n.f863e;
                    if (animator == null) {
                        arrayList5.add(c0259g2);
                    } else {
                        C0284s0 c0284s07 = (C0284s0) c0259g2.f728a;
                        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = c0284s07.f1696c;
                        i8 = i7;
                        if (Boolean.TRUE.equals(map.get(c0284s07))) {
                            if (AbstractC0258f0.m910z(i8)) {
                                Objects.toString(abstractComponentCallbacksC0279q2);
                            }
                            c0259g2.m364d();
                            viewGroup = viewGroup2;
                            viewGroup2 = viewGroup;
                            i7 = i8;
                        } else {
                            boolean z10 = c0284s07.f1694a == 3;
                            if (z10) {
                                arrayList4.remove(c0284s07);
                            }
                            View view = abstractComponentCallbacksC0279q2.f1652G;
                            viewGroup2.startViewTransition(view);
                            ViewGroup viewGroup3 = viewGroup2;
                            animator.addListener(new C0251c(viewGroup3, view, z10, c0284s07, c0259g2));
                            animator.setTarget(view);
                            animator.start();
                            ((C1603f) c0259g2.f729b).m3827a(new C0253d(0, animator));
                            viewGroup2 = viewGroup3;
                            i7 = i8;
                            z9 = true;
                        }
                    }
                }
                viewGroup = viewGroup2;
                i8 = i7;
                viewGroup2 = viewGroup;
                i7 = i8;
            }
        }
        ViewGroup viewGroup4 = viewGroup2;
        int i17 = i7;
        int size6 = arrayList5.size();
        int i18 = 0;
        while (i18 < size6) {
            Object obj6 = arrayList5.get(i18);
            i18++;
            C0259g c0259g3 = (C0259g) obj6;
            C0284s0 c0284s08 = (C0284s0) c0259g3.f728a;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q3 = c0284s08.f1696c;
            if (zContainsValue) {
                if (AbstractC0258f0.m910z(i17)) {
                    Objects.toString(abstractComponentCallbacksC0279q3);
                }
                c0259g3.m364d();
            } else if (z9) {
                if (AbstractC0258f0.m910z(i17)) {
                    Objects.toString(abstractComponentCallbacksC0279q3);
                }
                c0259g3.m364d();
            } else {
                View view2 = abstractComponentCallbacksC0279q3.f1652G;
                C0170o2 c0170o2M951n2 = c0259g3.m951n(context);
                c0170o2M951n2.getClass();
                Animation animation = (Animation) c0170o2M951n2.f862d;
                animation.getClass();
                if (c0284s08.f1694a != 1) {
                    view2.startAnimation(animation);
                    c0259g3.m364d();
                } else {
                    viewGroup4.startViewTransition(view2);
                    RunnableC0287u runnableC0287u = new RunnableC0287u(animation, viewGroup4, view2);
                    runnableC0287u.setAnimationListener(new AnimationAnimationListenerC0257f(viewGroup4, view2, c0259g3));
                    view2.startAnimation(runnableC0287u);
                }
                ((C1603f) c0259g3.f729b).m3827a(new C0241u(view2, viewGroup4, c0259g3, 1));
            }
        }
        int size7 = arrayList4.size();
        int i19 = 0;
        while (i19 < size7) {
            Object obj7 = arrayList4.get(i19);
            i19++;
            C0284s0 c0284s09 = (C0284s0) obj7;
            AbstractC0068h.m141a(c0284s09.f1694a, c0284s09.f1696c.f1652G);
        }
        arrayList4.clear();
    }

    /* renamed from: c */
    public final void m955c() {
        if (this.f1577e) {
            return;
        }
        ViewGroup viewGroup = this.f1573a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4315b(viewGroup)) {
            m957e();
            this.f1576d = false;
            return;
        }
        synchronized (this.f1574b) {
            try {
                if (!this.f1574b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f1575c);
                    this.f1575c.clear();
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        C0284s0 c0284s0 = (C0284s0) obj;
                        if (AbstractC0258f0.m910z(2)) {
                            Objects.toString(c0284s0);
                        }
                        c0284s0.m1006a();
                        if (!c0284s0.f1700g) {
                            this.f1575c.add(c0284s0);
                        }
                    }
                    m958g();
                    ArrayList arrayList2 = new ArrayList(this.f1574b);
                    this.f1574b.clear();
                    this.f1575c.addAll(arrayList2);
                    int size2 = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj2 = arrayList2.get(i8);
                        i8++;
                        ((C0284s0) obj2).m1009d();
                    }
                    m954b(arrayList2, this.f1576d);
                    this.f1576d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final C0284s0 m956d(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        ArrayList arrayList = this.f1574b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C0284s0 c0284s0 = (C0284s0) obj;
            if (c0284s0.f1696c.equals(abstractComponentCallbacksC0279q) && !c0284s0.f1699f) {
                return c0284s0;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m957e() {
        ViewGroup viewGroup = this.f1573a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean zM4315b = AbstractC1900k0.m4315b(viewGroup);
        synchronized (this.f1574b) {
            try {
                m958g();
                ArrayList arrayList = this.f1574b;
                int size = arrayList.size();
                int i7 = 0;
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((C0284s0) obj).m1009d();
                }
                ArrayList arrayList2 = new ArrayList(this.f1575c);
                int size2 = arrayList2.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList2.get(i9);
                    i9++;
                    C0284s0 c0284s0 = (C0284s0) obj2;
                    if (AbstractC0258f0.m910z(2)) {
                        if (!zM4315b) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.f1573a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(c0284s0);
                    }
                    c0284s0.m1006a();
                }
                ArrayList arrayList3 = new ArrayList(this.f1574b);
                int size3 = arrayList3.size();
                while (i7 < size3) {
                    Object obj3 = arrayList3.get(i7);
                    i7++;
                    C0284s0 c0284s02 = (C0284s0) obj3;
                    if (AbstractC0258f0.m910z(2)) {
                        if (!zM4315b) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f1573a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(c0284s02);
                    }
                    c0284s02.m1006a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final void m958g() {
        ArrayList arrayList = this.f1574b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C0284s0 c0284s0 = (C0284s0) obj;
            if (c0284s0.f1695b == 2) {
                c0284s0.m1008c(AbstractC0068h.m142b(c0284s0.f1696c.m1002v().getVisibility()), 1);
            }
        }
    }
}
