package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class EventListener {
    public static final Companion Companion = new Companion(null);
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public interface Factory {
        EventListener create(Call call);
    }

    public void cacheConditionalHit(Call call, Response response) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("cachedResponse", response);
    }

    public void cacheHit(Call call, Response response) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("response", response);
    }

    public void cacheMiss(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void callEnd(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void callFailed(Call call, IOException iOException) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("ioe", iOException);
    }

    public void callStart(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void canceled(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("inetSocketAddress", inetSocketAddress);
        AbstractC2326h.m5099e("proxy", proxy);
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("inetSocketAddress", inetSocketAddress);
        AbstractC2326h.m5099e("proxy", proxy);
        AbstractC2326h.m5099e("ioe", iOException);
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("inetSocketAddress", inetSocketAddress);
        AbstractC2326h.m5099e("proxy", proxy);
    }

    public void connectionAcquired(Call call, Connection connection) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("connection", connection);
    }

    public void connectionReleased(Call call, Connection connection) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("connection", connection);
    }

    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("domainName", str);
        AbstractC2326h.m5099e("inetAddressList", list);
    }

    public void dnsStart(Call call, String str) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("domainName", str);
    }

    public void proxySelectEnd(Call call, HttpUrl httpUrl, List<Proxy> list) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("url", httpUrl);
        AbstractC2326h.m5099e("proxies", list);
    }

    public void proxySelectStart(Call call, HttpUrl httpUrl) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("url", httpUrl);
    }

    public void requestBodyEnd(Call call, long j7) {
        AbstractC2326h.m5099e("call", call);
    }

    public void requestBodyStart(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void requestFailed(Call call, IOException iOException) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("ioe", iOException);
    }

    public void requestHeadersEnd(Call call, Request request) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("request", request);
    }

    public void requestHeadersStart(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void responseBodyEnd(Call call, long j7) {
        AbstractC2326h.m5099e("call", call);
    }

    public void responseBodyStart(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void responseFailed(Call call, IOException iOException) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("ioe", iOException);
    }

    public void responseHeadersEnd(Call call, Response response) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("response", response);
    }

    public void responseHeadersStart(Call call) {
        AbstractC2326h.m5099e("call", call);
    }

    public void satisfactionFailure(Call call, Response response) {
        AbstractC2326h.m5099e("call", call);
        AbstractC2326h.m5099e("response", response);
    }

    public void secureConnectEnd(Call call, Handshake handshake) {
        AbstractC2326h.m5099e("call", call);
    }

    public void secureConnectStart(Call call) {
        AbstractC2326h.m5099e("call", call);
    }
}
