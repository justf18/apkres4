package p179x4;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x4.c */
/* loaded from: classes.dex */
public final class C2165c extends AbstractC2167e {

    /* renamed from: a */
    public final /* synthetic */ Context f8750a;

    /* renamed from: b */
    public final /* synthetic */ TextPaint f8751b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC2167e f8752c;

    /* renamed from: d */
    public final /* synthetic */ C2166d f8753d;

    public C2165c(C2166d c2166d, Context context, TextPaint textPaint, AbstractC2167e abstractC2167e) {
        this.f8753d = c2166d;
        this.f8750a = context;
        this.f8751b = textPaint;
        this.f8752c = abstractC2167e;
    }

    @Override // p179x4.AbstractC2167e
    /* renamed from: g */
    public final void mo2805g(int i7) {
        this.f8752c.mo2805g(i7);
    }

    @Override // p179x4.AbstractC2167e
    /* renamed from: h */
    public final void mo2806h(Typeface typeface, boolean z6) {
        this.f8753d.m4823g(this.f8750a, this.f8751b, typeface);
        this.f8752c.mo2806h(typeface, z6);
    }
}
