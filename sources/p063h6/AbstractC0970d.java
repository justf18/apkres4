package p063h6;

import androidx.compose.p008ui.platform.C0104a;
import androidx.compose.p008ui.platform.C0172p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p039e6.C0758d;
import p048g.AbstractC0836a;
import p055g6.AbstractC0884i;
import p055g6.C0881f;
import p055g6.C0886k;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1448n;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* renamed from: h6.d */
/* loaded from: classes.dex */
public abstract class AbstractC0970d extends AbstractC0978l {
    /* renamed from: A0 */
    public static final int m2702A0(CharSequence charSequence, char[] cArr, int i7, boolean z6) {
        int i8;
        AbstractC2326h.m5099e("<this>", charSequence);
        boolean z7 = true;
        if (!z6 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i7);
        }
        if (i7 < 0) {
            i7 = 0;
        }
        C0758d c0758d = new C0758d(i7, m2718w0(charSequence), 1);
        int i9 = c0758d.f4818d;
        int i10 = c0758d.f4819e;
        if (i10 <= 0 ? i7 < i9 : i7 > i9) {
            z7 = false;
        }
        if (!z7) {
            i7 = i9;
        }
        while (z7) {
            if (i7 != i9) {
                i8 = i7 + i10;
            } else {
                if (!z7) {
                    throw new NoSuchElementException();
                }
                i8 = i7;
                z7 = false;
            }
            char cCharAt = charSequence.charAt(i7);
            for (char c7 : cArr) {
                if (AbstractC0836a.m2458B(c7, cCharAt, z6)) {
                    return i7;
                }
            }
            i7 = i8;
        }
        return -1;
    }

    /* renamed from: B0 */
    public static int m2703B0(String str, char c7, int i7, int i8) {
        if ((i8 & 2) != 0) {
            i7 = m2718w0(str);
        }
        AbstractC2326h.m5099e("<this>", str);
        return str.lastIndexOf(c7, i7);
    }

    /* renamed from: C0 */
    public static final List m2704C0(String str) {
        AbstractC2326h.m5099e("<this>", str);
        return AbstractC0884i.m2564l0(new C0881f(m2705D0(str, new String[]{"\r\n", "\n", "\r"}), new C0172p0(7, str)));
    }

    /* renamed from: D0 */
    public static C0881f m2705D0(CharSequence charSequence, String[] strArr) {
        return new C0881f(charSequence, new C0104a(3, AbstractC1444j.m3469U(strArr)));
    }

    /* renamed from: E0 */
    public static final boolean m2706E0(CharSequence charSequence, int i7, CharSequence charSequence2, int i8, int i9, boolean z6) {
        AbstractC2326h.m5099e("<this>", charSequence);
        AbstractC2326h.m5099e("other", charSequence2);
        if (i8 < 0 || i7 < 0 || i7 > charSequence.length() - i9 || i8 > charSequence2.length() - i9) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (!AbstractC0836a.m2458B(charSequence.charAt(i7 + i10), charSequence2.charAt(i8 + i10), z6)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F0 */
    public static String m2707F0(String str, String str2) {
        if (!AbstractC0978l.m2731t0(str, str2, false)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        AbstractC2326h.m5098d("substring(...)", strSubstring);
        return strSubstring;
    }

    /* renamed from: G0 */
    public static final List m2708G0(CharSequence charSequence, String str) {
        int iM2719x0 = m2719x0(charSequence, str, 0, false);
        if (iM2719x0 == -1) {
            return AbstractC1445k.m3484C(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM2719x0).toString());
            length = str.length() + iM2719x0;
            iM2719x0 = m2719x0(charSequence, str, length, false);
        } while (iM2719x0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: H0 */
    public static List m2709H0(CharSequence charSequence, String[] strArr) {
        AbstractC2326h.m5099e("<this>", charSequence);
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m2708G0(charSequence, str);
            }
        }
        C0886k c0886k = new C0886k(m2705D0(charSequence, strArr));
        ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(c0886k));
        Iterator it = c0886k.iterator();
        while (true) {
            C0968b c0968b = (C0968b) it;
            if (!c0968b.hasNext()) {
                return arrayList;
            }
            arrayList.add(m2711J0(charSequence, (C0758d) c0968b.next()));
        }
    }

    /* renamed from: I0 */
    public static List m2710I0(String str, char[] cArr) {
        AbstractC2326h.m5099e("<this>", str);
        if (cArr.length == 1) {
            return m2708G0(str, String.valueOf(cArr[0]));
        }
        C0886k c0886k = new C0886k(new C0881f(str, new C0104a(2, cArr)));
        ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(c0886k));
        Iterator it = c0886k.iterator();
        while (true) {
            C0968b c0968b = (C0968b) it;
            if (!c0968b.hasNext()) {
                return arrayList;
            }
            arrayList.add(m2711J0(str, (C0758d) c0968b.next()));
        }
    }

    /* renamed from: J0 */
    public static final String m2711J0(CharSequence charSequence, C0758d c0758d) {
        AbstractC2326h.m5099e("<this>", charSequence);
        AbstractC2326h.m5099e("range", c0758d);
        return charSequence.subSequence(c0758d.f4817c, c0758d.f4818d + 1).toString();
    }

    /* renamed from: K0 */
    public static String m2712K0(String str, String str2) {
        AbstractC2326h.m5099e("delimiter", str2);
        int iM2721z0 = m2721z0(str, str2, 0, false, 6);
        if (iM2721z0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iM2721z0, str.length());
        AbstractC2326h.m5098d("substring(...)", strSubstring);
        return strSubstring;
    }

    /* renamed from: L0 */
    public static String m2713L0(String str) {
        AbstractC2326h.m5099e("<this>", str);
        AbstractC2326h.m5099e("missingDelimiterValue", str);
        int iM2703B0 = m2703B0(str, '.', 0, 6);
        if (iM2703B0 == -1) {
            return str;
        }
        String strSubstring = str.substring(iM2703B0 + 1, str.length());
        AbstractC2326h.m5098d("substring(...)", strSubstring);
        return strSubstring;
    }

    /* renamed from: M0 */
    public static String m2714M0(int i7, String str) {
        AbstractC2326h.m5099e("<this>", str);
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("Requested character count ", i7, " is less than zero.").toString());
        }
        int length = str.length();
        if (i7 > length) {
            i7 = length;
        }
        String strSubstring = str.substring(0, i7);
        AbstractC2326h.m5098d("substring(...)", strSubstring);
        return strSubstring;
    }

    /* renamed from: N0 */
    public static CharSequence m2715N0(String str) {
        AbstractC2326h.m5099e("<this>", str);
        int length = str.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length) {
            boolean zM2469P = AbstractC0836a.m2469P(str.charAt(!z6 ? i7 : length));
            if (z6) {
                if (!zM2469P) {
                    break;
                }
                length--;
            } else if (zM2469P) {
                i7++;
            } else {
                z6 = true;
            }
        }
        return str.subSequence(i7, length + 1);
    }

    /* renamed from: u0 */
    public static boolean m2716u0(CharSequence charSequence, String str, boolean z6) {
        AbstractC2326h.m5099e("<this>", charSequence);
        return m2721z0(charSequence, str, 0, z6, 2) >= 0;
    }

    /* renamed from: v0 */
    public static boolean m2717v0(CharSequence charSequence, char c7) {
        AbstractC2326h.m5099e("<this>", charSequence);
        return m2720y0(charSequence, c7, 0, 2) >= 0;
    }

    /* renamed from: w0 */
    public static final int m2718w0(CharSequence charSequence) {
        AbstractC2326h.m5099e("<this>", charSequence);
        return charSequence.length() - 1;
    }

    /* renamed from: x0 */
    public static final int m2719x0(CharSequence charSequence, String str, int i7, boolean z6) {
        AbstractC2326h.m5099e("<this>", charSequence);
        AbstractC2326h.m5099e("string", str);
        if (!z6 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i7);
        }
        int length = charSequence.length();
        if (i7 < 0) {
            i7 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        C0758d c0758d = new C0758d(i7, length, 1);
        boolean z7 = charSequence instanceof String;
        int i8 = c0758d.f4819e;
        int i9 = c0758d.f4818d;
        int i10 = c0758d.f4817c;
        if (!z7 || !(str instanceof String)) {
            boolean z8 = z6;
            if ((i8 <= 0 || i10 > i9) && (i8 >= 0 || i9 > i10)) {
                return -1;
            }
            while (true) {
                CharSequence charSequence2 = charSequence;
                boolean z9 = z8;
                z8 = z9;
                if (m2706E0(str, 0, charSequence2, i10, str.length(), z9)) {
                    return i10;
                }
                if (i10 == i9) {
                    return -1;
                }
                i10 += i8;
                charSequence = charSequence2;
            }
        } else {
            if ((i8 <= 0 || i10 > i9) && (i8 >= 0 || i9 > i10)) {
                return -1;
            }
            int i11 = i10;
            while (true) {
                String str2 = str;
                boolean z10 = z6;
                if (AbstractC0978l.m2728q0(0, i11, str.length(), str2, (String) charSequence, z10)) {
                    return i11;
                }
                if (i11 == i9) {
                    return -1;
                }
                i11 += i8;
                str = str2;
                z6 = z10;
            }
        }
    }

    /* renamed from: y0 */
    public static int m2720y0(CharSequence charSequence, char c7, int i7, int i8) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        AbstractC2326h.m5099e("<this>", charSequence);
        return !(charSequence instanceof String) ? m2702A0(charSequence, new char[]{c7}, i7, false) : ((String) charSequence).indexOf(c7, i7);
    }

    /* renamed from: z0 */
    public static /* synthetic */ int m2721z0(CharSequence charSequence, String str, int i7, boolean z6, int i8) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return m2719x0(charSequence, str, i7, z6);
    }
}
