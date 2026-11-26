package p129q2;

import android.content.Context;
import java.util.concurrent.Callable;
import p012b2.C0482g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.c */
/* loaded from: classes.dex */
public final class CallableC1697c implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f7307a;

    /* renamed from: b */
    public final /* synthetic */ String f7308b;

    /* renamed from: c */
    public final /* synthetic */ Context f7309c;

    /* renamed from: d */
    public final /* synthetic */ C0482g0 f7310d;

    /* renamed from: e */
    public final /* synthetic */ int f7311e;

    public /* synthetic */ CallableC1697c(String str, Context context, C0482g0 c0482g0, int i7, int i8) {
        this.f7307a = i8;
        this.f7308b = str;
        this.f7309c = context;
        this.f7310d = c0482g0;
        this.f7311e = i7;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7307a) {
            case 0:
                return AbstractC1700f.m3970a(this.f7308b, this.f7309c, this.f7310d, this.f7311e);
            default:
                try {
                    return AbstractC1700f.m3970a(this.f7308b, this.f7309c, this.f7310d, this.f7311e);
                } catch (Throwable unused) {
                    return new C1699e(-3);
                }
        }
    }
}
