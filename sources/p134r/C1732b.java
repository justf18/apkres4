package p134r;

import android.R;
import android.content.ClipData;
import android.content.ClipDescription;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p008ui.platform.AbstractC0147j;
import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.compose.p008ui.platform.C0211z;
import androidx.emoji2.text.C0241u;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.navigationrail.NavigationRailView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p010b0.C0416h;
import p014b4.RunnableC0506a;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;
import p090l2.C1353c;
import p112o0.AbstractC1538f;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p126q.AbstractC1664k;
import p126q.C1663j;
import p135r0.AbstractC1734b;
import p135r0.C1733a;
import p135r0.C1735c;
import p138r4.AbstractC1769e0;
import p138r4.C1777i0;
import p138r4.InterfaceC1772g;
import p138r4.InterfaceC1775h0;
import p144s2.AbstractC1841b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p151t2.C1867b2;
import p151t2.C1869c0;
import p151t2.C1879e2;
import p151t2.C1888h;
import p151t2.InterfaceC1876e;
import p151t2.InterfaceC1884g;
import p151t2.InterfaceC1935w;
import p158u2.C1994n;
import p158u2.C1995o;
import p170w0.C2055e;
import p170w0.C2059i;
import p170w0.C2060j;
import p170w0.C2061k;
import p170w0.C2062l;
import p172w2.C2083f;
import p188z0.InterfaceC2293b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r.b */
/* loaded from: classes.dex */
public class C1732b implements InterfaceC1585b, InterfaceC1772g, InterfaceC1935w, InterfaceC1876e, InterfaceC1884g, InterfaceC1155k, InterfaceC1775h0 {

    /* renamed from: c */
    public final /* synthetic */ int f7426c;

    /* renamed from: d */
    public final Object f7427d;

