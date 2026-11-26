package okhttp3;

import p140r6.C1823n;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i7, String str) {
        AbstractC2326h.m5099e("webSocket", webSocket);
        AbstractC2326h.m5099e("reason", str);
    }

    public void onClosing(WebSocket webSocket, int i7, String str) {
        AbstractC2326h.m5099e("webSocket", webSocket);
        AbstractC2326h.m5099e("reason", str);
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        AbstractC2326h.m5099e("webSocket", webSocket);
        AbstractC2326h.m5099e("t", th);
    }

    public void onMessage(WebSocket webSocket, String str) {
        AbstractC2326h.m5099e("webSocket", webSocket);
        AbstractC2326h.m5099e("text", str);
    }

    public void onOpen(WebSocket webSocket, Response response) {
        AbstractC2326h.m5099e("webSocket", webSocket);
        AbstractC2326h.m5099e("response", response);
    }

    public void onMessage(WebSocket webSocket, C1823n c1823n) {
        AbstractC2326h.m5099e("webSocket", webSocket);
        AbstractC2326h.m5099e("bytes", c1823n);
    }
}
