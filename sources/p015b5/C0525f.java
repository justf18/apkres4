package p015b5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.emoji2.text.C0240t;
import androidx.fragment.app.AbstractC0258f0;
import androidx.fragment.app.C0264i0;
import androidx.lifecycle.AbstractC0321n0;
import androidx.lifecycle.InterfaceC0327q0;
import java.util.WeakHashMap;
import p040f.InterfaceC0761b;
import p074j1.AbstractC1102b;
import p074j1.C1111k;
import p074j1.InterfaceC1114n;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p084k3.C1196b;
import p091l3.InterfaceC1367d;
import p121p1.AbstractC1593j;
import p138r4.C1777i0;
import p138r4.InterfaceC1775h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p173w3.AbstractC2085a;
import p177x2.InterfaceC2144k;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.f */
/* loaded from: classes.dex */
public class C0525f implements InterfaceC0327q0, InterfaceC2144k, InterfaceC1775h0, InterfaceC0761b, InterfaceC1114n, InterfaceC1169y, InterfaceC1367d {

    /* renamed from: d */
    public static C0525f f2898d;

    /* renamed from: c */
    public final /* synthetic */ int f2899c;

    public /* synthetic */ C0525f(int i7) {
        this.f2899c = i7;
    }

    /* renamed from: d */
    public static C0525f m1740d(Context context, int i7) throws Resources.NotFoundException {
        AbstractC1593j.m3774i("Cannot create a CalendarItemStyle with a styleResId of 0", i7 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, AbstractC2085a.f8233C);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 4);
        AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 9);
        AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        C0535p.m1770a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).m1768a();
        typedArrayObtainStyledAttributes.recycle();
        C0525f c0525f = new C0525f(12);
        AbstractC1593j.m3775j(rect.left);
        AbstractC1593j.m3775j(rect.top);
        AbstractC1593j.m3775j(rect.right);
        AbstractC1593j.m3775j(rect.bottom);
        return c0525f;
    }

    /* renamed from: f */
    public static Typeface m1741f(String str, C1111k c1111k, int i7) {
        if (i7 == 0 && AbstractC2326h.m5095a(c1111k, C1111k.f5859e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c1111k.f5861c, i7 == 1);
    }

    /* renamed from: g */
    public static Typeface m1742g(String str, C1111k c1111k, int i7) {
        if (i7 == 0 && AbstractC2326h.m5095a(c1111k, C1111k.f5859e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iM2970b = AbstractC1102b.m2970b(c1111k, i7);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iM2970b) : Typeface.create(str, iM2970b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EDGE_INSN: B:92:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085], EDGE_INSN: B:93:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085, LOOP_LABEL: LOOP:2: B:47:0x006e->B:58:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a2 A[ADDED_TO_REGION] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m1743l(p052g3.C0847b r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p015b5.C0525f.m1743l(g3.b, android.text.Editable, int, int, boolean):boolean");
    }

    @Override // androidx.lifecycle.InterfaceC0327q0
    /* renamed from: b */
    public AbstractC0321n0 mo1033b(Class cls) {
        switch (this.f2899c) {
            case 7:
                return new C0264i0(true);
            default:
                return new C1196b();
        }
    }

    @Override // p138r4.InterfaceC1775h0
    /* renamed from: c */
    public C1879e2 mo1729c(View view, C1879e2 c1879e2, C1777i0 c1777i0) {
        c1777i0.f7637d = c1879e2.m4255a() + c1777i0.f7637d;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z6 = AbstractC1893i0.m4298d(view) == 1;
        int iM4256b = c1879e2.m4256b();
        int iM4257c = c1879e2.m4257c();
        int i7 = c1777i0.f7634a + (z6 ? iM4257c : iM4256b);
        c1777i0.f7634a = i7;
        int i8 = c1777i0.f7636c;
        if (!z6) {
            iM4256b = iM4257c;
        }
        int i9 = i8 + iM4256b;
        c1777i0.f7636c = i9;
        AbstractC1893i0.m4305k(view, i7, c1777i0.f7635b, i9, c1777i0.f7637d);
        return c1879e2;
    }

    /* renamed from: h */
    public boolean mo1745h() {
        return this instanceof C0526g;
    }

    /* renamed from: i */
    public void mo1732i(float f7, float f8, float f9, C0545z c0545z) {
        c0545z.m1786d(f7, 0.0f);
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: j */
    public boolean mo82j(MenuC1157m menuC1157m) {
        return false;
    }

    /* renamed from: k */
    public Signature[] mo807k(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // p091l3.InterfaceC1367d
    /* renamed from: m */
    public void mo85m(int i7, Object obj) {
        switch (this.f2899c) {
            case 28:
                break;
            default:
                if (i7 == 6 || i7 == 7 || i7 == 8) {
                    break;
                }
                break;
        }
    }

    /* renamed from: n */
    public boolean mo808n(CharSequence charSequence) {
        return false;
    }

    public C0525f() {
        this.f2899c = 21;
        new C0240t();
    }

    public C0525f(AbstractC0258f0 abstractC0258f0) {
        this.f2899c = 5;
    }

    /* renamed from: o */
    private final void m1744o(int i7, Object obj) {
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: a */
    public void mo75a(MenuC1157m menuC1157m, boolean z6) {
    }
}
