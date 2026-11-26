package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.emoji2.text.C0235o;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p072j.AbstractC1085b;
import p080k.InterfaceC1142b0;
import p080k.MenuC1157m;
import p087l.AbstractC1309r3;
import p087l.C1220a;
import p087l.C1245f;
import p087l.C1270k;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p151t2.C1886g1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: c */
    public final C1220a f238c;

    /* renamed from: d */
    public final Context f239d;

    /* renamed from: e */
    public ActionMenuView f240e;

    /* renamed from: f */
    public C1270k f241f;

    /* renamed from: g */
    public int f242g;

    /* renamed from: h */
    public C1886g1 f243h;

    /* renamed from: i */
    public boolean f244i;

    /* renamed from: j */
    public boolean f245j;

    /* renamed from: k */
    public CharSequence f246k;

    /* renamed from: l */
    public CharSequence f247l;

    /* renamed from: m */
    public View f248m;

    /* renamed from: n */
    public View f249n;

    /* renamed from: o */
    public View f250o;

    /* renamed from: p */
    public LinearLayout f251p;

    /* renamed from: q */
    public TextView f252q;

    /* renamed from: r */
    public TextView f253r;

    /* renamed from: s */
    public final int f254s;

    /* renamed from: t */
    public final int f255t;

    /* renamed from: u */
    public boolean f256u;

    /* renamed from: v */
    public final int f257v;

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public static int m192f(View view, int i7, int i8) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), i8);
        return Math.max(0, i7 - view.getMeasuredWidth());
    }

    /* renamed from: g */
    public static int m193g(int i7, int i8, int i9, View view, boolean z6) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = ((i9 - measuredHeight) / 2) + i8;
        if (z6) {
            view.layout(i7 - measuredWidth, i10, i7, measuredHeight + i10);
        } else {
            view.layout(i7, i10, i7 + measuredWidth, measuredHeight + i10);
        }
        return z6 ? -measuredWidth : measuredWidth;
    }

    /* renamed from: c */
    public final void m194c(AbstractC1085b abstractC1085b) {
        View view = this.f248m;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f257v, (ViewGroup) this, false);
            this.f248m = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f248m);
        }
        View viewFindViewById = this.f248m.findViewById(R.id.action_mode_close_button);
        this.f249n = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC0588l(2, abstractC1085b));
        MenuC1157m menuC1157mMo2358c = abstractC1085b.mo2358c();
        C1270k c1270k = this.f241f;
        if (c1270k != null) {
            c1270k.m3188e();
            C1245f c1245f = c1270k.f6318w;
            if (c1245f != null && c1245f.m3055b()) {
                c1245f.f6073i.dismiss();
            }
        }
        C1270k c1270k2 = new C1270k(getContext());
        this.f241f = c1270k2;
        c1270k2.f6310o = true;
        c1270k2.f6311p = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuC1157mMo2358c.m3027b(this.f241f, this.f239d);
        C1270k c1270k3 = this.f241f;
        InterfaceC1142b0 interfaceC1142b0 = c1270k3.f6305j;
        if (interfaceC1142b0 == null) {
            InterfaceC1142b0 interfaceC1142b02 = (InterfaceC1142b0) c1270k3.f6301f.inflate(c1270k3.f6303h, (ViewGroup) this, false);
            c1270k3.f6305j = interfaceC1142b02;
            interfaceC1142b02.mo188c(c1270k3.f6300e);
            c1270k3.mo2999j(true);
        }
        InterfaceC1142b0 interfaceC1142b03 = c1270k3.f6305j;
        if (interfaceC1142b0 != interfaceC1142b03) {
            ((ActionMenuView) interfaceC1142b03).setPresenter(c1270k3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC1142b03;
        this.f240e = actionMenuView;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(actionMenuView, null);
        addView(this.f240e, layoutParams);
    }

    /* renamed from: d */
    public final void m195d() {
        if (this.f251p == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f251p = linearLayout;
            this.f252q = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f253r = (TextView) this.f251p.findViewById(R.id.action_bar_subtitle);
            int i7 = this.f254s;
            if (i7 != 0) {
                this.f252q.setTextAppearance(getContext(), i7);
            }
            int i8 = this.f255t;
            if (i8 != 0) {
                this.f253r.setTextAppearance(getContext(), i8);
            }
        }
        this.f252q.setText(this.f246k);
        this.f253r.setText(this.f247l);
        boolean zIsEmpty = TextUtils.isEmpty(this.f246k);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f247l);
        this.f253r.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f251p.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f251p.getParent() == null) {
            addView(this.f251p);
        }
    }

    /* renamed from: e */
    public final void m196e() {
        removeAllViews();
        this.f250o = null;
        this.f240e = null;
        this.f241f = null;
        View view = this.f249n;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f243h != null ? this.f238c.f6202b : getVisibility();
    }

    public int getContentHeight() {
        return this.f242g;
    }

    public CharSequence getSubtitle() {
        return this.f247l;
    }

    public CharSequence getTitle() {
        return this.f246k;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i7) {
        if (i7 != getVisibility()) {
            C1886g1 c1886g1 = this.f243h;
            if (c1886g1 != null) {
                c1886g1.m4266b();
            }
            super.setVisibility(i7);
        }
    }

    /* renamed from: i */
    public final C1886g1 m198i(int i7, long j7) {
        C1886g1 c1886g1 = this.f243h;
        if (c1886g1 != null) {
            c1886g1.m4266b();
        }
        C1220a c1220a = this.f238c;
        if (i7 != 0) {
            C1886g1 c1886g1M4459a = AbstractC1945z0.m4459a(this);
            c1886g1M4459a.m4265a(0.0f);
            c1886g1M4459a.m4267c(j7);
            ((ActionBarContextView) c1220a.f6203c).f243h = c1886g1M4459a;
            c1220a.f6202b = i7;
            c1886g1M4459a.m4268d(c1220a);
            return c1886g1M4459a;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C1886g1 c1886g1M4459a2 = AbstractC1945z0.m4459a(this);
        c1886g1M4459a2.m4265a(1.0f);
        c1886g1M4459a2.m4267c(j7);
        ((ActionBarContextView) c1220a.f6203c).f243h = c1886g1M4459a2;
        c1220a.f6202b = i7;
        c1886g1M4459a2.m4268d(c1220a);
        return c1886g1M4459a2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC0735a.f4711a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C1270k c1270k = this.f241f;
        if (c1270k != null) {
            c1270k.f6314s = C0235o.m834b(c1270k.f6299d).m835c();
            MenuC1157m menuC1157m = c1270k.f6300e;
            if (menuC1157m != null) {
                menuC1157m.mo3033p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1270k c1270k = this.f241f;
        if (c1270k != null) {
            c1270k.m3188e();
            C1245f c1245f = this.f241f.f6318w;
            if (c1245f == null || !c1245f.m3055b()) {
                return;
            }
            c1245f.f6073i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f245j = false;
        }
        if (!this.f245j) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f245j = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f245j = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        boolean zM3219a = AbstractC1309r3.m3219a(this);
        int paddingRight = zM3219a ? (i9 - i7) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i10 - i8) - getPaddingTop()) - getPaddingBottom();
        View view = this.f248m;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f248m.getLayoutParams();
            int i11 = zM3219a ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i12 = zM3219a ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i13 = zM3219a ? paddingRight - i11 : paddingRight + i11;
            int iM193g = m193g(i13, paddingTop, paddingTop2, this.f248m, zM3219a) + i13;
            paddingRight = zM3219a ? iM193g - i12 : iM193g + i12;
        }
        LinearLayout linearLayout = this.f251p;
        if (linearLayout != null && this.f250o == null && linearLayout.getVisibility() != 8) {
            paddingRight += m193g(paddingRight, paddingTop, paddingTop2, this.f251p, zM3219a);
        }
        View view2 = this.f250o;
        if (view2 != null) {
            m193g(paddingRight, paddingTop, paddingTop2, view2, zM3219a);
        }
        int paddingLeft = zM3219a ? getPaddingLeft() : (i9 - i7) - getPaddingRight();
        ActionMenuView actionMenuView = this.f240e;
        if (actionMenuView != null) {
            m193g(paddingLeft, paddingTop, paddingTop2, actionMenuView, !zM3219a);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i8) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i7);
        int size2 = this.f242g;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i8);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f248m;
        if (view != null) {
            int iM192f = m192f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f248m.getLayoutParams();
            paddingLeft = iM192f - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f240e;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m192f(this.f240e, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f251p;
        if (linearLayout != null && this.f250o == null) {
            if (this.f256u) {
                this.f251p.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f251p.getMeasuredWidth();
                boolean z6 = measuredWidth <= paddingLeft;
                if (z6) {
                    paddingLeft -= measuredWidth;
                }
                this.f251p.setVisibility(z6 ? 0 : 8);
            } else {
                paddingLeft = m192f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f250o;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i9 = layoutParams.width;
            int i10 = i9 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i9 >= 0) {
                paddingLeft = Math.min(i9, paddingLeft);
            }
            int i11 = layoutParams.height;
            int i12 = i11 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i11 >= 0) {
                iMin = Math.min(i11, iMin);
            }
            this.f250o.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i10), View.MeasureSpec.makeMeasureSpec(iMin, i12));
        }
        if (this.f242g > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            int measuredHeight = getChildAt(i14).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i13) {
                i13 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i13);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f244i = false;
        }
        if (!this.f244i) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f244i = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f244i = false;
        return true;
    }

    public void setContentHeight(int i7) {
        this.f242g = i7;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f250o;
        if (view2 != null) {
            removeView(view2);
        }
        this.f250o = view;
        if (view != null && (linearLayout = this.f251p) != null) {
            removeView(linearLayout);
            this.f251p = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f247l = charSequence;
        m195d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f246k = charSequence;
        m195d();
        AbstractC1945z0.m4475q(this, charSequence);
    }

    public void setTitleOptional(boolean z6) {
        if (z6 != this.f256u) {
            requestLayout();
        }
        this.f256u = z6;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i7) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i7);
        this.f238c = new C1220a(this);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f239d = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f239d = context;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4714d, i7, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = AbstractC0836a.m2463H(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(this, drawable);
        this.f254s = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f255t = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f242g = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f257v = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }
}
