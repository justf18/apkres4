package androidx.fragment.app;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0311i0;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.C0339z;
import androidx.lifecycle.EnumC0320n;
import androidx.lifecycle.InterfaceC0310i;
import androidx.lifecycle.InterfaceC0331s0;
import androidx.lifecycle.InterfaceC0332t;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p000a.AbstractC0000a;
import p101m5.AbstractC1445k;
import p107n3.C1501d;
import p107n3.C1502e;
import p107n3.InterfaceC1503f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.q */
/* loaded from: classes.dex */
public abstract class AbstractComponentCallbacksC0279q implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0332t, InterfaceC0331s0, InterfaceC0310i, InterfaceC1503f {

    /* renamed from: S */
    public static final Object f1645S = new Object();

    /* renamed from: A */
    public boolean f1646A;

    /* renamed from: B */
    public boolean f1647B;

    /* renamed from: C */
    public boolean f1648C;

    /* renamed from: E */
    public boolean f1650E;

    /* renamed from: F */
    public ViewGroup f1651F;

    /* renamed from: G */
    public View f1652G;

    /* renamed from: H */
    public boolean f1653H;

    /* renamed from: J */
    public C0275o f1655J;

    /* renamed from: K */
    public boolean f1656K;

    /* renamed from: L */
    public boolean f1657L;

    /* renamed from: N */
    public C0335v f1659N;

    /* renamed from: O */
    public C0278p0 f1660O;

    /* renamed from: Q */
    public C1502e f1662Q;

    /* renamed from: R */
    public final ArrayList f1663R;

    /* renamed from: d */
    public Bundle f1665d;

    /* renamed from: e */
    public SparseArray f1666e;

    /* renamed from: f */
    public Bundle f1667f;

    /* renamed from: h */
    public Bundle f1669h;

    /* renamed from: i */
    public AbstractComponentCallbacksC0279q f1670i;

    /* renamed from: k */
    public int f1672k;

    /* renamed from: m */
    public boolean f1674m;

    /* renamed from: n */
    public boolean f1675n;

    /* renamed from: o */
    public boolean f1676o;

    /* renamed from: p */
    public boolean f1677p;

    /* renamed from: q */
    public boolean f1678q;

    /* renamed from: r */
    public boolean f1679r;

    /* renamed from: s */
    public int f1680s;

    /* renamed from: t */
    public AbstractC0258f0 f1681t;

    /* renamed from: u */
    public C0285t f1682u;

    /* renamed from: w */
    public AbstractComponentCallbacksC0279q f1684w;

    /* renamed from: x */
    public int f1685x;

    /* renamed from: y */
    public int f1686y;

    /* renamed from: z */
    public String f1687z;

    /* renamed from: c */
    public int f1664c = -1;

    /* renamed from: g */
    public String f1668g = UUID.randomUUID().toString();

    /* renamed from: j */
    public String f1671j = null;

    /* renamed from: l */
    public Boolean f1673l = null;

    /* renamed from: v */
    public C0260g0 f1683v = new C0260g0();

    /* renamed from: D */
    public final boolean f1649D = true;

    /* renamed from: I */
    public boolean f1654I = true;

    /* renamed from: M */
    public EnumC0320n f1658M = EnumC0320n.f1775g;

    /* renamed from: P */
    public final C0339z f1661P = new C0339z();

    public AbstractComponentCallbacksC0279q() {
        new AtomicInteger();
        this.f1663R = new ArrayList();
        this.f1659N = new C0335v(this);
        this.f1662Q = new C1502e(this);
    }

    /* renamed from: a */
    public AbstractC0000a mo961a() {
        return new C0273n(this);
    }

    /* renamed from: b */
    public final C0275o m992b() {
        if (this.f1655J == null) {
            C0275o c0275o = new C0275o();
            Object obj = f1645S;
            c0275o.f1629g = obj;
            c0275o.f1630h = obj;
            c0275o.f1631i = obj;
            c0275o.f1632j = 1.0f;
            c0275o.f1633k = null;
            this.f1655J = c0275o;
        }
        return this.f1655J;
    }