    public /* synthetic */ C1732b(int i7, Object obj) {
        this.f7426c = i7;
        this.f7427d = obj;
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: a */
    public ClipData mo4026a() {
        return ((ContentInfo) this.f7427d).getClip();
    }

    @Override // p121p1.InterfaceC1585b
    /* renamed from: b */
    public float mo1466b() {
        return ((C1733a) this.f7427d).f7428a.mo1466b();
    }

    @Override // p151t2.InterfaceC1876e
    public C1888h build() {
        return new C1888h(new C1732b(((ContentInfo.Builder) this.f7427d).build()));
    }

    @Override // p138r4.InterfaceC1775h0
    /* renamed from: c */
    public C1879e2 mo1729c(View view, C1879e2 c1879e2, C1777i0 c1777i0) {
        boolean zM4271b;
        boolean zM4271b2;
        boolean zM4271b3;
        C1353c c1353cMo4215f = c1879e2.f7805a.mo4215f(7);
        NavigationRailView navigationRailView = (NavigationRailView) this.f7427d;
        Boolean bool = navigationRailView.f3669j;
        if (bool != null) {
            zM4271b = bool.booleanValue();
        } else {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            zM4271b = AbstractC1889h0.m4271b(navigationRailView);
        }
        if (zM4271b) {
            c1777i0.f7635b += c1353cMo4215f.f6530b;
        }
        Boolean bool2 = navigationRailView.f3670k;
        if (bool2 != null) {
            zM4271b2 = bool2.booleanValue();
        } else {
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            zM4271b2 = AbstractC1889h0.m4271b(navigationRailView);
        }
        if (zM4271b2) {
            c1777i0.f7637d += c1353cMo4215f.f6532d;
        }
        Boolean bool3 = navigationRailView.f3671l;
        if (bool3 != null) {
            zM4271b3 = bool3.booleanValue();
        } else {
            WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
            zM4271b3 = AbstractC1889h0.m4271b(navigationRailView);
        }
        if (zM4271b3) {
            c1777i0.f7634a += AbstractC1769e0.m4091l(view) ? c1353cMo4215f.f6531c : c1353cMo4215f.f6529a;
        }
        int i7 = c1777i0.f7634a;
        int i8 = c1777i0.f7635b;
        int i9 = c1777i0.f7636c;
        int i10 = c1777i0.f7637d;
        WeakHashMap weakHashMap4 = AbstractC1945z0.f7889a;
        AbstractC1893i0.m4305k(view, i7, i8, i9, i10);
        return c1879e2;
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: d */
    public int mo4027d() {
        return ((ContentInfo) this.f7427d).getFlags();
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: f */
    public ContentInfo mo4028f() {
        return (ContentInfo) this.f7427d;
    }

    @Override // p151t2.InterfaceC1876e
    /* renamed from: g */
    public void mo4029g(Uri uri) {
        ((ContentInfo.Builder) this.f7427d).setLinkUri(uri);
    }

    @Override // p121p1.InterfaceC1585b
    public float getDensity() {
        return ((C1733a) this.f7427d).f7428a.getDensity();
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: i */
    public int mo4030i() {
        return ((ContentInfo) this.f7427d).getSource();
    }

    @Override // p151t2.InterfaceC1876e
    /* renamed from: j */
    public void mo4031j(int i7) {
        ((ContentInfo.Builder) this.f7427d).setFlags(i7);
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        int i7 = this.f7426c;
        Object obj = this.f7427d;
        switch (i7) {
            case 10:
                NavigationBarView navigationBarView = (NavigationBarView) obj;
                int i8 = NavigationBarView.f3645g;
                navigationBarView.getClass();
                navigationBarView.getClass();
                break;
            default:
                ((NavigationView) obj).getClass();
                break;
        }
        return false;
    }

    @Override // p151t2.InterfaceC1935w
    /* renamed from: l */
    public C1879e2 mo84l(View view, C1879e2 c1879e2) {
        C1879e2 c1879e22;
        int i7 = this.f7426c;
        Object obj = this.f7427d;
        switch (i7) {
            case 3:
                ScrimInsetsFrameLayout scrimInsetsFrameLayout = (ScrimInsetsFrameLayout) obj;
                if (scrimInsetsFrameLayout.f3555d == null) {
                    scrimInsetsFrameLayout.f3555d = new Rect();
                }
                Rect rect = scrimInsetsFrameLayout.f3555d;
                int iM4256b = c1879e2.m4256b();
                C1867b2 c1867b2 = c1879e2.f7805a;
                rect.set(iM4256b, c1879e2.m4258d(), c1879e2.m4257c(), c1879e2.m4255a());
                scrimInsetsFrameLayout.mo1973e(c1879e2);
                scrimInsetsFrameLayout.setWillNotDraw(c1867b2.mo4227j().equals(C1353c.f6528e) || scrimInsetsFrameLayout.f3554c == null);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4280k(scrimInsetsFrameLayout);
                return c1867b2.mo4222c();
            case 17:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                c1879e22 = AbstractC1889h0.m4271b(appBarLayout) ? c1879e2 : null;
                if (!AbstractC1841b.m4190a(appBarLayout.f3059i, c1879e22)) {
                    appBarLayout.f3059i = c1879e22;
                    if (appBarLayout.f3074x != null && appBarLayout.getTopInset() > 0) {
                        z = true;
                    }
                    appBarLayout.setWillNotDraw(!z);
                    appBarLayout.requestLayout();
                }
                return c1879e2;
            default:
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) obj;
                WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                c1879e22 = AbstractC1889h0.m4271b(collapsingToolbarLayout) ? c1879e2 : null;
                if (!AbstractC1841b.m4190a(collapsingToolbarLayout.f3085C, c1879e22)) {
                    collapsingToolbarLayout.f3085C = c1879e22;
                    collapsingToolbarLayout.requestLayout();
                }
                return c1879e2.f7805a.mo4222c();
        }
    }

    /* renamed from: m */
    public boolean mo4032m(C1663j c1663j, InterfaceC2293b interfaceC2293b, C0170o2 c0170o2, boolean z6) {
        C0416h c0416h = (C0416h) this.f7427d;
        int i7 = c0416h.f2331e;
        if (i7 <= 0) {
            return false;
        }
        Object[] objArr = c0416h.f2329c;
        int i8 = 0;
        boolean z7 = false;
        do {
            z7 = ((C2055e) objArr[i8]).mo4032m(c1663j, interfaceC2293b, c0170o2, z6) || z7;
            i8++;
        } while (i8 < i7);
        return z7;
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    public void mo88p(MenuC1157m menuC1157m) {
        int i7 = this.f7426c;
    }

    /* renamed from: q */
    public void mo4033q(C0170o2 c0170o2) {
        C0416h c0416h = (C0416h) this.f7427d;
        int i7 = c0416h.f2331e;
        while (true) {
            i7--;
            if (-1 >= i7) {
                return;
            }
            if (((C2055e) c0416h.f2329c[i7]).f8111f.f4316c == 0) {
                c0416h.m1435j(i7);
            }
        }
    }

    /* renamed from: r */
    public C1994n mo1692r(int i7) {
        return null;
    }

    /* renamed from: s */
    public C1994n mo1693s(int i7) {
        return null;
    }

    @Override // p151t2.InterfaceC1876e
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f7427d).setExtras(bundle);
    }

    /* renamed from: t */
    public void mo4034t() {
        View view = (View) this.f7427d;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public String toString() {
        switch (this.f7426c) {
            case 6:
                return "ContentInfoCompat{" + ((ContentInfo) this.f7427d) + "}";
            default:
                return super.toString();
        }
    }

    /* renamed from: w */
    public boolean mo1694w(int i7, int i8, Bundle bundle) {
        return false;
    }

    /* renamed from: x */
    public C0170o2 m4035x(C2061k c2061k, AndroidComposeView androidComposeView) {
        int i7;
        long jM307y;
        long j7;
        boolean z6;
        C1663j c1663j = (C1663j) this.f7427d;
        List list = (List) c2061k.f8136a;
        C1663j c1663j2 = new C1663j(list.size());
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            C2062l c2062l = (C2062l) list.get(i8);
            long j8 = c2062l.f8138a;
            C2060j c2060j = (C2060j) c1663j.m3887b(j8);
            if (c2060j == null) {
                i7 = i8;
                j7 = c2062l.f8139b;
                jM307y = c2062l.f8141d;
                z6 = false;
            } else {
                long j9 = c2060j.f8133a;
                boolean z7 = c2060j.f8135c;
                i7 = i8;
                jM307y = androidComposeView.m307y(c2060j.f8134b);
                j7 = j9;
                z6 = z7;
            }
            long j10 = c2062l.f8138a;
            List list2 = list;
            int i9 = size;
            c1663j2.m3890e(j10, new C2059i(j10, c2062l.f8139b, c2062l.f8141d, c2062l.f8142e, c2062l.f8143f, j7, jM307y, z6, c2062l.f8144g, c2062l.f8146i, c2062l.f8147j, c2062l.f8148k));
            boolean z8 = c2062l.f8142e;
            if (z8) {
                c1663j.m3890e(j8, new C2060j(c2062l.f8139b, c2062l.f8140c, z8));
            } else {
                int iM4023b = AbstractC1731a.m4023b(c1663j.f7196d, c1663j.f7198f, j8);
                if (iM4023b >= 0) {
                    Object[] objArr = c1663j.f7197e;
                    Object obj = objArr[iM4023b];
                    Object obj2 = AbstractC1664k.f7199a;
                    if (obj != obj2) {
                        objArr[iM4023b] = obj2;
                        c1663j.f7195c = true;
                    }
                }
            }
            i8 = i7 + 1;
            list = list2;
            size = i9;
        }
        return new C0170o2(29, c1663j2, c2061k);
    }

    /* renamed from: y */
    public void m4036y() {
        int i7 = 0;
        while (true) {
            C0416h c0416h = (C0416h) this.f7427d;
            if (i7 >= c0416h.f2331e) {
                return;
            }
            C2055e c2055e = (C2055e) c0416h.f2329c[i7];
            if (c2055e.f8110e.f6090n) {
                i7++;
                c2055e.m4036y();
            } else {
                c0416h.m1435j(i7);
                c2055e.m4610A();
            }
        }
    }

    /* renamed from: z */
    public void mo4037z() {
        View viewFindViewById;
        View view = (View) this.f7427d;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new RunnableC0506a(2, viewFindViewById));
    }

    public C1732b(int i7) {
        this.f7426c = i7;
        switch (i7) {
            case 1:
                C1735c c1735c = new C1735c();
                long j7 = AbstractC1538f.f6920a;
                C1733a c1733a = new C1733a();
                c1733a.f7428a = AbstractC1734b.f7432a;
                c1733a.f7429b = EnumC1594k.f7007c;
                c1733a.f7430c = c1735c;
                c1733a.f7431d = j7;
                this.f7427d = c1733a;
                break;
            case 9:
                if (Build.VERSION.SDK_INT < 26) {
                    this.f7427d = new C0211z(this);
                    break;
                } else {
                    this.f7427d = new C1995o(this);
                    break;
                }
            case 14:
                this.f7427d = new C0416h(new C2055e[16]);
                break;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                this.f7427d = new C1663j((Object) null);
                break;
            default:
                this.f7427d = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    public C1732b(ViewGroup viewGroup) {
        this.f7426c = 4;
        this.f7427d = viewGroup.getOverlay();
    }

    public C1732b(View view) {
        this.f7426c = 8;
        if (Build.VERSION.SDK_INT >= 30) {
            C1869c0 c1869c0 = new C1869c0(7, view);
            c1869c0.f7798e = view;
            this.f7427d = c1869c0;
            return;
        }
        this.f7427d = new C1732b(7, view);
    }

    public C1732b(WindowInsetsController windowInsetsController) {
        this.f7426c = 8;
        C1869c0 c1869c0 = new C1869c0(7, null);
        c1869c0.f7799f = windowInsetsController;
        this.f7427d = c1869c0;
    }

    public C1732b(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f7426c = 16;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f7427d = new C2083f(uri, clipDescription, uri2);
        } else {
            this.f7427d = new C0241u(uri, clipDescription, uri2, 14);
        }
    }

    public C1732b(ContentInfo contentInfo) {
        this.f7426c = 6;
        contentInfo.getClass();
        this.f7427d = AbstractC0147j.m432g(contentInfo);
    }

    /* renamed from: u */
    private final void m4024u(MenuC1157m menuC1157m) {
    }

    /* renamed from: v */
    private final void m4025v(MenuC1157m menuC1157m) {
    }

    public C1732b(ClipData clipData, int i7) {
        this.f7426c = 5;
        this.f7427d = AbstractC0147j.m430e(clipData, i7);
    }
}
