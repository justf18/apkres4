package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import p040f.C0789q;
import p040f.LayoutInflaterFactory2C0798z;
import p080k.MenuC1157m;
import p087l.C1245f;
import p087l.C1270k;
import p087l.C1274k3;
import p087l.InterfaceC1232c1;
import p087l.InterfaceC1237d1;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p151t2.C1886g1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: c */
    public TypedValue f369c;

    /* renamed from: d */
    public TypedValue f370d;

    /* renamed from: e */
    public TypedValue f371e;

    /* renamed from: f */
    public TypedValue f372f;

    /* renamed from: g */
    public TypedValue f373g;

    /* renamed from: h */
    public TypedValue f374h;

    /* renamed from: i */
    public final Rect f375i;

    /* renamed from: j */
    public InterfaceC1232c1 f376j;

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f373g == null) {
            this.f373g = new TypedValue();
        }
        return this.f373g;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f374h == null) {
            this.f374h = new TypedValue();
        }
        return this.f374h;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f371e == null) {
            this.f371e = new TypedValue();
        }
        return this.f371e;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f372f == null) {
            this.f372f = new TypedValue();
        }
        return this.f372f;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f369c == null) {
            this.f369c = new TypedValue();
        }
        return this.f369c;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f370d == null) {
            this.f370d = new TypedValue();
        }
        return this.f370d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1232c1 interfaceC1232c1 = this.f376j;
        if (interfaceC1232c1 != null) {
            interfaceC1232c1.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1270k c1270k;
        super.onDetachedFromWindow();
        InterfaceC1232c1 interfaceC1232c1 = this.f376j;
        if (interfaceC1232c1 != null) {
            LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = ((C0789q) interfaceC1232c1).f4967d;
            InterfaceC1237d1 interfaceC1237d1 = layoutInflaterFactory2C0798z.f5044t;
            if (interfaceC1237d1 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1237d1;
                actionBarOverlayLayout.m209k();
                ActionMenuView actionMenuView = ((C1274k3) actionBarOverlayLayout.f266g).f6324a.f516c;
                if (actionMenuView != null && (c1270k = actionMenuView.f293v) != null) {
                    c1270k.m3188e();
                    C1245f c1245f = c1270k.f6318w;
                    if (c1245f != null && c1245f.m3055b()) {
                        c1245f.f6073i.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C0798z.f5049y != null) {
                layoutInflaterFactory2C0798z.f5038n.getDecorView().removeCallbacks(layoutInflaterFactory2C0798z.f5050z);
                if (layoutInflaterFactory2C0798z.f5049y.isShowing()) {
                    try {
                        layoutInflaterFactory2C0798z.f5049y.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C0798z.f5049y = null;
            }
            C1886g1 c1886g1 = layoutInflaterFactory2C0798z.f5001A;
            if (c1886g1 != null) {
                c1886g1.m4266b();
            }
            MenuC1157m menuC1157m = layoutInflaterFactory2C0798z.m2420z(0).f4988h;
            if (menuC1157m != null) {
                menuC1157m.m3028c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC1232c1 interfaceC1232c1) {
        this.f376j = interfaceC1232c1;
    }

    public void setDecorPadding(int i7, int i8, int i9, int i10) {
        this.f375i.set(i7, i8, i9, i10);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1900k0.m4316c(this)) {
            requestLayout();
        }
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f375i = new Rect();
    }
}
