package androidx.compose.p008ui.platform;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.j2 */
/* loaded from: classes.dex */
public final class C0150j2 extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer", view);
        Outline outlineM621b = ((ViewLayer) view).f694g.m621b();
        AbstractC2326h.m5096b(outlineM621b);
        outline.set(outlineM621b);
    }
}
