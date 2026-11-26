package androidx.compose.p008ui.platform;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;
import p120p0.AbstractC1579l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.d1 */
/* loaded from: classes.dex */
public final class C0121d1 implements InterfaceC0116c1 {

    /* renamed from: a */
    public final int[] f752a;

    /* renamed from: b */
    public final float[] f753b;

    public C0121d1(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f752a = new int[size];
        this.f753b = new float[size];
        for (int i7 = 0; i7 < size; i7++) {
            this.f752a[i7] = ((Integer) arrayList.get(i7)).intValue();
            this.f753b[i7] = ((Float) arrayList2.get(i7)).floatValue();
        }
    }

    @Override // androidx.compose.p008ui.platform.InterfaceC0116c1
    /* renamed from: a */
    public void mo379a(View view, float[] fArr) {
        AbstractC1579l.m3744h(fArr);
        m383b(view, fArr);
    }

    /* renamed from: b */
    public void m383b(View view, float[] fArr) {
        View view2;
        Object parent = view.getParent();
        boolean z6 = parent instanceof View;
        float[] fArr2 = this.f753b;
        if (z6) {
            m383b((View) parent, fArr);
            float f7 = -view.getScrollX();
            float f8 = -view.getScrollY();
            AbstractC1579l.m3744h(fArr2);
            float f9 = (fArr2[8] * 0.0f) + (fArr2[4] * f8) + (fArr2[0] * f7) + fArr2[12];
            float f10 = (fArr2[9] * 0.0f) + (fArr2[5] * f8) + (fArr2[1] * f7) + fArr2[13];
            float f11 = (fArr2[10] * 0.0f) + (fArr2[6] * f8) + (fArr2[2] * f7) + fArr2[14];
            float f12 = (fArr2[11] * 0.0f) + (fArr2[7] * f8) + (fArr2[3] * f7) + fArr2[15];
            fArr2[12] = f9;
            fArr2[13] = f10;
            fArr2[14] = f11;
            fArr2[15] = f12;
            AbstractC0148j0.m459h(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            AbstractC1579l.m3744h(fArr2);
            float f13 = (fArr2[8] * 0.0f) + (fArr2[4] * top) + (fArr2[0] * left) + fArr2[12];
            float f14 = (fArr2[9] * 0.0f) + (fArr2[5] * top) + (fArr2[1] * left) + fArr2[13];
            float f15 = (fArr2[10] * 0.0f) + (fArr2[6] * top) + (fArr2[2] * left) + fArr2[14];
            float f16 = (fArr2[11] * 0.0f) + (fArr2[7] * top) + (fArr2[3] * left) + fArr2[15];
            fArr2[12] = f13;
            fArr2[13] = f14;
            fArr2[14] = f15;
            fArr2[15] = f16;
            AbstractC0148j0.m459h(fArr, fArr2);
            view2 = view;
        } else {
            int[] iArr = this.f752a;
            view2 = view;
            view2.getLocationInWindow(iArr);
            float f17 = -view2.getScrollX();
            float f18 = -view2.getScrollY();
            AbstractC1579l.m3744h(fArr2);
            float f19 = (fArr2[8] * 0.0f) + (fArr2[4] * f18) + (fArr2[0] * f17) + fArr2[12];
            float f20 = (fArr2[9] * 0.0f) + (fArr2[5] * f18) + (fArr2[1] * f17) + fArr2[13];
            float f21 = (fArr2[10] * 0.0f) + (fArr2[6] * f18) + (fArr2[2] * f17) + fArr2[14];
            float f22 = (fArr2[11] * 0.0f) + (fArr2[7] * f18) + (fArr2[3] * f17) + fArr2[15];
            fArr2[12] = f19;
            fArr2[13] = f20;
            fArr2[14] = f21;
            fArr2[15] = f22;
            AbstractC0148j0.m459h(fArr, fArr2);
            float f23 = iArr[0];
            float f24 = iArr[1];
            AbstractC1579l.m3744h(fArr2);
            float f25 = (fArr2[8] * 0.0f) + (fArr2[4] * f24) + (fArr2[0] * f23) + fArr2[12];
            float f26 = (fArr2[9] * 0.0f) + (fArr2[5] * f24) + (fArr2[1] * f23) + fArr2[13];
            float f27 = (fArr2[10] * 0.0f) + (fArr2[6] * f24) + (fArr2[2] * f23) + fArr2[14];
            float f28 = (fArr2[11] * 0.0f) + (fArr2[7] * f24) + (fArr2[3] * f23) + fArr2[15];
            fArr2[12] = f25;
            fArr2[13] = f26;
            fArr2[14] = f27;
            fArr2[15] = f28;
            AbstractC0148j0.m459h(fArr, fArr2);
        }
        Matrix matrix = view2.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        AbstractC1579l.m3745i(fArr2, matrix);
        AbstractC0148j0.m459h(fArr, fArr2);
    }

    public C0121d1(int i7, int i8) {
        this.f752a = new int[]{i7, i8};
        this.f753b = new float[]{0.0f, 1.0f};
    }

    public C0121d1(int i7, int i8, int i9) {
        this.f752a = new int[]{i7, i8, i9};
        this.f753b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C0121d1(float[] fArr) {
        this.f753b = fArr;
        this.f752a = new int[2];
    }
}
