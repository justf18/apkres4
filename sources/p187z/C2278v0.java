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
/* renamed from: z.v0 */
/* loaded from: classes.dex */
public final class C2278v0 extends AbstractC0997r implements Parcelable, InterfaceC0993n {
    public static final Parcelable.Creator<C2278v0> CREATOR = new C2275u0();

    /* renamed from: d */
    public final InterfaceC2276u1 f9334d;

    /* renamed from: e */
    public C2273t1 f9335e;

    public C2278v0(Object obj, InterfaceC2276u1 interfaceC2276u1) {
        this.f9334d = interfaceC2276u1;
        this.f9335e = new C2273t1(obj);
    }

    @Override // p065i0.InterfaceC0993n
    /* renamed from: a */
    public final InterfaceC2276u1 mo2783a() {
        return this.f9334d;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: b */
    public final AbstractC0998s mo2793b() {
        return this.f9335e;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: d */
    public final AbstractC0998s mo2795d(AbstractC0998s abstractC0998s, AbstractC0998s abstractC0998s2, AbstractC0998s abstractC0998s3) {
        if (this.f9334d.mo4958a(((C2273t1) abstractC0998s2).f9325c, ((C2273t1) abstractC0998s3).f9325c)) {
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
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>", abstractC0998s);
        this.f9335e = (C2273t1) abstractC0998s;
    }

    @Override // p187z.InterfaceC2282w1
    public final Object getValue() {
        return ((C2273t1) AbstractC0992m.m2780q(this.f9335e, this)).f9325c;
    }

    @Override // p187z.InterfaceC2263q0
    public final void setValue(Object obj) {
        AbstractC0986g abstractC0986gM2773j;
        C2273t1 c2273t1 = (C2273t1) AbstractC0992m.m2772i(this.f9335e);
        if (this.f9334d.mo4958a(c2273t1.f9325c, obj)) {
            return;
        }
        C2273t1 c2273t12 = this.f9335e;
        synchronized (AbstractC0992m.f5565b) {
            abstractC0986gM2773j = AbstractC0992m.m2773j();
            ((C2273t1) AbstractC0992m.m2776m(c2273t12, this, abstractC0986gM2773j, c2273t1)).f9325c = obj;
        }
        abstractC0986gM2773j.mo2746s(abstractC0986gM2773j.mo2742h() + 1);
        InterfaceC2210c interfaceC2210cMo2743i = abstractC0986gM2773j.mo2743i();
        if (interfaceC2210cMo2743i != null) {
            interfaceC2210cMo2743i.invoke(this);
        }
    }

    public final String toString() {
        return "MutableState(value=" + ((C2273t1) AbstractC0992m.m2772i(this.f9335e)).f9325c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8;
        parcel.writeValue(getValue());
        C2251m0 c2251m0 = C2251m0.f9239e;
        InterfaceC2276u1 interfaceC2276u1 = this.f9334d;
        if (AbstractC2326h.m5095a(interfaceC2276u1, c2251m0)) {
            i8 = 0;
        } else if (AbstractC2326h.m5095a(interfaceC2276u1, C2251m0.f9241g)) {
            i8 = 1;
        } else {
            if (!AbstractC2326h.m5095a(interfaceC2276u1, C2251m0.f9240f)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i8 = 2;
        }
        parcel.writeInt(i8);
    }
}
