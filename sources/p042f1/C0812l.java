package p042f1;

import java.util.ArrayList;
import java.util.List;
import p093l5.C1386i;
import p093l5.InterfaceC1378a;
import p101m5.AbstractC1446l;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f1.l */
/* loaded from: classes.dex */
public final class C0812l extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: d */
    public static final C0812l f5093d;

    /* renamed from: e */
    public static final C0812l f5094e;

    /* renamed from: f */
    public static final C0812l f5095f;

    /* renamed from: g */
    public static final C0812l f5096g;

    /* renamed from: h */
    public static final C0812l f5097h;

    /* renamed from: i */
    public static final C0812l f5098i;

    /* renamed from: j */
    public static final C0812l f5099j;

    /* renamed from: k */
    public static final C0812l f5100k;

    /* renamed from: l */
    public static final C0812l f5101l;

    /* renamed from: m */
    public static final C0812l f5102m;

    /* renamed from: c */
    public final /* synthetic */ int f5103c;

    static {
        int i7 = 2;
        f5093d = new C0812l(i7, 0);
        f5094e = new C0812l(i7, 1);
        f5095f = new C0812l(i7, 2);
        f5096g = new C0812l(i7, 3);
        f5097h = new C0812l(i7, 4);
        f5098i = new C0812l(i7, 5);
        f5099j = new C0812l(i7, 6);
        f5100k = new C0812l(i7, 7);
        f5101l = new C0812l(i7, 8);
        f5102m = new C0812l(i7, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0812l(int i7, int i8) {
        super(i7);
        this.f5103c = i8;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        InterfaceC1378a interfaceC1378a;
        switch (this.f5103c) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListM3541o0 = AbstractC1446l.m3541o0(list);
                arrayListM3541o0.addAll(list2);
                return arrayListM3541o0;
            case 1:
                return (C1386i) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 3:
                throw null;
            case 4:
                return (String) obj;
            case 5:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListM3541o02 = AbstractC1446l.m3541o0(list3);
                arrayListM3541o02.addAll(list4);
                return arrayListM3541o02;
            case 6:
                Float f7 = (Float) obj;
                ((Number) obj2).floatValue();
                return f7;
            case 7:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 8:
                C0801a c0801a = (C0801a) obj;
                C0801a c0801a2 = (C0801a) obj2;
                if (c0801a == null || (str = c0801a.f5053a) == null) {
                    str = c0801a2.f5053a;
                }
                if (c0801a == null || (interfaceC1378a = c0801a.f5054b) == null) {
                    interfaceC1378a = c0801a2.f5054b;
                }
                return new C0801a(str, interfaceC1378a);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
