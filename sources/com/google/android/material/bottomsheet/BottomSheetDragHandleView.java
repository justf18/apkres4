package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.datepicker.C0586j;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okhttp3.internal.http2.Http2;
import p029d4.C0727d;
import p029d4.C0728e;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p070i5.AbstractC1018a;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p158u2.C1988h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: o */
    public static final /* synthetic */ int f3246o = 0;

    /* renamed from: f */
    public final AccessibilityManager f3247f;

    /* renamed from: g */
    public BottomSheetBehavior f3248g;

    /* renamed from: h */
    public boolean f3249h;

    /* renamed from: i */
    public boolean f3250i;

    /* renamed from: j */
    public boolean f3251j;

    /* renamed from: k */
    public final String f3252k;

    /* renamed from: l */
    public final String f3253l;

    /* renamed from: m */
    public final String f3254m;

    /* renamed from: n */
    public final C0728e f3255n;

    public BottomSheetDragHandleView(Context context) {
        this(context, null);
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) throws Resources.NotFoundException {
        BottomSheetBehavior bottomSheetBehavior2 = this.f3248g;
        C0728e c0728e = this.f3255n;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.f3213Z.remove(c0728e);
            this.f3248g.m1859G(null);
        }
        this.f3248g = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m1859G(this);
            m1882d(this.f3248g.f3201N);
            ArrayList arrayList = this.f3248g.f3213Z;
            if (!arrayList.contains(c0728e)) {
                arrayList.add(c0728e);
            }
        }
        m1883e();
    }

    /* renamed from: b */
    public final boolean m1881b() {
        if (!this.f3250i) {
            return false;
        }
        AccessibilityManager accessibilityManager = this.f3247f;
        if (accessibilityManager != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(Http2.INITIAL_MAX_FRAME_SIZE);
            accessibilityEventObtain.getText().add(this.f3254m);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        BottomSheetBehavior bottomSheetBehavior = this.f3248g;
        boolean z6 = bottomSheetBehavior.f3218d;
        int i7 = bottomSheetBehavior.f3201N;
        int i8 = 6;
        int i9 = 3;
        if (i7 == 4) {
            if (z6) {
                i8 = i9;
            }
        } else if (i7 != 3) {
            if (!this.f3251j) {
                i9 = 4;
            }
            i8 = i9;
        } else if (z6) {
            i8 = 4;
        }
        bottomSheetBehavior.m1861I(i8);
        return true;
    }

    /* renamed from: d */
    public final void m1882d(int i7) {
        if (i7 == 4) {
            this.f3251j = true;
        } else if (i7 == 3) {
            this.f3251j = false;
        }
        AbstractC1945z0.m4472n(this, C1988h.f7978g, this.f3251j ? this.f3252k : this.f3253l, new C0727d(0, this));
    }

    /* renamed from: e */
    public final void m1883e() {
        this.f3250i = this.f3249h && this.f3248g != null;
        int i7 = this.f3248g == null ? 2 : 1;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, i7);
        setClickable(this.f3250i);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z6) {
        this.f3249h = z6;
        m1883e();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        BottomSheetBehavior<?> bottomSheetBehavior;
        super.onAttachedToWindow();
        View view = this;
        while (true) {
            Object parent = view.getParent();
            bottomSheetBehavior = null;
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                break;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof C0821e) {
                AbstractC0818b abstractC0818b = ((C0821e) layoutParams).f5136a;
                if (abstractC0818b instanceof BottomSheetBehavior) {
                    bottomSheetBehavior = (BottomSheetBehavior) abstractC0818b;
                    break;
                }
            }
        }
        setBottomSheetBehavior(bottomSheetBehavior);
        AccessibilityManager accessibilityManager = this.f3247f;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(accessibilityManager.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() throws Resources.NotFoundException {
        AccessibilityManager accessibilityManager = this.f3247f;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Material3_BottomSheet_DragHandle), attributeSet, i7);
        this.f3252k = getResources().getString(R.string.bottomsheet_action_expand);
        this.f3253l = getResources().getString(R.string.bottomsheet_action_collapse);
        this.f3254m = getResources().getString(R.string.bottomsheet_drag_handle_clicked);
        this.f3255n = new C0728e(this);
        this.f3247f = (AccessibilityManager) getContext().getSystemService("accessibility");
        m1883e();
        AbstractC1945z0.m4474p(this, new C0586j(1, this));
    }
}
