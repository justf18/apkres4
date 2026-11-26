package p072j;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import p151t2.C1886g1;
import p151t2.InterfaceC1890h1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.l */
/* loaded from: classes.dex */
public final class C1095l {

    /* renamed from: c */
    public Interpolator f5843c;

    /* renamed from: d */
    public InterfaceC1890h1 f5844d;

    /* renamed from: e */
    public boolean f5845e;

    /* renamed from: b */
    public long f5842b = -1;

    /* renamed from: f */
    public final C1094k f5846f = new C1094k(this);

    /* renamed from: a */
    public final ArrayList f5841a = new ArrayList();

    /* renamed from: a */
    public final void m2963a() {
        if (this.f5845e) {
            ArrayList arrayList = this.f5841a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((C1886g1) obj).m4266b();
            }
            this.f5845e = false;
        }
    }

    /* renamed from: b */
    public final void m2964b() {
        View view;
        if (this.f5845e) {
            return;
        }
        ArrayList arrayList = this.f5841a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C1886g1 c1886g1 = (C1886g1) obj;
            long j7 = this.f5842b;
            if (j7 >= 0) {
                c1886g1.m4267c(j7);
            }
            Interpolator interpolator = this.f5843c;
            if (interpolator != null && (view = (View) c1886g1.f7815a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f5844d != null) {
                c1886g1.m4268d(this.f5846f);
            }
            View view2 = (View) c1886g1.f7815a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f5845e = true;
    }
}
