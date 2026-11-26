package p130q3;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.HashMap;
import p085k5.C1201d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.g */
/* loaded from: classes.dex */
public final class C1711g extends AbstractC1714j {

    /* renamed from: z */
    public static final String[] f7352z = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: y */
    public final int f7353y;

    public C1711g(int i7) {
        this();
        this.f7353y = i7;
    }

    /* renamed from: F */
    public static void m3998F(C1720p c1720p) {
        View view = c1720p.f7392b;
        int visibility = view.getVisibility();
        HashMap map = c1720p.f7391a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p130q3.C1726v m3999H(p130q3.C1720p r8, p130q3.C1720p r9) {
        /*
            q3.v r0 = new q3.v
            r0.<init>()
            r1 = 0
            r0.f7410a = r1
            r0.f7411b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f7391a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f7412c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f7414e = r6
            goto L33
        L2f:
            r0.f7412c = r3
            r0.f7414e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f7391a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f7413d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f7415f = r2
            goto L56
        L52:
            r0.f7413d = r3
            r0.f7415f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L8a
            if (r9 == 0) goto L8a
            int r8 = r0.f7412c
            int r9 = r0.f7413d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f7414e
            android.view.ViewGroup r4 = r0.f7415f
            if (r3 != r4) goto L68
            goto L9f
        L68:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L71
            r0.f7411b = r1
            r0.f7410a = r2
            return r0
        L71:
            if (r9 != 0) goto L9f
            r0.f7411b = r2
            r0.f7410a = r2
            return r0
        L78:
            android.view.ViewGroup r8 = r0.f7415f
            if (r8 != 0) goto L81
            r0.f7411b = r1
            r0.f7410a = r2
            return r0
        L81:
            android.view.ViewGroup r8 = r0.f7414e
            if (r8 != 0) goto L9f
            r0.f7411b = r2
            r0.f7410a = r2
            return r0
        L8a:
            if (r8 != 0) goto L95
            int r8 = r0.f7413d
            if (r8 != 0) goto L95
            r0.f7411b = r2
            r0.f7410a = r2
            return r0
        L95:
            if (r9 != 0) goto L9f
            int r8 = r0.f7412c
            if (r8 != 0) goto L9f
            r0.f7411b = r1
            r0.f7410a = r2
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p130q3.C1711g.m3999H(q3.p, q3.p):q3.v");
    }

    /* renamed from: G */
    public final ObjectAnimator m4000G(View view, float f7, float f8) {
        if (f7 == f8) {
            return null;
        }
        AbstractC1721q.f7394a.mo3813m0(view, f7);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, AbstractC1721q.f7395b, f8);
        objectAnimatorOfFloat.addListener(new C1201d(view));
        m4006a(new C1710f(0, view));
        return objectAnimatorOfFloat;
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: c */
    public final void mo3979c(C1720p c1720p) {
        m3998F(c1720p);
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: f */
    public final void mo3981f(C1720p c1720p) {
        m3998F(c1720p);
        c1720p.f7391a.put("android:fade:transitionAlpha", Float.valueOf(AbstractC1721q.f7394a.mo3803L(c1720p.f7392b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (m3999H(m4011m(r3, false), m4012p(r3, false)).f7410a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0241  */
    @Override // p130q3.AbstractC1714j
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator mo3995j(android.view.ViewGroup r24, p130q3.C1720p r25, p130q3.C1720p r26) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p130q3.C1711g.mo3995j(android.view.ViewGroup, q3.p, q3.p):android.animation.Animator");
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: o */
    public final String[] mo3996o() {
        return f7352z;
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: q */
    public final boolean mo4001q(C1720p c1720p, C1720p c1720p2) {
        if (c1720p == null && c1720p2 == null) {
            return false;
        }
        if (c1720p != null && c1720p2 != null && c1720p2.f7391a.containsKey("android:visibility:visibility") != c1720p.f7391a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C1726v c1726vM3999H = m3999H(c1720p, c1720p2);
        if (c1726vM3999H.f7410a) {
            return c1726vM3999H.f7412c == 0 || c1726vM3999H.f7413d == 0;
        }
        return false;
    }

    public C1711g() {
        this.f7353y = 3;
    }
}
