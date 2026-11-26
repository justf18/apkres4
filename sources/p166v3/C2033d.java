package p166v3;

import androidx.recyclerview.widget.AbstractC0392s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.d */
/* loaded from: classes.dex */
public final class C2033d extends AbstractC0392s0 {

    /* renamed from: a */
    public C2035f f8070a;

    /* renamed from: b */
    public final ViewPager2 f8071b;

    /* renamed from: c */
    public final C2042m f8072c;

    /* renamed from: d */
    public final LinearLayoutManager f8073d;

    /* renamed from: e */
    public int f8074e;

    /* renamed from: f */
    public int f8075f;

    /* renamed from: g */
    public final C2032c f8076g;

    /* renamed from: h */
    public int f8077h;

    /* renamed from: i */
    public int f8078i;

    /* renamed from: j */
    public boolean f8079j;

    /* renamed from: k */
    public boolean f8080k;

    /* renamed from: l */
    public boolean f8081l;

    public C2033d(ViewPager2 viewPager2) {
        this.f8071b = viewPager2;
        C2042m c2042m = viewPager2.f2301l;
        this.f8072c = c2042m;
        this.f8073d = (LinearLayoutManager) c2042m.getLayoutManager();
        this.f8076g = new C2032c();
        m4604d();
    }

    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: a */
    public final void mo1298a(RecyclerView recyclerView, int i7) {
        C2035f c2035f;
        C2035f c2035f2;
        int i8 = this.f8074e;
        if (!(i8 == 1 && this.f8075f == 1) && i7 == 1) {
            this.f8074e = 1;
            int i9 = this.f8078i;
            if (i9 != -1) {
                this.f8077h = i9;
                this.f8078i = -1;
            } else if (this.f8077h == -1) {
                this.f8077h = this.f8073d.m1104K0();
            }
            m4603c(1);
            return;
        }
        if ((i8 == 1 || i8 == 4) && i7 == 2) {
            if (this.f8080k) {
                m4603c(2);
                this.f8079j = true;
                return;
            }
            return;
        }
        C2032c c2032c = this.f8076g;
        if ((i8 == 1 || i8 == 4) && i7 == 0) {
            m4605e();
            if (!this.f8080k) {
                int i10 = c2032c.f8067a;
                if (i10 != -1 && (c2035f2 = this.f8070a) != null) {
                    c2035f2.mo4601b(i10, 0.0f, 0);
                }
            } else if (c2032c.f8069c == 0) {
                int i11 = this.f8077h;
                int i12 = c2032c.f8067a;
                if (i11 != i12 && (c2035f = this.f8070a) != null) {
                    c2035f.mo4602c(i12);
                }
            }
            m4603c(0);
            m4604d();
        }
        if (this.f8074e == 2 && i7 == 0 && this.f8081l) {
            m4605e();
            if (c2032c.f8069c == 0) {
                int i13 = this.f8078i;
                int i14 = c2032c.f8067a;
                if (i13 != i14) {
                    if (i14 == -1) {
                        i14 = 0;
                    }
                    C2035f c2035f3 = this.f8070a;
                    if (c2035f3 != null) {
                        c2035f3.mo4602c(i14);
                    }
                }
                m4603c(0);
                m4604d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo1299b(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.f8080k = r6
            r5.m4605e()
            boolean r0 = r5.f8079j
            r1 = -1
            v3.c r2 = r5.f8076g
            r3 = 0
            if (r0 == 0) goto L40
            r5.f8079j = r3
            if (r8 > 0) goto L28
            if (r8 != 0) goto L30
            if (r7 >= 0) goto L18
            r7 = r6
            goto L19
        L18:
            r7 = r3
        L19:
            androidx.viewpager2.widget.ViewPager2 r8 = r5.f8071b
            v3.h r8 = r8.f2298i
            int r8 = r8.m1343A()
            if (r8 != r6) goto L25
            r8 = r6
            goto L26
        L25:
            r8 = r3
        L26:
            if (r7 != r8) goto L30
        L28:
            int r7 = r2.f8069c
            if (r7 == 0) goto L30
            int r7 = r2.f8067a
            int r7 = r7 + r6
            goto L32
        L30:
            int r7 = r2.f8067a
        L32:
            r5.f8078i = r7
            int r8 = r5.f8077h
            if (r8 == r7) goto L50
            v3.f r8 = r5.f8070a
            if (r8 == 0) goto L50
            r8.mo4602c(r7)
            goto L50
        L40:
            int r7 = r5.f8074e
            if (r7 != 0) goto L50
            int r7 = r2.f8067a
            if (r7 != r1) goto L49
            r7 = r3
        L49:
            v3.f r8 = r5.f8070a
            if (r8 == 0) goto L50
            r8.mo4602c(r7)
        L50:
            int r7 = r2.f8067a
            if (r7 != r1) goto L55
            r7 = r3
        L55:
            float r8 = r2.f8068b
            int r0 = r2.f8069c
            v3.f r4 = r5.f8070a
            if (r4 == 0) goto L60
            r4.mo4601b(r7, r8, r0)
        L60:
            int r7 = r2.f8067a
            int r8 = r5.f8078i
            if (r7 == r8) goto L68
            if (r8 != r1) goto L76
        L68:
            int r7 = r2.f8069c
            if (r7 != 0) goto L76
            int r7 = r5.f8075f
            if (r7 == r6) goto L76
            r5.m4603c(r3)
            r5.m4604d()
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p166v3.C2033d.mo1299b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* renamed from: c */
    public final void m4603c(int i7) {
        if ((this.f8074e == 3 && this.f8075f == 0) || this.f8075f == i7) {
            return;
        }
        this.f8075f = i7;
        C2035f c2035f = this.f8070a;
        if (c2035f != null) {
            c2035f.mo4600a(i7);
        }
    }

    /* renamed from: d */
    public final void m4604d() {
        this.f8074e = 0;
        this.f8075f = 0;
        C2032c c2032c = this.f8076g;
        c2032c.f8067a = -1;
        c2032c.f8068b = 0.0f;
        c2032c.f8069c = 0;
        this.f8077h = -1;
        this.f8078i = -1;
        this.f8079j = false;
        this.f8080k = false;
        this.f8081l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x013e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4605e() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p166v3.C2033d.m4605e():void");
    }
}
