package okhttp3.internal;

import javax.net.ssl.SSLSocket;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Internal {
    public static final Headers.Builder addHeaderLenient(Headers.Builder builder, String str) {
        AbstractC2326h.m5099e("builder", builder);
        AbstractC2326h.m5099e("line", str);
        return builder.addLenient$okhttp(str);
    }

    public static final void applyConnectionSpec(ConnectionSpec connectionSpec, SSLSocket sSLSocket, boolean z6) {
        AbstractC2326h.m5099e("connectionSpec", connectionSpec);
        AbstractC2326h.m5099e("sslSocket", sSLSocket);
        connectionSpec.apply$okhttp(sSLSocket, z6);
    }

    public static final Response cacheGet(Cache cache, Request request) {
        AbstractC2326h.m5099e("cache", cache);
        AbstractC2326h.m5099e("request", request);
        return cache.get$okhttp(request);
    }

    public static final String cookieToString(Cookie cookie, boolean z6) {
        AbstractC2326h.m5099e("cookie", cookie);
        return cookie.toString$okhttp(z6);
    }

    public static final Cookie parseCookie(long j7, HttpUrl httpUrl, String str) {
        AbstractC2326h.m5099e("url", httpUrl);
        AbstractC2326h.m5099e("setCookie", str);
        return Cookie.Companion.parse$okhttp(j7, httpUrl, str);
    }

    public static final Headers.Builder addHeaderLenient(Headers.Builder builder, String str, String str2) {
        AbstractC2326h.m5099e("builder", builder);
        AbstractC2326h.m5099e("name", str);
        AbstractC2326h.m5099e("value", str2);
        return builder.addLenient$okhttp(str, str2);
    }
}
