package p151t2;

import p090l2.C1353c;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.v1 */
/* loaded from: classes.dex */
public abstract class AbstractC1934v1 {

    /* renamed from: a */
    public final C1879e2 f7868a;

    /* renamed from: b */
    public C1353c[] f7869b;

    public AbstractC1934v1() {
        this(new C1879e2());
    }

    /* renamed from: a */
    public final void m4450a() {
        C1353c[] c1353cArr = this.f7869b;
        if (c1353cArr != null) {
            C1353c c1353cMo4215f = c1353cArr[0];
            C1353c c1353cMo4215f2 = c1353cArr[1];
            C1879e2 c1879e2 = this.f7868a;
            if (c1353cMo4215f2 == null) {
                c1353cMo4215f2 = c1879e2.f7805a.mo4215f(2);
            }
            if (c1353cMo4215f == null) {
                c1353cMo4215f = c1879e2.f7805a.mo4215f(1);
            }
            mo4422g(C1353c.m3331a(c1353cMo4215f, c1353cMo4215f2));
            C1353c c1353c = this.f7869b[AbstractC1593j.m3756N(16)];
            if (c1353c != null) {
                mo4438f(c1353c);
            }
            C1353c c1353c2 = this.f7869b[AbstractC1593j.m3756N(32)];
            if (c1353c2 != null) {
                mo4437d(c1353c2);
            }
            C1353c c1353c3 = this.f7869b[AbstractC1593j.m3756N(64)];
            if (c1353c3 != null) {
                mo4439h(c1353c3);
            }
        }
    }

    /* renamed from: b */
    public abstract C1879e2 mo4420b();

    /* renamed from: c */
    public void mo4446c(int i7, C1353c c1353c) {
        if (this.f7869b == null) {
            this.f7869b = new C1353c[9];
        }
        for (int i8 = 1; i8 <= 256; i8 <<= 1) {
            if ((i7 & i8) != 0) {
                this.f7869b[AbstractC1593j.m3756N(i8)] = c1353c;
            }
        }
    }

    /* renamed from: e */
    public abstract void mo4421e(C1353c c1353c);

    /* renamed from: g */
    public abstract void mo4422g(C1353c c1353c);

    public AbstractC1934v1(C1879e2 c1879e2) {
        this.f7868a = c1879e2;
    }

    /* renamed from: d */
    public void mo4437d(C1353c c1353c) {
    }

    /* renamed from: f */
    public void mo4438f(C1353c c1353c) {
    }

    /* renamed from: h */
    public void mo4439h(C1353c c1353c) {
    }
}
