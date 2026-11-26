package p036e3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;
import p174w4.C2094i;
import p174w4.C2095j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e3.e */
/* loaded from: classes.dex */
public final class C0745e {

    /* renamed from: n */
    public static final C0743c f4759n = new C0743c();

    /* renamed from: o */
    public static final C0743c f4760o = new C0743c();

    /* renamed from: p */
    public static final C0743c f4761p = new C0743c();

    /* renamed from: q */
    public static final C0743c f4762q = new C0743c();

    /* renamed from: r */
    public static final C0743c f4763r = new C0743c();

    /* renamed from: s */
    public static final C0743c f4764s = new C0743c();

    /* renamed from: a */
    public float f4765a;

    /* renamed from: b */
    public float f4766b;

    /* renamed from: c */
    public boolean f4767c;

    /* renamed from: d */
    public final C2095j f4768d;

    /* renamed from: e */
    public final C2094i f4769e;

    /* renamed from: f */
    public boolean f4770f;

    /* renamed from: g */
    public long f4771g;

    /* renamed from: h */
    public final float f4772h;

    /* renamed from: i */
    public final ArrayList f4773i;

    /* renamed from: j */
    public final ArrayList f4774j;

    /* renamed from: k */
    public C0746f f4775k;

    /* renamed from: l */
    public float f4776l;

    /* renamed from: m */
    public boolean f4777m;

    public C0745e(C2095j c2095j) {
        C2094i c2094i = C2095j.f8325s;
        this.f4765a = 0.0f;
        this.f4766b = Float.MAX_VALUE;
        this.f4767c = false;
        this.f4770f = false;
        this.f4771g = 0L;
        this.f4773i = new ArrayList();
        this.f4774j = new ArrayList();
        this.f4768d = c2095j;
        this.f4769e = c2094i;
        if (c2094i == f4761p || c2094i == f4762q || c2094i == f4763r) {
            this.f4772h = 0.1f;
        } else if (c2094i == f4764s || c2094i == f4759n || c2094i == f4760o) {
            this.f4772h = 0.00390625f;
        } else {
            this.f4772h = 1.0f;
        }
        this.f4775k = null;
        this.f4776l = Float.MAX_VALUE;
        this.f4777m = false;
    }

    /* renamed from: a */
    public final void m2313a(float f7) {
        this.f4769e.getClass();
        C2095j c2095j = this.f4768d;
        c2095j.f8329q = f7 / 10000.0f;
        c2095j.invalidateSelf();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f4774j;
            if (i7 >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i7) != null) {
                arrayList.get(i7).getClass();
                throw new ClassCastException();
            }
            i7++;
        }
    }

    /* renamed from: b */
    public final void m2314b() {
        if (this.f4775k.f4779b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f4770f) {
            this.f4777m = true;
        }
    }
}
