package androidx.compose.p008ui.platform;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.activity.RunnableC0064d;
import androidx.fragment.app.C0277p;
import androidx.lifecycle.InterfaceC0302e;
import androidx.lifecycle.InterfaceC0332t;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p000a.AbstractC0000a;
import p001a0.C0001a;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0453s;
import p016c.C0546a;
import p026d1.AbstractC0688a;
import p026d1.AbstractC0689b;
import p026d1.AbstractC0690c;
import p026d1.AbstractC0695h;
import p026d1.C0691d;
import p026d1.C0696i;
import p042f1.AbstractC0805e;
import p042f1.C0801a;
import p042f1.C0803c;
import p042f1.C0806f;
import p042f1.C0810j;
import p042f1.C0813m;
import p042f1.C0816p;
import p048g.AbstractC0836a;
import p050g1.EnumC0844a;
import p058h1.AbstractC0902j;
import p058h1.C0894b;
import p086k6.AbstractC1210i;
import p086k6.C1203b;
import p093l5.C1386i;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p101m5.C1454t;
import p101m5.C1455u;
import p112o0.C1535c;
import p112o0.C1536d;
import p121p1.AbstractC1593j;
import p121p1.EnumC1594k;
import p126q.C1659f;
import p126q.C1660g;
import p126q.C1674u;
import p134r.C1732b;
import p151t2.C1868c;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2213f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat extends C1868c implements InterfaceC0302e {

    /* renamed from: Q */
    public static final int[] f641Q = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: A */
    public final C1660g f642A;

    /* renamed from: B */
    public C0110b0 f643B;

    /* renamed from: C */
    public Object f644C;

    /* renamed from: D */
    public final C1660g f645D;

    /* renamed from: E */
    public final HashMap f646E;

    /* renamed from: F */
    public final HashMap f647F;

    /* renamed from: G */
    public final String f648G;

    /* renamed from: H */
    public final String f649H;

    /* renamed from: I */
    public final C0001a f650I;

    /* renamed from: J */
    public final LinkedHashMap f651J;

    /* renamed from: K */
    public C0115c0 f652K;

    /* renamed from: L */
    public boolean f653L;

    /* renamed from: M */
    public final RunnableC0064d f654M;

    /* renamed from: N */
    public final ArrayList f655N;

    /* renamed from: O */
    public final C0135g0 f656O;

    /* renamed from: P */
    public int f657P;

    /* renamed from: f */
    public final AndroidComposeView f658f;

    /* renamed from: g */
    public int f659g = Integer.MIN_VALUE;

    /* renamed from: h */
    public final C0135g0 f660h = new C0135g0(this, 0);

    /* renamed from: i */
    public final AccessibilityManager f661i;

    /* renamed from: j */
    public final AccessibilityManagerAccessibilityStateChangeListenerC0195v f662j;

    /* renamed from: k */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC0199w f663k;

    /* renamed from: l */
    public List f664l;

    /* renamed from: m */
    public final Handler f665m;

    /* renamed from: n */
    public final C1732b f666n;

    /* renamed from: o */
    public int f667o;

    /* renamed from: p */
    public final HashMap f668p;

    /* renamed from: q */
    public final HashMap f669q;

    /* renamed from: r */
    public final C1674u f670r;

    /* renamed from: s */
    public final C1674u f671s;

    /* renamed from: t */
    public int f672t;

    /* renamed from: u */
    public Integer f673u;

    /* renamed from: v */
    public final C1660g f674v;

    /* renamed from: w */
    public final C1203b f675w;

    /* renamed from: x */
    public boolean f676x;

    /* renamed from: y */
    public C0691d f677y;

    /* renamed from: z */
    public final C1659f f678z;

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.platform.v] */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.platform.w] */
    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView) {
        this.f658f = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f661i = accessibilityManager;
        this.f662j = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.v
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z6) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f933c;
                androidComposeViewAccessibilityDelegateCompat.f664l = z6 ? androidComposeViewAccessibilityDelegateCompat.f661i.getEnabledAccessibilityServiceList(-1) : C1454t.f6719c;
            }
        };
        this.f663k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.w
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z6) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f939a;
                androidComposeViewAccessibilityDelegateCompat.f664l = androidComposeViewAccessibilityDelegateCompat.f661i.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f664l = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f657P = 1;
        this.f665m = new Handler(Looper.getMainLooper());
        this.f666n = new C1732b(9, new C0211z(this));
        this.f667o = Integer.MIN_VALUE;
        this.f668p = new HashMap();
        this.f669q = new HashMap();
        this.f670r = new C1674u(0);
        this.f671s = new C1674u(0);
        this.f672t = -1;
        this.f674v = new C1660g(0);
        this.f675w = AbstractC1210i.m3120a(1, 0, 6);
        this.f676x = true;
        this.f678z = new C1659f(0);
        this.f642A = new C1660g(0);
        C1455u c1455u = C1455u.f6720c;
        this.f644C = c1455u;
        this.f645D = new C1660g(0);
        this.f646E = new HashMap();
        this.f647F = new HashMap();
        this.f648G = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f649H = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f650I = new C0001a(25);
        this.f651J = new LinkedHashMap();
        this.f652K = new C0115c0(androidComposeView.getSemanticsOwner().m2434a(), c1455u);
        androidComposeView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0137g2(1, this));
        this.f654M = new RunnableC0064d(5, this);
        this.f655N = new ArrayList();
        this.f656O = new C0135g0(this, 1);
    }

    /* renamed from: A */
    public static void m309A(C0806f c0806f) {
        InterfaceC2210c interfaceC2210c;
        ArrayList arrayList = new ArrayList();
        Object obj = c0806f.f5080c.get(AbstractC0805e.f5057a);
        if (obj == null) {
            obj = null;
        }
        C0801a c0801a = (C0801a) obj;
        if (c0801a != null && (interfaceC2210c = (InterfaceC2210c) c0801a.f5054b) != null && ((Boolean) interfaceC2210c.invoke(arrayList)).booleanValue() && arrayList.get(0) != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: L */
    public static /* synthetic */ void m310L(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i7, int i8, Integer num, int i9) {
        if ((i9 & 4) != 0) {
            num = null;
        }
        androidComposeViewAccessibilityDelegateCompat.m323K(i7, i8, num, null);
    }

    /* renamed from: R */
    public static CharSequence m311R(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int i7 = 100000;
        if (charSequence.length() <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
            i7 = 99999;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i7);
        AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize", charSequenceSubSequence);
        return charSequenceSubSequence;
    }

    /* renamed from: w */
    public static boolean m312w(C0810j c0810j) {
        Object obj = c0810j.f5088d.f5080c.get(C0813m.f5127x);
        if (obj == null) {
            obj = null;
        }
        EnumC0844a enumC0844a = (EnumC0844a) obj;
        LinkedHashMap linkedHashMap = c0810j.f5088d.f5080c;
        Object obj2 = linkedHashMap.get(C0813m.f5120q);
        if (obj2 == null) {
            obj2 = null;
        }
        boolean z6 = enumC0844a != null;
        Object obj3 = linkedHashMap.get(C0813m.f5126w);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return true;
        }
        return z6;
    }

    /* renamed from: z */
    public static String m313z(C0810j c0810j) {
        C0894b c0894b;
        if (c0810j != null) {
            C0806f c0806f = c0810j.f5088d;
            LinkedHashMap linkedHashMap = c0806f.f5080c;
            C0816p c0816p = C0813m.f5104a;
            if (linkedHashMap.containsKey(c0816p)) {
                return AbstractC1593j.m3789s((List) c0806f.m2421a(c0816p), ",");
            }
            if (linkedHashMap.containsKey(AbstractC0805e.f5063g)) {
                Object obj = linkedHashMap.get(C0813m.f5124u);
                if (obj == null) {
                    obj = null;
                }
                C0894b c0894b2 = (C0894b) obj;
                if (c0894b2 != null) {
                    return c0894b2.f5334c;
                }
            } else {
                Object obj2 = linkedHashMap.get(C0813m.f5122s);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (c0894b = (C0894b) AbstractC1446l.m3532f0(list)) != null) {
                    return c0894b.f5334c;
                }
            }
        }
        return null;
    }

    /* renamed from: B */
    public final boolean m314B() {
        return this.f661i.isEnabled() && !this.f664l.isEmpty();
    }

    /* renamed from: C */
    public final boolean m315C(C0810j c0810j) {
        List list = (List) AbstractC0000a.m5J(c0810j.f5088d, C0813m.f5104a);
        C0453s c0453s = null;
        boolean z6 = ((list != null ? (String) AbstractC1446l.m3532f0(list) : null) == null && m344y(c0810j) == null && m343x(c0810j) == null && !m312w(c0810j)) ? false : true;
        if (!c0810j.f5088d.f5081d) {
            if (!c0810j.f5089e && c0810j.m2428g(false, true).isEmpty()) {
                C0453s c0453sM1566m = c0810j.f5087c.m1566m();
                while (true) {
                    if (c0453sM1566m != null) {
                        C0806f c0806fM1564k = c0453sM1566m.m1564k();
                        if (c0806fM1564k != null && c0806fM1564k.f5081d) {
                            c0453s = c0453sM1566m;
                            break;
                        }
                        c0453sM1566m = c0453sM1566m.m1566m();
                    } else {
                        break;
                    }
                }
                if (c0453s != null || !z6) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: D */
    public final void m316D() {
        C0691d c0691d = this.f677y;
        if (c0691d == null) {
            return;
        }
        Object obj = c0691d.f4329b;
        View view = c0691d.f4328a;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        C1659f c1659f = this.f678z;
        int i7 = 0;
        if (!c1659f.isEmpty()) {
            List listM3540n0 = AbstractC1446l.m3540n0(c1659f.values());
            ArrayList arrayList = new ArrayList(listM3540n0.size());
            int size = listM3540n0.size();
            for (int i8 = 0; i8 < size; i8++) {
                arrayList.add(((C0696i) listM3540n0.get(i8)).f4330a);
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 34) {
                AbstractC0690c.m2227a(AbstractC0193u1.m641k(obj), arrayList);
            } else if (i9 >= 29) {
                ViewStructure viewStructureM2222b = AbstractC0689b.m2222b(AbstractC0193u1.m641k(obj), view);
                AbstractC0688a.m2220a(viewStructureM2222b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                AbstractC0689b.m2224d(AbstractC0193u1.m641k(obj), viewStructureM2222b);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    AbstractC0689b.m2224d(AbstractC0193u1.m641k(obj), (ViewStructure) arrayList.get(i10));
                }
                ViewStructure viewStructureM2222b2 = AbstractC0689b.m2222b(AbstractC0193u1.m641k(obj), view);
                AbstractC0688a.m2220a(viewStructureM2222b2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                AbstractC0689b.m2224d(AbstractC0193u1.m641k(obj), viewStructureM2222b2);
            }
            c1659f.clear();
        }
        C1660g c1660g = this.f642A;
        if (c1660g.isEmpty()) {
            return;
        }
        List listM3540n02 = AbstractC1446l.m3540n0(c1660g);
        ArrayList arrayList2 = new ArrayList(listM3540n02.size());
        int size2 = listM3540n02.size();
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList2.add(Long.valueOf(((Number) listM3540n02.get(i11)).intValue()));
        }
        long[] jArr = new long[arrayList2.size()];
        int size3 = arrayList2.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            jArr[i7] = ((Number) obj2).longValue();
            i7++;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 34) {
            ContentCaptureSession contentCaptureSessionM641k = AbstractC0193u1.m641k(obj);
            C0546a c0546aM42x = AbstractC0000a.m42x(view);
            Objects.requireNonNull(c0546aM42x);
            AbstractC0689b.m2226f(contentCaptureSessionM641k, AbstractC0129f.m404l(c0546aM42x.f3012a), jArr);
        } else if (i13 >= 29) {
            ViewStructure viewStructureM2222b3 = AbstractC0689b.m2222b(AbstractC0193u1.m641k(obj), view);
            AbstractC0688a.m2220a(viewStructureM2222b3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            AbstractC0689b.m2224d(AbstractC0193u1.m641k(obj), viewStructureM2222b3);
            ContentCaptureSession contentCaptureSessionM641k2 = AbstractC0193u1.m641k(obj);
            C0546a c0546aM42x2 = AbstractC0000a.m42x(view);
            Objects.requireNonNull(c0546aM42x2);
            AbstractC0689b.m2226f(contentCaptureSessionM641k2, AbstractC0129f.m404l(c0546aM42x2.f3012a), jArr);
            ViewStructure viewStructureM2222b4 = AbstractC0689b.m2222b(AbstractC0193u1.m641k(obj), view);
            AbstractC0688a.m2220a(viewStructureM2222b4).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            AbstractC0689b.m2224d(AbstractC0193u1.m641k(obj), viewStructureM2222b4);
        }
        c1660g.clear();
    }

    /* renamed from: E */
    public final void m317E(C0453s c0453s) {
        if (this.f674v.add(c0453s)) {
            this.f675w.mo3103i(C1386i.f6605a);
        }
    }

    /* renamed from: F */
    public final int m318F(int i7) {
        if (i7 == this.f658f.getSemanticsOwner().m2434a().f5091g) {
            return -1;
        }
        return i7;
    }

    /* renamed from: G */
    public final void m319G(C0810j c0810j, C0115c0 c0115c0) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listM2428g = c0810j.m2428g(false, true);
        C0453s c0453s = c0810j.f5087c;
        int size = listM2428g.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0810j c0810j2 = (C0810j) listM2428g.get(i7);
            Map mapM342v = m342v();
            int i8 = c0810j2.f5091g;
            if (mapM342v.containsKey(Integer.valueOf(i8))) {
                if (!c0115c0.f745c.contains(Integer.valueOf(i8))) {
                    m317E(c0453s);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i8));
            }
        }
        Iterator it = c0115c0.f745c.iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                m317E(c0453s);
                return;
            }
        }
        List listM2428g2 = c0810j.m2428g(false, true);
        int size2 = listM2428g2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C0810j c0810j3 = (C0810j) listM2428g2.get(i9);
            if (m342v().containsKey(Integer.valueOf(c0810j3.f5091g))) {
                Object obj = this.f651J.get(Integer.valueOf(c0810j3.f5091g));
                AbstractC2326h.m5096b(obj);
                m319G(c0810j3, (C0115c0) obj);
            }
        }
    }

    /* renamed from: H */
    public final void m320H(C0810j c0810j, C0115c0 c0115c0) {
        List listM2428g = c0810j.m2428g(false, true);
        int size = listM2428g.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0810j c0810j2 = (C0810j) listM2428g.get(i7);
            if (m342v().containsKey(Integer.valueOf(c0810j2.f5091g)) && !c0115c0.f745c.contains(Integer.valueOf(c0810j2.f5091g))) {
                m329S(c0810j2);
            }
        }
        LinkedHashMap linkedHashMap = this.f651J;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!m342v().containsKey(entry.getKey())) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Integer numValueOf = Integer.valueOf(iIntValue);
                C1659f c1659f = this.f678z;
                if (c1659f.containsKey(numValueOf)) {
                    c1659f.remove(Integer.valueOf(iIntValue));
                } else {
                    this.f642A.add(Integer.valueOf(iIntValue));
                }
            }
        }
        List listM2428g2 = c0810j.m2428g(false, true);
        int size2 = listM2428g2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            C0810j c0810j3 = (C0810j) listM2428g2.get(i8);
            Map mapM342v = m342v();
            int i9 = c0810j3.f5091g;
            if (mapM342v.containsKey(Integer.valueOf(i9)) && linkedHashMap.containsKey(Integer.valueOf(i9))) {
                Object obj = linkedHashMap.get(Integer.valueOf(i9));
                AbstractC2326h.m5096b(obj);
                m320H(c0810j3, (C0115c0) obj);
            }
        }
    }

    /* renamed from: I */
    public final void m321I(int i7, String str) {
        int i8;
        C0691d c0691d = this.f677y;
        if (c0691d != null && (i8 = Build.VERSION.SDK_INT) >= 29) {
            AutofillId autofillIdM2228a = c0691d.m2228a(i7);
            if (autofillIdM2228a == null) {
                throw new IllegalStateException("Invalid content capture ID");
            }
            if (i8 >= 29) {
                AbstractC0689b.m2225e(AbstractC0193u1.m641k(c0691d.f4329b), autofillIdM2228a, str);
            }
        }
    }

    /* renamed from: J */
    public final boolean m322J(AccessibilityEvent accessibilityEvent) {
        if (!m314B()) {
            return false;
        }
        if (accessibilityEvent.getEventType() != 2048) {
            accessibilityEvent.getEventType();
        }
        return ((Boolean) this.f660h.invoke(accessibilityEvent)).booleanValue();
    }

    /* renamed from: K */
    public final boolean m323K(int i7, int i8, Integer num, List list) {
        if (i7 == Integer.MIN_VALUE) {
            return false;
        }
        if (!m314B() && this.f677y == null) {
            return false;
        }
        AccessibilityEvent accessibilityEventM337q = m337q(i7, i8);
        if (num != null) {
            accessibilityEventM337q.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM337q.setContentDescription(AbstractC1593j.m3789s(list, ","));
        }
        return m322J(accessibilityEventM337q);
    }

    /* renamed from: M */
    public final void m324M(int i7, int i8, String str) {
        AccessibilityEvent accessibilityEventM337q = m337q(m318F(i7), 32);
        accessibilityEventM337q.setContentChangeTypes(i8);
        if (str != null) {
            accessibilityEventM337q.getText().add(str);
        }
        m322J(accessibilityEventM337q);
    }

    /* renamed from: N */
    public final void m325N(int i7) {
        C0110b0 c0110b0 = this.f643B;
        if (c0110b0 != null) {
            C0810j c0810j = c0110b0.f730a;
            if (i7 != c0810j.f5091g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c0110b0.f735f <= 1000) {
                AccessibilityEvent accessibilityEventM337q = m337q(m318F(c0810j.f5091g), 131072);
                accessibilityEventM337q.setFromIndex(c0110b0.f733d);
                accessibilityEventM337q.setToIndex(c0110b0.f734e);
                accessibilityEventM337q.setAction(c0110b0.f731b);
                accessibilityEventM337q.setMovementGranularity(c0110b0.f732c);
                accessibilityEventM337q.getText().add(m313z(c0810j));
                m322J(accessibilityEventM337q);
            }
        }
        this.f643B = null;
    }

    /* renamed from: O */
    public final void m326O(C0453s c0453s, C1660g c1660g) {
        C0806f c0806fM1564k;
        if (c0453s.m1577x() && !this.f658f.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c0453s)) {
            C1660g c1660g2 = this.f674v;
            int i7 = c1660g2.f7192e;
            for (int i8 = 0; i8 < i7; i8++) {
                if (AbstractC0148j0.m457f((C0453s) c1660g2.f7191d[i8], c0453s)) {
                    return;
                }
            }
            C0453s c0453s2 = null;
            if (!c0453s.f2497w.m1501d(8)) {
                c0453s = c0453s.m1566m();
                while (true) {
                    if (c0453s == null) {
                        c0453s = null;
                        break;
                    } else if (c0453s.f2497w.m1501d(8)) {
                        break;
                    } else {
                        c0453s = c0453s.m1566m();
                    }
                }
            }
            if (c0453s == null || (c0806fM1564k = c0453s.m1564k()) == null) {
                return;
            }
            if (!c0806fM1564k.f5081d) {
                C0453s c0453sM1566m = c0453s.m1566m();
                while (true) {
                    if (c0453sM1566m == null) {
                        break;
                    }
                    C0806f c0806fM1564k2 = c0453sM1566m.m1564k();
                    if (c0806fM1564k2 != null && c0806fM1564k2.f5081d) {
                        c0453s2 = c0453sM1566m;
                        break;
                    }
                    c0453sM1566m = c0453sM1566m.m1566m();
                }
                if (c0453s2 != null) {
                    c0453s = c0453s2;
                }
            }
            int i9 = c0453s.f2478d;
            if (c1660g.add(Integer.valueOf(i9))) {
                m310L(this, m318F(i9), 2048, 1, 8);
            }
        }
    }

    /* renamed from: P */
    public final boolean m327P(C0810j c0810j, int i7, int i8, boolean z6) {
        String strM313z;
        C0806f c0806f = c0810j.f5088d;
        int i9 = c0810j.f5091g;
        C0816p c0816p = AbstractC0805e.f5062f;
        if (c0806f.f5080c.containsKey(c0816p) && AbstractC0148j0.m452a(c0810j)) {
            InterfaceC2213f interfaceC2213f = (InterfaceC2213f) ((C0801a) c0810j.f5088d.m2421a(c0816p)).f5054b;
            if (interfaceC2213f != null) {
                return ((Boolean) interfaceC2213f.mo2521c(Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z6))).booleanValue();
            }
        } else if ((i7 != i8 || i8 != this.f672t) && (strM313z = m313z(c0810j)) != null) {
            if (i7 < 0 || i7 != i8 || i8 > strM313z.length()) {
                i7 = -1;
            }
            this.f672t = i7;
            boolean z7 = strM313z.length() > 0;
            m322J(m338r(m318F(i9), z7 ? Integer.valueOf(this.f672t) : null, z7 ? Integer.valueOf(this.f672t) : null, z7 ? Integer.valueOf(strM313z.length()) : null, strM313z));
            m325N(i9);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8 A[EDGE_INSN: B:53:0x00b8->B:28:0x00b8 BREAK  A[LOOP:2: B:17:0x0050->B:27:0x00b5]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce A[LOOP:1: B:8:0x002d->B:30:0x00ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2 A[EDGE_INSN: B:51:0x00d2->B:31:0x00d2 BREAK  A[LOOP:1: B:8:0x002d->B:30:0x00ce], SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList m328Q(java.util.ArrayList r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeViewAccessibilityDelegateCompat.m328Q(java.util.ArrayList, boolean):java.util.ArrayList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S */
    public final void m329S(C0810j c0810j) {
        InterfaceC2210c interfaceC2210c;
        int i7;
        C0546a c0546aM42x;
        AutofillId autofillIdM404l;
        AbstractC0446o0 abstractC0446o0M2424c;
        InterfaceC2210c interfaceC2210c2;
        if (this.f677y == null) {
            return;
        }
        LinkedHashMap linkedHashMap = c0810j.f5088d.f5080c;
        int i8 = c0810j.f5091g;
        Object obj = linkedHashMap.get(C0813m.f5123t);
        if (obj == null) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (this.f657P == 1 && AbstractC2326h.m5095a(bool, Boolean.TRUE)) {
            Object obj2 = linkedHashMap.get(AbstractC0805e.f5065i);
            if (obj2 == null) {
                obj2 = null;
            }
            C0801a c0801a = (C0801a) obj2;
            if (c0801a != null && (interfaceC2210c2 = (InterfaceC2210c) c0801a.f5054b) != null) {
            }
        } else if (this.f657P == 2 && AbstractC2326h.m5095a(bool, Boolean.FALSE)) {
            Object obj3 = linkedHashMap.get(AbstractC0805e.f5065i);
            if (obj3 == null) {
                obj3 = null;
            }
            C0801a c0801a2 = (C0801a) obj3;
            if (c0801a2 != null && (interfaceC2210c = (InterfaceC2210c) c0801a2.f5054b) != null) {
            }
        }
        C0691d c0691d = this.f677y;
        if (c0691d != null && (i7 = Build.VERSION.SDK_INT) >= 29 && (c0546aM42x = AbstractC0000a.m42x(this.f658f)) != null) {
            if (c0810j.m2430i() != null) {
                autofillIdM404l = c0691d.m2228a(r7.f5091g);
                if (autofillIdM404l != null) {
                }
            } else {
                autofillIdM404l = AbstractC0129f.m404l(c0546aM42x.f3012a);
            }
            C0696i c0696i = i7 >= 29 ? new C0696i(AbstractC0689b.m2223c(AbstractC0193u1.m641k(c0691d.f4329b), autofillIdM404l, i8)) : 0;
            if (c0696i != 0) {
                ViewStructure viewStructure = c0696i.f4330a;
                ViewStructure viewStructure2 = c0696i.f4330a;
                C0806f c0806f = c0810j.f5088d;
                LinkedHashMap linkedHashMap2 = c0806f.f5080c;
                if (!linkedHashMap2.containsKey(C0813m.f5128y)) {
                    Object obj4 = linkedHashMap2.get(C0813m.f5122s);
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    List list = (List) obj4;
                    if (list != null) {
                        AbstractC0695h.m2232a(viewStructure, "android.widget.TextView");
                        AbstractC0695h.m2235d(viewStructure, AbstractC1593j.m3789s(list, "\n"));
                    }
                    Object obj5 = linkedHashMap2.get(C0813m.f5124u);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    C0894b c0894b = (C0894b) obj5;
                    if (c0894b != null) {
                        AbstractC0695h.m2232a(viewStructure, "android.widget.EditText");
                        AbstractC0695h.m2235d(viewStructure, c0894b);
                    }
                    Object obj6 = linkedHashMap2.get(C0813m.f5104a);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    List list2 = (List) obj6;
                    if (list2 != null) {
                        AbstractC0695h.m2233b(viewStructure2, AbstractC1593j.m3789s(list2, "\n"));
                    }
                    Object obj7 = linkedHashMap2.get(C0813m.f5120q);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    m309A(c0806f);
                    C0810j c0810jM2430i = c0810j.m2430i();
                    C1536d c1536dMo1544r = C1536d.f6907e;
                    if (c0810jM2430i != null && (abstractC0446o0M2424c = c0810j.m2424c()) != null) {
                        abstractC0446o0 = abstractC0446o0M2424c.mo1494V().f6090n ? abstractC0446o0M2424c : null;
                        if (abstractC0446o0 != null) {
                            c1536dMo1544r = AbstractC0459v.m1605n(c0810jM2430i.f5085a, 8).mo1544r(abstractC0446o0, true);
                        }
                    }
                    AbstractC0695h.m2234c(viewStructure2, (int) c1536dMo1544r.f6908a, (int) c1536dMo1544r.f6909b, 0, 0, (int) c1536dMo1544r.m3666c(), (int) c1536dMo1544r.m3665b());
                    abstractC0446o0 = c0696i;
                }
            }
        }
        if (abstractC0446o0 != null) {
            Integer numValueOf = Integer.valueOf(i8);
            C1660g c1660g = this.f642A;
            if (c1660g.contains(numValueOf)) {
                c1660g.remove(Integer.valueOf(i8));
            } else {
                this.f678z.put(Integer.valueOf(i8), abstractC0446o0);
            }
        }
        List listM2428g = c0810j.m2428g(false, true);
        int size = listM2428g.size();
        for (int i9 = 0; i9 < size; i9++) {
            m329S((C0810j) listM2428g.get(i9));
        }
    }

    /* renamed from: T */
    public final void m330T(C0810j c0810j) {
        if (this.f677y == null) {
            return;
        }
        int i7 = c0810j.f5091g;
        Integer numValueOf = Integer.valueOf(i7);
        C1659f c1659f = this.f678z;
        if (c1659f.containsKey(numValueOf)) {
            c1659f.remove(Integer.valueOf(i7));
        } else {
            this.f642A.add(Integer.valueOf(i7));
        }
        List listM2428g = c0810j.m2428g(false, true);
        int size = listM2428g.size();
        for (int i8 = 0; i8 < size; i8++) {
            m330T((C0810j) listM2428g.get(i8));
        }
    }

    @Override // androidx.lifecycle.InterfaceC0302e
    /* renamed from: d */
    public final void mo331d(InterfaceC0332t interfaceC0332t) {
        m329S(this.f658f.getSemanticsOwner().m2434a());
        m316D();
    }

    @Override // androidx.lifecycle.InterfaceC0302e
    /* renamed from: e */
    public final void mo332e(InterfaceC0332t interfaceC0332t) {
        m330T(this.f658f.getSemanticsOwner().m2434a());
        m316D();
    }

    @Override // p151t2.C1868c
    /* renamed from: f */
    public final C1732b mo333f(View view) {
        return this.f666n;
    }

    /* renamed from: n */
    public final void m334n(int i7, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        C0810j c0810j;
        C0112b2 c0112b2 = (C0112b2) m342v().get(Integer.valueOf(i7));
        if (c0112b2 == null || (c0810j = c0112b2.f736a) == null) {
            return;
        }
        C0806f c0806f = c0810j.f5088d;
        LinkedHashMap linkedHashMap = c0806f.f5080c;
        String strM313z = m313z(c0810j);
        if (AbstractC2326h.m5095a(str, this.f648G)) {
            Integer num = (Integer) this.f646E.get(Integer.valueOf(i7));
            if (num != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
                return;
            }
            return;
        }
        if (AbstractC2326h.m5095a(str, this.f649H)) {
            Integer num2 = (Integer) this.f647F.get(Integer.valueOf(i7));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (linkedHashMap.containsKey(AbstractC0805e.f5057a) && bundle != null && AbstractC2326h.m5095a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i8 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            if (bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1) <= 0 || i8 < 0) {
                return;
            }
            if (i8 >= (strM313z != null ? strM313z.length() : Integer.MAX_VALUE)) {
                return;
            }
            m309A(c0806f);
            return;
        }
        C0816p c0816p = C0813m.f5121r;
        if (!linkedHashMap.containsKey(c0816p) || bundle == null || !AbstractC2326h.m5095a(str, "androidx.compose.ui.semantics.testTag")) {
            if (AbstractC2326h.m5095a(str, "androidx.compose.ui.semantics.id")) {
                accessibilityNodeInfo.getExtras().putInt(str, c0810j.f5091g);
                return;
            }
            return;
        }
        Object obj = linkedHashMap.get(c0816p);
        if (obj == null) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x010a, code lost:
    
        if (p071i6.AbstractC1074v.m2910c(100, r2) == r3) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0031, B:25:0x005f, B:29:0x0075, B:31:0x007d, B:37:0x008f, B:38:0x0092, B:40:0x0098, B:42:0x009d, B:52:0x00d4, B:45:0x00ad, B:48:0x00be, B:50:0x00ca, B:53:0x00d7, B:54:0x00dc, B:55:0x00dd, B:56:0x00e2, B:57:0x00e3, B:59:0x00ea, B:60:0x00f3, B:20:0x0048), top: B:72:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x010a -> B:14:0x0034). Please report as a decompilation issue!!! */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m335o(p139r5.AbstractC1797c r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeViewAccessibilityDelegateCompat.m335o(r5.c):java.lang.Object");
    }

    /* renamed from: p */
    public final void m336p(long j7, boolean z6) {
        C0816p c0816p;
        if (AbstractC2326h.m5095a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            Collection collectionValues = m342v().values();
            if (C1535c.m3659a(j7, C1535c.f6904d)) {
                return;
            }
            if (Float.isNaN(C1535c.m3660b(j7)) || Float.isNaN(C1535c.m3661c(j7))) {
                throw new IllegalStateException("Offset argument contained a NaN value.");
            }
            if (z6) {
                c0816p = C0813m.f5119p;
            } else {
                if (z6) {
                    throw new C0277p();
                }
                c0816p = C0813m.f5118o;
            }
            Collection<C0112b2> collection = collectionValues;
            if ((collection instanceof Collection) && collection.isEmpty()) {
                return;
            }
            for (C0112b2 c0112b2 : collection) {
                Rect rect = c0112b2.f737b;
                float f7 = rect.left;
                float f8 = rect.top;
                float f9 = rect.right;
                float f10 = rect.bottom;
                if (C1535c.m3660b(j7) >= f7 && C1535c.m3660b(j7) < f9 && C1535c.m3661c(j7) >= f8 && C1535c.m3661c(j7) < f10) {
                    Object obj = c0112b2.f736a.m2429h().f5080c.get(c0816p);
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj != null) {
                        throw new ClassCastException();
                    }
                }
            }
        }
    }

    /* renamed from: q */
    public final AccessibilityEvent m337q(int i7, int i8) {
        C0112b2 c0112b2;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i8);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.f658f;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i7);
        if (m314B() && (c0112b2 = (C0112b2) m342v().get(Integer.valueOf(i7))) != null) {
            accessibilityEventObtain.setPassword(c0112b2.f736a.m2429h().f5080c.containsKey(C0813m.f5128y));
        }
        return accessibilityEventObtain;
    }

    /* renamed from: r */
    public final AccessibilityEvent m338r(int i7, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventM337q = m337q(i7, 8192);
        if (num != null) {
            accessibilityEventM337q.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM337q.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM337q.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventM337q.getText().add(charSequence);
        }
        return accessibilityEventM337q;
    }

    /* renamed from: s */
    public final void m339s(C0810j c0810j, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        C0453s c0453s = c0810j.f5087c;
        boolean z6 = c0810j.f5086b;
        int i7 = c0810j.f5091g;
        boolean z7 = c0453s.f2494t == EnumC1594k.f7008d;
        Object obj = c0810j.m2429h().f5080c.get(C0813m.f5115l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((zBooleanValue || m315C(c0810j)) && m342v().keySet().contains(Integer.valueOf(i7))) {
            arrayList.add(c0810j);
        }
        if (zBooleanValue) {
            linkedHashMap.put(Integer.valueOf(i7), m328Q(AbstractC1446l.m3541o0(c0810j.m2428g(!z6, false)), z7));
            return;
        }
        List listM2428g = c0810j.m2428g(!z6, false);
        int size = listM2428g.size();
        for (int i8 = 0; i8 < size; i8++) {
            m339s((C0810j) listM2428g.get(i8), arrayList, linkedHashMap);
        }
    }

    /* renamed from: t */
    public final int m340t(C0810j c0810j) {
        C0806f c0806f = c0810j.f5088d;
        if (!c0806f.f5080c.containsKey(C0813m.f5104a)) {
            C0816p c0816p = C0813m.f5125v;
            if (c0806f.f5080c.containsKey(c0816p)) {
                ((AbstractC0902j) c0806f.m2421a(c0816p)).getClass();
                return (int) (4294967295L & 0);
            }
        }
        return this.f672t;
    }

    /* renamed from: u */
    public final int m341u(C0810j c0810j) {
        C0806f c0806f = c0810j.f5088d;
        if (!c0806f.f5080c.containsKey(C0813m.f5104a)) {
            C0816p c0816p = C0813m.f5125v;
            if (c0806f.f5080c.containsKey(c0816p)) {
                ((AbstractC0902j) c0806f.m2421a(c0816p)).getClass();
                return (int) (0 >> 32);
            }
        }
        return this.f672t;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: v */
    public final Map m342v() {
        if (this.f676x) {
            this.f676x = false;
            C0810j c0810jM2434a = this.f658f.getSemanticsOwner().m2434a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0453s c0453s = c0810jM2434a.f5087c;
            if (c0453s.m1578y() && c0453s.m1577x()) {
                C1536d c1536dM2426e = c0810jM2434a.m2426e();
                AbstractC0148j0.m455d(new Region(AbstractC0000a.m23k0(c1536dM2426e.f6908a), AbstractC0000a.m23k0(c1536dM2426e.f6909b), AbstractC0000a.m23k0(c1536dM2426e.f6910c), AbstractC0000a.m23k0(c1536dM2426e.f6911d)), c0810jM2434a, linkedHashMap, c0810jM2434a, new Region());
            }
            this.f644C = linkedHashMap;
            if (m314B()) {
                HashMap map = this.f646E;
                map.clear();
                HashMap map2 = this.f647F;
                map2.clear();
                C0112b2 c0112b2 = (C0112b2) m342v().get(-1);
                C0810j c0810j = c0112b2 != null ? c0112b2.f736a : null;
                AbstractC2326h.m5096b(c0810j);
                int i7 = 1;
                ArrayList arrayListM328Q = m328Q(AbstractC1447m.m3545W(c0810j), c0810j.f5087c.f2494t == EnumC1594k.f7008d);
                int iM3543U = AbstractC1447m.m3543U(arrayListM328Q);
                if (1 <= iM3543U) {
                    while (true) {
                        int i8 = ((C0810j) arrayListM328Q.get(i7 - 1)).f5091g;
                        int i9 = ((C0810j) arrayListM328Q.get(i7)).f5091g;
                        map.put(Integer.valueOf(i8), Integer.valueOf(i9));
                        map2.put(Integer.valueOf(i9), Integer.valueOf(i8));
                        if (i7 == iM3543U) {
                            break;
                        }
                        i7++;
                    }
                }
            }
        }
        return this.f644C;
    }

    /* renamed from: x */
    public final String m343x(C0810j c0810j) throws Resources.NotFoundException {
        int iOrdinal;
        Object string = c0810j.f5088d.f5080c.get(C0813m.f5105b);
        if (string == null) {
            string = null;
        }
        LinkedHashMap linkedHashMap = c0810j.f5088d.f5080c;
        Object obj = linkedHashMap.get(C0813m.f5127x);
        if (obj == null) {
            obj = null;
        }
        EnumC0844a enumC0844a = (EnumC0844a) obj;
        Object obj2 = linkedHashMap.get(C0813m.f5120q);
        if (obj2 == null) {
            obj2 = null;
        }
        AndroidComposeView androidComposeView = this.f658f;
        if (enumC0844a != null && (iOrdinal = enumC0844a.ordinal()) != 0 && iOrdinal != 1 && iOrdinal == 2 && string == null) {
            string = androidComposeView.getContext().getResources().getString(R.string.indeterminate);
        }
        Object obj3 = linkedHashMap.get(C0813m.f5126w);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (string == null) {
                string = zBooleanValue ? androidComposeView.getContext().getResources().getString(R.string.selected) : androidComposeView.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(C0813m.f5106c);
        C0803c c0803c = (C0803c) (obj4 != null ? obj4 : null);
        if (c0803c != null) {
            if (c0803c != C0803c.f5055b) {
                if (string == null) {
                    float fM31q = AbstractC0000a.m31q(0.0f, 0.0f, 1.0f);
                    string = androidComposeView.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(fM31q == 0.0f ? 0 : fM31q == 1.0f ? 100 : AbstractC0000a.m33r(AbstractC0000a.m23k0(fM31q * 100), 1, 99)));
                }
            } else if (string == null) {
                string = androidComposeView.getContext().getResources().getString(R.string.in_progress);
            }
        }
        return (String) string;
    }

    /* renamed from: y */
    public final SpannableString m344y(C0810j c0810j) {
        C0894b c0894b;
        AndroidComposeView androidComposeView = this.f658f;
        androidComposeView.getFontFamilyResolver();
        Object obj = c0810j.f5088d.f5080c.get(C0813m.f5124u);
        SpannableString spannableStringM2487e0 = null;
        if (obj == null) {
            obj = null;
        }
        C0894b c0894b2 = (C0894b) obj;
        C0001a c0001a = this.f650I;
        SpannableString spannableString = (SpannableString) m311R(c0894b2 != null ? AbstractC0836a.m2487e0(c0894b2, androidComposeView.getDensity(), c0001a) : null);
        Object obj2 = c0810j.f5088d.f5080c.get(C0813m.f5122s);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list != null && (c0894b = (C0894b) AbstractC1446l.m3532f0(list)) != null) {
            spannableStringM2487e0 = AbstractC0836a.m2487e0(c0894b, androidComposeView.getDensity(), c0001a);
        }
        return spannableString == null ? (SpannableString) m311R(spannableStringM2487e0) : spannableString;
    }
}
