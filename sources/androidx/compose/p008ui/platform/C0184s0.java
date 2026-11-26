package androidx.compose.p008ui.platform;

import android.content.Context;
import p187z.InterfaceC2289z;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.s0 */
/* loaded from: classes.dex */
public final class C0184s0 implements InterfaceC2289z {

    /* renamed from: a */
    public final /* synthetic */ Context f892a;

    /* renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C0188t0 f893b;

    public C0184s0(Context context, ComponentCallbacks2C0188t0 componentCallbacks2C0188t0) {
        this.f892a = context;
        this.f893b = componentCallbacks2C0188t0;
    }

    @Override // p187z.InterfaceC2289z
    /* renamed from: a */
    public final void mo618a() {
        this.f892a.getApplicationContext().unregisterComponentCallbacks(this.f893b);
    }
}
