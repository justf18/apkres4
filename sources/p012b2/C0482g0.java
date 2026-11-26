package p012b2;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0175q;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p011b1.InterfaceC0421c;
import p077j4.C1131e;
import p077j4.InterfaceC1132f;
import p121p1.AbstractC1593j;
import p126q.C1669p;
import p187z.InterfaceC2238i;
import p187z.InterfaceC2243j1;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.g0 */
/* loaded from: classes.dex */
public final class C0482g0 {

    /* renamed from: a */
    public final /* synthetic */ int f2673a;

    /* renamed from: b */
    public final Object f2674b;

    /* renamed from: c */
    public final Object f2675c;

    /* renamed from: d */
    public Object f2676d;

    /* renamed from: e */
    public Object f2677e;

    /* renamed from: f */
    public Object f2678f;

    public C0482g0(C0175q c0175q) {
        this.f2673a = 2;
        this.f2674b = c0175q;
        this.f2675c = new LinkedHashSet();
        this.f2676d = new LinkedHashSet();
        this.f2677e = new LinkedHashSet();
        this.f2678f = new C0140h0(11, this);
    }

    /* renamed from: a */
    public void m1651a() {
        Set set = (Set) this.f2674b;
        if (set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                it.remove();
                interfaceC2243j1.mo4915b();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: b */
    public void m1652b() {
        ArrayList arrayList = (ArrayList) this.f2675c;
        Set set = (Set) this.f2674b;
        ArrayList arrayList2 = (ArrayList) this.f2676d;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C1669p c1669p = (C1669p) this.f2678f;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList2.get(size);
                    AbstractC2334p.m5107a(set).remove(obj);
                    if (obj instanceof InterfaceC2243j1) {
                        ((InterfaceC2243j1) obj).mo4916c();
                    }
                    if (obj instanceof InterfaceC2238i) {
                        if (c1669p == null || !c1669p.m3921b(obj)) {
                            ((InterfaceC2238i) obj).mo672d();
                        } else {
                            ((InterfaceC2238i) obj).mo671c();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) arrayList.get(i7);
                set.remove(interfaceC2243j1);
                interfaceC2243j1.mo4914a();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup, j4.f] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1653c(android.graphics.Canvas r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f2676d
            r6 = r0
            android.graphics.Paint r6 = (android.graphics.Paint) r6
            java.lang.Object r0 = r7.f2674b
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            java.lang.Object r1 = r7.f2675c
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            java.lang.Object r2 = r7.f2677e
            j4.e r2 = (p077j4.C1131e) r2
            if (r2 == 0) goto L1f
            float r2 = r2.f5885c
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L1d
            goto L1f
        L1d:
            r2 = 0
            goto L20
        L1f:
            r2 = 1
        L20:
            if (r2 != 0) goto L42
            r0.mo1933d(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L40
            int r0 = r1.getWidth()
            float r4 = (float) r0
            int r0 = r1.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
            goto L5f
        L40:
            r1 = r8
            goto L5f
        L42:
            r0.mo1933d(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L40
            int r0 = r1.getWidth()
            float r4 = (float) r0
            int r0 = r1.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
        L5f:
            java.lang.Object r8 = r7.f2678f
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            if (r8 == 0) goto L9a
            java.lang.Object r0 = r7.f2677e
            j4.e r0 = (p077j4.C1131e) r0
            if (r0 == 0) goto L9a
            android.graphics.Rect r8 = r8.getBounds()
            java.lang.Object r0 = r7.f2677e
            j4.e r0 = (p077j4.C1131e) r0
            float r0 = r0.f5883a
            int r2 = r8.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r0 = r0 - r2
            java.lang.Object r2 = r7.f2677e
            j4.e r2 = (p077j4.C1131e) r2
            float r2 = r2.f5884b
            int r8 = r8.height()
            float r8 = (float) r8
            float r8 = r8 / r3
            float r2 = r2 - r8
            r1.translate(r0, r2)
            java.lang.Object r8 = r7.f2678f
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            r8.draw(r1)
            float r8 = -r0
            float r0 = -r2
            r1.translate(r8, r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p012b2.C0482g0.m1653c(android.graphics.Canvas):void");
    }

    /* renamed from: d */
    public C1131e m1654d() {
        C1131e c1131e = (C1131e) this.f2677e;
        if (c1131e == null) {
            return null;
        }
        C1131e c1131e2 = new C1131e(c1131e);
        if (c1131e2.f5885c == Float.MAX_VALUE) {
            float f7 = c1131e2.f5883a;
            float f8 = c1131e2.f5884b;
            ViewGroup viewGroup = (ViewGroup) this.f2675c;
            c1131e2.f5885c = AbstractC1593j.m3785q(f7, f8, viewGroup.getWidth(), viewGroup.getHeight());
        }
        return c1131e2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, j4.f] */
    /* renamed from: e */
    public boolean m1655e() {
        if (((ViewGroup) this.f2674b).mo1935f()) {
            C1131e c1131e = (C1131e) this.f2677e;
            if (c1131e == null || c1131e.f5885c == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m1656f(LinkedHashSet linkedHashSet, InterfaceC0421c interfaceC0421c) {
        if (linkedHashSet.add(interfaceC0421c)) {
            if (((LinkedHashSet) this.f2677e).size() + ((LinkedHashSet) this.f2676d).size() + ((LinkedHashSet) this.f2675c).size() == 1) {
                ((C0175q) this.f2674b).invoke((C0140h0) this.f2678f);
            }
        }
    }

    /* renamed from: g */
    public void m1657g(Drawable drawable) {
        this.f2678f = drawable;
        ((ViewGroup) this.f2675c).invalidate();
    }

    /* renamed from: h */
    public void m1658h(int i7) {
        ((Paint) this.f2676d).setColor(i7);
        ((ViewGroup) this.f2675c).invalidate();
    }

    /* renamed from: i */
    public void m1659i(C1131e c1131e) {
        ViewGroup viewGroup = (ViewGroup) this.f2675c;
        if (c1131e == null) {
            this.f2677e = null;
        } else {
            C1131e c1131e2 = (C1131e) this.f2677e;
            if (c1131e2 == null) {
                this.f2677e = new C1131e(c1131e);
            } else {
                float f7 = c1131e.f5883a;
                float f8 = c1131e.f5884b;
                float f9 = c1131e.f5885c;
                c1131e2.f5883a = f7;
                c1131e2.f5884b = f8;
                c1131e2.f5885c = f9;
            }
            if (c1131e.f5885c + 1.0E-4f >= AbstractC1593j.m3785q(c1131e.f5883a, c1131e.f5884b, viewGroup.getWidth(), viewGroup.getHeight())) {
                ((C1131e) this.f2677e).f5885c = Float.MAX_VALUE;
            }
        }
        viewGroup.invalidate();
    }

    public String toString() {
        switch (this.f2673a) {
            case 3:
                List list = (List) this.f2677e;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f2674b) + ", mProviderPackage: " + ((String) this.f2675c) + ", mQuery: " + ((String) this.f2676d) + ", mCertificates:");
                for (int i7 = 0; i7 < list.size(); i7++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i7);
                    for (int i8 = 0; i8 < list2.size(); i8++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i8), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0482g0(MotionLayout motionLayout) {
        this.f2673a = 0;
        this.f2675c = new ArrayList();
        this.f2677e = new ArrayList();
        this.f2674b = motionLayout;
    }

    public C0482g0(String str, String str2, String str3, List list) {
        this.f2673a = 3;
        str.getClass();
        this.f2674b = str;
        str2.getClass();
        this.f2675c = str2;
        this.f2676d = str3;
        list.getClass();
        this.f2677e = list;
        this.f2678f = str + "-" + str2 + "-" + str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0482g0(InterfaceC1132f interfaceC1132f) {
        this.f2673a = 1;
        this.f2674b = (ViewGroup) interfaceC1132f;
        View view = (View) interfaceC1132f;
        this.f2675c = (ViewGroup) view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f2676d = paint;
        paint.setColor(0);
    }

    public C0482g0(HashSet hashSet) {
        this.f2673a = 4;
        this.f2674b = hashSet;
        this.f2675c = new ArrayList();
        this.f2676d = new ArrayList();
        this.f2677e = new ArrayList();
    }
}
