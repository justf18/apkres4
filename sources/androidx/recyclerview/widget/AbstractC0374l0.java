package androidx.recyclerview.widget;

import android.view.View;
import androidx.emoji2.text.C0241u;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.l0 */
/* loaded from: classes.dex */
public abstract class AbstractC0374l0 {

    /* renamed from: a */
    public C0353e0 f2044a;

    /* renamed from: b */
    public ArrayList f2045b;

    /* renamed from: c */
    public long f2046c;

    /* renamed from: d */
    public long f2047d;

    /* renamed from: e */
    public long f2048e;

    /* renamed from: f */
    public long f2049f;

    /* renamed from: b */
    public static void m1312b(AbstractC0354e1 abstractC0354e1) {
        int i7 = abstractC0354e1.mFlags;
        if (!abstractC0354e1.isInvalid() && (i7 & 4) == 0) {
            abstractC0354e1.getOldPosition();
            abstractC0354e1.getAdapterPosition();
        }
    }

    /* renamed from: a */
    public abstract boolean mo1302a(AbstractC0354e1 abstractC0354e1, AbstractC0354e1 abstractC0354e12, C0371k0 c0371k0, C0371k0 c0371k02);

    /* renamed from: c */
    public final void m1313c(AbstractC0354e1 abstractC0354e1) {
        C0353e0 c0353e0 = this.f2044a;
        if (c0353e0 != null) {
            RecyclerView recyclerView = c0353e0.f1984a;
            boolean z6 = true;
            abstractC0354e1.setIsRecyclable(true);
            if (abstractC0354e1.mShadowedHolder != null && abstractC0354e1.mShadowingHolder == null) {
                abstractC0354e1.mShadowedHolder = null;
            }
            abstractC0354e1.mShadowingHolder = null;
            if (abstractC0354e1.shouldBeKeptAsChild()) {
                return;
            }
            View view = abstractC0354e1.itemView;
            C0398v0 c0398v0 = recyclerView.f1869d;
            recyclerView.m1171d0();
            C0241u c0241u = recyclerView.f1875g;
            C0346c c0346c = (C0346c) c0241u.f1450e;
            C0353e0 c0353e02 = (C0353e0) c0241u.f1449d;
            int iIndexOfChild = c0353e02.f1984a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                c0241u.m866V(view);
            } else if (c0346c.m1264d(iIndexOfChild)) {
                c0346c.m1266f(iIndexOfChild);
                c0241u.m866V(view);
                c0353e02.m1278h(iIndexOfChild);
            } else {
                z6 = false;
            }
            if (z6) {
                AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
                c0398v0.m1389j(abstractC0354e1M1138J);
                c0398v0.m1386g(abstractC0354e1M1138J);
            }
            recyclerView.m1172e0(!z6);
            if (z6 || !abstractC0354e1.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(abstractC0354e1.itemView, false);
        }
    }

    /* renamed from: d */
    public abstract void mo1303d(AbstractC0354e1 abstractC0354e1);

    /* renamed from: e */
    public abstract void mo1304e();

    /* renamed from: f */
    public abstract boolean mo1305f();
}
