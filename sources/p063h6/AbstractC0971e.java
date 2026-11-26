package p063h6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import p048g.AbstractC0836a;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p101m5.AbstractC1448n;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h6.e */
/* loaded from: classes.dex */
public abstract class AbstractC0971e extends AbstractC0836a {
    /* renamed from: k0 */
    public static String m2722k0(String str) {
        Comparable comparable;
        String strSubstring;
        AbstractC2326h.m5099e("<this>", str);
        List listM2704C0 = AbstractC0970d.m2704C0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM2704C0) {
            if (!AbstractC0978l.m2727p0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1448n.m3547Y(arrayList));
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!AbstractC0836a.m2469P(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM2704C0.size();
        int iM3543U = AbstractC1447m.m3543U(listM2704C0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM2704C0) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                AbstractC1447m.m3546X();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i7 == 0 || i7 == iM3543U) && AbstractC0978l.m2727p0(str3)) {
                strSubstring = null;
            } else {
                AbstractC2326h.m5099e("<this>", str3);
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(AbstractC2233g0.m4894a("Requested character count ", iIntValue, " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                AbstractC2326h.m5098d("substring(...)", strSubstring);
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i7 = i9;
        }
        StringBuilder sb = new StringBuilder(length3);
        AbstractC1446l.m3533g0(arrayList3, sb, "\n", HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, "...", null);
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }

    /* renamed from: l0 */
    public static String m2723l0(String str) {
        AbstractC2326h.m5099e("<this>", str);
        if (AbstractC0978l.m2727p0("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listM2704C0 = AbstractC0970d.m2704C0(str);
        int length = str.length();
        listM2704C0.size();
        int iM3543U = AbstractC1447m.m3543U(listM2704C0);
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listM2704C0) {
            int i8 = i7 + 1;
            String strSubstring = null;
            if (i7 < 0) {
                AbstractC1447m.m3546X();
                throw null;
            }
            String str2 = (String) obj;
            if ((i7 != 0 && i7 != iM3543U) || !AbstractC0978l.m2727p0(str2)) {
                int length2 = str2.length();
                int i9 = 0;
                while (true) {
                    if (i9 >= length2) {
                        i9 = -1;
                        break;
                    }
                    if (!AbstractC0836a.m2469P(str2.charAt(i9))) {
                        break;
                    }
                    i9++;
                }
                if (i9 != -1 && AbstractC0978l.m2730s0(str2, "|", i9, false)) {
                    strSubstring = str2.substring("|".length() + i9);
                    AbstractC2326h.m5098d("substring(...)", strSubstring);
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i7 = i8;
        }
        StringBuilder sb = new StringBuilder(length);
        AbstractC1446l.m3533g0(arrayList, sb, "\n", HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, "...", null);
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }
}
