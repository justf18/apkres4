package p011b1;

import androidx.compose.p008ui.platform.AndroidComposeView;
import p010b0.C0416h;
import p093l5.C1386i;
import p101m5.AbstractC1445k;
import p104n0.C1493g;
import p104n0.EnumC1492f;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.l0 */
/* loaded from: classes.dex */
public final class C0440l0 extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: d */
    public static final C0440l0 f2410d;

    /* renamed from: e */
    public static final C0440l0 f2411e;

    /* renamed from: f */
    public static final C0440l0 f2412f;

    /* renamed from: g */
    public static final C0440l0 f2413g;

    /* renamed from: h */
    public static final C0440l0 f2414h;

    /* renamed from: i */
    public static final C0440l0 f2415i;

    /* renamed from: j */
    public static final C0440l0 f2416j;

    /* renamed from: k */
    public static final C0440l0 f2417k;

    /* renamed from: l */
    public static final C0440l0 f2418l;

    /* renamed from: m */
    public static final C0440l0 f2419m;

    /* renamed from: c */
    public final /* synthetic */ int f2420c;

    static {
        int i7 = 1;
        f2410d = new C0440l0(i7, 0);
        f2411e = new C0440l0(i7, 1);
        f2412f = new C0440l0(i7, 2);
        f2413g = new C0440l0(i7, 3);
        f2414h = new C0440l0(i7, 4);
        f2415i = new C0440l0(i7, 5);
        f2416j = new C0440l0(i7, 6);
        f2417k = new C0440l0(i7, 7);
        f2418l = new C0440l0(i7, 8);
        f2419m = new C0440l0(i7, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0440l0(int i7, int i8) {
        super(i7);
        this.f2420c = i8;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        switch (this.f2420c) {
            case 0:
                InterfaceC0452r0 interfaceC0452r0 = ((AbstractC0446o0) obj).f2445A;
                if (interfaceC0452r0 != null) {
                    interfaceC0452r0.invalidate();
                }
                break;
            case 1:
                AbstractC0446o0 abstractC0446o0 = (AbstractC0446o0) obj;
                if (abstractC0446o0.mo362f()) {
                    C0439l c0439l = abstractC0446o0.f2458w;
                    if (c0439l == null) {
                        abstractC0446o0.m1541m0(true);
                    } else {
                        C0439l c0439l2 = AbstractC0446o0.f2442C;
                        c0439l2.getClass();
                        c0439l2.f2408a = c0439l.f2408a;
                        c0439l2.f2409b = c0439l.f2409b;
                        abstractC0446o0.m1541m0(true);
                        if (c0439l2.f2408a != c0439l.f2408a || c0439l2.f2409b != c0439l.f2409b) {
                            C0453s c0453s = abstractC0446o0.f2446k;
                            C0418a0 c0418a0 = c0453s.f2498x;
                            if (c0418a0.f2344m > 0) {
                                if (c0418a0.f2343l || c0418a0.f2342k) {
                                    c0453s.m1553F(false);
                                }
                                c0418a0.f2345n.m1615A();
                            }
                            InterfaceC0454s0 interfaceC0454s0 = c0453s.f2485k;
                            if (interfaceC0454s0 != null) {
                                AndroidComposeView androidComposeView = (AndroidComposeView) interfaceC0454s0;
                                ((C0416h) androidComposeView.f578K.f2378d.f862d).m1427b(c0453s);
                                c0453s.f2473B = true;
                                androidComposeView.m306x(null);
                            }
                        }
                    }
                }
                break;
            case 2:
                C0448p0 c0448p0 = (C0448p0) obj;
                if (c0448p0.mo362f()) {
                    C1493g c1493g = c0448p0.f2462c;
                    EnumC1492f enumC1492fM3587m = c1493g.m3587m();
                    c1493g.m3588n();
                    if (enumC1492fM3587m != c1493g.m3587m()) {
                        AbstractC1445k.m3490I(c1493g);
                    }
                }
                break;
            case 3:
                C0453s c0453s2 = (C0453s) obj;
                if (c0453s2.m1577x()) {
                    c0453s2.m1553F(false);
                }
                break;
            case 4:
                C0453s c0453s3 = (C0453s) obj;
                if (c0453s3.m1577x()) {
                    c0453s3.m1553F(false);
                }
                break;
            case 5:
                C0453s c0453s4 = (C0453s) obj;
                if (c0453s4.m1577x()) {
                    C0453s.m1547D(c0453s4);
                }
                break;
            case 6:
                C0453s c0453s5 = (C0453s) obj;
                if (c0453s5.m1577x()) {
                    C0453s.m1547D(c0453s5);
                }
                break;
            case 7:
                C0453s c0453s6 = (C0453s) obj;
                if (c0453s6.m1577x()) {
                    C0453s.m1548E(c0453s6, false, 3);
                }
                break;
            case 8:
                C0453s c0453s7 = (C0453s) obj;
                if (c0453s7.m1577x()) {
                    C0453s.m1549G(c0453s7, false, 3);
                }
                break;
            default:
                C0453s c0453s8 = (C0453s) obj;
                if (c0453s8.m1577x()) {
                    c0453s8.m1575v();
                }
                break;
        }
        return C1386i.f6605a;
    }
}
