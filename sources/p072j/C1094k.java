package p072j;

import android.view.View;
import p087l.C1274k3;
import p121p1.AbstractC1593j;
import p151t2.InterfaceC1890h1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.k */
/* loaded from: classes.dex */
public final class C1094k extends AbstractC1593j {

    /* renamed from: k */
    public final /* synthetic */ int f5837k;

    /* renamed from: l */
    public boolean f5838l;

    /* renamed from: m */
    public int f5839m;

    /* renamed from: n */
    public final /* synthetic */ Object f5840n;

    public C1094k(C1095l c1095l) {
        this.f5837k = 0;
        this.f5840n = c1095l;
        this.f5838l = false;
        this.f5839m = 0;
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: a */
    public final void mo2354a() {
        switch (this.f5837k) {
            case 0:
                int i7 = this.f5839m + 1;
                this.f5839m = i7;
                C1095l c1095l = (C1095l) this.f5840n;
                if (i7 == c1095l.f5841a.size()) {
                    InterfaceC1890h1 interfaceC1890h1 = c1095l.f5844d;
                    if (interfaceC1890h1 != null) {
                        interfaceC1890h1.mo2354a();
                    }
                    this.f5839m = 0;
                    this.f5838l = false;
                    c1095l.f5845e = false;
                    break;
                }
                break;
            default:
                if (!this.f5838l) {
                    ((C1274k3) this.f5840n).f6324a.setVisibility(this.f5839m);
                    break;
                }
                break;
        }
    }

    @Override // p121p1.AbstractC1593j, p151t2.InterfaceC1890h1
    /* renamed from: b */
    public void mo2962b(View view) {
        switch (this.f5837k) {
            case 1:
                this.f5838l = true;
                break;
        }
    }

    @Override // p121p1.AbstractC1593j, p151t2.InterfaceC1890h1
    /* renamed from: c */
    public final void mo2387c() {
        switch (this.f5837k) {
            case 0:
                if (!this.f5838l) {
                    this.f5838l = true;
                    InterfaceC1890h1 interfaceC1890h1 = ((C1095l) this.f5840n).f5844d;
                    if (interfaceC1890h1 != null) {
                        interfaceC1890h1.mo2387c();
                        break;
                    }
                }
                break;
            default:
                ((C1274k3) this.f5840n).f6324a.setVisibility(0);
                break;
        }
    }

    public C1094k(C1274k3 c1274k3, int i7) {
        this.f5837k = 1;
        this.f5840n = c1274k3;
        this.f5839m = i7;
        this.f5838l = false;
    }
}
