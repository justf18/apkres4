package androidx.compose.p008ui.platform;

import android.content.ClipboardManager;
import android.content.Context;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.i */
/* loaded from: classes.dex */
public final class C0143i implements InterfaceC0131f1 {

    /* renamed from: a */
    public final ClipboardManager f788a;

    public C0143i(Context context) {
        Object systemService = context.getSystemService("clipboard");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
        this.f788a = (ClipboardManager) systemService;
    }
}
