package androidx.compose.p008ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0333t0;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p011b1.InterfaceC0454s0;
import p033e0.C0738c;
import p049g0.C0838b;
import p055g6.AbstractC0884i;
import p055g6.C0880e;
import p055g6.C0881f;
import p071i6.AbstractC1019a;
import p071i6.AbstractC1023b0;
import p071i6.AbstractC1074v;
import p071i6.C1033e1;
import p071i6.C1034f;
import p071i6.C1083z0;
import p071i6.InterfaceC1031e;
import p079j6.AbstractC1138d;
import p079j6.C1137c;
import p081k0.C1175e;
import p093l5.C1384g;
import p093l5.C1386i;
import p110n6.C1510d;
import p124p5.C1635e;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p125p6.C1644d;
import p179x4.AbstractC2167e;
import p187z.AbstractC2259p;
import p187z.C2240i1;
import p187z.C2242j0;
import p187z.C2251m0;
import p187z.EnumC2228e1;
import p187z.InterfaceC2247l;
import p187z.InterfaceC2254n0;
import p187z.InterfaceC2256o;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class AbstractComposeView extends ViewGroup {

    /* renamed from: c */
    public WeakReference f558c;

    /* renamed from: d */
    public IBinder f559d;

    /* renamed from: e */
    public InterfaceC2256o f560e;

    /* renamed from: f */
    public AbstractC2259p f561f;

    /* renamed from: g */
    public C0132f2 f562g;

    /* renamed from: h */
    public boolean f563h;

    /* renamed from: i */
    public boolean f564i;

    /* renamed from: j */
    public boolean f565j;

    public AbstractComposeView(Context context) {
        this(context, null, 6, 0);
    }

    private final void setParentContext(AbstractC2259p abstractC2259p) {
        if (this.f561f != abstractC2259p) {
            this.f561f = abstractC2259p;
            if (abstractC2259p != null) {
                this.f558c = null;
            }
            InterfaceC2256o interfaceC2256o = this.f560e;
            if (interfaceC2256o != null) {
                interfaceC2256o.mo355a();
                this.f560e = null;
                if (isAttachedToWindow()) {
                    m280c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f559d != iBinder) {
            this.f559d = iBinder;
            this.f558c = null;
        }
    }

    /* renamed from: a */
    public abstract void mo278a(InterfaceC2247l interfaceC2247l, int i7);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        m279b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        m279b();
        return super.addViewInLayout(view, i7, layoutParams);
    }

    /* renamed from: b */
    public final void m279b() {
        if (this.f564i) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    /* renamed from: c */
    public final void m280c() {
        if (this.f560e == null) {
            try {
                this.f564i = true;
                this.f560e = AbstractC0138g3.m423a(this, m283f(), new C0838b(-656146368, true, new C0104a(0, this)));
            } finally {
                this.f564i = false;
            }
        }
    }

    /* renamed from: d */
    public void mo281d(int i7, int i8, int i9, int i10, boolean z6) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i9 - i7) - getPaddingRight(), (i10 - i8) - getPaddingBottom());
        }
    }

    /* renamed from: e */
    public void mo282e(int i7, int i8) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i7, i8);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i7) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i7)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i8) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i8)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final AbstractC2259p m283f() {
        C2240i1 c2240i1;
        InterfaceC1639i interfaceC1639i;
        final C0106a1 c0106a1;
        AbstractC2259p abstractC2259pM375b = this.f561f;
        if (abstractC2259pM375b == null) {
            abstractC2259pM375b = AbstractC0113b3.m375b(this);
            if (abstractC2259pM375b == null) {
                for (ViewParent parent = getParent(); abstractC2259pM375b == null && (parent instanceof View); parent = parent.getParent()) {
                    abstractC2259pM375b = AbstractC0113b3.m375b((View) parent);
                }
            }
            if (abstractC2259pM375b != null) {
                AbstractC2259p abstractC2259p = (!(abstractC2259pM375b instanceof C2240i1) || ((EnumC2228e1) ((C2240i1) abstractC2259pM375b).f9183r.getValue()).compareTo(EnumC2228e1.f9114d) > 0) ? abstractC2259pM375b : null;
                if (abstractC2259p != null) {
                    this.f558c = new WeakReference(abstractC2259p);
                }
            } else {
                abstractC2259pM375b = null;
            }
            if (abstractC2259pM375b == null) {
                WeakReference weakReference = this.f558c;
                if (weakReference == null || (abstractC2259pM375b = (AbstractC2259p) weakReference.get()) == null || ((abstractC2259pM375b instanceof C2240i1) && ((EnumC2228e1) ((C2240i1) abstractC2259pM375b).f9183r.getValue()).compareTo(EnumC2228e1.f9114d) <= 0)) {
                    abstractC2259pM375b = null;
                }
                if (abstractC2259pM375b == null) {
                    if (!isAttachedToWindow()) {
                        throw new IllegalStateException(("Cannot locate windowRecomposer; View " + this + " is not attached to a window").toString());
                    }
                    Object parent2 = getParent();
                    final View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC2259p abstractC2259pM375b2 = AbstractC0113b3.m375b(view);
                    if (abstractC2259pM375b2 == null) {
                        ((C0182r2) AbstractC0194u2.f932a.get()).getClass();
                        C1640j c1640j = C1640j.f7131c;
                        C1384g c1384g = C0208y0.f958o;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            interfaceC1639i = (InterfaceC1639i) C0208y0.f958o.getValue();
                        } else {
                            interfaceC1639i = (InterfaceC1639i) C0208y0.f959p.get();
                            if (interfaceC1639i == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        InterfaceC1639i interfaceC1639iMo360q = interfaceC1639i.mo360q(c1640j);
                        InterfaceC2254n0 interfaceC2254n0 = (InterfaceC2254n0) interfaceC1639iMo360q.mo358l(C2251m0.f9238d);
                        int i7 = 0;
                        if (interfaceC2254n0 != null) {
                            C0106a1 c0106a12 = new C0106a1(interfaceC2254n0);
                            C2242j0 c2242j0 = (C2242j0) c0106a12.f723e;
                            synchronized (c2242j0.f9188a) {
                                c2242j0.f9191d = false;
                                c0106a1 = c0106a12;
                            }
                        } else {
                            c0106a1 = 0;
                        }
                        final C2331m c2331m = new C2331m();
                        C0177q1 c0177q1 = (C0177q1) interfaceC1639iMo360q.mo358l(C1175e.f6091c);
                        if (c0177q1 == null) {
                            c0177q1 = new C0177q1();
                            c2331m.f9483c = c0177q1;
                        }
                        if (c0106a1 != 0) {
                            c1640j = c0106a1;
                        }
                        InterfaceC1639i interfaceC1639iMo360q2 = interfaceC1639iMo360q.mo360q(c1640j).mo360q(c0177q1);
                        final C2240i1 c2240i12 = new C2240i1(interfaceC1639iMo360q2);
                        synchronized (c2240i12.f9167b) {
                            c2240i12.f9182q = true;
                        }
                        final C1510d c1510dM2908a = AbstractC1074v.m2908a(interfaceC1639iMo360q2);
                        C0738c c0738c = new C0738c(new C0880e(0, new C0881f(AbstractC0884i.m2563k0(view, C0333t0.f1787d), C0333t0.f1788e)));
                        InterfaceC0332t interfaceC0332t = (InterfaceC0332t) (!c0738c.hasNext() ? null : c0738c.next());
                        AbstractC0322o lifecycle = interfaceC0332t != null ? interfaceC0332t.getLifecycle() : null;
                        if (lifecycle == null) {
                            throw new IllegalStateException(("ViewTreeLifecycleOwner not found from " + view).toString());
                        }
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0198v2(view, c2240i12));
                        lifecycle.mo1038a(new InterfaceC0328r() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2
                            @Override // androidx.lifecycle.InterfaceC0328r
                            /* renamed from: c */
                            public final void mo129c(InterfaceC0332t interfaceC0332t2, EnumC0318m enumC0318m) {
                                boolean z6;
                                int i8 = AbstractC0202w2.f942a[enumC0318m.ordinal()];
                                InterfaceC1031e interfaceC1031eM4907e = null;
                                if (i8 == 1) {
                                    AbstractC1074v.m2917j(c1510dM2908a, null, new C0210y2(c2331m, c2240i12, interfaceC0332t2, this, view, null), 1);
                                    return;
                                }
                                if (i8 != 2) {
                                    if (i8 != 3) {
                                        if (i8 != 4) {
                                            return;
                                        }
                                        c2240i12.m4906d();
                                        return;
                                    } else {
                                        C2240i1 c2240i13 = c2240i12;
                                        synchronized (c2240i13.f9167b) {
                                            c2240i13.f9182q = true;
                                        }
                                        return;
                                    }
                                }
                                C0106a1 c0106a13 = c0106a1;
                                if (c0106a13 != null) {
                                    C2242j0 c2242j02 = (C2242j0) c0106a13.f723e;
                                    synchronized (c2242j02.f9188a) {
                                        try {
                                            synchronized (c2242j02.f9188a) {
                                                z6 = c2242j02.f9191d;
                                            }
                                            if (!z6) {
                                                ArrayList arrayList = c2242j02.f9189b;
                                                c2242j02.f9189b = c2242j02.f9190c;
                                                c2242j02.f9190c = arrayList;
                                                c2242j02.f9191d = true;
                                                int size = arrayList.size();
                                                for (int i9 = 0; i9 < size; i9++) {
                                                    ((InterfaceC1634d) arrayList.get(i9)).mo2562g(C1386i.f6605a);
                                                }
                                                arrayList.clear();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                C2240i1 c2240i14 = c2240i12;
                                synchronized (c2240i14.f9167b) {
                                    if (c2240i14.f9182q) {
                                        c2240i14.f9182q = false;
                                        interfaceC1031eM4907e = c2240i14.m4907e();
                                    }
                                }
                                if (interfaceC1031eM4907e != null) {
                                    ((C1034f) interfaceC1031eM4907e).mo2562g(C1386i.f6605a);
                                }
                            }
                        });
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, c2240i12);
                        Handler handler = view.getHandler();
                        int i8 = AbstractC1138d.f5908a;
                        InterfaceC1639i interfaceC1639i2 = new C1137c(handler, "windowRecomposer cleanup", false).f5907h;
                        C0190t2 c0190t2 = new C0190t2(c2240i12, view, interfaceC1634d, i7);
                        if ((2 & 1) != 0) {
                            interfaceC1639i2 = C1640j.f7131c;
                        }
                        int i9 = 2;
                        int i10 = (2 & 2) != 0 ? 1 : 4;
                        InterfaceC1639i interfaceC1639iM2912e = AbstractC1074v.m2912e(C1640j.f7131c, interfaceC1639i2, true);
                        C1644d c1644d = AbstractC1023b0.f5694a;
                        if (interfaceC1639iM2912e != c1644d && interfaceC1639iM2912e.mo358l(C1635e.f7130c) == null) {
                            interfaceC1639iM2912e = interfaceC1639iM2912e.mo360q(c1644d);
                        }
                        AbstractC1019a c1083z0 = i10 == 2 ? new C1083z0(interfaceC1639iM2912e, c0190t2) : new C1033e1(interfaceC1639iM2912e, true);
                        c1083z0.m2845V(i10, c1083z0, c0190t2);
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0137g2(i9, c1083z0));
                        c2240i1 = c2240i12;
                    } else {
                        if (!(abstractC2259pM375b2 instanceof C2240i1)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c2240i1 = (C2240i1) abstractC2259pM375b2;
                    }
                    interfaceC1634d = ((EnumC2228e1) c2240i1.f9183r.getValue()).compareTo(EnumC2228e1.f9114d) > 0 ? c2240i1 : null;
                    if (interfaceC1634d != null) {
                        this.f558c = new WeakReference(interfaceC1634d);
                    }
                    return c2240i1;
                }
            }
        }
        return abstractC2259pM375b;
    }

    public final boolean getHasComposition() {
        return this.f560e != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f563h;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f565j || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            m280c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        mo281d(i7, i8, i9, i10, z6);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        m280c();
        mo282e(i7, i8);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i7);
    }

    public final void setParentCompositionContext(AbstractC2259p abstractC2259p) {
        setParentContext(abstractC2259p);
    }

    public final void setShowLayoutBounds(boolean z6) {
        this.f563h = z6;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((InterfaceC0454s0) childAt).setShowLayoutBounds(z6);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z6) {
        super.setTransitionGroup(z6);
        this.f565j = true;
    }

    public final void setViewCompositionStrategy(InterfaceC0142h2 interfaceC0142h2) {
        C0132f2 c0132f2 = this.f562g;
        if (c0132f2 != null) {
            c0132f2.invoke();
        }
        ((AbstractC0148j0) interfaceC0142h2).getClass();
        ViewOnAttachStateChangeListenerC0137g2 viewOnAttachStateChangeListenerC0137g2 = new ViewOnAttachStateChangeListenerC0137g2(0, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0137g2);
        C0127e2 c0127e2 = new C0127e2(0);
        AbstractC2167e.m4827d(this).f9373a.add(c0127e2);
        this.f562g = new C0132f2(this, viewOnAttachStateChangeListenerC0137g2, c0127e2, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ AbstractComposeView(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7) {
        m279b();
        super.addView(view, i7);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i7, ViewGroup.LayoutParams layoutParams, boolean z6) {
        m279b();
        return super.addViewInLayout(view, i7, layoutParams, z6);
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC0137g2 viewOnAttachStateChangeListenerC0137g2 = new ViewOnAttachStateChangeListenerC0137g2(0, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0137g2);
        C0127e2 c0127e2 = new C0127e2(0);
        AbstractC2167e.m4827d(this).f9373a.add(c0127e2);
        this.f562g = new C0132f2(this, viewOnAttachStateChangeListenerC0137g2, c0127e2, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, int i8) {
        m279b();
        super.addView(view, i7, i8);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m279b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        m279b();
        super.addView(view, i7, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
