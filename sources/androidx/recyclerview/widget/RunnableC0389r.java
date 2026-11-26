package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import p001a0.C0023w;
import p122p2.AbstractC1609l;
import p122p2.AbstractC1610m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
public final class RunnableC0389r implements Runnable {

    /* renamed from: g */
    public static final ThreadLocal f2141g = new ThreadLocal();

    /* renamed from: h */
    public static final C0385p f2142h = new C0385p(0);

    /* renamed from: c */
    public ArrayList f2143c;

    /* renamed from: d */
    public long f2144d;

    /* renamed from: e */
    public long f2145e;

    /* renamed from: f */
    public ArrayList f2146f;

    /* renamed from: c */
    public static AbstractC0354e1 m1372c(RecyclerView recyclerView, int i7, long j7) {
        int iM854H = recyclerView.f1875g.m854H();
        for (int i8 = 0; i8 < iM854H; i8++) {
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(recyclerView.f1875g.m853G(i8));
            if (abstractC0354e1M1138J.mPosition == i7 && !abstractC0354e1M1138J.isInvalid()) {
                return null;
            }
        }
        C0398v0 c0398v0 = recyclerView.f1869d;
        try {
            recyclerView.m1158Q();
            AbstractC0354e1 abstractC0354e1M1388i = c0398v0.m1388i(i7, j7);
            if (abstractC0354e1M1388i != null) {
                if (!abstractC0354e1M1388i.isBound() || abstractC0354e1M1388i.isInvalid()) {
                    c0398v0.m1380a(abstractC0354e1M1388i, false);
                } else {
                    c0398v0.m1385f(abstractC0354e1M1388i.itemView);
                }
            }
            recyclerView.m1159R(false);
            return abstractC0354e1M1388i;
        } catch (Throwable th) {
            recyclerView.m1159R(false);
            throw th;
        }
    }

    /* renamed from: a */
    public final void m1373a(RecyclerView recyclerView, int i7, int i8) {
        if (recyclerView.f1899s && this.f2144d == 0) {
            this.f2144d = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0023w c0023w = recyclerView.f1876g0;
        c0023w.f44a = i7;
        c0023w.f45b = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1374b(long r17) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RunnableC0389r.m1374b(long):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f2143c;
        try {
            int i7 = AbstractC1610m.f7022a;
            AbstractC1609l.m3835a("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i8);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m1374b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f2145e);
                }
            }
            this.f2144d = 0L;
            AbstractC1609l.m3836b();
        } catch (Throwable th) {
            this.f2144d = 0L;
            int i9 = AbstractC1610m.f7022a;
            AbstractC1609l.m3836b();
            throw th;
        }
    }
}
