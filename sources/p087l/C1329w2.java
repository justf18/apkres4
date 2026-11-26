package p087l;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import java.util.Arrays;
import java.util.WeakHashMap;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p048g.AbstractC0836a;
import p068i3.C1006a;
import p130q3.AbstractC1721q;
import p130q3.C1708d;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1897j0;
import p151t2.AbstractC1945z0;
import p174w4.AbstractC2097l;
import p174w4.C2092g;
import p174w4.C2093h;
import p174w4.C2102q;
import p174w4.C2104s;
import p178x3.C2157b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.w2 */
/* loaded from: classes.dex */
public final class C1329w2 extends Property {

    /* renamed from: a */
    public final /* synthetic */ int f6475a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1329w2(Class cls, String str, int i7) {
        super(cls, str);
        this.f6475a = i7;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f6475a) {
            case 0:
                return Float.valueOf(((SwitchCompat) obj).f452B);
            case 1:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 2:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 3:
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                return Float.valueOf(AbstractC1893i0.m4300f((View) obj));
            case 4:
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                return Float.valueOf(AbstractC1893i0.m4299e((View) obj));
            case 5:
                return null;
            case 6:
                return null;
            case 7:
                return null;
            case 8:
                return null;
            case 9:
                return null;
            case 10:
                return Float.valueOf(AbstractC1721q.f7394a.mo3803L((View) obj));
            case 11:
                WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                return AbstractC1897j0.m4307a((View) obj);
            case 12:
                return Float.valueOf(((C2092g) obj).f8319i);
            case 13:
                return Float.valueOf(((C2092g) obj).f8320j);
            case 14:
                return Float.valueOf(((AbstractC2097l) obj).m4657b());
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return Float.valueOf(((C2102q) obj).f8361i);
            default:
                return Float.valueOf(((C2104s) obj).f8373j);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f6475a) {
            case 0:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                View view = (View) obj;
                view.getLayoutParams().width = ((Float) obj2).intValue();
                view.requestLayout();
                break;
            case 2:
                View view2 = (View) obj;
                view2.getLayoutParams().height = ((Float) obj2).intValue();
                view2.requestLayout();
                break;
            case 3:
                View view3 = (View) obj;
                int iIntValue = ((Float) obj2).intValue();
                int paddingTop = view3.getPaddingTop();
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1893i0.m4305k(view3, iIntValue, paddingTop, AbstractC1893i0.m4299e(view3), view3.getPaddingBottom());
                break;
            case 4:
                View view4 = (View) obj;
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                AbstractC1893i0.m4305k(view4, AbstractC1893i0.m4300f(view4), view4.getPaddingTop(), ((Float) obj2).intValue(), view4.getPaddingBottom());
                break;
            case 5:
                C1708d c1708d = (C1708d) obj;
                PointF pointF = (PointF) obj2;
                c1708d.getClass();
                c1708d.f7337a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c1708d.f7338b = iRound;
                int i7 = c1708d.f7342f + 1;
                c1708d.f7342f = i7;
                if (i7 == c1708d.f7343g) {
                    AbstractC1721q.m4017a(c1708d.f7341e, c1708d.f7337a, iRound, c1708d.f7339c, c1708d.f7340d);
                    c1708d.f7342f = 0;
                    c1708d.f7343g = 0;
                    break;
                }
                break;
            case 6:
                C1708d c1708d2 = (C1708d) obj;
                PointF pointF2 = (PointF) obj2;
                c1708d2.getClass();
                c1708d2.f7339c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c1708d2.f7340d = iRound2;
                int i8 = c1708d2.f7343g + 1;
                c1708d2.f7343g = i8;
                if (c1708d2.f7342f == i8) {
                    AbstractC1721q.m4017a(c1708d2.f7341e, c1708d2.f7337a, c1708d2.f7338b, c1708d2.f7339c, iRound2);
                    c1708d2.f7342f = 0;
                    c1708d2.f7343g = 0;
                    break;
                }
                break;
            case 7:
                View view5 = (View) obj;
                PointF pointF3 = (PointF) obj2;
                AbstractC1721q.m4017a(view5, view5.getLeft(), view5.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 8:
                View view6 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                AbstractC1721q.m4017a(view6, Math.round(pointF4.x), Math.round(pointF4.y), view6.getRight(), view6.getBottom());
                break;
            case 9:
                View view7 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                AbstractC1721q.m4017a(view7, iRound3, iRound4, view7.getWidth() + iRound3, view7.getHeight() + iRound4);
                break;
            case 10:
                AbstractC1721q.f7394a.mo3813m0((View) obj, ((Float) obj2).floatValue());
                break;
            case 11:
                WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                AbstractC1897j0.m4309c((View) obj, (Rect) obj2);
                break;
            case 12:
                C2092g c2092g = (C2092g) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                c2092g.f8319i = fFloatValue;
                int i9 = (int) (5400.0f * fFloatValue);
                C1006a c1006a = c2092g.f8316f;
                float[] fArr = c2092g.f8347b;
                float f7 = fFloatValue * 1520.0f;
                fArr[0] = (-20.0f) + f7;
                fArr[1] = f7;
                for (int i10 = 0; i10 < 4; i10++) {
                    float f8 = 667;
                    fArr[1] = (c1006a.getInterpolation((i9 - C2092g.f8309l[i10]) / f8) * 250.0f) + fArr[1];
                    fArr[0] = (c1006a.getInterpolation((i9 - C2092g.f8310m[i10]) / f8) * 250.0f) + fArr[0];
                }
                float f9 = fArr[0];
                float f10 = fArr[1];
                float f11 = ((f10 - f9) * c2092g.f8320j) + f9;
                fArr[0] = f11;
                fArr[0] = f11 / 360.0f;
                fArr[1] = f10 / 360.0f;
                C2093h c2093h = c2092g.f8317g;
                int i11 = 0;
                while (true) {
                    if (i11 < 4) {
                        float f12 = (i9 - C2092g.f8311n[i11]) / 333;
                        if (f12 < 0.0f || f12 > 1.0f) {
                            i11++;
                        } else {
                            int i12 = i11 + c2092g.f8318h;
                            int[] iArr = c2093h.f8299c;
                            int length = i12 % iArr.length;
                            int length2 = (length + 1) % iArr.length;
                            c2092g.f8348c[0] = C2157b.m4806a(c1006a.getInterpolation(f12), Integer.valueOf(AbstractC0836a.m2499m(iArr[length], c2092g.f8346a.f8343l)), Integer.valueOf(AbstractC0836a.m2499m(c2093h.f8299c[length2], c2092g.f8346a.f8343l))).intValue();
                        }
                    }
                }
                c2092g.f8346a.invalidateSelf();
                break;
            case 13:
                ((C2092g) obj).f8320j = ((Float) obj2).floatValue();
                break;
            case 14:
                AbstractC2097l abstractC2097l = (AbstractC2097l) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (abstractC2097l.f8341j != fFloatValue2) {
                    abstractC2097l.f8341j = fFloatValue2;
                    abstractC2097l.invalidateSelf();
                    break;
                }
                break;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                C2102q c2102q = (C2102q) obj;
                c2102q.f8361i = ((Float) obj2).floatValue();
                float[] fArr2 = c2102q.f8347b;
                fArr2[0] = 0.0f;
                float f13 = ((int) (r15 * 333.0f)) / 667;
                C1006a c1006a2 = c2102q.f8357e;
                float interpolation = c1006a2.getInterpolation(f13);
                fArr2[2] = interpolation;
                fArr2[1] = interpolation;
                float interpolation2 = c1006a2.getInterpolation(f13 + 0.49925038f);
                fArr2[4] = interpolation2;
                fArr2[3] = interpolation2;
                fArr2[5] = 1.0f;
                if (c2102q.f8360h && interpolation2 < 1.0f) {
                    int[] iArr2 = c2102q.f8348c;
                    iArr2[2] = iArr2[1];
                    iArr2[1] = iArr2[0];
                    iArr2[0] = AbstractC0836a.m2499m(c2102q.f8358f.f8299c[c2102q.f8359g], c2102q.f8346a.f8343l);
                    c2102q.f8360h = false;
                }
                c2102q.f8346a.invalidateSelf();
                break;
            default:
                C2104s c2104s = (C2104s) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                c2104s.f8373j = fFloatValue3;
                int i13 = (int) (fFloatValue3 * 1800.0f);
                for (int i14 = 0; i14 < 4; i14++) {
                    c2104s.f8347b[i14] = Math.max(0.0f, Math.min(1.0f, c2104s.f8369f[i14].getInterpolation((i13 - C2104s.f8365m[i14]) / C2104s.f8364l[i14])));
                }
                if (c2104s.f8372i) {
                    Arrays.fill(c2104s.f8348c, AbstractC0836a.m2499m(c2104s.f8370g.f8299c[c2104s.f8371h], c2104s.f8346a.f8343l));
                    c2104s.f8372i = false;
                }
                c2104s.f8346a.invalidateSelf();
                break;
        }
    }
}
