package p091l3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import p157u1.AbstractFutureC1979g;
import p157u1.C1980h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l3.l */
/* loaded from: classes.dex */
public abstract class AbstractC1375l {

    /* renamed from: a */
    public static final C1980h f6587a = new C1980h();

    /* renamed from: b */
    public static final Object f6588b = new Object();

    /* renamed from: c */
    public static C1372i f6589c = null;

    /* renamed from: a */
    public static long m3389a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC1373j.m3386a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* renamed from: b */
    public static C1372i m3390b() {
        C1372i c1372i = new C1372i(1);
        f6589c = c1372i;
        C1980h c1980h = f6587a;
        c1980h.getClass();
        if (AbstractFutureC1979g.f7967h.mo3808g(c1980h, null, c1372i)) {
            AbstractFutureC1979g.m4488b(c1980h);
        }
        return f6589c;
    }

    /* renamed from: c */
    public static void m3391c(Context context, boolean z6) {
        C1374k c1374kM3387a;
        int i7;
        if (z6 || f6589c == null) {
            synchronized (f6588b) {
                if (!z6) {
                    try {
                        if (f6589c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 28 && i8 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i9 = 0;
                    boolean z7 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z8 = file2.exists() && length2 > 0;
                    try {
                        long jM3389a = m3389a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                c1374kM3387a = C1374k.m3387a(file3);
                            } catch (IOException unused) {
                                m3390b();
                                return;
                            }
                        } else {
                            c1374kM3387a = null;
                        }
                        if (c1374kM3387a != null && c1374kM3387a.f6585c == jM3389a && (i7 = c1374kM3387a.f6584b) != 2) {
                            i9 = i7;
                        } else if (z7) {
                            i9 = 1;
                        } else if (z8) {
                            i9 = 2;
                        }
                        if (z6 && z8 && i9 != 1) {
                            i9 = 2;
                        }
                        if (c1374kM3387a != null && c1374kM3387a.f6584b == 2 && i9 == 1 && length < c1374kM3387a.f6586d) {
                            i9 = 3;
                        }
                        C1374k c1374k = new C1374k(1, i9, jM3389a, length2);
                        if (c1374kM3387a == null || !c1374kM3387a.equals(c1374k)) {
                            try {
                                c1374k.m3388b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        m3390b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        m3390b();
                        return;
                    }
                }
                m3390b();
            }
        }
    }
}
