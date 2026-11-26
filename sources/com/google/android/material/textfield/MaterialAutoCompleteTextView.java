package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.sekolah.cbt.R;
import java.util.Locale;
import okhttp3.HttpUrl;
import p015b5.C0529j;
import p062h5.C0959s;
import p062h5.C0960t;
import p070i5.AbstractC1018a;
import p087l.C1340z1;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: g */
    public final C1340z1 f3849g;

    /* renamed from: h */
    public final AccessibilityManager f3850h;

    /* renamed from: i */
    public final Rect f3851i;

    /* renamed from: j */
    public final int f3852j;

    /* renamed from: k */
    public final float f3853k;

    /* renamed from: l */
    public ColorStateList f3854l;

    /* renamed from: m */
    public int f3855m;

    /* renamed from: n */
    public ColorStateList f3856n;

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static void m2037a(MaterialAutoCompleteTextView materialAutoCompleteTextView, Object obj) {
        materialAutoCompleteTextView.setText(materialAutoCompleteTextView.convertSelectionToString(obj), false);
    }

    /* renamed from: b */
    public final TextInputLayout m2038b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        AccessibilityManager accessibilityManager = this.f3850h;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.dismissDropDown();
        } else {
            this.f3849g.dismiss();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f3854l;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM2038b = m2038b();
        return (textInputLayoutM2038b == null || !textInputLayoutM2038b.f3869G) ? super.getHint() : textInputLayoutM2038b.getHint();
    }

    public float getPopupElevation() {
        return this.f3853k;
    }

    public int getSimpleItemSelectedColor() {
        return this.f3855m;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f3856n;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM2038b = m2038b();
        if (textInputLayoutM2038b != null && textInputLayoutM2038b.f3869G && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : HttpUrl.FRAGMENT_ENCODE_SET).equals("meizu")) {
                setHint(HttpUrl.FRAGMENT_ENCODE_SET);
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3849g.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutM2038b = m2038b();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutM2038b != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C1340z1 c1340z1 = this.f3849g;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !c1340z1.f6494B.isShowing() ? -1 : c1340z1.f6497e.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutM2038b);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = c1340z1.f6494B.getBackground();
                if (background != null) {
                    Rect rect = this.f3851i;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutM2038b.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i7)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z6) {
        AccessibilityManager accessibilityManager = this.f3850h;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.onWindowFocusChanged(z6);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t6) {
        super.setAdapter(t6);
        this.f3849g.mo3172p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C1340z1 c1340z1 = this.f3849g;
        if (c1340z1 != null) {
            c1340z1.m3280i(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i7) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i7));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f3854l = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C0529j) {
            ((C0529j) dropDownBackground).m1758m(this.f3854l);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f3849g.f6511s = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i7) {
        super.setRawInputType(i7);
        TextInputLayout textInputLayoutM2038b = m2038b();
        if (textInputLayoutM2038b != null) {
            textInputLayoutM2038b.m2057s();
        }
    }

    public void setSimpleItemSelectedColor(int i7) {
        this.f3855m = i7;
        if (getAdapter() instanceof C0960t) {
            ((C0960t) getAdapter()).m2689a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f3856n = colorStateList;
        if (getAdapter() instanceof C0960t) {
            ((C0960t) getAdapter()).m2689a();
        }
    }

    public void setSimpleItems(int i7) {
        setSimpleItems(getResources().getStringArray(i7));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        AccessibilityManager accessibilityManager = this.f3850h;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f3849g.mo2993e();
        }
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new C0960t(this, getContext(), this.f3852j, strArr));
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, 0), attributeSet, i7);
        this.f3851i = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8290y, i7, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayM4092m.hasValue(0) && typedArrayM4092m.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f3852j = typedArrayM4092m.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f3853k = typedArrayM4092m.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayM4092m.hasValue(2)) {
            this.f3854l = ColorStateList.valueOf(typedArrayM4092m.getColor(2, 0));
        }
        this.f3855m = typedArrayM4092m.getColor(4, 0);
        this.f3856n = AbstractC1593j.m3792v(context2, typedArrayM4092m, 5);
        this.f3850h = (AccessibilityManager) context2.getSystemService("accessibility");
        C1340z1 c1340z1 = new C1340z1(context2);
        this.f3849g = c1340z1;
        c1340z1.f6493A = true;
        c1340z1.f6494B.setFocusable(true);
        c1340z1.f6509q = this;
        c1340z1.f6494B.setInputMethodMode(2);
        c1340z1.mo3172p(getAdapter());
        c1340z1.f6510r = new C0959s(0, this);
        if (typedArrayM4092m.hasValue(6)) {
            setSimpleItems(typedArrayM4092m.getResourceId(6, 0));
        }
        typedArrayM4092m.recycle();
    }
}
