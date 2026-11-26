package p012b2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.activity.AbstractC0068h;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sekolah.cbt.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p000a.AbstractC0000a;
import p025d0.C0683m;
import p027d2.AbstractC0714r;
import p027d2.C0697a;
import p027d2.C0699c;
import p027d2.C0705i;
import p027d2.C0706j;
import p027d2.C0707k;
import p027d2.C0708l;
import p027d2.C0709m;
import p027d2.C0710n;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.a0 */
/* loaded from: classes.dex */
public final class C0470a0 {

    /* renamed from: a */
    public final MotionLayout f2565a;

    /* renamed from: b */
    public final C0683m f2566b;

    /* renamed from: c */
    public C0501z f2567c;

    /* renamed from: d */
    public final ArrayList f2568d;

    /* renamed from: e */
    public final C0501z f2569e;

    /* renamed from: f */
    public final ArrayList f2570f;

    /* renamed from: g */
    public final SparseArray f2571g;

    /* renamed from: h */
    public final HashMap f2572h;

    /* renamed from: i */
    public final SparseIntArray f2573i;

    /* renamed from: j */
    public int f2574j;

    /* renamed from: k */
    public int f2575k;

    /* renamed from: l */
    public MotionEvent f2576l;

    /* renamed from: m */
    public boolean f2577m;

    /* renamed from: n */
    public boolean f2578n;

    /* renamed from: o */
    public C0495t f2579o;

    /* renamed from: p */
    public boolean f2580p;

    /* renamed from: q */
    public final C0482g0 f2581q;

    /* renamed from: r */
    public float f2582r;

