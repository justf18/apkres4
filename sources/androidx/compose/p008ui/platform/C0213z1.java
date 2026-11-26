package androidx.compose.p008ui.platform;

import android.view.RenderNode;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.z1 */
/* loaded from: classes.dex */
public final class C0213z1 {

    /* renamed from: a */
    public static final C0213z1 f983a = new C0213z1();

    /* renamed from: a */
    public final int m667a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    /* renamed from: b */
    public final int m668b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    /* renamed from: c */
    public final void m669c(RenderNode renderNode, int i7) {
        renderNode.setAmbientShadowColor(i7);
    }

    /* renamed from: d */
    public final void m670d(RenderNode renderNode, int i7) {
        renderNode.setSpotShadowColor(i7);
    }
}
