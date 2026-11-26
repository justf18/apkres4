package p058h1;

import androidx.recyclerview.widget.C0385p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1446l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.b */
/* loaded from: classes.dex */
public final class C0894b implements CharSequence {

    /* renamed from: c */
    public final String f5334c;

    /* renamed from: d */
    public final List f5335d;

    /* renamed from: e */
    public final List f5336e;

    /* renamed from: f */
    public final List f5337f;

    public C0894b(String str, List list, List list2, ArrayList arrayList) {
        List listM3469U;
        this.f5334c = str;
        this.f5335d = list;
        this.f5336e = list2;
        this.f5337f = arrayList;
        if (list2 != null) {
            C0385p c0385p = new C0385p(2);
            int i7 = 0;
            if (list2.size() <= 1) {
                listM3469U = AbstractC1446l.m3540n0(list2);
            } else {
                Object[] array = list2.toArray(new Object[0]);
                AbstractC2326h.m5099e("<this>", array);
                if (array.length > 1) {
                    Arrays.sort(array, c0385p);
                }
                listM3469U = AbstractC1444j.m3469U(array);
            }
            int size = listM3469U.size();
            int i8 = -1;
            while (i7 < size) {
                C0893a c0893a = (C0893a) listM3469U.get(i7);
                int i9 = c0893a.f5331b;
                int i10 = c0893a.f5332c;
                if (i9 < i8) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                if (i10 > this.f5334c.length()) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c0893a.f5331b + ", " + i10 + ") is out of boundary").toString());
                }
                i7++;
                i8 = i10;
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i7) {
        return this.f5334c.charAt(i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0894b)) {
            return false;
        }
        C0894b c0894b = (C0894b) obj;
        return AbstractC2326h.m5095a(this.f5334c, c0894b.f5334c) && AbstractC2326h.m5095a(this.f5335d, c0894b.f5335d) && AbstractC2326h.m5095a(this.f5336e, c0894b.f5336e) && AbstractC2326h.m5095a(this.f5337f, c0894b.f5337f);
    }

    public final int hashCode() {
        int iHashCode = this.f5334c.hashCode() * 31;
        List list = this.f5335d;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f5336e;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f5337f;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f5334c.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException(("start (" + i7 + ") should be less or equal to end (" + i8 + ')').toString());
        }
        String str = this.f5334c;
        if (i7 == 0 && i8 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i7, i8);
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return new C0894b(strSubstring, AbstractC0895c.m2566a(i7, i8, this.f5335d), AbstractC0895c.m2566a(i7, i8, this.f5336e), AbstractC0895c.m2566a(i7, i8, this.f5337f));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f5334c;
    }
}
