package p130q3;

import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.f */
/* loaded from: classes.dex */
public final class C1710f extends AbstractC1715k {

    /* renamed from: a */
    public final /* synthetic */ int f7350a;

    /* renamed from: b */
    public Object f7351b;

    public /* synthetic */ C1710f() {
        this.f7350a = 2;
    }

    @Override // p130q3.AbstractC1715k, p130q3.InterfaceC1713i
    /* renamed from: a */
    public void mo3997a() {
        switch (this.f7350a) {
            case 2:
                C1705a c1705a = (C1705a) this.f7351b;
                if (!c1705a.f7331B) {
                    c1705a.m4005D();
                    c1705a.f7331B = true;
                    break;
                }
                break;
        }
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: d */
    public final void mo3992d(AbstractC1714j abstractC1714j) {
        switch (this.f7350a) {
            case 0:
                View view = (View) this.f7351b;
                C1722r c1722r = AbstractC1721q.f7394a;
                c1722r.mo3813m0(view, 1.0f);
                c1722r.getClass();
                abstractC1714j.m4014u(this);
                break;
            case 1:
                ((AbstractC1714j) this.f7351b).mo3986w();
                abstractC1714j.m4014u(this);
                break;
            default:
                C1705a c1705a = (C1705a) this.f7351b;
                int i7 = c1705a.f7330A - 1;
                c1705a.f7330A = i7;
                if (i7 == 0) {
                    c1705a.f7331B = false;
                    c1705a.m4010l();
                }
                abstractC1714j.m4014u(this);
                break;
        }
    }

    public /* synthetic */ C1710f(int i7, Object obj) {
        this.f7350a = i7;
        this.f7351b = obj;
    }
}
