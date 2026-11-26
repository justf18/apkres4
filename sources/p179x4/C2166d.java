package p179x4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import p083k2.AbstractC1193n;
import p121p1.AbstractC1593j;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x4.d */
/* loaded from: classes.dex */
public final class C2166d {

    /* renamed from: a */
    public final ColorStateList f8754a;

    /* renamed from: b */
    public final String f8755b;

    /* renamed from: c */
    public final int f8756c;

    /* renamed from: d */
    public final int f8757d;

    /* renamed from: e */
    public final float f8758e;

    /* renamed from: f */
    public final float f8759f;

    /* renamed from: g */
    public final float f8760g;

    /* renamed from: h */
    public final boolean f8761h;

    /* renamed from: i */
    public final float f8762i;

    /* renamed from: j */
    public ColorStateList f8763j;

    /* renamed from: k */
    public float f8764k;

    /* renamed from: l */
    public final int f8765l;

    /* renamed from: m */
    public boolean f8766m = false;

    /* renamed from: n */
    public Typeface f8767n;

    public C2166d(Context context, int i7) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, AbstractC2085a.f8266e0);
        this.f8764k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f8763j = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 3);
        AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 4);
        AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 5);
        this.f8756c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f8757d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i8 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f8765l = typedArrayObtainStyledAttributes.getResourceId(i8, 0);
        this.f8755b = typedArrayObtainStyledAttributes.getString(i8);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f8754a = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 6);
        this.f8758e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f8759f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f8760g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i7, AbstractC2085a.f8240J);
        this.f8761h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f8762i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* renamed from: a */
    public final void m4817a() {
        String str;
        Typeface typeface = this.f8767n;
        int i7 = this.f8756c;
        if (typeface == null && (str = this.f8755b) != null) {
            this.f8767n = Typeface.create(str, i7);
        }
        if (this.f8767n == null) {
            int i8 = this.f8757d;
            if (i8 == 1) {
                this.f8767n = Typeface.SANS_SERIF;
            } else if (i8 == 2) {
                this.f8767n = Typeface.SERIF;
            } else if (i8 != 3) {
                this.f8767n = Typeface.DEFAULT;
            } else {
                this.f8767n = Typeface.MONOSPACE;
            }
            this.f8767n = Typeface.create(this.f8767n, i7);
        }
    }

    /* renamed from: b */
    public final Typeface m4818b(Context context) {
        if (this.f8766m) {
            return this.f8767n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM3088a = AbstractC1193n.m3088a(context, this.f8765l);
                this.f8767n = typefaceM3088a;
                if (typefaceM3088a != null) {
                    this.f8767n = Typeface.create(typefaceM3088a, this.f8756c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        m4817a();
        this.f8766m = true;
        return this.f8767n;
    }

    /* renamed from: c */
    public final void m4819c(Context context, AbstractC2167e abstractC2167e) {
        if (m4820d(context)) {
            m4818b(context);
        } else {
            m4817a();
        }
        int i7 = this.f8765l;
        if (i7 == 0) {
            this.f8766m = true;
        }
        if (this.f8766m) {
            abstractC2167e.mo2806h(this.f8767n, true);
            return;
        }
        try {
            C2164b c2164b = new C2164b(this, abstractC2167e);
            ThreadLocal threadLocal = AbstractC1193n.f6127a;
            if (context.isRestricted()) {
                c2164b.m3077a(-4);
            } else {
                AbstractC1193n.m3089b(context, i7, new TypedValue(), 0, c2164b, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f8766m = true;
            abstractC2167e.mo2805g(1);
        } catch (Exception unused2) {
            this.f8766m = true;
            abstractC2167e.mo2805g(-3);
        }
    }

    /* renamed from: d */
    public final boolean m4820d(Context context) {
        Typeface typefaceM3089b = null;
        int i7 = this.f8765l;
        if (i7 != 0) {
            ThreadLocal threadLocal = AbstractC1193n.f6127a;
            if (!context.isRestricted()) {
                typefaceM3089b = AbstractC1193n.m3089b(context, i7, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceM3089b != null;
    }

    /* renamed from: e */
    public final void m4821e(Context context, TextPaint textPaint, AbstractC2167e abstractC2167e) {
        m4822f(context, textPaint, abstractC2167e);
        ColorStateList colorStateList = this.f8763j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f8754a;
        textPaint.setShadowLayer(this.f8760g, this.f8758e, this.f8759f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: f */
    public final void m4822f(Context context, TextPaint textPaint, AbstractC2167e abstractC2167e) {
        if (m4820d(context)) {
            m4823g(context, textPaint, m4818b(context));
            return;
        }
        m4817a();
        m4823g(context, textPaint, this.f8767n);
        m4819c(context, new C2165c(this, context, textPaint, abstractC2167e));
    }

    /* renamed from: g */
    public final void m4823g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM4829f = AbstractC2167e.m4829f(context.getResources().getConfiguration(), typeface);
        if (typefaceM4829f != null) {
            typeface = typefaceM4829f;
        }
        textPaint.setTypeface(typeface);
        int i7 = (~typeface.getStyle()) & this.f8756c;
        textPaint.setFakeBoldText((i7 & 1) != 0);
        textPaint.setTextSkewX((i7 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f8764k);
        if (this.f8761h) {
            textPaint.setLetterSpacing(this.f8762i);
        }
    }
}
