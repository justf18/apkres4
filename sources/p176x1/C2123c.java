package p176x1;

import androidx.activity.AbstractC0068h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p164v1.C2028e;
import p182y1.AbstractC2186h;
import p182y1.C2192n;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.c */
/* loaded from: classes.dex */
public final class C2123c {

    /* renamed from: b */
    public int f8524b;

    /* renamed from: c */
    public boolean f8525c;

    /* renamed from: d */
    public final C2125e f8526d;

    /* renamed from: e */
    public final int f8527e;

    /* renamed from: f */
    public C2123c f8528f;

    /* renamed from: i */
    public C2028e f8531i;

    /* renamed from: a */
    public HashSet f8523a = null;

    /* renamed from: g */
    public int f8529g = 0;

    /* renamed from: h */
    public int f8530h = Integer.MIN_VALUE;

    public C2123c(C2125e c2125e, int i7) {
        this.f8526d = c2125e;
        this.f8527e = i7;
    }

    /* renamed from: a */
    public final void m4676a(C2123c c2123c, int i7) {
        m4677b(c2123c, i7, Integer.MIN_VALUE, false);
    }

    /* renamed from: b */
    public final boolean m4677b(C2123c c2123c, int i7, int i8, boolean z6) {
        if (c2123c == null) {
            m4685j();
            return true;
        }
        if (!z6 && !m4684i(c2123c)) {
            return false;
        }
        this.f8528f = c2123c;
        if (c2123c.f8523a == null) {
            c2123c.f8523a = new HashSet();
        }
        HashSet hashSet = this.f8528f.f8523a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f8529g = i7;
        this.f8530h = i8;
        return true;
    }

    /* renamed from: c */
    public final void m4678c(int i7, ArrayList arrayList, C2192n c2192n) {
        HashSet hashSet = this.f8523a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC2186h.m4851b(((C2123c) it.next()).f8526d, i7, arrayList, c2192n);
            }
        }
    }

    /* renamed from: d */
    public final int m4679d() {
        if (this.f8525c) {
            return this.f8524b;
        }
        return 0;
    }

    /* renamed from: e */
    public final int m4680e() {
        C2123c c2123c;
        if (this.f8526d.f8580i0 == 8) {
            return 0;
        }
        int i7 = this.f8530h;
        return (i7 == Integer.MIN_VALUE || (c2123c = this.f8528f) == null || c2123c.f8526d.f8580i0 != 8) ? this.f8529g : i7;
    }

    /* renamed from: f */
    public final C2123c m4681f() {
        int i7 = this.f8527e;
        int iM4899f = AbstractC2233g0.m4899f(i7);
        C2125e c2125e = this.f8526d;
        switch (iM4899f) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return c2125e.f8548L;
            case 2:
                return c2125e.f8549M;
            case 3:
                return c2125e.f8546J;
            case 4:
                return c2125e.f8547K;
            default:
                throw new AssertionError(AbstractC0068h.m156p(i7));
        }
    }

    /* renamed from: g */
    public final boolean m4682g() {
        HashSet hashSet = this.f8523a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C2123c) it.next()).m4681f().m4683h()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final boolean m4683h() {
        return this.f8528f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0063 A[RETURN] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m4684i(p176x1.C2123c r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L5
            goto L65
        L5:
            x1.e r1 = r11.f8526d
            int r11 = r11.f8527e
            r2 = 6
            int r3 = r10.f8527e
            r4 = 1
            if (r11 != r3) goto L1c
            if (r3 != r2) goto L63
            boolean r11 = r1.f8541E
            if (r11 == 0) goto L65
            x1.e r11 = r10.f8526d
            boolean r11 = r11.f8541E
            if (r11 != 0) goto L63
            goto L65
        L1c:
            int r5 = p187z.AbstractC2233g0.m4899f(r3)
            r6 = 8
            r7 = 9
            r8 = 4
            r9 = 2
            switch(r5) {
                case 0: goto L65;
                case 1: goto L53;
                case 2: goto L3f;
                case 3: goto L53;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L33;
                case 7: goto L65;
                case 8: goto L65;
                default: goto L29;
            }
        L29:
            java.lang.AssertionError r11 = new java.lang.AssertionError
            java.lang.String r0 = androidx.activity.AbstractC0068h.m156p(r3)
            r11.<init>(r0)
            throw r11
        L33:
            if (r11 == r2) goto L65
            if (r11 == r6) goto L65
            if (r11 == r7) goto L65
            goto L63
        L3a:
            if (r11 == r9) goto L65
            if (r11 != r8) goto L63
            goto L65
        L3f:
            r2 = 3
            if (r11 == r2) goto L48
            r2 = 5
            if (r11 != r2) goto L46
            goto L48
        L46:
            r2 = r0
            goto L49
        L48:
            r2 = r4
        L49:
            boolean r1 = r1 instanceof p176x1.C2129i
            if (r1 == 0) goto L52
            if (r2 != 0) goto L63
            if (r11 != r7) goto L65
            goto L63
        L52:
            return r2
        L53:
            if (r11 == r9) goto L5a
            if (r11 != r8) goto L58
            goto L5a
        L58:
            r2 = r0
            goto L5b
        L5a:
            r2 = r4
        L5b:
            boolean r1 = r1 instanceof p176x1.C2129i
            if (r1 == 0) goto L64
            if (r2 != 0) goto L63
            if (r11 != r6) goto L65
        L63:
            return r4
        L64:
            return r2
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p176x1.C2123c.m4684i(x1.c):boolean");
    }

    /* renamed from: j */
    public final void m4685j() {
        HashSet hashSet;
        C2123c c2123c = this.f8528f;
        if (c2123c != null && (hashSet = c2123c.f8523a) != null) {
            hashSet.remove(this);
            if (this.f8528f.f8523a.size() == 0) {
                this.f8528f.f8523a = null;
            }
        }
        this.f8523a = null;
        this.f8528f = null;
        this.f8529g = 0;
        this.f8530h = Integer.MIN_VALUE;
        this.f8525c = false;
        this.f8524b = 0;
    }

    /* renamed from: k */
    public final void m4686k() {
        C2028e c2028e = this.f8531i;
        if (c2028e == null) {
            this.f8531i = new C2028e(1);
        } else {
            c2028e.m4593c();
        }
    }

    /* renamed from: l */
    public final void m4687l(int i7) {
        this.f8524b = i7;
        this.f8525c = true;
    }

    public final String toString() {
        return this.f8526d.f8584k0 + ":" + AbstractC0068h.m156p(this.f8527e);
    }
}
