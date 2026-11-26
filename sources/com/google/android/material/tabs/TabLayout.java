package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p015b5.C0529j;
import p016c.C0546a;
import p029d4.C0724a;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p054g5.C0868a;
import p054g5.C0869b;
import p054g5.C0873f;
import p054g5.C0874g;
import p054g5.C0875h;
import p054g5.InterfaceC0870c;
import p054g5.InterfaceC0871d;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1121d;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p144s2.C1842c;
import p144s2.C1843d;
import p151t2.AbstractC1861a0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1915p0;
import p151t2.AbstractC1945z0;
import p152t3.AbstractC1947a;
import p152t3.InterfaceC1951e;
import p158u2.AbstractC1989i;
import p158u2.C1988h;
import p158u2.C1993m;
import p173w3.AbstractC2085a;
import p177x2.AbstractC2148o;
import p178x3.AbstractC2156a;
import p185y4.AbstractC2207a;
import p191z3.C2304a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@InterfaceC1951e
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: W */
    public static final C1843d f3781W = new C1843d(16);

    /* renamed from: A */
    public final int f3782A;

    /* renamed from: B */
    public int f3783B;

    /* renamed from: C */
    public final int f3784C;

    /* renamed from: D */
    public int f3785D;

    /* renamed from: E */
    public int f3786E;

    /* renamed from: F */
    public boolean f3787F;

    /* renamed from: G */
    public boolean f3788G;

    /* renamed from: H */
    public int f3789H;

    /* renamed from: I */
    public int f3790I;

    /* renamed from: J */
    public boolean f3791J;

    /* renamed from: K */
    public C0603a f3792K;

    /* renamed from: L */
    public final TimeInterpolator f3793L;

    /* renamed from: M */
    public InterfaceC0870c f3794M;

    /* renamed from: N */
    public final ArrayList f3795N;

    /* renamed from: O */
    public C0875h f3796O;

    /* renamed from: P */
    public ValueAnimator f3797P;

    /* renamed from: Q */
    public ViewPager f3798Q;

    /* renamed from: R */
    public C0874g f3799R;

    /* renamed from: S */
    public C0869b f3800S;

    /* renamed from: T */
    public boolean f3801T;

    /* renamed from: U */
    public int f3802U;

    /* renamed from: V */
    public final C1842c f3803V;

    /* renamed from: c */
    public int f3804c;

    /* renamed from: d */
    public final ArrayList f3805d;

    /* renamed from: e */
    public C0604b f3806e;

    /* renamed from: f */
    public final C0873f f3807f;

    /* renamed from: g */
    public final int f3808g;

    /* renamed from: h */
    public final int f3809h;

    /* renamed from: i */
    public final int f3810i;

    /* renamed from: j */
    public final int f3811j;

    /* renamed from: k */
    public final int f3812k;

    /* renamed from: l */
    public final int f3813l;

    /* renamed from: m */
    public final int f3814m;

    /* renamed from: n */
    public ColorStateList f3815n;

    /* renamed from: o */
    public ColorStateList f3816o;

    /* renamed from: p */
    public ColorStateList f3817p;

    /* renamed from: q */
    public Drawable f3818q;

    /* renamed from: r */
    public int f3819r;

    /* renamed from: s */
    public final PorterDuff.Mode f3820s;

    /* renamed from: t */
    public final float f3821t;

    /* renamed from: u */
    public final float f3822u;

    /* renamed from: v */
    public final int f3823v;

    /* renamed from: w */
    public int f3824w;

    /* renamed from: x */
    public final int f3825x;

    /* renamed from: y */
    public final int f3826y;

    /* renamed from: z */
    public final int f3827z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class TabView extends LinearLayout {

        /* renamed from: n */
        public static final /* synthetic */ int f3828n = 0;

        /* renamed from: c */
        public C0604b f3829c;

        /* renamed from: d */
        public TextView f3830d;

        /* renamed from: e */
        public ImageView f3831e;

        /* renamed from: f */
        public View f3832f;

        /* renamed from: g */
        public C2304a f3833g;

        /* renamed from: h */
        public View f3834h;

        /* renamed from: i */
        public TextView f3835i;

        /* renamed from: j */
        public ImageView f3836j;

        /* renamed from: k */
        public Drawable f3837k;

        /* renamed from: l */
        public int f3838l;

        public TabView(Context context) {
            super(context);
            this.f3838l = 2;
            m2032e(context);
            int i7 = TabLayout.this.f3808g;
            int i8 = TabLayout.this.f3809h;
            int i9 = TabLayout.this.f3810i;
            int i10 = TabLayout.this.f3811j;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1893i0.m4305k(this, i7, i8, i9, i10);
            setGravity(17);
            setOrientation(!TabLayout.this.f3787F ? 1 : 0);
            setClickable(true);
            AbstractC1915p0.m4377d(this, AbstractC1861a0.m4210b(getContext(), 1002));
        }

        private C2304a getBadge() {
            return this.f3833g;
        }

        private C2304a getOrCreateBadge() {
            if (this.f3833g == null) {
                this.f3833g = new C2304a(getContext(), null);
            }
            m2029b();
            C2304a c2304a = this.f3833g;
            if (c2304a != null) {
                return c2304a;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: a */
        public final void m2028a() {
            if (this.f3833g != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f3832f;
                if (view != null) {
                    C2304a c2304a = this.f3833g;
                    if (c2304a != null) {
                        if (c2304a.m5075d() != null) {
                            c2304a.m5075d().setForeground(null);
                        } else {
                            view.getOverlay().remove(c2304a);
                        }
                    }
                    this.f3832f = null;
                }
            }
        }

        /* renamed from: b */
        public final void m2029b() {
            C0604b c0604b;
            if (this.f3833g != null) {
                if (this.f3834h != null) {
                    m2028a();
                    return;
                }
                ImageView imageView = this.f3831e;
                if (imageView != null && (c0604b = this.f3829c) != null && c0604b.f3840a != null) {
                    if (this.f3832f == imageView) {
                        m2030c(imageView);
                        return;
                    }
                    m2028a();
                    ImageView imageView2 = this.f3831e;
                    if (this.f3833g == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    C2304a c2304a = this.f3833g;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    c2304a.setBounds(rect);
                    c2304a.m5080i(imageView2, null);
                    if (c2304a.m5075d() != null) {
                        c2304a.m5075d().setForeground(c2304a);
                    } else {
                        imageView2.getOverlay().add(c2304a);
                    }
                    this.f3832f = imageView2;
                    return;
                }
                TextView textView = this.f3830d;
                if (textView == null || this.f3829c == null) {
                    m2028a();
                    return;
                }
                if (this.f3832f == textView) {
                    m2030c(textView);
                    return;
                }
                m2028a();
                TextView textView2 = this.f3830d;
                if (this.f3833g == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                C2304a c2304a2 = this.f3833g;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                c2304a2.setBounds(rect2);
                c2304a2.m5080i(textView2, null);
                if (c2304a2.m5075d() != null) {
                    c2304a2.m5075d().setForeground(c2304a2);
                } else {
                    textView2.getOverlay().add(c2304a2);
                }
                this.f3832f = textView2;
            }
        }

        /* renamed from: c */
        public final void m2030c(View view) {
            C2304a c2304a = this.f3833g;
            if (c2304a == null || view != this.f3832f) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            c2304a.setBounds(rect);
            c2304a.m5080i(view, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m2031d() {
            /*
                r3 = this;
                r3.m2033f()
                com.google.android.material.tabs.b r0 = r3.f3829c
                if (r0 == 0) goto L20
                com.google.android.material.tabs.TabLayout r1 = r0.f3845f
                if (r1 == 0) goto L18
                int r1 = r1.getSelectedTabPosition()
                r2 = -1
                if (r1 == r2) goto L20
                int r0 = r0.f3843d
                if (r1 != r0) goto L20
                r0 = 1
                goto L21
            L18:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Tab not attached to a TabLayout"
                r0.<init>(r1)
                throw r0
            L20:
                r0 = 0
            L21:
                r3.setSelected(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.TabView.m2031d():void");
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f3837k;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f3837k.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [android.graphics.drawable.RippleDrawable] */
        /* renamed from: e */
        public final void m2032e(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i7 = tabLayout.f3823v;
            if (i7 != 0) {
                Drawable drawableM2463H = AbstractC0836a.m2463H(context, i7);
                this.f3837k = drawableM2463H;
                if (drawableM2463H != null && drawableM2463H.isStateful()) {
                    this.f3837k.setState(getDrawableState());
                }
            } else {
                this.f3837k = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            if (tabLayout.f3817p != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListM4882a = AbstractC2207a.m4882a(tabLayout.f3817p);
                boolean z6 = tabLayout.f3791J;
                if (z6) {
                    gradientDrawable = null;
                }
                gradientDrawable = new RippleDrawable(colorStateListM4882a, gradientDrawable, z6 ? null : gradientDrawable2);
            }
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(this, gradientDrawable);
            tabLayout.invalidate();
        }

        /* renamed from: f */
        public final void m2033f() {
            int i7;
            ViewParent parent;
            C0604b c0604b = this.f3829c;
            View view = c0604b != null ? c0604b.f3844e : null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f3834h;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f3834h);
                    }
                    addView(view);
                }
                this.f3834h = view;
                TextView textView = this.f3830d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f3831e;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f3831e.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f3835i = textView2;
                if (textView2 != null) {
                    this.f3838l = AbstractC2148o.m4779b(textView2);
                }
                this.f3836j = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.f3834h;
                if (view3 != null) {
                    removeView(view3);
                    this.f3834h = null;
                }
                this.f3835i = null;
                this.f3836j = null;
            }
            if (this.f3834h == null) {
                if (this.f3831e == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.sekolah.cbt.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f3831e = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f3830d == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.sekolah.cbt.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f3830d = textView3;
                    addView(textView3);
                    this.f3838l = AbstractC2148o.m4779b(this.f3830d);
                }
                TextView textView4 = this.f3830d;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f3812k);
                if (!isSelected() || (i7 = tabLayout.f3814m) == -1) {
                    this.f3830d.setTextAppearance(tabLayout.f3813l);
                } else {
                    this.f3830d.setTextAppearance(i7);
                }
                ColorStateList colorStateList = tabLayout.f3815n;
                if (colorStateList != null) {
                    this.f3830d.setTextColor(colorStateList);
                }
                m2034g(this.f3830d, this.f3831e, true);
                m2029b();
                ImageView imageView3 = this.f3831e;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0605c(this, imageView3));
                }
                TextView textView5 = this.f3830d;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0605c(this, textView5));
                }
            } else {
                TextView textView6 = this.f3835i;
                if (textView6 != null || this.f3836j != null) {
                    m2034g(textView6, this.f3836j, false);
                }
            }
            if (c0604b == null || TextUtils.isEmpty(c0604b.f3842c)) {
                return;
            }
            setContentDescription(c0604b.f3842c);
        }

        /* renamed from: g */
        public final void m2034g(TextView textView, ImageView imageView, boolean z6) {
            boolean z7;
            Drawable drawable;
            C0604b c0604b = this.f3829c;
            Drawable drawableMutate = (c0604b == null || (drawable = c0604b.f3840a) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                AbstractC1428b.m3424h(drawableMutate, tabLayout.f3816o);
                PorterDuff.Mode mode = tabLayout.f3820s;
                if (mode != null) {
                    AbstractC1428b.m3425i(drawableMutate, mode);
                }
            }
            C0604b c0604b2 = this.f3829c;
            CharSequence charSequence = c0604b2 != null ? c0604b2.f3841b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (zIsEmpty) {
                    z7 = false;
                } else {
                    this.f3829c.getClass();
                    z7 = true;
                }
                textView.setText(!zIsEmpty ? charSequence : null);
                textView.setVisibility(z7 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z7 = false;
            }
            if (z6 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iM4086g = (z7 && imageView.getVisibility() == 0) ? (int) AbstractC1769e0.m4086g(getContext(), 8) : 0;
                if (tabLayout.f3787F) {
                    if (iM4086g != AbstractC1905m.m4325b(marginLayoutParams)) {
                        AbstractC1905m.m4330g(marginLayoutParams, iM4086g);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iM4086g != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iM4086g;
                    AbstractC1905m.m4330g(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C0604b c0604b3 = this.f3829c;
            CharSequence charSequence2 = c0604b3 != null ? c0604b3.f3842c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            AbstractC0836a.m2483c0(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.f3830d, this.f3831e, this.f3834h};
            int iMax = 0;
            int iMin = 0;
            boolean z6 = false;
            for (int i7 = 0; i7 < 3; i7++) {
                View view = viewArr[i7];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z6 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z6 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z6 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f3830d, this.f3831e, this.f3834h};
            int iMax = 0;
            int iMin = 0;
            boolean z6 = false;
            for (int i7 = 0; i7 < 3; i7++) {
                View view = viewArr[i7];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z6 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z6 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z6 = true;
                }
            }
            return iMax - iMin;
        }

        public C0604b getTab() {
            return this.f3829c;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) throws Resources.NotFoundException {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C2304a c2304a = this.f3833g;
            if (c2304a != null && c2304a.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f3833g.m5074c()));
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) C1993m.m4531a(0, 1, this.f3829c.f3843d, 1, false, isSelected()).f7993a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1988h.f7978g.f7989a);
            }
            AbstractC1989i.m4506c(accessibilityNodeInfo).putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.sekolah.cbt.R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i7, int i8) {
            int size = View.MeasureSpec.getSize(i7);
            int mode = View.MeasureSpec.getMode(i7);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i7 = View.MeasureSpec.makeMeasureSpec(tabLayout.f3824w, Integer.MIN_VALUE);
            }
            super.onMeasure(i7, i8);
            if (this.f3830d != null) {
                float f7 = tabLayout.f3821t;
                int i9 = this.f3838l;
                ImageView imageView = this.f3831e;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f3830d;
                    if (textView != null && textView.getLineCount() > 1) {
                        f7 = tabLayout.f3822u;
                    }
                } else {
                    i9 = 1;
                }
                float textSize = this.f3830d.getTextSize();
                int lineCount = this.f3830d.getLineCount();
                int iM4779b = AbstractC2148o.m4779b(this.f3830d);
                if (f7 != textSize || (iM4779b >= 0 && i9 != iM4779b)) {
                    if (tabLayout.f3786E == 1 && f7 > textSize && lineCount == 1) {
                        Layout layout = this.f3830d.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f7 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f3830d.setTextSize(0, f7);
                    this.f3830d.setMaxLines(i9);
                    super.onMeasure(i7, i8);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f3829c == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            C0604b c0604b = this.f3829c;
            TabLayout tabLayout = c0604b.f3845f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m2024h(c0604b, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z6) {
            isSelected();
            super.setSelected(z6);
            TextView textView = this.f3830d;
            if (textView != null) {
                textView.setSelected(z6);
            }
            ImageView imageView = this.f3831e;
            if (imageView != null) {
                imageView.setSelected(z6);
            }
            View view = this.f3834h;
            if (view != null) {
                view.setSelected(z6);
            }
        }

        public void setTab(C0604b c0604b) {
            if (c0604b != this.f3829c) {
                this.f3829c = c0604b;
                m2031d();
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public static ColorStateList m2017e(int i7, int i8) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i8, i7});
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f3805d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0604b c0604b = (C0604b) arrayList.get(i7);
            if (c0604b != null && c0604b.f3840a != null && !TextUtils.isEmpty(c0604b.f3841b)) {
                return !this.f3787F ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i7 = this.f3825x;
        if (i7 != -1) {
            return i7;
        }
        int i8 = this.f3786E;
        if (i8 == 0 || i8 == 2) {
            return this.f3827z;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f3807f.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i7) {
        C0873f c0873f = this.f3807f;
        int childCount = c0873f.getChildCount();
        if (i7 < childCount) {
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = c0873f.getChildAt(i8);
                if ((i8 != i7 || childAt.isSelected()) && (i8 == i7 || !childAt.isSelected())) {
                    childAt.setSelected(i8 == i7);
                    childAt.setActivated(i8 == i7);
                } else {
                    childAt.setSelected(i8 == i7);
                    childAt.setActivated(i8 == i7);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).m2033f();
                    }
                }
                i8++;
            }
        }
    }

    /* renamed from: a */
    public final void m2018a(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        TabItem tabItem = (TabItem) view;
        C0604b c0604b = (C0604b) f3781W.mo4192a();
        if (c0604b == null) {
            c0604b = new C0604b();
            c0604b.f3843d = -1;
        }
        c0604b.f3845f = this;
        C1842c c1842c = this.f3803V;
        TabView tabView = c1842c != null ? (TabView) c1842c.mo4192a() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(c0604b);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(c0604b.f3842c)) {
            tabView.setContentDescription(c0604b.f3841b);
        } else {
            tabView.setContentDescription(c0604b.f3842c);
        }
        c0604b.f3846g = tabView;
        CharSequence charSequence = tabItem.f3778c;
        if (charSequence != null) {
            if (TextUtils.isEmpty(c0604b.f3842c) && !TextUtils.isEmpty(charSequence)) {
                c0604b.f3846g.setContentDescription(charSequence);
            }
            c0604b.f3841b = charSequence;
            TabView tabView2 = c0604b.f3846g;
            if (tabView2 != null) {
                tabView2.m2031d();
            }
        }
        Drawable drawable = tabItem.f3779d;
        if (drawable != null) {
            c0604b.f3840a = drawable;
            TabLayout tabLayout = c0604b.f3845f;
            if (tabLayout.f3783B == 1 || tabLayout.f3786E == 2) {
                tabLayout.m2027k(true);
            }
            TabView tabView3 = c0604b.f3846g;
            if (tabView3 != null) {
                tabView3.m2031d();
            }
        }
        int i7 = tabItem.f3780e;
        if (i7 != 0) {
            c0604b.f3844e = LayoutInflater.from(c0604b.f3846g.getContext()).inflate(i7, (ViewGroup) c0604b.f3846g, false);
            TabView tabView4 = c0604b.f3846g;
            if (tabView4 != null) {
                tabView4.m2031d();
            }
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            c0604b.f3842c = tabItem.getContentDescription();
            TabView tabView5 = c0604b.f3846g;
            if (tabView5 != null) {
                tabView5.m2031d();
            }
        }
        ArrayList arrayList = this.f3805d;
        boolean zIsEmpty = arrayList.isEmpty();
        int size = arrayList.size();
        if (c0604b.f3845f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        c0604b.f3843d = size;
        arrayList.add(size, c0604b);
        int size2 = arrayList.size();
        int i8 = -1;
        for (int i9 = size + 1; i9 < size2; i9++) {
            if (((C0604b) arrayList.get(i9)).f3843d == this.f3804c) {
                i8 = i9;
            }
            ((C0604b) arrayList.get(i9)).f3843d = i9;
        }
        this.f3804c = i8;
        TabView tabView6 = c0604b.f3846g;
        tabView6.setSelected(false);
        tabView6.setActivated(false);
        int i10 = c0604b.f3843d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.f3786E == 1 && this.f3783B == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f3807f.addView(tabView6, i10, layoutParams);
        if (zIsEmpty) {
            TabLayout tabLayout2 = c0604b.f3845f;
            if (tabLayout2 == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout2.m2024h(c0604b, true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        m2018a(view);
    }

    /* renamed from: b */
    public final void m2019b(int i7) {
        if (i7 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4316c(this)) {
                C0873f c0873f = this.f3807f;
                int childCount = c0873f.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    if (c0873f.getChildAt(i8).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iM2021d = m2021d(i7, 0.0f);
                if (scrollX != iM2021d) {
                    m2022f();
                    this.f3797P.setIntValues(scrollX, iM2021d);
                    this.f3797P.start();
                }
                ValueAnimator valueAnimator = c0873f.f5294c;
                if (valueAnimator != null && valueAnimator.isRunning() && c0873f.f5295d.f3804c != i7) {
                    c0873f.f5294c.cancel();
                }
                c0873f.m2555d(i7, this.f3784C, true);
                return;
            }
        }
        setScrollPosition(i7, 0.0f, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2020c() {
        /*
            r4 = this;
            int r0 = r4.f3786E
            r1 = 2
            r2 = 0
            if (r0 == 0) goto Lb
            if (r0 != r1) goto L9
            goto Lb
        L9:
            r0 = r2
            goto L14
        Lb:
            int r0 = r4.f3782A
            int r3 = r4.f3808g
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L14:
            java.util.WeakHashMap r3 = p151t2.AbstractC1945z0.f7889a
            g5.f r3 = r4.f3807f
            p151t2.AbstractC1893i0.m4305k(r3, r0, r2, r2, r2)
            int r0 = r4.f3786E
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 == r2) goto L25
            if (r0 == r1) goto L25
            goto L3c
        L25:
            r3.setGravity(r2)
            goto L3c
        L29:
            int r0 = r4.f3783B
            if (r0 == 0) goto L36
            if (r0 == r2) goto L32
            if (r0 == r1) goto L36
            goto L3c
        L32:
            r3.setGravity(r2)
            goto L3c
        L36:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravity(r0)
        L3c:
            r4.m2027k(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.m2020c():void");
    }

    /* renamed from: d */
    public final int m2021d(int i7, float f7) {
        C0873f c0873f;
        View childAt;
        int i8 = this.f3786E;
        if ((i8 != 0 && i8 != 2) || (childAt = (c0873f = this.f3807f).getChildAt(i7)) == null) {
            return 0;
        }
        int i9 = i7 + 1;
        View childAt2 = i9 < c0873f.getChildCount() ? c0873f.getChildAt(i9) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i10 = (int) ((width + width2) * 0.5f * f7);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(this) == 0 ? left + i10 : left - i10;
    }

    /* renamed from: f */
    public final void m2022f() {
        if (this.f3797P == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f3797P = valueAnimator;
            valueAnimator.setInterpolator(this.f3793L);
            this.f3797P.setDuration(this.f3784C);
            this.f3797P.addUpdateListener(new C0724a(2, this));
        }
    }

    /* renamed from: g */
    public final void m2023g() {
        C0873f c0873f = this.f3807f;
        int childCount = c0873f.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            TabView tabView = (TabView) c0873f.getChildAt(childCount);
            c0873f.removeViewAt(childCount);
            if (tabView != null) {
                tabView.setTab(null);
                tabView.setSelected(false);
                this.f3803V.mo4194c(tabView);
            }
            requestLayout();
        }
        Iterator it = this.f3805d.iterator();
        while (it.hasNext()) {
            C0604b c0604b = (C0604b) it.next();
            it.remove();
            c0604b.f3845f = null;
            c0604b.f3846g = null;
            c0604b.f3840a = null;
            c0604b.f3841b = null;
            c0604b.f3842c = null;
            c0604b.f3843d = -1;
            c0604b.f3844e = null;
            f3781W.mo4194c(c0604b);
        }
        this.f3806e = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C0604b c0604b = this.f3806e;
        if (c0604b != null) {
            return c0604b.f3843d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f3805d.size();
    }

    public int getTabGravity() {
        return this.f3783B;
    }

    public ColorStateList getTabIconTint() {
        return this.f3816o;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f3790I;
    }

    public int getTabIndicatorGravity() {
        return this.f3785D;
    }

    public int getTabMaxWidth() {
        return this.f3824w;
    }

    public int getTabMode() {
        return this.f3786E;
    }

    public ColorStateList getTabRippleColor() {
        return this.f3817p;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f3818q;
    }

    public ColorStateList getTabTextColors() {
        return this.f3815n;
    }

    /* renamed from: h */
    public final void m2024h(C0604b c0604b, boolean z6) {
        C0604b c0604b2 = this.f3806e;
        ArrayList arrayList = this.f3795N;
        if (c0604b2 == c0604b) {
            if (c0604b2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((InterfaceC0870c) arrayList.get(size)).getClass();
                }
                m2019b(c0604b.f3843d);
                return;
            }
            return;
        }
        int i7 = c0604b != null ? c0604b.f3843d : -1;
        if (z6) {
            if ((c0604b2 == null || c0604b2.f3843d == -1) && i7 != -1) {
                setScrollPosition(i7, 0.0f, true);
            } else {
                m2019b(i7);
            }
            if (i7 != -1) {
                setSelectedTabView(i7);
            }
        }
        this.f3806e = c0604b;
        if (c0604b2 != null && c0604b2.f3845f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((InterfaceC0870c) arrayList.get(size2)).getClass();
            }
        }
        if (c0604b != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((C0875h) ((InterfaceC0870c) arrayList.get(size3))).f5299a.setCurrentItem(c0604b.f3843d);
            }
        }
    }

    /* renamed from: i */
    public final void m2025i(int i7, float f7, boolean z6, boolean z7, boolean z8) {
        float f8 = i7 + f7;
        int iRound = Math.round(f8);
        if (iRound >= 0) {
            C0873f c0873f = this.f3807f;
            if (iRound >= c0873f.getChildCount()) {
                return;
            }
            if (z7) {
                c0873f.f5295d.f3804c = Math.round(f8);
                ValueAnimator valueAnimator = c0873f.f5294c;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    c0873f.f5294c.cancel();
                }
                c0873f.m2554c(c0873f.getChildAt(i7), c0873f.getChildAt(i7 + 1), f7);
            }
            ValueAnimator valueAnimator2 = this.f3797P;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f3797P.cancel();
            }
            int iM2021d = m2021d(i7, f7);
            int scrollX = getScrollX();
            boolean z9 = (i7 < getSelectedTabPosition() && iM2021d >= scrollX) || (i7 > getSelectedTabPosition() && iM2021d <= scrollX) || i7 == getSelectedTabPosition();
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1893i0.m4298d(this) == 1) {
                z9 = (i7 < getSelectedTabPosition() && iM2021d <= scrollX) || (i7 > getSelectedTabPosition() && iM2021d >= scrollX) || i7 == getSelectedTabPosition();
            }
            if (z9 || this.f3802U == 1 || z8) {
                if (i7 < 0) {
                    iM2021d = 0;
                }
                scrollTo(iM2021d, 0);
            }
            if (z6) {
                setSelectedTabView(iRound);
            }
        }
    }

    /* renamed from: j */
    public final void m2026j(ViewPager viewPager, boolean z6, boolean z7) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f3798Q;
        if (viewPager2 != null) {
            C0874g c0874g = this.f3799R;
            if (c0874g != null && (arrayList2 = viewPager2.f2260E) != null) {
                arrayList2.remove(c0874g);
            }
            C0869b c0869b = this.f3800S;
            if (c0869b != null && (arrayList = this.f3798Q.f2263H) != null) {
                arrayList.remove(c0869b);
            }
        }
        C0875h c0875h = this.f3796O;
        ArrayList arrayList3 = this.f3795N;
        if (c0875h != null) {
            arrayList3.remove(c0875h);
            this.f3796O = null;
        }
        if (viewPager != null) {
            this.f3798Q = viewPager;
            if (this.f3799R == null) {
                this.f3799R = new C0874g(this);
            }
            C0874g c0874g2 = this.f3799R;
            c0874g2.f5298c = 0;
            c0874g2.f5297b = 0;
            if (viewPager.f2260E == null) {
                viewPager.f2260E = new ArrayList();
            }
            viewPager.f2260E.add(c0874g2);
            C0875h c0875h2 = new C0875h(viewPager);
            this.f3796O = c0875h2;
            if (!arrayList3.contains(c0875h2)) {
                arrayList3.add(c0875h2);
            }
            viewPager.getAdapter();
            if (this.f3800S == null) {
                this.f3800S = new C0869b(this);
            }
            C0869b c0869b2 = this.f3800S;
            c0869b2.getClass();
            if (viewPager.f2263H == null) {
                viewPager.f2263H = new ArrayList();
            }
            viewPager.f2263H.add(c0869b2);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f3798Q = null;
            m2023g();
        }
        this.f3801T = z7;
    }

    /* renamed from: k */
    public final void m2027k(boolean z6) {
        int i7 = 0;
        while (true) {
            C0873f c0873f = this.f3807f;
            if (i7 >= c0873f.getChildCount()) {
                return;
            }
            View childAt = c0873f.getChildAt(i7);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f3786E == 1 && this.f3783B == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z6) {
                childAt.requestLayout();
            }
            i7++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m32q0(this);
        if (this.f3798Q == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m2026j((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f3801T) {
            setupWithViewPager(null);
            this.f3801T = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TabView tabView;
        Drawable drawable;
        int i7 = 0;
        while (true) {
            C0873f c0873f = this.f3807f;
            if (i7 >= c0873f.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = c0873f.getChildAt(i7);
            if ((childAt instanceof TabView) && (drawable = (tabView = (TabView) childAt).f3837k) != null) {
                drawable.setBounds(tabView.getLeft(), tabView.getTop(), tabView.getRight(), tabView.getBottom());
                tabView.f3837k.draw(canvas);
            }
            i7++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C0546a.m1788a(1, getTabCount(), 1).f3012a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = p138r4.AbstractC1769e0.m4086g(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f3826y
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = p138r4.AbstractC1769e0.m4086g(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f3824w = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Laa
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.f3786E
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto Laa
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L81
            goto L8c
        L81:
            return
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto Laa
        L8c:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r1, r0)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            r7.measure(r0, r8)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        AbstractC0000a.m24l0(this, f7);
    }

    public void setInlineLabel(boolean z6) {
        if (this.f3787F == z6) {
            return;
        }
        this.f3787F = z6;
        int i7 = 0;
        while (true) {
            C0873f c0873f = this.f3807f;
            if (i7 >= c0873f.getChildCount()) {
                m2020c();
                return;
            }
            View childAt = c0873f.getChildAt(i7);
            if (childAt instanceof TabView) {
                TabView tabView = (TabView) childAt;
                tabView.setOrientation(!TabLayout.this.f3787F ? 1 : 0);
                TextView textView = tabView.f3835i;
                if (textView == null && tabView.f3836j == null) {
                    tabView.m2034g(tabView.f3830d, tabView.f3831e, true);
                } else {
                    tabView.m2034g(textView, tabView.f3836j, false);
                }
            }
            i7++;
        }
    }

    public void setInlineLabelResource(int i7) {
        setInlineLabel(getResources().getBoolean(i7));
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC0871d interfaceC0871d) {
        setOnTabSelectedListener((InterfaceC0870c) interfaceC0871d);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m2022f();
        this.f3797P.addListener(animatorListener);
    }

    public void setScrollPosition(int i7, float f7, boolean z6) {
        setScrollPosition(i7, f7, z6, true);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f3818q = drawableMutate;
        int i7 = this.f3819r;
        if (i7 != 0) {
            AbstractC1428b.m3423g(drawableMutate, i7);
        } else {
            AbstractC1428b.m3424h(drawableMutate, null);
        }
        int intrinsicHeight = this.f3789H;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f3818q.getIntrinsicHeight();
        }
        this.f3807f.m2553b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i7) {
        this.f3819r = i7;
        Drawable drawable = this.f3818q;
        if (i7 != 0) {
            AbstractC1428b.m3423g(drawable, i7);
        } else {
            AbstractC1428b.m3424h(drawable, null);
        }
        m2027k(false);
    }

    public void setSelectedTabIndicatorGravity(int i7) {
        if (this.f3785D != i7) {
            this.f3785D = i7;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this.f3807f);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i7) {
        this.f3789H = i7;
        this.f3807f.m2553b(i7);
    }

    public void setTabGravity(int i7) {
        if (this.f3783B != i7) {
            this.f3783B = i7;
            m2020c();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f3816o != colorStateList) {
            this.f3816o = colorStateList;
            ArrayList arrayList = this.f3805d;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                TabView tabView = ((C0604b) arrayList.get(i7)).f3846g;
                if (tabView != null) {
                    tabView.m2031d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i7) {
        setTabIconTint(AbstractC1121d.m2981c(getContext(), i7));
    }

    public void setTabIndicatorAnimationMode(int i7) {
        this.f3790I = i7;
        if (i7 == 0) {
            this.f3792K = new C0603a();
            return;
        }
        if (i7 == 1) {
            this.f3792K = new C0868a(0);
        } else {
            if (i7 == 2) {
                this.f3792K = new C0868a(1);
                return;
            }
            throw new IllegalArgumentException(i7 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z6) {
        this.f3788G = z6;
        int i7 = C0873f.f5293e;
        C0873f c0873f = this.f3807f;
        c0873f.m2552a(c0873f.f5295d.getSelectedTabPosition());
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4280k(c0873f);
    }

    public void setTabMode(int i7) {
        if (i7 != this.f3786E) {
            this.f3786E = i7;
            m2020c();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f3817p == colorStateList) {
            return;
        }
        this.f3817p = colorStateList;
        int i7 = 0;
        while (true) {
            C0873f c0873f = this.f3807f;
            if (i7 >= c0873f.getChildCount()) {
                return;
            }
            View childAt = c0873f.getChildAt(i7);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i8 = TabView.f3828n;
                ((TabView) childAt).m2032e(context);
            }
            i7++;
        }
    }

    public void setTabRippleColorResource(int i7) {
        setTabRippleColor(AbstractC1121d.m2981c(getContext(), i7));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f3815n != colorStateList) {
            this.f3815n = colorStateList;
            ArrayList arrayList = this.f3805d;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                TabView tabView = ((C0604b) arrayList.get(i7)).f3846g;
                if (tabView != null) {
                    tabView.m2031d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC1947a abstractC1947a) {
        m2023g();
    }

    public void setUnboundedRipple(boolean z6) {
        if (this.f3791J == z6) {
            return;
        }
        this.f3791J = z6;
        int i7 = 0;
        while (true) {
            C0873f c0873f = this.f3807f;
            if (i7 >= c0873f.getChildCount()) {
                return;
            }
            View childAt = c0873f.getChildAt(i7);
            if (childAt instanceof TabView) {
                Context context = getContext();
                int i8 = TabView.f3828n;
                ((TabView) childAt).m2032e(context);
            }
            i7++;
        }
    }

    public void setUnboundedRippleResource(int i7) {
        setUnboundedRipple(getResources().getBoolean(i7));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i7) {
        m2018a(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC0870c interfaceC0870c) {
        InterfaceC0870c interfaceC0870c2 = this.f3794M;
        ArrayList arrayList = this.f3795N;
        if (interfaceC0870c2 != null) {
            arrayList.remove(interfaceC0870c2);
        }
        this.f3794M = interfaceC0870c;
        if (interfaceC0870c == null || arrayList.contains(interfaceC0870c)) {
            return;
        }
        arrayList.add(interfaceC0870c);
    }

    public void setScrollPosition(int i7, float f7, boolean z6, boolean z7) {
        m2025i(i7, f7, z6, z7, true);
    }

    public void setupWithViewPager(ViewPager viewPager, boolean z6) {
        m2026j(viewPager, z6, false);
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_Design_TabLayout), attributeSet, i7);
        this.f3804c = -1;
        this.f3805d = new ArrayList();
        this.f3814m = -1;
        this.f3819r = 0;
        this.f3824w = Integer.MAX_VALUE;
        this.f3789H = -1;
        this.f3795N = new ArrayList();
        this.f3803V = new C1842c(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C0873f c0873f = new C0873f(this, context2);
        this.f3807f = c0873f;
        super.addView(c0873f, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8264d0, i7, com.sekolah.cbt.R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListM2462G = AbstractC0836a.m2462G(getBackground());
        if (colorStateListM2462G != null) {
            C0529j c0529j = new C0529j();
            c0529j.m1758m(colorStateListM2462G);
            c0529j.m1756k(context2);
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            c0529j.m1757l(AbstractC1909n0.m4346i(this));
            AbstractC1889h0.m4286q(this, c0529j);
        }
        setSelectedTabIndicator(AbstractC1593j.m3796z(context2, typedArrayM4092m, 5));
        setSelectedTabIndicatorColor(typedArrayM4092m.getColor(8, 0));
        c0873f.m2553b(typedArrayM4092m.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayM4092m.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayM4092m.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayM4092m.getBoolean(9, true));
        int dimensionPixelSize = typedArrayM4092m.getDimensionPixelSize(16, 0);
        this.f3811j = dimensionPixelSize;
        this.f3810i = dimensionPixelSize;
        this.f3809h = dimensionPixelSize;
        this.f3808g = dimensionPixelSize;
        this.f3808g = typedArrayM4092m.getDimensionPixelSize(19, dimensionPixelSize);
        this.f3809h = typedArrayM4092m.getDimensionPixelSize(20, dimensionPixelSize);
        this.f3810i = typedArrayM4092m.getDimensionPixelSize(18, dimensionPixelSize);
        this.f3811j = typedArrayM4092m.getDimensionPixelSize(17, dimensionPixelSize);
        if (AbstractC1593j.m3769d0(context2, com.sekolah.cbt.R.attr.isMaterial3Theme, false)) {
            this.f3812k = com.sekolah.cbt.R.attr.textAppearanceTitleSmall;
        } else {
            this.f3812k = com.sekolah.cbt.R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayM4092m.getResourceId(24, com.sekolah.cbt.R.style.TextAppearance_Design_Tab);
        this.f3813l = resourceId;
        int[] iArr = AbstractC0735a.f4736z;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f3821t = dimensionPixelSize2;
            this.f3815n = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM4092m.hasValue(22)) {
                this.f3814m = typedArrayM4092m.getResourceId(22, resourceId);
            }
            int i8 = this.f3814m;
            if (i8 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i8, iArr);
                try {
                    typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 3);
                    if (colorStateListM3792v != null) {
                        this.f3815n = m2017e(this.f3815n.getDefaultColor(), colorStateListM3792v.getColorForState(new int[]{R.attr.state_selected}, colorStateListM3792v.getDefaultColor()));
                    }
                } finally {
                }
            }
            if (typedArrayM4092m.hasValue(25)) {
                this.f3815n = AbstractC1593j.m3792v(context2, typedArrayM4092m, 25);
            }
            if (typedArrayM4092m.hasValue(23)) {
                this.f3815n = m2017e(this.f3815n.getDefaultColor(), typedArrayM4092m.getColor(23, 0));
            }
            this.f3816o = AbstractC1593j.m3792v(context2, typedArrayM4092m, 3);
            this.f3820s = AbstractC1769e0.m4094o(typedArrayM4092m.getInt(4, -1), null);
            this.f3817p = AbstractC1593j.m3792v(context2, typedArrayM4092m, 21);
            this.f3784C = typedArrayM4092m.getInt(6, 300);
            this.f3793L = AbstractC1593j.m3772f0(context2, com.sekolah.cbt.R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8731b);
            this.f3825x = typedArrayM4092m.getDimensionPixelSize(14, -1);
            this.f3826y = typedArrayM4092m.getDimensionPixelSize(13, -1);
            this.f3823v = typedArrayM4092m.getResourceId(0, 0);
            this.f3782A = typedArrayM4092m.getDimensionPixelSize(1, 0);
            this.f3786E = typedArrayM4092m.getInt(15, 1);
            this.f3783B = typedArrayM4092m.getInt(2, 0);
            this.f3787F = typedArrayM4092m.getBoolean(12, false);
            this.f3791J = typedArrayM4092m.getBoolean(26, false);
            typedArrayM4092m.recycle();
            Resources resources = getResources();
            this.f3822u = resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.design_tab_text_size_2line);
            this.f3827z = resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.design_tab_scrollable_min_width);
            m2020c();
        } finally {
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m2018a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        m2018a(view);
    }

    public void setTabTextColors(int i7, int i8) {
        setTabTextColors(m2017e(i7, i8));
    }

    public void setSelectedTabIndicator(int i7) {
        if (i7 != 0) {
            setSelectedTabIndicator(AbstractC0836a.m2463H(getContext(), i7));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
