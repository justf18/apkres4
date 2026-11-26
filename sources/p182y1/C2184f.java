package p182y1;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.f */
/* loaded from: classes.dex */
public class C2184f implements InterfaceC2182d {

    /* renamed from: d */
    public final AbstractC2193o f9008d;

    /* renamed from: f */
    public int f9010f;

    /* renamed from: g */
    public int f9011g;

    /* renamed from: a */
    public AbstractC2193o f9005a = null;

    /* renamed from: b */
    public boolean f9006b = false;

    /* renamed from: c */
    public boolean f9007c = false;

    /* renamed from: e */
    public int f9009e = 1;

    /* renamed from: h */
    public int f9012h = 1;

    /* renamed from: i */
    public C2185g f9013i = null;

    /* renamed from: j */
    public boolean f9014j = false;

    /* renamed from: k */
    public final ArrayList f9015k = new ArrayList();

    /* renamed from: l */
    public final ArrayList f9016l = new ArrayList();

    public C2184f(AbstractC2193o abstractC2193o) {
        this.f9008d = abstractC2193o;
    }

    @Override // p182y1.InterfaceC2182d
    /* renamed from: a */
    public final void mo4832a(InterfaceC2182d interfaceC2182d) {
        ArrayList arrayList = this.f9016l;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (!((C2184f) obj).f9014j) {
                return;
            }
        }
        this.f9007c = true;
        AbstractC2193o abstractC2193o = this.f9005a;
        if (abstractC2193o != null) {
            abstractC2193o.mo4832a(this);
        }
        if (this.f9006b) {
            this.f9008d.mo4832a(this);
            return;
        }
        int size2 = arrayList.size();
        C2184f c2184f = null;
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C2184f c2184f2 = (C2184f) obj2;
            if (!(c2184f2 instanceof C2185g)) {
                i7++;
                c2184f = c2184f2;
            }
        }
        if (c2184f != null && i7 == 1 && c2184f.f9014j) {
            C2185g c2185g = this.f9013i;
            if (c2185g != null) {
                if (!c2185g.f9014j) {
                    return;
                } else {
                    this.f9010f = this.f9012h * c2185g.f9011g;
                }
            }
            mo4849d(c2184f.f9011g + this.f9010f);
        }
        AbstractC2193o abstractC2193o2 = this.f9005a;
        if (abstractC2193o2 != null) {
            abstractC2193o2.mo4832a(this);
        }
    }

    /* renamed from: b */
    public final void m4847b(AbstractC2193o abstractC2193o) {
        this.f9015k.add(abstractC2193o);
        if (this.f9014j) {
            abstractC2193o.mo4832a(abstractC2193o);
        }
    }

    /* renamed from: c */
    public final void m4848c() {
        this.f9016l.clear();
        this.f9015k.clear();
        this.f9014j = false;
        this.f9011g = 0;
        this.f9007c = false;
        this.f9006b = false;
    }

    /* renamed from: d */
    public void mo4849d(int i7) {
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

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9008d.f9031b.f8584k0);
        sb.append(":");
        switch (this.f9009e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f9014j ? Integer.valueOf(this.f9011g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f9016l.size());
        sb.append(":d=");
        sb.append(this.f9015k.size());
        sb.append(">");
        return sb.toString();
    }
}
