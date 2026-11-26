package p182y1;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.g */
/* loaded from: classes.dex */
public class C2185g extends C2184f {

    /* renamed from: m */
    public int f9017m;

    public C2185g(AbstractC2193o abstractC2193o) {
        super(abstractC2193o);
        if (abstractC2193o instanceof C2189k) {
            this.f9009e = 2;
        } else {
            this.f9009e = 3;
        }
    }

    @Override // p182y1.C2184f
    /* renamed from: d */
    public final void mo4849d(int i7) {
        if (this.f9014j) {
            return;
        }
        this.f9014j = true;
        this.f9011g = i7;
        ArrayList arrayList = this.f9015k;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            InterfaceC2182d interfaceC2182d = (InterfaceC2182d) obj;
            interfaceC2182d.mo4832a(interfaceC2182d);
        }
    }
}
