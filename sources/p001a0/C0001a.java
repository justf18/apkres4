package p001a0;

import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.AbstractC0321n0;
import androidx.lifecycle.C0315k0;
import androidx.lifecycle.InterfaceC0327q0;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p015b5.C0525f;
import p037e4.InterfaceC0747a;
import p040f.C0774h0;
import p043f2.C0821e;
import p052g3.C0852g;
import p076j3.C1125c;
import p076j3.C1126d;
import p080k.C1149f;
import p080k.C1159o;
import p080k.InterfaceC1155k;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p080k.RunnableC1147e;
import p080k.SubMenuC1150f0;
import p080k.ViewOnKeyListenerC1151g;
import p087l.C1239d3;
import p087l.C1270k;
import p087l.InterfaceC1223a2;
import p087l.InterfaceC1259h3;
import p087l.InterfaceC1285n;
import p087l.InterfaceC1315t0;
import p091l3.InterfaceC1367d;
import p094l6.InterfaceC1396e;
import p120p0.AbstractC1569b;
import p120p0.C1568a;
import p126q.AbstractC1671r;
import p126q.C1668o;
import p126q.C1669p;
import p139r5.AbstractC1801g;
import p144s2.AbstractC1841b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p151t2.C1867b2;
import p151t2.C1879e2;
import p151t2.InterfaceC1935w;
import p158u2.InterfaceC2005y;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.a */
/* loaded from: classes.dex */
public class C0001a implements InterfaceC2005y, InterfaceC0747a, InterfaceC1935w, InterfaceC0327q0, InterfaceC1223a2, InterfaceC1169y, InterfaceC1155k, InterfaceC1315t0, InterfaceC1367d, InterfaceC1396e {

    /* renamed from: c */
    public final /* synthetic */ int f8c;

    /* renamed from: d */
    public Object f9d;

