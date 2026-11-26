package p125p6;

import java.util.concurrent.TimeUnit;
import p110n6.AbstractC1507a;
import p110n6.AbstractC1528v;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.k */
/* loaded from: classes.dex */
public abstract class AbstractC1651k {

    /* renamed from: a */
    public static final String f7161a;

    /* renamed from: b */
    public static final long f7162b;

    /* renamed from: c */
    public static final int f7163c;

    /* renamed from: d */
    public static final int f7164d;

    /* renamed from: e */
    public static final long f7165e;

    /* renamed from: f */
    public static final C1646f f7166f;

    /* renamed from: g */
    public static final C1649i f7167g;

    /* renamed from: h */
    public static final C1649i f7168h;

    static {
        String property;
        int i7 = AbstractC1528v.f6886a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f7161a = property;
        f7162b = AbstractC1507a.m3620i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i8 = AbstractC1528v.f6886a;
        if (i8 < 2) {
            i8 = 2;
        }
        f7163c = AbstractC1507a.m3621j(i8, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f7164d = AbstractC1507a.m3621j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f7165e = TimeUnit.SECONDS.toNanos(AbstractC1507a.m3620i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f7166f = C1646f.f7155a;
        f7167g = new C1649i(0);
        f7168h = new C1649i(1);
    }
}
