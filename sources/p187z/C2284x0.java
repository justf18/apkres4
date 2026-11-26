package p187z;

import androidx.compose.p008ui.platform.C0140h0;
import java.util.ArrayList;
import java.util.HashMap;
import p048g.AbstractC0836a;
import p093l5.C1384g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.x0 */
/* loaded from: classes.dex */
public final class C2284x0 {

    /* renamed from: a */
    public final ArrayList f9349a;

    /* renamed from: b */
    public final int f9350b;

    /* renamed from: c */
    public int f9351c;

    /* renamed from: d */
    public final ArrayList f9352d;

    /* renamed from: e */
    public final HashMap f9353e;

    /* renamed from: f */
    public final C1384g f9354f;

    public C2284x0(int i7, ArrayList arrayList) {
        this.f9349a = arrayList;
        this.f9350b = i7;
        if (i7 < 0) {
            throw new IllegalArgumentException("Invalid start index");
        }
        this.f9352d = new ArrayList();
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            C2239i0 c2239i0 = (C2239i0) this.f9349a.get(i9);
            int i10 = c2239i0.f9162c;
            int i11 = c2239i0.f9163d;
            map.put(Integer.valueOf(i10), new C2221c0(i9, i8, i11));
            i8 += i11;
        }
        this.f9353e = map;
        this.f9354f = AbstractC0836a.m2472S(new C0140h0(14, this));
    }

    /* renamed from: a */
    public final int m5060a(C2239i0 c2239i0) {
        C2221c0 c2221c0 = (C2221c0) this.f9353e.get(Integer.valueOf(c2239i0.f9162c));
        if (c2221c0 != null) {
            return c2221c0.f9094b;
        }
        return -1;
    }

    /* renamed from: b */
    public final boolean m5061b(int i7, int i8) {
        int i9;
        Integer numValueOf = Integer.valueOf(i7);
        HashMap map = this.f9353e;
        C2221c0 c2221c0 = (C2221c0) map.get(numValueOf);
        if (c2221c0 == null) {
            return false;
        }
        int i10 = c2221c0.f9094b;
        int i11 = i8 - c2221c0.f9095c;
        c2221c0.f9095c = i8;
        if (i11 == 0) {
            return true;
        }
        for (C2221c0 c2221c02 : map.values()) {
            if (c2221c02.f9094b >= i10 && !c2221c02.equals(c2221c0) && (i9 = c2221c02.f9094b + i11) >= 0) {
                c2221c02.f9094b = i9;
            }
        }
        return true;
    }
}
