package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.List;
import java.util.WeakHashMap;
import p134r.C1732b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p151t2.C1868c;
import p158u2.C1988h;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.f1 */
/* loaded from: classes.dex */
public final class C0357f1 extends C1868c {

    /* renamed from: f */
    public final /* synthetic */ int f1991f;

    /* renamed from: g */
    public final Object f1992g;

    /* renamed from: h */
    public final Object f1993h;

    public C0357f1(C0360g1 c0360g1) {
        this.f1991f = 0;
        this.f1993h = new WeakHashMap();
        this.f1992g = c0360g1;
    }

    @Override // p151t2.C1868c
    /* renamed from: a */
    public final boolean mo1279a(View view, AccessibilityEvent accessibilityEvent) {
        int i7 = this.f1991f;
        View.AccessibilityDelegate accessibilityDelegate = this.f7796c;
        Object obj = this.f1993h;
        switch (i7) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) obj).get(view);
                if (c1868c == null) {
                    break;
                } else {
                    break;
                }
            default:
                DrawerLayout drawerLayout = (DrawerLayout) obj;
                if (accessibilityEvent.getEventType() != 32) {
                    break;
                } else {
                    List<CharSequence> text = accessibilityEvent.getText();
                    View viewM788e = drawerLayout.m788e();
                    if (viewM788e != null) {
                        int iM790g = drawerLayout.m790g(viewM788e);
                        drawerLayout.getClass();
                        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                        int absoluteGravity = Gravity.getAbsoluteGravity(iM790g, AbstractC1893i0.m4298d(drawerLayout));
                        CharSequence charSequence = absoluteGravity == 3 ? drawerLayout.f1357B : absoluteGravity == 5 ? drawerLayout.f1358C : null;
                        if (charSequence != null) {
                            text.add(charSequence);
                            break;
                        }
                    }
                }
                break;
        }
        return accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p151t2.C1868c
    /* renamed from: f */
    public C1732b mo333f(View view) {
        switch (this.f1991f) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                if (c1868c == null) {
                    break;
                } else {
                    break;
                }
        }
        return super.mo333f(view);
    }

    @Override // p151t2.C1868c
    /* renamed from: g */
    public final void mo1280g(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1991f) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                if (c1868c == null) {
                    super.mo1280g(view, accessibilityEvent);
                    break;
                } else {
                    c1868c.mo1280g(view, accessibilityEvent);
                    break;
                }
            default:
                super.mo1280g(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        int i7 = this.f1991f;
        Object obj = this.f1992g;
        View.AccessibilityDelegate accessibilityDelegate = this.f7796c;
        switch (i7) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
                C0360g1 c0360g1 = (C0360g1) obj;
                RecyclerView recyclerView = c0360g1.f1999f;
                RecyclerView recyclerView2 = c0360g1.f1999f;
                if (!recyclerView.m1153L() && recyclerView2.getLayoutManager() != null) {
                    recyclerView2.getLayoutManager().m1351T(view, c1994n);
                    C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                    if (c1868c != null) {
                        c1868c.mo1281h(view, c1994n);
                        break;
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        break;
                    }
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c1994n.f7995a;
                if (DrawerLayout.f1353P) {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                } else {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoObtain);
                    c1994n.f7997c = -1;
                    accessibilityNodeInfo2.setSource(view);
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    Object objM4275f = AbstractC1889h0.m4275f(view);
                    if (objM4275f instanceof View) {
                        c1994n.f7996b = -1;
                        accessibilityNodeInfo2.setParent((View) objM4275f);
                    }
                    Rect rect = (Rect) obj;
                    accessibilityNodeInfoObtain.getBoundsInScreen(rect);
                    accessibilityNodeInfo2.setBoundsInScreen(rect);
                    accessibilityNodeInfo2.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
                    accessibilityNodeInfo2.setPackageName(accessibilityNodeInfoObtain.getPackageName());
                    c1994n.m4540i(accessibilityNodeInfoObtain.getClassName());
                    c1994n.m4543l(accessibilityNodeInfoObtain.getContentDescription());
                    accessibilityNodeInfo2.setEnabled(accessibilityNodeInfoObtain.isEnabled());
                    accessibilityNodeInfo2.setFocused(accessibilityNodeInfoObtain.isFocused());
                    accessibilityNodeInfo2.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
                    accessibilityNodeInfo2.setSelected(accessibilityNodeInfoObtain.isSelected());
                    c1994n.m4533a(accessibilityNodeInfoObtain.getActions());
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i8 = 0; i8 < childCount; i8++) {
                        View childAt = viewGroup.getChildAt(i8);
                        if (DrawerLayout.m780h(childAt)) {
                            accessibilityNodeInfo2.addChild(childAt);
                        }
                    }
                }
                c1994n.m4540i("androidx.drawerlayout.widget.DrawerLayout");
                accessibilityNodeInfo2.setFocusable(false);
                accessibilityNodeInfo2.setFocused(false);
                accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1988h.f7976e.f7989a);
                accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1988h.f7977f.f7989a);
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: i */
    public void mo1282i(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1991f) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                if (c1868c == null) {
                    super.mo1282i(view, accessibilityEvent);
                    break;
                } else {
                    c1868c.mo1282i(view, accessibilityEvent);
                    break;
                }
            default:
                super.mo1282i(view, accessibilityEvent);
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: j */
    public final boolean mo1283j(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1991f) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(viewGroup);
                if (c1868c == null) {
                    break;
                } else {
                    break;
                }
            default:
                if (DrawerLayout.f1353P || DrawerLayout.m780h(view)) {
                    break;
                }
                break;
        }
        return this.f7796c.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // p151t2.C1868c
    /* renamed from: k */
    public boolean mo1284k(View view, int i7, Bundle bundle) {
        switch (this.f1991f) {
            case 0:
                C0360g1 c0360g1 = (C0360g1) this.f1992g;
                RecyclerView recyclerView = c0360g1.f1999f;
                RecyclerView recyclerView2 = c0360g1.f1999f;
                if (!recyclerView.m1153L() && recyclerView2.getLayoutManager() != null) {
                    C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                    if (c1868c == null ? !super.mo1284k(view, i7, bundle) : !c1868c.mo1284k(view, i7, bundle)) {
                        C0398v0 c0398v0 = recyclerView2.getLayoutManager().f2118b.f1869d;
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return super.mo1284k(view, i7, bundle);
    }

    @Override // p151t2.C1868c
    /* renamed from: l */
    public void mo1285l(View view, int i7) {
        switch (this.f1991f) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                if (c1868c == null) {
                    super.mo1285l(view, i7);
                    break;
                } else {
                    c1868c.mo1285l(view, i7);
                    break;
                }
            default:
                super.mo1285l(view, i7);
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: m */
    public void mo1286m(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1991f) {
            case 0:
                C1868c c1868c = (C1868c) ((WeakHashMap) this.f1993h).get(view);
                if (c1868c == null) {
                    super.mo1286m(view, accessibilityEvent);
                    break;
                } else {
                    c1868c.mo1286m(view, accessibilityEvent);
                    break;
                }
            default:
                super.mo1286m(view, accessibilityEvent);
                break;
        }
    }

    public C0357f1(DrawerLayout drawerLayout) {
        this.f1991f = 1;
        this.f1993h = drawerLayout;
        this.f1992g = new Rect();
    }
}
