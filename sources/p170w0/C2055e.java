package p170w0;

import androidx.compose.p008ui.platform.C0170o2;
import java.util.ArrayList;
import p010b0.C0416h;
import p011b1.AbstractC0446o0;
import p011b1.C0419b;
import p025d0.C0683m;
import p081k0.AbstractC1173c;
import p126q.C1663j;
import p134r.C1732b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w0.e */
/* loaded from: classes.dex */
public final class C2055e extends C1732b {

    /* renamed from: e */
    public final AbstractC1173c f8110e;

    /* renamed from: f */
    public final C0683m f8111f;

    /* renamed from: g */
    public final C1663j f8112g;

    /* renamed from: h */
    public AbstractC0446o0 f8113h;

    /* renamed from: i */
    public C0683m f8114i;

    /* renamed from: j */
    public boolean f8115j;

    /* renamed from: k */
    public boolean f8116k;

    /* renamed from: l */
    public boolean f8117l;

    public C2055e(AbstractC1173c abstractC1173c) {
        super(14);
        this.f8110e = abstractC1173c;
        C0683m c0683m = new C0683m();
        c0683m.f4317d = new long[2];
        this.f8111f = c0683m;
        this.f8112g = new C1663j(2);
        this.f8116k = true;
        this.f8117l = true;
    }

    /* renamed from: A */
    public final void m4610A() {
        C0416h c0416h = (C0416h) this.f7427d;
        int i7 = c0416h.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416h.f2329c;
            int i8 = 0;
            do {
                ((C2055e) objArr[i8]).m4610A();
                i8++;
            } while (i8 < i7);
        }
        for (AbstractC1173c abstractC1173c = this.f8110e; abstractC1173c != null; abstractC1173c = null) {
            if (abstractC1173c instanceof C0419b) {
                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", ((C0419b) abstractC1173c).f2349o);
                throw new ClassCastException();
            }
        }
    }

    /* renamed from: B */
    public final boolean m4611B(C0170o2 c0170o2) {
        C0416h c0416h;
        int i7;
        C1663j c1663j = this.f8112g;
        boolean z6 = false;
        int i8 = 0;
        z6 = false;
        if (c1663j.m3891f() != 0) {
            AbstractC1173c abstractC1173c = this.f8110e;
            if (abstractC1173c.f6090n) {
                AbstractC2326h.m5096b(this.f8114i);
                AbstractC2326h.m5096b(this.f8113h);
                for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
                    if (abstractC1173c2 instanceof C0419b) {
                        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", ((C0419b) abstractC1173c2).f2349o);
                        throw new ClassCastException();
                    }
                }
                if (abstractC1173c.f6090n && (i7 = (c0416h = (C0416h) this.f7427d).f2331e) > 0) {
                    Object[] objArr = c0416h.f2329c;
                    do {
                        ((C2055e) objArr[i8]).m4611B(c0170o2);
                        i8++;
                    } while (i8 < i7);
                }
                z6 = true;
            }
        }
        mo4033q(c0170o2);
        c1663j.m3886a();
        this.f8113h = null;
        return z6;
    }

    /* renamed from: C */
    public final boolean m4612C(C0170o2 c0170o2, boolean z6) {
        C0416h c0416h;
        int i7;
        int i8 = 0;
        if (this.f8112g.m3891f() == 0) {
            return false;
        }
        AbstractC1173c abstractC1173c = this.f8110e;
        if (!abstractC1173c.f6090n) {
            return false;
        }
        AbstractC2326h.m5096b(this.f8114i);
        AbstractC2326h.m5096b(this.f8113h);
        for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
            if (abstractC1173c2 instanceof C0419b) {
                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", ((C0419b) abstractC1173c2).f2349o);
                throw new ClassCastException();
            }
        }
        if (abstractC1173c.f6090n && (i7 = (c0416h = (C0416h) this.f7427d).f2331e) > 0) {
            Object[] objArr = c0416h.f2329c;
            do {
                C2055e c2055e = (C2055e) objArr[i8];
                AbstractC2326h.m5096b(this.f8113h);
                c2055e.m4612C(c0170o2, z6);
                i8++;
            } while (i8 < i7);
        }
        if (abstractC1173c.f6090n) {
            while (abstractC1173c != null) {
                if (abstractC1173c instanceof C0419b) {
                    AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", ((C0419b) abstractC1173c).f2349o);
                    throw new ClassCastException();
                }
                abstractC1173c = null;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a2  */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [int] */
    @Override // p134r.C1732b
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo4032m(p126q.C1663j r42, p188z0.InterfaceC2293b r43, androidx.compose.p008ui.platform.C0170o2 r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p170w0.C2055e.mo4032m(q.j, z0.b, androidx.compose.ui.platform.o2, boolean):boolean");
    }

    @Override // p134r.C1732b
    /* renamed from: q */
    public final void mo4033q(C0170o2 c0170o2) {
        super.mo4033q(c0170o2);
        C0683m c0683m = this.f8114i;
        if (c0683m == null) {
            return;
        }
        this.f8115j = this.f8116k;
        ArrayList arrayList = (ArrayList) c0683m.f4317d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C2059i c2059i = (C2059i) arrayList.get(i7);
            boolean z6 = c2059i.f8123d;
            long j7 = c2059i.f8120a;
            if (!z6 && (!c0170o2.m583O(j7) || !this.f8116k)) {
                C0683m c0683m2 = this.f8111f;
                int i8 = c0683m2.f4316c;
                int i9 = 0;
                while (true) {
                    if (i9 >= i8) {
                        break;
                    }
                    if (j7 == ((long[]) c0683m2.f4317d)[i9]) {
                        c0683m2.m2193c(i9);
                        break;
                    }
                    i9++;
                }
            }
        }
        this.f8116k = false;
        this.f8117l = c0683m.f4316c == 5;
    }

    @Override // p134r.C1732b
    public final String toString() {
        return "Node(pointerInputFilter=" + this.f8110e + ", children=" + ((C0416h) this.f7427d) + ", pointerIds=" + this.f8111f + ')';
    }
}
