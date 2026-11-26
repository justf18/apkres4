package p151t2;

import android.view.View;
import android.view.autofill.AutofillId;
import java.util.Collection;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.q0 */
/* loaded from: classes.dex */
public abstract class AbstractC1918q0 {
    /* renamed from: a */
    public static void m4393a(View view, Collection<View> collection, int i7) {
        view.addKeyboardNavigationClusters(collection, i7);
    }

    /* renamed from: b */
    public static AutofillId m4394b(View view) {
        return view.getAutofillId();
    }

    /* renamed from: c */
    public static int m4395c(View view) {
        return view.getImportantForAutofill();
    }

    /* renamed from: d */
    public static int m4396d(View view) {
        return view.getNextClusterForwardId();
    }

    /* renamed from: e */
    public static boolean m4397e(View view) {
        return view.hasExplicitFocusable();
    }

    /* renamed from: f */
    public static boolean m4398f(View view) {
        return view.isFocusedByDefault();
    }

    /* renamed from: g */
    public static boolean m4399g(View view) {
        return view.isImportantForAutofill();
    }

    /* renamed from: h */
    public static boolean m4400h(View view) {
        return view.isKeyboardNavigationCluster();
    }

    /* renamed from: i */
    public static View m4401i(View view, View view2, int i7) {
        return view.keyboardNavigationClusterSearch(view2, i7);
    }

    /* renamed from: j */
    public static boolean m4402j(View view) {
        return view.restoreDefaultFocus();
    }

    /* renamed from: k */
    public static void m4403k(View view, String... strArr) {
        view.setAutofillHints(strArr);
    }

    /* renamed from: l */
    public static void m4404l(View view, boolean z6) {
        view.setFocusedByDefault(z6);
    }

    /* renamed from: m */
    public static void m4405m(View view, int i7) {
        view.setImportantForAutofill(i7);
    }

    /* renamed from: n */
    public static void m4406n(View view, boolean z6) {
        view.setKeyboardNavigationCluster(z6);
    }

    /* renamed from: o */
    public static void m4407o(View view, int i7) {
        view.setNextClusterForwardId(i7);
    }

    /* renamed from: p */
    public static void m4408p(View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }
}
