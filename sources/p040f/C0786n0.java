package p040f;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0235o;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p032e.AbstractC0735a;
import p045f4.C0829b;
import p072j.AbstractC1085b;
import p072j.C1094k;
import p072j.C1095l;
import p072j.InterfaceC1084a;
import p080k.C1159o;
import p080k.MenuC1157m;
import p087l.C1249f3;
import p087l.C1274k3;
import p087l.InterfaceC1235d;
import p087l.InterfaceC1242e1;
import p151t2.AbstractC1882f1;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1886g1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.n0 */
/* loaded from: classes.dex */
public final class C0786n0 extends AbstractC0759a implements InterfaceC1235d {

    /* renamed from: y */
    public static final AccelerateInterpolator f4929y = new AccelerateInterpolator();

    /* renamed from: z */
    public static final DecelerateInterpolator f4930z = new DecelerateInterpolator();

    /* renamed from: a */
    public Context f4931a;

    /* renamed from: b */
    public Context f4932b;

    /* renamed from: c */
    public ActionBarOverlayLayout f4933c;

    /* renamed from: d */
    public ActionBarContainer f4934d;

    /* renamed from: e */
    public InterfaceC1242e1 f4935e;

    /* renamed from: f */
    public ActionBarContextView f4936f;

    /* renamed from: g */
    public final View f4937g;

    /* renamed from: h */
    public boolean f4938h;

    /* renamed from: i */
    public C0784m0 f4939i;

    /* renamed from: j */
    public C0784m0 f4940j;

    /* renamed from: k */
    public C0170o2 f4941k;

    /* renamed from: l */
    public boolean f4942l;

    /* renamed from: m */
    public final ArrayList f4943m;

    /* renamed from: n */
    public int f4944n;

    /* renamed from: o */
    public boolean f4945o;

    /* renamed from: p */
    public boolean f4946p;

    /* renamed from: q */
    public boolean f4947q;

    /* renamed from: r */
    public boolean f4948r;

    /* renamed from: s */
    public C1095l f4949s;

    /* renamed from: t */
    public boolean f4950t;

    /* renamed from: u */
    public boolean f4951u;

    /* renamed from: v */
    public final C0782l0 f4952v;

    /* renamed from: w */
    public final C0782l0 f4953w;

    /* renamed from: x */
    public final C0001a f4954x;

