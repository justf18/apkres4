package androidx.emoji2.text;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.viewpager2.widget.ViewPager2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import p044f3.C0825a;
import p044f3.C0826b;
import p072j.AbstractC1085b;
import p072j.C1090g;
import p072j.InterfaceC1084a;
import p080k.MenuC1144c0;
import p080k.MenuC1157m;
import p080k.MenuItemC1164t;
import p106n2.InterfaceMenuItemC1497a;
import p121p1.AbstractC1593j;
import p126q.C1659f;
import p126q.C1663j;
import p126q.C1673t;
import p144s2.C1842c;
import p151t2.AbstractC1945z0;
import p158u2.C1988h;
import p166v3.C2039j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.y */
/* loaded from: classes.dex */
public final class C0245y implements InterfaceC1084a {

    /* renamed from: c */
    public final Object f1463c;

    /* renamed from: d */
    public final Object f1464d;

    /* renamed from: e */
    public Object f1465e;

    /* renamed from: f */
    public final Object f1466f;

    public C0245y(int i7) {
        switch (i7) {
            case 3:
                this.f1463c = new C1659f(0);
                this.f1464d = new SparseArray();
                this.f1465e = new C1663j((Object) null);
                this.f1466f = new C1659f(0);
                break;
            default:
                this.f1463c = new C1842c(10);
                this.f1464d = new C1673t(0);
                this.f1465e = new ArrayList();
                this.f1466f = new HashSet();
                break;
        }
    }

    /* renamed from: a */
    public void m892a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((C1673t) this.f1464d).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                m892a(arrayList2.get(i7), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* renamed from: b */
    public C1090g m893b(AbstractC1085b abstractC1085b) {
        ArrayList arrayList = (ArrayList) this.f1465e;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C1090g c1090g = (C1090g) arrayList.get(i7);
            if (c1090g != null && c1090g.f5796b == abstractC1085b) {
                return c1090g;
            }
        }
        C1090g c1090g2 = new C1090g((Context) this.f1464d, abstractC1085b);
        arrayList.add(c1090g2);
        return c1090g2;
    }

