package p187z;

import android.os.Looper;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.b */
/* loaded from: classes.dex */
public abstract class AbstractC2217b {

    /* renamed from: a */
    public static final long f9086a;

    /* renamed from: b */
    public static final /* synthetic */ int f9087b = 0;

    static {
        long id;
        AbstractC0836a.m2472S(C2214a.f9084c);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        f9086a = id;
    }
}
