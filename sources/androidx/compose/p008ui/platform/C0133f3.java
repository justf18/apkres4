package androidx.compose.p008ui.platform;

import android.view.ViewParent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.f3 */
/* loaded from: classes.dex */
public final class C0133f3 {

    /* renamed from: a */
    public static final C0133f3 f774a = new C0133f3();

    /* renamed from: a */
    public final void m419a(AndroidComposeView androidComposeView) {
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }
}
