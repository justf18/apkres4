package androidx.compose.p008ui.platform;

import android.view.View;
import androidx.fragment.app.C0277p;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p094l6.AbstractC1412t;
import p094l6.C1418z;
import p094l6.InterfaceC1391b0;
import p094l6.InterfaceC1398f;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;
import p187z.C2240i1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.t2 */
/* loaded from: classes.dex */
public final class C0190t2 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f921g;

    /* renamed from: h */
    public int f922h;

    /* renamed from: i */
    public /* synthetic */ Object f923i;

    /* renamed from: j */
    public final /* synthetic */ Object f924j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0190t2(Object obj, Object obj2, InterfaceC1634d interfaceC1634d, int i7) {
        super(2, interfaceC1634d);
        this.f921g = i7;
        this.f923i = obj;
        this.f924j = obj2;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f921g) {
            case 0:
                return new C0190t2((C2240i1) this.f923i, (View) this.f924j, interfaceC1634d, 0);
            case 1:
                return new C0190t2((InterfaceC1391b0) this.f923i, (C0177q1) this.f924j, interfaceC1634d, 1);
            default:
                C0190t2 c0190t2 = new C0190t2((InterfaceC1398f) this.f924j, interfaceC1634d);
                c0190t2.f923i = obj;
                return c0190t2;
        }
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        switch (this.f921g) {
            case 0:
                C2240i1 c2240i1 = (C2240i1) this.f923i;
                View view = (View) this.f924j;
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                int i7 = this.f922h;
                C1386i c1386i = C1386i.f6605a;
                InterfaceC1634d interfaceC1634d = null;
                try {
                    if (i7 == 0) {
                        AbstractC0836a.m2485d0(obj);
                        this.f922h = 1;
                        Object objM3402d = AbstractC1412t.m3402d(c2240i1.f9183r, new C1418z(2, interfaceC1634d, 1), this);
                        if (objM3402d != enumC1729a) {
                            objM3402d = c1386i;
                        }
                        if (objM3402d == enumC1729a) {
                            return enumC1729a;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC0836a.m2485d0(obj);
                    }
                    if (AbstractC0113b3.m375b(view) == c2240i1) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    return c1386i;
                } finally {
                    if (AbstractC0113b3.m375b(view) == c2240i1) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                }
            case 1:
                EnumC1729a enumC1729a2 = EnumC1729a.f7419c;
                int i8 = this.f922h;
                if (i8 == 0) {
                    AbstractC0836a.m2485d0(obj);
                    InterfaceC1391b0 interfaceC1391b0 = (InterfaceC1391b0) this.f923i;
                    C0206x2 c0206x2 = new C0206x2((C0177q1) this.f924j);
                    this.f922h = 1;
                    if (interfaceC1391b0.mo81i(c0206x2, this) == enumC1729a2) {
                        return enumC1729a2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0836a.m2485d0(obj);
                }
                throw new C0277p();
            default:
                EnumC1729a enumC1729a3 = EnumC1729a.f7419c;
                int i9 = this.f922h;
                if (i9 == 0) {
                    AbstractC0836a.m2485d0(obj);
                    Object obj2 = this.f923i;
                    InterfaceC1398f interfaceC1398f = (InterfaceC1398f) this.f924j;
                    this.f922h = 1;
                    if (interfaceC1398f.mo662b(obj2, this) == enumC1729a3) {
                        return enumC1729a3;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0836a.m2485d0(obj);
                }
                return C1386i.f6605a;
        }
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f921g) {
            case 0:
                return ((C0190t2) mo380e((InterfaceC1070t) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
            case 1:
                ((C0190t2) mo380e((InterfaceC1070t) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
                return EnumC1729a.f7419c;
            default:
                return ((C0190t2) mo380e(obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0190t2(InterfaceC1398f interfaceC1398f, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f921g = 2;
        this.f924j = interfaceC1398f;
    }
}
