package androidx.activity;

import p101m5.C1443i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.y */
/* loaded from: classes.dex */
public final class C0095y implements InterfaceC0063c {

    /* renamed from: c */
    public final AbstractC0078r f192c;

    /* renamed from: d */
    public final /* synthetic */ C0061a0 f193d;

    public C0095y(C0061a0 c0061a0, AbstractC0078r abstractC0078r) {
        AbstractC2326h.m5099e("onBackPressedCallback", abstractC0078r);
        this.f193d = c0061a0;
        this.f192c = abstractC0078r;
    }

    @Override // androidx.activity.InterfaceC0063c
    public final void cancel() {
        C0061a0 c0061a0 = this.f193d;
        C1443i c1443i = c0061a0.f123b;
        AbstractC0078r abstractC0078r = this.f192c;
        c1443i.remove(abstractC0078r);
        if (AbstractC2326h.m5095a(c0061a0.f124c, abstractC0078r)) {
            abstractC0078r.handleOnBackCancelled();
            c0061a0.f124c = null;
        }
        abstractC0078r.removeCancellable(this);
        InterfaceC2208a enabledChangedCallback$activity_release = abstractC0078r.getEnabledChangedCallback$activity_release();
        if (enabledChangedCallback$activity_release != null) {
            enabledChangedCallback$activity_release.invoke();
        }
        abstractC0078r.setEnabledChangedCallback$activity_release(null);
    }
}
