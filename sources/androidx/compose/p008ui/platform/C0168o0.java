package androidx.compose.p008ui.platform;

import android.os.Looper;
import android.view.Choreographer;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p071i6.AbstractC1023b0;
import p071i6.AbstractC1074v;
import p110n6.AbstractC1520n;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1634d;
import p125p6.C1644d;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.o0 */
/* loaded from: classes.dex */
public final class C0168o0 extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: A */
    public static final C0168o0 f833A;

    /* renamed from: B */
    public static final C0168o0 f834B;

    /* renamed from: d */
    public static final C0168o0 f835d;

    /* renamed from: e */
    public static final C0168o0 f836e;

    /* renamed from: f */
    public static final C0168o0 f837f;

    /* renamed from: g */
    public static final C0168o0 f838g;

    /* renamed from: h */
    public static final C0168o0 f839h;

    /* renamed from: i */
    public static final C0168o0 f840i;

    /* renamed from: j */
    public static final C0168o0 f841j;

    /* renamed from: k */
    public static final C0168o0 f842k;

    /* renamed from: l */
    public static final C0168o0 f843l;

    /* renamed from: m */
    public static final C0168o0 f844m;

    /* renamed from: n */
    public static final C0168o0 f845n;

    /* renamed from: o */
    public static final C0168o0 f846o;

    /* renamed from: p */
    public static final C0168o0 f847p;

    /* renamed from: q */
    public static final C0168o0 f848q;

    /* renamed from: r */
    public static final C0168o0 f849r;

    /* renamed from: s */
    public static final C0168o0 f850s;

    /* renamed from: t */
    public static final C0168o0 f851t;

    /* renamed from: u */
    public static final C0168o0 f852u;

    /* renamed from: v */
    public static final C0168o0 f853v;

    /* renamed from: w */
    public static final C0168o0 f854w;

    /* renamed from: x */
    public static final C0168o0 f855x;

    /* renamed from: y */
    public static final C0168o0 f856y;

    /* renamed from: z */
    public static final C0168o0 f857z;

    /* renamed from: c */
    public final /* synthetic */ int f858c;

    static {
        int i7 = 0;
        f835d = new C0168o0(i7, 0);
        f836e = new C0168o0(i7, 1);
        f837f = new C0168o0(i7, 2);
        f838g = new C0168o0(i7, 3);
        f839h = new C0168o0(i7, 4);
        f840i = new C0168o0(i7, 5);
        f841j = new C0168o0(i7, 6);
        f842k = new C0168o0(i7, 7);
        f843l = new C0168o0(i7, 8);
        f844m = new C0168o0(i7, 9);
        f845n = new C0168o0(i7, 10);
        f846o = new C0168o0(i7, 11);
        f847p = new C0168o0(i7, 12);
        f848q = new C0168o0(i7, 13);
        f849r = new C0168o0(i7, 14);
        f850s = new C0168o0(i7, 15);
        f851t = new C0168o0(i7, 16);
        f852u = new C0168o0(i7, 17);
        f853v = new C0168o0(i7, 18);
        f854w = new C0168o0(i7, 19);
        f855x = new C0168o0(i7, 20);
        f856y = new C0168o0(i7, 21);
        f857z = new C0168o0(i7, 22);
        f833A = new C0168o0(i7, 23);
        f834B = new C0168o0(i7, 24);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0168o0(int i7, int i8) {
        super(i7);
        this.f858c = i8;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        Choreographer choreographer;
        InterfaceC1634d interfaceC1634d = null;
        switch (this.f858c) {
            case 0:
                AbstractC0192u0.m626b("LocalConfiguration");
                throw null;
            case 1:
                AbstractC0192u0.m626b("LocalContext");
                throw null;
            case 2:
                AbstractC0192u0.m626b("LocalImageVectorCache");
                throw null;
            case 3:
                AbstractC0192u0.m626b("LocalLifecycleOwner");
                throw null;
            case 4:
                AbstractC0192u0.m626b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AbstractC0192u0.m626b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    C1644d c1644d = AbstractC1023b0.f5694a;
                    choreographer = (Choreographer) AbstractC1074v.m2920m(AbstractC1520n.f6880a, new C0196v0(2, interfaceC1634d, 0));
                }
                C0208y0 c0208y0 = new C0208y0(choreographer, AbstractC1593j.m3780m(Looper.getMainLooper()));
                return AbstractC1593j.m3766Z(c0208y0, c0208y0.f969n);
            case 7:
            case 8:
                return null;
            case 9:
                AbstractC0145i1.m425b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC0145i1.m425b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC0145i1.m425b("LocalDensity");
                throw null;
            case 12:
                AbstractC0145i1.m425b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC0145i1.m425b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC0145i1.m425b("LocalFontLoader");
                throw null;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                AbstractC0145i1.m425b("LocalHapticFeedback");
                throw null;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                AbstractC0145i1.m425b("LocalInputManager");
                throw null;
            case 17:
                AbstractC0145i1.m425b("LocalLayoutDirection");
                throw null;
            case 18:
            case 19:
            case 20:
                return null;
            case 21:
                AbstractC0145i1.m425b("LocalTextToolbar");
                throw null;
            case 22:
                AbstractC0145i1.m425b("LocalUriHandler");
                throw null;
            case 23:
                AbstractC0145i1.m425b("LocalViewConfiguration");
                throw null;
            default:
                AbstractC0145i1.m425b("LocalWindowInfo");
                throw null;
        }
    }
}
