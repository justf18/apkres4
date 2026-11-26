package p015b5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p000a.AbstractC0000a;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.p */
/* loaded from: classes.dex */
public final class C0535p {

    /* renamed from: m */
    public static final C0531l f2959m = new C0531l(0.5f);

    /* renamed from: a */
    public AbstractC0000a f2960a = new C0532m();

    /* renamed from: b */
    public AbstractC0000a f2961b = new C0532m();

    /* renamed from: c */
    public AbstractC0000a f2962c = new C0532m();

    /* renamed from: d */
    public AbstractC0000a f2963d = new C0532m();

    /* renamed from: e */
    public InterfaceC0521d f2964e = new C0515a(0.0f);

    /* renamed from: f */
    public InterfaceC0521d f2965f = new C0515a(0.0f);

    /* renamed from: g */
    public InterfaceC0521d f2966g = new C0515a(0.0f);

    /* renamed from: h */
    public InterfaceC0521d f2967h = new C0515a(0.0f);

    /* renamed from: i */
    public C0525f f2968i;

    /* renamed from: j */
    public C0525f f2969j;

    /* renamed from: k */
    public C0525f f2970k;

    /* renamed from: l */
    public C0525f f2971l;

    public C0535p() {
        int i7 = 0;
        this.f2968i = new C0525f(i7);
        this.f2969j = new C0525f(i7);
        this.f2970k = new C0525f(i7);
        this.f2971l = new C0525f(i7);
    }

    /* renamed from: a */
    public static C0533n m1770a(Context context, int i7, int i8) {
        return m1771b(context, i7, i8, new C0515a(0));
    }

    /* renamed from: b */
    public static C0533n m1771b(Context context, int i7, int i8, InterfaceC0521d interfaceC0521d) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i7);
        if (i8 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i8);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC2085a.f8253W);
        try {
            int i9 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i10 = typedArrayObtainStyledAttributes.getInt(3, i9);
            int i11 = typedArrayObtainStyledAttributes.getInt(4, i9);
            int i12 = typedArrayObtainStyledAttributes.getInt(2, i9);
            int i13 = typedArrayObtainStyledAttributes.getInt(1, i9);
            InterfaceC0521d interfaceC0521dM1774e = m1774e(typedArrayObtainStyledAttributes, 5, interfaceC0521d);
            InterfaceC0521d interfaceC0521dM1774e2 = m1774e(typedArrayObtainStyledAttributes, 8, interfaceC0521dM1774e);
            InterfaceC0521d interfaceC0521dM1774e3 = m1774e(typedArrayObtainStyledAttributes, 9, interfaceC0521dM1774e);
            InterfaceC0521d interfaceC0521dM1774e4 = m1774e(typedArrayObtainStyledAttributes, 7, interfaceC0521dM1774e);
            InterfaceC0521d interfaceC0521dM1774e5 = m1774e(typedArrayObtainStyledAttributes, 6, interfaceC0521dM1774e);
            C0533n c0533n = new C0533n();
            c0533n.f2947a = AbstractC0000a.m41w(i10);
            c0533n.f2951e = interfaceC0521dM1774e2;
            c0533n.f2948b = AbstractC0000a.m41w(i11);
            c0533n.f2952f = interfaceC0521dM1774e3;
            c0533n.f2949c = AbstractC0000a.m41w(i12);
            c0533n.f2953g = interfaceC0521dM1774e4;
            c0533n.f2950d = AbstractC0000a.m41w(i13);
            c0533n.f2954h = interfaceC0521dM1774e5;
            return c0533n;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public static C0533n m1772c(Context context, AttributeSet attributeSet, int i7, int i8, InterfaceC0521d interfaceC0521d) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8238H, i7, i8);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m1771b(context, resourceId, resourceId2, interfaceC0521d);
    }

    /* renamed from: d */
    public static C0533n m1773d(Context context, AttributeSet attributeSet, int i7, int i8) {
        return m1772c(context, attributeSet, i7, i8, new C0515a(0));
    }

    /* renamed from: e */
    public static InterfaceC0521d m1774e(TypedArray typedArray, int i7, InterfaceC0521d interfaceC0521d) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i7);
        if (typedValuePeekValue != null) {
            int i8 = typedValuePeekValue.type;
            if (i8 == 5) {
                return new C0515a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i8 == 6) {
                return new C0531l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC0521d;
    }

    /* renamed from: f */
    public final boolean m1775f(RectF rectF) {
        boolean z6 = this.f2971l.getClass().equals(C0525f.class) && this.f2969j.getClass().equals(C0525f.class) && this.f2968i.getClass().equals(C0525f.class) && this.f2970k.getClass().equals(C0525f.class);
        float fMo1734a = this.f2964e.mo1734a(rectF);
        return z6 && ((this.f2965f.mo1734a(rectF) > fMo1734a ? 1 : (this.f2965f.mo1734a(rectF) == fMo1734a ? 0 : -1)) == 0 && (this.f2967h.mo1734a(rectF) > fMo1734a ? 1 : (this.f2967h.mo1734a(rectF) == fMo1734a ? 0 : -1)) == 0 && (this.f2966g.mo1734a(rectF) > fMo1734a ? 1 : (this.f2966g.mo1734a(rectF) == fMo1734a ? 0 : -1)) == 0) && ((this.f2961b instanceof C0532m) && (this.f2960a instanceof C0532m) && (this.f2962c instanceof C0532m) && (this.f2963d instanceof C0532m));
    }

    /* renamed from: g */
    public final C0533n m1776g() {
        C0533n c0533n = new C0533n();
        c0533n.f2947a = this.f2960a;
        c0533n.f2948b = this.f2961b;
        c0533n.f2949c = this.f2962c;
        c0533n.f2950d = this.f2963d;
        c0533n.f2951e = this.f2964e;
        c0533n.f2952f = this.f2965f;
        c0533n.f2953g = this.f2966g;
        c0533n.f2954h = this.f2967h;
        c0533n.f2955i = this.f2968i;
        c0533n.f2956j = this.f2969j;
        c0533n.f2957k = this.f2970k;
        c0533n.f2958l = this.f2971l;
        return c0533n;
    }

    /* renamed from: h */
    public final C0535p m1777h(InterfaceC0534o interfaceC0534o) {
        C0533n c0533nM1776g = m1776g();
        c0533nM1776g.f2951e = interfaceC0534o.mo387a(this.f2964e);
        c0533nM1776g.f2952f = interfaceC0534o.mo387a(this.f2965f);
        c0533nM1776g.f2954h = interfaceC0534o.mo387a(this.f2967h);
        c0533nM1776g.f2953g = interfaceC0534o.mo387a(this.f2966g);
        return c0533nM1776g.m1768a();
    }
}
