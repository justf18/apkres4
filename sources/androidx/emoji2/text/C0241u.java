package androidx.emoji2.text;

import android.animation.ValueAnimator;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.fragment.app.AbstractC0258f0;
import androidx.fragment.app.AbstractComponentCallbacksC0279q;
import androidx.fragment.app.C0259g;
import androidx.fragment.app.C0264i0;
import androidx.fragment.app.C0272m0;
import androidx.lifecycle.AbstractC0311i0;
import androidx.lifecycle.AbstractC0321n0;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0317l0;
import androidx.lifecycle.C0323o0;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.InterfaceC0327q0;
import androidx.recyclerview.widget.AbstractC0354e1;
import androidx.recyclerview.widget.AbstractC0356f0;
import androidx.recyclerview.widget.C0346c;
import androidx.recyclerview.widget.C0353e0;
import androidx.recyclerview.widget.C0388q0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p001a0.C0001a;
import p005a4.C0047a;
import p010b0.C0416h;
import p011b1.C0453s;
import p011b1.InterfaceC0454s0;
import p015b5.C0525f;
import p027d2.C0700d;
import p036e3.ChoreographerFrameCallbackC0741a;
import p040f.C0780k0;
import p044f3.C0825a;
import p048g.AbstractC0836a;
import p049g0.AbstractC0843g;
import p049g0.C0842f;
import p075j2.AbstractC1121d;
import p076j3.AbstractC1124b;
import p076j3.C1123a;
import p076j3.C1125c;
import p083k2.AbstractC1193n;
import p087l.C1286n0;
import p087l.C1322v;
import p090l2.AbstractC1354d;
import p090l2.AbstractC1355e;
import p091l3.C1372i;
import p107n3.C1501d;
import p122p2.InterfaceC1602e;
import p123p4.C1615e;
import p123p4.InterfaceC1619i;
import p153t4.C1960c;
import p153t4.C1962e;
import p153t4.InterfaceC1959b;
import p166v3.C2036g;
import p172w2.InterfaceC2084g;
import p176x1.C2125e;
import p176x1.C2126f;
import p176x1.EnumC2124d;
import p182y1.C2180b;
import p187z.AbstractC2217b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.u */
/* loaded from: classes.dex */
public final class C0241u implements InterfaceC1602e, InterfaceC1619i, InterfaceC2084g {

    /* renamed from: g */
    public static C0241u f1447g;

    /* renamed from: c */
    public final /* synthetic */ int f1448c;

    /* renamed from: d */
    public Object f1449d;

    /* renamed from: e */
    public Object f1450e;

    /* renamed from: f */
    public Object f1451f;

    public /* synthetic */ C0241u(int i7, boolean z6) {
        this.f1448c = i7;
    }

