package okhttp3;

import androidx.activity.AbstractC0068h;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p000a.AbstractC0000a;
import p039e6.C0756b;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p101m5.AbstractC1448n;
import p101m5.C1454t;
import p101m5.C1456v;
import p121p1.AbstractC1593j;
import p140r6.C1820k;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class HttpUrl {
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    public static final String FRAGMENT_ENCODE_SET = "";
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    public static final String QUERY_ENCODE_SET = " \"'<>#";
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    private final String fragment;
    private final String host;
    private final boolean isHttps;
    private final String password;
    private final List<String> pathSegments;
    private final int port;
    private final List<String> queryNamesAndValues;
    private final String scheme;
    private final String url;
    private final String username;
    public static final Companion Companion = new Companion(null);
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Builder {
        public static final Companion Companion = new Companion(null);
        public static final String INVALID_HOST = "Invalid URL host";
        private String encodedFragment;
        private final List<String> encodedPathSegments;
        private List<String> encodedQueryNamesAndValues;
        private String host;
        private String scheme;
        private String encodedUsername = HttpUrl.FRAGMENT_ENCODE_SET;
        private String encodedPassword = HttpUrl.FRAGMENT_ENCODE_SET;
        private int port = -1;

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public static final class Companion {
            public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int parsePort(String str, int i7, int i8) throws NumberFormatException {
                int i9;
                try {
                    i9 = Integer.parseInt(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i7, i8, HttpUrl.FRAGMENT_ENCODE_SET, false, false, false, false, null, 248, null));
                } catch (NumberFormatException unused) {
                }
                if (1 > i9 || i9 >= 65536) {
                    return -1;
                }
                return i9;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int portColonOffset(String str, int i7, int i8) {
                while (i7 < i8) {
                    char cCharAt = str.charAt(i7);
                    if (cCharAt == '[') {
                        do {
                            i7++;
                            if (i7 < i8) {
                            }
                        } while (str.charAt(i7) != ']');
                    } else if (cCharAt == ':') {
                        return i7;
                    }
                    i7++;
                }
                return i8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int schemeDelimiterOffset(String str, int i7, int i8) {
                if (i8 - i7 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i7);
                if ((AbstractC2326h.m5100f(cCharAt, 97) >= 0 && AbstractC2326h.m5100f(cCharAt, 122) <= 0) || (AbstractC2326h.m5100f(cCharAt, 65) >= 0 && AbstractC2326h.m5100f(cCharAt, 90) <= 0)) {
                    while (true) {
                        i7++;
                        if (i7 >= i8) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i7);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i7;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int slashCount(String str, int i7, int i8) {
                int i9 = 0;
                while (i7 < i8) {
                    char cCharAt = str.charAt(i7);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i9++;
                    i7++;
                }
                return i9;
            }

            private Companion() {
            }
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add(HttpUrl.FRAGMENT_ENCODE_SET);
        }

        private final int effectivePort() {
            int i7 = this.port;
            if (i7 != -1) {
                return i7;
            }
            Companion companion = HttpUrl.Companion;
            String str = this.scheme;
            AbstractC2326h.m5096b(str);
            return companion.defaultPort(str);
        }

        private final boolean isDot(String str) {
            return AbstractC2326h.m5095a(str, ".") || AbstractC0978l.m2726o0(str, "%2e");
        }

        private final boolean isDotDot(String str) {
            return AbstractC2326h.m5095a(str, "..") || AbstractC0978l.m2726o0(str, "%2e.") || AbstractC0978l.m2726o0(str, ".%2e") || AbstractC0978l.m2726o0(str, "%2e%2e");
        }

        private final void pop() {
            if (this.encodedPathSegments.remove(r0.size() - 1).length() != 0 || this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add(HttpUrl.FRAGMENT_ENCODE_SET);
            } else {
                this.encodedPathSegments.set(r0.size() - 1, HttpUrl.FRAGMENT_ENCODE_SET);
            }
        }

        private final void push(String str, int i7, int i8, boolean z6, boolean z7) {
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i7, i8, HttpUrl.PATH_SEGMENT_ENCODE_SET, z7, false, false, false, null, 240, null);
            if (isDot(strCanonicalize$okhttp$default)) {
                return;
            }
            if (isDotDot(strCanonicalize$okhttp$default)) {
                pop();
                return;
            }
            if (this.encodedPathSegments.get(r14.size() - 1).length() == 0) {
                this.encodedPathSegments.set(r14.size() - 1, strCanonicalize$okhttp$default);
            } else {
                this.encodedPathSegments.add(strCanonicalize$okhttp$default);
            }
            if (z6) {
                this.encodedPathSegments.add(HttpUrl.FRAGMENT_ENCODE_SET);
            }
        }

        private final void removeAllCanonicalQueryParameters(String str) {
            List<String> list = this.encodedQueryNamesAndValues;
            AbstractC2326h.m5096b(list);
            int size = list.size() - 2;
            int iM3752E = AbstractC1593j.m3752E(size, 0, -2);
            if (iM3752E > size) {
                return;
            }
            while (true) {
                List<String> list2 = this.encodedQueryNamesAndValues;
                AbstractC2326h.m5096b(list2);
                if (AbstractC2326h.m5095a(str, list2.get(size))) {
                    List<String> list3 = this.encodedQueryNamesAndValues;
                    AbstractC2326h.m5096b(list3);
                    list3.remove(size + 1);
                    List<String> list4 = this.encodedQueryNamesAndValues;
                    AbstractC2326h.m5096b(list4);
                    list4.remove(size);
                    List<String> list5 = this.encodedQueryNamesAndValues;
                    AbstractC2326h.m5096b(list5);
                    if (list5.isEmpty()) {
                        this.encodedQueryNamesAndValues = null;
                        return;
                    }
                }
                if (size == iM3752E) {
                    return;
                } else {
                    size -= 2;
                }
            }
        }

        private final void resolvePath(String str, int i7, int i8) {
            if (i7 == i8) {
                return;
            }
            char cCharAt = str.charAt(i7);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add(HttpUrl.FRAGMENT_ENCODE_SET);
                i7++;
            } else {
                List<String> list = this.encodedPathSegments;
                list.set(list.size() - 1, HttpUrl.FRAGMENT_ENCODE_SET);
            }
            int i9 = i7;
            while (i9 < i8) {
                int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i9, i8);
                boolean z6 = iDelimiterOffset < i8;
                String str2 = str;
                push(str2, i9, iDelimiterOffset, z6, true);
                if (z6) {
                    i9 = iDelimiterOffset + 1;
                    str = str2;
                } else {
                    str = str2;
                    i9 = iDelimiterOffset;
                }
            }
        }

        public final Builder addEncodedPathSegment(String str) {
            AbstractC2326h.m5099e("encodedPathSegment", str);
            push(str, 0, str.length(), false, true);
            return this;
        }

        public final Builder addEncodedPathSegments(String str) {
            AbstractC2326h.m5099e("encodedPathSegments", str);
            return addPathSegments(str, true);
        }

        public final Builder addEncodedQueryParameter(String str, String str2) {
            AbstractC2326h.m5099e("encodedName", str);
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            AbstractC2326h.m5096b(list);
            Companion companion = HttpUrl.Companion;
            list.add(Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            AbstractC2326h.m5096b(list2);
            list2.add(str2 != null ? Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null) : null);
            return this;
        }

        public final Builder addPathSegment(String str) {
            AbstractC2326h.m5099e("pathSegment", str);
            push(str, 0, str.length(), false, false);
            return this;
        }

        public final Builder addPathSegments(String str) {
            AbstractC2326h.m5099e("pathSegments", str);
            return addPathSegments(str, false);
        }

        public final Builder addQueryParameter(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            AbstractC2326h.m5096b(list);
            Companion companion = HttpUrl.Companion;
            list.add(Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            AbstractC2326h.m5096b(list2);
            list2.add(str2 != null ? Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null) : null);
            return this;
        }

        public final HttpUrl build() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            Companion companion = HttpUrl.Companion;
            String strPercentDecode$okhttp$default = Companion.percentDecode$okhttp$default(companion, this.encodedUsername, 0, 0, false, 7, null);
            String strPercentDecode$okhttp$default2 = Companion.percentDecode$okhttp$default(companion, this.encodedPassword, 0, 0, false, 7, null);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iEffectivePort = effectivePort();
            List<String> list = this.encodedPathSegments;
            ArrayList arrayList2 = new ArrayList(AbstractC1448n.m3547Y(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Companion.percentDecode$okhttp$default(HttpUrl.Companion, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                arrayList = new ArrayList(AbstractC1448n.m3547Y(list2));
                for (String str3 : list2) {
                    arrayList.add(str3 != null ? Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, 0, 0, true, 3, null) : null);
                }
            } else {
                arrayList = null;
            }
            String str4 = this.encodedFragment;
            return new HttpUrl(str, strPercentDecode$okhttp$default, strPercentDecode$okhttp$default2, str2, iEffectivePort, arrayList2, arrayList, str4 != null ? Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final Builder encodedFragment(String str) {
            this.encodedFragment = str != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET, true, false, false, true, null, 179, null) : null;
            return this;
        }

        public final Builder encodedPassword(String str) {
            AbstractC2326h.m5099e("encodedPassword", str);
            this.encodedPassword = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }

        public final Builder encodedPath(String str) {
            AbstractC2326h.m5099e("encodedPath", str);
            if (!AbstractC0978l.m2731t0(str, "/", false)) {
                throw new IllegalArgumentException("unexpected encodedPath: ".concat(str).toString());
            }
            resolvePath(str, 0, str.length());
            return this;
        }

        public final Builder encodedQuery(String str) {
            Companion companion;
            String strCanonicalize$okhttp$default;
            this.encodedQueryNamesAndValues = (str == null || (strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default((companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 211, null)) == null) ? null : companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
            return this;
        }

        public final Builder encodedUsername(String str) {
            AbstractC2326h.m5099e("encodedUsername", str);
            this.encodedUsername = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }

        public final Builder fragment(String str) {
            this.encodedFragment = str != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET, false, false, false, true, null, 187, null) : null;
            return this;
        }

        public final String getEncodedFragment$okhttp() {
            return this.encodedFragment;
        }

        public final String getEncodedPassword$okhttp() {
            return this.encodedPassword;
        }

        public final List<String> getEncodedPathSegments$okhttp() {
            return this.encodedPathSegments;
        }

        public final List<String> getEncodedQueryNamesAndValues$okhttp() {
            return this.encodedQueryNamesAndValues;
        }

        public final String getEncodedUsername$okhttp() {
            return this.encodedUsername;
        }

        public final String getHost$okhttp() {
            return this.host;
        }

        public final int getPort$okhttp() {
            return this.port;
        }

        public final String getScheme$okhttp() {
            return this.scheme;
        }

        public final Builder host(String str) {
            AbstractC2326h.m5099e("host", str);
            String canonicalHost = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, 0, 0, false, 7, null));
            if (canonicalHost == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.host = canonicalHost;
            return this;
        }

        public final Builder parse$okhttp(HttpUrl httpUrl, String str) throws NumberFormatException {
            int iDelimiterOffset;
            int i7;
            String str2;
            int i8;
            String str3;
            boolean z6;
            char c7;
            int i9;
            int i10;
            char c8;
            int i11;
            String str4 = str;
            AbstractC2326h.m5099e("input", str4);
            int iIndexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(str4, 0, 0, 3, null);
            int iIndexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(str4, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
            Companion companion = Companion;
            int iSchemeDelimiterOffset = companion.schemeDelimiterOffset(str4, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            String str5 = "this as java.lang.String…ing(startIndex, endIndex)";
            boolean z7 = true;
            char c9 = 65535;
            if (iSchemeDelimiterOffset != -1) {
                if (AbstractC0978l.m2730s0(str4, "https:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                    this.scheme = "https";
                    iIndexOfFirstNonAsciiWhitespace$default += 6;
                } else {
                    if (!AbstractC0978l.m2730s0(str4, "http:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                        StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = str4.substring(0, iSchemeDelimiterOffset);
                        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                        sb.append(strSubstring);
                        sb.append('\'');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.scheme = "http";
                    iIndexOfFirstNonAsciiWhitespace$default += 5;
                }
            } else {
                if (httpUrl == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + (str4.length() > 6 ? AbstractC0970d.m2714M0(6, str4).concat("...") : str4));
                }
                this.scheme = httpUrl.scheme();
            }
            int iSlashCount = companion.slashCount(str4, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            char c10 = '?';
            char c11 = '#';
            if (iSlashCount >= 2 || httpUrl == null || !AbstractC2326h.m5095a(httpUrl.scheme(), this.scheme)) {
                int i12 = iIndexOfFirstNonAsciiWhitespace$default + iSlashCount;
                boolean z8 = false;
                boolean z9 = false;
                while (true) {
                    iDelimiterOffset = Util.delimiterOffset(str4, "@/\\?#", i12, iIndexOfLastNonAsciiWhitespace$default);
                    char cCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? str4.charAt(iDelimiterOffset) : c9;
                    if (cCharAt == c9 || cCharAt == c11 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c10) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z8) {
                            i8 = iIndexOfLastNonAsciiWhitespace$default;
                            str3 = str5;
                            z6 = z7;
                            c7 = c9;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.encodedPassword);
                            sb2.append("%40");
                            str4 = str;
                            i9 = iDelimiterOffset;
                            sb2.append(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str4, i12, iDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.encodedPassword = sb2.toString();
                        } else {
                            int iDelimiterOffset2 = Util.delimiterOffset(str4, ':', i12, iDelimiterOffset);
                            Companion companion2 = HttpUrl.Companion;
                            str3 = str5;
                            c7 = c9;
                            i8 = iIndexOfLastNonAsciiWhitespace$default;
                            z6 = z7;
                            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion2, str4, i12, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z9) {
                                strCanonicalize$okhttp$default = this.encodedUsername + "%40" + strCanonicalize$okhttp$default;
                            }
                            this.encodedUsername = strCanonicalize$okhttp$default;
                            if (iDelimiterOffset2 != iDelimiterOffset) {
                                i10 = iDelimiterOffset;
                                this.encodedPassword = Companion.canonicalize$okhttp$default(companion2, str, iDelimiterOffset2 + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z8 = z6;
                            } else {
                                i10 = iDelimiterOffset;
                            }
                            str4 = str;
                            i9 = i10;
                            z9 = z6;
                        }
                        i12 = i9 + 1;
                        c9 = c7;
                        iIndexOfLastNonAsciiWhitespace$default = i8;
                        str5 = str3;
                        z7 = z6;
                        c10 = '?';
                        c11 = '#';
                    }
                }
                i7 = iIndexOfLastNonAsciiWhitespace$default;
                String str6 = str5;
                char c12 = c9;
                Companion companion3 = Companion;
                int iPortColonOffset = companion3.portColonOffset(str4, i12, iDelimiterOffset);
                int i13 = iPortColonOffset + 1;
                if (i13 < iDelimiterOffset) {
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, i12, iPortColonOffset, false, 4, null));
                    int port = companion3.parsePort(str4, i13, iDelimiterOffset);
                    this.port = port;
                    if (port == c12) {
                        StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring2 = str4.substring(i13, iDelimiterOffset);
                        AbstractC2326h.m5098d(str6, strSubstring2);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str6;
                } else {
                    str2 = str6;
                    Companion companion4 = HttpUrl.Companion;
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(companion4, str4, i12, iPortColonOffset, false, 4, null));
                    String str7 = this.scheme;
                    AbstractC2326h.m5096b(str7);
                    this.port = companion4.defaultPort(str7);
                }
                if (this.host == null) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring3 = str4.substring(i12, iPortColonOffset);
                    AbstractC2326h.m5098d(str2, strSubstring3);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
            } else {
                this.encodedUsername = httpUrl.encodedUsername();
                this.encodedPassword = httpUrl.encodedPassword();
                this.host = httpUrl.host();
                this.port = httpUrl.port();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
                if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || str4.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
                i7 = iIndexOfLastNonAsciiWhitespace$default;
            }
            int i14 = i7;
            int iDelimiterOffset3 = Util.delimiterOffset(str4, "?#", iIndexOfFirstNonAsciiWhitespace$default, i14);
            resolvePath(str4, iIndexOfFirstNonAsciiWhitespace$default, iDelimiterOffset3);
            if (iDelimiterOffset3 >= i14 || str4.charAt(iDelimiterOffset3) != '?') {
                c8 = '#';
                i11 = iDelimiterOffset3;
            } else {
                c8 = '#';
                int iDelimiterOffset4 = Util.delimiterOffset(str4, '#', iDelimiterOffset3, i14);
                Companion companion5 = HttpUrl.Companion;
                this.encodedQueryNamesAndValues = companion5.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(companion5, str4, iDelimiterOffset3 + 1, iDelimiterOffset4, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null));
                i11 = iDelimiterOffset4;
            }
            if (i11 < i14 && str4.charAt(i11) == c8) {
                this.encodedFragment = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str4, i11 + 1, i14, HttpUrl.FRAGMENT_ENCODE_SET, true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final Builder password(String str) {
            AbstractC2326h.m5099e("password", str);
            this.encodedPassword = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final Builder port(int i7) {
            if (1 > i7 || i7 >= 65536) {
                throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "unexpected port: ").toString());
            }
            this.port = i7;
            return this;
        }

        public final Builder query(String str) {
            Companion companion;
            String strCanonicalize$okhttp$default;
            this.encodedQueryNamesAndValues = (str == null || (strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default((companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, false, false, true, false, null, 219, null)) == null) ? null : companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
            return this;
        }

        public final Builder reencodeForUri$okhttp() {
            String strReplaceAll;
            String str = this.host;
            if (str != null) {
                Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
                AbstractC2326h.m5098d("compile(...)", patternCompile);
                strReplaceAll = patternCompile.matcher(str).replaceAll(HttpUrl.FRAGMENT_ENCODE_SET);
                AbstractC2326h.m5098d("replaceAll(...)", strReplaceAll);
            } else {
                strReplaceAll = null;
            }
            this.host = strReplaceAll;
            int size = this.encodedPathSegments.size();
            for (int i7 = 0; i7 < size; i7++) {
                List<String> list = this.encodedPathSegments;
                list.set(i7, Companion.canonicalize$okhttp$default(HttpUrl.Companion, list.get(i7), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    String str2 = list2.get(i8);
                    list2.set(i8, str2 != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.encodedFragment;
            this.encodedFragment = str3 != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, str3, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final Builder removeAllEncodedQueryParameters(String str) {
            AbstractC2326h.m5099e("encodedName", str);
            if (this.encodedQueryNamesAndValues == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            return this;
        }

        public final Builder removeAllQueryParameters(String str) {
            AbstractC2326h.m5099e("name", str);
            if (this.encodedQueryNamesAndValues == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            return this;
        }

        public final Builder removePathSegment(int i7) {
            this.encodedPathSegments.remove(i7);
            if (this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add(HttpUrl.FRAGMENT_ENCODE_SET);
            }
            return this;
        }

        public final Builder scheme(String str) {
            AbstractC2326h.m5099e("scheme", str);
            if (str.equalsIgnoreCase("http")) {
                this.scheme = "http";
                return this;
            }
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            this.scheme = "https";
            return this;
        }

        public final void setEncodedFragment$okhttp(String str) {
            this.encodedFragment = str;
        }

        public final void setEncodedPassword$okhttp(String str) {
            AbstractC2326h.m5099e("<set-?>", str);
            this.encodedPassword = str;
        }

        public final Builder setEncodedPathSegment(int i7, String str) {
            AbstractC2326h.m5099e("encodedPathSegment", str);
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, null, 243, null);
            this.encodedPathSegments.set(i7, strCanonicalize$okhttp$default);
            if (isDot(strCanonicalize$okhttp$default) || isDotDot(strCanonicalize$okhttp$default)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(str).toString());
            }
            return this;
        }

        public final void setEncodedQueryNamesAndValues$okhttp(List<String> list) {
            this.encodedQueryNamesAndValues = list;
        }

        public final Builder setEncodedQueryParameter(String str, String str2) {
            AbstractC2326h.m5099e("encodedName", str);
            removeAllEncodedQueryParameters(str);
            addEncodedQueryParameter(str, str2);
            return this;
        }

        public final void setEncodedUsername$okhttp(String str) {
            AbstractC2326h.m5099e("<set-?>", str);
            this.encodedUsername = str;
        }

        public final void setHost$okhttp(String str) {
            this.host = str;
        }

        public final Builder setPathSegment(int i7, String str) {
            AbstractC2326h.m5099e("pathSegment", str);
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, false, false, false, false, null, 251, null);
            if (isDot(strCanonicalize$okhttp$default) || isDotDot(strCanonicalize$okhttp$default)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(str).toString());
            }
            this.encodedPathSegments.set(i7, strCanonicalize$okhttp$default);
            return this;
        }

        public final void setPort$okhttp(int i7) {
            this.port = i7;
        }

        public final Builder setQueryParameter(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            removeAllQueryParameters(str);
            addQueryParameter(str, str2);
            return this;
        }

        public final void setScheme$okhttp(String str) {
            this.scheme = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
                sb.append(this.encodedUsername);
                if (this.encodedPassword.length() > 0) {
                    sb.append(':');
                    sb.append(this.encodedPassword);
                }
                sb.append('@');
            }
            String str2 = this.host;
            if (str2 != null) {
                if (AbstractC0970d.m2717v0(str2, ':')) {
                    sb.append('[');
                    sb.append(this.host);
                    sb.append(']');
                } else {
                    sb.append(this.host);
                }
            }
            if (this.port != -1 || this.scheme != null) {
                int iEffectivePort = effectivePort();
                String str3 = this.scheme;
                if (str3 == null || iEffectivePort != HttpUrl.Companion.defaultPort(str3)) {
                    sb.append(':');
                    sb.append(iEffectivePort);
                }
            }
            Companion companion = HttpUrl.Companion;
            companion.toPathString$okhttp(this.encodedPathSegments, sb);
            if (this.encodedQueryNamesAndValues != null) {
                sb.append('?');
                List<String> list = this.encodedQueryNamesAndValues;
                AbstractC2326h.m5096b(list);
                companion.toQueryString$okhttp(list, sb);
            }
            if (this.encodedFragment != null) {
                sb.append('#');
                sb.append(this.encodedFragment);
            }
            String string = sb.toString();
            AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string);
            return string;
        }

        public final Builder username(String str) {
            AbstractC2326h.m5099e("username", str);
            this.encodedUsername = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        private final Builder addPathSegments(String str, boolean z6) {
            boolean z7;
            Builder builder;
            String str2;
            boolean z8;
            int i7 = 0;
            while (true) {
                int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i7, str.length());
                if (iDelimiterOffset < str.length()) {
                    z7 = true;
                    str2 = str;
                    z8 = z6;
                    builder = this;
                } else {
                    z7 = false;
                    builder = this;
                    str2 = str;
                    z8 = z6;
                }
                builder.push(str2, i7, iDelimiterOffset, z7, z8);
                i7 = iDelimiterOffset + 1;
                if (i7 > str2.length()) {
                    return builder;
                }
                str = str2;
                z6 = z8;
            }
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public static /* synthetic */ String canonicalize$okhttp$default(Companion companion, String str, int i7, int i8, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = 0;
            }
            if ((i9 & 2) != 0) {
                i8 = str.length();
            }
            if ((i9 & 8) != 0) {
                z6 = false;
            }
            if ((i9 & 16) != 0) {
                z7 = false;
            }
            if ((i9 & 32) != 0) {
                z8 = false;
            }
            if ((i9 & 64) != 0) {
                z9 = false;
            }
            if ((i9 & 128) != 0) {
                charset = null;
            }
            return companion.canonicalize$okhttp(str, i7, i8, str2, z6, z7, z8, z9, charset);
        }

        private final boolean isPercentEncoded(String str, int i7, int i8) {
            int i9 = i7 + 2;
            return i9 < i8 && str.charAt(i7) == '%' && Util.parseHexDigit(str.charAt(i7 + 1)) != -1 && Util.parseHexDigit(str.charAt(i9)) != -1;
        }

        public static /* synthetic */ String percentDecode$okhttp$default(Companion companion, String str, int i7, int i8, boolean z6, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = 0;
            }
            if ((i9 & 2) != 0) {
                i8 = str.length();
            }
            if ((i9 & 4) != 0) {
                z6 = false;
            }
            return companion.percentDecode$okhttp(str, i7, i8, z6);
        }

        private final void writeCanonicalized(C1820k c1820k, String str, int i7, int i8, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset) throws EOFException {
            C1820k c1820k2 = null;
            while (i7 < i8) {
                int iCodePointAt = str.codePointAt(i7);
                if (!z6 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z8) {
                        c1820k.m4151S(z6 ? "+" : "%2B");
                    } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z9) || AbstractC0970d.m2717v0(str2, (char) iCodePointAt) || (iCodePointAt == 37 && (!z6 || (z7 && !isPercentEncoded(str, i7, i8)))))) {
                        if (c1820k2 == null) {
                            c1820k2 = new C1820k();
                        }
                        if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                            c1820k2.m4152T(iCodePointAt);
                        } else {
                            c1820k2.m4149Q(str, i7, Character.charCount(iCodePointAt) + i7, charset);
                        }
                        while (!c1820k2.mo4170r()) {
                            byte b6 = c1820k2.readByte();
                            c1820k.m4143K(37);
                            c1820k.m4143K(HttpUrl.HEX_DIGITS[((b6 & 255) >> 4) & 15]);
                            c1820k.m4143K(HttpUrl.HEX_DIGITS[b6 & 15]);
                        }
                    } else {
                        c1820k.m4152T(iCodePointAt);
                    }
                }
                i7 += Character.charCount(iCodePointAt);
            }
        }

        private final void writePercentDecoded(C1820k c1820k, String str, int i7, int i8, boolean z6) {
            int i9;
            while (i7 < i8) {
                int iCodePointAt = str.codePointAt(i7);
                if (iCodePointAt == 37 && (i9 = i7 + 2) < i8) {
                    int hexDigit = Util.parseHexDigit(str.charAt(i7 + 1));
                    int hexDigit2 = Util.parseHexDigit(str.charAt(i9));
                    if (hexDigit == -1 || hexDigit2 == -1) {
                        c1820k.m4152T(iCodePointAt);
                        i7 += Character.charCount(iCodePointAt);
                    } else {
                        c1820k.m4143K((hexDigit << 4) + hexDigit2);
                        i7 = Character.charCount(iCodePointAt) + i9;
                    }
                } else if (iCodePointAt == 43 && z6) {
                    c1820k.m4143K(32);
                    i7++;
                } else {
                    c1820k.m4152T(iCodePointAt);
                    i7 += Character.charCount(iCodePointAt);
                }
            }
        }

        /* renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m5194deprecated_get(String str) {
            AbstractC2326h.m5099e("url", str);
            return get(str);
        }

        /* renamed from: -deprecated_parse, reason: not valid java name */
        public final HttpUrl m5197deprecated_parse(String str) {
            AbstractC2326h.m5099e("url", str);
            return parse(str);
        }

        public final String canonicalize$okhttp(String str, int i7, int i8, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset) throws EOFException {
            AbstractC2326h.m5099e("<this>", str);
            AbstractC2326h.m5099e("encodeSet", str2);
            int iCharCount = i7;
            while (iCharCount < i8) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z9) || AbstractC0970d.m2717v0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z6 || (z7 && !isPercentEncoded(str, iCharCount, i8)))) || (iCodePointAt == 43 && z8)))) {
                    C1820k c1820k = new C1820k();
                    c1820k.m4150R(i7, iCharCount, str);
                    writeCanonicalized(c1820k, str, iCharCount, i8, str2, z6, z7, z8, z9, charset);
                    return c1820k.m4136D();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i7, i8);
            AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            return strSubstring;
        }

        public final int defaultPort(String str) {
            AbstractC2326h.m5099e("scheme", str);
            if (str.equals("http")) {
                return 80;
            }
            return str.equals("https") ? 443 : -1;
        }

        public final HttpUrl get(String str) {
            AbstractC2326h.m5099e("<this>", str);
            return new Builder().parse$okhttp(null, str).build();
        }

        public final HttpUrl parse(String str) {
            AbstractC2326h.m5099e("<this>", str);
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String percentDecode$okhttp(String str, int i7, int i8, boolean z6) {
            AbstractC2326h.m5099e("<this>", str);
            for (int i9 = i7; i9 < i8; i9++) {
                char cCharAt = str.charAt(i9);
                if (cCharAt == '%' || (cCharAt == '+' && z6)) {
                    C1820k c1820k = new C1820k();
                    c1820k.m4150R(i7, i9, str);
                    writePercentDecoded(c1820k, str, i9, i8, z6);
                    return c1820k.m4136D();
                }
            }
            String strSubstring = str.substring(i7, i8);
            AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            return strSubstring;
        }

        public final void toPathString$okhttp(List<String> list, StringBuilder sb) {
            AbstractC2326h.m5099e("<this>", list);
            AbstractC2326h.m5099e("out", sb);
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                sb.append('/');
                sb.append(list.get(i7));
            }
        }

        public final List<String> toQueryNamesAndValues$okhttp(String str) {
            AbstractC2326h.m5099e("<this>", str);
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            while (i7 <= str.length()) {
                int iM2720y0 = AbstractC0970d.m2720y0(str, '&', i7, 4);
                if (iM2720y0 == -1) {
                    iM2720y0 = str.length();
                }
                int iM2720y02 = AbstractC0970d.m2720y0(str, '=', i7, 4);
                if (iM2720y02 == -1 || iM2720y02 > iM2720y0) {
                    String strSubstring = str.substring(i7, iM2720y0);
                    AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i7, iM2720y02);
                    AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring2);
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iM2720y02 + 1, iM2720y0);
                    AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring3);
                    arrayList.add(strSubstring3);
                }
                i7 = iM2720y0 + 1;
            }
            return arrayList;
        }

        public final void toQueryString$okhttp(List<String> list, StringBuilder sb) {
            AbstractC2326h.m5099e("<this>", list);
            AbstractC2326h.m5099e("out", sb);
            C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, list.size()), 2);
            int i7 = c0756bM37t0.f4817c;
            int i8 = c0756bM37t0.f4818d;
            int i9 = c0756bM37t0.f4819e;
            if ((i9 <= 0 || i7 > i8) && (i9 >= 0 || i8 > i7)) {
                return;
            }
            while (true) {
                String str = list.get(i7);
                String str2 = list.get(i7 + 1);
                if (i7 > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (i7 == i8) {
                    return;
                } else {
                    i7 += i9;
                }
            }
        }

        private Companion() {
        }

        /* renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m5196deprecated_get(URL url) {
            AbstractC2326h.m5099e("url", url);
            return get(url);
        }

        public final HttpUrl get(URL url) {
            AbstractC2326h.m5099e("<this>", url);
            String string = url.toString();
            AbstractC2326h.m5098d("toString()", string);
            return parse(string);
        }

        /* renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m5195deprecated_get(URI uri) {
            AbstractC2326h.m5099e("uri", uri);
            return get(uri);
        }

        public final HttpUrl get(URI uri) {
            AbstractC2326h.m5099e("<this>", uri);
            String string = uri.toString();
            AbstractC2326h.m5098d("toString()", string);
            return parse(string);
        }
    }

    public HttpUrl(String str, String str2, String str3, String str4, int i7, List<String> list, List<String> list2, String str5, String str6) {
        AbstractC2326h.m5099e("scheme", str);
        AbstractC2326h.m5099e("username", str2);
        AbstractC2326h.m5099e("password", str3);
        AbstractC2326h.m5099e("host", str4);
        AbstractC2326h.m5099e("pathSegments", list);
        AbstractC2326h.m5099e("url", str6);
        this.scheme = str;
        this.username = str2;
        this.password = str3;
        this.host = str4;
        this.port = i7;
        this.pathSegments = list;
        this.queryNamesAndValues = list2;
        this.fragment = str5;
        this.url = str6;
        this.isHttps = AbstractC2326h.m5095a(str, "https");
    }

    public static final int defaultPort(String str) {
        return Companion.defaultPort(str);
    }

    public static final HttpUrl get(String str) {
        return Companion.get(str);
    }

    public static final HttpUrl parse(String str) {
        return Companion.parse(str);
    }

    /* renamed from: -deprecated_encodedFragment, reason: not valid java name */
    public final String m5175deprecated_encodedFragment() {
        return encodedFragment();
    }

    /* renamed from: -deprecated_encodedPassword, reason: not valid java name */
    public final String m5176deprecated_encodedPassword() {
        return encodedPassword();
    }

    /* renamed from: -deprecated_encodedPath, reason: not valid java name */
    public final String m5177deprecated_encodedPath() {
        return encodedPath();
    }

    /* renamed from: -deprecated_encodedPathSegments, reason: not valid java name */
    public final List<String> m5178deprecated_encodedPathSegments() {
        return encodedPathSegments();
    }

    /* renamed from: -deprecated_encodedQuery, reason: not valid java name */
    public final String m5179deprecated_encodedQuery() {
        return encodedQuery();
    }

    /* renamed from: -deprecated_encodedUsername, reason: not valid java name */
    public final String m5180deprecated_encodedUsername() {
        return encodedUsername();
    }

    /* renamed from: -deprecated_fragment, reason: not valid java name */
    public final String m5181deprecated_fragment() {
        return this.fragment;
    }

    /* renamed from: -deprecated_host, reason: not valid java name */
    public final String m5182deprecated_host() {
        return this.host;
    }

    /* renamed from: -deprecated_password, reason: not valid java name */
    public final String m5183deprecated_password() {
        return this.password;
    }

    /* renamed from: -deprecated_pathSegments, reason: not valid java name */
    public final List<String> m5184deprecated_pathSegments() {
        return this.pathSegments;
    }

    /* renamed from: -deprecated_pathSize, reason: not valid java name */
    public final int m5185deprecated_pathSize() {
        return pathSize();
    }

    /* renamed from: -deprecated_port, reason: not valid java name */
    public final int m5186deprecated_port() {
        return this.port;
    }

    /* renamed from: -deprecated_query, reason: not valid java name */
    public final String m5187deprecated_query() {
        return query();
    }

    /* renamed from: -deprecated_queryParameterNames, reason: not valid java name */
    public final Set<String> m5188deprecated_queryParameterNames() {
        return queryParameterNames();
    }

    /* renamed from: -deprecated_querySize, reason: not valid java name */
    public final int m5189deprecated_querySize() {
        return querySize();
    }

    /* renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m5190deprecated_scheme() {
        return this.scheme;
    }

    /* renamed from: -deprecated_uri, reason: not valid java name */
    public final URI m5191deprecated_uri() {
        return uri();
    }

    /* renamed from: -deprecated_url, reason: not valid java name */
    public final URL m5192deprecated_url() {
        return url();
    }

    /* renamed from: -deprecated_username, reason: not valid java name */
    public final String m5193deprecated_username() {
        return this.username;
    }

    public final String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        String strSubstring = this.url.substring(AbstractC0970d.m2720y0(this.url, '#', 0, 6) + 1);
        AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring);
        return strSubstring;
    }

    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return FRAGMENT_ENCODE_SET;
        }
        String strSubstring = this.url.substring(AbstractC0970d.m2720y0(this.url, ':', this.scheme.length() + 3, 4) + 1, AbstractC0970d.m2720y0(this.url, '@', 0, 6));
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final String encodedPath() {
        int iM2720y0 = AbstractC0970d.m2720y0(this.url, '/', this.scheme.length() + 3, 4);
        String str = this.url;
        String strSubstring = this.url.substring(iM2720y0, Util.delimiterOffset(str, "?#", iM2720y0, str.length()));
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final List<String> encodedPathSegments() {
        int iM2720y0 = AbstractC0970d.m2720y0(this.url, '/', this.scheme.length() + 3, 4);
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, "?#", iM2720y0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iM2720y0 < iDelimiterOffset) {
            int i7 = iM2720y0 + 1;
            int iDelimiterOffset2 = Util.delimiterOffset(this.url, '/', i7, iDelimiterOffset);
            String strSubstring = this.url.substring(i7, iDelimiterOffset2);
            AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            arrayList.add(strSubstring);
            iM2720y0 = iDelimiterOffset2;
        }
        return arrayList;
    }

    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iM2720y0 = AbstractC0970d.m2720y0(this.url, '?', 0, 6) + 1;
        String str = this.url;
        String strSubstring = this.url.substring(iM2720y0, Util.delimiterOffset(str, '#', iM2720y0, str.length()));
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return FRAGMENT_ENCODE_SET;
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String strSubstring = this.url.substring(length, Util.delimiterOffset(str, ":@", length, str.length()));
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && AbstractC2326h.m5095a(((HttpUrl) obj).url, this.url);
    }

    public final String fragment() {
        return this.fragment;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public final String host() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.setScheme$okhttp(this.scheme);
        builder.setEncodedUsername$okhttp(encodedUsername());
        builder.setEncodedPassword$okhttp(encodedPassword());
        builder.setHost$okhttp(this.host);
        builder.setPort$okhttp(this.port != Companion.defaultPort(this.scheme) ? this.port : -1);
        builder.getEncodedPathSegments$okhttp().clear();
        builder.getEncodedPathSegments$okhttp().addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        builder.setEncodedFragment$okhttp(encodedFragment());
        return builder;
    }

    public final String password() {
        return this.password;
    }

    public final List<String> pathSegments() {
        return this.pathSegments;
    }

    public final int pathSize() {
        return this.pathSegments.size();
    }

    public final int port() {
        return this.port;
    }

    public final String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Companion.toQueryString$okhttp(this.queryNamesAndValues, sb);
        return sb.toString();
    }

    public final String queryParameter(String str) {
        AbstractC2326h.m5099e("name", str);
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            return null;
        }
        C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, list.size()), 2);
        int i7 = c0756bM37t0.f4817c;
        int i8 = c0756bM37t0.f4818d;
        int i9 = c0756bM37t0.f4819e;
        if ((i9 <= 0 || i7 > i8) && (i9 >= 0 || i8 > i7)) {
            return null;
        }
        while (!str.equals(this.queryNamesAndValues.get(i7))) {
            if (i7 == i8) {
                return null;
            }
            i7 += i9;
        }
        return this.queryNamesAndValues.get(i7 + 1);
    }

    public final String queryParameterName(int i7) {
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = list.get(i7 * 2);
        AbstractC2326h.m5096b(str);
        return str;
    }

    public final Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) {
            return C1456v.f6721c;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, this.queryNamesAndValues.size()), 2);
        int i7 = c0756bM37t0.f4817c;
        int i8 = c0756bM37t0.f4818d;
        int i9 = c0756bM37t0.f4819e;
        if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
            while (true) {
                String str = this.queryNamesAndValues.get(i7);
                AbstractC2326h.m5096b(str);
                linkedHashSet.add(str);
                if (i7 == i8) {
                    break;
                }
                i7 += i9;
            }
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        AbstractC2326h.m5098d("unmodifiableSet(result)", setUnmodifiableSet);
        return setUnmodifiableSet;
    }

    public final String queryParameterValue(int i7) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get((i7 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public final List<String> queryParameterValues(String str) {
        AbstractC2326h.m5099e("name", str);
        if (this.queryNamesAndValues == null) {
            return C1454t.f6719c;
        }
        ArrayList arrayList = new ArrayList();
        C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, this.queryNamesAndValues.size()), 2);
        int i7 = c0756bM37t0.f4817c;
        int i8 = c0756bM37t0.f4818d;
        int i9 = c0756bM37t0.f4819e;
        if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
            while (true) {
                if (str.equals(this.queryNamesAndValues.get(i7))) {
                    arrayList.add(this.queryNamesAndValues.get(i7 + 1));
                }
                if (i7 == i8) {
                    break;
                }
                i7 += i9;
            }
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        AbstractC2326h.m5098d("unmodifiableList(result)", listUnmodifiableList);
        return listUnmodifiableList;
    }

    public final int querySize() {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public final String redact() {
        Builder builderNewBuilder = newBuilder("/...");
        AbstractC2326h.m5096b(builderNewBuilder);
        return builderNewBuilder.username(FRAGMENT_ENCODE_SET).password(FRAGMENT_ENCODE_SET).build().toString();
    }

    public final HttpUrl resolve(String str) {
        AbstractC2326h.m5099e("link", str);
        Builder builderNewBuilder = newBuilder(str);
        if (builderNewBuilder != null) {
            return builderNewBuilder.build();
        }
        return null;
    }

    public final String scheme() {
        return this.scheme;
    }

    public String toString() {
        return this.url;
    }

    public final String topPrivateDomain() {
        if (Util.canParseAsIpAddress(this.host)) {
            return null;
        }
        return PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }

    public final URI uri() {
        String string = newBuilder().reencodeForUri$okhttp().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e7) {
            try {
                Pattern patternCompile = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                AbstractC2326h.m5098d("compile(...)", patternCompile);
                AbstractC2326h.m5099e("input", string);
                String strReplaceAll = patternCompile.matcher(string).replaceAll(FRAGMENT_ENCODE_SET);
                AbstractC2326h.m5098d("replaceAll(...)", strReplaceAll);
                URI uriCreate = URI.create(strReplaceAll);
                AbstractC2326h.m5098d("{\n      // Unlikely edge…Unexpected!\n      }\n    }", uriCreate);
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e7);
            }
        }
    }

    public final URL url() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e7) {
            throw new RuntimeException(e7);
        }
    }

    public final String username() {
        return this.username;
    }

    public static final HttpUrl get(URI uri) {
        return Companion.get(uri);
    }

    public static final HttpUrl get(URL url) {
        return Companion.get(url);
    }

    public final Builder newBuilder(String str) {
        AbstractC2326h.m5099e("link", str);
        try {
            return new Builder().parse$okhttp(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
