package p122p2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p2.f */
/* loaded from: classes.dex */
public final class C1603f {

    /* renamed from: a */
    public boolean f7015a;

    /* renamed from: b */
    public InterfaceC1602e f7016b;

    /* renamed from: c */
    public boolean f7017c;

    /* renamed from: a */
    public final void m3827a(InterfaceC1602e interfaceC1602e) {
        synchronized (this) {
            while (this.f7017c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.f7016b == interfaceC1602e) {
                return;
            }
            this.f7016b = interfaceC1602e;
            if (this.f7015a) {
                interfaceC1602e.onCancel();
            }
        }
    }
}
