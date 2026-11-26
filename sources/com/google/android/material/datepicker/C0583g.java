package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.drawerlayout.widget.DrawerLayout;
import p151t2.C1868c;
import p158u2.AbstractC1996p;
import p158u2.C1988h;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes.dex */
public final class C0583g extends C1868c {

    /* renamed from: f */
    public final /* synthetic */ int f3390f;

    public /* synthetic */ C0583g(int i7) {
        this.f3390f = i7;
    }

    @Override // p151t2.C1868c
    /* renamed from: g */
    public void mo1280g(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f3390f) {
            case 4:
                super.mo1280g(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                AbstractC1996p.m4549c(accessibilityEvent, nestedScrollView.getScrollX());
                AbstractC1996p.m4550d(accessibilityEvent, nestedScrollView.getScrollRange());
                break;
            default:
                super.mo1280g(view, accessibilityEvent);
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        int scrollRange;
        switch (this.f3390f) {
            case 0:
                this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                c1994n.m4541j(null);
                break;
            case 1:
                this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                c1994n.m4545n(false);
                break;
            case 2:
                this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                c1994n.m4541j(null);
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
                this.f7796c.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (!DrawerLayout.m780h(view)) {
                    c1994n.f7996b = -1;
                    accessibilityNodeInfo.setParent(null);
                    break;
                }
                break;
            default:
                this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                c1994n.m4540i(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    c1994n.m4545n(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        c1994n.m4534b(C1988h.f7982k);
                        c1994n.m4534b(C1988h.f7986o);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        c1994n.m4534b(C1988h.f7981j);
                        c1994n.m4534b(C1988h.f7987p);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    @Override // p151t2.C1868c
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1284k(android.view.View r5, int r6, android.os.Bundle r7) {
        /*
            r4 = this;
            int r0 = r4.f3390f
            switch(r0) {
                case 4: goto La;
                default: goto L5;
            }
        L5:
            boolean r5 = super.mo1284k(r5, r6, r7)
            return r5
        La:
            boolean r7 = super.mo1284k(r5, r6, r7)
            r0 = 1
            if (r7 == 0) goto L13
            goto La1
        L13:
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            boolean r7 = r5.isEnabled()
            r1 = 0
            if (r7 != 0) goto L1e
            goto La0
        L1e:
            int r7 = r5.getHeight()
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Matrix r3 = r5.getMatrix()
            boolean r3 = r3.isIdentity()
            if (r3 == 0) goto L3b
            boolean r3 = r5.getGlobalVisibleRect(r2)
            if (r3 == 0) goto L3b
            int r7 = r2.height()
        L3b:
            r2 = 4096(0x1000, float:5.74E-42)
            if (r6 == r2) goto L75
            r2 = 8192(0x2000, float:1.148E-41)
            if (r6 == r2) goto L4e
            r2 = 16908344(0x1020038, float:2.3877386E-38)
            if (r6 == r2) goto L4e
            r2 = 16908346(0x102003a, float:2.3877392E-38)
            if (r6 == r2) goto L75
            goto La0
        L4e:
            int r6 = r5.getPaddingBottom()
            int r7 = r7 - r6
            int r6 = r5.getPaddingTop()
            int r7 = r7 - r6
            int r6 = r5.getScrollY()
            int r6 = r6 - r7
            int r6 = java.lang.Math.max(r6, r1)
            int r7 = r5.getScrollY()
            if (r6 == r7) goto La0
            int r7 = r5.getScrollX()
            int r1 = r1 - r7
            int r7 = r5.getScrollY()
            int r6 = r6 - r7
            r5.m777u(r1, r6, r0)
            goto La1
        L75:
            int r6 = r5.getPaddingBottom()
            int r7 = r7 - r6
            int r6 = r5.getPaddingTop()
            int r7 = r7 - r6
            int r6 = r5.getScrollY()
            int r6 = r6 + r7
            int r7 = r5.getScrollRange()
            int r6 = java.lang.Math.min(r6, r7)
            int r7 = r5.getScrollY()
            if (r6 == r7) goto La0
            int r7 = r5.getScrollX()
            int r1 = r1 - r7
            int r7 = r5.getScrollY()
            int r6 = r6 - r7
            r5.m777u(r1, r6, r0)
            goto La1
        La0:
            r0 = r1
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C0583g.mo1284k(android.view.View, int, android.os.Bundle):boolean");
    }
}
