package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.emoji2.text.C0241u;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p015b5.C0535p;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p043f2.InterfaceC0817a;
import p070i5.AbstractC1018a;
import p087l.C1329w2;
import p123p4.C1615e;
import p123p4.C1616f;
import p123p4.C1617g;
import p123p4.C1618h;
import p138r4.AbstractC1768e;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.C2160e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements InterfaceC0817a {

    /* renamed from: K */
    public static final C1329w2 f3468K = new C1329w2(Float.class, "width", 1);

    /* renamed from: L */
    public static final C1329w2 f3469L = new C1329w2(Float.class, "height", 2);

    /* renamed from: M */
    public static final C1329w2 f3470M = new C1329w2(Float.class, "paddingStart", 3);

    /* renamed from: N */
    public static final C1329w2 f3471N = new C1329w2(Float.class, "paddingEnd", 4);

    /* renamed from: A */
    public final int f3472A;

    /* renamed from: B */
    public int f3473B;

    /* renamed from: C */
    public int f3474C;

    /* renamed from: D */
    public final ExtendedFloatingActionButtonBehavior f3475D;

    /* renamed from: E */
    public boolean f3476E;

    /* renamed from: F */
    public boolean f3477F;

    /* renamed from: G */
    public boolean f3478G;

    /* renamed from: H */
    public ColorStateList f3479H;

    /* renamed from: I */
    public int f3480I;

    /* renamed from: J */
    public int f3481J;

    /* renamed from: v */
    public int f3482v;

    /* renamed from: w */
    public final C1616f f3483w;

    /* renamed from: x */
    public final C1616f f3484x;

    /* renamed from: y */
    public final C1618h f3485y;

    /* renamed from: z */
    public final C1617g f3486z;

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1952e(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r4, int r5) {
        /*
            r0 = 2
            r1 = 1
            if (r5 == 0) goto L20
            if (r5 == r1) goto L1d
            if (r5 == r0) goto L1a
            r2 = 3
            if (r5 != r2) goto Le
            p4.f r2 = r4.f3484x
            goto L22
        Le:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unknown strategy type: "
            java.lang.String r5 = androidx.activity.AbstractC0068h.m148h(r5, r0)
            r4.<init>(r5)
            throw r4
        L1a:
            p4.f r2 = r4.f3483w
            goto L22
        L1d:
            p4.g r2 = r4.f3486z
            goto L22
        L20:
            p4.h r2 = r4.f3485y
        L22:
            boolean r3 = r2.mo3844h()
            if (r3 == 0) goto L29
            return
        L29:
            java.util.WeakHashMap r3 = p151t2.AbstractC1945z0.f7889a
            boolean r3 = p151t2.AbstractC1900k0.m4316c(r4)
            if (r3 != 0) goto L45
            int r3 = r4.getVisibility()
            if (r3 == 0) goto L3c
            int r1 = r4.f3482v
            if (r1 != r0) goto L41
            goto L91
        L3c:
            int r3 = r4.f3482v
            if (r3 == r1) goto L41
            goto L91
        L41:
            boolean r1 = r4.f3478G
            if (r1 == 0) goto L91
        L45:
            boolean r1 = r4.isInEditMode()
            if (r1 != 0) goto L91
            if (r5 != r0) goto L68
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            if (r5 == 0) goto L5c
            int r0 = r5.width
            r4.f3480I = r0
            int r5 = r5.height
            r4.f3481J = r5
            goto L68
        L5c:
            int r5 = r4.getWidth()
            r4.f3480I = r5
            int r5 = r4.getHeight()
            r4.f3481J = r5
        L68:
            r5 = 0
            r4.measure(r5, r5)
            android.animation.AnimatorSet r4 = r2.mo3837a()
            a4.a r0 = new a4.a
            r1 = 7
            r0.<init>(r1, r2)
            r4.addListener(r0)
            java.util.ArrayList r0 = r2.f7027c
            int r1 = r0.size()
        L7f:
            if (r5 >= r1) goto L8d
            java.lang.Object r2 = r0.get(r5)
            int r5 = r5 + 1
            android.animation.Animator$AnimatorListener r2 = (android.animation.Animator.AnimatorListener) r2
            r4.addListener(r2)
            goto L7f
        L8d:
            r4.start()
            return
        L91:
            r2.mo3843g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.m1952e(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton, int):void");
    }

    /* renamed from: f */
    public final void m1953f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // p043f2.InterfaceC0817a
    public AbstractC0818b getBehavior() {
        return this.f3475D;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i7 = this.f3472A;
        if (i7 >= 0) {
            return i7;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return getIconSize() + (Math.min(AbstractC1893i0.m4300f(this), AbstractC1893i0.m4299e(this)) * 2);
    }

    public C2160e getExtendMotionSpec() {
        return this.f3484x.f7030f;
    }

    public C2160e getHideMotionSpec() {
        return this.f3486z.f7030f;
    }

    public C2160e getShowMotionSpec() {
        return this.f3485y.f7030f;
    }

    public C2160e getShrinkMotionSpec() {
        return this.f3483w.f7030f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3476E && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f3476E = false;
            this.f3483w.mo3843g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z6) {
        this.f3478G = z6;
    }

    public void setExtendMotionSpec(C2160e c2160e) {
        this.f3484x.f7030f = c2160e;
    }

    public void setExtendMotionSpecResource(int i7) {
        setExtendMotionSpec(C2160e.m4808b(getContext(), i7));
    }

    public void setExtended(boolean z6) {
        if (this.f3476E == z6) {
            return;
        }
        C1616f c1616f = z6 ? this.f3484x : this.f3483w;
        if (c1616f.mo3844h()) {
            return;
        }
        c1616f.mo3843g();
    }

    public void setHideMotionSpec(C2160e c2160e) {
        this.f3486z.f7030f = c2160e;
    }

    public void setHideMotionSpecResource(int i7) {
        setHideMotionSpec(C2160e.m4808b(getContext(), i7));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i7, int i8, int i9, int i10) {
        super.setPadding(i7, i8, i9, i10);
        if (!this.f3476E || this.f3477F) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        this.f3473B = AbstractC1893i0.m4300f(this);
        this.f3474C = AbstractC1893i0.m4299e(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i7, int i8, int i9, int i10) {
        super.setPaddingRelative(i7, i8, i9, i10);
        if (!this.f3476E || this.f3477F) {
            return;
        }
        this.f3473B = i7;
        this.f3474C = i9;
    }

    public void setShowMotionSpec(C2160e c2160e) {
        this.f3485y.f7030f = c2160e;
    }

    public void setShowMotionSpecResource(int i7) {
        setShowMotionSpec(C2160e.m4808b(getContext(), i7));
    }

    public void setShrinkMotionSpec(C2160e c2160e) {
        this.f3483w.f7030f = c2160e;
    }

    public void setShrinkMotionSpecResource(int i7) {
        setShrinkMotionSpec(C2160e.m4808b(getContext(), i7));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i7) {
        super.setTextColor(i7);
        this.f3479H = getTextColors();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends AbstractC0818b {

        /* renamed from: c */
        public Rect f3487c;

        /* renamed from: d */
        public final boolean f3488d;

        /* renamed from: e */
        public final boolean f3489e;

        public ExtendedFloatingActionButtonBehavior() {
            this.f3488d = false;
            this.f3489e = true;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: e */
        public final /* bridge */ /* synthetic */ boolean mo1954e(View view, Rect rect) {
            return false;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: g */
        public final void mo1874g(C0821e c0821e) {
            if (c0821e.f5143h == 0) {
                c0821e.f5143h = 80;
            }
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: h */
        public final boolean mo1823h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                m1955w(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof C0821e ? ((C0821e) layoutParams).f5136a instanceof BottomSheetBehavior : false) {
                    m1956x(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: l */
        public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList arrayListM750o = coordinatorLayout.m750o(extendedFloatingActionButton);
            int size = arrayListM750o.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view2 = (View) arrayListM750o.get(i8);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof C0821e ? ((C0821e) layoutParams).f5136a instanceof BottomSheetBehavior : false) && m1956x(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m1955w(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m754u(i7, extendedFloatingActionButton);
            return true;
        }

        /* renamed from: w */
        public final boolean m1955w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            C0821e c0821e = (C0821e) extendedFloatingActionButton.getLayoutParams();
            boolean z6 = this.f3488d;
            boolean z7 = this.f3489e;
            if ((!z6 && !z7) || c0821e.f5141f != appBarLayout.getId()) {
                return false;
            }
            if (this.f3487c == null) {
                this.f3487c = new Rect();
            }
            Rect rect = this.f3487c;
            AbstractC1768e.m4077a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.m1952e(extendedFloatingActionButton, z7 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.m1952e(extendedFloatingActionButton, z7 ? 3 : 0);
            }
            return true;
        }

        /* renamed from: x */
        public final boolean m1956x(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            C0821e c0821e = (C0821e) extendedFloatingActionButton.getLayoutParams();
            boolean z6 = this.f3488d;
            boolean z7 = this.f3489e;
            if ((!z6 && !z7) || c0821e.f5141f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((C0821e) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.m1952e(extendedFloatingActionButton, z7 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.m1952e(extendedFloatingActionButton, z7 ? 3 : 0);
            }
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8283r);
            this.f3488d = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f3489e = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [androidx.compose.ui.platform.o2] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.emoji2.text.u] */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i7);
        boolean z6 = false;
        this.f3482v = 0;
        int i8 = 28;
        C0001a c0001a = new C0001a(i8, z6);
        C1618h c1618h = new C1618h(this, c0001a);
        this.f3485y = c1618h;
        C1617g c1617g = new C1617g(this, c0001a);
        this.f3486z = c1617g;
        this.f3476E = true;
        this.f3477F = false;
        this.f3478G = false;
        Context context2 = getContext();
        this.f3475D = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8282q, i7, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        C2160e c2160eM4807a = C2160e.m4807a(context2, typedArrayM4092m, 5);
        C2160e c2160eM4807a2 = C2160e.m4807a(context2, typedArrayM4092m, 4);
        C2160e c2160eM4807a3 = C2160e.m4807a(context2, typedArrayM4092m, 2);
        C2160e c2160eM4807a4 = C2160e.m4807a(context2, typedArrayM4092m, 6);
        this.f3472A = typedArrayM4092m.getDimensionPixelSize(0, -1);
        int i9 = typedArrayM4092m.getInt(3, 1);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        this.f3473B = AbstractC1893i0.m4300f(this);
        this.f3474C = AbstractC1893i0.m4299e(this);
        C0001a c0001a2 = new C0001a(i8, z6);
        C1615e c1615e = new C1615e(this, 1);
        ?? c0170o2 = new C0170o2(21, this, c1615e, false);
        ?? c0241u = new C0241u(this, (C0170o2) c0170o2, c1615e);
        boolean z7 = true;
        if (i9 != 1) {
            c1615e = i9 != 2 ? c0241u : c0170o2;
            z7 = true;
        }
        C1616f c1616f = new C1616f(this, c0001a2, c1615e, z7);
        this.f3484x = c1616f;
        C1616f c1616f2 = new C1616f(this, c0001a2, new C1615e(this, 0), false);
        this.f3483w = c1616f2;
        c1618h.f7030f = c2160eM4807a;
        c1617g.f7030f = c2160eM4807a2;
        c1616f.f7030f = c2160eM4807a3;
        c1616f2.f7030f = c2160eM4807a4;
        typedArrayM4092m.recycle();
        setShapeAppearanceModel(C0535p.m1772c(context2, attributeSet, i7, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, C0535p.f2959m).m1768a());
        this.f3479H = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.f3479H = getTextColors();
    }
}
