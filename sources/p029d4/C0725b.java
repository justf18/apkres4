package p029d4;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p040f.C0776i0;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p087l.C1245f;
import p087l.C1270k;
import p136r2.C1741f;
import p138r4.InterfaceC1775h0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d4.b */
/* loaded from: classes.dex */
public final class C0725b implements InterfaceC1775h0, InterfaceC1169y {

    /* renamed from: c */
    public boolean f4631c;

    /* renamed from: d */
    public final Object f4632d;

    public /* synthetic */ C0725b(Object obj) {
        this.f4632d = obj;
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: a */
    public void mo75a(MenuC1157m menuC1157m, boolean z6) {
        C1270k c1270k;
        C0776i0 c0776i0 = (C0776i0) this.f4632d;
        if (this.f4631c) {
            return;
        }
        this.f4631c = true;
        ActionMenuView actionMenuView = c0776i0.f4905a.f6324a.f516c;
        if (actionMenuView != null && (c1270k = actionMenuView.f293v) != null) {
            c1270k.m3188e();
            C1245f c1245f = c1270k.f6318w;
            if (c1245f != null && c1245f.m3055b()) {
                c1245f.f6073i.dismiss();
            }
        }
        c0776i0.f4906b.onPanelClosed(108, menuC1157m);
        this.f4631c = false;
    }

    /* renamed from: b */
    public boolean m2285b() {
        return this.f4631c;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    @Override // p138r4.InterfaceC1775h0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p151t2.C1879e2 mo1729c(android.view.View r12, p151t2.C1879e2 r13, p138r4.C1777i0 r14) {
        /*
            r11 = this;
            t2.b2 r0 = r13.f7805a
            r1 = 7
            l2.c r1 = r0.mo4215f(r1)
            r2 = 32
            l2.c r0 = r0.mo4215f(r2)
            java.lang.Object r2 = r11.f4632d
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r2
            int r3 = r1.f6530b
            int r4 = r1.f6531c
            int r5 = r1.f6529a
            r2.f3244y = r3
            boolean r3 = p138r4.AbstractC1769e0.m4091l(r12)
            int r6 = r12.getPaddingBottom()
            int r7 = r12.getPaddingLeft()
            int r8 = r12.getPaddingRight()
            boolean r9 = r2.f3236q
            if (r9 == 0) goto L36
            int r6 = r13.m4255a()
            r2.f3243x = r6
            int r10 = r14.f7637d
            int r6 = r6 + r10
        L36:
            boolean r10 = r2.f3237r
            if (r10 == 0) goto L42
            if (r3 == 0) goto L3f
            int r7 = r14.f7636c
            goto L41
        L3f:
            int r7 = r14.f7634a
        L41:
            int r7 = r7 + r5
        L42:
            boolean r10 = r2.f3238s
            if (r10 == 0) goto L4f
            if (r3 == 0) goto L4b
            int r14 = r14.f7634a
            goto L4d
        L4b:
            int r14 = r14.f7636c
        L4d:
            int r8 = r14 + r4
        L4f:
            android.view.ViewGroup$LayoutParams r14 = r12.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
            boolean r3 = r2.f3240u
            r10 = 1
            if (r3 == 0) goto L62
            int r3 = r14.leftMargin
            if (r3 == r5) goto L62
            r14.leftMargin = r5
            r3 = r10
            goto L63
        L62:
            r3 = 0
        L63:
            boolean r5 = r2.f3241v
            if (r5 == 0) goto L6e
            int r5 = r14.rightMargin
            if (r5 == r4) goto L6e
            r14.rightMargin = r4
            r3 = r10
        L6e:
            boolean r4 = r2.f3242w
            if (r4 == 0) goto L7b
            int r4 = r14.topMargin
            int r1 = r1.f6530b
            if (r4 == r1) goto L7b
            r14.topMargin = r1
            goto L7c
        L7b:
            r10 = r3
        L7c:
            if (r10 == 0) goto L81
            r12.setLayoutParams(r14)
        L81:
            int r14 = r12.getPaddingTop()
            r12.setPadding(r7, r14, r8, r6)
            boolean r12 = r11.f4631c
            if (r12 == 0) goto L90
            int r14 = r0.f6532d
            r2.f3234o = r14
        L90:
            if (r9 != 0) goto L96
            if (r12 == 0) goto L95
            goto L96
        L95:
            return r13
        L96:
            r2.m1869Q()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p029d4.C0725b.mo1729c(android.view.View, t2.e2, r4.i0):t2.e2");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m2286d(java.lang.CharSequence r7, int r8) {
        /*
            r6 = this;
            if (r7 == 0) goto L48
            if (r8 < 0) goto L48
            int r0 = r7.length()
            int r0 = r0 - r8
            if (r0 < 0) goto L48
            java.lang.Object r0 = r6.f4632d
            r2.f r0 = (p136r2.C1741f) r0
            if (r0 != 0) goto L16
            boolean r7 = r6.m2285b()
            return r7
        L16:
            r0.getClass()
            r0 = 0
            r1 = 2
            r2 = r0
            r3 = r1
        L1d:
            r4 = 1
            if (r2 >= r8) goto L3d
            if (r3 != r1) goto L3d
            char r3 = r7.charAt(r2)
            byte r3 = java.lang.Character.getDirectionality(r3)
            d4.b r5 = p136r2.AbstractC1742g.f7448a
            if (r3 == 0) goto L39
            if (r3 == r4) goto L37
            if (r3 == r1) goto L37
            switch(r3) {
                case 14: goto L39;
                case 15: goto L39;
                case 16: goto L37;
                case 17: goto L37;
                default: goto L35;
            }
        L35:
            r3 = r1
            goto L3a
        L37:
            r3 = r0
            goto L3a
        L39:
            r3 = r4
        L3a:
            int r2 = r2 + 1
            goto L1d
        L3d:
            if (r3 == 0) goto L47
            if (r3 == r4) goto L46
            boolean r7 = r6.m2285b()
            return r7
        L46:
            return r0
        L47:
            return r4
        L48:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p029d4.C0725b.m2286d(java.lang.CharSequence, int):boolean");
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: j */
    public boolean mo82j(MenuC1157m menuC1157m) {
        ((C0776i0) this.f4632d).f4906b.onMenuOpened(108, menuC1157m);
        return true;
    }

    public C0725b(C1741f c1741f, boolean z6) {
        this(c1741f);
        this.f4631c = z6;
    }

    public C0725b(BottomSheetBehavior bottomSheetBehavior, boolean z6) {
        this.f4632d = bottomSheetBehavior;
        this.f4631c = z6;
    }
}
