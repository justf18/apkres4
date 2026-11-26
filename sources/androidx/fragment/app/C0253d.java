package androidx.fragment.app;

import android.animation.Animator;
import p122p2.InterfaceC1602e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.d */
/* loaded from: classes.dex */
public final class C0253d implements InterfaceC1602e {

    /* renamed from: c */
    public final /* synthetic */ int f1520c;

    /* renamed from: d */
    public final /* synthetic */ Object f1521d;

    public /* synthetic */ C0253d(int i7, Object obj) {
        this.f1520c = i7;
        this.f1521d = obj;
    }

    @Override // p122p2.InterfaceC1602e
    public void onCancel() {
        switch (this.f1520c) {
            case 0:
                ((Animator) this.f1521d).end();
                break;
            default:
                ((C0284s0) this.f1521d).m1006a();
                break;
        }
    }
}
