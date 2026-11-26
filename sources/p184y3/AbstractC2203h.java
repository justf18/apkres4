package p184y3;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.util.WeakHashMap;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p101m5.AbstractC1445k;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1899k;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y3.h */
/* loaded from: classes.dex */
public abstract class AbstractC2203h extends AbstractC2204i {

    /* renamed from: e */
    public final Rect f9068e;

    /* renamed from: f */
    public final Rect f9069f;

    /* renamed from: g */
    public int f9070g;

    /* renamed from: h */
    public int f9071h;

    public AbstractC2203h() {
        this.f9068e = new Rect();
        this.f9069f = new Rect();
        this.f9070g = 0;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: m */
    public final boolean mo1812m(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9) {
        AppBarLayout appBarLayoutM1821z;
        C1879e2 lastWindowInsets;
        int i10 = view.getLayoutParams().height;
        if ((i10 != -1 && i10 != -2) || (appBarLayoutM1821z = AppBarLayout.ScrollingViewBehavior.m1821z(coordinatorLayout.m750o(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i9);
        if (size > 0) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1889h0.m4271b(appBarLayoutM1821z) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.m4255a() + lastWindowInsets.m4258d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int totalScrollRange = appBarLayoutM1821z.getTotalScrollRange() + size;
        int measuredHeight = appBarLayoutM1821z.getMeasuredHeight();
        if (this instanceof SearchBar.ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.m755v(i7, i8, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i10 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // p184y3.AbstractC2204i
    /* renamed from: x */
    public final void mo4876x(CoordinatorLayout coordinatorLayout, View view, int i7) {
        AppBarLayout appBarLayoutM1821z = AppBarLayout.ScrollingViewBehavior.m1821z(coordinatorLayout.m750o(view));
        if (appBarLayoutM1821z == null) {
            coordinatorLayout.m754u(i7, view);
            this.f9070g = 0;
            return;
        }
        C0821e c0821e = (C0821e) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0821e).leftMargin;
        int bottom = appBarLayoutM1821z.getBottom() + ((ViewGroup.MarginLayoutParams) c0821e).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0821e).rightMargin;
        int bottom2 = ((appBarLayoutM1821z.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0821e).bottomMargin;
        Rect rect = this.f9068e;
        rect.set(paddingLeft, bottom, width, bottom2);
        C1879e2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1889h0.m4271b(coordinatorLayout) && !AbstractC1889h0.m4271b(view)) {
                rect.left = lastWindowInsets.m4256b() + rect.left;
                rect.right -= lastWindowInsets.m4257c();
            }
        }
        int i8 = c0821e.f5138c;
        if (i8 == 0) {
            i8 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f9069f;
        AbstractC1899k.m4312b(i8, measuredWidth, measuredHeight, rect, rect2, i7);
        int iM4877y = m4877y(appBarLayoutM1821z);
        view.layout(rect2.left, rect2.top - iM4877y, rect2.right, rect2.bottom - iM4877y);
        this.f9070g = rect2.top - appBarLayoutM1821z.getBottom();
    }

    /* renamed from: y */
    public final int m4877y(View view) {
        int i7;
        if (this.f9071h == 0) {
            return 0;
        }
        float f7 = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            AbstractC0818b abstractC0818b = ((C0821e) appBarLayout.getLayoutParams()).f5136a;
            int iMo1819y = abstractC0818b instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) abstractC0818b).mo1819y() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iMo1819y > downNestedPreScrollRange) && (i7 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f7 = (iMo1819y / i7) + 1.0f;
            }
        }
        int i8 = this.f9071h;
        return AbstractC1445k.m3515n((int) (f7 * i8), 0, i8);
    }

    public AbstractC2203h(int i7) {
        super(0);
        this.f9068e = new Rect();
        this.f9069f = new Rect();
        this.f9070g = 0;
    }
}
