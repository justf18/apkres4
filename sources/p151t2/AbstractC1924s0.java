package p151t2;

import android.view.View;
import android.view.autofill.AutofillId;
import com.sekolah.cbt.R;
import java.util.Objects;
import p126q.C1673t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.s0 */
/* loaded from: classes.dex */
public abstract class AbstractC1924s0 {
    /* renamed from: a */
    public static void m4409a(View view, InterfaceC1939x0 interfaceC1939x0) {
        C1673t c1673t = (C1673t) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c1673t == null) {
            c1673t = new C1673t(0);
            view.setTag(R.id.tag_unhandled_key_listeners, c1673t);
        }
        Objects.requireNonNull(interfaceC1939x0);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC1921r0 = new ViewOnUnhandledKeyEventListenerC1921r0();
        c1673t.put(interfaceC1939x0, viewOnUnhandledKeyEventListenerC1921r0);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC1921r0);
    }

    /* renamed from: b */
    public static CharSequence m4410b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* renamed from: c */
    public static boolean m4411c(View view) {
        return view.isAccessibilityHeading();
    }

    /* renamed from: d */
    public static boolean m4412d(View view) {
        return view.isScreenReaderFocusable();
    }

    /* renamed from: e */
    public static void m4413e(View view, InterfaceC1939x0 interfaceC1939x0) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C1673t c1673t = (C1673t) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c1673t == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c1673t.get(interfaceC1939x0)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    /* renamed from: f */
    public static <T> T m4414f(View view, int i7) {
        return (T) view.requireViewById(i7);
    }

    /* renamed from: g */
    public static void m4415g(View view, boolean z6) {
        view.setAccessibilityHeading(z6);
    }

    /* renamed from: h */
    public static void m4416h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* renamed from: i */
    public static void m4417i(View view, AutofillId autofillId) {
        view.setAutofillId(autofillId);
    }

    /* renamed from: j */
    public static void m4418j(View view, boolean z6) {
        view.setScreenReaderFocusable(z6);
    }
}
