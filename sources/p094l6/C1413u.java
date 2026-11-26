package p094l6;

import p071i6.C1034f;
import p102m6.AbstractC1459b;
import p102m6.AbstractC1461d;
import p102m6.C1480w;
import p124p5.InterfaceC1634d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.u */
/* loaded from: classes.dex */
public final class C1413u extends AbstractC1461d {

    /* renamed from: a */
    public long f6682a;

    /* renamed from: b */
    public C1034f f6683b;

    @Override // p102m6.AbstractC1461d
    /* renamed from: a */
    public final boolean mo3397a(AbstractC1459b abstractC1459b) {
        C1480w c1480w = (C1480w) abstractC1459b;
        if (this.f6682a >= 0) {
            return false;
        }
        long j7 = c1480w.f6769h;
        if (j7 < c1480w.f6770i) {
            c1480w.f6770i = j7;
        }
        this.f6682a = j7;
        return true;
    }

    @Override // p102m6.AbstractC1461d
    /* renamed from: b */
    public final InterfaceC1634d[] mo3398b(AbstractC1459b abstractC1459b) {
        long j7 = this.f6682a;
        this.f6682a = -1L;
        this.f6683b = null;
        return ((C1480w) abstractC1459b).m3578w(j7);
    }
}
