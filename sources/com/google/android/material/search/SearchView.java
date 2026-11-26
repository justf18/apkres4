package com.google.android.material.search;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.activity.AbstractC0068h;
import androidx.activity.C0062b;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.emoji2.text.C0241u;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import com.sekolah.cbt.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p043f2.AbstractC0818b;
import p043f2.InterfaceC0817a;
import p045f4.C0829b;
import p048g.AbstractC0836a;
import p056h.C0888a;
import p062h5.C0963w;
import p062h5.ViewOnTouchListenerC0948h;
import p070i5.AbstractC1018a;
import p087l.InterfaceC1259h3;
import p098m2.AbstractC1428b;
import p108n4.C1505a;
import p138r4.AbstractC1769e0;
import p138r4.C1770f;
import p138r4.C1792x;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p151t2.InterfaceC1935w;
import p153t4.C1960c;
import p153t4.C1964g;
import p153t4.InterfaceC1959b;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;
import p192z4.C2311e;
import p192z4.C2313g;
import p192z4.C2318l;
import p192z4.EnumC2314h;
import p192z4.RunnableC2309c;
import p192z4.ViewOnClickListenerC2308b;
import p192z4.ViewOnTouchListenerC2312f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SearchView extends FrameLayout implements InterfaceC0817a, InterfaceC1959b {

    /* renamed from: F */
    public static final /* synthetic */ int f3705F = 0;

    /* renamed from: A */
    public final int f3706A;

    /* renamed from: B */
    public boolean f3707B;

    /* renamed from: C */
    public boolean f3708C;

    /* renamed from: D */
    public EnumC2314h f3709D;

    /* renamed from: E */
    public HashMap f3710E;

    /* renamed from: c */
    public final View f3711c;

    /* renamed from: d */
    public final ClippableRoundedCornerLayout f3712d;

    /* renamed from: e */
    public final View f3713e;

    /* renamed from: f */
    public final View f3714f;

    /* renamed from: g */
    public final FrameLayout f3715g;

    /* renamed from: h */
    public final FrameLayout f3716h;

    /* renamed from: i */
    public final MaterialToolbar f3717i;

    /* renamed from: j */
    public final Toolbar f3718j;

    /* renamed from: k */
    public final TextView f3719k;

    /* renamed from: l */
    public final EditText f3720l;

    /* renamed from: m */
    public final ImageButton f3721m;

    /* renamed from: n */
    public final View f3722n;

    /* renamed from: o */
    public final TouchObserverFrameLayout f3723o;

    /* renamed from: p */
    public final boolean f3724p;

    /* renamed from: q */
    public final C2318l f3725q;

    /* renamed from: r */
    public final C0241u f3726r;

    /* renamed from: s */
    public final boolean f3727s;

    /* renamed from: t */
    public final C1505a f3728t;

    /* renamed from: u */
    public final LinkedHashSet f3729u;

    /* renamed from: v */
    public SearchBar f3730v;

    /* renamed from: w */
    public int f3731w;

    /* renamed from: x */
    public boolean f3732x;

    /* renamed from: y */
    public boolean f3733y;

    /* renamed from: z */
    public boolean f3734z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class Behavior extends AbstractC0818b {
        public Behavior() {
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: h */
        public final boolean mo1823h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.f3730v != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public static /* synthetic */ void m1999e(SearchView searchView, C1879e2 c1879e2) {
        int iM4258d = c1879e2.m4258d();
        searchView.setUpStatusBarSpacer(iM4258d);
        if (searchView.f3708C) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(iM4258d > 0);
    }

    private Window getActivityWindow() {
        Activity activity;
        Context context = getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f3730v;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z6) {
        this.f3714f.setVisibility(z6 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f7) {
        View view;
        C1505a c1505a = this.f3728t;
        if (c1505a == null || (view = this.f3713e) == null) {
            return;
        }
        view.setBackgroundColor(c1505a.m3602a(this.f3706A, f7));
    }

    private void setUpHeaderLayout(int i7) {
        if (i7 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.f3715g;
            frameLayout.addView(layoutInflaterFrom.inflate(i7, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i7) {
        View view = this.f3714f;
        if (view.getLayoutParams().height != i7) {
            view.getLayoutParams().height = i7;
            view.requestLayout();
        }
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: a */
    public final void mo1870a() {
        if (m2003i()) {
            return;
        }
        C2318l c2318l = this.f3725q;
        C1964g c1964g = c2318l.f9464m;
        C0062b c0062b = c1964g.f7913f;
        c1964g.f7913f = null;
        if (Build.VERSION.SDK_INT < 34 || this.f3730v == null || c0062b == null) {
            m2001g();
            return;
        }
        long totalDuration = c2318l.m5091j().getTotalDuration();
        C1964g c1964g2 = c2318l.f9464m;
        AnimatorSet animatorSetM4481a = c1964g2.m4481a(c2318l.f9466o);
        animatorSetM4481a.setDuration(totalDuration);
        animatorSetM4481a.start();
        c1964g2.f7921i = 0.0f;
        c1964g2.f7922j = null;
        c1964g2.f7923k = null;
        if (c2318l.f9465n != null) {
            c2318l.m5084c(false).start();
            c2318l.f9465n.resume();
        }
        c2318l.f9465n = null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (this.f3724p) {
            this.f3723o.addView(view, i7, layoutParams);
        } else {
            super.addView(view, i7, layoutParams);
        }
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: b */
    public final void mo1871b(C0062b c0062b) {
        if (m2003i() || this.f3730v == null) {
            return;
        }
        C2318l c2318l = this.f3725q;
        C1964g c1964g = c2318l.f9464m;
        SearchBar searchBar = c2318l.f9466o;
        c1964g.f7913f = c0062b;
        float f7 = c0062b.f130b;
        View view = c1964g.f7909b;
        c1964g.f7922j = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        if (searchBar != null) {
            c1964g.f7923k = AbstractC1769e0.m4081b(view, searchBar);
        }
        c1964g.f7921i = f7;
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: c */
    public final void mo1872c(C0062b c0062b) {
        if (m2003i() || this.f3730v == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        C2318l c2318l = this.f3725q;
        SearchView searchView = c2318l.f9452a;
        float f7 = c0062b.f131c;
        if (f7 <= 0.0f) {
            return;
        }
        C1964g c1964g = c2318l.f9464m;
        SearchBar searchBar = c2318l.f9466o;
        float cornerSize = searchBar.getCornerSize();
        C0062b c0062b2 = c1964g.f7913f;
        c1964g.f7913f = c0062b;
        if (c0062b2 != null) {
            if (searchBar.getVisibility() != 4) {
                searchBar.setVisibility(4);
            }
            boolean z6 = c0062b.f132d == 0;
            float f8 = c0062b.f130b;
            float f9 = c1964g.f7919g;
            float interpolation = c1964g.f7908a.getInterpolation(f7);
            View view = c1964g.f7909b;
            float width = view.getWidth();
            float height = view.getHeight();
            if (width > 0.0f && height > 0.0f) {
                float fM4803a = AbstractC2156a.m4803a(1.0f, 0.9f, interpolation);
                float fM4803a2 = AbstractC2156a.m4803a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f9), interpolation) * (z6 ? 1 : -1);
                float fMin = Math.min(Math.max(0.0f, ((height - (fM4803a * height)) / 2.0f) - f9), c1964g.f7920h);
                float f10 = f8 - c1964g.f7921i;
                float fM4803a3 = AbstractC2156a.m4803a(0.0f, fMin, Math.abs(f10) / height) * Math.signum(f10);
                view.setScaleX(fM4803a);
                view.setScaleY(fM4803a);
                view.setTranslationX(fM4803a2);
                view.setTranslationY(fM4803a3);
                if (view instanceof ClippableRoundedCornerLayout) {
                    ((ClippableRoundedCornerLayout) view).m1972a(r17.getLeft(), r17.getTop(), r17.getRight(), r17.getBottom(), AbstractC2156a.m4803a(c1964g.m4482b(), cornerSize, interpolation));
                }
            }
        }
        AnimatorSet animatorSet = c2318l.f9465n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (f7 * animatorSet.getDuration()));
            return;
        }
        if (searchView.m2002h()) {
            searchView.m2000f();
        }
        if (searchView.f3732x) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            c2318l.m5083b(animatorSet2);
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(C1792x.m4099a(false, AbstractC2156a.f8731b));
            c2318l.f9465n = animatorSet2;
            animatorSet2.start();
            c2318l.f9465n.pause();
        }
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: d */
    public final void mo1873d() {
        if (m2003i() || this.f3730v == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        C2318l c2318l = this.f3725q;
        C1964g c1964g = c2318l.f9464m;
        SearchBar searchBar = c2318l.f9466o;
        C0062b c0062b = c1964g.f7913f;
        c1964g.f7913f = null;
        if (c0062b != null) {
            AnimatorSet animatorSetM4481a = c1964g.m4481a(searchBar);
            View view = c1964g.f7909b;
            if (view instanceof ClippableRoundedCornerLayout) {
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) view;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), c1964g.m4482b());
                valueAnimatorOfFloat.addUpdateListener(new C0829b(3, clippableRoundedCornerLayout));
                animatorSetM4481a.playTogether(valueAnimatorOfFloat);
            }
            animatorSetM4481a.setDuration(c1964g.f7912e);
            animatorSetM4481a.start();
            c1964g.f7921i = 0.0f;
            c1964g.f7922j = null;
            c1964g.f7923k = null;
        }
        AnimatorSet animatorSet = c2318l.f9465n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        c2318l.f9465n = null;
    }

    /* renamed from: f */
    public final void m2000f() {
        this.f3720l.post(new RunnableC2309c(this, 1));
    }

    /* renamed from: g */
    public final void m2001g() {
        if (this.f3709D.equals(EnumC2314h.f9440d) || this.f3709D.equals(EnumC2314h.f9439c)) {
            return;
        }
        this.f3725q.m5091j();
    }

    public C1964g getBackHelper() {
        return this.f3725q.f9464m;
    }

    @Override // p043f2.InterfaceC0817a
    public AbstractC0818b getBehavior() {
        return new Behavior();
    }

    public EnumC2314h getCurrentTransitionState() {
        return this.f3709D;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.f3720l;
    }

    public CharSequence getHint() {
        return this.f3720l.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f3719k;
    }

    public CharSequence getSearchPrefixText() {
        return this.f3719k.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f3731w;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f3720l.getText();
    }

    public Toolbar getToolbar() {
        return this.f3717i;
    }

    /* renamed from: h */
    public final boolean m2002h() {
        return this.f3731w == 48;
    }

    /* renamed from: i */
    public final boolean m2003i() {
        return this.f3709D.equals(EnumC2314h.f9440d) || this.f3709D.equals(EnumC2314h.f9439c);
    }

    /* renamed from: j */
    public final void m2004j() {
        if (this.f3734z) {
            this.f3720l.postDelayed(new RunnableC2309c(this, 0), 100L);
        }
    }

    /* renamed from: k */
    public final void m2005k(EnumC2314h enumC2314h, boolean z6) {
        if (this.f3709D.equals(enumC2314h)) {
            return;
        }
        if (z6) {
            if (enumC2314h == EnumC2314h.f9442f) {
                setModalForAccessibility(true);
            } else if (enumC2314h == EnumC2314h.f9440d) {
                setModalForAccessibility(false);
            }
        }
        this.f3709D = enumC2314h;
        Iterator it = new LinkedHashSet(this.f3729u).iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        m2008n(enumC2314h);
    }

    /* renamed from: l */
    public final void m2006l() {
        if (this.f3709D.equals(EnumC2314h.f9442f)) {
            return;
        }
        EnumC2314h enumC2314h = this.f3709D;
        EnumC2314h enumC2314h2 = EnumC2314h.f9441e;
        if (enumC2314h.equals(enumC2314h2)) {
            return;
        }
        final C2318l c2318l = this.f3725q;
        SearchView searchView = c2318l.f9452a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = c2318l.f9454c;
        if (c2318l.f9466o == null) {
            if (searchView.m2002h()) {
                searchView.postDelayed(new RunnableC2309c(searchView, 3), 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            final int i7 = 1;
            clippableRoundedCornerLayout.post(new Runnable() { // from class: z4.j
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            C2318l c2318l2 = c2318l;
                            AnimatorSet animatorSetM5085d = c2318l2.m5085d(true);
                            animatorSetM5085d.addListener(new C2317k(c2318l2, 0));
                            animatorSetM5085d.start();
                            break;
                        default:
                            C2318l c2318l3 = c2318l;
                            c2318l3.f9454c.setTranslationY(r1.getHeight());
                            AnimatorSet animatorSetM5089h = c2318l3.m5089h(true);
                            animatorSetM5089h.addListener(new C2317k(c2318l3, 2));
                            animatorSetM5089h.start();
                            break;
                    }
                }
            });
            return;
        }
        EditText editText = c2318l.f9460i;
        if (searchView.m2002h()) {
            searchView.m2004j();
        }
        searchView.setTransitionState(enumC2314h2);
        Toolbar toolbar = c2318l.f9458g;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (c2318l.f9466o.getMenuResId() == -1 || !searchView.f3733y) {
            toolbar.setVisibility(8);
        } else {
            toolbar.mo258m(c2318l.f9466o.getMenuResId());
            ActionMenuView actionMenuViewM4087h = AbstractC1769e0.m4087h(toolbar);
            if (actionMenuViewM4087h != null) {
                for (int i8 = 0; i8 < actionMenuViewM4087h.getChildCount(); i8++) {
                    View childAt = actionMenuViewM4087h.getChildAt(i8);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setFocusableInTouchMode(false);
                }
            }
            toolbar.setVisibility(0);
        }
        editText.setText(c2318l.f9466o.getText());
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        final int i9 = 0;
        clippableRoundedCornerLayout.post(new Runnable() { // from class: z4.j
            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        C2318l c2318l2 = c2318l;
                        AnimatorSet animatorSetM5085d = c2318l2.m5085d(true);
                        animatorSetM5085d.addListener(new C2317k(c2318l2, 0));
                        animatorSetM5085d.start();
                        break;
                    default:
                        C2318l c2318l3 = c2318l;
                        c2318l3.f9454c.setTranslationY(r1.getHeight());
                        AnimatorSet animatorSetM5089h = c2318l3.m5089h(true);
                        animatorSetM5089h.addListener(new C2317k(c2318l3, 2));
                        animatorSetM5089h.start();
                        break;
                }
            }
        });
    }

    /* renamed from: m */
    public final void m2007m(ViewGroup viewGroup, boolean z6) {
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt != this) {
                if (childAt.findViewById(this.f3712d.getId()) != null) {
                    m2007m((ViewGroup) childAt, z6);
                } else if (z6) {
                    this.f3710E.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1889h0.m4288s(childAt, 4);
                } else {
                    HashMap map = this.f3710E;
                    if (map != null && map.containsKey(childAt)) {
                        int iIntValue = ((Integer) this.f3710E.get(childAt)).intValue();
                        WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4288s(childAt, iIntValue);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.widget.FrameLayout, t4.b] */
    /* renamed from: n */
    public final void m2008n(EnumC2314h enumC2314h) {
        C1960c c1960c;
        if (this.f3730v == null || !this.f3727s) {
            return;
        }
        boolean zEquals = enumC2314h.equals(EnumC2314h.f9442f);
        C0241u c0241u = this.f3726r;
        if (zEquals) {
            C1960c c1960c2 = (C1960c) c0241u.f1449d;
            if (c1960c2 != 0) {
                c1960c2.m4477b((FrameLayout) c0241u.f1450e, (FrameLayout) c0241u.f1451f, false);
                return;
            }
            return;
        }
        if (!enumC2314h.equals(EnumC2314h.f9440d) || (c1960c = (C1960c) c0241u.f1449d) == null) {
            return;
        }
        c1960c.m4478c((FrameLayout) c0241u.f1451f);
    }

    /* renamed from: o */
    public final void m2009o() {
        ImageButton imageButtonM4089j = AbstractC1769e0.m4089j(this.f3717i);
        if (imageButtonM4089j == null) {
            return;
        }
        int i7 = this.f3712d.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM2493h0 = AbstractC0836a.m2493h0(imageButtonM4089j.getDrawable());
        if (drawableM2493h0 instanceof C0888a) {
            C0888a c0888a = (C0888a) drawableM2493h0;
            float f7 = i7;
            if (c0888a.f5325i != f7) {
                c0888a.f5325i = f7;
                c0888a.invalidateSelf();
            }
        }
        if (drawableM2493h0 instanceof C1770f) {
            ((C1770f) drawableM2493h0).m4095a(i7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m32q0(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f3731w = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2313g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2313g c2313g = (C2313g) parcelable;
        super.onRestoreInstanceState(c2313g.f90c);
        setText(c2313g.f9437e);
        setVisible(c2313g.f9438f == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2313g c2313g = new C2313g(super.onSaveInstanceState());
        Editable text = getText();
        c2313g.f9437e = text == null ? null : text.toString();
        c2313g.f9438f = this.f3712d.getVisibility();
        return c2313g;
    }

    public void setAnimatedNavigationIcon(boolean z6) {
        this.f3732x = z6;
    }

    public void setAutoShowKeyboard(boolean z6) {
        this.f3734z = z6;
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        setUpBackgroundViewElevationOverlay(f7);
    }

    public void setHint(CharSequence charSequence) {
        this.f3720l.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z6) {
        this.f3733y = z6;
    }

    public void setModalForAccessibility(boolean z6) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z6) {
            this.f3710E = new HashMap(viewGroup.getChildCount());
        }
        m2007m(viewGroup, z6);
        if (z6) {
            return;
        }
        this.f3710E = null;
    }

    public void setOnMenuItemClickListener(InterfaceC1259h3 interfaceC1259h3) {
        this.f3717i.setOnMenuItemClickListener(interfaceC1259h3);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        TextView textView = this.f3719k;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z6) {
        this.f3708C = true;
        setStatusBarSpacerEnabledInternal(z6);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f3720l.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z6) {
        this.f3717i.setTouchscreenBlocksFocus(z6);
    }

    public void setTransitionState(EnumC2314h enumC2314h) {
        m2005k(enumC2314h, true);
    }

    public void setUseWindowInsetsController(boolean z6) {
        this.f3707B = z6;
    }

    public void setVisible(boolean z6) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f3712d;
        boolean z7 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z6 ? 0 : 8);
        m2009o();
        m2005k(z6 ? EnumC2314h.f9442f : EnumC2314h.f9440d, z7 != z6);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f3730v = searchBar;
        this.f3725q.f9466o = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new ViewOnClickListenerC2308b(this, 1));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new RunnableC2309c(this, 2));
                    this.f3720l.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.f3717i;
        if (materialToolbar != null && !(AbstractC0836a.m2493h0(materialToolbar.getNavigationIcon()) instanceof C0888a)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.f3730v == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableMutate = AbstractC0836a.m2463H(getContext(), defaultNavigationIconResource).mutate();
                if (materialToolbar.getNavigationIconTint() != null) {
                    AbstractC1428b.m3423g(drawableMutate, materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new C1770f(this.f3730v.getNavigationIcon(), drawableMutate));
                m2009o();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        m2008n(getCurrentTransitionState());
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public void setHint(int i7) {
        this.f3720l.setHint(i7);
    }

    public void setText(int i7) {
        this.f3720l.setText(i7);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Material3_SearchView), attributeSet, i7);
        this.f3726r = new C0241u(this);
        this.f3729u = new LinkedHashSet();
        this.f3731w = 16;
        this.f3709D = EnumC2314h.f9440d;
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8252V, i7, R.style.Widget_Material3_SearchView, new int[0]);
        this.f3706A = typedArrayM4092m.getColor(11, 0);
        int resourceId = typedArrayM4092m.getResourceId(16, -1);
        int resourceId2 = typedArrayM4092m.getResourceId(0, -1);
        String string = typedArrayM4092m.getString(3);
        String string2 = typedArrayM4092m.getString(4);
        String string3 = typedArrayM4092m.getString(24);
        boolean z6 = typedArrayM4092m.getBoolean(27, false);
        this.f3732x = typedArrayM4092m.getBoolean(8, true);
        this.f3733y = typedArrayM4092m.getBoolean(7, true);
        boolean z7 = typedArrayM4092m.getBoolean(17, false);
        this.f3734z = typedArrayM4092m.getBoolean(9, true);
        this.f3727s = typedArrayM4092m.getBoolean(10, true);
        typedArrayM4092m.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.f3724p = true;
        this.f3711c = findViewById(R.id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.open_search_view_root);
        this.f3712d = clippableRoundedCornerLayout;
        this.f3713e = findViewById(R.id.open_search_view_background);
        View viewFindViewById = findViewById(R.id.open_search_view_status_bar_spacer);
        this.f3714f = viewFindViewById;
        this.f3715g = (FrameLayout) findViewById(R.id.open_search_view_header_container);
        this.f3716h = (FrameLayout) findViewById(R.id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.open_search_view_toolbar);
        this.f3717i = materialToolbar;
        this.f3718j = (Toolbar) findViewById(R.id.open_search_view_dummy_toolbar);
        this.f3719k = (TextView) findViewById(R.id.open_search_view_search_prefix);
        EditText editText = (EditText) findViewById(R.id.open_search_view_edit_text);
        this.f3720l = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.open_search_view_clear_button);
        this.f3721m = imageButton;
        View viewFindViewById2 = findViewById(R.id.open_search_view_divider);
        this.f3722n = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.open_search_view_content_container);
        this.f3723o = touchObserverFrameLayout;
        this.f3725q = new C2318l(this);
        this.f3728t = new C1505a(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new ViewOnTouchListenerC2312f());
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            editText.setTextAppearance(resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z7) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            materialToolbar.setNavigationOnClickListener(new ViewOnClickListenerC2308b(this, 2));
            if (z6) {
                C0888a c0888a = new C0888a(getContext());
                int iM2460E = AbstractC0836a.m2460E(R.attr.colorOnSurface, this);
                Paint paint = c0888a.f5317a;
                if (iM2460E != paint.getColor()) {
                    paint.setColor(iM2460E);
                    c0888a.invalidateSelf();
                }
                materialToolbar.setNavigationIcon(c0888a);
            }
        }
        imageButton.setOnClickListener(new ViewOnClickListenerC2308b(this, 0));
        editText.addTextChangedListener(new C0963w(this, 2));
        touchObserverFrameLayout.setOnTouchListener(new ViewOnTouchListenerC0948h(1, this));
        AbstractC1769e0.m4085f(materialToolbar, new C2311e(this));
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        final int i8 = marginLayoutParams.leftMargin;
        final int i9 = marginLayoutParams.rightMargin;
        InterfaceC1935w interfaceC1935w = new InterfaceC1935w() { // from class: z4.d
            @Override // p151t2.InterfaceC1935w
            /* renamed from: l */
            public final C1879e2 mo84l(View view, C1879e2 c1879e2) {
                int i10 = SearchView.f3705F;
                int iM4256b = c1879e2.m4256b() + i8;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = iM4256b;
                marginLayoutParams2.rightMargin = c1879e2.m4257c() + i9;
                return c1879e2;
            }
        };
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1909n0.m4358u(viewFindViewById2, interfaceC1935w);
        setUpStatusBarSpacer(getStatusBarHeight());
        AbstractC1909n0.m4358u(viewFindViewById, new C2311e(this));
    }
}
