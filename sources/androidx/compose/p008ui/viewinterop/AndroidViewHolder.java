package androidx.compose.p008ui.viewinterop;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC0311i0;
import androidx.lifecycle.InterfaceC0332t;
import p011b1.C0453s;
import p011b1.C0458u0;
import p011b1.InterfaceC0456t0;
import p081k0.InterfaceC1174d;
import p101m5.AbstractC1445k;
import p107n3.InterfaceC1503f;
import p121p1.InterfaceC1585b;
import p151t2.InterfaceC1932v;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p187z.InterfaceC2238i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AndroidViewHolder extends ViewGroup implements InterfaceC1932v, InterfaceC2238i, InterfaceC0456t0 {

    /* renamed from: c */
    public InterfaceC2208a f993c;

    /* renamed from: d */
    public InterfaceC2208a f994d;

    /* renamed from: e */
    public InterfaceC2208a f995e;

    /* renamed from: f */
    public InterfaceC1174d f996f;

    /* renamed from: g */
    public InterfaceC2210c f997g;

    /* renamed from: h */
    public InterfaceC1585b f998h;

    /* renamed from: i */
    public InterfaceC2210c f999i;

    /* renamed from: j */
    public InterfaceC0332t f1000j;

    /* renamed from: k */
    public InterfaceC1503f f1001k;

    /* renamed from: l */
    public InterfaceC2210c f1002l;

    private final C0458u0 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            throw null;
        }
        throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: a */
    public final void mo200a(View view, View view2, int i7, int i8) {
        throw null;
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: b */
    public final void mo201b(View view, int i7, int i8, int[] iArr, int i9) {
        throw null;
    }

    @Override // p187z.InterfaceC2238i
    /* renamed from: c */
    public final void mo671c() {
        this.f995e.invoke();
    }

    @Override // p187z.InterfaceC2238i
    /* renamed from: d */
    public final void mo672d() {
        this.f994d.invoke();
        removeAllViewsInLayout();
    }

    @Override // p011b1.InterfaceC0456t0
    /* renamed from: f */
    public final boolean mo362f() {
        return isAttachedToWindow();
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: g */
    public final void mo205g(int i7, View view) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(null);
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final InterfaceC1585b getDensity() {
        return this.f998h;
    }

    public final View getInteropView() {
        return null;
    }

    public final C0453s getLayoutNode() {
        return null;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        throw null;
    }

    public final InterfaceC0332t getLifecycleOwner() {
        return this.f1000j;
    }

    public final InterfaceC1174d getModifier() {
        return this.f996f;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        throw null;
    }

    public final InterfaceC2210c getOnDensityChanged$ui_release() {
        return this.f999i;
    }

    public final InterfaceC2210c getOnModifierChanged$ui_release() {
        return this.f997g;
    }

    public final InterfaceC2210c getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f1002l;
    }

    public final InterfaceC2208a getRelease() {
        return this.f995e;
    }

    public final InterfaceC2208a getReset() {
        return this.f994d;
    }

    public final InterfaceC1503f getSavedStateRegistryOwner() {
        return this.f1001k;
    }

    public final InterfaceC2208a getUpdate() {
        return this.f993c;
    }

    public final View getView() {
        return null;
    }

    @Override // p151t2.InterfaceC1932v
    /* renamed from: h */
    public final void mo206h(View view, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        throw null;
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: i */
    public final void mo207i(View view, int i7, int i8, int i9, int i10, int i11) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        throw null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        throw null;
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: j */
    public final boolean mo208j(View view, View view2, int i7, int i8) {
        return ((i7 & 2) == 0 && (i7 & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDetachedFromWindow() {
        /*
            r22 = this;
            r1 = r22
            super.onDetachedFromWindow()
            b1.u0 r0 = r1.getSnapshotObserver()
            i0.q r0 = r0.f2510a
            b0.h r2 = r0.f5594f
            monitor-enter(r2)
            b0.h r0 = r0.f5594f     // Catch: java.lang.Throwable -> L99
            int r3 = r0.f2331e     // Catch: java.lang.Throwable -> L99
            r5 = 0
            r6 = 0
        L14:
            if (r5 >= r3) goto L9f
            java.lang.Object[] r7 = r0.f2329c     // Catch: java.lang.Throwable -> L99
            r7 = r7[r5]     // Catch: java.lang.Throwable -> L99
            i0.p r7 = (p065i0.C0995p) r7     // Catch: java.lang.Throwable -> L99
            q.o r8 = r7.f5582f     // Catch: java.lang.Throwable -> L99
            java.lang.Object r8 = r8.m3916g(r1)     // Catch: java.lang.Throwable -> L99
            q.n r8 = (p126q.C1667n) r8     // Catch: java.lang.Throwable -> L99
            if (r8 != 0) goto L29
        L26:
            r16 = r5
            goto L80
        L29:
            java.lang.Object[] r9 = r8.f7213b     // Catch: java.lang.Throwable -> L99
            int[] r10 = r8.f7214c     // Catch: java.lang.Throwable -> L99
            long[] r8 = r8.f7212a     // Catch: java.lang.Throwable -> L99
            int r11 = r8.length     // Catch: java.lang.Throwable -> L99
            int r11 = r11 + (-2)
            if (r11 < 0) goto L26
            r12 = 0
        L35:
            r13 = r8[r12]     // Catch: java.lang.Throwable -> L99
            r16 = r5
            long r4 = ~r13     // Catch: java.lang.Throwable -> L99
            r17 = 7
            long r4 = r4 << r17
            long r4 = r4 & r13
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r17
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L79
            int r4 = r12 - r11
            int r4 = ~r4     // Catch: java.lang.Throwable -> L99
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r15 = 0
        L54:
            if (r15 >= r4) goto L77
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r13 & r18
            r20 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L6e
            int r18 = r12 << 3
            int r18 = r18 + r15
            r19 = r5
            r5 = r9[r18]     // Catch: java.lang.Throwable -> L99
            r18 = r10[r18]     // Catch: java.lang.Throwable -> L99
            r7.m2790e(r1, r5)     // Catch: java.lang.Throwable -> L99
            goto L70
        L6e:
            r19 = r5
        L70:
            long r13 = r13 >> r19
            int r15 = r15 + 1
            r5 = r19
            goto L54
        L77:
            if (r4 != r5) goto L80
        L79:
            if (r12 == r11) goto L80
            int r12 = r12 + 1
            r5 = r16
            goto L35
        L80:
            q.o r4 = r7.f5582f     // Catch: java.lang.Throwable -> L99
            int r4 = r4.f7222e     // Catch: java.lang.Throwable -> L99
            if (r4 == 0) goto L88
            r4 = 1
            goto L89
        L88:
            r4 = 0
        L89:
            if (r4 != 0) goto L8e
            int r6 = r6 + 1
            goto L9b
        L8e:
            if (r6 <= 0) goto L9b
            java.lang.Object[] r4 = r0.f2329c     // Catch: java.lang.Throwable -> L99
            int r5 = r16 - r6
            r7 = r4[r16]     // Catch: java.lang.Throwable -> L99
            r4[r5] = r7     // Catch: java.lang.Throwable -> L99
            goto L9b
        L99:
            r0 = move-exception
            goto Laa
        L9b:
            int r5 = r16 + 1
            goto L14
        L9f:
            java.lang.Object[] r4 = r0.f2329c     // Catch: java.lang.Throwable -> L99
            int r5 = r3 - r6
            p101m5.AbstractC1444j.m3476b0(r4, r5, r3)     // Catch: java.lang.Throwable -> L99
            r0.f2331e = r5     // Catch: java.lang.Throwable -> L99
            monitor-exit(r2)
            return
        Laa:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.viewinterop.AndroidViewHolder.onDetachedFromWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        throw null;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f7, float f8, boolean z6) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f7, float f8) {
        throw null;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z6) {
        InterfaceC2210c interfaceC2210c = this.f1002l;
        if (interfaceC2210c != null) {
            interfaceC2210c.invoke(Boolean.valueOf(z6));
        }
        super.requestDisallowInterceptTouchEvent(z6);
    }

    public final void setDensity(InterfaceC1585b interfaceC1585b) {
        if (interfaceC1585b != this.f998h) {
            this.f998h = interfaceC1585b;
            InterfaceC2210c interfaceC2210c = this.f999i;
            if (interfaceC2210c != null) {
                interfaceC2210c.invoke(interfaceC1585b);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC0332t interfaceC0332t) {
        if (interfaceC0332t != this.f1000j) {
            this.f1000j = interfaceC0332t;
            AbstractC0311i0.m1031e(this, interfaceC0332t);
        }
    }

    public final void setModifier(InterfaceC1174d interfaceC1174d) {
        if (interfaceC1174d != this.f996f) {
            this.f996f = interfaceC1174d;
            InterfaceC2210c interfaceC2210c = this.f997g;
            if (interfaceC2210c != null) {
                interfaceC2210c.invoke(interfaceC1174d);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(InterfaceC2210c interfaceC2210c) {
        this.f999i = interfaceC2210c;
    }

    public final void setOnModifierChanged$ui_release(InterfaceC2210c interfaceC2210c) {
        this.f997g = interfaceC2210c;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(InterfaceC2210c interfaceC2210c) {
        this.f1002l = interfaceC2210c;
    }

    public final void setRelease(InterfaceC2208a interfaceC2208a) {
        this.f995e = interfaceC2208a;
    }

    public final void setReset(InterfaceC2208a interfaceC2208a) {
        this.f994d = interfaceC2208a;
    }

    public final void setSavedStateRegistryOwner(InterfaceC1503f interfaceC1503f) {
        if (interfaceC1503f != this.f1001k) {
            this.f1001k = interfaceC1503f;
            AbstractC1445k.m3494M(this, interfaceC1503f);
        }
    }

    public final void setUpdate(InterfaceC2208a interfaceC2208a) {
        this.f993c = interfaceC2208a;
        throw null;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