    /* renamed from: s */
    public float f2583s;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C0470a0(Context context, MotionLayout motionLayout, int i7) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        this.f2566b = null;
        this.f2567c = null;
        ArrayList arrayList = new ArrayList();
        this.f2568d = arrayList;
        this.f2569e = null;
        this.f2570f = new ArrayList();
        this.f2571g = new SparseArray();
        this.f2572h = new HashMap();
        this.f2573i = new SparseIntArray();
        this.f2574j = 400;
        this.f2575k = 0;
        this.f2577m = false;
        this.f2578n = false;
        this.f2565a = motionLayout;
        this.f2581q = new C0482g0(motionLayout);
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            C0501z c0501z = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m1629i(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                C0481g c0481g = new C0481g(context, xml);
                                if (c0501z != null) {
                                    c0501z.f2811k.add(c0481g);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -687739768:
                            if (name.equals("Include")) {
                                m1631k(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                C0478e0 c0478e0 = new C0478e0(context, xml);
                                C0482g0 c0482g0 = this.f2581q;
                                ((ArrayList) c0482g0.f2675c).add(c0478e0);
                                c0482g0.f2678f = null;
                                int i8 = c0478e0.f2651b;
                                if (i8 == 4) {
                                    ConstraintLayout.getSharedValues().m2283a(c0478e0.f2670u, new C0480f0());
                                    break;
                                } else if (i8 == 5) {
                                    ConstraintLayout.getSharedValues().m2283a(c0478e0.f2670u, new C0480f0());
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 269306229:
                            if (name.equals("Transition")) {
                                c0501z = new C0501z(this, context, xml);
                                arrayList.add(c0501z);
                                if (this.f2567c == null && !c0501z.f2802b) {
                                    this.f2567c = c0501z;
                                    C0474c0 c0474c0 = c0501z.f2812l;
                                    if (c0474c0 != null) {
                                        c0474c0.m1643c(this.f2580p);
                                    }
                                }
                                if (c0501z.f2802b) {
                                    if (c0501z.f2803c == -1) {
                                        this.f2569e = c0501z;
                                    } else {
                                        this.f2570f.add(c0501z);
                                    }
                                    arrayList.remove(c0501z);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case 312750793:
                            if (!name.equals("OnClick") || c0501z == null) {
                                break;
                            } else {
                                c0501z.f2813m.add(new ViewOnClickListenerC0500y(context, c0501z, xml));
                                break;
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (c0501z == null) {
                                    context.getResources().getResourceEntryName(i7);
                                    xml.getLineNumber();
                                }
                                if (c0501z != null) {
                                    c0501z.f2812l = new C0474c0(context, this.f2565a, xml);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                m1632l(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.f2566b = new C0683m(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 1942574248:
                            if (name.equals("include")) {
                                m1631k(context, xml);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
        this.f2571g.put(R.id.motion_base, new C0710n());
        this.f2572h.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    /* renamed from: a */
    public final boolean m1621a(int i7, MotionLayout motionLayout) {
        C0501z c0501z;
        if (this.f2579o == null) {
            ArrayList arrayList = this.f2568d;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                C0501z c0501z2 = (C0501z) obj;
                int i9 = c0501z2.f2814n;
                if (i9 != 0 && ((c0501z = this.f2567c) != c0501z2 || (c0501z.f2818r & 2) == 0)) {
                    int i10 = c0501z2.f2804d;
                    EnumC0498w enumC0498w = EnumC0498w.f2778f;
                    EnumC0498w enumC0498w2 = EnumC0498w.f2777e;
                    EnumC0498w enumC0498w3 = EnumC0498w.f2776d;
                    if (i7 == i10 && (i9 == 4 || i9 == 2)) {
                        motionLayout.setState(enumC0498w);
                        motionLayout.setTransition(c0501z2);
                        if (c0501z2.f2814n == 4) {
                            motionLayout.m698q(1.0f);
                            motionLayout.f1129z0 = null;
                            motionLayout.setState(enumC0498w3);
                            motionLayout.setState(enumC0498w2);
                            return true;
                        }
                        motionLayout.setProgress(1.0f);
                        motionLayout.m700s(true);
                        motionLayout.setState(enumC0498w3);
                        motionLayout.setState(enumC0498w2);
                        motionLayout.setState(enumC0498w);
                        motionLayout.m707z();
                        return true;
                    }
                    if (i7 == c0501z2.f2803c && (i9 == 3 || i9 == 1)) {
                        motionLayout.setState(enumC0498w);
                        motionLayout.setTransition(c0501z2);
                        if (c0501z2.f2814n == 3) {
                            motionLayout.m698q(0.0f);
                            motionLayout.setState(enumC0498w3);
                            motionLayout.setState(enumC0498w2);
                            return true;
                        }
                        motionLayout.setProgress(0.0f);
                        motionLayout.m700s(true);
                        motionLayout.setState(enumC0498w3);
                        motionLayout.setState(enumC0498w2);
                        motionLayout.setState(enumC0498w);
                        motionLayout.m707z();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public final C0710n m1622b(int i7) {
        int iM2194e;
        C0683m c0683m = this.f2566b;
        if (c0683m != null && (iM2194e = c0683m.m2194e(i7)) != -1) {
            i7 = iM2194e;
        }
        SparseArray sparseArray = this.f2571g;
        if (sparseArray.get(i7) != null) {
            return (C0710n) sparseArray.get(i7);
        }
        AbstractC0000a.m3H(this.f2565a.getContext(), i7);
        return (C0710n) sparseArray.get(sparseArray.keyAt(0));
    }

    /* renamed from: c */
    public final int m1623c() {
        C0501z c0501z = this.f2567c;
        return c0501z != null ? c0501z.f2808h : this.f2574j;
    }

    /* renamed from: d */
    public final int m1624d(Context context, String str) {
        int identifier = str.contains("/") ? context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName()) : -1;
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    /* renamed from: e */
    public final Interpolator m1625e() {
        C0501z c0501z = this.f2567c;
        int i7 = c0501z.f2805e;
        if (i7 == -2) {
            return AnimationUtils.loadInterpolator(this.f2565a.getContext(), this.f2567c.f2807g);
        }
        if (i7 == -1) {
            return new InterpolatorC0488m(C2069e.m4626d(c0501z.f2806f), 1);
        }
        if (i7 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i7 == 1) {
            return new AccelerateInterpolator();
        }
        if (i7 == 2) {
            return new DecelerateInterpolator();
        }
        if (i7 == 4) {
            return new BounceInterpolator();
        }
        if (i7 == 5) {
            return new OvershootInterpolator();
        }
        if (i7 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* renamed from: f */
    public final void m1626f(C0489n c0489n) {
        C0501z c0501z = this.f2567c;
        int i7 = 0;
        if (c0501z != null) {
            ArrayList arrayList = c0501z.f2811k;
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((C0481g) obj).m1649a(c0489n);
            }
            return;
        }
        C0501z c0501z2 = this.f2569e;
        if (c0501z2 != null) {
            ArrayList arrayList2 = c0501z2.f2811k;
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ((C0481g) obj2).m1649a(c0489n);
            }
        }
    }

    /* renamed from: g */
    public final float m1627g() {
        C0474c0 c0474c0;
        C0501z c0501z = this.f2567c;
        if (c0501z == null || (c0474c0 = c0501z.f2812l) == null) {
            return 0.0f;
        }
        return c0474c0.f2614t;
    }

    /* renamed from: h */
    public final int m1628h() {
        C0501z c0501z = this.f2567c;
        if (c0501z == null) {
            return -1;
        }
        return c0501z.f2804d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1629i(android.content.Context r14, android.content.res.XmlResourceParser r15) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p012b2.C0470a0.m1629i(android.content.Context, android.content.res.XmlResourceParser):int");
    }

    /* renamed from: j */
    public final int m1630j(Context context, int i7) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m1629i(context, xml);
                }
            }
            return -1;
        } catch (IOException e7) {
            e7.printStackTrace();
            return -1;
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
            return -1;
        }
    }

    /* renamed from: k */
    public final void m1631k(Context context, XmlResourceParser xmlResourceParser) throws XmlPullParserException, Resources.NotFoundException, IOException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4580D);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                m1630j(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: l */
    public final void m1632l(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4599s);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                int i8 = typedArrayObtainStyledAttributes.getInt(index, this.f2574j);
                this.f2574j = i8;
                if (i8 < 8) {
                    this.f2574j = 8;
                }
            } else if (index == 1) {
                this.f2575k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: m */
    public final void m1633m(int i7, MotionLayout motionLayout) {
        SparseArray sparseArray = this.f2571g;
        C0710n c0710n = (C0710n) sparseArray.get(i7);
        String str = c0710n.f4558a;
        HashMap map = c0710n.f4563f;
        c0710n.f4559b = str;
        int i8 = this.f2573i.get(i7);
        if (i8 > 0) {
            m1633m(i8, motionLayout);
            C0710n c0710n2 = (C0710n) sparseArray.get(i8);
            if (c0710n2 == null) {
                AbstractC0000a.m3H(this.f2565a.getContext(), i8);
                return;
            }
            HashMap map2 = c0710n2.f4563f;
            c0710n.f4559b += "/" + c0710n2.f4559b;
            for (Integer num : map2.keySet()) {
                num.getClass();
                C0705i c0705i = (C0705i) map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new C0705i());
                }
                C0705i c0705i2 = (C0705i) map.get(num);
                if (c0705i2 != null) {
                    C0706j c0706j = c0705i2.f4448e;
                    if (!c0706j.f4481b) {
                        c0706j.m2261a(c0705i.f4448e);
                    }
                    C0708l c0708l = c0705i2.f4446c;
                    if (!c0708l.f4535a) {
                        C0708l c0708l2 = c0705i.f4446c;
                        c0708l.f4535a = c0708l2.f4535a;
                        c0708l.f4536b = c0708l2.f4536b;
                        c0708l.f4538d = c0708l2.f4538d;
                        c0708l.f4539e = c0708l2.f4539e;
                        c0708l.f4537c = c0708l2.f4537c;
                    }
                    C0709m c0709m = c0705i2.f4449f;
                    if (!c0709m.f4541a) {
                        c0709m.m2266a(c0705i.f4449f);
                    }
                    C0707k c0707k = c0705i2.f4447d;
                    if (!c0707k.f4522a) {
                        c0707k.m2263a(c0705i.f4447d);
                    }
                    for (String str2 : c0705i.f4450g.keySet()) {
                        if (!c0705i2.f4450g.containsKey(str2)) {
                            c0705i2.f4450g.put(str2, (C0697a) c0705i.f4450g.get(str2));
                        }
                    }
                }
            }
        } else {
            c0710n.f4559b = AbstractC0068h.m152l(new StringBuilder(), c0710n.f4559b, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = motionLayout.getChildAt(i9);
                C0699c c0699c = (C0699c) childAt.getLayoutParams();
                int id = childAt.getId();
                if (c0710n.f4562e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (!map.containsKey(Integer.valueOf(id))) {
                    map.put(Integer.valueOf(id), new C0705i());
                }
                C0705i c0705i3 = (C0705i) map.get(Integer.valueOf(id));
                if (c0705i3 != null) {
                    C0708l c0708l3 = c0705i3.f4446c;
                    C0706j c0706j2 = c0705i3.f4448e;
                    C0709m c0709m2 = c0705i3.f4449f;
                    if (!c0706j2.f4481b) {
                        c0705i3.m2259c(id, c0699c);
                        if (childAt instanceof ConstraintHelper) {
                            c0706j2.f4498j0 = ((ConstraintHelper) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                c0706j2.f4508o0 = barrier.getAllowsGoneWidget();
                                c0706j2.f4492g0 = barrier.getType();
                                c0706j2.f4494h0 = barrier.getMargin();
                            }
                        }
                        c0706j2.f4481b = true;
                    }
                    if (!c0708l3.f4535a) {
                        c0708l3.f4536b = childAt.getVisibility();
                        c0708l3.f4538d = childAt.getAlpha();
                        c0708l3.f4535a = true;
                    }
                    if (!c0709m2.f4541a) {
                        c0709m2.f4541a = true;
                        c0709m2.f4542b = childAt.getRotation();
                        c0709m2.f4543c = childAt.getRotationX();
                        c0709m2.f4544d = childAt.getRotationY();
                        c0709m2.f4545e = childAt.getScaleX();
                        c0709m2.f4546f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            c0709m2.f4547g = pivotX;
                            c0709m2.f4548h = pivotY;
                        }
                        c0709m2.f4550j = childAt.getTranslationX();
                        c0709m2.f4551k = childAt.getTranslationY();
                        c0709m2.f4552l = childAt.getTranslationZ();
                        if (c0709m2.f4553m) {
                            c0709m2.f4554n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (C0705i c0705i4 : map.values()) {
            if (c0705i4.f4451h != null) {
                if (c0705i4.f4445b != null) {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        C0705i c0705iM2280i = c0710n.m2280i(((Integer) it.next()).intValue());
                        String str3 = c0705iM2280i.f4448e.f4502l0;
                        if (str3 != null && c0705i4.f4445b.matches(str3)) {
                            c0705i4.f4451h.m2256e(c0705iM2280i);
                            c0705iM2280i.f4450g.putAll((HashMap) c0705i4.f4450g.clone());
                        }
                    }
                } else {
                    c0705i4.f4451h.m2256e(c0710n.m2280i(c0705i4.f4444a));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1634n(int r11, int r12) {
        /*
            r10 = this;
            r0 = -1
            d0.m r1 = r10.f2566b
            if (r1 == 0) goto L18
            int r1 = r1.m2194e(r11)
            if (r1 == r0) goto Lc
            goto Ld
        Lc:
            r1 = r11
        Ld:
            d0.m r2 = r10.f2566b
            int r2 = r2.m2194e(r12)
            if (r2 == r0) goto L16
            goto L1a
        L16:
            r2 = r12
            goto L1a
        L18:
            r1 = r11
            goto L16
        L1a:
            b2.z r3 = r10.f2567c
            if (r3 == 0) goto L27
            int r4 = r3.f2803c
            if (r4 != r12) goto L27
            int r3 = r3.f2804d
            if (r3 != r11) goto L27
            goto L52
        L27:
            java.util.ArrayList r3 = r10.f2568d
            int r4 = r3.size()
            r5 = 0
            r6 = r5
        L2f:
            if (r6 >= r4) goto L53
            java.lang.Object r7 = r3.get(r6)
            int r6 = r6 + 1
            b2.z r7 = (p012b2.C0501z) r7
            int r8 = r7.f2803c
            if (r8 != r2) goto L41
            int r9 = r7.f2804d
            if (r9 == r1) goto L47
        L41:
            if (r8 != r12) goto L2f
            int r8 = r7.f2804d
            if (r8 != r11) goto L2f
        L47:
            r10.f2567c = r7
            b2.c0 r11 = r7.f2812l
            if (r11 == 0) goto L52
            boolean r12 = r10.f2580p
            r11.m1643c(r12)
        L52:
            return
        L53:
            java.util.ArrayList r11 = r10.f2570f
            int r4 = r11.size()
            b2.z r6 = r10.f2569e
        L5b:
            if (r5 >= r4) goto L6b
            java.lang.Object r7 = r11.get(r5)
            int r5 = r5 + 1
            b2.z r7 = (p012b2.C0501z) r7
            int r8 = r7.f2803c
            if (r8 != r12) goto L5b
            r6 = r7
            goto L5b
        L6b:
            b2.z r11 = new b2.z
            r11.<init>(r10, r6)
            r11.f2804d = r1
            r11.f2803c = r2
            if (r1 == r0) goto L79
            r3.add(r11)
        L79:
            r10.f2567c = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p012b2.C0470a0.m1634n(int, int):void");
    }

    /* renamed from: o */
    public final boolean m1635o() {
        ArrayList arrayList = this.f2568d;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            if (((C0501z) obj).f2812l != null) {
                return true;
            }
        }
        C0501z c0501z = this.f2567c;
        return (c0501z == null || c0501z.f2812l == null) ? false : true;
    }
}
