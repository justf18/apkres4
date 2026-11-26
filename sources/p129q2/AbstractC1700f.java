package p129q2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.recyclerview.widget.C0378m1;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p012b2.C0482g0;
import p025d0.C0683m;
import p090l2.AbstractC1357g;
import p126q.C1673t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.f */
/* loaded from: classes.dex */
public abstract class AbstractC1700f {

    /* renamed from: a */
    public static final C0378m1 f7316a = new C0378m1(16);

    /* renamed from: b */
    public static final ThreadPoolExecutor f7317b;

    /* renamed from: c */
    public static final Object f7318c;

    /* renamed from: d */
    public static final C1673t f7319d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1703i());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f7317b = threadPoolExecutor;
        f7318c = new Object();
        f7319d = new C1673t(0);
    }

    /* renamed from: a */
    public static C1699e m3970a(String str, Context context, C0482g0 c0482g0, int i7) {
        C0378m1 c0378m1 = f7316a;
        Typeface typeface = (Typeface) c0378m1.m1321f(str);
        if (typeface != null) {
            return new C1699e(typeface);
        }
        try {
            C0683m c0683mM3969a = AbstractC1696b.m3969a(context, c0482g0);
            C1701g[] c1701gArr = (C1701g[]) c0683mM3969a.f4317d;
            int i8 = c0683mM3969a.f4316c;
            int i9 = 1;
            if (i8 != 0) {
                i9 = i8 != 1 ? -3 : -2;
            } else if (c1701gArr != null && c1701gArr.length != 0) {
                int length = c1701gArr.length;
                i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    int i11 = c1701gArr[i10].f7324e;
                    if (i11 == 0) {
                        i10++;
                    } else if (i11 >= 0) {
                        i9 = i11;
                    }
                }
            }
            if (i9 != 0) {
                return new C1699e(i9);
            }
            Typeface typefaceMo2516v = AbstractC1357g.f6536a.mo2516v(context, c1701gArr, i7);
            if (typefaceMo2516v == null) {
                return new C1699e(-3);
            }
            c0378m1.m1325j(str, typefaceMo2516v);
            return new C1699e(typefaceMo2516v);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C1699e(-1);
        }
    }
}
