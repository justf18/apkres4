package p192z4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p008ui.platform.C0127e2;
import androidx.recyclerview.widget.C0376m;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import java.util.WeakHashMap;
import p045f4.C0829b;
import p048g.AbstractC0836a;
import p054g5.C0872e;
import p056h.C0888a;
import p068i3.C1006a;
import p123p4.C1624n;
import p138r4.AbstractC1769e0;
import p138r4.C1770f;
import p138r4.C1776i;
import p138r4.C1792x;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1945z0;
import p153t4.C1964g;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.l */
/* loaded from: classes.dex */
public final class C2318l {

    /* renamed from: a */
    public final SearchView f9452a;

    /* renamed from: b */
    public final View f9453b;

    /* renamed from: c */
    public final ClippableRoundedCornerLayout f9454c;

    /* renamed from: d */
    public final FrameLayout f9455d;

    /* renamed from: e */
    public final FrameLayout f9456e;

    /* renamed from: f */
    public final MaterialToolbar f9457f;

    /* renamed from: g */
    public final Toolbar f9458g;

    /* renamed from: h */
    public final TextView f9459h;

    /* renamed from: i */
    public final EditText f9460i;

    /* renamed from: j */
    public final ImageButton f9461j;

    /* renamed from: k */
    public final View f9462k;

    /* renamed from: l */
    public final TouchObserverFrameLayout f9463l;

    /* renamed from: m */
    public final C1964g f9464m;

    /* renamed from: n */
    public AnimatorSet f9465n;

    /* renamed from: o */
    public SearchBar f9466o;

    public C2318l(SearchView searchView) {
        this.f9452a = searchView;
        this.f9453b = searchView.f3711c;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f3712d;
        this.f9454c = clippableRoundedCornerLayout;
        this.f9455d = searchView.f3715g;
        this.f9456e = searchView.f3716h;
        this.f9457f = searchView.f3717i;
        this.f9458g = searchView.f3718j;
        this.f9459h = searchView.f3719k;
        this.f9460i = searchView.f3720l;
        this.f9461j = searchView.f3721m;
        this.f9462k = searchView.f3722n;
        this.f9463l = searchView.f3723o;
        this.f9464m = new C1964g(clippableRoundedCornerLayout);
    }

    /* renamed from: a */
    public static void m5082a(C2318l c2318l, float f7) {
        ActionMenuView actionMenuViewM4087h;
        c2318l.f9461j.setAlpha(f7);
        c2318l.f9462k.setAlpha(f7);
        c2318l.f9463l.setAlpha(f7);
        if (!c2318l.f9452a.f3733y || (actionMenuViewM4087h = AbstractC1769e0.m4087h(c2318l.f9457f)) == null) {
            return;
        }
        actionMenuViewM4087h.setAlpha(f7);
    }

