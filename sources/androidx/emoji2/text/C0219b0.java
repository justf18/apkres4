package androidx.emoji2.text;

import java.nio.ByteBuffer;
import p044f3.C0825a;
import p044f3.C0826b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.b0 */
/* loaded from: classes.dex */
public final class C0219b0 {

    /* renamed from: d */
    public static final ThreadLocal f1397d = new ThreadLocal();

    /* renamed from: a */
    public final int f1398a;

    /* renamed from: b */
    public final C0245y f1399b;

    /* renamed from: c */
    public volatile int f1400c = 0;

    public C0219b0(C0245y c0245y, int i7) {
        this.f1399b = c0245y;
        this.f1398a = i7;
    }

    /* renamed from: a */
    public final int m805a(int i7) {
        C0825a c0825aM806b = m806b();
        int iM2439a = c0825aM806b.m2439a(16);
        if (iM2439a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c0825aM806b.f5160d;
        int i8 = iM2439a + c0825aM806b.f5157a;
        return byteBuffer.getInt((i7 * 4) + byteBuffer.getInt(i8) + i8 + 4);
    }

    /* renamed from: b */
    public final C0825a m806b() {
        ThreadLocal threadLocal = f1397d;
        C0825a c0825a = (C0825a) threadLocal.get();
        if (c0825a == null) {
            c0825a = new C0825a();
            threadLocal.set(c0825a);
        }
        C0826b c0826b = (C0826b) this.f1399b.f1463c;
        int iM2439a = c0826b.m2439a(6);
        if (iM2439a != 0) {
            int i7 = iM2439a + c0826b.f5157a;
            int i8 = (this.f1398a * 4) + ((ByteBuffer) c0826b.f5160d).getInt(i7) + i7 + 4;
            int i9 = ((ByteBuffer) c0826b.f5160d).getInt(i8) + i8;
            ByteBuffer byteBuffer = (ByteBuffer) c0826b.f5160d;
            c0825a.f5160d = byteBuffer;
            if (byteBuffer != null) {
                c0825a.f5157a = i9;
                int i10 = i9 - byteBuffer.getInt(i9);
                c0825a.f5158b = i10;
                c0825a.f5159c = ((ByteBuffer) c0825a.f5160d).getShort(i10);
                return c0825a;
            }
            c0825a.f5157a = 0;
            c0825a.f5158b = 0;
            c0825a.f5159c = 0;
        }
        return c0825a;
    }

    public final String toString() {
        int i7;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C0825a c0825aM806b = m806b();
        int iM2439a = c0825aM806b.m2439a(4);
        sb.append(Integer.toHexString(iM2439a != 0 ? ((ByteBuffer) c0825aM806b.f5160d).getInt(iM2439a + c0825aM806b.f5157a) : 0));
        sb.append(", codepoints:");
        C0825a c0825aM806b2 = m806b();
        int iM2439a2 = c0825aM806b2.m2439a(16);
        if (iM2439a2 != 0) {
            int i8 = iM2439a2 + c0825aM806b2.f5157a;
            i7 = ((ByteBuffer) c0825aM806b2.f5160d).getInt(((ByteBuffer) c0825aM806b2.f5160d).getInt(i8) + i8);
        } else {
            i7 = 0;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            sb.append(Integer.toHexString(m805a(i9)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
