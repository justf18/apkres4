package androidx.compose.p008ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p042f1.AbstractC0805e;
import p042f1.C0801a;
import p042f1.C0813m;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.n */
/* loaded from: classes.dex */
public final class ViewTranslationCallbackC0163n implements ViewTranslationCallback {
    public final boolean onClearTranslation(View view) {
        InterfaceC2208a interfaceC2208a;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = ((AndroidComposeView) view).f625s;
        androidComposeViewAccessibilityDelegateCompat.f657P = 1;
        Iterator it = androidComposeViewAccessibilityDelegateCompat.m342v().values().iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = ((C0112b2) it.next()).f736a.f5088d.f5080c;
            Object obj = linkedHashMap.get(C0813m.f5123t);
            if (obj == null) {
                obj = null;
            }
            if (obj != null) {
                Object obj2 = linkedHashMap.get(AbstractC0805e.f5066j);
                C0801a c0801a = (C0801a) (obj2 != null ? obj2 : null);
                if (c0801a != null && (interfaceC2208a = (InterfaceC2208a) c0801a.f5054b) != null) {
                }
            }
        }
        return true;
    }

    public final boolean onHideTranslation(View view) {
        InterfaceC2210c interfaceC2210c;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = ((AndroidComposeView) view).f625s;
        androidComposeViewAccessibilityDelegateCompat.f657P = 1;
        Iterator it = androidComposeViewAccessibilityDelegateCompat.m342v().values().iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = ((C0112b2) it.next()).f736a.f5088d.f5080c;
            Object obj = linkedHashMap.get(C0813m.f5123t);
            if (obj == null) {
                obj = null;
            }
            if (AbstractC2326h.m5095a(obj, Boolean.TRUE)) {
                Object obj2 = linkedHashMap.get(AbstractC0805e.f5065i);
                C0801a c0801a = (C0801a) (obj2 != null ? obj2 : null);
                if (c0801a != null && (interfaceC2210c = (InterfaceC2210c) c0801a.f5054b) != null) {
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        InterfaceC2210c interfaceC2210c;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = ((AndroidComposeView) view).f625s;
        androidComposeViewAccessibilityDelegateCompat.f657P = 2;
        Iterator it = androidComposeViewAccessibilityDelegateCompat.m342v().values().iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = ((C0112b2) it.next()).f736a.f5088d.f5080c;
            Object obj = linkedHashMap.get(C0813m.f5123t);
            if (obj == null) {
                obj = null;
            }
            if (AbstractC2326h.m5095a(obj, Boolean.FALSE)) {
                Object obj2 = linkedHashMap.get(AbstractC0805e.f5065i);
                C0801a c0801a = (C0801a) (obj2 != null ? obj2 : null);
                if (c0801a != null && (interfaceC2210c = (InterfaceC2210c) c0801a.f5054b) != null) {
                }
            }
        }
        return true;
    }
}
