package p091l3;

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;
import androidx.compose.p008ui.platform.C0170o2;
import java.util.Arrays;
import p063h6.AbstractC0967a;
import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p112o0.C1535c;
import p112o0.C1536d;
import p119p.AbstractC1567b;
import p119p.C1566a;
import p120p0.AbstractC1579l;
import p120p0.C1576i;
import p120p0.InterfaceC1582o;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p140r6.AbstractC1802a;
import p140r6.AbstractC1804b;
import p140r6.C1823n;
import p142s0.InterfaceC1838a;
import p147s6.AbstractC1850b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l3.i */
/* loaded from: classes.dex */
public class C1372i implements InterfaceC1582o, InterfaceC1838a {

    /* renamed from: a */
    public final /* synthetic */ int f6582a;

    public /* synthetic */ C1372i(int i7) {
        this.f6582a = i7;
    }

    /* renamed from: c */
    public static C1823n m3377c(String str) {
        int i7;
        char cCharAt;
        AbstractC2326h.m5099e("<this>", str);
        byte[] bArr = AbstractC1802a.f7699a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i8 = (int) ((length * 6) / 8);
        byte[] bArrCopyOf = new byte[i8];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i9 < length) {
                char cCharAt2 = str.charAt(i9);
                if ('A' <= cCharAt2 && cCharAt2 < '[') {
                    i7 = cCharAt2 - 'A';
                } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                    i7 = cCharAt2 - 'G';
                } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                    i7 = cCharAt2 + 4;
                } else if (cCharAt2 != '+' && cCharAt2 != '-') {
                    if (cCharAt2 != '/' && cCharAt2 != '_') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                            break;
                        }
                        i9++;
                    } else {
                        i7 = 63;
                    }
                } else {
                    i7 = 62;
                }
                i11 = (i11 << 6) | i7;
                i10++;
                if (i10 % 4 == 0) {
                    bArrCopyOf[i12] = (byte) (i11 >> 16);
                    int i13 = i12 + 2;
                    bArrCopyOf[i12 + 1] = (byte) (i11 >> 8);
                    i12 += 3;
                    bArrCopyOf[i13] = (byte) i11;
                }
                i9++;
            } else {
                int i14 = i10 % 4;
                if (i14 != 1) {
                    if (i14 == 2) {
                        bArrCopyOf[i12] = (byte) ((i11 << 12) >> 16);
                        i12++;
                    } else if (i14 == 3) {
                        int i15 = i11 << 6;
                        int i16 = i12 + 1;
                        bArrCopyOf[i12] = (byte) (i15 >> 16);
                        i12 += 2;
                        bArrCopyOf[i16] = (byte) (i15 >> 8);
                    }
                    if (i12 != i8) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
                        AbstractC2326h.m5098d("copyOf(this, newSize)", bArrCopyOf);
                    }
                }
            }
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new C1823n(bArrCopyOf);
        }
        return null;
    }

    /* renamed from: d */
    public static C1823n m3378d(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr[i7] = (byte) (AbstractC1850b.m4207a(str.charAt(i8 + 1)) + (AbstractC1850b.m4207a(str.charAt(i8)) << 4));
        }
        return new C1823n(bArr);
    }

    /* renamed from: e */
    public static C1823n m3379e(String str) {
        AbstractC2326h.m5099e("<this>", str);
        byte[] bytes = str.getBytes(AbstractC0967a.f5515a);
        AbstractC2326h.m5098d("this as java.lang.String).getBytes(charset)", bytes);
        C1823n c1823n = new C1823n(bytes);
        c1823n.f7727e = str;
        return c1823n;
    }

    /* renamed from: f */
    public static Path m3380f(float f7, float f8, float f9, float f10) {
        Path path = new Path();
        path.moveTo(f7, f8);
        path.lineTo(f9, f10);
        return path;
    }

    /* renamed from: g */
    public static C1823n m3381g(byte[] bArr) {
        C1823n c1823n = C1823n.f7724f;
        int length = bArr.length;
        AbstractC1804b.m4113e(bArr.length, 0, length);
        AbstractC1445k.m3517p(length, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, length);
        AbstractC2326h.m5098d("copyOfRange(...)", bArrCopyOfRange);
        return new C1823n(bArrCopyOfRange);
    }

    @Override // p120p0.InterfaceC1582o
    /* renamed from: a */
    public AbstractC1579l mo3382a(long j7, EnumC1594k enumC1594k, InterfaceC1585b interfaceC1585b) {
        long j8 = C1535c.f6902b;
        return new C1576i(new C1536d(C1535c.m3660b(j8), C1535c.m3661c(j8), AbstractC1538f.m3669b(j7) + C1535c.m3660b(j8), AbstractC1538f.m3668a(j7) + C1535c.m3661c(j8)));
    }

    /* renamed from: b */
    public float mo3383b(float f7, float f8) {
        return 1.0f;
    }

    /* renamed from: h */
    public void m3384h(float f7, C0170o2 c0170o2) {
        C1566a c1566a = (C1566a) ((Drawable) c0170o2.f862d);
        CardView cardView = (CardView) c0170o2.f863e;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f7 != c1566a.f6944e || c1566a.f6945f != useCompatPadding || c1566a.f6946g != preventCornerOverlap) {
            c1566a.f6944e = f7;
            c1566a.f6945f = useCompatPadding;
            c1566a.f6946g = preventCornerOverlap;
            c1566a.m3713b(null);
            c1566a.invalidateSelf();
        }
        m3385i(c0170o2);
    }

    /* renamed from: i */
    public void m3385i(C0170o2 c0170o2) {
        CardView cardView = (CardView) c0170o2.f863e;
        CardView cardView2 = (CardView) c0170o2.f863e;
        if (!cardView.getUseCompatPadding()) {
            c0170o2.m591W(0, 0, 0, 0);
            return;
        }
        Drawable drawable = (Drawable) c0170o2.f862d;
        float f7 = ((C1566a) drawable).f6944e;
        float f8 = ((C1566a) drawable).f6940a;
        int iCeil = (int) Math.ceil(AbstractC1567b.m3714a(f7, f8, cardView2.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(AbstractC1567b.m3715b(f7, f8, cardView2.getPreventCornerOverlap()));
        c0170o2.m591W(iCeil, iCeil2, iCeil, iCeil2);
    }

    public String toString() {
        switch (this.f6582a) {
            case 5:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    public C1372i(int[] iArr, ValueAnimator valueAnimator) {
        this.f6582a = 9;
    }
}
