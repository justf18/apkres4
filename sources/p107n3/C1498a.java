package p107n3;

import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;
import p151t2.C1914p;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n3.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1498a implements InterfaceC0328r {

    /* renamed from: c */
    public final /* synthetic */ int f6817c;

    /* renamed from: d */
    public final /* synthetic */ Object f6818d;

    public /* synthetic */ C1498a(int i7, Object obj) {
        this.f6817c = i7;
        this.f6818d = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        switch (this.f6817c) {
            case 0:
                C1501d c1501d = (C1501d) this.f6818d;
                AbstractC2326h.m5099e("this$0", c1501d);
                if (enumC0318m != EnumC0318m.ON_START) {
                    if (enumC0318m == EnumC0318m.ON_STOP) {
                        c1501d.f6824f = false;
                        break;
                    }
                } else {
                    c1501d.f6824f = true;
                    break;
                }
                break;
            default:
                C1914p c1914p = (C1914p) this.f6818d;
                if (enumC0318m != EnumC0318m.ON_DESTROY) {
                    c1914p.getClass();
                    break;
                } else {
                    c1914p.m4373a();
                    break;
                }
        }
    }
}
