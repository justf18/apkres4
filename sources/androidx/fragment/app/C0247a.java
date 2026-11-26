package androidx.fragment.app;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class C0247a implements InterfaceC0254d0 {

    /* renamed from: a */
    public final ArrayList f1479a;

    /* renamed from: b */
    public int f1480b;

    /* renamed from: c */
    public int f1481c;

    /* renamed from: d */
    public int f1482d;

    /* renamed from: e */
    public int f1483e;

    /* renamed from: f */
    public int f1484f;

    /* renamed from: g */
    public boolean f1485g;

    /* renamed from: h */
    public String f1486h;

    /* renamed from: i */
    public int f1487i;

    /* renamed from: j */
    public CharSequence f1488j;

    /* renamed from: k */
    public int f1489k;

    /* renamed from: l */
    public CharSequence f1490l;

    /* renamed from: m */
    public ArrayList f1491m;

    /* renamed from: n */
    public ArrayList f1492n;

    /* renamed from: o */
    public boolean f1493o;

    /* renamed from: p */
    public final AbstractC0258f0 f1494p;

    /* renamed from: q */
    public boolean f1495q;

    /* renamed from: r */
    public int f1496r;

    public C0247a(AbstractC0258f0 abstractC0258f0) {
        abstractC0258f0.m949x();
        C0285t c0285t = abstractC0258f0.f1549n;
        if (c0285t != null) {
            c0285t.f1703l.getClassLoader();
        }
        this.f1479a = new ArrayList();
        this.f1493o = false;
        this.f1496r = -1;
        this.f1494p = abstractC0258f0;
    }

    @Override // androidx.fragment.app.InterfaceC0254d0
    /* renamed from: a */
    public final boolean mo899a(ArrayList arrayList, ArrayList arrayList2) {
        if (AbstractC0258f0.m910z(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1485g) {
            return true;
        }
        AbstractC0258f0 abstractC0258f0 = this.f1494p;
        if (abstractC0258f0.f1539d == null) {
            abstractC0258f0.f1539d = new ArrayList();
        }
        abstractC0258f0.f1539d.add(this);
        return true;
    }

    /* renamed from: b */
    public final void m900b(C0276o0 c0276o0) {
        this.f1479a.add(c0276o0);
        c0276o0.f1636c = this.f1480b;
        c0276o0.f1637d = this.f1481c;
        c0276o0.f1638e = this.f1482d;
        c0276o0.f1639f = this.f1483e;
    }

    /* renamed from: c */
    public final void m901c(int i7) {
        if (this.f1485g) {
            if (AbstractC0258f0.m910z(2)) {
                toString();
            }
            ArrayList arrayList = this.f1479a;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                C0276o0 c0276o0 = (C0276o0) arrayList.get(i8);
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0276o0.f1635b;
                if (abstractComponentCallbacksC0279q != null) {
                    abstractComponentCallbacksC0279q.f1680s += i7;
                    if (AbstractC0258f0.m910z(2)) {
                        Objects.toString(c0276o0.f1635b);
                        int i9 = c0276o0.f1635b.f1680s;
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public final void m902d(String str, PrintWriter printWriter, boolean z6) {
        String str2;
        if (z6) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1486h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1496r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1495q);
            if (this.f1484f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1484f));
            }
            if (this.f1480b != 0 || this.f1481c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1480b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1481c));
            }
            if (this.f1482d != 0 || this.f1483e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1482d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1483e));
            }
            if (this.f1487i != 0 || this.f1488j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1487i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1488j);
            }
            if (this.f1489k != 0 || this.f1490l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1489k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1490l);
            }
        }
        ArrayList arrayList = this.f1479a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0276o0 c0276o0 = (C0276o0) arrayList.get(i7);
            switch (c0276o0.f1634a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c0276o0.f1634a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i7);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c0276o0.f1635b);
            if (z6) {
                if (c0276o0.f1636c != 0 || c0276o0.f1637d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c0276o0.f1636c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c0276o0.f1637d));
                }
                if (c0276o0.f1638e != 0 || c0276o0.f1639f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c0276o0.f1638e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c0276o0.f1639f));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1496r >= 0) {
            sb.append(" #");
            sb.append(this.f1496r);
        }
        if (this.f1486h != null) {
            sb.append(" ");
            sb.append(this.f1486h);
        }
        sb.append("}");
        return sb.toString();
    }
}
