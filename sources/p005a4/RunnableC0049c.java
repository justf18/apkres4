package p005a4;

import android.app.Application;
import android.graphics.Typeface;
import android.view.View;
import androidx.activity.AbstractC0068h;
import androidx.fragment.app.C0263i;
import androidx.fragment.app.C0284s0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p013b3.C0505d;
import p059h2.AbstractC0921i;
import p059h2.C0920h;
import p071i6.AbstractC1064q;
import p071i6.AbstractC1074v;
import p071i6.C1034f;
import p079j6.C1137c;
import p083k2.AbstractC1181b;
import p110n6.C1514h;
import p124p5.C1640j;
import p129q2.C1698d;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a4.c */
/* loaded from: classes.dex */
public final class RunnableC0049c implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f96c;

    /* renamed from: d */
    public Object f97d;

    /* renamed from: e */
    public final /* synthetic */ Object f98e;

    public /* synthetic */ RunnableC0049c(int i7, Object obj, Object obj2) {
        this.f96c = i7;
        this.f97d = obj;
        this.f98e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f96c;
        Object obj = this.f98e;
        switch (i7) {
            case 0:
                C0505d c0505d = ((SwipeDismissBehavior) obj).f3145c;
                if (c0505d == null || !c0505d.m1716g()) {
                    return;
                }
                View view = (View) this.f97d;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4282m(view, this);
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.f97d;
                C0284s0 c0284s0 = (C0284s0) obj;
                if (arrayList.contains(c0284s0)) {
                    arrayList.remove(c0284s0);
                    AbstractC0068h.m141a(c0284s0.f1694a, c0284s0.f1696c.f1652G);
                    return;
                }
                return;
            case 2:
                ((C0920h) this.f97d).f5364a = obj;
                return;
            case 3:
                ((Application) this.f97d).unregisterActivityLifecycleCallbacks((C0920h) obj);
                return;
            case 4:
                Object obj2 = this.f97d;
                try {
                    Method method = AbstractC0921i.f5373d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC0921i.f5374e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e7) {
                    if (e7.getClass() == RuntimeException.class && e7.getMessage() != null && e7.getMessage().startsWith("Unable to stop")) {
                        throw e7;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 5:
                ((C1034f) this.f97d).m2880z((C1137c) obj);
                return;
            case 6:
                C1514h c1514h = (C1514h) obj;
                AbstractC1064q abstractC1064q = c1514h.f6862e;
                int i8 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f97d).run();
                    } catch (Throwable th) {
                        AbstractC1074v.m2915h(th, C1640j.f7131c);
                    }
                    Runnable runnableM3629J = c1514h.m3629J();
                    if (runnableM3629J == null) {
                        return;
                    }
                    this.f97d = runnableM3629J;
                    i8++;
                    if (i8 >= 16 && abstractC1064q.mo2901I()) {
                        abstractC1064q.mo665H(c1514h, this);
                        return;
                    }
                }
                break;
            case 7:
                Typeface typeface = (Typeface) obj;
                AbstractC1181b abstractC1181b = (AbstractC1181b) ((C0001a) this.f97d).f9d;
                if (abstractC1181b != null) {
                    abstractC1181b.mo3079h(typeface);
                    return;
                }
                return;
            default:
                ((C1698d) this.f97d).accept(obj);
                return;
        }
    }

    public RunnableC0049c(C0263i c0263i, ArrayList arrayList, C0284s0 c0284s0) {
        this.f96c = 1;
        this.f97d = arrayList;
        this.f98e = c0284s0;
    }

    public RunnableC0049c(C1514h c1514h, Runnable runnable) {
        this.f96c = 6;
        this.f98e = c1514h;
        this.f97d = runnable;
    }

    public RunnableC0049c(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z6) {
        this.f96c = 0;
        this.f98e = swipeDismissBehavior;
        this.f97d = view;
    }
}
