package p015b5;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import p108n4.C1505a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.i */
/* loaded from: classes.dex */
public class C0528i extends Drawable.ConstantState {

    /* renamed from: a */
    public C0535p f2902a;

    /* renamed from: b */
    public C1505a f2903b;

    /* renamed from: c */
    public ColorStateList f2904c;

    /* renamed from: d */
    public ColorStateList f2905d;

    /* renamed from: e */
    public ColorStateList f2906e;

    /* renamed from: f */
    public PorterDuff.Mode f2907f;

    /* renamed from: g */
    public Rect f2908g;

    /* renamed from: h */
    public final float f2909h;

    /* renamed from: i */
    public float f2910i;

    /* renamed from: j */
    public float f2911j;

    /* renamed from: k */
    public int f2912k;

    /* renamed from: l */
    public float f2913l;

    /* renamed from: m */
    public float f2914m;

    /* renamed from: n */
    public int f2915n;

    /* renamed from: o */
    public int f2916o;

    /* renamed from: p */
    public int f2917p;

    /* renamed from: q */
    public final int f2918q;

    /* renamed from: r */
    public Paint.Style f2919r;

    public C0528i(C0535p c0535p) {
        this.f2904c = null;
        this.f2905d = null;
        this.f2906e = null;
        this.f2907f = PorterDuff.Mode.SRC_IN;
        this.f2908g = null;
        this.f2909h = 1.0f;
        this.f2910i = 1.0f;
        this.f2912k = 255;
        this.f2913l = 0.0f;
        this.f2914m = 0.0f;
        this.f2915n = 0;
        this.f2916o = 0;
        this.f2917p = 0;
        this.f2918q = 0;
        this.f2919r = Paint.Style.FILL_AND_STROKE;
        this.f2902a = c0535p;
        this.f2903b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C0529j c0529j = new C0529j(this);
        c0529j.f2925g = true;
        return c0529j;
    }

    public C0528i(C0528i c0528i) {
        this.f2904c = null;
        this.f2905d = null;
        this.f2906e = null;
        this.f2907f = PorterDuff.Mode.SRC_IN;
        this.f2908g = null;
        this.f2909h = 1.0f;
        this.f2910i = 1.0f;
        this.f2912k = 255;
        this.f2913l = 0.0f;
        this.f2914m = 0.0f;
        this.f2915n = 0;
        this.f2916o = 0;
        this.f2917p = 0;
        this.f2918q = 0;
        this.f2919r = Paint.Style.FILL_AND_STROKE;
        this.f2902a = c0528i.f2902a;
        this.f2903b = c0528i.f2903b;
        this.f2911j = c0528i.f2911j;
        this.f2904c = c0528i.f2904c;
        this.f2905d = c0528i.f2905d;
        this.f2907f = c0528i.f2907f;
        this.f2906e = c0528i.f2906e;
        this.f2912k = c0528i.f2912k;
        this.f2909h = c0528i.f2909h;
        this.f2917p = c0528i.f2917p;
        this.f2915n = c0528i.f2915n;
        this.f2910i = c0528i.f2910i;
        this.f2913l = c0528i.f2913l;
        this.f2914m = c0528i.f2914m;
        this.f2916o = c0528i.f2916o;
        this.f2918q = c0528i.f2918q;
        this.f2919r = c0528i.f2919r;
        if (c0528i.f2908g != null) {
            this.f2908g = new Rect(c0528i.f2908g);
        }
    }
}
