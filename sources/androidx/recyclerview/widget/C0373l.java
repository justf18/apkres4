package androidx.recyclerview.widget;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: classes.dex */
public final class C0373l extends AbstractC0392s0 {

    /* renamed from: a */
    public final /* synthetic */ C0382o f2043a;

    public C0373l(C0382o c0382o) {
        this.f2043a = c0382o;
    }

    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: b */
    public final void mo1299b(RecyclerView recyclerView, int i7, int i8) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0382o c0382o = this.f2043a;
        int i9 = c0382o.f2082a;
        int iComputeVerticalScrollRange = c0382o.f2100s.computeVerticalScrollRange();
        int i10 = c0382o.f2099r;
        c0382o.f2101t = iComputeVerticalScrollRange - i10 > 0 && i10 >= i9;
        int iComputeHorizontalScrollRange = c0382o.f2100s.computeHorizontalScrollRange();
        int i11 = c0382o.f2098q;
        boolean z6 = iComputeHorizontalScrollRange - i11 > 0 && i11 >= i9;
        c0382o.f2102u = z6;
        boolean z7 = c0382o.f2101t;
        if (!z7 && !z6) {
            if (c0382o.f2103v != 0) {
                c0382o.m1334f(0);
                return;
            }
            return;
        }
        if (z7) {
            float f7 = i10;
            c0382o.f2093l = (int) ((((f7 / 2.0f) + iComputeVerticalScrollOffset) * f7) / iComputeVerticalScrollRange);
            c0382o.f2092k = Math.min(i10, (i10 * i10) / iComputeVerticalScrollRange);
        }
        if (c0382o.f2102u) {
            float f8 = iComputeHorizontalScrollOffset;
            float f9 = i11;
            c0382o.f2096o = (int) ((((f9 / 2.0f) + f8) * f9) / iComputeHorizontalScrollRange);
            c0382o.f2095n = Math.min(i11, (i11 * i11) / iComputeHorizontalScrollRange);
        }
        int i12 = c0382o.f2103v;
        if (i12 == 0 || i12 == 1) {
            c0382o.m1334f(1);
        }
    }
}
