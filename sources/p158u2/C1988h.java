package p158u2;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import okhttp3.internal.http2.Http2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.h */
/* loaded from: classes.dex */
public final class C1988h {

    /* renamed from: e */
    public static final C1988h f7976e = new C1988h(1, (String) null);

    /* renamed from: f */
    public static final C1988h f7977f = new C1988h(2, (String) null);

    /* renamed from: g */
    public static final C1988h f7978g;

    /* renamed from: h */
    public static final C1988h f7979h;

    /* renamed from: i */
    public static final C1988h f7980i;

    /* renamed from: j */
    public static final C1988h f7981j;

    /* renamed from: k */
    public static final C1988h f7982k;

    /* renamed from: l */
    public static final C1988h f7983l;

    /* renamed from: m */
    public static final C1988h f7984m;

    /* renamed from: n */
    public static final C1988h f7985n;

    /* renamed from: o */
    public static final C1988h f7986o;

    /* renamed from: p */
    public static final C1988h f7987p;

    /* renamed from: q */
    public static final C1988h f7988q;

    /* renamed from: a */
    public final Object f7989a;

    /* renamed from: b */
    public final int f7990b;

    /* renamed from: c */
    public final Class f7991c;

    /* renamed from: d */
    public final InterfaceC2005y f7992d;

    static {
        new C1988h(4, (String) null);
        new C1988h(8, (String) null);
        f7978g = new C1988h(16, (String) null);
        new C1988h(32, (String) null);
        f7979h = new C1988h(64, (String) null);
        f7980i = new C1988h(128, (String) null);
        new C1988h(256, AbstractC1998r.class);
        new C1988h(512, AbstractC1998r.class);
        new C1988h(1024, AbstractC1999s.class);
        new C1988h(2048, AbstractC1999s.class);
        f7981j = new C1988h(4096, (String) null);
        f7982k = new C1988h(8192, (String) null);
        new C1988h(Http2.INITIAL_MAX_FRAME_SIZE, (String) null);
        new C1988h(32768, (String) null);
        new C1988h(65536, (String) null);
        new C1988h(131072, AbstractC2003w.class);
        f7983l = new C1988h(262144, (String) null);
        f7984m = new C1988h(524288, (String) null);
        f7985n = new C1988h(1048576, (String) null);
        new C1988h(2097152, AbstractC2004x.class);
        int i7 = Build.VERSION.SDK_INT;
        new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AbstractC2001u.class);
        f7986o = new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f7987p = new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new C1988h(i7 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new C1988h(i7 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new C1988h(i7 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new C1988h(i7 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        f7988q = new C1988h(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, AbstractC2002v.class);
        new C1988h(i7 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, AbstractC2000t.class);
        new C1988h(i7 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new C1988h(i7 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new C1988h(i7 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new C1988h(i7 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new C1988h(i7 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new C1988h(i7 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new C1988h(i7 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new C1988h(i7 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new C1988h(i7 >= 34 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public C1988h(int i7, String str) {
        this(null, i7, str, null, null);
    }

    /* renamed from: a */
    public final int m4503a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f7989a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1988h)) {
            return false;
        }
        Object obj2 = ((C1988h) obj).f7989a;
        Object obj3 = this.f7989a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f7989a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strM4532d = C1994n.m4532d(this.f7990b);
        if (strM4532d.equals("ACTION_UNKNOWN")) {
            Object obj = this.f7989a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM4532d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strM4532d);
        return sb.toString();
    }

    public C1988h(int i7, Class cls) {
        this(null, i7, null, null, cls);
    }

    public C1988h(Object obj, int i7, CharSequence charSequence, InterfaceC2005y interfaceC2005y, Class cls) {
        this.f7990b = i7;
        this.f7992d = interfaceC2005y;
        if (obj == null) {
            this.f7989a = new AccessibilityNodeInfo.AccessibilityAction(i7, charSequence);
        } else {
            this.f7989a = obj;
        }
        this.f7991c = cls;
    }
}
