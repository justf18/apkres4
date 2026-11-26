package p066i1;

import java.util.Map;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i1.b */
/* loaded from: classes.dex */
public final class C1002b {

    /* renamed from: a */
    public int[] f5609a;

    /* renamed from: b */
    public Object[] f5610b;

    /* renamed from: c */
    public int f5611c;

    /* renamed from: a */
    public final int m2802a(int i7, Object obj) {
        int i8;
        int i9 = this.f5611c;
        if (i9 == 0) {
            return -1;
        }
        int[] iArr = this.f5609a;
        int i10 = i9 - 1;
        int i11 = 0;
        while (true) {
            if (i11 > i10) {
                i8 = ~i11;
                break;
            }
            i8 = (i11 + i10) >>> 1;
            int i12 = iArr[i8];
            if (i12 >= i7) {
                if (i12 <= i7) {
                    break;
                }
                i10 = i8 - 1;
            } else {
                i11 = i8 + 1;
            }
        }
        if (i8 < 0 || AbstractC2326h.m5095a(obj, this.f5610b[i8 << 1])) {
            return i8;
        }
        int i13 = i8 + 1;
        while (i13 < i9 && this.f5609a[i13] == i7) {
            if (AbstractC2326h.m5095a(obj, this.f5610b[i13 << 1])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = i8 - 1; i14 >= 0 && this.f5609a[i14] == i7; i14--) {
            if (AbstractC2326h.m5095a(obj, this.f5610b[i14 << 1])) {
                return i14;
            }
        }
        return ~i13;
    }

    /* renamed from: b */
    public final int m2803b() {
        int i7;
        int i8 = this.f5611c;
        if (i8 == 0) {
            return -1;
        }
        int[] iArr = this.f5609a;
        int i9 = i8 - 1;
        int i10 = 0;
        while (true) {
            if (i10 > i9) {
                i7 = ~i10;
                break;
            }
            i7 = (i10 + i9) >>> 1;
            int i11 = iArr[i7];
            if (i11 >= 0) {
                if (i11 <= 0) {
                    break;
                }
                i9 = i7 - 1;
            } else {
                i10 = i7 + 1;
            }
        }
        if (i7 < 0 || this.f5610b[i7 << 1] == null) {
            return i7;
        }
        int i12 = i7 + 1;
        while (i12 < i8 && this.f5609a[i12] == 0) {
            if (this.f5610b[i12 << 1] == null) {
                return i12;
            }
            i12++;
        }
        for (int i13 = i7 - 1; i13 >= 0 && this.f5609a[i13] == 0; i13--) {
            if (this.f5610b[i13 << 1] == null) {
                return i13;
            }
        }
        return ~i12;
    }

    public final boolean equals(Object obj) {
        int i7;
        if (this != obj) {
            if (!(obj instanceof C1002b)) {
                if ((obj instanceof Map) && this.f5611c == ((Map) obj).size()) {
                    int i8 = this.f5611c;
                    for (0; i7 < i8; i7 + 1) {
                        Object[] objArr = this.f5610b;
                        int i9 = i7 << 1;
                        Object obj2 = objArr[i9];
                        Object obj3 = objArr[i9 + 1];
                        Object obj4 = ((Map) obj).get(obj2);
                        if (obj3 == null) {
                            i7 = (obj4 == null && ((Map) obj).containsKey(obj2)) ? i7 + 1 : 0;
                        } else if (obj3.equals(obj4)) {
                        }
                    }
                }
                return false;
            }
            C1002b c1002b = (C1002b) obj;
            int i10 = this.f5611c;
            if (i10 == c1002b.f5611c) {
                for (int i11 = 0; i11 < i10; i11++) {
                    Object[] objArr2 = this.f5610b;
                    int i12 = i11 << 1;
                    Object obj5 = objArr2[i12];
                    Object obj6 = objArr2[i12 + 1];
                    int iM2803b = obj5 == null ? c1002b.m2803b() : c1002b.m2802a(obj5.hashCode(), obj5);
                    Object obj7 = iM2803b >= 0 ? c1002b.f5610b[(iM2803b << 1) + 1] : null;
                    if (obj6 == null) {
                        if (obj7 == null) {
                            if ((obj5 == null ? c1002b.m2803b() : c1002b.m2802a(obj5.hashCode(), obj5)) >= 0) {
                            }
                        }
                    } else if (obj6.equals(obj7)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.f5609a;
        Object[] objArr = this.f5610b;
        int i7 = this.f5611c;
        int i8 = 1;
        int i9 = 0;
        int iHashCode = 0;
        while (i9 < i7) {
            Object obj = objArr[i8];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i9];
            i9++;
            i8 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i7 = this.f5611c;
        if (i7 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i7 * 28);
        sb.append('{');
        int i8 = this.f5611c;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            int i10 = i9 << 1;
            Object obj = this.f5610b[i10];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f5610b[i10 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
