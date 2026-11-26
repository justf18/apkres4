package okhttp3.internal.p118ws;

import androidx.activity.AbstractC0068h;
import p091l3.C1372i;
import p140r6.C1818i;
import p140r6.C1820k;
import p140r6.C1823n;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class WebSocketProtocol {
    public static final String ACCEPT_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    public static final int B0_FLAG_FIN = 128;
    public static final int B0_FLAG_RSV1 = 64;
    public static final int B0_FLAG_RSV2 = 32;
    public static final int B0_FLAG_RSV3 = 16;
    public static final int B0_MASK_OPCODE = 15;
    public static final int B1_FLAG_MASK = 128;
    public static final int B1_MASK_LENGTH = 127;
    public static final int CLOSE_CLIENT_GOING_AWAY = 1001;
    public static final long CLOSE_MESSAGE_MAX = 123;
    public static final int CLOSE_NO_STATUS_CODE = 1005;
    public static final WebSocketProtocol INSTANCE = new WebSocketProtocol();
    public static final int OPCODE_BINARY = 2;
    public static final int OPCODE_CONTINUATION = 0;
    public static final int OPCODE_CONTROL_CLOSE = 8;
    public static final int OPCODE_CONTROL_PING = 9;
    public static final int OPCODE_CONTROL_PONG = 10;
    public static final int OPCODE_FLAG_CONTROL = 8;
    public static final int OPCODE_TEXT = 1;
    public static final long PAYLOAD_BYTE_MAX = 125;
    public static final int PAYLOAD_LONG = 127;
    public static final int PAYLOAD_SHORT = 126;
    public static final long PAYLOAD_SHORT_MAX = 65535;

    private WebSocketProtocol() {
    }

    public final String acceptHeader(String str) {
        AbstractC2326h.m5099e("key", str);
        C1823n c1823n = C1823n.f7724f;
        return C1372i.m3379e(str.concat(ACCEPT_MAGIC)).mo4119b("SHA-1").mo4118a();
    }

    public final String closeCodeExceptionMessage(int i7) {
        if (i7 < 1000 || i7 >= 5000) {
            return AbstractC0068h.m148h(i7, "Code must be in range [1000,5000): ");
        }
        if ((1004 > i7 || i7 >= 1007) && (1015 > i7 || i7 >= 3000)) {
            return null;
        }
        return AbstractC2233g0.m4894a("Code ", i7, " is reserved and may not be used.");
    }

    public final void toggleMask(C1818i c1818i, byte[] bArr) {
        long j7;
        AbstractC2326h.m5099e("cursor", c1818i);
        AbstractC2326h.m5099e("key", bArr);
        int length = bArr.length;
        int i7 = 0;
        do {
            byte[] bArr2 = c1818i.f7717g;
            int i8 = c1818i.f7718h;
            int i9 = c1818i.f7719i;
            if (bArr2 != null) {
                while (i8 < i9) {
                    int i10 = i7 % length;
                    bArr2[i8] = (byte) (bArr2[i8] ^ bArr[i10]);
                    i8++;
                    i7 = i10 + 1;
                }
            }
            long j8 = c1818i.f7716f;
            C1820k c1820k = c1818i.f7713c;
            AbstractC2326h.m5096b(c1820k);
            if (j8 == c1820k.f7723d) {
                throw new IllegalStateException("no more bytes");
            }
            j7 = c1818i.f7716f;
        } while (c1818i.m4131c(j7 == -1 ? 0L : j7 + (c1818i.f7719i - c1818i.f7718h)) != -1);
    }

    public final void validateCloseCode(int i7) {
        String strCloseCodeExceptionMessage = closeCodeExceptionMessage(i7);
        if (strCloseCodeExceptionMessage == null) {
            return;
        }
        AbstractC2326h.m5096b(strCloseCodeExceptionMessage);
        throw new IllegalArgumentException(strCloseCodeExceptionMessage.toString());
    }
}