    /* renamed from: c */
    public final AbstractC0258f0 m993c() {
        if (this.f1682u != null) {
            return this.f1683v;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* renamed from: d */
    public final Context m994d() {
        C0285t c0285t = this.f1682u;
        if (c0285t == null) {
            return null;
        }
        return c0285t.f1703l;
    }

    /* renamed from: e */
    public final int m995e() {
        EnumC0320n enumC0320n = this.f1658M;
        return (enumC0320n == EnumC0320n.f1772d || this.f1684w == null) ? enumC0320n.ordinal() : Math.min(enumC0320n.ordinal(), this.f1684w.m995e());
    }

    /* renamed from: f */
    public final AbstractC0258f0 m996f() {
        AbstractC0258f0 abstractC0258f0 = this.f1681t;
        if (abstractC0258f0 != null) {
            return abstractC0258f0;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* renamed from: g */
    public void mo962g(Context context) {
        this.f1650E = true;
        C0285t c0285t = this.f1682u;
        if ((c0285t == null ? null : c0285t.f1702k) != null) {
            this.f1650E = true;
        }
    }

    @Override // androidx.lifecycle.InterfaceC0332t
    public final AbstractC0322o getLifecycle() {
        return this.f1659N;
    }

    @Override // p107n3.InterfaceC1503f
    public final C1501d getSavedStateRegistry() {
        return this.f1662Q.f6826b;
    }

    @Override // androidx.lifecycle.InterfaceC0331s0
    public final C0329r0 getViewModelStore() {
        if (this.f1681t == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m995e() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.f1681t.f1534F.f1581f;
        C0329r0 c0329r0 = (C0329r0) map.get(this.f1668g);
        if (c0329r0 != null) {
            return c0329r0;
        }
        C0329r0 c0329r02 = new C0329r0();
        map.put(this.f1668g, c0329r02);
        return c0329r02;
    }

    /* renamed from: h */
    public void mo963h(Bundle bundle) {
        Parcelable parcelable;
        this.f1650E = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f1683v.m917J(parcelable);
            C0260g0 c0260g0 = this.f1683v;
            c0260g0.f1560y = false;
            c0260g0.f1561z = false;
            c0260g0.f1534F.f1584i = false;
            c0260g0.m941p(1);
        }
        C0260g0 c0260g02 = this.f1683v;
        if (c0260g02.f1548m >= 1) {
            return;
        }
        c0260g02.f1560y = false;
        c0260g02.f1561z = false;
        c0260g02.f1534F.f1584i = false;
        c0260g02.m941p(1);
    }

    /* renamed from: i */
    public View mo997i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    /* renamed from: j */
    public void mo964j() {
        this.f1650E = true;
    }

    /* renamed from: k */
    public void mo965k() {
        this.f1650E = true;
    }

    /* renamed from: l */
    public LayoutInflater mo966l(Bundle bundle) {
        C0285t c0285t = this.f1682u;
        if (c0285t == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        FragmentActivity fragmentActivity = c0285t.f1706o;
        LayoutInflater layoutInflaterCloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
        layoutInflaterCloneInContext.setFactory2(this.f1683v.f1541f);
        return layoutInflaterCloneInContext;
    }

    /* renamed from: m */
    public abstract void mo967m(Bundle bundle);

    /* renamed from: n */
    public void mo968n() {
        this.f1650E = true;
    }

    /* renamed from: o */
    public void mo969o() {
        this.f1650E = true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f1650E = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        C0285t c0285t = this.f1682u;
        FragmentActivity fragmentActivity = c0285t == null ? null : c0285t.f1702k;
        if (fragmentActivity != null) {
            fragmentActivity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f1650E = true;
    }

    /* renamed from: p */
    public void mo970p(Bundle bundle) {
        this.f1650E = true;
    }

    /* renamed from: q */
    public void mo971q(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f1683v.m912E();
        this.f1679r = true;
        this.f1660O = new C0278p0(getViewModelStore());
        View viewMo997i = mo997i(layoutInflater, viewGroup);
        this.f1652G = viewMo997i;
        if (viewMo997i == null) {
            if (this.f1660O.f1643d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f1660O = null;
            return;
        }
        this.f1660O.m991b();
        AbstractC0311i0.m1031e(this.f1652G, this.f1660O);
        View view = this.f1652G;
        C0278p0 c0278p0 = this.f1660O;
        AbstractC2326h.m5099e("<this>", view);
        view.setTag(R.id.view_tree_view_model_store_owner, c0278p0);
        AbstractC1445k.m3494M(this.f1652G, this.f1660O);
        this.f1661P.m1056e(this.f1660O);
    }

    /* renamed from: r */
    public final void m998r() {
        this.f1650E = true;
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1683v.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.m998r();
            }
        }
    }

    /* renamed from: s */
    public final void m999s() {
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1683v.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.m999s();
            }
        }
    }

    /* renamed from: t */
    public final void m1000t() {
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1683v.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.m1000t();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f1668g);
        if (this.f1685x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f1685x));
        }
        if (this.f1687z != null) {
            sb.append(" tag=");
            sb.append(this.f1687z);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public final Context m1001u() {
        Context contextM994d = m994d();
        if (contextM994d != null) {
            return contextM994d;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* renamed from: v */
    public final View m1002v() {
        View view = this.f1652G;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* renamed from: w */
    public final void m1003w(int i7, int i8, int i9, int i10) {
        if (this.f1655J == null && i7 == 0 && i8 == 0 && i9 == 0 && i10 == 0) {
            return;
        }
        m992b().f1624b = i7;
        m992b().f1625c = i8;
        m992b().f1626d = i9;
        m992b().f1627e = i10;
    }

    /* renamed from: x */
    public final void m1004x(Bundle bundle) {
        AbstractC0258f0 abstractC0258f0 = this.f1681t;
        if (abstractC0258f0 != null && (abstractC0258f0.f1560y || abstractC0258f0.f1561z)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f1669h = bundle;
    }
}
