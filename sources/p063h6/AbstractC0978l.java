package p063h6;

import java.util.Collection;
import java.util.Iterator;
import p039e6.C0757c;
import p039e6.C0758d;
import p048g.AbstractC0836a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h6.l */
/* loaded from: classes.dex */
public abstract class AbstractC0978l extends AbstractC0977k {
    /* renamed from: n0 */
    public static boolean m2725n0(String str, String str2) {
        AbstractC2326h.m5099e("<this>", str);
        AbstractC2326h.m5099e("suffix", str2);
        return str.endsWith(str2);
    }

    /* renamed from: o0 */
    public static boolean m2726o0(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    /* renamed from: p0 */
    public static final boolean m2727p0(String str) {
        C0757c c0757c;
        AbstractC2326h.m5099e("<this>", str);
        if (str.length() != 0) {
            Iterable c0758d = new C0758d(0, str.length() - 1, 1);
            if (!(c0758d instanceof Collection) || !((Collection) c0758d).isEmpty()) {
                Iterator it = c0758d.iterator();
                do {
                    c0757c = (C0757c) it;
                    if (c0757c.f4822e) {
                    }
                } while (AbstractC0836a.m2469P(str.charAt(c0757c.nextInt())));
                return false;
            }
        }
        return true;
    }

    /* renamed from: q0 */
    public static final boolean m2728q0(int i7, int i8, int i9, String str, String str2, boolean z6) {
        AbstractC2326h.m5099e("<this>", str);
        AbstractC2326h.m5099e("other", str2);
        return !z6 ? str.regionMatches(i7, str2, i8, i9) : str.regionMatches(z6, i7, str2, i8, i9);
    }

    /* renamed from: r0 */
    public static String m2729r0(String str, String str2, String str3) {
        AbstractC2326h.m5099e("<this>", str);
        int iM2719x0 = AbstractC0970d.m2719x0(str, str2, 0, false);
        if (iM2719x0 < 0) {
            return str;
        }
        int length = str2.length();
        int i7 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i8 = 0;
        do {
            sb.append((CharSequence) str, i8, iM2719x0);
            sb.append(str3);
            i8 = iM2719x0 + length;
            if (iM2719x0 >= str.length()) {
                break;
            }
            iM2719x0 = AbstractC0970d.m2719x0(str, str2, iM2719x0 + i7, false);
        } while (iM2719x0 > 0);
        sb.append((CharSequence) str, i8, str.length());
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }

    /* renamed from: s0 */
    public static boolean m2730s0(String str, String str2, int i7, boolean z6) {
        AbstractC2326h.m5099e("<this>", str);
        return !z6 ? str.startsWith(str2, i7) : m2728q0(i7, 0, str2.length(), str, str2, z6);
    }

    /* renamed from: t0 */
    public static boolean m2731t0(String str, String str2, boolean z6) {
        AbstractC2326h.m5099e("<this>", str);
        AbstractC2326h.m5099e("prefix", str2);
        return !z6 ? str.startsWith(str2) : m2728q0(0, 0, str2.length(), str, str2, z6);
    }
}
