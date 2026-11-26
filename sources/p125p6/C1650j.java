package p125p6;

import p071i6.AbstractC1074v;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.j */
/* loaded from: classes.dex */
public final class C1650j extends AbstractRunnableC1648h {

    /* renamed from: e */
    public final Runnable f7160e;

    public C1650j(Runnable runnable, long j7, C1649i c1649i) {
        super(j7, c1649i);
        this.f7160e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7160e.run();
        } finally {
            this.f7158d.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f7160e;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC1074v.m2913f(runnable));
        sb.append(", ");
        sb.append(this.f7157c);
        sb.append(", ");
        sb.append(this.f7158d);
        sb.append(']');
        return sb.toString();
    }
}
