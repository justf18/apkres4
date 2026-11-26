package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.datepicker.C0586j;
import com.google.android.material.timepicker.C0611f;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p015b5.C0515a;
import p015b5.C0533n;
import p015b5.C0535p;
import p016c.C0546a;
import p037e4.C0750d;
import p037e4.C0751e;
import p070i5.AbstractC1018a;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: m */
    public static final /* synthetic */ int f3272m = 0;

    /* renamed from: c */
    public final ArrayList f3273c;

    /* renamed from: d */
    public final C0001a f3274d;

    /* renamed from: e */
    public final LinkedHashSet f3275e;

    /* renamed from: f */
    public final C0750d f3276f;

    /* renamed from: g */
    public Integer[] f3277g;

    /* renamed from: h */
    public boolean f3278h;

    /* renamed from: i */
    public boolean f3279i;

    /* renamed from: j */
    public boolean f3280j;

    /* renamed from: k */
    public final int f3281k;

    /* renamed from: l */
    public HashSet f3282l;

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (m1890c(i7)) {
                return i7;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m1890c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            if ((getChildAt(i8) instanceof MaterialButton) && m1890c(i8)) {
                i7++;
            }
        }
        return i7;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            materialButton.setId(AbstractC1893i0.m4295a());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f3274d);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    /* renamed from: a */
    public final void m1888a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i7 = firstVisibleChildIndex + 1; i7 < getChildCount(); i7++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i7);
            int iMin = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i7 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                AbstractC1905m.m4330g(layoutParams2, 0);
                AbstractC1905m.m4331h(layoutParams2, -iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                AbstractC1905m.m4331h(layoutParams2, 0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            AbstractC1905m.m4330g(layoutParams3, 0);
            AbstractC1905m.m4331h(layoutParams3, 0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            super.addView(view, i7, layoutParams);
            MaterialButton materialButton = (MaterialButton) view;
            setGeneratedIdIfNeeded(materialButton);
            setupButtonChild(materialButton);
            m1889b(materialButton.getId(), materialButton.f3269q);
            C0535p shapeAppearanceModel = materialButton.getShapeAppearanceModel();
            this.f3273c.add(new C0751e(shapeAppearanceModel.f2964e, shapeAppearanceModel.f2967h, shapeAppearanceModel.f2965f, shapeAppearanceModel.f2966g));
            materialButton.setEnabled(isEnabled());
            AbstractC1945z0.m4474p(materialButton, new C0586j(2, this));
        }
    }

    /* renamed from: b */
    public final void m1889b(int i7, boolean z6) {
        if (i7 == -1) {
            return;
        }
        HashSet hashSet = new HashSet(this.f3282l);
        if (z6 && !hashSet.contains(Integer.valueOf(i7))) {
            if (this.f3279i && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i7));
        } else {
            if (z6 || !hashSet.contains(Integer.valueOf(i7))) {
                return;
            }
            if (!this.f3280j || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i7));
            }
        }
        m1891d(hashSet);
    }

    /* renamed from: c */
    public final boolean m1890c(int i7) {
        return getChildAt(i7).getVisibility() != 8;
    }

    /* renamed from: d */
    public final void m1891d(Set set) {
        HashSet hashSet = this.f3282l;
        this.f3282l = new HashSet(set);
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            int id = ((MaterialButton) getChildAt(i7)).getId();
            boolean zContains = set.contains(Integer.valueOf(id));
            View viewFindViewById = findViewById(id);
            if (viewFindViewById instanceof MaterialButton) {
                this.f3278h = true;
                ((MaterialButton) viewFindViewById).setChecked(zContains);
                this.f3278h = false;
            }
            if (hashSet.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator it = this.f3275e.iterator();
                while (it.hasNext()) {
                    ((C0611f) it.next()).m2073a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f3276f);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            treeMap.put((MaterialButton) getChildAt(i7), Integer.valueOf(i7));
        }
        this.f3277g = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    /* renamed from: e */
    public final void m1892e() {
        C0751e c0751e;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i7 = 0; i7 < childCount; i7++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i7);
            if (materialButton.getVisibility() != 8) {
                C0533n c0533nM1776g = materialButton.getShapeAppearanceModel().m1776g();
                C0751e c0751e2 = (C0751e) this.f3273c.get(i7);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z6 = getOrientation() == 0;
                    C0515a c0515a = C0751e.f4810e;
                    if (i7 == firstVisibleChildIndex) {
                        c0751e = z6 ? AbstractC1769e0.m4091l(this) ? new C0751e(c0515a, c0515a, c0751e2.f4812b, c0751e2.f4813c) : new C0751e(c0751e2.f4811a, c0751e2.f4814d, c0515a, c0515a) : new C0751e(c0751e2.f4811a, c0515a, c0751e2.f4812b, c0515a);
                    } else if (i7 == lastVisibleChildIndex) {
                        c0751e = z6 ? AbstractC1769e0.m4091l(this) ? new C0751e(c0751e2.f4811a, c0751e2.f4814d, c0515a, c0515a) : new C0751e(c0515a, c0515a, c0751e2.f4812b, c0751e2.f4813c) : new C0751e(c0515a, c0751e2.f4814d, c0515a, c0751e2.f4813c);
                    } else {
                        c0751e2 = null;
                    }
                    c0751e2 = c0751e;
                }
                if (c0751e2 == null) {
                    c0533nM1776g.m1769b(0.0f);
                } else {
                    c0533nM1776g.f2951e = c0751e2.f4811a;
                    c0533nM1776g.f2954h = c0751e2.f4814d;
                    c0533nM1776g.f2952f = c0751e2.f4812b;
                    c0533nM1776g.f2953g = c0751e2.f4813c;
                }
                materialButton.setShapeAppearanceModel(c0533nM1776g.m1768a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f3279i || this.f3282l.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f3282l.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            int id = ((MaterialButton) getChildAt(i7)).getId();
            if (this.f3282l.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i7, int i8) {
        Integer[] numArr = this.f3277g;
        return (numArr == null || i8 >= numArr.length) ? i8 : numArr[i8].intValue();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i7 = this.f3281k;
        if (i7 != -1) {
            m1891d(Collections.singleton(Integer.valueOf(i7)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C0546a.m1788a(1, getVisibleButtonCount(), this.f3279i ? 1 : 2).f3012a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        m1892e();
        m1888a();
        super.onMeasure(i7, i8);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f3273c.remove(iIndexOfChild);
        }
        m1892e();
        m1888a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            ((MaterialButton) getChildAt(i7)).setEnabled(z6);
        }
    }

    public void setSelectionRequired(boolean z6) {
        this.f3280j = z6;
    }

    public void setSingleSelection(boolean z6) {
        if (this.f3279i != z6) {
            this.f3279i = z6;
            m1891d(new HashSet());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            ((MaterialButton) getChildAt(i7)).setA11yClassName((this.f3279i ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, i7);
        this.f3273c = new ArrayList();
        this.f3274d = new C0001a(9, this);
        this.f3275e = new LinkedHashSet();
        this.f3276f = new C0750d(this);
        this.f3278h = false;
        this.f3282l = new HashSet();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(getContext(), attributeSet, AbstractC2085a.f8231A, i7, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayM4092m.getBoolean(3, false));
        this.f3281k = typedArrayM4092m.getResourceId(1, -1);
        this.f3280j = typedArrayM4092m.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM4092m.getBoolean(0, true));
        typedArrayM4092m.recycle();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, 1);
    }

    public void setSingleSelection(int i7) {
        setSingleSelection(getResources().getBoolean(i7));
    }
}
