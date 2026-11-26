package okhttp3.internal.http2;

import androidx.activity.AbstractC0068h;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import p063h6.AbstractC0978l;
import p091l3.C1372i;
import p140r6.C1823n;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Http2 {
    private static final String[] BINARY;
    public static final C1823n CONNECTION_PREFACE;
    private static final String[] FLAGS;
    public static final int FLAG_ACK = 1;
    public static final int FLAG_COMPRESSED = 32;
    public static final int FLAG_END_HEADERS = 4;
    public static final int FLAG_END_PUSH_PROMISE = 4;
    public static final int FLAG_END_STREAM = 1;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_PADDED = 8;
    public static final int FLAG_PRIORITY = 32;
    private static final String[] FRAME_NAMES;
    public static final int INITIAL_MAX_FRAME_SIZE = 16384;
    public static final Http2 INSTANCE = new Http2();
    public static final int TYPE_CONTINUATION = 9;
    public static final int TYPE_DATA = 0;
    public static final int TYPE_GOAWAY = 7;
    public static final int TYPE_HEADERS = 1;
    public static final int TYPE_PING = 6;
    public static final int TYPE_PRIORITY = 2;
    public static final int TYPE_PUSH_PROMISE = 5;
    public static final int TYPE_RST_STREAM = 3;
    public static final int TYPE_SETTINGS = 4;
    public static final int TYPE_WINDOW_UPDATE = 8;

    static {
        C1823n c1823n = C1823n.f7724f;
        CONNECTION_PREFACE = C1372i.m3379e("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        FRAME_NAMES = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        FLAGS = new String[64];
        String[] strArr = new String[256];
        for (int i7 = 0; i7 < 256; i7++) {
            String binaryString = Integer.toBinaryString(i7);
            AbstractC2326h.m5098d("toBinaryString(it)", binaryString);
            String str = Util.format("%8s", binaryString);
            AbstractC2326h.m5099e("<this>", str);
            String strReplace = str.replace(' ', '0');
            AbstractC2326h.m5098d("replace(...)", strReplace);
            strArr[i7] = strReplace;
        }
        BINARY = strArr;
        String[] strArr2 = FLAGS;
        strArr2[0] = HttpUrl.FRAGMENT_ENCODE_SET;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i8 = iArr[0];
        strArr2[i8 | 8] = AbstractC0068h.m152l(new StringBuilder(), strArr2[i8], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i9 = 0; i9 < 3; i9++) {
            int i10 = iArr2[i9];
            int i11 = iArr[0];
            String[] strArr3 = FLAGS;
            int i12 = i11 | i10;
            strArr3[i12] = strArr3[i11] + '|' + strArr3[i10];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i11]);
            sb.append('|');
            strArr3[i12 | 8] = AbstractC0068h.m152l(sb, strArr3[i10], "|PADDED");
        }
        int length = FLAGS.length;
        for (int i13 = 0; i13 < length; i13++) {
            String[] strArr4 = FLAGS;
            if (strArr4[i13] == null) {
                strArr4[i13] = BINARY[i13];
            }
        }
    }

    private Http2() {
    }

    public final String formatFlags(int i7, int i8) {
        String str;
        if (i8 == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (i7 != 2 && i7 != 3) {
            if (i7 == 4 || i7 == 6) {
                return i8 == 1 ? "ACK" : BINARY[i8];
            }
            if (i7 != 7 && i7 != 8) {
                String[] strArr = FLAGS;
                if (i8 < strArr.length) {
                    str = strArr[i8];
                    AbstractC2326h.m5096b(str);
                } else {
                    str = BINARY[i8];
                }
                return (i7 != 5 || (i8 & 4) == 0) ? (i7 != 0 || (i8 & 32) == 0) ? str : AbstractC0978l.m2729r0(str, "PRIORITY", "COMPRESSED") : AbstractC0978l.m2729r0(str, "HEADERS", "PUSH_PROMISE");
            }
        }
        return BINARY[i8];
    }

    public final String formattedType$okhttp(int i7) {
        String[] strArr = FRAME_NAMES;
        return i7 < strArr.length ? strArr[i7] : Util.format("0x%02x", Integer.valueOf(i7));
    }

    public final String frameLog(boolean z6, int i7, int i8, int i9, int i10) {
        return Util.format("%s 0x%08x %5d %-13s %s", z6 ? "<<" : ">>", Integer.valueOf(i7), Integer.valueOf(i8), formattedType$okhttp(i9), formatFlags(i9, i10));
    }
}
