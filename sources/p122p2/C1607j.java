package p122p2;

import java.util.Locale;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p2.j */
/* loaded from: classes.dex */
public final class C1607j {

    /* renamed from: b */
    public static final C1607j f7019b = new C1607j(new C1608k(AbstractC1606i.m3831a(new Locale[0])));

    /* renamed from: a */
    public final C1608k f7020a;

    public C1607j(C1608k c1608k) {
        this.f7020a = c1608k;
    }

    /* renamed from: a */
    public static C1607j m3834a(String str) {
        if (str == null || str.isEmpty()) {
            return f7019b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i7 = 0; i7 < length; i7++) {
            localeArr[i7] = AbstractC1605h.m3829a(strArrSplit[i7]);
        }
        return new C1607j(new C1608k(AbstractC1606i.m3831a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1607j) {
            return this.f7020a.equals(((C1607j) obj).f7020a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7020a.f7021a.hashCode();
    }

    public final String toString() {
        return this.f7020a.f7021a.toString();
    }
}
