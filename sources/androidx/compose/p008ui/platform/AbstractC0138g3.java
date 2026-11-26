package androidx.compose.p008ui.platform;

import android.view.ViewGroup;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.g3 */
/* loaded from: classes.dex */
public abstract class AbstractC0138g3 {

    /* renamed from: a */
    public static final ViewGroup.LayoutParams f784a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.Collection] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p187z.InterfaceC2256o m423a(androidx.compose.p008ui.platform.AbstractComposeView r6, p187z.AbstractC2259p r7, p049g0.C0838b r8) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = androidx.compose.p008ui.platform.AbstractC0169o1.f859a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L3e
            r0 = 6
            k6.b r0 = p086k6.AbstractC1210i.m3120a(r2, r1, r0)
            l5.g r2 = androidx.compose.p008ui.platform.C0208y0.f958o
            java.lang.Object r2 = r2.getValue()
            p5.i r2 = (p124p5.InterfaceC1639i) r2
            n6.d r2 = p071i6.AbstractC1074v.m2908a(r2)
            androidx.compose.ui.platform.n1 r4 = new androidx.compose.ui.platform.n1
            r4.<init>(r0, r3)
            r5 = 3
            p071i6.AbstractC1074v.m2917j(r2, r3, r4, r5)
            androidx.compose.ui.platform.p0 r2 = new androidx.compose.ui.platform.p0
            r4 = 2
            r2.<init>(r4, r0)
            java.lang.Object r0 = p065i0.AbstractC0992m.f5565b
            monitor-enter(r0)
            java.lang.Object r4 = p065i0.AbstractC0992m.f5571h     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r2 = p101m5.AbstractC1446l.m3536j0(r4, r2)     // Catch: java.lang.Throwable -> L3b
            p065i0.AbstractC0992m.f5571h = r2     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r0)
            p065i0.AbstractC0992m.m2764a()
            goto L3e
        L3b:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L3e:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L51
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.compose.p008ui.platform.AndroidComposeView
            if (r1 == 0) goto L4f
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.p008ui.platform.AndroidComposeView) r0
            goto L55
        L4f:
            r0 = r3
            goto L55
        L51:
            r6.removeAllViews()
            goto L4f
        L55:
            if (r0 != 0) goto L6e
            androidx.compose.ui.platform.AndroidComposeView r0 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r1 = r6.getContext()
            r2 = r7
            z.i1 r2 = (p187z.C2240i1) r2
            p5.i r2 = r2.f9185t
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = androidx.compose.p008ui.platform.AbstractC0138g3.f784a
            r6.addView(r1, r2)
        L6e:
            androidx.emoji2.text.u r6 = new androidx.emoji2.text.u
            b1.s r1 = r0.getRoot()
            r6.<init>(r1)
            z.r r1 = new z.r
            r1.<init>(r7, r6)
            android.view.View r6 = r0.getView()
            r7 = 2131231262(0x7f08021e, float:1.80786E38)
            java.lang.Object r6 = r6.getTag(r7)
            boolean r2 = r6 instanceof androidx.compose.p008ui.platform.WrappedComposition
            if (r2 == 0) goto L8e
            r3 = r6
            androidx.compose.ui.platform.WrappedComposition r3 = (androidx.compose.p008ui.platform.WrappedComposition) r3
        L8e:
            if (r3 != 0) goto L9c
            androidx.compose.ui.platform.WrappedComposition r3 = new androidx.compose.ui.platform.WrappedComposition
            r3.<init>(r0, r1)
            android.view.View r6 = r0.getView()
            r6.setTag(r7, r3)
        L9c:
            r3.m356f(r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AbstractC0138g3.m423a(androidx.compose.ui.platform.AbstractComposeView, z.p, g0.b):z.o");
    }
}
