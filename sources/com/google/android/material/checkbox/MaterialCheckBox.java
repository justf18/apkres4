package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p005a4.C0047a;
import p048g.AbstractC0836a;
import p061h4.C0940a;
import p070i5.AbstractC1018a;
import p083k2.AbstractC1188i;
import p083k2.AbstractC1193n;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p123p4.C1613c;
import p137r3.C1746b;
import p137r3.C1748d;
import p137r3.C1749e;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;
import p174w4.C2088c;
import p177x2.AbstractC2135b;
import p177x2.AbstractC2136c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* renamed from: A */
    public static final int[] f3310A = {R.attr.state_indeterminate};

    /* renamed from: B */
    public static final int[] f3311B = {R.attr.state_error};

    /* renamed from: C */
    public static final int[][] f3312C = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: D */
    public static final int f3313D = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* renamed from: g */
    public final LinkedHashSet f3314g;

    /* renamed from: h */
    public final LinkedHashSet f3315h;

    /* renamed from: i */
    public ColorStateList f3316i;

    /* renamed from: j */
    public boolean f3317j;

    /* renamed from: k */
    public boolean f3318k;

    /* renamed from: l */
    public boolean f3319l;

    /* renamed from: m */
    public CharSequence f3320m;

    /* renamed from: n */
    public Drawable f3321n;

    /* renamed from: o */
    public Drawable f3322o;

    /* renamed from: p */
    public boolean f3323p;

    /* renamed from: q */
    public ColorStateList f3324q;

    /* renamed from: r */
    public ColorStateList f3325r;

    /* renamed from: s */
    public PorterDuff.Mode f3326s;

    /* renamed from: t */
    public int f3327t;

    /* renamed from: u */
    public int[] f3328u;

    /* renamed from: v */
    public boolean f3329v;

    /* renamed from: w */
    public CharSequence f3330w;

    /* renamed from: x */
    public CompoundButton.OnCheckedChangeListener f3331x;

    /* renamed from: y */
    public final C1749e f3332y;

    /* renamed from: z */
    public final C2088c f3333z;

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    private String getButtonStateDescription() {
        int i7 = this.f3327t;
        return i7 == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i7 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f3316i == null) {
            int iM2460E = AbstractC0836a.m2460E(R.attr.colorControlActivated, this);
            int iM2460E2 = AbstractC0836a.m2460E(R.attr.colorError, this);
            int iM2460E3 = AbstractC0836a.m2460E(R.attr.colorSurface, this);
            int iM2460E4 = AbstractC0836a.m2460E(R.attr.colorOnSurface, this);
            this.f3316i = new ColorStateList(f3312C, new int[]{AbstractC0836a.m2470Q(iM2460E3, 1.0f, iM2460E2), AbstractC0836a.m2470Q(iM2460E3, 1.0f, iM2460E), AbstractC0836a.m2470Q(iM2460E3, 0.54f, iM2460E4), AbstractC0836a.m2470Q(iM2460E3, 0.38f, iM2460E4), AbstractC0836a.m2470Q(iM2460E3, 0.38f, iM2460E4)});
        }
        return this.f3316i;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f3324q;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* renamed from: a */
    public final void m1922a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0047a c0047a;
        this.f3321n = AbstractC0836a.m2508z(this.f3321n, this.f3324q, AbstractC2135b.m4753b(this));
        this.f3322o = AbstractC0836a.m2508z(this.f3322o, this.f3325r, this.f3326s);
        if (this.f3323p) {
            C1749e c1749e = this.f3332y;
            if (c1749e != null) {
                C1748d c1748d = c1749e.f7465d;
                Drawable drawable = c1749e.f7470c;
                C2088c c2088c = this.f3333z;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (c2088c.f8294a == null) {
                        c2088c.f8294a = new C1746b(c2088c);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(c2088c.f8294a);
                }
                ArrayList arrayList = c1749e.f7468g;
                if (arrayList != null && c2088c != null) {
                    arrayList.remove(c2088c);
                    if (c1749e.f7468g.size() == 0 && (c0047a = c1749e.f7467f) != null) {
                        c1748d.f7462b.removeListener(c0047a);
                        c1749e.f7467f = null;
                    }
                }
                Drawable drawable2 = c1749e.f7470c;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (c2088c.f8294a == null) {
                        c2088c.f8294a = new C1746b(c2088c);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(c2088c.f8294a);
                } else if (c2088c != null) {
                    if (c1749e.f7468g == null) {
                        c1749e.f7468g = new ArrayList();
                    }
                    if (!c1749e.f7468g.contains(c2088c)) {
                        c1749e.f7468g.add(c2088c);
                        if (c1749e.f7467f == null) {
                            c1749e.f7467f = new C0047a(9, c1749e);
                        }
                        c1748d.f7462b.addListener(c1749e.f7467f);
                    }
                }
            }
            Drawable drawable3 = this.f3321n;
            if ((drawable3 instanceof AnimatedStateListDrawable) && c1749e != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, c1749e, false);
                ((AnimatedStateListDrawable) this.f3321n).addTransition(R.id.indeterminate, R.id.unchecked, c1749e, false);
            }
        }
        Drawable drawable4 = this.f3321n;
        if (drawable4 != null && (colorStateList2 = this.f3324q) != null) {
            AbstractC1428b.m3424h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.f3322o;
        if (drawable5 != null && (colorStateList = this.f3325r) != null) {
            AbstractC1428b.m3424h(drawable5, colorStateList);
        }
        super.setButtonDrawable(AbstractC0836a.m2500n(this.f3321n, this.f3322o, -1, -1));
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f3321n;
    }

    public Drawable getButtonIconDrawable() {
        return this.f3322o;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f3325r;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f3326s;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f3324q;
    }

    public int getCheckedState() {
        return this.f3327t;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f3320m;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f3327t == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3317j && this.f3324q == null && this.f3325r == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3310A);
        }
        if (this.f3319l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3311B);
        }
        this.f3328u = AbstractC0836a.m2459D(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableM4756a;
        if (!this.f3318k || !TextUtils.isEmpty(getText()) || (drawableM4756a = AbstractC2136c.m4756a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM4756a.getIntrinsicWidth()) / 2) * (AbstractC1769e0.m4091l(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM4756a.getBounds();
            AbstractC1428b.m3422f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f3319l) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f3320m));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0940a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0940a c0940a = (C0940a) parcelable;
        super.onRestoreInstanceState(c0940a.getSuperState());
        setCheckedState(c0940a.f5391c);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0940a c0940a = new C0940a(super.onSaveInstanceState());
        c0940a.f5391c = getCheckedState();
        return c0940a;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i7) {
        setButtonDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f3322o = drawable;
        m1922a();
    }

    public void setButtonIconDrawableResource(int i7) {
        setButtonIconDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f3325r == colorStateList) {
            return;
        }
        this.f3325r = colorStateList;
        m1922a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f3326s == mode) {
            return;
        }
        this.f3326s = mode;
        m1922a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f3324q == colorStateList) {
            return;
        }
        this.f3324q = colorStateList;
        m1922a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m1922a();
    }

    public void setCenterIfNoTextEnabled(boolean z6) {
        this.f3318k = z6;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z6) {
        setCheckedState(z6 ? 1 : 0);
    }

    public void setCheckedState(int i7) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f3327t != i7) {
            this.f3327t = i7;
            super.setChecked(i7 == 1);
            refreshDrawableState();
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 30 && this.f3330w == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f3329v) {
                return;
            }
            this.f3329v = true;
            LinkedHashSet linkedHashSet = this.f3315h;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw AbstractC0068h.m147g(it);
                }
            }
            if (this.f3327t != 2 && (onCheckedChangeListener = this.f3331x) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i8 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f3329v = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f3320m = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i7) {
        setErrorAccessibilityLabel(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setErrorShown(boolean z6) {
        if (this.f3319l == z6) {
            return;
        }
        this.f3319l = z6;
        refreshDrawableState();
        Iterator it = this.f3314g.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f3331x = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f3330w = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z6) {
        this.f3317j = z6;
        if (z6) {
            AbstractC2135b.m4754c(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC2135b.m4754c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f3321n = drawable;
        this.f3323p = false;
        m1922a();
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i7);
        this.f3314g = new LinkedHashSet();
        this.f3315h = new LinkedHashSet();
        Context context2 = getContext();
        C1749e c1749e = new C1749e(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = AbstractC1193n.f6127a;
        Drawable drawableM3083a = AbstractC1188i.m3083a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        c1749e.f7470c = drawableM3083a;
        drawableM3083a.setCallback(c1749e.f7469h);
        new C1613c(c1749e.f7470c.getConstantState());
        this.f3332y = c1749e;
        this.f3333z = new C2088c(2, this);
        Context context3 = getContext();
        this.f3321n = AbstractC2136c.m4756a(this);
        this.f3324q = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C0241u c0241uM4093n = AbstractC1769e0.m4093n(context3, attributeSet, AbstractC2085a.f8235E, i7, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArray = (TypedArray) c0241uM4093n.f1450e;
        this.f3322o = c0241uM4093n.m847A(2);
        if (this.f3321n != null && AbstractC1593j.m3769d0(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f3313D && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f3321n = AbstractC0836a.m2463H(context3, R.drawable.mtrl_checkbox_button);
                this.f3323p = true;
                if (this.f3322o == null) {
                    this.f3322o = AbstractC0836a.m2463H(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f3325r = AbstractC1593j.m3793w(context3, c0241uM4093n, 3);
        this.f3326s = AbstractC1769e0.m4094o(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f3317j = typedArray.getBoolean(10, false);
        this.f3318k = typedArray.getBoolean(6, true);
        this.f3319l = typedArray.getBoolean(9, false);
        this.f3320m = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        c0241uM4093n.m863S();
        m1922a();
    }
}
