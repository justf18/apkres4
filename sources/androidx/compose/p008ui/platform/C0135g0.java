package androidx.compose.p008ui.platform;

import android.view.accessibility.AccessibilityEvent;
import p093l5.C1386i;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.g0 */
/* loaded from: classes.dex */
public final class C0135g0 extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f776c;

    /* renamed from: d */
    public final /* synthetic */ AndroidComposeViewAccessibilityDelegateCompat f777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0135g0(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i7) {
        super(1);
        this.f776c = i7;
        this.f777d = androidComposeViewAccessibilityDelegateCompat;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        int i7 = this.f776c;
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f777d;
        switch (i7) {
            case 0:
                return Boolean.valueOf(androidComposeViewAccessibilityDelegateCompat.f658f.getParent().requestSendAccessibilityEvent(androidComposeViewAccessibilityDelegateCompat.f658f, (AccessibilityEvent) obj));
            default:
                C0107a2 c0107a2 = (C0107a2) obj;
                int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.f641Q;
                if (c0107a2.f725d.contains(c0107a2)) {
                    androidComposeViewAccessibilityDelegateCompat.f658f.getSnapshotObserver().m1592a(c0107a2, androidComposeViewAccessibilityDelegateCompat.f656O, new C0140h0(c0107a2, androidComposeViewAccessibilityDelegateCompat));
                }
                return C1386i.f6605a;
        }
    }
}
