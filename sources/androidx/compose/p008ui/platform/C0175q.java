package androidx.compose.p008ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import androidx.activity.RunnableC0064d;
import p010b0.C0416h;
import p087l.C1318u;
import p093l5.C1386i;
import p104n0.C1487a;
import p121p1.AbstractC1593j;
import p156u0.AbstractC1970a;
import p156u0.C1971b;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.q */
/* loaded from: classes.dex */
public final class C0175q extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f877c;

    /* renamed from: d */
    public final /* synthetic */ AndroidComposeView f878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0175q(AndroidComposeView androidComposeView, int i7) {
        super(1);
        this.f877c = i7;
        this.f878d = androidComposeView;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        C1487a c1487a;
        switch (this.f877c) {
            case 0:
                InterfaceC2208a interfaceC2208a = (InterfaceC2208a) obj;
                C0416h c0416h = this.f878d.f626s0;
                if (!c0416h.m1432g(interfaceC2208a)) {
                    c0416h.m1427b(interfaceC2208a);
                }
                return C1386i.f6605a;
            case 1:
                KeyEvent keyEvent = ((C1971b) obj).f7950a;
                long jM3770e = AbstractC1593j.m3770e(keyEvent.getKeyCode());
                if (AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7943g)) {
                    c1487a = new C1487a(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7941e)) {
                    c1487a = new C1487a(4);
                } else if (AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7940d)) {
                    c1487a = new C1487a(3);
                } else {
                    if (AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7938b) ? true : AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7946j)) {
                        c1487a = new C1487a(5);
                    } else {
                        if (AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7939c) ? true : AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7947k)) {
                            c1487a = new C1487a(6);
                        } else {
                            if (AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7942f) ? true : AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7944h) ? true : AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7948l)) {
                                c1487a = new C1487a(7);
                            } else {
                                c1487a = AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7937a) ? true : AbstractC1970a.m4487a(jM3770e, AbstractC1970a.f7945i) ? new C1487a(8) : null;
                            }
                        }
                    }
                }
                if (c1487a != null) {
                    int action = keyEvent.getAction();
                    if ((action != 0 ? action != 1 ? (char) 0 : (char) 1 : (char) 2) == 2) {
                        return Boolean.valueOf(((C1318u) this.f878d.getFocusOwner()).m3245f(c1487a.f6788a));
                    }
                }
                return Boolean.FALSE;
            default:
                InterfaceC2208a interfaceC2208a2 = (InterfaceC2208a) obj;
                AndroidComposeView androidComposeView = this.f878d;
                Handler handler = androidComposeView.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC2208a2.invoke();
                } else {
                    Handler handler2 = androidComposeView.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0064d(4, interfaceC2208a2));
                    }
                }
                return C1386i.f6605a;
        }
    }
}
