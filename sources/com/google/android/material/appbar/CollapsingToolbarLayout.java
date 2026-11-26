package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p029d4.C0724a;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1119b;
import p098m2.AbstractC1429c;
import p108n4.C1505a;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p138r4.AbstractC1768e;
import p138r4.AbstractC1769e0;
import p138r4.C1766d;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;
import p184y3.C2199d;
import p184y3.C2200e;
import p184y3.C2205j;
import p184y3.InterfaceC2201f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: A */
    public int f3083A;

    /* renamed from: B */
    public int f3084B;

    /* renamed from: C */
    public C1879e2 f3085C;

    /* renamed from: D */
    public int f3086D;

    /* renamed from: E */
    public boolean f3087E;

    /* renamed from: F */
    public int f3088F;

    /* renamed from: G */
    public boolean f3089G;

    /* renamed from: c */
    public boolean f3090c;

    /* renamed from: d */
    public final int f3091d;

    /* renamed from: e */
    public ViewGroup f3092e;

    /* renamed from: f */
    public View f3093f;

    /* renamed from: g */
    public View f3094g;

    /* renamed from: h */
    public int f3095h;

    /* renamed from: i */
    public int f3096i;

    /* renamed from: j */
    public int f3097j;

    /* renamed from: k */
    public int f3098k;

    /* renamed from: l */
    public final Rect f3099l;

    /* renamed from: m */
    public final C1766d f3100m;

    /* renamed from: n */
    public final C1505a f3101n;

    /* renamed from: o */
    public boolean f3102o;

    /* renamed from: p */
    public boolean f3103p;

    /* renamed from: q */
    public Drawable f3104q;

    /* renamed from: r */
    public Drawable f3105r;

    /* renamed from: s */
    public int f3106s;

    /* renamed from: t */
    public boolean f3107t;

    /* renamed from: u */
    public ValueAnimator f3108u;

    /* renamed from: v */
    public long f3109v;

    /* renamed from: w */
    public final TimeInterpolator f3110w;

    /* renamed from: x */
    public final TimeInterpolator f3111x;

    /* renamed from: y */
    public int f3112y;

    /* renamed from: z */
    public C2200e f3113z;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static C2205j m1826b(View view) {
        C2205j c2205j = (C2205j) view.getTag(R.id.view_offset_helper);
        if (c2205j != null) {
            return c2205j;
        }
        C2205j c2205j2 = new C2205j(view);
        view.setTag(R.id.view_offset_helper, c2205j2);
        return c2205j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            android.content.Context r0 = r3.getContext()
            r1 = 2130903330(0x7f030122, float:1.7413475E38)
            android.util.TypedValue r1 = p121p1.AbstractC1593j.m3767c0(r0, r1)
            if (r1 != 0) goto Le
            goto L20
        Le:
            int r2 = r1.resourceId
            if (r2 == 0) goto L17
            android.content.res.ColorStateList r0 = p075j2.AbstractC1121d.m2981c(r0, r2)
            goto L21
        L17:
            int r0 = r1.data
            if (r0 == 0) goto L20
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L28
            int r0 = r0.getDefaultColor()
            return r0
        L28:
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131099742(0x7f06005e, float:1.7811846E38)
            float r0 = r0.getDimension(r1)
            n4.a r1 = r3.f3101n
            int r2 = r1.f6835d
            int r0 = r1.m3602a(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.getDefaultContentScrimColorForTitleCollapseFadeMode():int");
    }

    /* renamed from: a */
    public final void m1827a() {
        if (this.f3090c) {
            ViewGroup viewGroup = null;
            this.f3092e = null;
            this.f3093f = null;
            int i7 = this.f3091d;
            if (i7 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i7);
                this.f3092e = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f3093f = view;
                }
            }
            if (this.f3092e == null) {
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f3092e = viewGroup;
            }
            m1828c();
            this.f3090c = false;
        }
    }

    /* renamed from: c */
    public final void m1828c() {
        View view;
        if (!this.f3102o && (view = this.f3094g) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f3094g);
            }
        }
        if (!this.f3102o || this.f3092e == null) {
            return;
        }
        if (this.f3094g == null) {
            this.f3094g = new View(getContext());
        }
        if (this.f3094g.getParent() == null) {
            this.f3092e.addView(this.f3094g, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2199d;
    }

    /* renamed from: d */
    public final void m1829d() {
        if (this.f3104q == null && this.f3105r == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f3083A < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m1827a();
        if (this.f3092e == null && (drawable = this.f3104q) != null && this.f3106s > 0) {
            drawable.mutate().setAlpha(this.f3106s);
            this.f3104q.draw(canvas);
        }
        if (this.f3102o && this.f3103p) {
            ViewGroup viewGroup = this.f3092e;
            C1766d c1766d = this.f3100m;
            if (viewGroup == null || this.f3104q == null || this.f3106s <= 0 || this.f3084B != 1 || c1766d.f7577b >= c1766d.f7583e) {
                c1766d.m4064d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f3104q.getBounds(), Region.Op.DIFFERENCE);
                c1766d.m4064d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f3105r == null || this.f3106s <= 0) {
            return;
        }
        C1879e2 c1879e2 = this.f3085C;
        int iM4258d = c1879e2 != null ? c1879e2.m4258d() : 0;
        if (iM4258d > 0) {
            this.f3105r.setBounds(0, -this.f3083A, getWidth(), iM4258d - this.f3083A);
            this.f3105r.mutate().setAlpha(this.f3106s);
            this.f3105r.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j7) {
        boolean z6;
        View view2;
        Drawable drawable = this.f3104q;
        if (drawable == null || this.f3106s <= 0 || ((view2 = this.f3093f) == null || view2 == this ? view != this.f3092e : view != view2)) {
            z6 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.f3084B == 1 && view != null && this.f3102o) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.f3104q.mutate().setAlpha(this.f3106s);
            this.f3104q.draw(canvas);
            z6 = true;
        }
        return super.drawChild(canvas, view, j7) || z6;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3105r;
        boolean z6 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f3104q;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C1766d c1766d = this.f3100m;
        if (c1766d != null) {
            c1766d.f7566R = drawableState;
            ColorStateList colorStateList2 = c1766d.f7603o;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c1766d.f7601n) != null && colorStateList.isStateful())) {
                c1766d.m4068i(false);
                z6 = true;
            }
            state |= z6;
        }
        if (state) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m1830e(int i7, int i8, int i9, int i10, boolean z6) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.f3102o || (view = this.f3094g) == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int titleMarginStart = 0;
        boolean z7 = AbstractC1900k0.m4315b(view) && this.f3094g.getVisibility() == 0;
        this.f3103p = z7;
        if (z7 || z6) {
            boolean z8 = AbstractC1893i0.m4298d(this) == 1;
            View view2 = this.f3093f;
            if (view2 == null) {
                view2 = this.f3092e;
            }
            int height = ((getHeight() - m1826b(view2).f9075b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((C2199d) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f3094g;
            Rect rect = this.f3099l;
            AbstractC1768e.m4077a(this, view3, rect);
            ViewGroup viewGroup = this.f3092e;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i11 = rect.left + (z8 ? titleMarginEnd : titleMarginStart);
            int i12 = rect.top + height + titleMarginTop;
            int i13 = rect.right;
            if (!z8) {
                titleMarginStart = titleMarginEnd;
            }
            int i14 = i13 - titleMarginStart;
            int i15 = (rect.bottom + height) - titleMarginBottom;
            C1766d c1766d = this.f3100m;
            Rect rect2 = c1766d.f7589h;
            if (rect2.left != i11 || rect2.top != i12 || rect2.right != i14 || rect2.bottom != i15) {
                rect2.set(i11, i12, i14, i15);
                c1766d.f7567S = true;
            }
            int i16 = z8 ? this.f3097j : this.f3095h;
            int i17 = rect.top + this.f3096i;
            int i18 = (i9 - i7) - (z8 ? this.f3095h : this.f3097j);
            int i19 = (i10 - i8) - this.f3098k;
            Rect rect3 = c1766d.f7587g;
            if (rect3.left != i16 || rect3.top != i17 || rect3.right != i18 || rect3.bottom != i19) {
                rect3.set(i16, i17, i18, i19);
                c1766d.f7567S = true;
            }
            c1766d.m4068i(z6);
        }
    }

    /* renamed from: f */
    public final void m1831f() {
        if (this.f3092e != null && this.f3102o && TextUtils.isEmpty(this.f3100m.f7555G)) {
            ViewGroup viewGroup = this.f3092e;
            setTitle(viewGroup instanceof Toolbar ? ((Toolbar) viewGroup).getTitle() : viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C2199d c2199d = new C2199d(-1, -1);
        c2199d.f9058a = 0;
        c2199d.f9059b = 0.5f;
        return c2199d;
    }

    public int getCollapsedTitleGravity() {
        return this.f3100m.f7595k;
    }

    public float getCollapsedTitleTextSize() {
        return this.f3100m.f7599m;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f3100m.f7614w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f3104q;
    }

    public int getExpandedTitleGravity() {
        return this.f3100m.f7593j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f3098k;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f3097j;
    }

    public int getExpandedTitleMarginStart() {
        return this.f3095h;
    }

    public int getExpandedTitleMarginTop() {
        return this.f3096i;
    }

    public float getExpandedTitleTextSize() {
        return this.f3100m.f7597l;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f3100m.f7617z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.f3100m.f7608q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f3100m.f7592i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.f3100m.f7592i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f3100m.f7592i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f3100m.f7602n0;
    }

    public int getScrimAlpha() {
        return this.f3106s;
    }

    public long getScrimAnimationDuration() {
        return this.f3109v;
    }

    public int getScrimVisibleHeightTrigger() {
        int i7 = this.f3112y;
        if (i7 >= 0) {
            return i7 + this.f3086D + this.f3088F;
        }
        C1879e2 c1879e2 = this.f3085C;
        int iM4258d = c1879e2 != null ? c1879e2.m4258d() : 0;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4273d = AbstractC1889h0.m4273d(this);
        return iM4273d > 0 ? Math.min((iM4273d * 2) + iM4258d, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f3105r;
    }

    public CharSequence getTitle() {
        if (this.f3102o) {
            return this.f3100m.f7555G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f3084B;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f3100m.f7570V;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f3100m.f7554F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f3084B == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            setFitsSystemWindows(AbstractC1889h0.m4271b(appBarLayout));
            if (this.f3113z == null) {
                this.f3113z = new C2200e(this);
            }
            C2200e c2200e = this.f3113z;
            if (appBarLayout.f3060j == null) {
                appBarLayout.f3060j = new ArrayList();
            }
            if (c2200e != null && !appBarLayout.f3060j.contains(c2200e)) {
                appBarLayout.f3060j.add(c2200e);
            }
            AbstractC1903l0.m4323c(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3100m.m4067h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        C2200e c2200e = this.f3113z;
        if (c2200e != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f3060j) != null) {
            arrayList.remove(c2200e);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        C1879e2 c1879e2 = this.f3085C;
        if (c1879e2 != null) {
            int iM4258d = c1879e2.m4258d();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (!AbstractC1889h0.m4271b(childAt) && childAt.getTop() < iM4258d) {
                    childAt.offsetTopAndBottom(iM4258d);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            C2205j c2205jM1826b = m1826b(getChildAt(i12));
            View view = c2205jM1826b.f9074a;
            c2205jM1826b.f9075b = view.getTop();
            c2205jM1826b.f9076c = view.getLeft();
        }
        m1830e(i7, i8, i9, i10, false);
        m1831f();
        m1829d();
        int childCount3 = getChildCount();
        for (int i13 = 0; i13 < childCount3; i13++) {
            m1826b(getChildAt(i13)).m4879a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            r9.m1827a()
            super.onMeasure(r10, r11)
            int r11 = android.view.View.MeasureSpec.getMode(r11)
            t2.e2 r0 = r9.f3085C
            if (r0 == 0) goto L13
            int r0 = r0.m4258d()
            goto L14
        L13:
            r0 = 0
        L14:
            r1 = 1073741824(0x40000000, float:2.0)
            if (r11 == 0) goto L1c
            boolean r11 = r9.f3087E
            if (r11 == 0) goto L2c
        L1c:
            if (r0 <= 0) goto L2c
            r9.f3086D = r0
            int r11 = r9.getMeasuredHeight()
            int r11 = r11 + r0
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r1)
            super.onMeasure(r10, r11)
        L2c:
            boolean r11 = r9.f3089G
            if (r11 == 0) goto L7f
            r4.d r11 = r9.f3100m
            int r0 = r11.f7602n0
            r2 = 1
            if (r0 <= r2) goto L7f
            r9.m1831f()
            int r6 = r9.getMeasuredWidth()
            int r7 = r9.getMeasuredHeight()
            r8 = 1
            r4 = 0
            r5 = 0
            r3 = r9
            r3.m1830e(r4, r5, r6, r7, r8)
            int r0 = r11.f7605p
            if (r0 <= r2) goto L80
            android.text.TextPaint r4 = r11.f7569U
            float r5 = r11.f7597l
            r4.setTextSize(r5)
            android.graphics.Typeface r5 = r11.f7617z
            r4.setTypeface(r5)
            float r11 = r11.f7588g0
            r4.setLetterSpacing(r11)
            float r11 = r4.ascent()
            float r11 = -r11
            float r4 = r4.descent()
            float r4 = r4 + r11
            int r11 = java.lang.Math.round(r4)
            int r0 = r0 - r2
            int r0 = r0 * r11
            r3.f3088F = r0
            int r11 = r9.getMeasuredHeight()
            int r0 = r3.f3088F
            int r11 = r11 + r0
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r1)
            super.onMeasure(r10, r11)
            goto L80
        L7f:
            r3 = r9
        L80:
            android.view.ViewGroup r10 = r3.f3092e
            if (r10 == 0) goto Lc4
            android.view.View r11 = r3.f3093f
            if (r11 == 0) goto La8
            if (r11 != r3) goto L8b
            goto La8
        L8b:
            android.view.ViewGroup$LayoutParams r10 = r11.getLayoutParams()
            boolean r0 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto La0
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            int r11 = r11.getMeasuredHeight()
            int r0 = r10.topMargin
            int r11 = r11 + r0
            int r10 = r10.bottomMargin
            int r11 = r11 + r10
            goto La4
        La0:
            int r11 = r11.getMeasuredHeight()
        La4:
            r9.setMinimumHeight(r11)
            return
        La8:
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            boolean r0 = r11 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto Lbd
            android.view.ViewGroup$MarginLayoutParams r11 = (android.view.ViewGroup.MarginLayoutParams) r11
            int r10 = r10.getMeasuredHeight()
            int r0 = r11.topMargin
            int r10 = r10 + r0
            int r11 = r11.bottomMargin
            int r10 = r10 + r11
            goto Lc1
        Lbd:
            int r10 = r10.getMeasuredHeight()
        Lc1:
            r9.setMinimumHeight(r10)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        Drawable drawable = this.f3104q;
        if (drawable != null) {
            ViewGroup viewGroup = this.f3092e;
            if (this.f3084B == 1 && viewGroup != null && this.f3102o) {
                i8 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i7, i8);
        }
    }

    public void setCollapsedTitleGravity(int i7) {
        this.f3100m.m4071l(i7);
    }

    public void setCollapsedTitleTextAppearance(int i7) {
        this.f3100m.m4070k(i7);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        C1766d c1766d = this.f3100m;
        if (c1766d.f7603o != colorStateList) {
            c1766d.f7603o = colorStateList;
            c1766d.m4068i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f7) {
        C1766d c1766d = this.f3100m;
        if (c1766d.f7599m != f7) {
            c1766d.f7599m = f7;
            c1766d.m4068i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        C1766d c1766d = this.f3100m;
        if (c1766d.m4072m(typeface)) {
            c1766d.m4068i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f3104q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3104q = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.f3092e;
                if (this.f3084B == 1 && viewGroup != null && this.f3102o) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.f3104q.setCallback(this);
                this.f3104q.setAlpha(this.f3106s);
            }
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    public void setContentScrimColor(int i7) {
        setContentScrim(new ColorDrawable(i7));
    }

    public void setContentScrimResource(int i7) {
        setContentScrim(AbstractC1119b.m2974b(getContext(), i7));
    }

    public void setExpandedTitleColor(int i7) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setExpandedTitleGravity(int i7) {
        C1766d c1766d = this.f3100m;
        if (c1766d.f7593j != i7) {
            c1766d.f7593j = i7;
            c1766d.m4068i(false);
        }
    }

    public void setExpandedTitleMargin(int i7, int i8, int i9, int i10) {
        this.f3095h = i7;
        this.f3096i = i8;
        this.f3097j = i9;
        this.f3098k = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i7) {
        this.f3098k = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i7) {
        this.f3097j = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i7) {
        this.f3095h = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i7) {
        this.f3096i = i7;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i7) {
        this.f3100m.m4073n(i7);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        C1766d c1766d = this.f3100m;
        if (c1766d.f7601n != colorStateList) {
            c1766d.f7601n = colorStateList;
            c1766d.m4068i(false);
        }
    }

    public void setExpandedTitleTextSize(float f7) {
        C1766d c1766d = this.f3100m;
        if (c1766d.f7597l != f7) {
            c1766d.f7597l = f7;
            c1766d.m4068i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        C1766d c1766d = this.f3100m;
        if (c1766d.m4074o(typeface)) {
            c1766d.m4068i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z6) {
        this.f3089G = z6;
    }

    public void setForceApplySystemWindowInsetTop(boolean z6) {
        this.f3087E = z6;
    }

    public void setHyphenationFrequency(int i7) {
        this.f3100m.f7608q0 = i7;
    }

    public void setLineSpacingAdd(float f7) {
        this.f3100m.f7604o0 = f7;
    }

    public void setLineSpacingMultiplier(float f7) {
        this.f3100m.f7606p0 = f7;
    }

    public void setMaxLines(int i7) {
        C1766d c1766d = this.f3100m;
        if (i7 != c1766d.f7602n0) {
            c1766d.f7602n0 = i7;
            Bitmap bitmap = c1766d.f7559K;
            if (bitmap != null) {
                bitmap.recycle();
                c1766d.f7559K = null;
            }
            c1766d.m4068i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z6) {
        this.f3100m.f7558J = z6;
    }

    public void setScrimAlpha(int i7) {
        ViewGroup viewGroup;
        if (i7 != this.f3106s) {
            if (this.f3104q != null && (viewGroup = this.f3092e) != null) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4280k(viewGroup);
            }
            this.f3106s = i7;
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    public void setScrimAnimationDuration(long j7) {
        this.f3109v = j7;
    }

    public void setScrimVisibleHeightTrigger(int i7) {
        if (this.f3112y != i7) {
            this.f3112y = i7;
            m1829d();
        }
    }

    public void setScrimsShown(boolean z6) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        setScrimsShown(z6, AbstractC1900k0.m4316c(this) && !isInEditMode());
    }

    public void setStaticLayoutBuilderConfigurer(InterfaceC2201f interfaceC2201f) {
        C1766d c1766d = this.f3100m;
        if (interfaceC2201f != null) {
            c1766d.m4068i(true);
        } else {
            c1766d.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f3105r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3105r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f3105r.setState(getDrawableState());
                }
                Drawable drawable3 = this.f3105r;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1429c.m3427b(drawable3, AbstractC1893i0.m4298d(this));
                this.f3105r.setVisible(getVisibility() == 0, false);
                this.f3105r.setCallback(this);
                this.f3105r.setAlpha(this.f3106s);
            }
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    public void setStatusBarScrimColor(int i7) {
        setStatusBarScrim(new ColorDrawable(i7));
    }

    public void setStatusBarScrimResource(int i7) {
        setStatusBarScrim(AbstractC1119b.m2974b(getContext(), i7));
    }

    public void setTitle(CharSequence charSequence) {
        C1766d c1766d = this.f3100m;
        if (charSequence == null || !TextUtils.equals(c1766d.f7555G, charSequence)) {
            c1766d.f7555G = charSequence;
            c1766d.f7556H = null;
            Bitmap bitmap = c1766d.f7559K;
            if (bitmap != null) {
                bitmap.recycle();
                c1766d.f7559K = null;
            }
            c1766d.m4068i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i7) {
        this.f3084B = i7;
        boolean z6 = i7 == 1;
        this.f3100m.f7579c = z6;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f3084B == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z6 && this.f3104q == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        C1766d c1766d = this.f3100m;
        c1766d.f7554F = truncateAt;
        c1766d.m4068i(false);
    }

    public void setTitleEnabled(boolean z6) {
        if (z6 != this.f3102o) {
            this.f3102o = z6;
            setContentDescription(getTitle());
            m1828c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        C1766d c1766d = this.f3100m;
        c1766d.f7570V = timeInterpolator;
        c1766d.m4068i(false);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z6 = i7 == 0;
        Drawable drawable = this.f3105r;
        if (drawable != null && drawable.isVisible() != z6) {
            this.f3105r.setVisible(z6, false);
        }
        Drawable drawable2 = this.f3104q;
        if (drawable2 == null || drawable2.isVisible() == z6) {
            return;
        }
        this.f3104q.setVisible(z6, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3104q || drawable == this.f3105r;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C2199d c2199d = new C2199d(context, attributeSet);
        c2199d.f9058a = 0;
        c2199d.f9059b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8281p);
        c2199d.f9058a = typedArrayObtainStyledAttributes.getInt(0, 0);
        c2199d.f9059b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return c2199d;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i7) {
        int i8;
        ColorStateList colorStateListM3792v;
        ColorStateList colorStateListM3792v2;
        TextUtils.TruncateAt truncateAt;
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Design_CollapsingToolbar), attributeSet, i7);
        this.f3090c = true;
        this.f3099l = new Rect();
        this.f3112y = -1;
        this.f3086D = 0;
        this.f3088F = 0;
        Context context2 = getContext();
        C1766d c1766d = new C1766d(this);
        this.f3100m = c1766d;
        c1766d.f7571W = AbstractC2156a.f8734e;
        c1766d.m4068i(false);
        c1766d.f7558J = false;
        this.f3101n = new C1505a(context2);
        AbstractC1769e0.m4082c(context2, attributeSet, i7, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = AbstractC2085a.f8280o;
        AbstractC1769e0.m4083d(context2, attributeSet, iArr, i7, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i7, R.style.Widget_Design_CollapsingToolbar);
        int i9 = typedArrayObtainStyledAttributes.getInt(4, 8388691);
        if (c1766d.f7593j != i9) {
            c1766d.f7593j = i9;
            c1766d.m4068i(false);
        }
        c1766d.m4071l(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f3098k = dimensionPixelSize;
        this.f3097j = dimensionPixelSize;
        this.f3096i = dimensionPixelSize;
        this.f3095h = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f3095h = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f3097j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f3096i = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f3098k = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        this.f3102o = typedArrayObtainStyledAttributes.getBoolean(20, true);
        int i10 = 18;
        setTitle(typedArrayObtainStyledAttributes.getText(18));
        c1766d.m4073n(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        c1766d.m4070k(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            c1766d.m4073n(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            c1766d.m4070k(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            int i11 = typedArrayObtainStyledAttributes.getInt(22, -1);
            if (i11 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i11 == 1) {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            } else if (i11 != 3) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            }
            setTitleEllipsize(truncateAt);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11) && c1766d.f7601n != (colorStateListM3792v2 = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 11))) {
            c1766d.f7601n = colorStateListM3792v2;
            c1766d.m4068i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2) && c1766d.f7603o != (colorStateListM3792v = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 2))) {
            c1766d.f7603o = colorStateListM3792v;
            c1766d.m4068i(false);
        }
        this.f3112y = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        if (typedArrayObtainStyledAttributes.hasValue(14) && (i8 = typedArrayObtainStyledAttributes.getInt(14, 1)) != c1766d.f7602n0) {
            c1766d.f7602n0 = i8;
            Bitmap bitmap = c1766d.f7559K;
            if (bitmap != null) {
                bitmap.recycle();
                c1766d.f7559K = null;
            }
            c1766d.m4068i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            c1766d.f7570V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(21, 0));
            c1766d.m4068i(false);
        }
        this.f3109v = typedArrayObtainStyledAttributes.getInt(15, 600);
        this.f3110w = AbstractC1593j.m3772f0(context2, R.attr.motionEasingStandardInterpolator, AbstractC2156a.f8732c);
        this.f3111x = AbstractC1593j.m3772f0(context2, R.attr.motionEasingStandardInterpolator, AbstractC2156a.f8733d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(3));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(17));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(19, 0));
        this.f3091d = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.f3087E = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.f3089G = typedArrayObtainStyledAttributes.getBoolean(12, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        C1732b c1732b = new C1732b(i10, this);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1909n0.m4358u(this, c1732b);
    }

    public void setCollapsedTitleTextColor(int i7) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setScrimsShown(boolean z6, boolean z7) {
        TimeInterpolator timeInterpolator;
        if (this.f3107t != z6) {
            if (z7) {
                int i7 = z6 ? 255 : 0;
                m1827a();
                ValueAnimator valueAnimator = this.f3108u;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f3108u = valueAnimator2;
                    if (i7 > this.f3106s) {
                        timeInterpolator = this.f3110w;
                    } else {
                        timeInterpolator = this.f3111x;
                    }
                    valueAnimator2.setInterpolator(timeInterpolator);
                    this.f3108u.addUpdateListener(new C0724a(6, this));
                } else if (valueAnimator.isRunning()) {
                    this.f3108u.cancel();
                }
                this.f3108u.setDuration(this.f3109v);
                this.f3108u.setIntValues(this.f3106s, i7);
                this.f3108u.start();
            } else {
                setScrimAlpha(z6 ? 255 : 0);
            }
            this.f3107t = z6;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        C2199d c2199d = new C2199d(-1, -1);
        c2199d.f9058a = 0;
        c2199d.f9059b = 0.5f;
        return c2199d;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C2199d c2199d = new C2199d(layoutParams);
        c2199d.f9058a = 0;
        c2199d.f9059b = 0.5f;
        return c2199d;
    }
}
