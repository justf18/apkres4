package p151t2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.t0 */
/* loaded from: classes.dex */
public abstract class AbstractC1927t0 {
    /* renamed from: a */
    public static View.AccessibilityDelegate m4431a(View view) {
        return view.getAccessibilityDelegate();
    }

    /* renamed from: b */
    public static ContentCaptureSession m4432b(View view) {
        return view.getContentCaptureSession();
    }

    /* renamed from: c */
    public static List<Rect> m4433c(View view) {
        return view.getSystemGestureExclusionRects();
    }

    /* renamed from: d */
    public static void m4434d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i7, int i8) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i7, i8);
    }

    /* renamed from: e */
    public static void m4435e(View view, ContentCaptureSession contentCaptureSession) {
        view.setContentCaptureSession(contentCaptureSession);
    }

    /* renamed from: f */
    public static void m4436f(View view, List<Rect> list) {
        view.setSystemGestureExclusionRects(list);
    }
}
