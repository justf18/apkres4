package okhttp3.internal.http;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import p063h6.AbstractC0967a;
import p091l3.C1372i;
import p140r6.C1820k;
import p140r6.C1823n;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class HttpHeaders {
    private static final C1823n QUOTED_STRING_DELIMITERS;
    private static final C1823n TOKEN_DELIMITERS;

    static {
        C1823n c1823n = C1823n.f7724f;
        QUOTED_STRING_DELIMITERS = C1372i.m3379e("\"\\");
        TOKEN_DELIMITERS = C1372i.m3379e("\t ,=");
    }

    public static final boolean hasBody(Response response) {
        AbstractC2326h.m5099e("response", response);
        return promisesBody(response);
    }

    public static final List<Challenge> parseChallenges(Headers headers, String str) {
        AbstractC2326h.m5099e("<this>", headers);
        AbstractC2326h.m5099e("headerName", str);
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (str.equalsIgnoreCase(headers.name(i7))) {
                C1820k c1820k = new C1820k();
                c1820k.m4151S(headers.value(i7));
                try {
                    readChallengeHeader(c1820k, arrayList);
                } catch (EOFException e7) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e7);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(Response response) {
        AbstractC2326h.m5099e("<this>", response);
        if (AbstractC2326h.m5095a(response.request().method(), "HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && Util.headersContentLength(response) == -1 && !"chunked".equalsIgnoreCase(Response.header$default(response, "Transfer-Encoding", null, 2, null))) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r4 = new java.lang.StringBuilder();
        r4.append(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r5 < 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r5 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        r3 = "=";
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (r5 == 1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        r6 = 0;
        r3 = "=".charAt(0);
        r7 = new char[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r6 >= r5) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        r7[r6] = r3;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        r3 = new java.lang.String(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        r3 = okhttp3.HttpUrl.FRAGMENT_ENCODE_SET;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
    
        throw new java.lang.IllegalArgumentException(("Count 'n' must be non-negative, but was " + r5 + '.').toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f0, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f0, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void readChallengeHeader(p140r6.C1820k r8, java.util.List<okhttp3.Challenge> r9) throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpHeaders.readChallengeHeader(r6.k, java.util.List):void");
    }

    private static final String readQuotedString(C1820k c1820k) throws EOFException {
        if (c1820k.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C1820k c1820k2 = new C1820k();
        while (true) {
            long jM4165m = c1820k.m4165m(QUOTED_STRING_DELIMITERS);
            if (jM4165m == -1) {
                return null;
            }
            if (c1820k.m4161i(jM4165m) == 34) {
                c1820k2.write(c1820k, jM4165m);
                c1820k.readByte();
                return c1820k2.m4136D();
            }
            if (c1820k.f7723d == jM4165m + 1) {
                return null;
            }
            c1820k2.write(c1820k, jM4165m);
            c1820k.readByte();
            c1820k2.write(c1820k, 1L);
        }
    }

    private static final String readToken(C1820k c1820k) {
        long jM4165m = c1820k.m4165m(TOKEN_DELIMITERS);
        if (jM4165m == -1) {
            jM4165m = c1820k.f7723d;
        }
        if (jM4165m != 0) {
            return c1820k.m4177y(jM4165m, AbstractC0967a.f5515a);
        }
        return null;
    }

    public static final void receiveHeaders(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        AbstractC2326h.m5099e("<this>", cookieJar);
        AbstractC2326h.m5099e("url", httpUrl);
        AbstractC2326h.m5099e("headers", headers);
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.Companion.parseAll(httpUrl, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(httpUrl, all);
    }

    private static final boolean skipCommasAndWhitespace(C1820k c1820k) throws EOFException {
        boolean z6 = false;
        while (!c1820k.mo4170r()) {
            byte bM4161i = c1820k.m4161i(0L);
            if (bM4161i == 44) {
                c1820k.readByte();
                z6 = true;
            } else {
                if (bM4161i != 32 && bM4161i != 9) {
                    break;
                }
                c1820k.readByte();
            }
        }
        return z6;
    }

    private static final boolean startsWith(C1820k c1820k, byte b6) {
        return !c1820k.mo4170r() && c1820k.m4161i(0L) == b6;
    }
}
