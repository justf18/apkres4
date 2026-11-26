package androidx.compose.p008ui.platform;

import android.os.SystemClock;
import android.view.MotionEvent;
import p093l5.C1386i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.s */
/* loaded from: classes.dex */
public final class C0183s extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ int f890c;

    /* renamed from: d */
    public final /* synthetic */ AndroidComposeView f891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0183s(AndroidComposeView androidComposeView, int i7) {
        super(0);
        this.f890c = i7;
        this.f891d = androidComposeView;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        int actionMasked;
        switch (this.f890c) {
            case 0:
                AndroidComposeView androidComposeView = this.f891d;
                MotionEvent motionEvent = androidComposeView.f620p0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    androidComposeView.f622q0 = SystemClock.uptimeMillis();
                    androidComposeView.post(androidComposeView.f628t0);
                }
                return C1386i.f6605a;
            default:
                return this.f891d.get_viewTreeOwners();
        }
    }
}
