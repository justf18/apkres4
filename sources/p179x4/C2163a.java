package p179x4;

import android.graphics.Typeface;
import p138r4.C1764c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x4.a */
/* loaded from: classes.dex */
public final class C2163a extends AbstractC2167e {

    /* renamed from: a */
    public final Typeface f8745a;

    /* renamed from: b */
    public final C1764c f8746b;

    /* renamed from: c */
    public boolean f8747c;

    public C2163a(C1764c c1764c, Typeface typeface) {
        this.f8745a = typeface;
        this.f8746b = c1764c;
    }

    @Override // p179x4.AbstractC2167e
    /* renamed from: g */
    public final void mo2805g(int i7) {
        if (this.f8747c) {
            return;
        }
        this.f8746b.m4059a(this.f8745a);
    }

    @Override // p179x4.AbstractC2167e
    /* renamed from: h */
    public final void mo2806h(Typeface typeface, boolean z6) {
        if (this.f8747c) {
            return;
        }
        this.f8746b.m4059a(typeface);
    }
}
