package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.q0 */
/* loaded from: classes.dex */
public class C0388q0 extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC0354e1 f2137a;

    /* renamed from: b */
    public final Rect f2138b;

    /* renamed from: c */
    public boolean f2139c;

    /* renamed from: d */
    public boolean f2140d;

    public C0388q0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2138b = new Rect();
        this.f2139c = true;
        this.f2140d = false;
    }

    public C0388q0(int i7, int i8) {
        super(i7, i8);
        this.f2138b = new Rect();
        this.f2139c = true;
        this.f2140d = false;
    }

    public C0388q0(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2138b = new Rect();
        this.f2139c = true;
        this.f2140d = false;
    }

    public C0388q0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2138b = new Rect();
        this.f2139c = true;
        this.f2140d = false;
    }

    public C0388q0(C0388q0 c0388q0) {
        super((ViewGroup.LayoutParams) c0388q0);
        this.f2138b = new Rect();
        this.f2139c = true;
        this.f2140d = false;
    }
}
