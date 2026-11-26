package androidx.compose.p008ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import p001a0.C0001a;
import p120p0.C1568a;
import p120p0.InterfaceC1578k;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.t1 */
/* loaded from: classes.dex */
public final class C0189t1 implements InterfaceC0149j1 {

    /* renamed from: g */
    public static boolean f914g = true;

    /* renamed from: a */
    public final RenderNode f915a;

    /* renamed from: b */
    public int f916b;

    /* renamed from: c */
    public int f917c;

    /* renamed from: d */
    public int f918d;

    /* renamed from: e */
    public int f919e;

    /* renamed from: f */
    public boolean f920f;

    public C0189t1(AndroidComposeView androidComposeView) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.f915a = renderNodeCreate;
        if (f914g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                C0213z1 c0213z1 = C0213z1.f983a;
                c0213z1.m669c(renderNodeCreate, c0213z1.m667a(renderNodeCreate));
                c0213z1.m670d(renderNodeCreate, c0213z1.m668b(renderNodeCreate));
            }
            C0209y1.f970a.m666a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f914g = false;
        }
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: A */
    public final boolean mo463A() {
        return this.f915a.getClipToOutline();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: B */
    public final void mo464B(int i7) {
        this.f917c += i7;
        this.f919e += i7;
        this.f915a.offsetTopAndBottom(i7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: C */
    public final void mo465C(boolean z6) {
        this.f915a.setClipToOutline(z6);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: D */
    public final void mo466D(C0001a c0001a, InterfaceC1578k interfaceC1578k, InterfaceC2210c interfaceC2210c) {
        Canvas canvasStart = this.f915a.start(mo476b(), mo475a());
        C1568a c1568a = (C1568a) c0001a.f9d;
        Canvas canvas = c1568a.f6952a;
        c1568a.f6952a = canvasStart;
        if (interfaceC1578k != null) {
            c1568a.mo3719d();
            c1568a.mo3716a(interfaceC1578k);
        }
        interfaceC2210c.invoke(c1568a);
        if (interfaceC1578k != null) {
            c1568a.mo3718c();
        }
        ((C1568a) c0001a.f9d).f6952a = canvas;
        this.f915a.end(canvasStart);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: E */
    public final void mo467E(float f7) {
        this.f915a.setCameraDistance(-f7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: F */
    public final boolean mo468F() {
        return this.f915a.isValid();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: G */
    public final void mo469G() {
        this.f915a.setScaleY(1.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: H */
    public final void mo470H(Outline outline) {
        this.f915a.setOutline(outline);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: I */
    public final void mo471I(int i7) {
        if (Build.VERSION.SDK_INT >= 28) {
            C0213z1.f983a.m670d(this.f915a, i7);
        }
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: J */
    public final boolean mo472J() {
        return this.f915a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: K */
    public final void mo473K(Matrix matrix) {
        this.f915a.getMatrix(matrix);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: L */
    public final float mo474L() {
        return this.f915a.getElevation();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: a */
    public final int mo475a() {
        return this.f919e - this.f917c;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: b */
    public final int mo476b() {
        return this.f918d - this.f916b;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: c */
    public final float mo477c() {
        return this.f915a.getAlpha();
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: d */
    public final void mo478d() {
        this.f915a.setRotationX(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: e */
    public final void mo479e(int i7) {
        this.f916b += i7;
        this.f918d += i7;
        this.f915a.offsetLeftAndRight(i7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: f */
    public final int mo480f() {
        return this.f919e;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: g */
    public final boolean mo481g() {
        return this.f920f;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: i */
    public final void mo483i(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f915a);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: j */
    public final int mo484j() {
        return this.f917c;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: k */
    public final int mo485k() {
        return this.f916b;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: l */
    public final void mo486l() {
        this.f915a.setTranslationY(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: m */
    public final void mo487m(float f7) {
        this.f915a.setPivotX(f7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: n */
    public final void mo488n() {
        this.f915a.setRotationY(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: o */
    public final void mo489o() {
        this.f915a.setAlpha(1.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: p */
    public final void mo490p(boolean z6) {
        this.f920f = z6;
        this.f915a.setClipToBounds(z6);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: q */
    public final boolean mo491q(int i7, int i8, int i9, int i10) {
        this.f916b = i7;
        this.f917c = i8;
        this.f918d = i9;
        this.f919e = i10;
        return this.f915a.setLeftTopRightBottom(i7, i8, i9, i10);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: r */
    public final void mo492r() {
        C0209y1.f970a.m666a(this.f915a);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: s */
    public final void mo493s() {
        this.f915a.setElevation(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: t */
    public final void mo494t() {
        this.f915a.setLayerType(0);
        this.f915a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: u */
    public final void mo495u(int i7) {
        if (Build.VERSION.SDK_INT >= 28) {
            C0213z1.f983a.m669c(this.f915a, i7);
        }
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: v */
    public final void mo496v() {
        this.f915a.setTranslationX(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: w */
    public final void mo497w(float f7) {
        this.f915a.setPivotY(f7);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: x */
    public final void mo498x() {
        this.f915a.setRotation(0.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: y */
    public final void mo499y() {
        this.f915a.setScaleX(1.0f);
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: z */
    public final int mo500z() {
        return this.f918d;
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0149j1
    /* renamed from: h */
    public final void mo482h() {
    }
}