    public /* synthetic */ C0001a(int i7, Object obj) {
        this.f8c = i7;
        this.f9d = obj;
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: a */
    public void mo75a(MenuC1157m menuC1157m, boolean z6) {
        if (menuC1157m instanceof SubMenuC1150f0) {
            ((SubMenuC1150f0) menuC1157m).f5957z.mo3014k().m3028c(false);
        }
        InterfaceC1169y interfaceC1169y = ((C1270k) this.f9d).f6302g;
        if (interfaceC1169y != null) {
            interfaceC1169y.mo75a(menuC1157m, z6);
        }
    }

    @Override // p087l.InterfaceC1223a2
    /* renamed from: c */
    public void mo76c(MenuC1157m menuC1157m, C1159o c1159o) {
        ViewOnKeyListenerC1151g viewOnKeyListenerC1151g = (ViewOnKeyListenerC1151g) this.f9d;
        Handler handler = viewOnKeyListenerC1151g.f5964h;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC1151g.f5966j;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            } else if (menuC1157m == ((C1149f) arrayList.get(i7)).f5954b) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 == -1) {
            return;
        }
        int i8 = i7 + 1;
        handler.postAtTime(new RunnableC1147e(this, i8 < arrayList.size() ? (C1149f) arrayList.get(i8) : null, c1159o, menuC1157m), menuC1157m, SystemClock.uptimeMillis() + 200);
    }

    @Override // p158u2.InterfaceC2005y
    /* renamed from: d */
    public boolean mo77d(View view) {
        switch (this.f8c) {
            case 1:
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f9d;
                if (swipeDismissBehavior.mo1835w(view)) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    boolean z6 = AbstractC1893i0.m4298d(view) == 1;
                    int i7 = swipeDismissBehavior.f3148f;
                    view.offsetLeftAndRight((!(i7 == 0 && z6) && (i7 != 1 || z6)) ? view.getWidth() : -view.getWidth());
                    view.setAlpha(0.0f);
                    break;
                }
                break;
            default:
                DrawerLayout drawerLayout = (DrawerLayout) this.f9d;
                if (DrawerLayout.m782j(view) && drawerLayout.m789f(view) != 2) {
                    drawerLayout.m785b(view, true);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.lifecycle.InterfaceC0327q0
    /* renamed from: e */
    public AbstractC0321n0 mo78e(Class cls, C1125c c1125c) {
        C0315k0 c0315k0 = null;
        for (C1126d c1126d : (C1126d[]) this.f9d) {
            if (c1126d.f5876a.equals(cls)) {
                c0315k0 = new C0315k0();
            }
        }
        if (c0315k0 != null) {
            return c0315k0;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    @Override // p087l.InterfaceC1223a2
    /* renamed from: f */
    public void mo79f(MenuC1157m menuC1157m, MenuItem menuItem) {
        ((ViewOnKeyListenerC1151g) this.f9d).f5964h.removeCallbacksAndMessages(menuC1157m);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [r5.g, y5.e] */
    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo81i(p094l6.InterfaceC1398f r7, p124p5.InterfaceC1634d r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p094l6.C1388a
            if (r0 == 0) goto L13
            r0 = r8
            l6.a r0 = (p094l6.C1388a) r0
            int r1 = r0.f6611i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6611i = r1
            goto L18
        L13:
            l6.a r0 = new l6.a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f6609g
            q5.a r1 = p132q5.EnumC1729a.f7419c
            int r2 = r0.f6611i
            l5.i r3 = p093l5.C1386i.f6605a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            m6.r r7 = r0.f6608f
            p048g.AbstractC0836a.m2485d0(r8)     // Catch: java.lang.Throwable -> L2b
            goto L56
        L2b:
            r8 = move-exception
            goto L60
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            p048g.AbstractC0836a.m2485d0(r8)
            m6.r r8 = new m6.r
            p5.i r2 = r0.f7694d
            p193z5.AbstractC2326h.m5096b(r2)
            r8.<init>(r7, r2)
            r0.f6608f = r8     // Catch: java.lang.Throwable -> L5e
            r0.f6611i = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r6.f9d     // Catch: java.lang.Throwable -> L5e
            r5.g r7 = (p139r5.AbstractC1801g) r7     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L5e
            if (r7 != r1) goto L51
            goto L52
        L51:
            r7 = r3
        L52:
            if (r7 != r1) goto L55
            return r1
        L55:
            r7 = r8
        L56:
            r7.mo4101i()
            return r3
        L5a:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L60
        L5e:
            r7 = move-exception
            goto L5a
        L60:
            r7.mo4101i()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p001a0.C0001a.mo81i(l6.f, p5.d):java.lang.Object");
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: j */
    public boolean mo82j(MenuC1157m menuC1157m) {
        C1270k c1270k = (C1270k) this.f9d;
        if (menuC1157m == c1270k.f6300e) {
            return false;
        }
        c1270k.f6297A = ((SubMenuC1150f0) menuC1157m).f5956A.f6028a;
        InterfaceC1169y interfaceC1169y = c1270k.f6302g;
        if (interfaceC1169y != null) {
            return interfaceC1169y.mo82j(menuC1157m);
        }
        return false;
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        InterfaceC1285n interfaceC1285n = ((ActionMenuView) this.f9d).f288C;
        if (interfaceC1285n != null) {
            Toolbar toolbar = ((C1239d3) interfaceC1285n).f6234c;
            Iterator it = toolbar.f502I.f7845b.iterator();
            if (it.hasNext()) {
                throw AbstractC0068h.m147g(it);
            }
            InterfaceC1259h3 interfaceC1259h3 = toolbar.f504K;
            if (interfaceC1259h3 != null ? ((C0774h0) interfaceC1259h3).f4902c.f4906b.onMenuItemSelected(0, menuItem) : false) {
                return true;
            }
        }
        return false;
    }

    @Override // p151t2.InterfaceC1935w
    /* renamed from: l */
    public C1879e2 mo84l(View view, C1879e2 c1879e2) {
        C1867b2 c1867b2 = c1879e2.f7805a;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f9d;
        if (!AbstractC1841b.m4190a(coordinatorLayout.f1289p, c1879e2)) {
            coordinatorLayout.f1289p = c1879e2;
            boolean z6 = c1879e2.m4258d() > 0;
            coordinatorLayout.f1290q = z6;
            coordinatorLayout.setWillNotDraw(!z6 && coordinatorLayout.getBackground() == null);
            if (!c1867b2.mo4230m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = coordinatorLayout.getChildAt(i7);
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    if (AbstractC1889h0.m4271b(childAt) && ((C0821e) childAt.getLayoutParams()).f5136a != null && c1867b2.mo4230m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return c1879e2;
    }

    @Override // p091l3.InterfaceC1367d
    /* renamed from: m */
    public void mo85m(int i7, Object obj) {
        if (i7 == 6 || i7 == 7 || i7 == 8) {
        }
        ((ProfileInstallReceiver) this.f9d).setResultCode(i7);
    }

    /* renamed from: o */
    public void m87o(Object obj, Object obj2) {
        C1668o c1668o = (C1668o) this.f9d;
        int iM3913d = c1668o.m3913d(obj);
        boolean z6 = iM3913d < 0;
        Object obj3 = z6 ? null : c1668o.f7220c[iM3913d];
        if (obj3 != null) {
            if (obj3 instanceof C1669p) {
                ((C1669p) obj3).m3920a(obj2);
            } else if (obj3 != obj2) {
                C1669p c1669p = new C1669p();
                c1669p.m3920a(obj3);
                c1669p.m3920a(obj2);
                obj2 = c1669p;
            }
            obj2 = obj3;
        }
        if (!z6) {
            c1668o.f7220c[iM3913d] = obj2;
            return;
        }
        int i7 = ~iM3913d;
        c1668o.f7219b[i7] = obj;
        c1668o.f7220c[i7] = obj2;
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    public void mo88p(MenuC1157m menuC1157m) {
        InterfaceC1155k interfaceC1155k = ((ActionMenuView) this.f9d).f295x;
        if (interfaceC1155k != null) {
            interfaceC1155k.mo88p(menuC1157m);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
    
        r20 = r7;
        r7 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0099, code lost:
    
        if (((r5 & ((~r5) << 6)) & r13) == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m89q(java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p001a0.C0001a.m89q(java.lang.Object, java.lang.Object):boolean");
    }

    /* renamed from: r */
    public void m90r(Object obj) {
        long[] jArr;
        long[] jArr2;
        long j7;
        char c7;
        long j8;
        int i7;
        boolean zM3925f;
        long[] jArr3;
        C1668o c1668o = (C1668o) this.f9d;
        long[] jArr4 = c1668o.f7218a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j9 = jArr4[i8];
            char c8 = 7;
            long j10 = -9187201950435737472L;
            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8;
                int i10 = 8 - ((~(i8 - length)) >>> 31);
                int i11 = 0;
                while (i11 < i10) {
                    if ((j9 & 255) < 128) {
                        int i12 = (i8 << 3) + i11;
                        c7 = c8;
                        Object obj2 = c1668o.f7219b[i12];
                        Object obj3 = c1668o.f7220c[i12];
                        j8 = j10;
                        if (obj3 instanceof C1669p) {
                            C1669p c1669p = (C1669p) obj3;
                            Object[] objArr = c1669p.f7225b;
                            long[] jArr5 = c1669p.f7224a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                j7 = j9;
                                int i13 = i9;
                                int i14 = 0;
                                while (true) {
                                    long j11 = jArr5[i14];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j11) << c7) & j11 & j8) != j8) {
                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j11 & 255) < 128) {
                                                int i17 = (i14 << 3) + i16;
                                                jArr3 = jArr4;
                                                if (objArr2[i17] == obj) {
                                                    c1669p.m3926g(i17);
                                                }
                                            } else {
                                                jArr3 = jArr4;
                                            }
                                            j11 >>= i13;
                                            i16++;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i15 != i13) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i14 == length2) {
                                        break;
                                    }
                                    i14++;
                                    objArr = objArr2;
                                    jArr5 = jArr6;
                                    jArr4 = jArr2;
                                    i13 = 8;
                                }
                            } else {
                                jArr2 = jArr4;
                                j7 = j9;
                            }
                            zM3925f = c1669p.m3925f();
                        } else {
                            jArr2 = jArr4;
                            j7 = j9;
                            AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1", obj3);
                            zM3925f = obj3 == obj;
                        }
                        if (zM3925f) {
                            c1668o.m3917h(i12);
                        }
                        i7 = 8;
                    } else {
                        jArr2 = jArr4;
                        j7 = j9;
                        c7 = c8;
                        j8 = j10;
                        i7 = i9;
                    }
                    j9 = j7 >> i7;
                    i11++;
                    i9 = i7;
                    c8 = c7;
                    j10 = j8;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                if (i10 != i9) {
                    return;
                }
            } else {
                jArr = jArr4;
            }
            if (i8 == length) {
                return;
            }
            i8++;
            jArr4 = jArr;
        }
    }

    public /* synthetic */ C0001a(int i7, boolean z6) {
        this.f8c = i7;
    }

    public C0001a(int i7) {
        C0525f c0525f;
        this.f8c = i7;
        switch (i7) {
            case 3:
                this.f9d = new SparseArray(10);
                break;
            case 4:
                long[] jArr = AbstractC1671r.f7230a;
                this.f9d = new C1668o();
                break;
            case 14:
                if (Build.VERSION.SDK_INT >= 28) {
                    c0525f = new C0525f(23);
                } else {
                    c0525f = new C0525f(24);
                }
                this.f9d = c0525f;
                break;
            case 25:
                this.f9d = new WeakHashMap();
                break;
            case 27:
                C1568a c1568a = new C1568a();
                c1568a.f6952a = AbstractC1569b.f6953a;
                this.f9d = c1568a;
                break;
            default:
                this.f9d = new C0024x();
                break;
        }
    }

    public C0001a(C1126d[] c1126dArr) {
        this.f8c = 15;
        AbstractC2326h.m5099e("initializers", c1126dArr);
        this.f9d = c1126dArr;
    }

    public C0001a(TextView textView) {
        this.f8c = 13;
        this.f9d = new C0852g(textView);
    }

    public C0001a(EditText editText) {
        this.f8c = 12;
        this.f9d = new C0170o2(editText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0001a(InterfaceC2212e interfaceC2212e) {
        this.f8c = 23;
        this.f9d = (AbstractC1801g) interfaceC2212e;
    }

    @Override // p087l.InterfaceC1315t0
    /* renamed from: h */
    public void mo80h(int i7) {
    }

    @Override // p087l.InterfaceC1315t0
    /* renamed from: n */
    public void mo86n(int i7) {
    }
}
