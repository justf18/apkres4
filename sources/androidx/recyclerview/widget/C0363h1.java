package androidx.recyclerview.widget;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.h1 */
/* loaded from: classes.dex */
public final class C0363h1 extends AbstractC0392s0 {

    /* renamed from: a */
    public boolean f2007a = false;

    /* renamed from: b */
    public final /* synthetic */ C0344b0 f2008b;

    public C0363h1(C0344b0 c0344b0) {
        this.f2008b = c0344b0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: a */
    public final void mo1298a(RecyclerView recyclerView, int i7) {
        if (i7 == 0 && this.f2007a) {
            this.f2007a = false;
            this.f2008b.m1258h();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: b */
    public final void mo1299b(RecyclerView recyclerView, int i7, int i8) {
        if (i7 == 0 && i8 == 0) {
            return;
        }
        this.f2007a = true;
    }
}
