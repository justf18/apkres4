package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import p016c.C0546a;
import p027d2.C0706j;
import p027d2.C0710n;
import p075j2.AbstractC1121d;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
class ClockFaceView extends AbstractC0610e implements InterfaceC0609d {

    /* renamed from: A */
    public final Rect f3938A;

    /* renamed from: B */
    public final SparseArray f3939B;

    /* renamed from: C */
    public final C0608c f3940C;

    /* renamed from: D */
    public final int[] f3941D;

    /* renamed from: E */
    public final float[] f3942E;

    /* renamed from: F */
    public final int f3943F;

    /* renamed from: G */
    public final int f3944G;

    /* renamed from: H */
    public final int f3945H;

    /* renamed from: I */
    public final int f3946I;

    /* renamed from: J */
    public final String[] f3947J;

    /* renamed from: K */
    public float f3948K;

    /* renamed from: L */
    public final ColorStateList f3949L;

    /* renamed from: x */
    public final ClockHandView f3950x;

    /* renamed from: y */
    public final Rect f3951y;

    /* renamed from: z */
    public final RectF f3952z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3951y = new Rect();
        this.f3952z = new RectF();
        this.f3938A = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f3939B = sparseArray;
        this.f3942E = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8278m, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 1);
        this.f3949L = colorStateListM3792v;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f3950x = clockHandView;
        this.f3943F = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListM3792v.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListM3792v.getDefaultColor());
        this.f3941D = new int[]{colorForState, colorForState, colorStateListM3792v.getDefaultColor()};
        clockHandView.f3955e.add(this);
        int defaultColor = AbstractC1121d.m2981c(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListM3792v2 = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListM3792v2 != null ? colorStateListM3792v2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC0607b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f3940C = new C0608c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f3947J = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < Math.max(this.f3947J.length, size); i7++) {
            TextView textView = (TextView) sparseArray.get(i7);
            if (i7 >= this.f3947J.length) {
                removeView(textView);
                sparseArray.remove(i7);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i7, textView);
                    addView(textView);
                }
                textView.setText(this.f3947J[i7]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i7));
                int i8 = (i7 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i8));
                z6 = i8 > 1 ? true : z6;
                AbstractC1945z0.m4474p(textView, this.f3940C);
                textView.setTextColor(this.f3949L);
            }
        }
        ClockHandView clockHandView2 = this.f3950x;
        if (clockHandView2.f3954d && !z6) {
            clockHandView2.f3965o = 1;
        }
        clockHandView2.f3954d = z6;
        clockHandView2.invalidate();
        this.f3944G = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f3945H = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f3946I = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C0546a.m1788a(1, this.f3947J.length, 1).f3012a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        m2070q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f3946I / Math.max(Math.max(this.f3944G / displayMetrics.heightPixels, this.f3945H / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.AbstractC0610e
    /* renamed from: p */
    public final void mo2069p() {
        C0710n c0710n = new C0710n();
        c0710n.m2278e(this);
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i8 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i8 == null) {
                    i8 = 1;
                }
                if (!map.containsKey(i8)) {
                    map.put(i8, new ArrayList());
                }
                ((List) map.get(i8)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f3972v * 0.66f) : this.f3972v;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                C0706j c0706j = c0710n.m2279h(((View) it.next()).getId()).f4448e;
                c0706j.f4453A = R.id.circle_center;
                c0706j.f4454B = iRound;
                c0706j.f4455C = size;
                size += 360.0f / list.size();
            }
        }
        c0710n.m2276b(this);
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f3939B;
            if (i9 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i9)).setVisibility(0);
            i9++;
        }
    }

    /* renamed from: q */
    public final void m2070q() {
        SparseArray sparseArray;
        Rect rect;
        RectF rectF;
        RectF rectF2 = this.f3950x.f3959i;
        float f7 = Float.MAX_VALUE;
        TextView textView = null;
        int i7 = 0;
        while (true) {
            sparseArray = this.f3939B;
            int size = sparseArray.size();
            rect = this.f3951y;
            rectF = this.f3952z;
            if (i7 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i7);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f7) {
                    textView = textView2;
                    f7 = fHeight;
                }
            }
            i7++;
        }
        for (int i8 = 0; i8 < sparseArray.size(); i8++) {
            TextView textView3 = (TextView) sparseArray.get(i8);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f3938A);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f3941D, this.f3942E, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }
}
