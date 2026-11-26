package androidx.compose.p008ui.platform;

import android.graphics.RenderNode;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.view.contentcapture.ContentCaptureSession;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.u1 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0193u1 {
    /* renamed from: g */
    public static /* synthetic */ RenderNode m637g() {
        return new RenderNode("Compose");
    }

    /* renamed from: h */
    public static /* bridge */ /* synthetic */ ColorStateListDrawable m638h(Drawable drawable) {
        return (ColorStateListDrawable) drawable;
    }

    /* renamed from: k */
    public static /* bridge */ /* synthetic */ ContentCaptureSession m641k(Object obj) {
        return (ContentCaptureSession) obj;
    }

    /* renamed from: u */
    public static /* bridge */ /* synthetic */ boolean m651u(Drawable drawable) {
        return drawable instanceof ColorStateListDrawable;
    }
}
