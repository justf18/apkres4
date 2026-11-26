package androidx.emoji2.text;

import android.os.Build;
import java.util.ArrayList;
import p000a.AbstractC0000a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.e */
/* loaded from: classes.dex */
public final class C0224e extends AbstractC0000a {

    /* renamed from: k */
    public final /* synthetic */ C0226f f1408k;

    public C0224e(C0226f c0226f) {
        this.f1408k = c0226f;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: Z */
    public final void mo57Z(Throwable th) {
        this.f1408k.f1411a.m831d(th);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: c0 */
    public final void mo60c0(C0245y c0245y) {
        C0226f c0226f = this.f1408k;
        c0226f.f1413c = c0245y;
        C0245y c0245y2 = c0226f.f1413c;
        C0232l c0232l = c0226f.f1411a;
        c0226f.f1412b = new C0241u(c0245y2, c0232l.f1428g, c0232l.f1430i, Build.VERSION.SDK_INT >= 34 ? AbstractC0237q.m837a() : AbstractC0000a.m0A());
        C0232l c0232l2 = c0226f.f1411a;
        c0232l2.getClass();
        ArrayList arrayList = new ArrayList();
        c0232l2.f1422a.writeLock().lock();
        try {
            c0232l2.f1424c = 1;
            arrayList.addAll(c0232l2.f1423b);
            c0232l2.f1423b.clear();
            c0232l2.f1422a.writeLock().unlock();
            c0232l2.f1425d.post(new RunnableC0230j(arrayList, c0232l2.f1424c, (Throwable) null));
        } catch (Throwable th) {
            c0232l2.f1422a.writeLock().unlock();
            throw th;
        }
    }
}