    /* renamed from: c */
    public void m894c() {
        int itemCount;
        C2039j c2039j = (C2039j) this.f1464d;
        C2039j c2039j2 = (C2039j) this.f1463c;
        ViewPager2 viewPager2 = (ViewPager2) this.f1466f;
        int i7 = R.id.accessibilityActionPageLeft;
        AbstractC1945z0.m4471m(R.id.accessibilityActionPageLeft, viewPager2);
        AbstractC1945z0.m4467i(0, viewPager2);
        AbstractC1945z0.m4471m(R.id.accessibilityActionPageRight, viewPager2);
        AbstractC1945z0.m4467i(0, viewPager2);
        AbstractC1945z0.m4471m(R.id.accessibilityActionPageUp, viewPager2);
        AbstractC1945z0.m4467i(0, viewPager2);
        AbstractC1945z0.m4471m(R.id.accessibilityActionPageDown, viewPager2);
        AbstractC1945z0.m4467i(0, viewPager2);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.f2309t) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.f2295f < itemCount - 1) {
                AbstractC1945z0.m4472n(viewPager2, new C1988h(R.id.accessibilityActionPageDown, (String) null), null, c2039j2);
            }
            if (viewPager2.f2295f > 0) {
                AbstractC1945z0.m4472n(viewPager2, new C1988h(R.id.accessibilityActionPageUp, (String) null), null, c2039j);
                return;
            }
            return;
        }
        boolean z6 = viewPager2.f2298i.m1343A() == 1;
        int i8 = z6 ? 16908360 : 16908361;
        if (z6) {
            i7 = 16908361;
        }
        if (viewPager2.f2295f < itemCount - 1) {
            AbstractC1945z0.m4472n(viewPager2, new C1988h(i8, (String) null), null, c2039j2);
        }
        if (viewPager2.f2295f > 0) {
            AbstractC1945z0.m4472n(viewPager2, new C1988h(i7, (String) null), null, c2039j);
        }
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: d */
    public boolean mo595d(AbstractC1085b abstractC1085b, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f1463c).onActionItemClicked(m893b(abstractC1085b), new MenuItemC1164t((Context) this.f1464d, (InterfaceMenuItemC1497a) menuItem));
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: e */
    public boolean mo596e(AbstractC1085b abstractC1085b, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f1463c;
        C1090g c1090gM893b = m893b(abstractC1085b);
        C1673t c1673t = (C1673t) this.f1466f;
        Menu menuC1144c0 = (Menu) c1673t.get(menu);
        if (menuC1144c0 == null) {
            menuC1144c0 = new MenuC1144c0((Context) this.f1464d, (MenuC1157m) menu);
            c1673t.put(menu, menuC1144c0);
        }
        return callback.onCreateActionMode(c1090gM893b, menuC1144c0);
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: k */
    public void mo600k(AbstractC1085b abstractC1085b) {
        ((ActionMode.Callback) this.f1463c).onDestroyActionMode(m893b(abstractC1085b));
    }

    @Override // p072j.InterfaceC1084a
    /* renamed from: n */
    public boolean mo602n(AbstractC1085b abstractC1085b, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f1463c;
        C1090g c1090gM893b = m893b(abstractC1085b);
        C1673t c1673t = (C1673t) this.f1466f;
        Menu menuC1144c0 = (Menu) c1673t.get(menu);
        if (menuC1144c0 == null) {
            menuC1144c0 = new MenuC1144c0((Context) this.f1464d, (MenuC1157m) menu);
            c1673t.put(menu, menuC1144c0);
        }
        return callback.onPrepareActionMode(c1090gM893b, menuC1144c0);
    }

    public C0245y(Typeface typeface, C0826b c0826b) {
        int i7;
        int i8;
        int i9;
        int i10;
        this.f1466f = typeface;
        this.f1463c = c0826b;
        this.f1465e = new C0244x(1024);
        int iM2439a = c0826b.m2439a(6);
        if (iM2439a != 0) {
            int i11 = iM2439a + c0826b.f5157a;
            i7 = ((ByteBuffer) c0826b.f5160d).getInt(((ByteBuffer) c0826b.f5160d).getInt(i11) + i11);
        } else {
            i7 = 0;
        }
        this.f1464d = new char[i7 * 2];
        int iM2439a2 = c0826b.m2439a(6);
        if (iM2439a2 != 0) {
            int i12 = iM2439a2 + c0826b.f5157a;
            i8 = ((ByteBuffer) c0826b.f5160d).getInt(((ByteBuffer) c0826b.f5160d).getInt(i12) + i12);
        } else {
            i8 = 0;
        }
        for (int i13 = 0; i13 < i8; i13++) {
            C0219b0 c0219b0 = new C0219b0(this, i13);
            C0825a c0825aM806b = c0219b0.m806b();
            int iM2439a3 = c0825aM806b.m2439a(4);
            Character.toChars(iM2439a3 != 0 ? ((ByteBuffer) c0825aM806b.f5160d).getInt(iM2439a3 + c0825aM806b.f5157a) : 0, (char[]) this.f1464d, i13 * 2);
            C0825a c0825aM806b2 = c0219b0.m806b();
            int iM2439a4 = c0825aM806b2.m2439a(16);
            if (iM2439a4 != 0) {
                int i14 = iM2439a4 + c0825aM806b2.f5157a;
                i9 = ((ByteBuffer) c0825aM806b2.f5160d).getInt(((ByteBuffer) c0825aM806b2.f5160d).getInt(i14) + i14);
            } else {
                i9 = 0;
            }
            AbstractC1593j.m3774i("invalid metadata codepoint length", i9 > 0);
            C0244x c0244x = (C0244x) this.f1465e;
            C0825a c0825aM806b3 = c0219b0.m806b();
            int iM2439a5 = c0825aM806b3.m2439a(16);
            if (iM2439a5 != 0) {
                int i15 = iM2439a5 + c0825aM806b3.f5157a;
                i10 = ((ByteBuffer) c0825aM806b3.f5160d).getInt(((ByteBuffer) c0825aM806b3.f5160d).getInt(i15) + i15);
            } else {
                i10 = 0;
            }
            c0244x.m891a(c0219b0, 0, i10 - 1);
        }
    }

    public C0245y(Context context, ActionMode.Callback callback) {
        this.f1464d = context;
        this.f1463c = callback;
        this.f1465e = new ArrayList();
        this.f1466f = new C1673t(0);
    }

    public C0245y(ViewPager2 viewPager2) {
        this.f1466f = viewPager2;
        this.f1463c = new C2039j(this, 0);
        this.f1464d = new C2039j(this, 1);
    }
}