    public C0786n0(Activity activity, boolean z6) {
        new ArrayList();
        this.f4943m = new ArrayList();
        this.f4944n = 0;
        this.f4945o = true;
        this.f4948r = true;
        this.f4952v = new C0782l0(this, 0);
        this.f4953w = new C0782l0(this, 1);
        this.f4954x = new C0001a(10, this);
        View decorView = activity.getWindow().getDecorView();
        m2373q(decorView);
        if (z6) {
            return;
        }
        this.f4937g = decorView.findViewById(R.id.content);
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: b */
    public final boolean mo2323b() {
        C1249f3 c1249f3;
        InterfaceC1242e1 interfaceC1242e1 = this.f4935e;
        if (interfaceC1242e1 == null || (c1249f3 = ((C1274k3) interfaceC1242e1).f6324a.f508O) == null || c1249f3.f6246d == null) {
            return false;
        }
        C1249f3 c1249f32 = ((C1274k3) interfaceC1242e1).f6324a.f508O;
        C1159o c1159o = c1249f32 == null ? null : c1249f32.f6246d;
        if (c1159o == null) {
            return true;
        }
        c1159o.collapseActionView();
        return true;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: c */
    public final void mo2324c(boolean z6) {
        if (z6 == this.f4942l) {
            return;
        }
        this.f4942l = z6;
        ArrayList arrayList = this.f4943m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: d */
    public final int mo2325d() {
        return ((C1274k3) this.f4935e).f6325b;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: e */
    public final Context mo2326e() {
        if (this.f4932b == null) {
            TypedValue typedValue = new TypedValue();
            this.f4931a.getTheme().resolveAttribute(com.sekolah.cbt.R.attr.actionBarWidgetTheme, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                this.f4932b = new ContextThemeWrapper(this.f4931a, i7);
            } else {
                this.f4932b = this.f4931a;
            }
        }
        return this.f4932b;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: g */
    public final void mo2328g() {
        m2374r(C0235o.m834b(this.f4931a).f1437a.getResources().getBoolean(com.sekolah.cbt.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: i */
    public final boolean mo2330i(int i7, KeyEvent keyEvent) {
        MenuC1157m menuC1157m;
        C0784m0 c0784m0 = this.f4939i;
        if (c0784m0 == null || (menuC1157m = c0784m0.f4925f) == null) {
            return false;
        }
        menuC1157m.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuC1157m.performShortcut(i7, keyEvent, 0);
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: l */
    public final void mo2333l(boolean z6) {
        if (this.f4938h) {
            return;
        }
        int i7 = z6 ? 4 : 0;
        C1274k3 c1274k3 = (C1274k3) this.f4935e;
        int i8 = c1274k3.f6325b;
        this.f4938h = true;
        c1274k3.m3193a((i7 & 4) | (i8 & (-5)));
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: m */
    public final void mo2334m(boolean z6) {
        C1095l c1095l;
        this.f4950t = z6;
        if (z6 || (c1095l = this.f4949s) == null) {
            return;
        }
        c1095l.m2963a();
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: n */
    public final void mo2335n(CharSequence charSequence) {
        C1274k3 c1274k3 = (C1274k3) this.f4935e;
        if (c1274k3.f6330g) {
            return;
        }
        Toolbar toolbar = c1274k3.f6324a;
        c1274k3.f6331h = charSequence;
        if ((c1274k3.f6325b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c1274k3.f6330g) {
                AbstractC1945z0.m4475q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: o */
    public final AbstractC1085b mo2336o(C0170o2 c0170o2) {
        C0784m0 c0784m0 = this.f4939i;
        if (c0784m0 != null) {
            c0784m0.mo2356a();
        }
        this.f4933c.setHideOnContentScrollEnabled(false);
        this.f4936f.m196e();
        C0784m0 c0784m02 = new C0784m0(this, this.f4936f.getContext(), c0170o2);
        MenuC1157m menuC1157m = c0784m02.f4925f;
        menuC1157m.m3042y();
        try {
            if (!((InterfaceC1084a) c0784m02.f4926g.f862d).mo596e(c0784m02, menuC1157m)) {
                return null;
            }
            this.f4939i = c0784m02;
            c0784m02.mo2362g();
            this.f4936f.m194c(c0784m02);
            m2372p(true);
            return c0784m02;
        } finally {
            menuC1157m.m3041x();
        }
    }

    /* renamed from: p */
    public final void m2372p(boolean z6) {
        C1886g1 c1886g1M198i;
        C1886g1 c1886g1M198i2;
        if (z6) {
            if (!this.f4947q) {
                this.f4947q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4933c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m2375s(false);
            }
        } else if (this.f4947q) {
            this.f4947q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4933c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m2375s(false);
        }
        ActionBarContainer actionBarContainer = this.f4934d;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4316c(actionBarContainer)) {
            if (z6) {
                ((C1274k3) this.f4935e).f6324a.setVisibility(4);
                this.f4936f.setVisibility(0);
                return;
            } else {
                ((C1274k3) this.f4935e).f6324a.setVisibility(0);
                this.f4936f.setVisibility(8);
                return;
            }
        }
        if (z6) {
            C1274k3 c1274k3 = (C1274k3) this.f4935e;
            c1886g1M198i = AbstractC1945z0.m4459a(c1274k3.f6324a);
            c1886g1M198i.m4265a(0.0f);
            c1886g1M198i.m4267c(100L);
            c1886g1M198i.m4268d(new C1094k(c1274k3, 4));
            c1886g1M198i2 = this.f4936f.m198i(0, 200L);
        } else {
            C1274k3 c1274k32 = (C1274k3) this.f4935e;
            C1886g1 c1886g1M4459a = AbstractC1945z0.m4459a(c1274k32.f6324a);
            c1886g1M4459a.m4265a(1.0f);
            c1886g1M4459a.m4267c(200L);
            c1886g1M4459a.m4268d(new C1094k(c1274k32, 0));
            c1886g1M198i = this.f4936f.m198i(8, 100L);
            c1886g1M198i2 = c1886g1M4459a;
        }
        C1095l c1095l = new C1095l();
        ArrayList arrayList = c1095l.f5841a;
        arrayList.add(c1886g1M198i);
        View view = (View) c1886g1M198i.f7815a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c1886g1M198i2.f7815a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c1886g1M198i2);
        c1095l.m2964b();
    }

    /* renamed from: q */
    public final void m2373q(View view) {
        InterfaceC1242e1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.sekolah.cbt.R.id.decor_content_parent);
        this.f4933c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.sekolah.cbt.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC1242e1) {
            wrapper = (InterfaceC1242e1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f4935e = wrapper;
        this.f4936f = (ActionBarContextView) view.findViewById(com.sekolah.cbt.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.sekolah.cbt.R.id.action_bar_container);
        this.f4934d = actionBarContainer;
        InterfaceC1242e1 interfaceC1242e1 = this.f4935e;
        if (interfaceC1242e1 == null || this.f4936f == null || actionBarContainer == null) {
            throw new IllegalStateException(C0786n0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((C1274k3) interfaceC1242e1).f6324a.getContext();
        this.f4931a = context;
        if ((((C1274k3) this.f4935e).f6325b & 4) != 0) {
            this.f4938h = true;
        }
        Context context2 = C0235o.m834b(context).f1437a;
        int i7 = context2.getApplicationInfo().targetSdkVersion;
        this.f4935e.getClass();
        m2374r(context2.getResources().getBoolean(com.sekolah.cbt.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f4931a.obtainStyledAttributes(null, AbstractC0735a.f4711a, com.sekolah.cbt.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4933c;
            if (!actionBarOverlayLayout2.f269j) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f4951u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f4934d;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1909n0.m4356s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: r */
    public final void m2374r(boolean z6) {
        if (z6) {
            this.f4934d.setTabContainer(null);
            ((C1274k3) this.f4935e).getClass();
        } else {
            ((C1274k3) this.f4935e).getClass();
            this.f4934d.setTabContainer(null);
        }
        this.f4935e.getClass();
        ((C1274k3) this.f4935e).f6324a.setCollapsible(false);
        this.f4933c.setHasNonEmbeddedTabs(false);
    }

    /* renamed from: s */
    public final void m2375s(boolean z6) {
        boolean z7 = this.f4946p;
        boolean z8 = this.f4947q;
        C0001a c0001a = this.f4954x;
        View view = this.f4937g;
        if (!z8 && z7) {
            if (this.f4948r) {
                this.f4948r = false;
                C1095l c1095l = this.f4949s;
                if (c1095l != null) {
                    c1095l.m2963a();
                }
                int i7 = this.f4944n;
                C0782l0 c0782l0 = this.f4952v;
                if (i7 != 0 || (!this.f4950t && !z6)) {
                    c0782l0.mo2354a();
                    return;
                }
                this.f4934d.setAlpha(1.0f);
                this.f4934d.setTransitioning(true);
                C1095l c1095l2 = new C1095l();
                float f7 = -this.f4934d.getHeight();
                if (z6) {
                    this.f4934d.getLocationInWindow(new int[]{0, 0});
                    f7 -= r12[1];
                }
                C1886g1 c1886g1M4459a = AbstractC1945z0.m4459a(this.f4934d);
                c1886g1M4459a.m4269e(f7);
                View view2 = (View) c1886g1M4459a.f7815a.get();
                if (view2 != null) {
                    AbstractC1882f1.m4261a(view2.animate(), c0001a != null ? new C0829b(c0001a, view2) : null);
                }
                boolean z9 = c1095l2.f5845e;
                ArrayList arrayList = c1095l2.f5841a;
                if (!z9) {
                    arrayList.add(c1886g1M4459a);
                }
                if (this.f4945o && view != null) {
                    C1886g1 c1886g1M4459a2 = AbstractC1945z0.m4459a(view);
                    c1886g1M4459a2.m4269e(f7);
                    if (!c1095l2.f5845e) {
                        arrayList.add(c1886g1M4459a2);
                    }
                }
                boolean z10 = c1095l2.f5845e;
                if (!z10) {
                    c1095l2.f5843c = f4929y;
                }
                if (!z10) {
                    c1095l2.f5842b = 250L;
                }
                if (!z10) {
                    c1095l2.f5844d = c0782l0;
                }
                this.f4949s = c1095l2;
                c1095l2.m2964b();
                return;
            }
            return;
        }
        if (this.f4948r) {
            return;
        }
        this.f4948r = true;
        C1095l c1095l3 = this.f4949s;
        if (c1095l3 != null) {
            c1095l3.m2963a();
        }
        this.f4934d.setVisibility(0);
        int i8 = this.f4944n;
        C0782l0 c0782l02 = this.f4953w;
        if (i8 == 0 && (this.f4950t || z6)) {
            this.f4934d.setTranslationY(0.0f);
            float f8 = -this.f4934d.getHeight();
            if (z6) {
                this.f4934d.getLocationInWindow(new int[]{0, 0});
                f8 -= r12[1];
            }
            this.f4934d.setTranslationY(f8);
            C1095l c1095l4 = new C1095l();
            C1886g1 c1886g1M4459a3 = AbstractC1945z0.m4459a(this.f4934d);
            c1886g1M4459a3.m4269e(0.0f);
            View view3 = (View) c1886g1M4459a3.f7815a.get();
            if (view3 != null) {
                AbstractC1882f1.m4261a(view3.animate(), c0001a != null ? new C0829b(c0001a, view3) : null);
            }
            boolean z11 = c1095l4.f5845e;
            ArrayList arrayList2 = c1095l4.f5841a;
            if (!z11) {
                arrayList2.add(c1886g1M4459a3);
            }
            if (this.f4945o && view != null) {
                view.setTranslationY(f8);
                C1886g1 c1886g1M4459a4 = AbstractC1945z0.m4459a(view);
                c1886g1M4459a4.m4269e(0.0f);
                if (!c1095l4.f5845e) {
                    arrayList2.add(c1886g1M4459a4);
                }
            }
            boolean z12 = c1095l4.f5845e;
            if (!z12) {
                c1095l4.f5843c = f4930z;
            }
            if (!z12) {
                c1095l4.f5842b = 250L;
            }
            if (!z12) {
                c1095l4.f5844d = c0782l02;
            }
            this.f4949s = c1095l4;
            c1095l4.m2964b();
        } else {
            this.f4934d.setAlpha(1.0f);
            this.f4934d.setTranslationY(0.0f);
            if (this.f4945o && view != null) {
                view.setTranslationY(0.0f);
            }
            c0782l02.mo2354a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4933c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1903l0.m4323c(actionBarOverlayLayout);
        }
    }

    public C0786n0(Dialog dialog) {
        new ArrayList();
        this.f4943m = new ArrayList();
        this.f4944n = 0;
        this.f4945o = true;
        this.f4948r = true;
        this.f4952v = new C0782l0(this, 0);
        this.f4953w = new C0782l0(this, 1);
        this.f4954x = new C0001a(10, this);
        m2373q(dialog.getWindow().getDecorView());
    }
}
