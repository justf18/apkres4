package p026d1;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d1.b */
/* loaded from: classes.dex */
public abstract class AbstractC0689b {
    /* renamed from: a */
    public static AutofillId m2221a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j7) {
        return contentCaptureSession.newAutofillId(autofillId, j7);
    }

    /* renamed from: b */
    public static ViewStructure m2222b(ContentCaptureSession contentCaptureSession, View view) {
        return contentCaptureSession.newViewStructure(view);
    }

    /* renamed from: c */
    public static ViewStructure m2223c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j7) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, j7);
    }

    /* renamed from: d */
    public static void m2224d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    /* renamed from: e */
    public static void m2225e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
        contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
    }

    /* renamed from: f */
    public static void m2226f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
    }
}
