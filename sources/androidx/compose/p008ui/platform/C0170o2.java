package androidx.compose.p008ui.platform;

import android.animation.Animator;
import android.graphics.Rect;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import androidx.cardview.widget.CardView;
import androidx.emoji2.text.C0219b0;
import androidx.emoji2.text.C0221c0;
import androidx.emoji2.text.C0225e0;
import androidx.emoji2.text.C0240t;
import androidx.emoji2.text.InterfaceC0238r;
import androidx.emoji2.text.RunnableC0230j;
import androidx.fragment.app.AbstractC0258f0;
import androidx.fragment.app.AbstractComponentCallbacksC0279q;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.AbstractC0354e1;
import androidx.recyclerview.widget.AbstractC0386p0;
import androidx.recyclerview.widget.C0371k0;
import androidx.recyclerview.widget.C0372k1;
import androidx.recyclerview.widget.C0380n0;
import androidx.recyclerview.widget.C0381n1;
import androidx.recyclerview.widget.C0384o1;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p001a0.C0001a;
import p005a4.RunnableC0049c;
import p010b0.C0416h;
import p011b1.AbstractC0459v;
import p011b1.C0418a0;
import p011b1.C0419b;
import p011b1.C0423d;
import p011b1.C0450q0;
import p011b1.C0453s;
import p011b1.C0468z0;
import p015b5.C0525f;
import p040f.C0790r;
import p040f.LayoutInflaterFactory2C0798z;
import p048g.AbstractC0836a;
import p052g3.C0846a;
import p052g3.C0854i;
import p053g4.C0862g;
import p057h0.InterfaceC0890b;
import p072j.AbstractC1085b;
import p072j.InterfaceC1084a;
import p081k0.AbstractC1173c;
import p090l2.C1353c;
import p091l3.C1372i;
import p093l5.C1386i;
import p093l5.EnumC1380c;
import p094l6.C1401i;
import p094l6.C1418z;
import p094l6.InterfaceC1396e;
import p094l6.InterfaceC1398f;
import p101m5.AbstractC1457w;
import p102m6.C1468k;
import p123p4.C1615e;
import p123p4.InterfaceC1619i;
import p124p5.InterfaceC1634d;
import p126q.AbstractC1664k;
import p126q.C1663j;
import p126q.C1673t;
import p129q2.C1699e;
import p132q5.EnumC1729a;
import p134r.C1732b;
import p138r4.C1777i0;
import p138r4.InterfaceC1775h0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p151t2.C1886g1;
import p151t2.InterfaceC1935w;
import p164v1.C2028e;
import p170w0.C2055e;
import p170w0.C2061k;
import p170w0.C2062l;
import p188z0.InterfaceC2293b;
import p193z5.AbstractC2326h;
import p193z5.C2329k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.o2 */
/* loaded from: classes.dex */
public final class C0170o2 implements InterfaceC0238r, InterfaceC1084a, InterfaceC0890b, InterfaceC1396e, InterfaceC1619i, InterfaceC1935w {

    /* renamed from: c */
    public final /* synthetic */ int f861c;

    /* renamed from: d */
    public Object f862d;

    /* renamed from: e */
    public Object f863e;

    public /* synthetic */ C0170o2(int i7, Object obj) {
        this.f861c = i7;
        this.f863e = obj;
    }

