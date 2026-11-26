package p021c5;

import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000a.AbstractC0000a;
import p043f2.AbstractC0818b;
import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c5.e */
/* loaded from: classes.dex */
public final class C0561e extends AbstractC0000a {

    /* renamed from: k */
    public final /* synthetic */ int f3040k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC0818b f3041l;

    public /* synthetic */ C0561e(AbstractC0818b abstractC0818b, int i7) {
        this.f3040k = i7;
        this.f3041l = abstractC0818b;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: O */
    public int mo50O(View view) {
        switch (this.f3040k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3041l;
                return sideSheetBehavior.f3746n + sideSheetBehavior.f3749q;
            default:
                return super.mo50O(view);
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: P */
    public int mo51P() {
        switch (this.f3040k) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3041l;
                return bottomSheetBehavior.f3198K ? bottomSheetBehavior.f3209V : bottomSheetBehavior.f3196I;
            default:
                return super.mo51P();
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: e0 */
    public final void mo62e0(int i7) {
        switch (this.f3040k) {
            case 0:
                if (i7 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3041l;
                    if (sideSheetBehavior.f3741i) {
                        sideSheetBehavior.m2012x(1);
                        break;
                    }
                }
                break;
            default:
                if (i7 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3041l;
                    if (bottomSheetBehavior.f3200M) {
                        bottomSheetBehavior.m1862J(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: f0 */
    public final void mo63f0(View view, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f3040k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3041l;
                WeakReference weakReference = sideSheetBehavior.f3751s;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f3735c.mo72x0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f3756x;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f3735c.mo66l(i7);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw AbstractC0068h.m147g(it);
                }
                return;
            default:
                ((BottomSheetBehavior) this.f3041l).m1855A(i8);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // p000a.AbstractC0000a
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo64g0(android.view.View r6, float r7, float r8) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p021c5.C0561e.mo64g0(android.view.View, float, float):void");
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: n */
    public final int mo67n(int i7, View view) {
        switch (this.f3040k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3041l;
                return AbstractC1445k.m3515n(i7, sideSheetBehavior.f3735c.mo46G(), sideSheetBehavior.f3735c.mo45F());
            default:
                return view.getLeft();
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: o */
    public final int mo68o(int i7, View view) {
        switch (this.f3040k) {
            case 0:
                return view.getTop();
            default:
                return AbstractC1445k.m3515n(i7, ((BottomSheetBehavior) this.f3041l).m1856D(), mo51P());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    @Override // p000a.AbstractC0000a
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo70u0(int r5, android.view.View r6) {
        /*
            r4 = this;
            int r0 = r4.f3040k
            switch(r0) {
                case 0: goto L41;
                default: goto L5;
            }
        L5:
            f2.b r0 = r4.f3041l
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r0
            int r1 = r0.f3201N
            r2 = 1
            if (r1 != r2) goto Lf
            goto L3f
        Lf:
            boolean r3 = r0.f3221e0
            if (r3 == 0) goto L14
            goto L3f
        L14:
            r3 = 3
            if (r1 != r3) goto L31
            int r1 = r0.f3217c0
            if (r1 != r5) goto L31
            java.lang.ref.WeakReference r5 = r0.f3212Y
            if (r5 == 0) goto L26
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            goto L27
        L26:
            r5 = 0
        L27:
            if (r5 == 0) goto L31
            r1 = -1
            boolean r5 = r5.canScrollVertically(r1)
            if (r5 == 0) goto L31
            goto L3f
        L31:
            java.lang.System.currentTimeMillis()
            java.lang.ref.WeakReference r5 = r0.f3210W
            if (r5 == 0) goto L3f
            java.lang.Object r5 = r5.get()
            if (r5 != r6) goto L3f
            goto L40
        L3f:
            r2 = 0
        L40:
            return r2
        L41:
            f2.b r5 = r4.f3041l
            com.google.android.material.sidesheet.SideSheetBehavior r5 = (com.google.android.material.sidesheet.SideSheetBehavior) r5
            int r0 = r5.f3742j
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L4c
            goto L57
        L4c:
            java.lang.ref.WeakReference r5 = r5.f3750r
            if (r5 == 0) goto L57
            java.lang.Object r5 = r5.get()
            if (r5 != r6) goto L57
            r1 = r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p021c5.C0561e.mo70u0(int, android.view.View):boolean");
    }
}
