package androidx.activity;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0258f0;
import java.util.Iterator;
import java.util.Objects;
import p120p0.C1573f;
import p121p1.AbstractC1593j;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.h */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0068h {
    /* renamed from: a */
    public static final void m141a(int i7, View view) {
        int iM4899f = AbstractC2233g0.m4899f(i7);
        if (iM4899f == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (AbstractC0258f0.m910z(2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iM4899f == 1) {
            if (AbstractC0258f0.m910z(2)) {
                Objects.toString(view);
            }
            view.setVisibility(0);
        } else if (iM4899f == 2) {
            if (AbstractC0258f0.m910z(2)) {
                Objects.toString(view);
            }
            view.setVisibility(8);
        } else {
            if (iM4899f != 3) {
                return;
            }
            if (AbstractC0258f0.m910z(2)) {
                Objects.toString(view);
            }
            view.setVisibility(4);
        }
    }

    /* renamed from: b */
    public static int m142b(int i7) {
        if (i7 == 0) {
            return 2;
        }
        if (i7 == 4) {
            return 4;
        }
        if (i7 == 8) {
            return 3;
        }
        throw new IllegalArgumentException(m148h(i7, "Unknown visibility "));
    }

    /* renamed from: c */
    public static int m143c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return m142b(view.getVisibility());
    }

    /* renamed from: d */
    public static float m144d(float f7, float f8, float f9, float f10) {
        return ((f7 - f8) * f9) + f10;
    }

    /* renamed from: e */
    public static int m145e(int i7, float f7, int i8) {
        return (Float.hashCode(f7) + i7) * i8;
    }

    /* renamed from: f */
    public static int m146f(int i7, int i8, int i9) {
        return (Integer.hashCode(i7) + i8) * i9;
    }

    /* renamed from: g */
    public static ClassCastException m147g(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    /* renamed from: h */
    public static String m148h(int i7, String str) {
        return str + i7;
    }

    /* renamed from: i */
    public static String m149i(String str, long j7) {
        return str + j7;
    }

    /* renamed from: j */
    public static String m150j(String str, String str2) {
        return str + str2;
    }

    /* renamed from: k */
    public static String m151k(String str, String str2, int i7, int i8) {
        return str + i7 + str2 + i8;
    }

    /* renamed from: l */
    public static String m152l(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: m */
    public static void m153m(int i7, int i8, int i9, int i10, int i11) {
        AbstractC1593j.m3770e(i7);
        AbstractC1593j.m3770e(i8);
        AbstractC1593j.m3770e(i9);
        AbstractC1593j.m3770e(i10);
        AbstractC1593j.m3770e(i11);
    }

    /* renamed from: n */
    public static void m154n(long j7, StringBuilder sb, String str) {
        sb.append((Object) C1573f.m3734h(j7));
        sb.append(str);
    }

    /* renamed from: o */
    public static /* synthetic */ void m155o(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: p */
    public static /* synthetic */ String m156p(int i7) {
        switch (i7) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    /* renamed from: q */
    public static /* synthetic */ String m157q(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? "null" : "Idle" : "LookaheadLayingOut" : "LayingOut" : "LookaheadMeasuring" : "Measuring";
    }
}