    /* renamed from: O */
    public static C0241u m844O(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0241u(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: P */
    public static C0241u m845P(Context context, AttributeSet attributeSet, int[] iArr, int i7) {
        return new C0241u(context, context.obtainStyledAttributes(attributeSet, iArr, i7, 0));
    }

    /* renamed from: q */
    public static boolean m846q(Editable editable, KeyEvent keyEvent, boolean z6) {
        C0221c0[] c0221c0Arr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c0221c0Arr = (C0221c0[]) editable.getSpans(selectionStart, selectionEnd, C0221c0.class)) != null && c0221c0Arr.length > 0) {
                for (C0221c0 c0221c0 : c0221c0Arr) {
                    int spanStart = editable.getSpanStart(c0221c0);
                    int spanEnd = editable.getSpanEnd(c0221c0);
                    if ((z6 && spanStart == selectionStart) || ((!z6 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: A */
    public Drawable m847A(int i7) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f1450e;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0) ? typedArray.getDrawable(i7) : AbstractC0836a.m2463H((Context) this.f1449d, resourceId);
    }

    /* renamed from: B */
    public Drawable m848B(int i7) {
        int resourceId;
        Drawable drawableM3178d;
        if (!((TypedArray) this.f1450e).hasValue(i7) || (resourceId = ((TypedArray) this.f1450e).getResourceId(i7, 0)) == 0) {
            return null;
        }
        C1322v c1322vM3248a = C1322v.m3248a();
        Context context = (Context) this.f1449d;
        synchronized (c1322vM3248a) {
            drawableM3178d = c1322vM3248a.f6452a.m3178d(context, resourceId, true);
        }
        return drawableM3178d;
    }

    /* renamed from: C */
    public Typeface m849C(int i7, int i8, C1286n0 c1286n0) {
        int resourceId = ((TypedArray) this.f1450e).getResourceId(i7, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f1451f) == null) {
            this.f1451f = new TypedValue();
        }
        Context context = (Context) this.f1449d;
        TypedValue typedValue = (TypedValue) this.f1451f;
        ThreadLocal threadLocal = AbstractC1193n.f6127a;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC1193n.m3089b(context, resourceId, typedValue, i8, c1286n0, true, false);
    }

    /* renamed from: D */
    public List m850D() {
        ArrayList arrayList;
        if (((ArrayList) this.f1449d).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f1449d)) {
            arrayList = new ArrayList((ArrayList) this.f1449d);
        }
        return arrayList;
    }

    /* renamed from: E */
    public int m851E(int i7) {
        C0346c c0346c = (C0346c) this.f1450e;
        if (i7 < 0) {
            return -1;
        }
        int childCount = ((C0353e0) this.f1449d).f1984a.getChildCount();
        int i8 = i7;
        while (i8 < childCount) {
            int iM1262b = i7 - (i8 - c0346c.m1262b(i8));
            if (iM1262b == 0) {
                while (c0346c.m1264d(i8)) {
                    i8++;
                }
                return i8;
            }
            i8 += iM1262b;
        }
        return -1;
    }

    /* renamed from: F */
    public double m852F(double d7) {
        if (d7 < 0.0d) {
            d7 = 0.0d;
        } else if (d7 > 1.0d) {
            d7 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) this.f1450e, d7);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = (float[]) this.f1449d;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = (double[]) this.f1450e;
        double d8 = dArr[i8];
        double d9 = dArr[i9];
        double d10 = (f7 - f8) / (d8 - d9);
        return ((((d7 * d7) - (d9 * d9)) * d10) / 2.0d) + ((d7 - d9) * (f8 - (d10 * d9))) + ((double[]) this.f1451f)[i9];
    }

    /* renamed from: G */
    public View m853G(int i7) {
        return ((C0353e0) this.f1449d).f1984a.getChildAt(i7);
    }

    /* renamed from: H */
    public int m854H() {
        return ((C0353e0) this.f1449d).f1984a.getChildCount();
    }

    /* renamed from: I */
    public double m855I(double d7, double d8) {
        return Math.sin((m852F(d7) + d8) * 6.283185307179586d);
    }

    /* renamed from: J */
    public boolean m856J(CharSequence charSequence, int i7, int i8, C0219b0 c0219b0) {
        if ((c0219b0.f1400c & 3) == 0) {
            InterfaceC0228h interfaceC0228h = (InterfaceC0228h) this.f1451f;
            C0825a c0825aM806b = c0219b0.m806b();
            int iM2439a = c0825aM806b.m2439a(8);
            if (iM2439a != 0) {
                ((ByteBuffer) c0825aM806b.f5160d).getShort(iM2439a + c0825aM806b.f5157a);
            }
            C0222d c0222d = (C0222d) interfaceC0228h;
            c0222d.getClass();
            ThreadLocal threadLocal = C0222d.f1406b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i7 < i8) {
                sb.append(charSequence.charAt(i7));
                i7++;
            }
            TextPaint textPaint = c0222d.f1407a;
            String string = sb.toString();
            int i9 = AbstractC1355e.f6533a;
            boolean zM3335a = AbstractC1354d.m3335a(textPaint, string);
            int i10 = c0219b0.f1400c & 4;
            c0219b0.f1400c = zM3335a ? i10 | 2 : i10 | 1;
        }
        return (c0219b0.f1400c & 3) == 2;
    }

