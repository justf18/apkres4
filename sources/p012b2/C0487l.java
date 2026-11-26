package p012b2;

import android.graphics.Rect;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import p003a2.AbstractC0038k;
import p003a2.C0035h;
import p027d2.C0697a;
import p027d2.C0705i;
import p027d2.C0707k;
import p027d2.C0708l;
import p027d2.C0709m;
import p027d2.C0710n;
import p171w1.C2069e;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.l */
/* loaded from: classes.dex */
public final class C0487l implements Comparable {

    /* renamed from: e */
    public int f2691e;

    /* renamed from: c */
    public float f2689c = 1.0f;

    /* renamed from: d */
    public int f2690d = 0;

    /* renamed from: f */
    public float f2692f = 0.0f;

    /* renamed from: g */
    public float f2693g = 0.0f;

    /* renamed from: h */
    public float f2694h = 0.0f;

    /* renamed from: i */
    public float f2695i = 0.0f;

    /* renamed from: j */
    public float f2696j = 1.0f;

    /* renamed from: k */
    public float f2697k = 1.0f;

    /* renamed from: l */
    public float f2698l = Float.NaN;

    /* renamed from: m */
    public float f2699m = Float.NaN;

    /* renamed from: n */
    public float f2700n = 0.0f;

    /* renamed from: o */
    public float f2701o = 0.0f;

    /* renamed from: p */
    public float f2702p = 0.0f;

    /* renamed from: q */
    public float f2703q = Float.NaN;

    /* renamed from: r */
    public float f2704r = Float.NaN;

    /* renamed from: s */
    public final LinkedHashMap f2705s = new LinkedHashMap();

    /* renamed from: b */
    public static boolean m1661b(float f7, float f8) {
        return (Float.isNaN(f7) || Float.isNaN(f8)) ? Float.isNaN(f7) != Float.isNaN(f8) : Math.abs(f7 - f8) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public final void m1662a(HashMap map, int i7) {
        for (String str : map.keySet()) {
            AbstractC0038k abstractC0038k = (AbstractC0038k) map.get(str);
            str.getClass();
            char c7 = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c7 = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c7 = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c7 = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c7 = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c7 = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c7 = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c7 = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c7 = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c7 = '\r';
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2694h) ? 0.0f : this.f2694h);
                    break;
                case 1:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2695i) ? 0.0f : this.f2695i);
                    break;
                case 2:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2700n) ? 0.0f : this.f2700n);
                    break;
                case 3:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2701o) ? 0.0f : this.f2701o);
                    break;
                case 4:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2702p) ? 0.0f : this.f2702p);
                    break;
                case 5:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2704r) ? 0.0f : this.f2704r);
                    break;
                case 6:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2696j) ? 1.0f : this.f2696j);
                    break;
                case 7:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2697k) ? 1.0f : this.f2697k);
                    break;
                case '\b':
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2698l) ? 0.0f : this.f2698l);
                    break;
                case '\t':
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2699m) ? 0.0f : this.f2699m);
                    break;
                case '\n':
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2693g) ? 0.0f : this.f2693g);
                    break;
                case 11:
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2692f) ? 0.0f : this.f2692f);
                    break;
                case '\f':
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2703q) ? 0.0f : this.f2703q);
                    break;
                case '\r':
                    abstractC0038k.mo120b(i7, Float.isNaN(this.f2689c) ? 1.0f : this.f2689c);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        LinkedHashMap linkedHashMap = this.f2705s;
                        if (linkedHashMap.containsKey(str2)) {
                            C0697a c0697a = (C0697a) linkedHashMap.get(str2);
                            if (abstractC0038k instanceof C0035h) {
                                ((C0035h) abstractC0038k).f67f.append(i7, c0697a);
                                break;
                            } else {
                                c0697a.m2239a();
                                Objects.toString(abstractC0038k);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
            }
        }
    }

    /* renamed from: c */
    public final void m1663c(Rect rect, C0710n c0710n, int i7, int i8) {
        rect.width();
        rect.height();
        C0705i c0705iM2279h = c0710n.m2279h(i8);
        C0708l c0708l = c0705iM2279h.f4446c;
        C0707k c0707k = c0705iM2279h.f4447d;
        int i9 = c0708l.f4537c;
        this.f2690d = i9;
        int i10 = c0708l.f4536b;
        this.f2691e = i10;
        this.f2689c = (i10 == 0 || i9 != 0) ? c0708l.f4538d : 0.0f;
        C0709m c0709m = c0705iM2279h.f4449f;
        boolean z6 = c0709m.f4553m;
        this.f2692f = c0709m.f4554n;
        this.f2693g = c0709m.f4542b;
        this.f2694h = c0709m.f4543c;
        this.f2695i = c0709m.f4544d;
        this.f2696j = c0709m.f4545e;
        this.f2697k = c0709m.f4546f;
        this.f2698l = c0709m.f4547g;
        this.f2699m = c0709m.f4548h;
        this.f2700n = c0709m.f4550j;
        this.f2701o = c0709m.f4551k;
        this.f2702p = c0709m.f4552l;
        C2069e.m4626d(c0707k.f4525d);
        this.f2703q = c0707k.f4529h;
        this.f2704r = c0705iM2279h.f4446c.f4539e;
        for (String str : c0705iM2279h.f4450g.keySet()) {
            C0697a c0697a = (C0697a) c0705iM2279h.f4450g.get(str);
            int iM4899f = AbstractC2233g0.m4899f(c0697a.f4333c);
            if (iM4899f != 4 && iM4899f != 5 && iM4899f != 7) {
                this.f2705s.put(str, c0697a);
            }
        }
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        return;
                    }
                }
            }
            float f7 = this.f2693g + 90.0f;
            this.f2693g = f7;
            if (f7 > 180.0f) {
                this.f2693g = f7 - 360.0f;
                return;
            }
            return;
        }
        this.f2693g -= 90.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((C0487l) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }
}
