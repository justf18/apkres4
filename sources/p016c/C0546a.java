package p016c;

import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityNodeInfo;
import p038e5.C0754c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c.a */
/* loaded from: classes.dex */
public final class C0546a {

    /* renamed from: b */
    public static C0546a f3011b;

    /* renamed from: a */
    public final Object f3012a;

    public /* synthetic */ C0546a(Object obj) {
        this.f3012a = obj;
    }

    /* renamed from: a */
    public static C0546a m1788a(int i7, int i8, int i9) {
        return new C0546a(AccessibilityNodeInfo.CollectionInfo.obtain(i7, i8, false, i9));
    }

    public C0546a() {
        this.f3012a = new Object();
        new Handler(Looper.getMainLooper(), new C0754c(this));
    }
}
