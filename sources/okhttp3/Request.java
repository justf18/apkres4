package okhttp3;

import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import p063h6.AbstractC0978l;
import p093l5.C1381d;
import p101m5.AbstractC1447m;
import p101m5.AbstractC1457w;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Request {
    private final RequestBody body;
    private final Headers headers;
    private CacheControl lazyCacheControl;
    private final String method;
    private final Map<Class<?>, Object> tags;
    private final HttpUrl url;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class Builder {
        private RequestBody body;
        private Headers.Builder headers;
        private String method;
        private Map<Class<?>, Object> tags;
        private HttpUrl url;

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public static /* synthetic */ Builder delete$default(Builder builder, RequestBody requestBody, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((i7 & 1) != 0) {
                requestBody = Util.EMPTY_REQUEST;
            }
            return builder.delete(requestBody);
        }

        public Builder addHeader(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            this.headers.add(str, str2);
            return this;
        }

        public Request build() {
            HttpUrl httpUrl = this.url;
            if (httpUrl != null) {
                return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
            }
            throw new IllegalStateException("url == null");
        }

        public Builder cacheControl(CacheControl cacheControl) {
            AbstractC2326h.m5099e("cacheControl", cacheControl);
            String string = cacheControl.toString();
            return string.length() == 0 ? removeHeader("Cache-Control") : header("Cache-Control", string);
        }

        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        public Builder get() {
            return method("GET", null);
        }

        public final RequestBody getBody$okhttp() {
            return this.body;
        }

        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        public final String getMethod$okhttp() {
            return this.method;
        }

        public final Map<Class<?>, Object> getTags$okhttp() {
            return this.tags;
        }

        public final HttpUrl getUrl$okhttp() {
            return this.url;
        }

        public Builder head() {
            return method("HEAD", null);
        }

        public Builder header(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            this.headers.set(str, str2);
            return this;
        }

        public Builder headers(Headers headers) {
            AbstractC2326h.m5099e("headers", headers);
            this.headers = headers.newBuilder();
            return this;
        }

        public Builder method(String str, RequestBody requestBody) {
            AbstractC2326h.m5099e("method", str);
            if (str.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (requestBody == null) {
                if (HttpMethod.requiresRequestBody(str)) {
                    throw new IllegalArgumentException(AbstractC2233g0.m4895b("method ", str, " must have a request body.").toString());
                }
            } else if (!HttpMethod.permitsRequestBody(str)) {
                throw new IllegalArgumentException(AbstractC2233g0.m4895b("method ", str, " must not have a request body.").toString());
            }
            this.method = str;
            this.body = requestBody;
            return this;
        }

        public Builder patch(RequestBody requestBody) {
            AbstractC2326h.m5099e("body", requestBody);
            return method("PATCH", requestBody);
        }

        public Builder post(RequestBody requestBody) {
            AbstractC2326h.m5099e("body", requestBody);
            return method("POST", requestBody);
        }

        public Builder put(RequestBody requestBody) {
            AbstractC2326h.m5099e("body", requestBody);
            return method("PUT", requestBody);
        }

        public Builder removeHeader(String str) {
            AbstractC2326h.m5099e("name", str);
            this.headers.removeAll(str);
            return this;
        }

        public final void setBody$okhttp(RequestBody requestBody) {
            this.body = requestBody;
        }

        public final void setHeaders$okhttp(Headers.Builder builder) {
            AbstractC2326h.m5099e("<set-?>", builder);
            this.headers = builder;
        }

        public final void setMethod$okhttp(String str) {
            AbstractC2326h.m5099e("<set-?>", str);
            this.method = str;
        }

        public final void setTags$okhttp(Map<Class<?>, Object> map) {
            AbstractC2326h.m5099e("<set-?>", map);
            this.tags = map;
        }

        public final void setUrl$okhttp(HttpUrl httpUrl) {
            this.url = httpUrl;
        }

        public Builder tag(Object obj) {
            return tag(Object.class, obj);
        }

        public Builder url(HttpUrl httpUrl) {
            AbstractC2326h.m5099e("url", httpUrl);
            this.url = httpUrl;
            return this;
        }

        public Builder delete(RequestBody requestBody) {
            return method("DELETE", requestBody);
        }

        public <T> Builder tag(Class<? super T> cls, T t6) {
            AbstractC2326h.m5099e("type", cls);
            if (t6 == null) {
                this.tags.remove(cls);
                return this;
            }
            if (this.tags.isEmpty()) {
                this.tags = new LinkedHashMap();
            }
            Map<Class<?>, Object> map = this.tags;
            T tCast = cls.cast(t6);
            AbstractC2326h.m5096b(tCast);
            map.put(cls, tCast);
            return this;
        }

        public Builder url(String str) {
            AbstractC2326h.m5099e("url", str);
            if (AbstractC0978l.m2731t0(str, "ws:", true)) {
                String strSubstring = str.substring(3);
                AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring);
                str = "http:".concat(strSubstring);
            } else if (AbstractC0978l.m2731t0(str, "wss:", true)) {
                String strSubstring2 = str.substring(4);
                AbstractC2326h.m5098d("this as java.lang.String).substring(startIndex)", strSubstring2);
                str = "https:".concat(strSubstring2);
            }
            return url(HttpUrl.Companion.get(str));
        }

        public Builder(Request request) {
            LinkedHashMap linkedHashMapM3552W;
            AbstractC2326h.m5099e("request", request);
            this.tags = new LinkedHashMap();
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            if (request.getTags$okhttp().isEmpty()) {
                linkedHashMapM3552W = new LinkedHashMap();
            } else {
                linkedHashMapM3552W = AbstractC1457w.m3552W(request.getTags$okhttp());
            }
            this.tags = linkedHashMapM3552W;
            this.headers = request.headers().newBuilder();
        }

        public Builder url(URL url) {
            AbstractC2326h.m5099e("url", url);
            HttpUrl.Companion companion = HttpUrl.Companion;
            String string = url.toString();
            AbstractC2326h.m5098d("url.toString()", string);
            return url(companion.get(string));
        }
    }

    public Request(HttpUrl httpUrl, String str, Headers headers, RequestBody requestBody, Map<Class<?>, ? extends Object> map) {
        AbstractC2326h.m5099e("url", httpUrl);
        AbstractC2326h.m5099e("method", str);
        AbstractC2326h.m5099e("headers", headers);
        AbstractC2326h.m5099e("tags", map);
        this.url = httpUrl;
        this.method = str;
        this.headers = headers;
        this.body = requestBody;
        this.tags = map;
    }

    /* renamed from: -deprecated_body, reason: not valid java name */
    public final RequestBody m5236deprecated_body() {
        return this.body;
    }

    /* renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m5237deprecated_cacheControl() {
        return cacheControl();
    }

    /* renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m5238deprecated_headers() {
        return this.headers;
    }

    /* renamed from: -deprecated_method, reason: not valid java name */
    public final String m5239deprecated_method() {
        return this.method;
    }

    /* renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m5240deprecated_url() {
        return this.url;
    }

    public final RequestBody body() {
        return this.body;
    }

    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.Companion.parse(this.headers);
        this.lazyCacheControl = cacheControl2;
        return cacheControl2;
    }

    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    public final String header(String str) {
        AbstractC2326h.m5099e("name", str);
        return this.headers.get(str);
    }

    public final Headers headers() {
        return this.headers;
    }

    public final boolean isHttps() {
        return this.url.isHttps();
    }

    public final String method() {
        return this.method;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final Object tag() {
        return tag(Object.class);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.url);
        if (this.headers.size() != 0) {
            sb.append(", headers=[");
            int i7 = 0;
            for (C1381d c1381d : this.headers) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    AbstractC1447m.m3546X();
                    throw null;
                }
                C1381d c1381d2 = c1381d;
                String str = (String) c1381d2.f6598c;
                String str2 = (String) c1381d2.f6599d;
                if (i7 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i7 = i8;
            }
            sb.append(']');
        }
        if (!this.tags.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }

    public final HttpUrl url() {
        return this.url;
    }

    public final List<String> headers(String str) {
        AbstractC2326h.m5099e("name", str);
        return this.headers.values(str);
    }

    public final <T> T tag(Class<? extends T> cls) {
        AbstractC2326h.m5099e("type", cls);
        return cls.cast(this.tags.get(cls));
    }
}
