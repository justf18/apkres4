package androidx.compose.p008ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.m0 */
/* loaded from: classes.dex */
public final class C0160m0 {

    /* renamed from: a */
    public static final C0160m0 f819a = new C0160m0();

    /* renamed from: a */
    public final void m562a(View view) {
        view.clearViewTranslationCallback();
    }

    /* renamed from: b */
    public final void m563b(View view, ViewTranslationCallback viewTranslationCallback) {
        view.setViewTranslationCallback(viewTranslationCallback);
    }
}
