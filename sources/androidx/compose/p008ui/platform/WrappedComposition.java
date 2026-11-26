package androidx.compose.p008ui.platform;

import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;
import com.sekolah.cbt.R;
import p186y5.InterfaceC2212e;
import p187z.C2265r;
import p187z.InterfaceC2256o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
final class WrappedComposition implements InterfaceC2256o, InterfaceC0328r {

    /* renamed from: c */
    public final AndroidComposeView f710c;

    /* renamed from: d */
    public final C2265r f711d;

    /* renamed from: e */
    public boolean f712e;

    /* renamed from: f */
    public AbstractC0322o f713f;

    /* renamed from: g */
    public InterfaceC2212e f714g = AbstractC0141h1.f787a;

    public WrappedComposition(AndroidComposeView androidComposeView, C2265r c2265r) {
        this.f710c = androidComposeView;
        this.f711d = c2265r;
    }

    @Override // p187z.InterfaceC2256o
    /* renamed from: a */
    public final void mo355a() {
        if (!this.f712e) {
            this.f712e = true;
            this.f710c.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC0322o abstractC0322o = this.f713f;
            if (abstractC0322o != null) {
                abstractC0322o.mo1039b(this);
            }
        }
        this.f711d.mo355a();
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        if (enumC0318m == EnumC0318m.ON_DESTROY) {
            mo355a();
        } else {
            if (enumC0318m != EnumC0318m.ON_CREATE || this.f712e) {
                return;
            }
            m356f(this.f714g);
        }
    }

    /* renamed from: f */
    public final void m356f(InterfaceC2212e interfaceC2212e) {
        this.f710c.setOnViewTreeOwnersAvailable(new C0128e3(0, this, interfaceC2212e));
    }
}
