package p187z;

import android.os.Parcel;
import android.os.Parcelable;
import p065i0.AbstractC0986g;
import p065i0.AbstractC0992m;
import p065i0.AbstractC0997r;
import p065i0.AbstractC0998s;
import p065i0.InterfaceC0993n;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.t0 */
/* loaded from: classes.dex */
public final class C2272t0 extends AbstractC0997r implements Parcelable, InterfaceC0993n, InterfaceC2282w1, InterfaceC2263q0 {
    public static final Parcelable.Creator<C2272t0> CREATOR = new C2269s0();

    /* renamed from: d */
    public C2270s1 f9324d;

    public C2272t0(float f7) {
        this.f9324d = new C2270s1(f7);
    }

    @Override // p065i0.InterfaceC0993n
    /* renamed from: a */
    public final InterfaceC2276u1 mo2783a() {
        return C2251m0.f9241g;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: b */
    public final AbstractC0998s mo2793b() {
        return this.f9324d;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: d */
    public final AbstractC0998s mo2795d(AbstractC0998s abstractC0998s, AbstractC0998s abstractC0998s2, AbstractC0998s abstractC0998s3) {
        if (((C2270s1) abstractC0998s2).f9322c == ((C2270s1) abstractC0998s3).f9322c) {
            return abstractC0998s2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: e */
    public final void mo2796e(AbstractC0998s abstractC0998s) {
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord", abstractC0998s);
        this.f9324d = (C2270s1) abstractC0998s;
    }

    /* renamed from: g */
    public final void m5054g(float f7) {
        AbstractC0986g abstractC0986gM2773j;
        C2270s1 c2270s1 = (C2270s1) AbstractC0992m.m2772i(this.f9324d);
        if (c2270s1.f9322c == f7) {
            return;
        }
        C2270s1 c2270s12 = this.f9324d;
        synchronized (AbstractC0992m.f5565b) {
            abstractC0986gM2773j = AbstractC0992m.m2773j();
            ((C2270s1) AbstractC0992m.m2776m(c2270s12, this, abstractC0986gM2773j, c2270s1)).f9322c = f7;
        }
        abstractC0986gM2773j.mo2746s(abstractC0986gM2773j.mo2742h() + 1);
        InterfaceC2210c interfaceC2210cMo2743i = abstractC0986gM2773j.mo2743i();
        if (interfaceC2210cMo2743i != null) {
            interfaceC2210cMo2743i.invoke(this);
        }
    }

    @Override // p187z.InterfaceC2282w1
    public Object getValue() {
        return Float.valueOf(((C2270s1) AbstractC0992m.m2780q(this.f9324d, this)).f9322c);
    }

    @Override // p187z.InterfaceC2263q0
    public void setValue(Object obj) {
        m5054g(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C2270s1) AbstractC0992m.m2772i(this.f9324d)).f9322c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeFloat(((C2270s1) AbstractC0992m.m2780q(this.f9324d, this)).f9322c);
    }
}
