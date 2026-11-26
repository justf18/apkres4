package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.FlowLayout;
import com.sekolah.cbt.R;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p016c.C0546a;
import p069i4.C1013f;
import p069i4.C1014g;
import p069i4.InterfaceC1015h;
import p069i4.InterfaceC1016i;
import p069i4.ViewGroupOnHierarchyChangeListenerC1017j;
import p070i5.AbstractC1018a;
import p138r4.AbstractC1769e0;
import p138r4.C1760a;
import p138r4.InterfaceC1774h;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: g */
    public int f3356g;

    /* renamed from: h */
    public int f3357h;

    /* renamed from: i */
    public InterfaceC1016i f3358i;

    /* renamed from: j */
    public final C1760a f3359j;

    /* renamed from: k */
    public final int f3360k;

    /* renamed from: l */
    public final ViewGroupOnHierarchyChangeListenerC1017j f3361l;

    public ChipGroup(Context context) {
        this(context, null);
    }

    private int getVisibleChipCount() {
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            if ((getChildAt(i8) instanceof Chip) && getChildAt(i8).getVisibility() == 0) {
                i7++;
            }
        }
        return i7;
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: a */
    public final boolean mo1931a() {
        return this.f3534e;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C1014g);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1014g(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1014g(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.f3359j.m4053c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f3359j.m4052b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f3356g;
    }

    public int getChipSpacingVertical() {
        return this.f3357h;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i7 = this.f3360k;
        if (i7 != -1) {
            C1760a c1760a = this.f3359j;
            InterfaceC1774h interfaceC1774h = (InterfaceC1774h) c1760a.f7534a.get(Integer.valueOf(i7));
            if (interfaceC1774h != null && c1760a.m4051a(interfaceC1774h)) {
                c1760a.m4054d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C0546a.m1788a(getRowCount(), this.f3534e ? getVisibleChipCount() : -1, this.f3359j.f7537d ? 1 : 2).f3012a);
    }

    public void setChipSpacing(int i7) {
        setChipSpacingHorizontal(i7);
        setChipSpacingVertical(i7);
    }

    public void setChipSpacingHorizontal(int i7) {
        if (this.f3356g != i7) {
            this.f3356g = i7;
            setItemSpacing(i7);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i7) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i7));
    }

    public void setChipSpacingResource(int i7) {
        setChipSpacing(getResources().getDimensionPixelOffset(i7));
    }

    public void setChipSpacingVertical(int i7) {
        if (this.f3357h != i7) {
            this.f3357h = i7;
            setLineSpacing(i7);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i7) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i7));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i7) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(InterfaceC1015h interfaceC1015h) {
        if (interfaceC1015h == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new C1013f(this));
        }
    }

    public void setOnCheckedStateChangeListener(InterfaceC1016i interfaceC1016i) {
        this.f3358i = interfaceC1016i;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3361l.f5687c = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z6) {
        this.f3359j.f7538e = z6;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i7) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i7) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z6) {
        super.setSingleLine(z6);
    }

    public void setSingleSelection(boolean z6) {
        C1760a c1760a = this.f3359j;
        if (c1760a.f7537d != z6) {
            c1760a.f7537d = z6;
            boolean zIsEmpty = c1760a.f7535b.isEmpty();
            Iterator it = c1760a.f7534a.values().iterator();
            while (it.hasNext()) {
                c1760a.m4055e((InterfaceC1774h) it.next(), false);
            }
            if (zIsEmpty) {
                return;
            }
            c1760a.m4054d();
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    public void setSingleLine(int i7) {
        setSingleLine(getResources().getBoolean(i7));
    }

    public ChipGroup(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_ChipGroup), attributeSet, i7);
        C1760a c1760a = new C1760a();
        this.f3359j = c1760a;
        ViewGroupOnHierarchyChangeListenerC1017j viewGroupOnHierarchyChangeListenerC1017j = new ViewGroupOnHierarchyChangeListenerC1017j(this);
        this.f3361l = viewGroupOnHierarchyChangeListenerC1017j;
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(getContext(), attributeSet, AbstractC2085a.f8276k, i7, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = typedArrayM4092m.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayM4092m.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayM4092m.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayM4092m.getBoolean(5, false));
        setSingleSelection(typedArrayM4092m.getBoolean(6, false));
        setSelectionRequired(typedArrayM4092m.getBoolean(4, false));
        this.f3360k = typedArrayM4092m.getResourceId(0, -1);
        typedArrayM4092m.recycle();
        c1760a.f7536c = new C1013f(this);
        super.setOnHierarchyChangeListener(viewGroupOnHierarchyChangeListenerC1017j);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, 1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1014g(layoutParams);
    }

    public void setSingleSelection(int i7) {
        setSingleSelection(getResources().getBoolean(i7));
    }
}
