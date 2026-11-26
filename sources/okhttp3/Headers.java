package okhttp3;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p007a6.InterfaceC0051a;
import p010b0.C0410b;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p093l5.C1381d;
import p101m5.AbstractC1444j;
import p101m5.C1454t;
import p121p1.AbstractC1593j;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Headers implements Iterable<C1381d>, InterfaceC0051a {
    public static final Companion Companion = new Companion(null);
    private final String[] namesAndValues;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Builder {
        private final List<String> namesAndValues = new ArrayList(20);

        public final Builder add(String str) {
            AbstractC2326h.m5099e("line", str);
            int iM2720y0 = AbstractC0970d.m2720y0(str, ':', 0, 6);
            if (iM2720y0 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(str).toString());
            }
            String strSubstring = str.substring(0, iM2720y0);
            AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            String string = AbstractC0970d.m2715N0(strSubstring).toString();
            String strSubstring2 = str.substring(iM2720y0 + 1);
            AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring2);
            add(string, strSubstring2);
            return this;
        }

        public final Builder addAll(Headers headers) {
            AbstractC2326h.m5099e("headers", headers);
            int size = headers.size();
            for (int i7 = 0; i7 < size; i7++) {
                addLenient$okhttp(headers.name(i7), headers.value(i7));
            }
            return this;
        }

        public final Builder addLenient$okhttp(String str) {
            AbstractC2326h.m5099e("line", str);
            int iM2720y0 = AbstractC0970d.m2720y0(str, ':', 1, 4);
            if (iM2720y0 != -1) {
                String strSubstring = str.substring(0, iM2720y0);
                AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                String strSubstring2 = str.substring(iM2720y0 + 1);
                AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring2);
                addLenient$okhttp(strSubstring, strSubstring2);
                return this;
            }
            if (str.charAt(0) != ':') {
                addLenient$okhttp(HttpUrl.FRAGMENT_ENCODE_SET, str);
                return this;
            }
            String strSubstring3 = str.substring(1);
            AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring3);
            addLenient$okhttp(HttpUrl.FRAGMENT_ENCODE_SET, strSubstring3);
            return this;
        }

        public final Builder addUnsafeNonAscii(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            Headers.Companion.checkName(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Headers build() {
            return new Headers((String[]) this.namesAndValues.toArray(new String[0]), null);
        }

        public final String get(String str) {
            AbstractC2326h.m5099e("name", str);
            int size = this.namesAndValues.size() - 2;
            int iM3752E = AbstractC1593j.m3752E(size, 0, -2);
            if (iM3752E > size) {
                return null;
            }
            while (!str.equalsIgnoreCase(this.namesAndValues.get(size))) {
                if (size == iM3752E) {
                    return null;
                }
                size -= 2;
            }
            return this.namesAndValues.get(size + 1);
        }

        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        public final Builder removeAll(String str) {
            AbstractC2326h.m5099e("name", str);
            int i7 = 0;
            while (i7 < this.namesAndValues.size()) {
                if (str.equalsIgnoreCase(this.namesAndValues.get(i7))) {
                    this.namesAndValues.remove(i7);
                    this.namesAndValues.remove(i7);
                    i7 -= 2;
                }
                i7 += 2;
            }
            return this;
        }

        public final Builder set(String str, Date date) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", date);
            set(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @IgnoreJRERequirement
        public final Builder set(String str, Instant instant) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", instant);
            return set(str, new Date(instant.toEpochMilli()));
        }

        public final Builder set(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            removeAll(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Builder add(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Builder add(String str, Date date) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", date);
            add(str, DatesKt.toHttpDateString(date));
            return this;
        }

        public final Builder addLenient$okhttp(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            this.namesAndValues.add(str);
            this.namesAndValues.add(AbstractC0970d.m2715N0(str2).toString());
            return this;
        }

        @IgnoreJRERequirement
        public final Builder add(String str, Instant instant) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", instant);
            add(str, new Date(instant.toEpochMilli()));
            return this;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkName(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = str.charAt(i7);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i7), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkValue(String str, String str2) {
            int length = str.length();
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = str.charAt(i7);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i7), str2));
                    sb.append(Util.isSensitiveHeader(str2) ? HttpUrl.FRAGMENT_ENCODE_SET : ": ".concat(str));
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iM3752E = AbstractC1593j.m3752E(length, 0, -2);
            if (iM3752E > length) {
                return null;
            }
            while (!AbstractC0978l.m2726o0(str, strArr[length])) {
                if (length == iM3752E) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        /* renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m5174deprecated_of(String... strArr) {
            AbstractC2326h.m5099e("namesAndValues", strArr);
            return m3679of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* renamed from: of */
        public final Headers m3679of(String... strArr) {
            AbstractC2326h.m5099e("namesAndValues", strArr);
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                String str = strArr2[i8];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr2[i8] = AbstractC0970d.m2715N0(str).toString();
            }
            int iM3752E = AbstractC1593j.m3752E(0, strArr2.length - 1, 2);
            if (iM3752E >= 0) {
                while (true) {
                    String str2 = strArr2[i7];
                    String str3 = strArr2[i7 + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i7 == iM3752E) {
                        break;
                    }
                    i7 += 2;
                }
            }
            return new Headers(strArr2, null);
        }

        private Companion() {
        }

        /* renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m5173deprecated_of(Map<String, String> map) {
            AbstractC2326h.m5099e("headers", map);
            return m3678of(map);
        }

        /* renamed from: of */
        public final Headers m3678of(Map<String, String> map) {
            AbstractC2326h.m5099e("<this>", map);
            String[] strArr = new String[map.size() * 2];
            int i7 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = AbstractC0970d.m2715N0(key).toString();
                String string2 = AbstractC0970d.m2715N0(value).toString();
                checkName(string);
                checkValue(string2, string);
                strArr[i7] = string;
                strArr[i7 + 1] = string2;
                i7 += 2;
            }
            return new Headers(strArr, null);
        }
    }

    public /* synthetic */ Headers(String[] strArr, AbstractC2323e abstractC2323e) {
        this(strArr);
    }

    /* renamed from: of */
    public static final Headers m3676of(Map<String, String> map) {
        return Companion.m3678of(map);
    }

    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m5172deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = strArr.length * 2;
        for (int i7 = 0; i7 < strArr.length; i7++) {
            length += this.namesAndValues[i7].length();
        }
        return length;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    public final String get(String str) {
        AbstractC2326h.m5099e("name", str);
        return Companion.get(this.namesAndValues, str);
    }

    public final Date getDate(String str) {
        AbstractC2326h.m5099e("name", str);
        String str2 = get(str);
        if (str2 != null) {
            return DatesKt.toHttpDateOrNull(str2);
        }
        return null;
    }

    @IgnoreJRERequirement
    public final Instant getInstant(String str) {
        AbstractC2326h.m5099e("name", str);
        Date date = getDate(str);
        if (date != null) {
            return date.toInstant();
        }
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @Override // java.lang.Iterable
    public Iterator<C1381d> iterator() {
        int size = size();
        C1381d[] c1381dArr = new C1381d[size];
        for (int i7 = 0; i7 < size; i7++) {
            c1381dArr[i7] = new C1381d(name(i7), value(i7));
        }
        return new C0410b(c1381dArr);
    }

    public final String name(int i7) {
        return this.namesAndValues[i7 * 2];
    }

    public final Set<String> names() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        AbstractC2326h.m5098d("CASE_INSENSITIVE_ORDER", comparator);
        TreeSet treeSet = new TreeSet(comparator);
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            treeSet.add(name(i7));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        AbstractC2326h.m5098d("unmodifiableSet(result)", setUnmodifiableSet);
        return setUnmodifiableSet;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        List<String> namesAndValues$okhttp = builder.getNamesAndValues$okhttp();
        String[] strArr = this.namesAndValues;
        AbstractC2326h.m5099e("<this>", namesAndValues$okhttp);
        AbstractC2326h.m5099e("elements", strArr);
        namesAndValues$okhttp.addAll(AbstractC1444j.m3469U(strArr));
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    public final Map<String, List<String>> toMultimap() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        AbstractC2326h.m5098d("CASE_INSENSITIVE_ORDER", comparator);
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            String strName = name(i7);
            Locale locale = Locale.US;
            AbstractC2326h.m5098d("US", locale);
            String lowerCase = strName.toLowerCase(locale);
            AbstractC2326h.m5098d("this as java.lang.String).toLowerCase(locale)", lowerCase);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i7));
        }
        return treeMap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            String strName = name(i7);
            String strValue = value(i7);
            sb.append(strName);
            sb.append(": ");
            if (Util.isSensitiveHeader(strName)) {
                strValue = "██";
            }
            sb.append(strValue);
            sb.append("\n");
        }
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }

    public final String value(int i7) {
        return this.namesAndValues[(i7 * 2) + 1];
    }

    public final List<String> values(String str) {
        AbstractC2326h.m5099e("name", str);
        int size = size();
        ArrayList arrayList = null;
        for (int i7 = 0; i7 < size; i7++) {
            if (str.equalsIgnoreCase(name(i7))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i7));
            }
        }
        if (arrayList == null) {
            return C1454t.f6719c;
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        AbstractC2326h.m5098d("{\n      Collections.unmodifiableList(result)\n    }", listUnmodifiableList);
        return listUnmodifiableList;
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    /* renamed from: of */
    public static final Headers m3677of(String... strArr) {
        return Companion.m3679of(strArr);
    }
}
