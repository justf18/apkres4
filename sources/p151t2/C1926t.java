package p151t2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.t */
/* loaded from: classes.dex */
public final class C1926t {

    /* renamed from: a */
    public ViewParent f7862a;

    /* renamed from: b */
    public ViewParent f7863b;

    /* renamed from: c */
    public final ViewGroup f7864c;

    /* renamed from: d */
    public boolean f7865d;

    /* renamed from: e */
    public int[] f7866e;

    public C1926t(ViewGroup viewGroup) {
        this.f7864c = viewGroup;
    }

    /* renamed from: a */
    public final boolean m4423a(float f7, float f8, boolean z6) {
        ViewParent viewParentM4427e;
        if (this.f7865d && (viewParentM4427e = m4427e(0)) != null) {
            try {
                return AbstractC1878e1.m4246a(viewParentM4427e, this.f7864c, f7, f8, z6);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentM4427e);
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m4424b(float f7, float f8) {
        ViewParent viewParentM4427e;
        if (this.f7865d && (viewParentM4427e = m4427e(0)) != null) {
            try {
                return AbstractC1878e1.m4247b(viewParentM4427e, this.f7864c, f7, f8);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentM4427e);
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m4425c(int i7, int i8, int i9, int[] iArr, int[] iArr2) {
        ViewParent viewParentM4427e;
        int i10;
        int i11;
        int[] iArr3;
        if (!this.f7865d || (viewParentM4427e = m4427e(i9)) == null) {
            return false;
        }
        if (i7 == 0 && i8 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f7864c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i10 = iArr2[0];
            i11 = iArr2[1];
        } else {
            i10 = 0;
            i11 = 0;
        }
        if (iArr == null) {
            if (this.f7866e == null) {
                this.f7866e = new int[2];
            }
            iArr3 = this.f7866e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentM4427e instanceof InterfaceC1929u) {
            ((InterfaceC1929u) viewParentM4427e).mo201b(viewGroup, i7, i8, iArr3, i9);
        } else if (i9 == 0) {
            try {
                AbstractC1878e1.m4248c(viewParentM4427e, viewGroup, i7, i8, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentM4427e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i10;
            iArr2[1] = iArr2[1] - i11;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m4426d(int r14, int r15, int r16, int r17, int[] r18, int r19, int[] r20) {
        /*
            r13 = this;
            r0 = r18
            r7 = r19
            boolean r1 = r13.f7865d
            r9 = 0
            if (r1 == 0) goto L99
            android.view.ViewParent r2 = r13.m4427e(r7)
            if (r2 != 0) goto L11
            goto L99
        L11:
            r10 = 1
            if (r14 != 0) goto L22
            if (r15 != 0) goto L22
            if (r16 != 0) goto L22
            if (r17 == 0) goto L1b
            goto L22
        L1b:
            if (r0 == 0) goto L99
            r0[r9] = r9
            r0[r10] = r9
            return r9
        L22:
            android.view.ViewGroup r3 = r13.f7864c
            if (r0 == 0) goto L30
            r3.getLocationInWindow(r0)
            r1 = r0[r9]
            r4 = r0[r10]
            r11 = r1
            r12 = r4
            goto L32
        L30:
            r11 = r9
            r12 = r11
        L32:
            if (r20 != 0) goto L45
            int[] r1 = r13.f7866e
            if (r1 != 0) goto L3d
            r1 = 2
            int[] r1 = new int[r1]
            r13.f7866e = r1
        L3d:
            int[] r1 = r13.f7866e
            r1[r9] = r9
            r1[r10] = r9
            r8 = r1
            goto L47
        L45:
            r8 = r20
        L47:
            boolean r1 = r2 instanceof p151t2.InterfaceC1932v
            if (r1 == 0) goto L5a
            r1 = r2
            t2.v r1 = (p151t2.InterfaceC1932v) r1
            r4 = r15
            r5 = r16
            r6 = r17
            r2 = r3
            r3 = r14
            r1.mo206h(r2, r3, r4, r5, r6, r7, r8)
        L58:
            r3 = r2
            goto L89
        L5a:
            r1 = r8[r9]
            int r1 = r1 + r16
            r8[r9] = r1
            r1 = r8[r10]
            int r1 = r1 + r17
            r8[r10] = r1
            boolean r1 = r2 instanceof p151t2.InterfaceC1929u
            if (r1 == 0) goto L7a
            r1 = r2
            t2.u r1 = (p151t2.InterfaceC1929u) r1
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r19
            r2 = r3
            r3 = r14
            r1.mo207i(r2, r3, r4, r5, r6, r7)
            goto L58
        L7a:
            if (r19 != 0) goto L89
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            p151t2.AbstractC1878e1.m4249d(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.AbstractMethodError -> L86
            goto L89
        L86:
            java.util.Objects.toString(r2)
        L89:
            if (r0 == 0) goto L98
            r3.getLocationInWindow(r0)
            r14 = r0[r9]
            int r14 = r14 - r11
            r0[r9] = r14
            r14 = r0[r10]
            int r14 = r14 - r12
            r0[r10] = r14
        L98:
            return r10
        L99:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p151t2.C1926t.m4426d(int, int, int, int, int[], int, int[]):boolean");
    }

    /* renamed from: e */
    public final ViewParent m4427e(int i7) {
        if (i7 == 0) {
            return this.f7862a;
        }
        if (i7 != 1) {
            return null;
        }
        return this.f7863b;
    }

    /* renamed from: f */
    public final boolean m4428f(int i7) {
        return m4427e(i7) != null;
    }

    /* renamed from: g */
    public final boolean m4429g(int i7, int i8) {
        boolean zM4251f;
        if (!m4428f(i8)) {
            if (this.f7865d) {
                ViewGroup viewGroup = this.f7864c;
                View view = viewGroup;
                for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z6 = parent instanceof InterfaceC1929u;
                    if (z6) {
                        zM4251f = ((InterfaceC1929u) parent).mo208j(view, viewGroup, i7, i8);
                    } else if (i8 == 0) {
                        try {
                            zM4251f = AbstractC1878e1.m4251f(parent, view, viewGroup, i7);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                        }
                    } else {
                        zM4251f = false;
                    }
                    if (zM4251f) {
                        if (i8 == 0) {
                            this.f7862a = parent;
                        } else if (i8 == 1) {
                            this.f7863b = parent;
                        }
                        if (z6) {
                            ((InterfaceC1929u) parent).mo200a(view, viewGroup, i7, i8);
                        } else if (i8 == 0) {
                            try {
                                AbstractC1878e1.m4250e(parent, view, viewGroup, i7);
                            } catch (AbstractMethodError unused2) {
                                Objects.toString(parent);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m4430h(int i7) {
        ViewParent viewParentM4427e = m4427e(i7);
        if (viewParentM4427e != null) {
            boolean z6 = viewParentM4427e instanceof InterfaceC1929u;
            ViewGroup viewGroup = this.f7864c;
            if (z6) {
                ((InterfaceC1929u) viewParentM4427e).mo205g(i7, viewGroup);
            } else if (i7 == 0) {
                try {
                    AbstractC1878e1.m4252g(viewParentM4427e, viewGroup);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentM4427e);
                }
            }
            if (i7 == 0) {
                this.f7862a = null;
            } else {
                if (i7 != 1) {
                    return;
                }
                this.f7863b = null;
            }
        }
    }
}