    /* renamed from: K */
    public static int m568K(int i7, int i8) {
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            i9++;
            if (i9 == i8) {
                i10++;
                i9 = 0;
            } else if (i9 > i8) {
                i10++;
                i9 = 1;
            }
        }
        return i9 + 1 > i8 ? i10 + 1 : i10;
    }

    /* renamed from: t */
    public static void m569t(C0453s c0453s) {
        C0418a0 c0418a0 = c0453s.f2498x;
        if (c0418a0.f2333b == 5 && !c0418a0.f2335d && !c0418a0.f2334c && !c0453s.f2474C && c0453s.m1578y()) {
            AbstractC1173c abstractC1173c = c0453s.f2497w.f2400e;
            if ((abstractC1173c.f6081e & 256) != 0) {
                while (abstractC1173c != null) {
                    if ((abstractC1173c.f6080d & 256) != 0) {
                        for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
                            if (abstractC1173c2 instanceof C0419b) {
                                C0419b c0419b = (C0419b) abstractC1173c2;
                                AbstractC0459v.m1605n(c0419b, 256);
                                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier", c0419b.f2349o);
                                throw new ClassCastException();
                            }
                        }
                    }
                    if ((abstractC1173c.f6081e & 256) == 0) {
                        break;
                    } else {
                        abstractC1173c = abstractC1173c.f6083g;
                    }
                }
            }
        }
        int i7 = 0;
        c0453s.f2473B = false;
        C0416h c0416hM1570q = c0453s.m1570q();
        int i8 = c0416hM1570q.f2331e;
        if (i8 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            do {
                m569t((C0453s) objArr[i7]);
                i7++;
            } while (i7 < i8);
        }
    }

    /* renamed from: A */
    public void m570A(boolean z6) {
        AbstractC0258f0 abstractC0258f0 = (AbstractC0258f0) this.f863e;
        FragmentActivity fragmentActivity = abstractC0258f0.f1549n.f1703l;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = abstractC0258f0.f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m570A(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: B */
    public void m571B(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m571B(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: C */
    public void m572C(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m572C(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: D */
    public void m573D(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m573D(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: E */
    public void m574E(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m574E(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: F */
    public void m575F(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m575F(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: G */
    public void m576G(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m576G(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: H */
    public void m577H(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m577H(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: I */
    public void m578I(int i7) {
        int[] iArr = (int[]) this.f862d;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i7, 10) + 1];
            this.f862d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i7 >= iArr.length) {
            int length = iArr.length;
            while (length <= i7) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f862d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f862d;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    /* renamed from: J */
    public View m579J(int i7, int i8, int i9, int i10) {
        View viewM1365u;
        C0381n1 c0381n1 = (C0381n1) this.f863e;
        C0380n0 c0380n0 = (C0380n0) this.f862d;
        int iM1329d = c0380n0.m1329d();
        int iM1328c = c0380n0.m1328c();
        int i11 = i8 > i7 ? 1 : -1;
        View view = null;
        while (i7 != i8) {
            switch (c0380n0.f2071a) {
                case 0:
                    viewM1365u = ((AbstractC0386p0) c0380n0.f2072b).m1365u(i7);
                    break;
                default:
                    viewM1365u = ((AbstractC0386p0) c0380n0.f2072b).m1365u(i7);
                    break;
            }
            int iM1327b = c0380n0.m1327b(viewM1365u);
            int iM1326a = c0380n0.m1326a(viewM1365u);
            c0381n1.f2074b = iM1329d;
            c0381n1.f2075c = iM1328c;
            c0381n1.f2076d = iM1327b;
            c0381n1.f2077e = iM1326a;
            if (i9 != 0) {
                c0381n1.f2073a = i9;
                if (c0381n1.m1330a()) {
                    return viewM1365u;
                }
            }
            if (i10 != 0) {
                c0381n1.f2073a = i10;
                if (c0381n1.m1330a()) {
                    view = viewM1365u;
                }
            }
            i7 += i11;
        }
        return view;
    }

    /* renamed from: L */
    public void m580L() {
        ((SparseIntArray) this.f862d).clear();
    }

    /* renamed from: M */
    public boolean m581M() {
        return !(((C0468z0) ((C0170o2) this.f863e).f863e).isEmpty() && ((C0468z0) ((C0170o2) this.f862d).f863e).isEmpty());
    }

    /* renamed from: N */
    public boolean m582N(View view) {
        C0381n1 c0381n1 = (C0381n1) this.f863e;
        C0380n0 c0380n0 = (C0380n0) this.f862d;
        int iM1329d = c0380n0.m1329d();
        int iM1328c = c0380n0.m1328c();
        int iM1327b = c0380n0.m1327b(view);
        int iM1326a = c0380n0.m1326a(view);
        c0381n1.f2074b = iM1329d;
        c0381n1.f2075c = iM1328c;
        c0381n1.f2076d = iM1327b;
        c0381n1.f2077e = iM1326a;
        c0381n1.f2073a = 24579;
        return c0381n1.m1330a();
    }

    /* renamed from: O */
    public boolean m583O(long j7) {
        Object obj;
        List list = (List) ((C2061k) this.f863e).f8136a;
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i7);
            if (((C2062l) obj).f8138a == j7) {
                break;
            }
            i7++;
        }
        C2062l c2062l = (C2062l) obj;
        if (c2062l != null) {
            return c2062l.f8145h;
        }
        return false;
    }

    /* renamed from: P */
    public void m584P(int i7, int i8) {
        int[] iArr = (int[]) this.f862d;
        if (iArr == null || i7 >= iArr.length) {
            return;
        }
        int i9 = i7 + i8;
        m578I(i9);
        int[] iArr2 = (int[]) this.f862d;
        System.arraycopy(iArr2, i7, iArr2, i9, (iArr2.length - i7) - i8);
        Arrays.fill((int[]) this.f862d, i7, i9, -1);
        ArrayList arrayList = (ArrayList) this.f863e;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0372k1 c0372k1 = (C0372k1) ((ArrayList) this.f863e).get(size);
            int i10 = c0372k1.f2039c;
            if (i10 >= i7) {
                c0372k1.f2039c = i10 + i8;
            }
        }
    }

    /* renamed from: Q */
    public void m585Q(int i7, int i8) {
        int[] iArr = (int[]) this.f862d;
        if (iArr == null || i7 >= iArr.length) {
            return;
        }
        int i9 = i7 + i8;
        m578I(i9);
        int[] iArr2 = (int[]) this.f862d;
        System.arraycopy(iArr2, i9, iArr2, i7, (iArr2.length - i7) - i8);
        int[] iArr3 = (int[]) this.f862d;
        Arrays.fill(iArr3, iArr3.length - i8, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f863e;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0372k1 c0372k1 = (C0372k1) ((ArrayList) this.f863e).get(size);
            int i10 = c0372k1.f2039c;
            if (i10 >= i7) {
                if (i10 < i9) {
                    ((ArrayList) this.f863e).remove(size);
                } else {
                    c0372k1.f2039c = i10 - i8;
                }
            }
        }
    }

    /* renamed from: R */
    public void m586R(C1699e c1699e) {
        Handler handler = (Handler) this.f863e;
        C0001a c0001a = (C0001a) this.f862d;
        int i7 = c1699e.f7315b;
        if (i7 != 0) {
            handler.post(new RunnableC0230j(i7, 3, c0001a));
        } else {
            handler.post(new RunnableC0049c(7, c0001a, c1699e.f7314a));
        }
    }

    /* renamed from: S */
    public C0371k0 m587S(AbstractC0354e1 abstractC0354e1, int i7) {
        C0384o1 c0384o1;
        C0371k0 c0371k0;
        C1673t c1673t = (C1673t) this.f862d;
        int iM3935d = c1673t.m3935d(abstractC0354e1);
        if (iM3935d >= 0 && (c0384o1 = (C0384o1) c1673t.m3940i(iM3935d)) != null) {
            int i8 = c0384o1.f2113a;
            if ((i8 & i7) != 0) {
                int i9 = i8 & (~i7);
                c0384o1.f2113a = i9;
                if (i7 == 4) {
                    c0371k0 = c0384o1.f2114b;
                } else {
                    if (i7 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0371k0 = c0384o1.f2115c;
                }
                if ((i9 & 12) == 0) {
                    c1673t.m3938g(iM3935d);
                    c0384o1.f2113a = 0;
                    c0384o1.f2114b = null;
                    c0384o1.f2115c = null;
                    C0384o1.f2112d.mo4194c(c0384o1);
                }
                return c0371k0;
            }
        }
        return null;
    }

    /* renamed from: T */
    public boolean m588T(C0453s c0453s) {
        if (c0453s.m1577x()) {
            return ((C0468z0) this.f863e).remove(c0453s);
        }
        throw new IllegalStateException("DepthSortedSet.remove called on an unattached node");
    }

    /* renamed from: U */
    public void m589U(AbstractC0354e1 abstractC0354e1) {
        C0384o1 c0384o1 = (C0384o1) ((C1673t) this.f862d).get(abstractC0354e1);
        if (c0384o1 == null) {
            return;
        }
        c0384o1.f2113a &= -2;
    }

    /* renamed from: V */
    public void m590V(AbstractC0354e1 abstractC0354e1) {
        C1663j c1663j = (C1663j) this.f863e;
        int iM3891f = c1663j.m3891f() - 1;
        while (true) {
            if (iM3891f < 0) {
                break;
            }
            if (abstractC0354e1 == c1663j.m3892g(iM3891f)) {
                Object[] objArr = c1663j.f7197e;
                Object obj = objArr[iM3891f];
                Object obj2 = AbstractC1664k.f7199a;
                if (obj != obj2) {
                    objArr[iM3891f] = obj2;
                    c1663j.f7195c = true;
                }
            } else {
                iM3891f--;
            }
        }
        C0384o1 c0384o1 = (C0384o1) ((C1673t) this.f862d).remove(abstractC0354e1);
        if (c0384o1 != null) {
            c0384o1.f2113a = 0;
            c0384o1.f2114b = null;
            c0384o1.f2115c = null;
            C0384o1.f2112d.mo4194c(c0384o1);
        }
    }

    /* renamed from: W */
    public void m591W(int i7, int i8, int i9, int i10) {
        CardView cardView = (CardView) this.f863e;
        cardView.f552f.set(i7, i8, i9, i10);
        Rect rect = cardView.f551e;
        super/*android.view.View*/.setPadding(i7 + rect.left, i8 + rect.top, i9 + rect.right, i10 + rect.bottom);
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: a */
    public int mo592a() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = ((C1615e) this.f862d).f7050d;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = (ExtendedFloatingActionButton) this.f863e;
        int i7 = extendedFloatingActionButton2.f3481J;
        if (i7 != -1) {
            return (i7 == 0 || i7 == -2) ? extendedFloatingActionButton.getMeasuredHeight() : i7;
        }
        if (!(extendedFloatingActionButton2.getParent() instanceof View)) {
            return extendedFloatingActionButton.getMeasuredHeight();
        }
        View view = (View) extendedFloatingActionButton2.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != -2) {
            return (view.getHeight() - ((!(extendedFloatingActionButton2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton2.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingBottom() + view.getPaddingTop());
        }
        return extendedFloatingActionButton.getMeasuredHeight();
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: b */
    public int mo593b() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1615e c1615e = (C1615e) this.f862d;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f863e;
        if (!(extendedFloatingActionButton.getParent() instanceof View)) {
            return c1615e.mo593b();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.width != -2) {
            return (view.getWidth() - ((!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingRight() + view.getPaddingLeft());
        }
        return c1615e.mo593b();
    }

    @Override // androidx.emoji2.text.InterfaceC0238r
    /* renamed from: c */
    public Object mo594c() {
        return (C0225e0) this.f862d;
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: d */
    public boolean mo595d(AbstractC1085b abstractC1085b, MenuItem menuItem) {
        return ((InterfaceC1084a) this.f862d).mo595d(abstractC1085b, menuItem);
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: e */
    public boolean mo596e(AbstractC1085b abstractC1085b, Menu menu) {
        return ((InterfaceC1084a) this.f862d).mo596e(abstractC1085b, menu);
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: f */
    public int mo597f() {
        return ((ExtendedFloatingActionButton) this.f863e).f3474C;
    }

    @Override // androidx.emoji2.text.InterfaceC0238r
    /* renamed from: h */
    public boolean mo598h(CharSequence charSequence, int i7, int i8, C0219b0 c0219b0) {
        if ((c0219b0.f1400c & 4) > 0) {
            return true;
        }
        if (((C0225e0) this.f862d) == null) {
            this.f862d = new C0225e0(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C0525f) this.f863e).getClass();
        ((C0225e0) this.f862d).setSpan(new C0221c0(c0219b0), i7, i8, 33);
        return true;
    }

    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    public Object mo81i(InterfaceC1398f interfaceC1398f, InterfaceC1634d interfaceC1634d) {
        Object objMo81i = ((C1468k) this.f862d).mo81i(new C1401i(new C2329k(), interfaceC1398f, (C1418z) this.f863e), interfaceC1634d);
        return objMo81i == EnumC1729a.f7419c ? objMo81i : C1386i.f6605a;
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: j */
    public int mo599j() {
        return ((ExtendedFloatingActionButton) this.f863e).f3473B;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [f.k, java.lang.Object] */
    @Override // p072j.InterfaceC1084a
    /* renamed from: k */
    public void mo600k(AbstractC1085b abstractC1085b) {
        ((InterfaceC1084a) this.f862d).mo600k(abstractC1085b);
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) this.f863e;
        if (layoutInflaterFactory2C0798z.f5049y != null) {
            layoutInflaterFactory2C0798z.f5038n.getDecorView().removeCallbacks(layoutInflaterFactory2C0798z.f5050z);
        }
        if (layoutInflaterFactory2C0798z.f5048x != null) {
            C1886g1 c1886g1 = layoutInflaterFactory2C0798z.f5001A;
            if (c1886g1 != null) {
                c1886g1.m4266b();
            }
            C1886g1 c1886g1M4459a = AbstractC1945z0.m4459a(layoutInflaterFactory2C0798z.f5048x);
            c1886g1M4459a.m4265a(0.0f);
            layoutInflaterFactory2C0798z.f5001A = c1886g1M4459a;
            c1886g1M4459a.m4268d(new C0790r(2, this));
        }
        layoutInflaterFactory2C0798z.f5040p.onSupportActionModeFinished(layoutInflaterFactory2C0798z.f5047w);
        layoutInflaterFactory2C0798z.f5047w = null;
        ViewGroup viewGroup = layoutInflaterFactory2C0798z.f5003C;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(viewGroup);
        layoutInflaterFactory2C0798z.m2409I();
    }

    @Override // p151t2.InterfaceC1935w
    /* renamed from: l */
    public C1879e2 mo84l(View view, C1879e2 c1879e2) {
        switch (this.f861c) {
            case 24:
                InterfaceC1775h0 interfaceC1775h0 = (InterfaceC1775h0) this.f862d;
                C1777i0 c1777i0 = (C1777i0) this.f863e;
                C1777i0 c1777i02 = new C1777i0();
                c1777i02.f7634a = c1777i0.f7634a;
                c1777i02.f7635b = c1777i0.f7635b;
                c1777i02.f7636c = c1777i0.f7636c;
                c1777i02.f7637d = c1777i0.f7637d;
                return interfaceC1775h0.mo1729c(view, c1879e2, c1777i02);
            default:
                ViewPager viewPager = (ViewPager) this.f863e;
                C1879e2 c1879e2M4468j = AbstractC1945z0.m4468j(view, c1879e2);
                if (c1879e2M4468j.f7805a.mo4230m()) {
                    return c1879e2M4468j;
                }
                Rect rect = (Rect) this.f862d;
                rect.left = c1879e2M4468j.m4256b();
                rect.top = c1879e2M4468j.m4258d();
                rect.right = c1879e2M4468j.m4257c();
                rect.bottom = c1879e2M4468j.m4255a();
                int childCount = viewPager.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    C1879e2 c1879e2M4460b = AbstractC1945z0.m4460b(viewPager.getChildAt(i7), c1879e2M4468j);
                    rect.left = Math.min(c1879e2M4460b.m4256b(), rect.left);
                    rect.top = Math.min(c1879e2M4460b.m4258d(), rect.top);
                    rect.right = Math.min(c1879e2M4460b.m4257c(), rect.right);
                    rect.bottom = Math.min(c1879e2M4460b.m4255a(), rect.bottom);
                }
                return c1879e2M4468j.m4259f(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: m */
    public ViewGroup.LayoutParams mo601m() {
        int i7 = ((ExtendedFloatingActionButton) this.f863e).f3481J;
        if (i7 == 0) {
            i7 = -2;
        }
        return new ViewGroup.LayoutParams(-1, i7);
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: n */
    public boolean mo602n(AbstractC1085b abstractC1085b, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C0798z) this.f863e).f5003C;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(viewGroup);
        return ((InterfaceC1084a) this.f862d).mo602n(abstractC1085b, menu);
    }

    /* renamed from: o */
    public void m603o(C0453s c0453s) {
        if (!c0453s.m1577x()) {
            throw new IllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        ((C0468z0) this.f863e).add(c0453s);
    }

    /* renamed from: p */
    public void m604p(C0453s c0453s, boolean z6) {
        C0170o2 c0170o2 = (C0170o2) this.f862d;
        if (z6) {
            c0170o2.m603o(c0453s);
        } else {
            if (((C0468z0) c0170o2.f863e).contains(c0453s)) {
                return;
            }
            ((C0170o2) this.f863e).m603o(c0453s);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m605q(long r13, java.util.List r15) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f863e
            r.b r0 = (p134r.C1732b) r0
            int r1 = r15.size()
            r2 = 1
            r3 = 0
            r5 = r2
            r4 = r3
        Lc:
            if (r4 >= r1) goto L57
            java.lang.Object r6 = r15.get(r4)
            k0.c r6 = (p081k0.AbstractC1173c) r6
            if (r5 == 0) goto L42
            java.lang.Object r7 = r0.f7427d
            b0.h r7 = (p010b0.C0416h) r7
            int r8 = r7.f2331e
            if (r8 <= 0) goto L33
            java.lang.Object[] r7 = r7.f2329c
            r9 = r3
        L21:
            r10 = r7[r9]
            r11 = r10
            w0.e r11 = (p170w0.C2055e) r11
            k0.c r11 = r11.f8110e
            boolean r11 = p193z5.AbstractC2326h.m5095a(r11, r6)
            if (r11 == 0) goto L2f
            goto L34
        L2f:
            int r9 = r9 + 1
            if (r9 < r8) goto L21
        L33:
            r10 = 0
        L34:
            w0.e r10 = (p170w0.C2055e) r10
            if (r10 == 0) goto L41
            r10.f8116k = r2
            d0.m r0 = r10.f8111f
            r0.m2191a(r13)
            r0 = r10
            goto L54
        L41:
            r5 = r3
        L42:
            w0.e r7 = new w0.e
            r7.<init>(r6)
            d0.m r6 = r7.f8111f
            r6.m2191a(r13)
            java.lang.Object r0 = r0.f7427d
            b0.h r0 = (p010b0.C0416h) r0
            r0.m1427b(r7)
            r0 = r7
        L54:
            int r4 = r4 + 1
            goto Lc
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0170o2.m605q(long, java.util.List):void");
    }

    /* renamed from: r */
    public void m606r(AbstractC0354e1 abstractC0354e1, C0371k0 c0371k0) {
        C1673t c1673t = (C1673t) this.f862d;
        C0384o1 c0384o1M1336a = (C0384o1) c1673t.get(abstractC0354e1);
        if (c0384o1M1336a == null) {
            c0384o1M1336a = C0384o1.m1336a();
            c1673t.put(abstractC0354e1, c0384o1M1336a);
        }
        c0384o1M1336a.f2115c = c0371k0;
        c0384o1M1336a.f2113a |= 8;
    }

    /* renamed from: s */
    public boolean m607s(C0170o2 c0170o2, boolean z6) {
        boolean z7;
        boolean z8;
        C1732b c1732b = (C1732b) this.f863e;
        boolean zMo4032m = c1732b.mo4032m((C1663j) c0170o2.f862d, (InterfaceC2293b) this.f862d, c0170o2, z6);
        C0416h c0416h = (C0416h) c1732b.f7427d;
        if (zMo4032m) {
            int i7 = c0416h.f2331e;
            if (i7 > 0) {
                Object[] objArr = c0416h.f2329c;
                int i8 = 0;
                z7 = false;
                do {
                    z7 = ((C2055e) objArr[i8]).m4612C(c0170o2, z6) || z7;
                    i8++;
                } while (i8 < i7);
            } else {
                z7 = false;
            }
            int i9 = c0416h.f2331e;
            if (i9 > 0) {
                Object[] objArr2 = c0416h.f2329c;
                int i10 = 0;
                z8 = false;
                do {
                    z8 = ((C2055e) objArr2[i10]).m4611B(c0170o2) || z8;
                    i10++;
                } while (i10 < i9);
            } else {
                z8 = false;
            }
            c1732b.mo4033q(c0170o2);
            if (z8 || z7) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f861c) {
            case 8:
                return ((C0468z0) this.f863e).toString();
            case 25:
                return "Bounds{lower=" + ((C1353c) this.f862d) + " upper=" + ((C1353c) this.f863e) + "}";
            case 27:
                String str = "[ ";
                if (((C2028e) this.f862d) != null) {
                    for (int i7 = 0; i7 < 9; i7++) {
                        str = str + ((C2028e) this.f862d).f8061j[i7] + " ";
                    }
                }
                return str + "] " + ((C2028e) this.f862d);
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m608u(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m608u(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: v */
    public void m609v(boolean z6) {
        AbstractC0258f0 abstractC0258f0 = (AbstractC0258f0) this.f863e;
        FragmentActivity fragmentActivity = abstractC0258f0.f1549n.f1703l;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = abstractC0258f0.f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m609v(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: w */
    public void m610w(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m610w(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: x */
    public void m611x(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m611x(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: y */
    public void m612y(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m612y(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: z */
    public void m613z(boolean z6) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = ((AbstractC0258f0) this.f863e).f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            abstractComponentCallbacksC0279q.m996f().f1546k.m613z(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f862d).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z6) {
                throw null;
            }
            throw null;
        }
    }

    public /* synthetic */ C0170o2(int i7, Object obj, Object obj2) {
        this.f861c = i7;
        this.f862d = obj;
        this.f863e = obj2;
    }

    public /* synthetic */ C0170o2(int i7, Object obj, Object obj2, boolean z6) {
        this.f861c = i7;
        this.f863e = obj;
        this.f862d = obj2;
    }

    public /* synthetic */ C0170o2(int i7, boolean z6) {
        this.f861c = i7;
    }

    public C0170o2(int i7) {
        this.f861c = i7;
        switch (i7) {
            case 4:
                this.f862d = new SparseIntArray();
                this.f863e = new SparseIntArray();
                break;
            case 7:
                this.f862d = new C1673t(0);
                this.f863e = new C1663j((Object) null);
                break;
            case 8:
                EnumC1380c[] enumC1380cArr = EnumC1380c.f6597c;
                this.f862d = AbstractC0836a.m2471R(C0423d.f2357c);
                this.f863e = new C0468z0(new C0450q0(1));
                break;
            case 9:
                this.f862d = new C0170o2(8);
                this.f863e = new C0170o2(8);
                break;
            case 11:
                this.f862d = new C0416h(new C0453s[16]);
                break;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                this.f862d = new C1372i(2);
                this.f863e = new C0240t();
                break;
            default:
                this.f862d = new C0416h(new Reference[16]);
                this.f863e = new ReferenceQueue();
                break;
        }
    }

    public C0170o2(InterfaceC2293b interfaceC2293b) {
        this.f861c = 28;
        this.f862d = interfaceC2293b;
        this.f863e = new C1732b(14);
    }

    public C0170o2(AbstractC0258f0 abstractC0258f0) {
        this.f861c = 3;
        this.f862d = new CopyOnWriteArrayList();
        this.f863e = abstractC0258f0;
    }

    public C0170o2(LinkedHashMap linkedHashMap) {
        this.f861c = 15;
        this.f862d = linkedHashMap != null ? AbstractC1457w.m3552W(linkedHashMap) : new LinkedHashMap();
        this.f863e = new LinkedHashMap();
    }

    public C0170o2(C0380n0 c0380n0) {
        this.f861c = 6;
        this.f862d = c0380n0;
        C0381n1 c0381n1 = new C0381n1();
        c0381n1.f2073a = 0;
        this.f863e = c0381n1;
    }

    public C0170o2(EditText editText) {
        this.f861c = 13;
        this.f862d = editText;
        C0854i c0854i = new C0854i(editText);
        this.f863e = c0854i;
        editText.addTextChangedListener(c0854i);
        if (C0846a.f5220b == null) {
            synchronized (C0846a.f5219a) {
                try {
                    if (C0846a.f5220b == null) {
                        C0846a c0846a = new C0846a();
                        try {
                            C0846a.f5221c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C0846a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C0846a.f5220b = c0846a;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C0846a.f5220b);
    }

    public C0170o2(Animation animation) {
        this.f861c = 2;
        this.f862d = animation;
        this.f863e = null;
    }

    public C0170o2(Animator animator) {
        this.f861c = 2;
        this.f862d = null;
        this.f863e = animator;
    }

    public C0170o2(ViewPager viewPager) {
        this.f861c = 26;
        this.f863e = viewPager;
        this.f862d = new Rect();
    }

    public C0170o2(C0862g c0862g, C0862g c0862g2) {
        this.f861c = 14;
        if (c0862g.f5267a <= c0862g2.f5267a) {
            this.f862d = c0862g;
            this.f863e = c0862g2;
            return;
        }
        throw new IllegalArgumentException();
    }
}
