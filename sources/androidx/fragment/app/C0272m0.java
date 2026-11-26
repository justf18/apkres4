package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.EnumC0320n;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import p084k3.C1196b;
import p107n3.C1502e;
import p126q.C1674u;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.m0 */
/* loaded from: classes.dex */
public final class C0272m0 {

    /* renamed from: a */
    public final C0170o2 f1616a;

    /* renamed from: b */
    public final C0241u f1617b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC0279q f1618c;

    /* renamed from: d */
    public boolean f1619d = false;

    /* renamed from: e */
    public int f1620e = -1;

    public C0272m0(C0170o2 c0170o2, C0241u c0241u, AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        this.f1616a = c0170o2;
        this.f1617b = c0241u;
        this.f1618c = abstractComponentCallbacksC0279q;
    }

    /* renamed from: a */
    public final void m973a() {
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        Bundle bundle = abstractComponentCallbacksC0279q.f1665d;
        abstractComponentCallbacksC0279q.f1683v.m912E();
        abstractComponentCallbacksC0279q.f1664c = 3;
        abstractComponentCallbacksC0279q.f1650E = true;
        if (AbstractC0258f0.m910z(3)) {
            abstractComponentCallbacksC0279q.toString();
        }
        View view = abstractComponentCallbacksC0279q.f1652G;
        if (view != null) {
            Bundle bundle2 = abstractComponentCallbacksC0279q.f1665d;
            SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC0279q.f1666e;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                abstractComponentCallbacksC0279q.f1666e = null;
            }
            if (abstractComponentCallbacksC0279q.f1652G != null) {
                abstractComponentCallbacksC0279q.f1660O.f1644e.m3600b(abstractComponentCallbacksC0279q.f1667f);
                abstractComponentCallbacksC0279q.f1667f = null;
            }
            abstractComponentCallbacksC0279q.f1650E = false;
            abstractComponentCallbacksC0279q.mo970p(bundle2);
            if (!abstractComponentCallbacksC0279q.f1650E) {
                throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onViewStateRestored()");
            }
            if (abstractComponentCallbacksC0279q.f1652G != null) {
                abstractComponentCallbacksC0279q.f1660O.m990a(EnumC0318m.ON_CREATE);
            }
        }
        abstractComponentCallbacksC0279q.f1665d = null;
        C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
        c0260g0.f1560y = false;
        c0260g0.f1561z = false;
        c0260g0.f1534F.f1584i = false;
        c0260g0.m941p(4);
        this.f1616a.m608u(false);
    }

    /* renamed from: b */
    public final void m974b() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.f1617b.f1449d;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        ViewGroup viewGroup = abstractComponentCallbacksC0279q.f1651F;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(abstractComponentCallbacksC0279q);
            int i7 = iIndexOf - 1;
            while (true) {
                if (i7 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = (AbstractComponentCallbacksC0279q) arrayList.get(iIndexOf);
                        if (abstractComponentCallbacksC0279q2.f1651F == viewGroup && (view = abstractComponentCallbacksC0279q2.f1652G) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q3 = (AbstractComponentCallbacksC0279q) arrayList.get(i7);
                    if (abstractComponentCallbacksC0279q3.f1651F == viewGroup && (view2 = abstractComponentCallbacksC0279q3.f1652G) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i7--;
                }
            }
        }
        abstractComponentCallbacksC0279q.f1651F.addView(abstractComponentCallbacksC0279q.f1652G, iIndexOfChild);
    }

    /* renamed from: c */
    public final void m975c() {
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = abstractComponentCallbacksC0279q.f1670i;
        C0241u c0241u = this.f1617b;
        C0272m0 c0272m0 = null;
        if (abstractComponentCallbacksC0279q2 != null) {
            C0272m0 c0272m02 = (C0272m0) ((HashMap) c0241u.f1450e).get(abstractComponentCallbacksC0279q2.f1668g);
            if (c0272m02 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0279q + " declared target fragment " + abstractComponentCallbacksC0279q.f1670i + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC0279q.f1671j = abstractComponentCallbacksC0279q.f1670i.f1668g;
            abstractComponentCallbacksC0279q.f1670i = null;
            c0272m0 = c0272m02;
        } else {
            String str = abstractComponentCallbacksC0279q.f1671j;
            if (str != null && (c0272m0 = (C0272m0) ((HashMap) c0241u.f1450e).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(abstractComponentCallbacksC0279q);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC0068h.m152l(sb, abstractComponentCallbacksC0279q.f1671j, " that does not belong to this FragmentManager!"));
            }
        }
        if (c0272m0 != null) {
            c0272m0.m983k();
        }
        AbstractC0258f0 abstractC0258f0 = abstractComponentCallbacksC0279q.f1681t;
        abstractComponentCallbacksC0279q.f1682u = abstractC0258f0.f1549n;
        abstractComponentCallbacksC0279q.f1684w = abstractC0258f0.f1551p;
        C0170o2 c0170o2 = this.f1616a;
        c0170o2.m570A(false);
        ArrayList arrayList = abstractComponentCallbacksC0279q.f1663R;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        arrayList.clear();
        abstractComponentCallbacksC0279q.f1683v.m927b(abstractComponentCallbacksC0279q.f1682u, abstractComponentCallbacksC0279q.mo961a(), abstractComponentCallbacksC0279q);
        abstractComponentCallbacksC0279q.f1664c = 0;
        abstractComponentCallbacksC0279q.f1650E = false;
        abstractComponentCallbacksC0279q.mo962g(abstractComponentCallbacksC0279q.f1682u.f1703l);
        if (!abstractComponentCallbacksC0279q.f1650E) {
            throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onAttach()");
        }
        Iterator it2 = abstractComponentCallbacksC0279q.f1681t.f1547l.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0266j0) it2.next()).mo903a(abstractComponentCallbacksC0279q);
        }
        C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
        c0260g0.f1560y = false;
        c0260g0.f1561z = false;
        c0260g0.f1534F.f1584i = false;
        c0260g0.m941p(0);
        c0170o2.m609v(false);
    }

    /* renamed from: d */
    public final int m976d() {
        C0284s0 c0284s0;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (abstractComponentCallbacksC0279q.f1681t == null) {
            return abstractComponentCallbacksC0279q.f1664c;
        }
        int iMin = this.f1620e;
        int iOrdinal = abstractComponentCallbacksC0279q.f1658M.ordinal();
        int i7 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (abstractComponentCallbacksC0279q.f1676o) {
            if (abstractComponentCallbacksC0279q.f1677p) {
                iMin = Math.max(this.f1620e, 2);
                View view = abstractComponentCallbacksC0279q.f1652G;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1620e < 4 ? Math.min(iMin, abstractComponentCallbacksC0279q.f1664c) : Math.min(iMin, 1);
            }
        }
        if (!abstractComponentCallbacksC0279q.f1674m) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0279q.f1651F;
        if (viewGroup != null) {
            C0263i c0263iM952f = C0263i.m952f(viewGroup, abstractComponentCallbacksC0279q.m996f().m950y());
            C0284s0 c0284s0M956d = c0263iM952f.m956d(abstractComponentCallbacksC0279q);
            int i8 = c0284s0M956d != null ? c0284s0M956d.f1695b : 0;
            ArrayList arrayList = c0263iM952f.f1575c;
            int size = arrayList.size();
            while (true) {
                if (i7 >= size) {
                    c0284s0 = null;
                    break;
                }
                Object obj = arrayList.get(i7);
                i7++;
                c0284s0 = (C0284s0) obj;
                if (c0284s0.f1696c.equals(abstractComponentCallbacksC0279q) && !c0284s0.f1699f) {
                    break;
                }
            }
            i7 = (c0284s0 == null || !(i8 == 0 || i8 == 1)) ? i8 : c0284s0.f1695b;
        }
        if (i7 == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i7 == 3) {
            iMin = Math.max(iMin, 3);
        } else if (abstractComponentCallbacksC0279q.f1675n) {
            iMin = abstractComponentCallbacksC0279q.f1680s > 0 ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (abstractComponentCallbacksC0279q.f1653H && abstractComponentCallbacksC0279q.f1664c < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (AbstractC0258f0.m910z(2)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        return iMin;
    }

    /* renamed from: e */
    public final void m977e() {
        Parcelable parcelable;
        boolean zM910z = AbstractC0258f0.m910z(3);
        final AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        if (abstractComponentCallbacksC0279q.f1657L) {
            Bundle bundle = abstractComponentCallbacksC0279q.f1665d;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                abstractComponentCallbacksC0279q.f1683v.m917J(parcelable);
                C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
                c0260g0.f1560y = false;
                c0260g0.f1561z = false;
                c0260g0.f1534F.f1584i = false;
                c0260g0.m941p(1);
            }
            abstractComponentCallbacksC0279q.f1664c = 1;
            return;
        }
        C0170o2 c0170o2 = this.f1616a;
        c0170o2.m571B(false);
        Bundle bundle2 = abstractComponentCallbacksC0279q.f1665d;
        abstractComponentCallbacksC0279q.f1683v.m912E();
        abstractComponentCallbacksC0279q.f1664c = 1;
        abstractComponentCallbacksC0279q.f1650E = false;
        abstractComponentCallbacksC0279q.f1659N.mo1038a(new InterfaceC0328r() { // from class: androidx.fragment.app.Fragment$5
            @Override // androidx.lifecycle.InterfaceC0328r
            /* renamed from: c */
            public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
                View view;
                if (enumC0318m != EnumC0318m.ON_STOP || (view = abstractComponentCallbacksC0279q.f1652G) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        abstractComponentCallbacksC0279q.f1662Q.m3600b(bundle2);
        abstractComponentCallbacksC0279q.mo963h(bundle2);
        abstractComponentCallbacksC0279q.f1657L = true;
        if (abstractComponentCallbacksC0279q.f1650E) {
            abstractComponentCallbacksC0279q.f1659N.m1045e(EnumC0318m.ON_CREATE);
            c0170o2.m610w(false);
        } else {
            throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onCreate()");
        }
    }

    /* renamed from: f */
    public final void m978f() throws Resources.NotFoundException {
        String resourceName;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (abstractComponentCallbacksC0279q.f1676o) {
            return;
        }
        if (AbstractC0258f0.m910z(3)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        LayoutInflater layoutInflaterMo966l = abstractComponentCallbacksC0279q.mo966l(abstractComponentCallbacksC0279q.f1665d);
        ViewGroup viewGroup = abstractComponentCallbacksC0279q.f1651F;
        if (viewGroup == null) {
            int i7 = abstractComponentCallbacksC0279q.f1686y;
            if (i7 == 0) {
                viewGroup = null;
            } else {
                if (i7 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC0279q + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC0279q.f1681t.f1550o.mo58a0(i7);
                if (viewGroup == null && !abstractComponentCallbacksC0279q.f1678q) {
                    try {
                        resourceName = abstractComponentCallbacksC0279q.m1001u().getResources().getResourceName(abstractComponentCallbacksC0279q.f1686y);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC0279q.f1686y) + " (" + resourceName + ") for fragment " + abstractComponentCallbacksC0279q);
                }
            }
        }
        abstractComponentCallbacksC0279q.f1651F = viewGroup;
        abstractComponentCallbacksC0279q.mo971q(layoutInflaterMo966l, viewGroup, abstractComponentCallbacksC0279q.f1665d);
        View view = abstractComponentCallbacksC0279q.f1652G;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC0279q.f1652G.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0279q);
            if (viewGroup != null) {
                m974b();
            }
            if (abstractComponentCallbacksC0279q.f1646A) {
                abstractComponentCallbacksC0279q.f1652G.setVisibility(8);
            }
            View view2 = abstractComponentCallbacksC0279q.f1652G;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4315b(view2)) {
                AbstractC1903l0.m4323c(abstractComponentCallbacksC0279q.f1652G);
            } else {
                View view3 = abstractComponentCallbacksC0279q.f1652G;
                view3.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0270l0(view3));
            }
            abstractComponentCallbacksC0279q.f1683v.m941p(2);
            this.f1616a.m576G(false);
            int visibility = abstractComponentCallbacksC0279q.f1652G.getVisibility();
            abstractComponentCallbacksC0279q.m992b().f1632j = abstractComponentCallbacksC0279q.f1652G.getAlpha();
            if (abstractComponentCallbacksC0279q.f1651F != null && visibility == 0) {
                View viewFindFocus = abstractComponentCallbacksC0279q.f1652G.findFocus();
                if (viewFindFocus != null) {
                    abstractComponentCallbacksC0279q.m992b().f1633k = viewFindFocus;
                    if (AbstractC0258f0.m910z(2)) {
                        viewFindFocus.toString();
                        Objects.toString(abstractComponentCallbacksC0279q);
                    }
                }
                abstractComponentCallbacksC0279q.f1652G.setAlpha(0.0f);
            }
        }
        abstractComponentCallbacksC0279q.f1664c = 2;
    }

    /* renamed from: g */
    public final void m979g() {
        boolean z6;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM881s;
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        int i7 = 0;
        boolean z7 = abstractComponentCallbacksC0279q.f1675n && abstractComponentCallbacksC0279q.f1680s <= 0;
        C0241u c0241u = this.f1617b;
        if (!z7) {
            C0264i0 c0264i0 = (C0264i0) c0241u.f1451f;
            if (!((c0264i0.f1579d.containsKey(abstractComponentCallbacksC0279q.f1668g) && c0264i0.f1582g) ? c0264i0.f1583h : true)) {
                String str = abstractComponentCallbacksC0279q.f1671j;
                if (str != null && (abstractComponentCallbacksC0279qM881s = c0241u.m881s(str)) != null && abstractComponentCallbacksC0279qM881s.f1648C) {
                    abstractComponentCallbacksC0279q.f1670i = abstractComponentCallbacksC0279qM881s;
                }
                abstractComponentCallbacksC0279q.f1664c = 0;
                return;
            }
        }
        C0285t c0285t = abstractComponentCallbacksC0279q.f1682u;
        if (c0285t != null) {
            z6 = ((C0264i0) c0241u.f1451f).f1583h;
        } else {
            z6 = c0285t.f1703l != null ? !r6.isChangingConfigurations() : true;
        }
        if (z7 || z6) {
            C0264i0 c0264i02 = (C0264i0) c0241u.f1451f;
            HashMap map = c0264i02.f1581f;
            HashMap map2 = c0264i02.f1580e;
            if (AbstractC0258f0.m910z(3)) {
                Objects.toString(abstractComponentCallbacksC0279q);
            }
            C0264i0 c0264i03 = (C0264i0) map2.get(abstractComponentCallbacksC0279q.f1668g);
            if (c0264i03 != null) {
                c0264i03.mo959b();
                map2.remove(abstractComponentCallbacksC0279q.f1668g);
            }
            C0329r0 c0329r0 = (C0329r0) map.get(abstractComponentCallbacksC0279q.f1668g);
            if (c0329r0 != null) {
                c0329r0.m1041a();
                map.remove(abstractComponentCallbacksC0279q.f1668g);
            }
        }
        abstractComponentCallbacksC0279q.f1683v.m936k();
        abstractComponentCallbacksC0279q.f1659N.m1045e(EnumC0318m.ON_DESTROY);
        abstractComponentCallbacksC0279q.f1664c = 0;
        abstractComponentCallbacksC0279q.f1657L = false;
        abstractComponentCallbacksC0279q.f1650E = true;
        this.f1616a.m611x(false);
        ArrayList arrayListM885w = c0241u.m885w();
        int size = arrayListM885w.size();
        while (i7 < size) {
            Object obj = arrayListM885w.get(i7);
            i7++;
            C0272m0 c0272m0 = (C0272m0) obj;
            if (c0272m0 != null) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = c0272m0.f1618c;
                if (abstractComponentCallbacksC0279q.f1668g.equals(abstractComponentCallbacksC0279q2.f1671j)) {
                    abstractComponentCallbacksC0279q2.f1670i = abstractComponentCallbacksC0279q;
                    abstractComponentCallbacksC0279q2.f1671j = null;
                }
            }
        }
        String str2 = abstractComponentCallbacksC0279q.f1671j;
        if (str2 != null) {
            abstractComponentCallbacksC0279q.f1670i = c0241u.m881s(str2);
        }
        c0241u.m859M(this);
    }

    /* renamed from: h */
    public final void m980h() {
        View view;
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0279q.f1651F;
        if (viewGroup != null && (view = abstractComponentCallbacksC0279q.f1652G) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC0279q.f1683v.m941p(1);
        if (abstractComponentCallbacksC0279q.f1652G != null) {
            C0278p0 c0278p0 = abstractComponentCallbacksC0279q.f1660O;
            c0278p0.m991b();
            if (c0278p0.f1643d.f1794c.compareTo(EnumC0320n.f1773e) >= 0) {
                abstractComponentCallbacksC0279q.f1660O.m990a(EnumC0318m.ON_DESTROY);
            }
        }
        abstractComponentCallbacksC0279q.f1664c = 1;
        abstractComponentCallbacksC0279q.f1650E = false;
        abstractComponentCallbacksC0279q.mo964j();
        if (!abstractComponentCallbacksC0279q.f1650E) {
            throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onDestroyView()");
        }
        C0241u c0241u = new C0241u(abstractComponentCallbacksC0279q.getViewModelStore(), C1196b.f6141e);
        String canonicalName = C1196b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C1674u c1674u = ((C1196b) c0241u.m883u(C1196b.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f6142d;
        if (c1674u.f7237e > 0) {
            c1674u.f7236d[0].getClass();
            throw new ClassCastException();
        }
        abstractComponentCallbacksC0279q.f1679r = false;
        this.f1616a.m577H(false);
        abstractComponentCallbacksC0279q.f1651F = null;
        abstractComponentCallbacksC0279q.f1652G = null;
        abstractComponentCallbacksC0279q.f1660O = null;
        abstractComponentCallbacksC0279q.f1661P.m1056e(null);
        abstractComponentCallbacksC0279q.f1677p = false;
    }

    /* renamed from: i */
    public final void m981i() {
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        abstractComponentCallbacksC0279q.f1664c = -1;
        abstractComponentCallbacksC0279q.f1650E = false;
        abstractComponentCallbacksC0279q.mo965k();
        if (!abstractComponentCallbacksC0279q.f1650E) {
            throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onDetach()");
        }
        C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
        if (!c0260g0.f1529A) {
            c0260g0.m936k();
            abstractComponentCallbacksC0279q.f1683v = new C0260g0();
        }
        this.f1616a.m612y(false);
        abstractComponentCallbacksC0279q.f1664c = -1;
        abstractComponentCallbacksC0279q.f1682u = null;
        abstractComponentCallbacksC0279q.f1684w = null;
        abstractComponentCallbacksC0279q.f1681t = null;
        if (!abstractComponentCallbacksC0279q.f1675n || abstractComponentCallbacksC0279q.f1680s > 0) {
            C0264i0 c0264i0 = (C0264i0) this.f1617b.f1451f;
            if (!((c0264i0.f1579d.containsKey(abstractComponentCallbacksC0279q.f1668g) && c0264i0.f1582g) ? c0264i0.f1583h : true)) {
                return;
            }
        }
        if (AbstractC0258f0.m910z(3)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        abstractComponentCallbacksC0279q.f1659N = new C0335v(abstractComponentCallbacksC0279q);
        abstractComponentCallbacksC0279q.f1662Q = new C1502e(abstractComponentCallbacksC0279q);
        abstractComponentCallbacksC0279q.f1668g = UUID.randomUUID().toString();
        abstractComponentCallbacksC0279q.f1674m = false;
        abstractComponentCallbacksC0279q.f1675n = false;
        abstractComponentCallbacksC0279q.f1676o = false;
        abstractComponentCallbacksC0279q.f1677p = false;
        abstractComponentCallbacksC0279q.f1678q = false;
        abstractComponentCallbacksC0279q.f1680s = 0;
        abstractComponentCallbacksC0279q.f1681t = null;
        abstractComponentCallbacksC0279q.f1683v = new C0260g0();
        abstractComponentCallbacksC0279q.f1682u = null;
        abstractComponentCallbacksC0279q.f1685x = 0;
        abstractComponentCallbacksC0279q.f1686y = 0;
        abstractComponentCallbacksC0279q.f1687z = null;
        abstractComponentCallbacksC0279q.f1646A = false;
        abstractComponentCallbacksC0279q.f1647B = false;
    }

    /* renamed from: j */
    public final void m982j() {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (abstractComponentCallbacksC0279q.f1676o && abstractComponentCallbacksC0279q.f1677p && !abstractComponentCallbacksC0279q.f1679r) {
            if (AbstractC0258f0.m910z(3)) {
                Objects.toString(abstractComponentCallbacksC0279q);
            }
            abstractComponentCallbacksC0279q.mo971q(abstractComponentCallbacksC0279q.mo966l(abstractComponentCallbacksC0279q.f1665d), null, abstractComponentCallbacksC0279q.f1665d);
            View view = abstractComponentCallbacksC0279q.f1652G;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC0279q.f1652G.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0279q);
                if (abstractComponentCallbacksC0279q.f1646A) {
                    abstractComponentCallbacksC0279q.f1652G.setVisibility(8);
                }
                abstractComponentCallbacksC0279q.f1683v.m941p(2);
                this.f1616a.m576G(false);
                abstractComponentCallbacksC0279q.f1664c = 2;
            }
        }
    }

    /* renamed from: k */
    public final void m983k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z6 = this.f1619d;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (z6) {
            if (AbstractC0258f0.m910z(2)) {
                Objects.toString(abstractComponentCallbacksC0279q);
                return;
            }
            return;
        }
        try {
            this.f1619d = true;
            while (true) {
                int iM976d = m976d();
                int i7 = abstractComponentCallbacksC0279q.f1664c;
                if (iM976d == i7) {
                    if (abstractComponentCallbacksC0279q.f1656K) {
                        if (abstractComponentCallbacksC0279q.f1652G != null && (viewGroup = abstractComponentCallbacksC0279q.f1651F) != null) {
                            C0263i c0263iM952f = C0263i.m952f(viewGroup, abstractComponentCallbacksC0279q.m996f().m950y());
                            if (abstractComponentCallbacksC0279q.f1646A) {
                                if (AbstractC0258f0.m910z(2)) {
                                    Objects.toString(abstractComponentCallbacksC0279q);
                                }
                                c0263iM952f.m953a(3, 1, this);
                            } else {
                                if (AbstractC0258f0.m910z(2)) {
                                    Objects.toString(abstractComponentCallbacksC0279q);
                                }
                                c0263iM952f.m953a(2, 1, this);
                            }
                        }
                        AbstractC0258f0 abstractC0258f0 = abstractComponentCallbacksC0279q.f1681t;
                        if (abstractC0258f0 != null && abstractComponentCallbacksC0279q.f1674m && AbstractC0258f0.m907A(abstractComponentCallbacksC0279q)) {
                            abstractC0258f0.f1559x = true;
                        }
                        abstractComponentCallbacksC0279q.f1656K = false;
                    }
                    this.f1619d = false;
                    return;
                }
                if (iM976d <= i7) {
                    switch (i7 - 1) {
                        case -1:
                            m981i();
                            break;
                        case 0:
                            m979g();
                            break;
                        case 1:
                            m980h();
                            abstractComponentCallbacksC0279q.f1664c = 1;
                            break;
                        case 2:
                            abstractComponentCallbacksC0279q.f1677p = false;
                            abstractComponentCallbacksC0279q.f1664c = 2;
                            break;
                        case 3:
                            if (AbstractC0258f0.m910z(3)) {
                                Objects.toString(abstractComponentCallbacksC0279q);
                            }
                            if (abstractComponentCallbacksC0279q.f1652G != null && abstractComponentCallbacksC0279q.f1666e == null) {
                                m987o();
                            }
                            if (abstractComponentCallbacksC0279q.f1652G != null && (viewGroup3 = abstractComponentCallbacksC0279q.f1651F) != null) {
                                C0263i c0263iM952f2 = C0263i.m952f(viewGroup3, abstractComponentCallbacksC0279q.m996f().m950y());
                                if (AbstractC0258f0.m910z(2)) {
                                    Objects.toString(abstractComponentCallbacksC0279q);
                                }
                                c0263iM952f2.m953a(1, 3, this);
                            }
                            abstractComponentCallbacksC0279q.f1664c = 3;
                            break;
                        case 4:
                            m989q();
                            break;
                        case 5:
                            abstractComponentCallbacksC0279q.f1664c = 5;
                            break;
                        case 6:
                            m984l();
                            break;
                    }
                } else {
                    switch (i7 + 1) {
                        case 0:
                            m975c();
                            break;
                        case 1:
                            m977e();
                            break;
                        case 2:
                            m982j();
                            m978f();
                            break;
                        case 3:
                            m973a();
                            break;
                        case 4:
                            if (abstractComponentCallbacksC0279q.f1652G != null && (viewGroup2 = abstractComponentCallbacksC0279q.f1651F) != null) {
                                C0263i c0263iM952f3 = C0263i.m952f(viewGroup2, abstractComponentCallbacksC0279q.m996f().m950y());
                                int iM142b = AbstractC0068h.m142b(abstractComponentCallbacksC0279q.f1652G.getVisibility());
                                if (AbstractC0258f0.m910z(2)) {
                                    Objects.toString(abstractComponentCallbacksC0279q);
                                }
                                c0263iM952f3.m953a(iM142b, 2, this);
                            }
                            abstractComponentCallbacksC0279q.f1664c = 4;
                            break;
                        case 5:
                            m988p();
                            break;
                        case 6:
                            abstractComponentCallbacksC0279q.f1664c = 6;
                            break;
                        case 7:
                            m986n();
                            break;
                    }
                }
            }
        } catch (Throwable th) {
            this.f1619d = false;
            throw th;
        }
    }

    /* renamed from: l */
    public final void m984l() {
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        abstractComponentCallbacksC0279q.f1683v.m941p(5);
        if (abstractComponentCallbacksC0279q.f1652G != null) {
            abstractComponentCallbacksC0279q.f1660O.m990a(EnumC0318m.ON_PAUSE);
        }
        abstractComponentCallbacksC0279q.f1659N.m1045e(EnumC0318m.ON_PAUSE);
        abstractComponentCallbacksC0279q.f1664c = 6;
        abstractComponentCallbacksC0279q.f1650E = true;
        this.f1616a.m613z(false);
    }

    /* renamed from: m */
    public final void m985m(ClassLoader classLoader) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        Bundle bundle = abstractComponentCallbacksC0279q.f1665d;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        abstractComponentCallbacksC0279q.f1666e = abstractComponentCallbacksC0279q.f1665d.getSparseParcelableArray("android:view_state");
        abstractComponentCallbacksC0279q.f1667f = abstractComponentCallbacksC0279q.f1665d.getBundle("android:view_registry_state");
        String string = abstractComponentCallbacksC0279q.f1665d.getString("android:target_state");
        abstractComponentCallbacksC0279q.f1671j = string;
        if (string != null) {
            abstractComponentCallbacksC0279q.f1672k = abstractComponentCallbacksC0279q.f1665d.getInt("android:target_req_state", 0);
        }
        boolean z6 = abstractComponentCallbacksC0279q.f1665d.getBoolean("android:user_visible_hint", true);
        abstractComponentCallbacksC0279q.f1654I = z6;
        if (z6) {
            return;
        }
        abstractComponentCallbacksC0279q.f1653H = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m986n() {
        /*
            r6 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.AbstractC0258f0.m910z(r0)
            androidx.fragment.app.q r1 = r6.f1618c
            if (r0 == 0) goto Lc
            java.util.Objects.toString(r1)
        Lc:
            androidx.fragment.app.o r0 = r1.f1655J
            r2 = 0
            if (r0 != 0) goto L13
            r0 = r2
            goto L15
        L13:
            android.view.View r0 = r0.f1633k
        L15:
            if (r0 == 0) goto L45
            android.view.View r3 = r1.f1652G
            if (r0 != r3) goto L1c
            goto L26
        L1c:
            android.view.ViewParent r3 = r0.getParent()
        L20:
            if (r3 == 0) goto L45
            android.view.View r4 = r1.f1652G
            if (r3 != r4) goto L40
        L26:
            r0.requestFocus()
            r3 = 2
            boolean r3 = androidx.fragment.app.AbstractC0258f0.m910z(r3)
            if (r3 == 0) goto L45
            r0.toString()
            java.util.Objects.toString(r1)
            android.view.View r0 = r1.f1652G
            android.view.View r0 = r0.findFocus()
            java.util.Objects.toString(r0)
            goto L45
        L40:
            android.view.ViewParent r3 = r3.getParent()
            goto L20
        L45:
            androidx.fragment.app.o r0 = r1.m992b()
            r0.f1633k = r2
            androidx.fragment.app.g0 r0 = r1.f1683v
            r0.m912E()
            androidx.fragment.app.g0 r0 = r1.f1683v
            r3 = 1
            r0.m945t(r3)
            r0 = 7
            r1.f1664c = r0
            r1.f1650E = r3
            androidx.lifecycle.v r3 = r1.f1659N
            androidx.lifecycle.m r4 = androidx.lifecycle.EnumC0318m.ON_RESUME
            r3.m1045e(r4)
            android.view.View r3 = r1.f1652G
            if (r3 == 0) goto L6d
            androidx.fragment.app.p0 r3 = r1.f1660O
            androidx.lifecycle.v r3 = r3.f1643d
            r3.m1045e(r4)
        L6d:
            androidx.fragment.app.g0 r3 = r1.f1683v
            r4 = 0
            r3.f1560y = r4
            r3.f1561z = r4
            androidx.fragment.app.i0 r5 = r3.f1534F
            r5.f1584i = r4
            r3.m941p(r0)
            androidx.compose.ui.platform.o2 r0 = r6.f1616a
            r0.m572C(r4)
            r1.f1665d = r2
            r1.f1666e = r2
            r1.f1667f = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0272m0.m986n():void");
    }

    /* renamed from: o */
    public final void m987o() {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (abstractComponentCallbacksC0279q.f1652G == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        abstractComponentCallbacksC0279q.f1652G.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            abstractComponentCallbacksC0279q.f1666e = sparseArray;
        }
        Bundle bundle = new Bundle();
        abstractComponentCallbacksC0279q.f1660O.f1644e.m3601c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        abstractComponentCallbacksC0279q.f1667f = bundle;
    }

    /* renamed from: p */
    public final void m988p() {
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        abstractComponentCallbacksC0279q.f1683v.m912E();
        abstractComponentCallbacksC0279q.f1683v.m945t(true);
        abstractComponentCallbacksC0279q.f1664c = 5;
        abstractComponentCallbacksC0279q.f1650E = false;
        abstractComponentCallbacksC0279q.mo968n();
        if (!abstractComponentCallbacksC0279q.f1650E) {
            throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onStart()");
        }
        C0335v c0335v = abstractComponentCallbacksC0279q.f1659N;
        EnumC0318m enumC0318m = EnumC0318m.ON_START;
        c0335v.m1045e(enumC0318m);
        if (abstractComponentCallbacksC0279q.f1652G != null) {
            abstractComponentCallbacksC0279q.f1660O.f1643d.m1045e(enumC0318m);
        }
        C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
        c0260g0.f1560y = false;
        c0260g0.f1561z = false;
        c0260g0.f1534F.f1584i = false;
        c0260g0.m941p(5);
        this.f1616a.m574E(false);
    }

    /* renamed from: q */
    public final void m989q() {
        boolean zM910z = AbstractC0258f0.m910z(3);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1618c;
        if (zM910z) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
        c0260g0.f1561z = true;
        c0260g0.f1534F.f1584i = true;
        c0260g0.m941p(4);
        if (abstractComponentCallbacksC0279q.f1652G != null) {
            abstractComponentCallbacksC0279q.f1660O.m990a(EnumC0318m.ON_STOP);
        }
        abstractComponentCallbacksC0279q.f1659N.m1045e(EnumC0318m.ON_STOP);
        abstractComponentCallbacksC0279q.f1664c = 4;
        abstractComponentCallbacksC0279q.f1650E = false;
        abstractComponentCallbacksC0279q.mo969o();
        if (abstractComponentCallbacksC0279q.f1650E) {
            this.f1616a.m575F(false);
            return;
        }
        throw new C0286t0("Fragment " + abstractComponentCallbacksC0279q + " did not call through to super.onStop()");
    }

    public C0272m0(C0170o2 c0170o2, C0241u c0241u, ClassLoader classLoader, C0292z c0292z, C0268k0 c0268k0) {
        this.f1616a = c0170o2;
        this.f1617b = c0241u;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM1013a = c0292z.m1013a(c0268k0.f1587c);
        this.f1618c = abstractComponentCallbacksC0279qM1013a;
        Bundle bundle = c0268k0.f1596l;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        abstractComponentCallbacksC0279qM1013a.m1004x(bundle);
        abstractComponentCallbacksC0279qM1013a.f1668g = c0268k0.f1588d;
        abstractComponentCallbacksC0279qM1013a.f1676o = c0268k0.f1589e;
        abstractComponentCallbacksC0279qM1013a.f1678q = true;
        abstractComponentCallbacksC0279qM1013a.f1685x = c0268k0.f1590f;
        abstractComponentCallbacksC0279qM1013a.f1686y = c0268k0.f1591g;
        abstractComponentCallbacksC0279qM1013a.f1687z = c0268k0.f1592h;
        abstractComponentCallbacksC0279qM1013a.f1648C = c0268k0.f1593i;
        abstractComponentCallbacksC0279qM1013a.f1675n = c0268k0.f1594j;
        abstractComponentCallbacksC0279qM1013a.f1647B = c0268k0.f1595k;
        abstractComponentCallbacksC0279qM1013a.f1646A = c0268k0.f1597m;
        abstractComponentCallbacksC0279qM1013a.f1658M = EnumC0320n.values()[c0268k0.f1598n];
        Bundle bundle2 = c0268k0.f1599o;
        if (bundle2 != null) {
            abstractComponentCallbacksC0279qM1013a.f1665d = bundle2;
        } else {
            abstractComponentCallbacksC0279qM1013a.f1665d = new Bundle();
        }
        if (AbstractC0258f0.m910z(2)) {
            Objects.toString(abstractComponentCallbacksC0279qM1013a);
        }
    }

    public C0272m0(C0170o2 c0170o2, C0241u c0241u, AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q, C0268k0 c0268k0) {
        this.f1616a = c0170o2;
        this.f1617b = c0241u;
        this.f1618c = abstractComponentCallbacksC0279q;
        abstractComponentCallbacksC0279q.f1666e = null;
        abstractComponentCallbacksC0279q.f1667f = null;
        abstractComponentCallbacksC0279q.f1680s = 0;
        abstractComponentCallbacksC0279q.f1677p = false;
        abstractComponentCallbacksC0279q.f1674m = false;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = abstractComponentCallbacksC0279q.f1670i;
        abstractComponentCallbacksC0279q.f1671j = abstractComponentCallbacksC0279q2 != null ? abstractComponentCallbacksC0279q2.f1668g : null;
        abstractComponentCallbacksC0279q.f1670i = null;
        Bundle bundle = c0268k0.f1599o;
        if (bundle != null) {
            abstractComponentCallbacksC0279q.f1665d = bundle;
        } else {
            abstractComponentCallbacksC0279q.f1665d = new Bundle();
        }
    }
}
