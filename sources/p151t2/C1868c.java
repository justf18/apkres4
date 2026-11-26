package p151t2;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p134r.C1732b;
import p158u2.C1988h;
import p158u2.C1994n;
import p158u2.InterfaceC2005y;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.c */
/* loaded from: classes.dex */
public class C1868c {

    /* renamed from: e */
    public static final View.AccessibilityDelegate f7795e = new View.AccessibilityDelegate();

    /* renamed from: c */
    public final View.AccessibilityDelegate f7796c;

    /* renamed from: d */
    public final C1860a f7797d;

    public C1868c() {
        this(f7795e);
    }

    /* renamed from: a */
    public boolean mo1279a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f7796c.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: f */
    public C1732b mo333f(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderM4216a = AbstractC1864b.m4216a(this.f7796c, view);
        if (accessibilityNodeProviderM4216a != null) {
            return new C1732b(9, accessibilityNodeProviderM4216a);
        }
        return null;
    }

    /* renamed from: g */
    public void mo1280g(View view, AccessibilityEvent accessibilityEvent) {
        this.f7796c.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: h */
    public void mo1281h(View view, C1994n c1994n) {
        this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
    }

    /* renamed from: i */
    public void mo1282i(View view, AccessibilityEvent accessibilityEvent) {
        this.f7796c.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: j */
    public boolean mo1283j(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f7796c.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: k */
    public boolean mo1284k(View view, int i7, Bundle bundle) {
        boolean zM4217b;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z6 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= list.size()) {
                break;
            }
            C1988h c1988h = (C1988h) list.get(i8);
            if (c1988h.m4503a() == i7) {
                Class cls = c1988h.f7991c;
                InterfaceC2005y interfaceC2005y = c1988h.f7992d;
                if (interfaceC2005y != null) {
                    if (cls != null) {
                        try {
                            if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception unused) {
                        }
                    }
                    zM4217b = interfaceC2005y.mo77d(view);
                }
            } else {
                i8++;
            }
        }
        zM4217b = false;
        if (!zM4217b) {
            zM4217b = AbstractC1864b.m4217b(this.f7796c, view, i7, bundle);
        }
        if (zM4217b || i7 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zM4217b;
        }
        int i9 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i9)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i10 = 0;
            while (true) {
                if (clickableSpanArr == null || i10 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i10])) {
                    clickableSpan.onClick(view);
                    z6 = true;
                    break;
                }
                i10++;
            }
        }
        return z6;
    }

    /* renamed from: l */
    public void mo1285l(View view, int i7) {
        this.f7796c.sendAccessibilityEvent(view, i7);
    }

    /* renamed from: m */
    public void mo1286m(View view, AccessibilityEvent accessibilityEvent) {
        this.f7796c.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1868c(View.AccessibilityDelegate accessibilityDelegate) {
        this.f7796c = accessibilityDelegate;
        this.f7797d = new C1860a(this);
    }
}
