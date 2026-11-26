package androidx.compose.p008ui.platform;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p042f1.AbstractC0805e;
import p042f1.C0801a;
import p042f1.C0810j;
import p042f1.C0813m;
import p058h1.C0894b;
import p121p1.AbstractC1593j;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.e0 */
/* loaded from: classes.dex */
public final class C0125e0 {

    /* renamed from: a */
    public static final C0125e0 f757a = new C0125e0();

    /* renamed from: a */
    public static void m384a(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C0810j c0810j;
        InterfaceC2210c interfaceC2210c;
        int i7 = 0;
        while (i7 < longSparseArray.size()) {
            int i8 = i7 + 1;
            long jKeyAt = longSparseArray.keyAt(i7);
            ViewTranslationResponse viewTranslationResponseM439n = AbstractC0147j.m439n(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseM439n != null && (value = viewTranslationResponseM439n.getValue("android:text")) != null && (text = value.getText()) != null) {
                int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.f641Q;
                C0112b2 c0112b2 = (C0112b2) androidComposeViewAccessibilityDelegateCompat.m342v().get(Integer.valueOf((int) jKeyAt));
                if (c0112b2 != null && (c0810j = c0112b2.f736a) != null) {
                    Object obj = c0810j.f5088d.f5080c.get(AbstractC0805e.f5064h);
                    if (obj == null) {
                        obj = null;
                    }
                    C0801a c0801a = (C0801a) obj;
                    if (c0801a != null && (interfaceC2210c = (InterfaceC2210c) c0801a.f5054b) != null) {
                    }
                }
            }
            i7 = i8;
        }
    }

    /* renamed from: b */
    public final void m385b(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C0810j c0810j;
        for (long j7 : jArr) {
            int[] iArr2 = AndroidComposeViewAccessibilityDelegateCompat.f641Q;
            C0112b2 c0112b2 = (C0112b2) androidComposeViewAccessibilityDelegateCompat.m342v().get(Integer.valueOf((int) j7));
            if (c0112b2 != null && (c0810j = c0112b2.f736a) != null) {
                AbstractC0147j.m441p();
                ViewTranslationRequest.Builder builderM437l = AbstractC0147j.m437l(androidComposeViewAccessibilityDelegateCompat.f658f.getAutofillId(), c0810j.f5091g);
                Object obj = c0810j.f5088d.f5080c.get(C0813m.f5122s);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String strM3789s = list != null ? AbstractC1593j.m3789s(list, "\n") : null;
                if (strM3789s != null) {
                    builderM437l.setValue("android:text", TranslationRequestValue.forText(new C0894b(strM3789s, null, null, null)));
                    consumer.accept(builderM437l.build());
                }
            }
        }
    }

    /* renamed from: c */
    public final void m386c(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (AbstractC2326h.m5095a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            m384a(androidComposeViewAccessibilityDelegateCompat, longSparseArray);
        } else {
            androidComposeViewAccessibilityDelegateCompat.f658f.post(new RunnableC0120d0(0, androidComposeViewAccessibilityDelegateCompat, longSparseArray));
        }
    }
}
