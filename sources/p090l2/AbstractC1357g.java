package p090l2;

import android.content.res.Resources;
import android.os.Build;
import androidx.recyclerview.widget.C0378m1;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.g */
/* loaded from: classes.dex */
public abstract class AbstractC1357g {

    /* renamed from: a */
    public static final AbstractC0836a f6536a;

    /* renamed from: b */
    public static final C0378m1 f6537b;

    static {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            f6536a = new C1362l();
        } else if (i7 >= 28) {
            f6536a = new C1361k();
        } else if (i7 >= 26) {
            f6536a = new C1360j();
        } else if (C1359i.f6545c != null) {
            f6536a = new C1359i();
        } else {
            f6536a = new C1358h();
        }
        f6537b = new C0378m1(16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface m3338a(android.content.Context r12, p083k2.InterfaceC1184e r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, p083k2.AbstractC1181b r19, boolean r20) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p090l2.AbstractC1357g.m3338a(android.content.Context, k2.e, android.content.res.Resources, int, java.lang.String, int, int, k2.b, boolean):android.graphics.Typeface");
    }

    /* renamed from: b */
    public static String m3339b(Resources resources, int i7, String str, int i8, int i9) {
        return resources.getResourcePackageName(i7) + '-' + str + '-' + i8 + '-' + i7 + '-' + i9;
    }
}
