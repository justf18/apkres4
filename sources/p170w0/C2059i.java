package p170w0;

import java.util.ArrayList;
import p101m5.C1454t;
import p112o0.C1535c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w0.i */
/* loaded from: classes.dex */
public final class C2059i {

    /* renamed from: a */
    public final long f8120a;

    /* renamed from: b */
    public final long f8121b;

    /* renamed from: c */
    public final long f8122c;

    /* renamed from: d */
    public final boolean f8123d;

    /* renamed from: e */
    public final float f8124e;

    /* renamed from: f */
    public final long f8125f;

    /* renamed from: g */
    public final long f8126g;

    /* renamed from: h */
    public final boolean f8127h;

    /* renamed from: i */
    public final int f8128i;

    /* renamed from: j */
    public final long f8129j;

    /* renamed from: k */
    public final ArrayList f8130k;

    /* renamed from: l */
    public final long f8131l;

    /* renamed from: m */
    public C2056f f8132m;

    public C2059i(long j7, long j8, long j9, boolean z6, float f7, long j10, long j11, boolean z7, int i7, ArrayList arrayList, long j12, long j13) {
        this.f8120a = j7;
        this.f8121b = j8;
        this.f8122c = j9;
        this.f8123d = z6;
        this.f8124e = f7;
        this.f8125f = j10;
        this.f8126g = j11;
        this.f8127h = z7;
        this.f8128i = i7;
        this.f8129j = j12;
        int i8 = C1535c.f6905e;
        this.f8132m = new C2056f();
        this.f8130k = arrayList;
        this.f8131l = j13;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) ("PointerId(value=" + this.f8120a + ')'));
        sb.append(", uptimeMillis=");
        sb.append(this.f8121b);
        sb.append(", position=");
        sb.append((Object) C1535c.m3663e(this.f8122c));
        sb.append(", pressed=");
        sb.append(this.f8123d);
        sb.append(", pressure=");
        sb.append(this.f8124e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f8125f);
        sb.append(", previousPosition=");
        sb.append((Object) C1535c.m3663e(this.f8126g));
        sb.append(", previousPressed=");
        sb.append(this.f8127h);
        sb.append(", isConsumed=false, type=");
        this.f8132m.getClass();
        int i7 = this.f8128i;
        sb.append((Object) (i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", historical=");
        Object obj = this.f8130k;
        if (obj == null) {
            obj = C1454t.f6719c;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) C1535c.m3663e(this.f8129j));
        sb.append(')');
        return sb.toString();
    }
}
