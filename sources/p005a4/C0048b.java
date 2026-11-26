package p005a4;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a4.b */
/* loaded from: classes.dex */
public final class C0048b extends AbstractC0000a {

    /* renamed from: k */
    public int f93k;

    /* renamed from: l */
    public int f94l = -1;

    /* renamed from: m */
    public final /* synthetic */ SwipeDismissBehavior f95m;

    public C0048b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f95m = swipeDismissBehavior;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: O */
    public final int mo50O(View view) {
        return view.getWidth();
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: d0 */
    public final void mo61d0(int i7, View view) {
        this.f94l = i7;
        this.f93k = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f95m;
            swipeDismissBehavior.f3147e = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f3147e = false;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: f0 */
    public final void mo63f0(View view, int i7, int i8) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f95m;
        float f7 = width * swipeDismissBehavior.f3149g;
        float width2 = view.getWidth() * swipeDismissBehavior.f3150h;
        float fAbs = Math.abs(i7 - this.f93k);
        if (fAbs <= f7) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f7) / (width2 - f7))), 1.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    @Override // p000a.AbstractC0000a
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo64g0(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f94l = r11
            int r11 = r9.getWidth()
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 0
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r8.f95m
            r4 = 1
            if (r1 == 0) goto L39
            java.util.WeakHashMap r5 = p151t2.AbstractC1945z0.f7889a
            int r5 = p151t2.AbstractC1893i0.m4298d(r9)
            if (r5 != r4) goto L1a
            r5 = r4
            goto L1b
        L1a:
            r5 = r2
        L1b:
            int r6 = r3.f3148f
            r7 = 2
            if (r6 != r7) goto L21
            goto L52
        L21:
            if (r6 != 0) goto L2d
            if (r5 == 0) goto L2a
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L67
            goto L52
        L2a:
            if (r1 <= 0) goto L67
            goto L52
        L2d:
            if (r6 != r4) goto L67
            if (r5 == 0) goto L34
            if (r1 <= 0) goto L67
            goto L52
        L34:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L67
            goto L52
        L39:
            int r1 = r9.getLeft()
            int r5 = r8.f93k
            int r1 = r1 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r1 = java.lang.Math.abs(r1)
            if (r1 < r5) goto L67
        L52:
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 < 0) goto L61
            int r10 = r9.getLeft()
            int r0 = r8.f93k
            if (r10 >= r0) goto L5f
            goto L61
        L5f:
            int r0 = r0 + r11
            goto L65
        L61:
            int r10 = r8.f93k
            int r0 = r10 - r11
        L65:
            r2 = r4
            goto L69
        L67:
            int r0 = r8.f93k
        L69:
            b3.d r10 = r3.f3145c
            int r11 = r9.getTop()
            boolean r10 = r10.m1725p(r0, r11)
            if (r10 == 0) goto L7f
            a4.c r10 = new a4.c
            r10.<init>(r3, r9, r2)
            java.util.WeakHashMap r11 = p151t2.AbstractC1945z0.f7889a
            p151t2.AbstractC1889h0.m4282m(r9, r10)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p005a4.C0048b.mo64g0(android.view.View, float, float):void");
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: n */
    public final int mo67n(int i7, View view) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z6 = AbstractC1893i0.m4298d(view) == 1;
        int i8 = this.f95m.f3148f;
        if (i8 == 0) {
            if (z6) {
                width = this.f93k - view.getWidth();
                width2 = this.f93k;
            } else {
                width = this.f93k;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i8 != 1) {
            width = this.f93k - view.getWidth();
            width2 = view.getWidth() + this.f93k;
        } else if (z6) {
            width = this.f93k;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f93k - view.getWidth();
            width2 = this.f93k;
        }
        return Math.min(Math.max(width, i7), width2);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: o */
    public final int mo68o(int i7, View view) {
        return view.getTop();
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: u0 */
    public final boolean mo70u0(int i7, View view) {
        int i8 = this.f94l;
        return (i8 == -1 || i8 == i7) && this.f95m.mo1835w(view);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: e0 */
    public final void mo62e0(int i7) {
    }
}