    /* renamed from: K */
    public void m857K(View view) {
        ((ArrayList) this.f1451f).add(view);
        C0353e0 c0353e0 = (C0353e0) this.f1449d;
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        if (abstractC0354e1M1138J != null) {
            abstractC0354e1M1138J.onEnteredHiddenState(c0353e0.f1984a);
        }
    }

    /* renamed from: L */
    public void m858L(C0272m0 c0272m0) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
        String str = abstractComponentCallbacksC0279q.f1668g;
        HashMap map = (HashMap) this.f1450e;
        if (map.get(str) != null) {
            return;
        }
        map.put(abstractComponentCallbacksC0279q.f1668g, c0272m0);
        if (AbstractC0258f0.m910z(2)) {
            abstractComponentCallbacksC0279q.toString();
        }
    }

    /* renamed from: M */
    public void m859M(C0272m0 c0272m0) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
        if (abstractComponentCallbacksC0279q.f1648C) {
            ((C0264i0) this.f1451f).m960c(abstractComponentCallbacksC0279q);
        }
        if (((C0272m0) ((HashMap) this.f1450e).put(abstractComponentCallbacksC0279q.f1668g, null)) != null && AbstractC0258f0.m910z(2)) {
            abstractComponentCallbacksC0279q.toString();
        }
    }

    /* renamed from: N */
    public boolean m860N(int i7, C0700d c0700d, C2125e c2125e) {
        C2180b c2180b = (C2180b) this.f1450e;
        EnumC2124d[] enumC2124dArr = c2125e.f8557U;
        int[] iArr = c2125e.f8601t;
        c2180b.f8985a = enumC2124dArr[0];
        c2180b.f8986b = enumC2124dArr[1];
        c2180b.f8987c = c2125e.m4718r();
        c2180b.f8988d = c2125e.m4714l();
        c2180b.f8993i = false;
        c2180b.f8994j = i7;
        EnumC2124d enumC2124d = c2180b.f8985a;
        EnumC2124d enumC2124d2 = EnumC2124d.f8534e;
        boolean z6 = enumC2124d == enumC2124d2;
        boolean z7 = c2180b.f8986b == enumC2124d2;
        boolean z8 = z6 && c2125e.f8561Y > 0.0f;
        boolean z9 = z7 && c2125e.f8561Y > 0.0f;
        EnumC2124d enumC2124d3 = EnumC2124d.f8532c;
        if (z8 && iArr[0] == 4) {
            c2180b.f8985a = enumC2124d3;
        }
        if (z9 && iArr[1] == 4) {
            c2180b.f8986b = enumC2124d3;
        }
        c0700d.m2245b(c2125e, c2180b);
        c2125e.m4703P(c2180b.f8989e);
        c2125e.m4700M(c2180b.f8990f);
        c2125e.f8541E = c2180b.f8992h;
        c2125e.m4697J(c2180b.f8991g);
        c2180b.f8994j = 0;
        return c2180b.f8993i;
    }

    /* renamed from: Q */
    public void m861Q() {
        InterfaceC0454s0 interfaceC0454s0 = ((C0453s) this.f1449d).f2485k;
        if (interfaceC0454s0 != null) {
            ((AndroidComposeView) interfaceC0454s0).m301s();
        }
    }

    /* renamed from: R */
    public Object m862R(CharSequence charSequence, int i7, int i8, int i9, boolean z6, InterfaceC0238r interfaceC0238r) {
        int i10;
        char c7;
        C0240t c0240t = new C0240t((C0244x) ((C0245y) this.f1450e).f1465e);
        int iCodePointAt = Character.codePointAt(charSequence, i7);
        int i11 = 0;
        boolean zMo598h = true;
        int iCharCount = i7;
        loop0: while (true) {
            i10 = iCharCount;
            while (iCharCount < i8 && i11 < i9 && zMo598h) {
                SparseArray sparseArray = ((C0244x) c0240t.f1445f).f1461a;
                C0244x c0244x = sparseArray == null ? null : (C0244x) sparseArray.get(iCodePointAt);
                if (c0240t.f1441b == 2) {
                    if (c0244x != null) {
                        c0240t.f1445f = c0244x;
                        c0240t.f1443d++;
                    } else {
                        if (iCodePointAt == 65038) {
                            c0240t.m841d();
                        } else if (iCodePointAt != 65039) {
                            C0244x c0244x2 = (C0244x) c0240t.f1445f;
                            if (c0244x2.f1462b != null) {
                                if (c0240t.f1443d != 1) {
                                    c0240t.f1446g = c0244x2;
                                    c0240t.m841d();
                                } else if (c0240t.m842e()) {
                                    c0240t.f1446g = (C0244x) c0240t.f1445f;
                                    c0240t.m841d();
                                } else {
                                    c0240t.m841d();
                                }
                                c7 = 3;
                            } else {
                                c0240t.m841d();
                            }
                        }
                        c7 = 1;
                    }
                    c7 = 2;
                } else if (c0244x == null) {
                    c0240t.m841d();
                    c7 = 1;
                } else {
                    c0240t.f1441b = 2;
                    c0240t.f1445f = c0244x;
                    c0240t.f1443d = 1;
                    c7 = 2;
                }
                c0240t.f1442c = iCodePointAt;
                if (c7 == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i10)) + i10;
                    if (iCharCount < i8) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c7 == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i8) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c7 == 3) {
                    if (z6 || !m856J(charSequence, i10, iCharCount, ((C0244x) c0240t.f1446g).f1462b)) {
                        zMo598h = interfaceC0238r.mo598h(charSequence, i10, iCharCount, ((C0244x) c0240t.f1446g).f1462b);
                        i11++;
                    }
                }
            }
            break loop0;
        }
        if (c0240t.f1441b == 2 && ((C0244x) c0240t.f1445f).f1462b != null && ((c0240t.f1443d > 1 || c0240t.m842e()) && i11 < i9 && zMo598h && (z6 || !m856J(charSequence, i10, iCharCount, ((C0244x) c0240t.f1445f).f1462b)))) {
            interfaceC0238r.mo598h(charSequence, i10, iCharCount, ((C0244x) c0240t.f1445f).f1462b);
        }
        return interfaceC0238r.mo594c();
    }

    /* renamed from: S */
    public void m863S() {
        ((TypedArray) this.f1450e).recycle();
    }

    /* renamed from: T */
    public void m864T(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == AbstractC2217b.f9086a) {
            this.f1451f = obj;
            return;
        }
        synchronized (this.f1450e) {
            C0842f c0842f = (C0842f) ((AtomicReference) this.f1449d).get();
            int iM2527a = c0842f.m2527a(id);
            if (iM2527a < 0) {
                ((AtomicReference) this.f1449d).set(c0842f.m2528b(id, obj));
            } else {
                c0842f.f5209c[iM2527a] = obj;
            }
        }
    }

    /* renamed from: U */
    public void m865U(C2126f c2126f, int i7, int i8, int i9) {
        int i10 = c2126f.f8570d0;
        int i11 = c2126f.f8572e0;
        c2126f.f8570d0 = 0;
        c2126f.f8572e0 = 0;
        c2126f.m4703P(i8);
        c2126f.m4700M(i9);
        if (i10 < 0) {
            c2126f.f8570d0 = 0;
        } else {
            c2126f.f8570d0 = i10;
        }
        if (i11 < 0) {
            c2126f.f8572e0 = 0;
        } else {
            c2126f.f8572e0 = i11;
        }
        C2126f c2126f2 = (C2126f) this.f1451f;
        c2126f2.f8628x0 = i7;
        c2126f2.m4731V();
    }

    /* renamed from: V */
    public void m866V(View view) {
        if (((ArrayList) this.f1451f).remove(view)) {
            C0353e0 c0353e0 = (C0353e0) this.f1449d;
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
            if (abstractC0354e1M1138J != null) {
                abstractC0354e1M1138J.onLeftHiddenState(c0353e0.f1984a);
            }
        }
    }

    /* renamed from: W */
    public void m867W() {
        ArrayList arrayList = (ArrayList) this.f1450e;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("empty stack");
        }
        this.f1451f = arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: X */
    public void m868X(C2126f c2126f) {
        ArrayList arrayList = (ArrayList) this.f1449d;
        arrayList.clear();
        int size = c2126f.f8625u0.size();
        for (int i7 = 0; i7 < size; i7++) {
            C2125e c2125e = (C2125e) c2126f.f8625u0.get(i7);
            EnumC2124d[] enumC2124dArr = c2125e.f8557U;
            EnumC2124d enumC2124d = enumC2124dArr[0];
            EnumC2124d enumC2124d2 = EnumC2124d.f8534e;
            if (enumC2124d == enumC2124d2 || enumC2124dArr[1] == enumC2124d2) {
                arrayList.add(c2125e);
            }
        }
        c2126f.f8627w0.f8998b = true;
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: a */
    public int mo592a() {
        int i7 = ((ExtendedFloatingActionButton) this.f1451f).f3481J;
        return i7 == -1 ? ((C0170o2) this.f1449d).mo592a() : (i7 == 0 || i7 == -2) ? ((C1615e) this.f1450e).f7050d.getMeasuredHeight() : i7;
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: b */
    public int mo593b() {
        int i7 = ((ExtendedFloatingActionButton) this.f1451f).f3480I;
        return i7 == -1 ? ((C0170o2) this.f1449d).mo593b() : (i7 == 0 || i7 == -2) ? ((C1615e) this.f1450e).mo593b() : i7;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: c */
    public ClipDescription mo869c() {
        return (ClipDescription) this.f1450e;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: d */
    public Object mo870d() {
        return null;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: e */
    public Uri mo871e() {
        return (Uri) this.f1449d;
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: f */
    public int mo597f() {
        return ((ExtendedFloatingActionButton) this.f1451f).f3474C;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: h */
    public Uri mo873h() {
        return (Uri) this.f1451f;
    }

    /* renamed from: i */
    public void m874i(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (((ArrayList) this.f1449d).contains(abstractComponentCallbacksC0279q)) {
            throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC0279q);
        }
        synchronized (((ArrayList) this.f1449d)) {
            ((ArrayList) this.f1449d).add(abstractComponentCallbacksC0279q);
        }
        abstractComponentCallbacksC0279q.f1674m = true;
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: j */
    public int mo599j() {
        return ((ExtendedFloatingActionButton) this.f1451f).f3473B;
    }

    /* renamed from: k */
    public void m875k(double d7, float f7) {
        int length = ((float[]) this.f1449d).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.f1450e, d7);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f1450e = Arrays.copyOf((double[]) this.f1450e, length);
        this.f1449d = Arrays.copyOf((float[]) this.f1449d, length);
        this.f1451f = new double[length];
        double[] dArr = (double[]) this.f1450e;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.f1450e)[iBinarySearch] = d7;
        ((float[]) this.f1449d)[iBinarySearch] = f7;
    }

    /* renamed from: l */
    public void m876l(int[] iArr, ValueAnimator valueAnimator) {
        C1372i c1372i = new C1372i(iArr, valueAnimator);
        valueAnimator.addListener((C0047a) this.f1451f);
        ((ArrayList) this.f1449d).add(c1372i);
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: m */
    public ViewGroup.LayoutParams mo601m() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f1451f;
        int i7 = extendedFloatingActionButton.f3480I;
        if (i7 == 0) {
            i7 = -2;
        }
        int i8 = extendedFloatingActionButton.f3481J;
        return new ViewGroup.LayoutParams(i7, i8 != 0 ? i8 : -2);
    }

    /* renamed from: n */
    public void m877n(View view, int i7, boolean z6) {
        RecyclerView recyclerView = ((C0353e0) this.f1449d).f1984a;
        int childCount = i7 < 0 ? recyclerView.getChildCount() : m851E(i7);
        ((C0346c) this.f1450e).m1265e(childCount, z6);
        if (z6) {
            m857K(view);
        }
        recyclerView.addView(view, childCount);
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        AbstractC0356f0 abstractC0356f0 = recyclerView.f1889n;
        if (abstractC0356f0 != null && abstractC0354e1M1138J != null) {
            abstractC0356f0.onViewAttachedToWindow(abstractC0354e1M1138J);
        }
        ArrayList arrayList = recyclerView.f1844C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C2036g) recyclerView.f1844C.get(size)).getClass();
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) c0388q0).width != -1 || ((ViewGroup.MarginLayoutParams) c0388q0).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    /* renamed from: o */
    public void m878o(View view, int i7, ViewGroup.LayoutParams layoutParams, boolean z6) {
        RecyclerView recyclerView = ((C0353e0) this.f1449d).f1984a;
        int childCount = i7 < 0 ? recyclerView.getChildCount() : m851E(i7);
        ((C0346c) this.f1450e).m1265e(childCount, z6);
        if (z6) {
            m857K(view);
        }
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        if (abstractC0354e1M1138J != null) {
            if (!abstractC0354e1M1138J.isTmpDetached() && !abstractC0354e1M1138J.shouldIgnore()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC0354e1M1138J + recyclerView.m1193z());
            }
            abstractC0354e1M1138J.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    @Override // p122p2.InterfaceC1602e
    public void onCancel() {
        View view = (View) this.f1449d;
        view.clearAnimation();
        ((ViewGroup) this.f1450e).endViewTransition(view);
        ((C0259g) this.f1451f).m364d();
    }

    /* renamed from: p */
    public void m879p() {
        ((ArrayList) this.f1450e).clear();
        this.f1451f = this.f1449d;
        C0453s c0453s = (C0453s) this.f1449d;
        C0170o2 c0170o2 = c0453s.f2481g;
        C0416h c0416h = (C0416h) c0170o2.f862d;
        int i7 = c0416h.f2331e;
        while (true) {
            i7--;
            if (-1 >= i7) {
                c0416h.m1431f();
                ((C0140h0) c0170o2.f863e).invoke();
                return;
            }
            c0453s.m1551A((C0453s) c0416h.f2329c[i7]);
        }
    }

    /* renamed from: r */
    public void m880r(int i7) {
        AbstractC0354e1 abstractC0354e1M1138J;
        int iM851E = m851E(i7);
        ((C0346c) this.f1450e).m1266f(iM851E);
        RecyclerView recyclerView = ((C0353e0) this.f1449d).f1984a;
        View childAt = recyclerView.getChildAt(iM851E);
        if (childAt != null && (abstractC0354e1M1138J = RecyclerView.m1138J(childAt)) != null) {
            if (abstractC0354e1M1138J.isTmpDetached() && !abstractC0354e1M1138J.shouldIgnore()) {
                throw new IllegalArgumentException("called detach on an already detached child " + abstractC0354e1M1138J + recyclerView.m1193z());
            }
            abstractC0354e1M1138J.addFlags(256);
        }
        recyclerView.detachViewFromParent(iM851E);
    }

    /* renamed from: s */
    public AbstractComponentCallbacksC0279q m881s(String str) {
        C0272m0 c0272m0 = (C0272m0) ((HashMap) this.f1450e).get(str);
        if (c0272m0 != null) {
            return c0272m0.f1618c;
        }
        return null;
    }

    /* renamed from: t */
    public AbstractComponentCallbacksC0279q m882t(String str) {
        for (C0272m0 c0272m0 : ((HashMap) this.f1450e).values()) {
            if (c0272m0 != null) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM882t = c0272m0.f1618c;
                if (!str.equals(abstractComponentCallbacksC0279qM882t.f1668g)) {
                    abstractComponentCallbacksC0279qM882t = abstractComponentCallbacksC0279qM882t.f1683v.f1538c.m882t(str);
                }
                if (abstractComponentCallbacksC0279qM882t != null) {
                    return abstractComponentCallbacksC0279qM882t;
                }
            }
        }
        return null;
    }

    public String toString() {
        switch (this.f1448c) {
            case 4:
                return ((C0346c) this.f1450e).toString() + ", hidden list:" + ((ArrayList) this.f1451f).size();
            case 13:
                return "pos =" + Arrays.toString((double[]) this.f1450e) + " period=" + Arrays.toString((float[]) this.f1449d);
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public AbstractC0321n0 m883u(Class cls, String str) {
        AbstractC0321n0 abstractC0321n0Mo1033b;
        InterfaceC0327q0 interfaceC0327q0 = (InterfaceC0327q0) this.f1450e;
        AbstractC2326h.m5099e("key", str);
        C0329r0 c0329r0 = (C0329r0) this.f1449d;
        c0329r0.getClass();
        LinkedHashMap linkedHashMap = c0329r0.f1786a;
        AbstractC0321n0 abstractC0321n0 = (AbstractC0321n0) linkedHashMap.get(str);
        if (!cls.isInstance(abstractC0321n0)) {
            C1125c c1125c = new C1125c((AbstractC1124b) this.f1451f);
            c1125c.f5875a.put(C0323o0.f1781d, str);
            try {
                abstractC0321n0Mo1033b = interfaceC0327q0.mo78e(cls, c1125c);
            } catch (AbstractMethodError unused) {
                abstractC0321n0Mo1033b = interfaceC0327q0.mo1033b(cls);
            }
            AbstractC2326h.m5099e("viewModel", abstractC0321n0Mo1033b);
            AbstractC0321n0 abstractC0321n02 = (AbstractC0321n0) linkedHashMap.put(str, abstractC0321n0Mo1033b);
            if (abstractC0321n02 != null) {
                abstractC0321n02.mo959b();
            }
            return abstractC0321n0Mo1033b;
        }
        C0317l0 c0317l0 = interfaceC0327q0 instanceof C0317l0 ? (C0317l0) interfaceC0327q0 : null;
        if (c0317l0 != null) {
            AbstractC2326h.m5096b(abstractC0321n0);
            AbstractC0322o abstractC0322o = c0317l0.f1767f;
            if (abstractC0322o != null) {
                C1501d c1501d = c0317l0.f1768g;
                AbstractC2326h.m5096b(c1501d);
                AbstractC0311i0.m1027a(abstractC0321n0, c1501d, abstractC0322o);
            }
        }
        AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get", abstractC0321n0);
        return abstractC0321n0;
    }

    /* renamed from: v */
    public Object m884v() {
        if (Thread.currentThread().getId() == AbstractC2217b.f9086a) {
            return this.f1451f;
        }
        C0842f c0842f = (C0842f) ((AtomicReference) this.f1449d).get();
        int iM2527a = c0842f.m2527a(Thread.currentThread().getId());
        if (iM2527a >= 0) {
            return c0842f.f5209c[iM2527a];
        }
        return null;
    }

    /* renamed from: w */
    public ArrayList m885w() {
        ArrayList arrayList = new ArrayList();
        for (C0272m0 c0272m0 : ((HashMap) this.f1450e).values()) {
            if (c0272m0 != null) {
                arrayList.add(c0272m0);
            }
        }
        return arrayList;
    }

    /* renamed from: x */
    public View m886x(int i7) {
        return ((C0353e0) this.f1449d).f1984a.getChildAt(m851E(i7));
    }

    /* renamed from: y */
    public int m887y() {
        return ((C0353e0) this.f1449d).f1984a.getChildCount() - ((ArrayList) this.f1451f).size();
    }

    /* renamed from: z */
    public ColorStateList m888z(int i7) {
        int resourceId;
        ColorStateList colorStateListM2981c;
        TypedArray typedArray = (TypedArray) this.f1450e;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateListM2981c = AbstractC1121d.m2981c((Context) this.f1449d, resourceId)) == null) ? typedArray.getColorStateList(i7) : colorStateListM2981c;
    }

    public /* synthetic */ C0241u(Object obj, Object obj2, Object obj3, int i7) {
        this.f1448c = i7;
        this.f1449d = obj;
        this.f1450e = obj2;
        this.f1451f = obj3;
    }

    public C0241u(int i7) {
        this.f1448c = i7;
        switch (i7) {
            case 10:
                this.f1449d = new ArrayList();
                this.f1450e = null;
                this.f1451f = new C0047a(10, this);
                break;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                this.f1449d = new AtomicReference(AbstractC0843g.f5210a);
                this.f1450e = new Object();
                break;
            default:
                this.f1449d = new ArrayList();
                this.f1450e = new HashMap();
                break;
        }
    }

    public C0241u(C0329r0 c0329r0, InterfaceC0327q0 interfaceC0327q0, AbstractC1124b abstractC1124b) {
        this.f1448c = 3;
        AbstractC2326h.m5099e("store", c0329r0);
        AbstractC2326h.m5099e("defaultCreationExtras", abstractC1124b);
        this.f1449d = c0329r0;
        this.f1450e = interfaceC0327q0;
        this.f1451f = abstractC1124b;
    }

    public C0241u(C0353e0 c0353e0) {
        this.f1448c = 4;
        this.f1449d = c0353e0;
        this.f1450e = new C0346c();
        this.f1451f = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0241u(FrameLayout frameLayout) {
        Object c1960c;
        this.f1448c = 11;
        Object obj = (InterfaceC1959b) frameLayout;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 34) {
            c1960c = new C1962e();
        } else {
            c1960c = i7 >= 33 ? new C1960c() : null;
        }
        this.f1449d = c1960c;
        this.f1450e = (FrameLayout) obj;
        this.f1451f = frameLayout;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0241u(C0329r0 c0329r0, InterfaceC0327q0 interfaceC0327q0) {
        this(c0329r0, interfaceC0327q0, C1123a.f5874b);
        this.f1448c = 3;
        AbstractC2326h.m5099e("store", c0329r0);
    }

    public C0241u(Context context, TypedArray typedArray) {
        this.f1448c = 8;
        this.f1449d = context;
        this.f1450e = typedArray;
    }

    public C0241u(Context context, LocationManager locationManager) {
        this.f1448c = 7;
        this.f1451f = new C0780k0();
        this.f1449d = context;
        this.f1450e = locationManager;
    }

    public C0241u(C2126f c2126f) {
        this.f1448c = 15;
        this.f1449d = new ArrayList();
        this.f1450e = new C2180b();
        this.f1451f = c2126f;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: g */
    public void mo872g() {
    }

    public C0241u(C0245y c0245y, C0525f c0525f, C0222d c0222d, Set set) {
        this.f1448c = 0;
        this.f1449d = c0525f;
        this.f1450e = c0245y;
        this.f1451f = c0222d;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m862R(str, 0, str.length(), 1, true, new C0239s(str, 0));
        }
    }

    public C0241u(C0453s c0453s) {
        this.f1448c = 5;
        this.f1449d = c0453s;
        this.f1450e = new ArrayList();
        this.f1451f = c0453s;
    }

    public C0241u(C0001a c0001a) {
        this.f1448c = 6;
        this.f1448c = 6;
        this.f1449d = c0001a;
        this.f1450e = Choreographer.getInstance();
        this.f1451f = new ChoreographerFrameCallbackC0741a(this);
    }

    public C0241u(ExtendedFloatingActionButton extendedFloatingActionButton, C0170o2 c0170o2, C1615e c1615e) {
        this.f1448c = 9;
        this.f1451f = extendedFloatingActionButton;
        this.f1449d = c0170o2;
        this.f1450e = c1615e;
    }
}