    /* renamed from: b */
    public final void m5083b(AnimatorSet animatorSet) {
        ImageButton imageButtonM4089j = AbstractC1769e0.m4089j(this.f9457f);
        if (imageButtonM4089j == null) {
            return;
        }
        Drawable drawableM2493h0 = AbstractC0836a.m2493h0(imageButtonM4089j.getDrawable());
        if (!this.f9452a.f3732x) {
            if (drawableM2493h0 instanceof C0888a) {
                C0888a c0888a = (C0888a) drawableM2493h0;
                if (c0888a.f5325i != 1.0f) {
                    c0888a.f5325i = 1.0f;
                    c0888a.invalidateSelf();
                }
            }
            if (drawableM2493h0 instanceof C1770f) {
                ((C1770f) drawableM2493h0).m4095a(1.0f);
                return;
            }
            return;
        }
        if (drawableM2493h0 instanceof C0888a) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new C0829b(5, (C0888a) drawableM2493h0));
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableM2493h0 instanceof C1770f) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new C0829b(6, (C1770f) drawableM2493h0));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
    }

    /* renamed from: c */
    public final AnimatorSet m5084c(boolean z6) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f9457f;
        ImageButton imageButtonM4089j = AbstractC1769e0.m4089j(materialToolbar);
        if (imageButtonM4089j != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m5087f(imageButtonM4089j), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new C1776i(new C0127e2(6), imageButtonM4089j));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m5088g(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(C1776i.m4096a(imageButtonM4089j));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewM4087h = AbstractC1769e0.m4087h(materialToolbar);
        if (actionMenuViewM4087h != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(m5086e(actionMenuViewM4087h), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new C1776i(new C0127e2(6), actionMenuViewM4087h));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(m5088g(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(C1776i.m4096a(actionMenuViewM4087h));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z6 ? 300L : 250L);
        animatorSet.setInterpolator(C1792x.m4099a(z6, AbstractC2156a.f8731b));
        return animatorSet;
    }

    /* renamed from: d */
    public final AnimatorSet m5085d(boolean z6) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f9465n == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            m5083b(animatorSet2);
            animatorSet2.setDuration(z6 ? 300L : 250L);
            animatorSet2.setInterpolator(C1792x.m4099a(z6, AbstractC2156a.f8731b));
            animatorSet.playTogether(animatorSet2, m5084c(z6));
        }
        TimeInterpolator timeInterpolator = z6 ? AbstractC2156a.f8730a : AbstractC2156a.f8731b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z6 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(C1792x.m4099a(z6, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(new C1776i(new C0127e2(9), this.f9453b));
        C1964g c1964g = this.f9464m;
        Rect rect = c1964g.f7922j;
        Rect rectM4081b = c1964g.f7923k;
        SearchView searchView = this.f9452a;
        if (rect == null) {
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f9454c;
        if (rectM4081b == null) {
            rectM4081b = AbstractC1769e0.m4081b(clippableRoundedCornerLayout, this.f9466o);
        }
        final Rect rect2 = new Rect(rectM4081b);
        final float cornerSize = this.f9466o.getCornerSize();
        final float fMax = Math.max(clippableRoundedCornerLayout.getCornerRadius(), c1964g.m4482b());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C1624n(rect2), rectM4081b, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z4.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2318l c2318l = this.f9444a;
                c2318l.getClass();
                float fM4803a = AbstractC2156a.m4803a(cornerSize, fMax, valueAnimator.getAnimatedFraction());
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = c2318l.f9454c;
                clippableRoundedCornerLayout2.getClass();
                Rect rect3 = rect2;
                clippableRoundedCornerLayout2.m1972a(rect3.left, rect3.top, rect3.right, rect3.bottom, fM4803a);
            }
        });
        valueAnimatorOfObject.setDuration(z6 ? 300L : 250L);
        C1006a c1006a = AbstractC2156a.f8731b;
        valueAnimatorOfObject.setInterpolator(C1792x.m4099a(z6, c1006a));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z6 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z6 ? 250L : 0L);
        LinearInterpolator linearInterpolator = AbstractC2156a.f8730a;
        valueAnimatorOfFloat2.setInterpolator(C1792x.m4099a(z6, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new C1776i(new C0127e2(9), this.f9461j));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z6 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z6 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(C1792x.m4099a(z6, linearInterpolator));
        View view = this.f9462k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.f9463l;
        valueAnimatorOfFloat3.addUpdateListener(new C1776i(new C0127e2(9), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z6 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(C1792x.m4099a(z6, c1006a));
        valueAnimatorOfFloat4.addUpdateListener(C1776i.m4096a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z6 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(C1792x.m4099a(z6, c1006a));
        valueAnimatorOfFloat5.addUpdateListener(new C1776i(new C0127e2(8), touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        Animator animatorM5090i = m5090i(z6, false, this.f9455d);
        Toolbar toolbar = this.f9458g;
        Animator animatorM5090i2 = m5090i(z6, false, toolbar);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z6 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(C1792x.m4099a(z6, c1006a));
        if (searchView.f3733y) {
            valueAnimatorOfFloat6.addUpdateListener(new C0872e(AbstractC1769e0.m4087h(toolbar), AbstractC1769e0.m4087h(this.f9457f)));
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animatorM5090i, animatorM5090i2, valueAnimatorOfFloat6, m5090i(z6, true, this.f9460i), m5090i(z6, true, this.f9459h));
        animatorSet.addListener(new C0376m(this, z6));
        return animatorSet;
    }

    /* renamed from: e */
    public final int m5086e(View view) {
        int iM4325b = AbstractC1905m.m4325b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return AbstractC1769e0.m4091l(this.f9466o) ? this.f9466o.getLeft() - iM4325b : (this.f9466o.getRight() - this.f9452a.getWidth()) + iM4325b;
    }

    /* renamed from: f */
    public final int m5087f(View view) {
        int iM4326c = AbstractC1905m.m4326c((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        SearchBar searchBar = this.f9466o;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4300f = AbstractC1893i0.m4300f(searchBar);
        return AbstractC1769e0.m4091l(this.f9466o) ? ((this.f9466o.getWidth() - this.f9466o.getRight()) + iM4326c) - iM4300f : (this.f9466o.getLeft() - iM4326c) + iM4300f;
    }

    /* renamed from: g */
    public final int m5088g() {
        FrameLayout frameLayout = this.f9456e;
        return ((this.f9466o.getBottom() + this.f9466o.getTop()) / 2) - ((frameLayout.getBottom() + frameLayout.getTop()) / 2);
    }

    /* renamed from: h */
    public final AnimatorSet m5089h(boolean z6) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f9454c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(C1776i.m4096a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        m5083b(animatorSet);
        animatorSet.setInterpolator(C1792x.m4099a(z6, AbstractC2156a.f8731b));
        animatorSet.setDuration(z6 ? 350L : 300L);
        return animatorSet;
    }

    /* renamed from: i */
    public final AnimatorSet m5090i(boolean z6, boolean z7, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z7 ? m5087f(view) : m5086e(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new C1776i(new C0127e2(6), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m5088g(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(C1776i.m4096a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z6 ? 300L : 250L);
        animatorSet.setInterpolator(C1792x.m4099a(z6, AbstractC2156a.f8731b));
        return animatorSet;
    }

    /* renamed from: j */
    public final AnimatorSet m5091j() {
        SearchBar searchBar = this.f9466o;
        SearchView searchView = this.f9452a;
        if (searchBar != null) {
            if (searchView.m2002h()) {
                searchView.m2000f();
            }
            AnimatorSet animatorSetM5085d = m5085d(false);
            animatorSetM5085d.addListener(new C2317k(this, 1));
            animatorSetM5085d.start();
            return animatorSetM5085d;
        }
        if (searchView.m2002h()) {
            searchView.m2000f();
        }
        AnimatorSet animatorSetM5089h = m5089h(false);
        animatorSetM5089h.addListener(new C2317k(this, 3));
        animatorSetM5089h.start();
        return animatorSetM5089h;
    }
}
