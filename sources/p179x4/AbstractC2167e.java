package p179x4;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import com.sekolah.cbt.R;
import p011b1.AbstractC0424d0;
import p011b1.AbstractC0446o0;
import p011b1.C0453s;
import p047f6.InterfaceC0834b;
import p101m5.AbstractC1445k;
import p112o0.C1536d;
import p188z0.InterfaceC2293b;
import p190z2.C2303a;
import p193z5.AbstractC2326h;
import p193z5.InterfaceC2321c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x4.e */
/* loaded from: classes.dex */
public abstract class AbstractC2167e {
    /* renamed from: a */
    public static final C1536d m4824a(InterfaceC2293b interfaceC2293b) {
        InterfaceC2293b interfaceC2293bMo1531d = interfaceC2293b.mo1531d();
        return interfaceC2293bMo1531d != null ? interfaceC2293bMo1531d.mo1544r(interfaceC2293b, true) : new C1536d(0.0f, 0.0f, (int) (interfaceC2293b.mo1543p() >> 32), (int) (interfaceC2293b.mo1543p() & 4294967295L));
    }

    /* renamed from: b */
    public static final InterfaceC2293b m4825b(InterfaceC2293b interfaceC2293b) {
        InterfaceC2293b interfaceC2293b2;
        InterfaceC2293b interfaceC2293bMo1531d = interfaceC2293b.mo1531d();
        while (true) {
            InterfaceC2293b interfaceC2293b3 = interfaceC2293bMo1531d;
            interfaceC2293b2 = interfaceC2293b;
            interfaceC2293b = interfaceC2293b3;
            if (interfaceC2293b == null) {
                break;
            }
            interfaceC2293bMo1531d = interfaceC2293b.mo1531d();
        }
        AbstractC0446o0 abstractC0446o0 = interfaceC2293b2 instanceof AbstractC0446o0 ? (AbstractC0446o0) interfaceC2293b2 : null;
        if (abstractC0446o0 == null) {
            return interfaceC2293b2;
        }
        AbstractC0446o0 abstractC0446o02 = abstractC0446o0.f2448m;
        while (true) {
            AbstractC0446o0 abstractC0446o03 = abstractC0446o02;
            AbstractC0446o0 abstractC0446o04 = abstractC0446o0;
            abstractC0446o0 = abstractC0446o03;
            if (abstractC0446o0 == null) {
                return abstractC0446o04;
            }
            abstractC0446o02 = abstractC0446o0.f2448m;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: c */
    public static final Class m4826c(InterfaceC0834b interfaceC0834b) {
        AbstractC2326h.m5099e("<this>", interfaceC0834b);
        Class clsMo5093a = ((InterfaceC2321c) interfaceC0834b).mo5093a();
        if (clsMo5093a.isPrimitive()) {
            String name = clsMo5093a.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsMo5093a;
    }

    /* renamed from: d */
    public static final C2303a m4827d(View view) {
        C2303a c2303a = (C2303a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (c2303a != null) {
            return c2303a;
        }
        C2303a c2303a2 = new C2303a();
        view.setTag(R.id.pooling_container_listener_holder_tag, c2303a2);
        return c2303a2;
    }

    /* renamed from: e */
    public static final AbstractC0424d0 m4828e(AbstractC0424d0 abstractC0424d0) {
        C0453s c0453s = abstractC0424d0.f2358k.f2446k;
        while (true) {
            C0453s c0453sM1566m = c0453s.m1566m();
            C0453s c0453s2 = null;
            if ((c0453sM1566m != null ? c0453sM1566m.f2479e : null) == null) {
                AbstractC0424d0 abstractC0424d0Mo1493S = c0453s.f2497w.f2398c.mo1493S();
                AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
                return abstractC0424d0Mo1493S;
            }
            C0453s c0453sM1566m2 = c0453s.m1566m();
            if (c0453sM1566m2 != null) {
                c0453s2 = c0453sM1566m2.f2479e;
            }
            AbstractC2326h.m5096b(c0453s2);
            C0453s c0453sM1566m3 = c0453s.m1566m();
            AbstractC2326h.m5096b(c0453sM1566m3);
            c0453s = c0453sM1566m3.f2479e;
            AbstractC2326h.m5096b(c0453s);
        }
    }

    /* renamed from: f */
    public static Typeface m4829f(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, AbstractC1445k.m3515n(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    /* renamed from: g */
    public abstract void mo2805g(int i7);

    /* renamed from: h */
    public abstract void mo2806h(Typeface typeface, boolean z6);
}
