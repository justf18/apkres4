package p079j6;

import android.os.Handler;
import android.os.Looper;
import androidx.activity.AbstractC0068h;
import java.util.concurrent.CancellationException;
import p005a4.RunnableC0049c;
import p071i6.AbstractC1023b0;
import p071i6.AbstractC1064q;
import p071i6.C1034f;
import p071i6.C1066r;
import p071i6.InterfaceC1065q0;
import p071i6.InterfaceC1080y;
import p074j1.C1106f;
import p110n6.AbstractC1520n;
import p124p5.InterfaceC1639i;
import p125p6.C1644d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j6.c */
/* loaded from: classes.dex */
public final class C1137c extends AbstractC1064q implements InterfaceC1080y {
    private volatile C1137c _immediate;

    /* renamed from: e */
    public final Handler f5904e;

    /* renamed from: f */
    public final String f5905f;

    /* renamed from: g */
    public final boolean f5906g;

    /* renamed from: h */
    public final C1137c f5907h;

    public C1137c(Handler handler, String str, boolean z6) {
        this.f5904e = handler;
        this.f5905f = str;
        this.f5906g = z6;
        this._immediate = z6 ? this : null;
        C1137c c1137c = this._immediate;
        if (c1137c == null) {
            c1137c = new C1137c(handler, str, true);
            this._immediate = c1137c;
        }
        this.f5907h = c1137c;
    }

    @Override // p071i6.AbstractC1064q
    /* renamed from: H */
    public final void mo665H(InterfaceC1639i interfaceC1639i, Runnable runnable) {
        if (this.f5904e.post(runnable)) {
            return;
        }
        m2984J(interfaceC1639i, runnable);
    }

    @Override // p071i6.AbstractC1064q
    /* renamed from: I */
    public final boolean mo2901I() {
        return (this.f5906g && AbstractC2326h.m5095a(Looper.myLooper(), this.f5904e.getLooper())) ? false : true;
    }

    /* renamed from: J */
    public final void m2984J(InterfaceC1639i interfaceC1639i, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC1065q0 interfaceC1065q0 = (InterfaceC1065q0) interfaceC1639i.mo358l(C1066r.f5748d);
        if (interfaceC1065q0 != null) {
            interfaceC1065q0.mo2903c(cancellationException);
        }
        AbstractC1023b0.f5695b.mo665H(interfaceC1639i, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1137c) && ((C1137c) obj).f5904e == this.f5904e;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f5904e);
    }

    @Override // p071i6.InterfaceC1080y
    /* renamed from: i */
    public final void mo2891i(long j7, C1034f c1034f) {
        RunnableC0049c runnableC0049c = new RunnableC0049c(5, c1034f, this);
        if (j7 > 4611686018427387903L) {
            j7 = 4611686018427387903L;
        }
        if (this.f5904e.postDelayed(runnableC0049c, j7)) {
            c1034f.m2875t(new C1106f(2, this, runnableC0049c));
        } else {
            m2984J(c1034f.f5707g, runnableC0049c);
        }
    }

    @Override // p071i6.AbstractC1064q
    public final String toString() {
        C1137c c1137c;
        String str;
        C1644d c1644d = AbstractC1023b0.f5694a;
        C1137c c1137c2 = AbstractC1520n.f6880a;
        if (this == c1137c2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c1137c = c1137c2.f5907h;
            } catch (UnsupportedOperationException unused) {
                c1137c = null;
            }
            str = this == c1137c ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f5905f;
        if (string == null) {
            string = this.f5904e.toString();
        }
        return this.f5906g ? AbstractC0068h.m150j(string, ".immediate") : string;
    }

    public C1137c(Handler handler) {
        this(handler, null, false);
    }
}
