package androidx.compose.p008ui.window;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.p008ui.platform.AbstractComposeView;
import androidx.compose.p008ui.platform.C0104a;
import p000a.AbstractC0000a;
import p121p1.AbstractC1592i;
import p121p1.EnumC1594k;
import p150t1.AbstractC1857b;
import p150t1.EnumC1859d;
import p150t1.InterfaceC1858c;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2259p;
import p187z.C2225d1;
import p187z.C2250m;
import p187z.InterfaceC2247l;
import p188z0.InterfaceC2293b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public final class PopupLayout extends AbstractComposeView {

    /* renamed from: k */
    public String f1007k;

    /* renamed from: l */
    public EnumC1594k f1008l;

    private final InterfaceC2212e getContent() {
        throw null;
    }

    private final int getDisplayHeight() {
        return AbstractC0000a.m23k0(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return AbstractC0000a.m23k0(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final InterfaceC2293b getParentLayoutCoordinates() {
        throw null;
    }

    private final void setClippingEnabled(boolean z6) {
        if (!z6) {
            throw null;
        }
        throw null;
    }

    private final void setIsFocusable(boolean z6) {
        if (!z6) {
            throw null;
        }
        throw null;
    }

    private final void setParentLayoutCoordinates(InterfaceC2293b interfaceC2293b) {
        throw null;
    }

    private final void setSecurePolicy(EnumC1859d enumC1859d) {
        int i7 = AbstractC1857b.f7788a;
        throw null;
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView
    /* renamed from: a */
    public final void mo278a(InterfaceC2247l interfaceC2247l, int i7) {
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4920C(-857613600);
        getContent().invoke(c2250m, 0);
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            c2225d1M4942k.f9106d = new C0104a(this, i7, 6);
        }
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView
    /* renamed from: d */
    public final void mo281d(int i7, int i8, int i9, int i10, boolean z6) {
        super.mo281d(i7, i8, i9, i10, z6);
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        throw null;
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView
    /* renamed from: e */
    public final void mo282e(int i7, int i8) {
        throw null;
    }

    public final boolean getCanCalculatePosition() {
        throw null;
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return null;
    }

    public final EnumC1594k getParentLayoutDirection() {
        return this.f1008l;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final AbstractC1592i m5112getPopupContentSizebOM6tXw() {
        throw null;
    }

    public final InterfaceC1858c getPositionProvider() {
        return null;
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final String getTestTag() {
        return this.f1007k;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // androidx.compose.p008ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        throw null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        throw null;
    }

    public final void setContent(AbstractC2259p abstractC2259p, InterfaceC2212e interfaceC2212e) {
        setParentCompositionContext(abstractC2259p);
        setContent(interfaceC2212e);
    }

    public final void setParentLayoutDirection(EnumC1594k enumC1594k) {
        this.f1008l = enumC1594k;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m5113setPopupContentSizefhxjrPA(AbstractC1592i abstractC1592i) {
        throw null;
    }

    public final void setTestTag(String str) {
        this.f1007k = str;
    }

    private final void setContent(InterfaceC2212e interfaceC2212e) {
        throw null;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
    }

    public final void setPositionProvider(InterfaceC1858c interfaceC1858c) {
    }
}
