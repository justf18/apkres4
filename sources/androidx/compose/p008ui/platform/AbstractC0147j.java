package androidx.compose.p008ui.platform;

import android.content.ClipData;
import android.view.ContentInfo;
import android.view.autofill.AutofillId;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.j */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0147j {
    /* renamed from: e */
    public static /* synthetic */ ContentInfo.Builder m430e(ClipData clipData, int i7) {
        return new ContentInfo.Builder(clipData, i7);
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ ContentInfo m432g(Object obj) {
        return (ContentInfo) obj;
    }

    /* renamed from: l */
    public static /* synthetic */ ViewTranslationRequest.Builder m437l(AutofillId autofillId, long j7) {
        return new ViewTranslationRequest.Builder(autofillId, j7);
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ ViewTranslationResponse m439n(Object obj) {
        return (ViewTranslationResponse) obj;
    }

    /* renamed from: p */
    public static /* synthetic */ void m441p() {
    }
}
