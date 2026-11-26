package p013b3;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p015b5.C0525f;
import p134r.C1732b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p151t2.C1868c;
import p158u2.AbstractC1982b;
import p158u2.AbstractC1997q;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b3.b */
/* loaded from: classes.dex */
public abstract class AbstractC0503b extends C1868c {

    /* renamed from: p */
    public static final Rect f2820p = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: q */
    public static final C0525f f2821q = new C0525f(9);

    /* renamed from: r */
    public static final C0525f f2822r = new C0525f(10);

    /* renamed from: j */
    public final AccessibilityManager f2827j;

    /* renamed from: k */
    public final View f2828k;

    /* renamed from: l */
    public C0502a f2829l;

    /* renamed from: f */
    public final Rect f2823f = new Rect();

    /* renamed from: g */
    public final Rect f2824g = new Rect();

    /* renamed from: h */
    public final Rect f2825h = new Rect();

    /* renamed from: i */
    public final int[] f2826i = new int[2];

    /* renamed from: m */
    public int f2830m = Integer.MIN_VALUE;

    /* renamed from: n */
    public int f2831n = Integer.MIN_VALUE;

    /* renamed from: o */
    public int f2832o = Integer.MIN_VALUE;

    public AbstractC0503b(View view) {
        this.f2828k = view;
        this.f2827j = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1889h0.m4272c(view) == 0) {
            AbstractC1889h0.m4288s(view, 1);
        }
    }

    /* renamed from: A */
    public final boolean m1695A(int i7) {
        int i8;
        View view = this.f2828k;
        if ((!view.isFocused() && !view.requestFocus()) || (i8 = this.f2831n) == i7) {
            return false;
        }
        if (i8 != Integer.MIN_VALUE) {
            m1697n(i8);
        }
        if (i7 == Integer.MIN_VALUE) {
            return false;
        }
        this.f2831n = i7;
        mo1709z(i7, true);
        m1696B(i7, 8);
        return true;
    }

    /* renamed from: B */
    public final void m1696B(int i7, int i8) {
        View view;
        ViewParent parent;
        if (i7 == Integer.MIN_VALUE || !this.f2827j.isEnabled() || (parent = (view = this.f2828k).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, m1698o(i7, i8));
    }

    @Override // p151t2.C1868c
    /* renamed from: f */
    public final C1732b mo333f(View view) {
        if (this.f2829l == null) {
            this.f2829l = new C0502a(this);
        }
        return this.f2829l;
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
        mo1707x(c1994n);
    }

    /* renamed from: n */
    public final boolean m1697n(int i7) {
        if (this.f2831n != i7) {
            return false;
        }
        this.f2831n = Integer.MIN_VALUE;
        mo1709z(i7, false);
        m1696B(i7, 8);
        return true;
    }

    /* renamed from: o */
    public final AccessibilityEvent m1698o(int i7, int i8) {
        View view = this.f2828k;
        if (i7 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i8);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i8);
        C1994n c1994nM1705v = m1705v(i7);
        accessibilityEventObtain2.getText().add(c1994nM1705v.m4538g());
        AccessibilityNodeInfo accessibilityNodeInfo = c1994nM1705v.f7995a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        AbstractC1997q.m4551a(accessibilityEventObtain2, view, i7);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    /* renamed from: p */
    public final C1994n m1699p(int i7) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        C1994n c1994n = new C1994n(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        c1994n.m4540i("android.view.View");
        Rect rect = f2820p;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        c1994n.f7996b = -1;
        View view = this.f2828k;
        accessibilityNodeInfoObtain.setParent(view);
        mo1708y(i7, c1994n);
        if (c1994n.m4538g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f2824g;
        c1994n.m4537f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        c1994n.f7997c = i7;
        accessibilityNodeInfoObtain.setSource(view, i7);
        if (this.f2830m == i7) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            c1994n.m4533a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            c1994n.m4533a(64);
        }
        boolean z6 = this.f2831n == i7;
        if (z6) {
            c1994n.m4533a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            c1994n.m4533a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z6);
        int[] iArr = this.f2826i;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f2823f;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            c1994n.m4537f(rect3);
            if (c1994n.f7996b != -1) {
                C1994n c1994n2 = new C1994n(AccessibilityNodeInfo.obtain());
                for (int i8 = c1994n.f7996b; i8 != -1; i8 = c1994n2.f7996b) {
                    c1994n2.f7996b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = c1994n2.f7995a;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    mo1708y(i8, c1994n2);
                    c1994n2.m4537f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f2825h;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = c1994n.f7995a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view2 = (View) parent;
                            if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                break;
                            }
                            parent = view2.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfo2.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return c1994n;
    }

    /* renamed from: q */
    public final boolean m1700q(MotionEvent motionEvent) {
        int i7;
        AccessibilityManager accessibilityManager = this.f2827j;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iMo1701r = mo1701r(motionEvent.getX(), motionEvent.getY());
            int i8 = this.f2832o;
            if (i8 != iMo1701r) {
                this.f2832o = iMo1701r;
                m1696B(iMo1701r, 128);
                m1696B(i8, 256);
            }
            if (iMo1701r == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i7 = this.f2832o) == Integer.MIN_VALUE) {
                return false;
            }
            if (i7 != Integer.MIN_VALUE) {
                this.f2832o = Integer.MIN_VALUE;
                m1696B(Integer.MIN_VALUE, 128);
                m1696B(i7, 256);
                return true;
            }
        }
        return true;
    }

    /* renamed from: r */
    public abstract int mo1701r(float f7, float f8);

    /* renamed from: s */
    public abstract void mo1702s(ArrayList arrayList);

    /* renamed from: t */
    public final void m1703t(int i7) {
        View view;
        ViewParent parent;
        if (i7 == Integer.MIN_VALUE || !this.f2827j.isEnabled() || (parent = (view = this.f2828k).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventM1698o = m1698o(i7, 2048);
        AbstractC1982b.m4494b(accessibilityEventM1698o, 0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventM1698o);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a5  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1704u(int r19, android.graphics.Rect r20) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p013b3.AbstractC0503b.m1704u(int, android.graphics.Rect):boolean");
    }

    /* renamed from: v */
    public final C1994n m1705v(int i7) {
        if (i7 != -1) {
            return m1699p(i7);
        }
        View view = this.f2828k;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        C1994n c1994n = new C1994n(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        mo1702s(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            c1994n.f7995a.addChild(view, ((Integer) arrayList.get(i8)).intValue());
        }
        return c1994n;
    }

    /* renamed from: w */
    public abstract boolean mo1706w(int i7, int i8, Bundle bundle);

    /* renamed from: y */
    public abstract void mo1708y(int i7, C1994n c1994n);

    /* renamed from: x */
    public void mo1707x(C1994n c1994n) {
    }

    /* renamed from: z */
    public void mo1709z(int i7, boolean z6) {
    }
}
