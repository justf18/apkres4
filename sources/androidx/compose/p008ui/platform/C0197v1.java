package androidx.compose.p008ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p001a0.C0001a;
import p120p0.C1568a;
import p120p0.InterfaceC1578k;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.v1 */
/* loaded from: classes.dex */
public final class C0197v1 implements InterfaceC0149j1 {

    /* renamed from: a */
    public final RenderNode f935a = AbstractC0193u1.m637g();

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: A */
    public final boolean mo463A() {
        return this.f935a.getClipToOutline();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: B */
    public final void mo464B(int i7) {
        this.f935a.offsetTopAndBottom(i7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: C */
    public final void mo465C(boolean z6) {
        this.f935a.setClipToOutline(z6);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: D */
    public final void mo466D(C0001a c0001a, InterfaceC1578k interfaceC1578k, InterfaceC2210c interfaceC2210c) {
        RecordingCanvas recordingCanvasBeginRecording = this.f935a.beginRecording();
        C1568a c1568a = (C1568a) c0001a.f9d;
        Canvas canvas = c1568a.f6952a;
        c1568a.f6952a = recordingCanvasBeginRecording;
        if (interfaceC1578k != null) {
            c1568a.mo3719d();
            c1568a.mo3716a(interfaceC1578k);
        }
        interfaceC2210c.invoke(c1568a);
        if (interfaceC1578k != null) {
            c1568a.mo3718c();
        }
        ((C1568a) c0001a.f9d).f6952a = canvas;
        this.f935a.endRecording();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: E */
    public final void mo467E(float f7) {
        this.f935a.setCameraDistance(f7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: F */
    public final boolean mo468F() {
        return this.f935a.hasDisplayList();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: G */
    public final void mo469G() {
        this.f935a.setScaleY(1.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: H */
    public final void mo470H(Outline outline) {
        this.f935a.setOutline(outline);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: I */
    public final void mo471I(int i7) {
        this.f935a.setSpotShadowColor(i7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: J */
    public final boolean mo472J() {
        return this.f935a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: K */
    public final void mo473K(Matrix matrix) {
        this.f935a.getMatrix(matrix);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: L */
    public final float mo474L() {
        return this.f935a.getElevation();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: a */
    public final int mo475a() {
        return this.f935a.getHeight();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: b */
    public final int mo476b() {
        return this.f935a.getWidth();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: c */
    public final float mo477c() {
        return this.f935a.getAlpha();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: d */
    public final void mo478d() {
        this.f935a.setRotationX(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: e */
    public final void mo479e(int i7) {
        this.f935a.offsetLeftAndRight(i7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: f */
    public final int mo480f() {
        return this.f935a.getBottom();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: g */
    public final boolean mo481g() {
        return this.f935a.getClipToBounds();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: h */
    public final void mo482h() {
        if (Build.VERSION.SDK_INT >= 31) {
            C0201w1.f941a.m659a(this.f935a, null);
        }
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: i */
    public final void mo483i(Canvas canvas) {
        canvas.drawRenderNode(this.f935a);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: j */
    public final int mo484j() {
        return this.f935a.getTop();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: k */
    public final int mo485k() {
        return this.f935a.getLeft();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: l */
    public final void mo486l() {
        this.f935a.setTranslationY(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: m */
    public final void mo487m(float f7) {
        this.f935a.setPivotX(f7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: n */
    public final void mo488n() {
        this.f935a.setRotationY(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: o */
    public final void mo489o() {
        this.f935a.setAlpha(1.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: p */
    public final void mo490p(boolean z6) {
        this.f935a.setClipToBounds(z6);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: q */
    public final boolean mo491q(int i7, int i8, int i9, int i10) {
        return this.f935a.setPosition(i7, i8, i9, i10);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: r */
    public final void mo492r() {
        this.f935a.discardDisplayList();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: s */
    public final void mo493s() {
        this.f935a.setElevation(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: t */
    public final void mo494t() {
        RenderNode renderNode = this.f935a;
        renderNode.setUseCompositingLayer(false, null);
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: u */
    public final void mo495u(int i7) {
        this.f935a.setAmbientShadowColor(i7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: v */
    public final void mo496v() {
        this.f935a.setTranslationX(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: w */
    public final void mo497w(float f7) {
        this.f935a.setPivotY(f7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: x */
    public final void mo498x() {
        this.f935a.setRotationZ(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: y */
    public final void mo499y() {
        this.f935a.setScaleX(1.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: z */
    public final int mo500z() {
        return this.f935a.getRight();
    }
}
