package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p101m5.AbstractC1457w;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Challenge {
    private final Map<String, String> authParams;
    private final String scheme;

    public Challenge(String str, Map<String, String> map) {
        String lowerCase;
        AbstractC2326h.m5099e("scheme", str);
        AbstractC2326h.m5099e("authParams", map);
        this.scheme = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                AbstractC2326h.m5098d("US", locale);
                lowerCase = key.toLowerCase(locale);
                AbstractC2326h.m5098d("this as java.lang.String).toLowerCase(locale)", lowerCase);
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC2326h.m5098d("unmodifiableMap<String?, String>(newAuthParams)", mapUnmodifiableMap);
        this.authParams = mapUnmodifiableMap;
    }

    /* renamed from: -deprecated_authParams, reason: not valid java name */
    public final Map<String, String> m5146deprecated_authParams() {
        return this.authParams;
    }

    /* renamed from: -deprecated_charset, reason: not valid java name */
    public final Charset m5147deprecated_charset() {
        return charset();
    }

    /* renamed from: -deprecated_realm, reason: not valid java name */
    public final String m5148deprecated_realm() {
        return realm();
    }

    /* renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m5149deprecated_scheme() {
        return this.scheme;
    }

    public final Map<String, String> authParams() {
        return this.authParams;
    }

    public final Charset charset() {
        String str = this.authParams.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                AbstractC2326h.m5098d("forName(charset)", charsetForName);
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        AbstractC2326h.m5098d("ISO_8859_1", charset);
        return charset;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return AbstractC2326h.m5095a(challenge.scheme, this.scheme) && AbstractC2326h.m5095a(challenge.authParams, this.authParams);
    }

    public int hashCode() {
        return this.authParams.hashCode() + ((this.scheme.hashCode() + 899) * 31);
    }

    public final String realm() {
        return this.authParams.get("realm");
    }

    public final String scheme() {
        return this.scheme;
    }

    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }

    public final Challenge withCharset(Charset charset) {
        AbstractC2326h.m5099e("charset", charset);
        LinkedHashMap linkedHashMapM3552W = AbstractC1457w.m3552W(this.authParams);
        String strName = charset.name();
        AbstractC2326h.m5098d("charset.name()", strName);
        linkedHashMapM3552W.put("charset", strName);
        return new Challenge(this.scheme, linkedHashMapM3552W);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Challenge(String str, String str2) {
        AbstractC2326h.m5099e("scheme", str);
        AbstractC2326h.m5099e("realm", str2);
        Map mapSingletonMap = Collections.singletonMap("realm", str2);
        AbstractC2326h.m5098d("singletonMap(\"realm\", realm)", mapSingletonMap);
        this(str, (Map<String, String>) mapSingletonMap);
    }
}
