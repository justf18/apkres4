package com.sekolah.cbt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.AbstractC0068h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p022c6.AbstractC0567d;
import p022c6.C0566c;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class TetrisGameEngine extends View {

    /* renamed from: I */
    public static final List f4148I;

    /* renamed from: J */
    public static final List f4149J;

    /* renamed from: A */
    public final Paint f4150A;

    /* renamed from: B */
    public final Paint f4151B;

    /* renamed from: C */
    public final Paint f4152C;

    /* renamed from: D */
    public float f4153D;

    /* renamed from: E */
    public float f4154E;

    /* renamed from: F */
    public long f4155F;

    /* renamed from: G */
    public final Handler f4156G;

    /* renamed from: H */
    public final TetrisGameEngine$gameRunnable$1 f4157H;

    /* renamed from: c */
    public InterfaceC2210c f4158c;

    /* renamed from: d */
    public InterfaceC2208a f4159d;

    /* renamed from: e */
    public final int f4160e;

    /* renamed from: f */
    public final int f4161f;

    /* renamed from: g */
    public final int[][] f4162g;

    /* renamed from: h */
    public int f4163h;

    /* renamed from: i */
    public int f4164i;

    /* renamed from: j */
    public int f4165j;

    /* renamed from: k */
    public int[][] f4166k;

    /* renamed from: l */
    public int f4167l;

    /* renamed from: m */
    public int f4168m;

    /* renamed from: n */
    public int[][] f4169n;

    /* renamed from: o */
    public int f4170o;

    /* renamed from: p */
    public int f4171p;

    /* renamed from: q */
    public int f4172q;

    /* renamed from: r */
    public int f4173r;

    /* renamed from: s */
    public boolean f4174s;

    /* renamed from: t */
    public long f4175t;

    /* renamed from: u */
    public int f4176u;

    /* renamed from: v */
    public final int f4177v;

    /* renamed from: w */
    public String f4178w;

    /* renamed from: x */
    public int f4179x;

    /* renamed from: y */
    public final Paint f4180y;

    /* renamed from: z */
    public final Paint f4181z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(null);
        f4148I = AbstractC1447m.m3544V(new int[][]{new int[]{1, 1, 1, 1}}, new int[][]{new int[]{1, 1}, new int[]{1, 1}}, new int[][]{new int[]{0, 1, 0}, new int[]{1, 1, 1}}, new int[][]{new int[]{1, 0, 0}, new int[]{1, 1, 1}}, new int[][]{new int[]{0, 0, 1}, new int[]{1, 1, 1}}, new int[][]{new int[]{0, 1, 1}, new int[]{1, 1, 0}}, new int[][]{new int[]{1, 1, 0}, new int[]{0, 1, 1}});
        f4149J = AbstractC1447m.m3544V(Integer.valueOf(Color.parseColor("#06B6D4")), Integer.valueOf(Color.parseColor("#EAB308")), Integer.valueOf(Color.parseColor("#A855F7")), Integer.valueOf(Color.parseColor("#F97316")), Integer.valueOf(Color.parseColor("#3B82F6")), Integer.valueOf(Color.parseColor("#22C55E")), Integer.valueOf(Color.parseColor("#EF4444")));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TetrisGameEngine(Context context) {
        this(context, null, 6, 0);
        AbstractC2326h.m5099e("context", context);
    }

    private final int getGhostY() {
        int i7 = this.f4164i;
        while (true) {
            int i8 = i7 + 1;
            if (!m2176b(this.f4166k, this.f4163h, i8)) {
                return i7;
            }
            i7 = i8;
        }
    }

    /* renamed from: a */
    public final void m2175a(Canvas canvas, float f7, float f8, float f9, float f10, int i7) {
        Paint paint = this.f4180y;
        paint.setColor(i7);
        float f11 = 2;
        float f12 = f9 + f7;
        canvas.drawRoundRect(f7 + f11, f8 + f11, f12 - f11, (f10 + f8) - f11, 8.0f, 8.0f, paint);
        paint.setColor(-1);
        paint.setAlpha(80);
        float f13 = 4;
        canvas.drawRoundRect(f7 + f13, f8 + f13, f12 - f13, f8 + 10.0f, 4.0f, 4.0f, paint);
        paint.setAlpha(255);
    }

    /* renamed from: b */
    public final boolean m2176b(int[][] iArr, int i7, int i8) {
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            int length2 = iArr[i9].length;
            for (int i10 = 0; i10 < length2; i10++) {
                if (iArr[i9][i10] != 0) {
                    int i11 = i7 + i10;
                    int i12 = i8 + i9;
                    if (i11 < 0 || i11 >= this.f4160e || i12 >= this.f4161f || (i12 >= 0 && this.f4162g[i12][i11] != 0)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: c */
    public final void m2177c() {
        if (this.f4174s) {
            if (m2176b(this.f4166k, this.f4163h, this.f4164i + 1)) {
                this.f4164i++;
            } else {
                m2180f();
            }
            invalidate();
        }
    }

    /* renamed from: d */
    public final void m2178d() {
        if (this.f4174s && m2176b(this.f4166k, this.f4163h - 1, this.f4164i)) {
            this.f4163h--;
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m2179e() {
        if (this.f4174s && m2176b(this.f4166k, this.f4163h + 1, this.f4164i)) {
            this.f4163h++;
            invalidate();
        }
    }

    /* renamed from: f */
    public final void m2180f() {
        int[][] iArr;
        int i7;
        ArrayList arrayListM3541o0;
        int i8;
        int length = this.f4166k.length;
        int i9 = 0;
        while (true) {
            iArr = this.f4162g;
            if (i9 >= length) {
                break;
            }
            int length2 = this.f4166k[i9].length;
            for (int i10 = 0; i10 < length2; i10++) {
                if (this.f4166k[i9][i10] != 0 && (i8 = this.f4164i + i9) >= 0) {
                    iArr[i8][this.f4163h + i10] = this.f4167l;
                }
            }
            i9++;
        }
        int i11 = this.f4161f - 1;
        int i12 = i11;
        int i13 = 0;
        while (true) {
            i7 = this.f4160e;
            if (i12 < 0) {
                break;
            }
            int[] iArr2 = iArr[i12];
            int length3 = iArr2.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length3) {
                    for (int i15 = i12; i15 > 0; i15--) {
                        int[] iArr3 = iArr[i15 - 1];
                        int[] iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
                        AbstractC2326h.m5098d("copyOf(...)", iArrCopyOf);
                        iArr[i15] = iArrCopyOf;
                    }
                    int[] iArr4 = new int[i7];
                    for (int i16 = 0; i16 < i7; i16++) {
                        iArr4[i16] = 0;
                    }
                    iArr[0] = iArr4;
                    i13++;
                } else {
                    if (iArr2[i14] == 0) {
                        i12--;
                        break;
                    }
                    i14++;
                }
            }
        }
        if (i13 > 0) {
            int i17 = i13 != 1 ? i13 != 2 ? i13 != 3 ? i13 != 4 ? 1000 : 800 : 500 : 300 : 100;
            int i18 = this.f4171p;
            int i19 = i17 * this.f4173r;
            this.f4171p = i18 + i19;
            this.f4172q += i13;
            this.f4178w = AbstractC0068h.m148h(i19, i13 == 4 ? "TETRIS! +" : "+");
            this.f4179x = 255;
            int i20 = this.f4172q / 5;
            this.f4173r = i20 + 1;
            long j7 = 500 - (i20 * 40);
            if (j7 < 100) {
                j7 = 100;
            }
            this.f4175t = j7;
            InterfaceC2210c interfaceC2210c = this.f4158c;
            if (interfaceC2210c != null) {
                interfaceC2210c.invoke(Integer.valueOf(this.f4171p));
            }
        }
        int i21 = this.f4176u + 1;
        this.f4176u = i21;
        if (this.f4174s && i21 % this.f4177v == 0) {
            int[] iArr5 = iArr[0];
            int length4 = iArr5.length;
            int i22 = 0;
            while (true) {
                if (i22 >= length4) {
                    int i23 = 0;
                    while (i23 < i11) {
                        int i24 = i23 + 1;
                        int[] iArr6 = iArr[i24];
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr6, iArr6.length);
                        AbstractC2326h.m5098d("copyOf(...)", iArrCopyOf2);
                        iArr[i23] = iArrCopyOf2;
                        i23 = i24;
                    }
                    int[] iArr7 = new int[i7];
                    for (int i25 = 0; i25 < i7; i25++) {
                        iArr7[i25] = 0;
                    }
                    int iMo1794c = AbstractC0567d.f3050d.mo1794c(2, 4);
                    Iterable iterableM40v0 = AbstractC0000a.m40v0(0, i7);
                    AbstractC2326h.m5099e("<this>", iterableM40v0);
                    if (iterableM40v0 instanceof Collection) {
                        arrayListM3541o0 = AbstractC1446l.m3541o0((Collection) iterableM40v0);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        AbstractC1446l.m3539m0(iterableM40v0, arrayList);
                        arrayListM3541o0 = arrayList;
                    }
                    Collections.shuffle(arrayListM3541o0);
                    Set setM3542p0 = AbstractC1446l.m3542p0(AbstractC1446l.m3538l0(iMo1794c, arrayListM3541o0));
                    for (int i26 = 0; i26 < i7; i26++) {
                        if (!setM3542p0.contains(Integer.valueOf(i26))) {
                            C0566c c0566c = AbstractC0567d.f3049c;
                            List list = f4149J;
                            iArr7[i26] = ((Number) list.get(c0566c.m1796e(list.size()))).intValue();
                        }
                    }
                    iArr[i11] = iArr7;
                } else if (iArr5[i22] != 0) {
                    this.f4174s = false;
                    this.f4156G.removeCallbacks(this.f4157H);
                    InterfaceC2208a interfaceC2208a = this.f4159d;
                    if (interfaceC2208a != null) {
                        interfaceC2208a.invoke();
                    }
                } else {
                    i22++;
                }
            }
        }
        if (this.f4174s) {
            m2183i();
        }
    }

    /* renamed from: g */
    public final void m2181g() {
        int[][] iArr;
        int i7;
        int i8;
        ArrayList arrayListM3541o0;
        int i9 = 0;
        while (true) {
            iArr = this.f4162g;
            i7 = this.f4160e;
            i8 = this.f4161f;
            if (i9 >= i8) {
                break;
            }
            for (int i10 = 0; i10 < i7; i10++) {
                iArr[i9][i10] = 0;
            }
            i9++;
        }
        this.f4171p = 0;
        this.f4172q = 0;
        this.f4173r = 1;
        this.f4175t = 500L;
        this.f4179x = 0;
        this.f4176u = 0;
        int iM33r = i8 - AbstractC0000a.m33r(5, 2, i8 - 6);
        int i11 = iM33r;
        while (i11 < i8) {
            int iMo1794c = AbstractC0567d.f3050d.mo1794c(2, 5);
            Iterable iterableM40v0 = AbstractC0000a.m40v0(0, i7);
            AbstractC2326h.m5099e("<this>", iterableM40v0);
            if (iterableM40v0 instanceof Collection) {
                arrayListM3541o0 = AbstractC1446l.m3541o0((Collection) iterableM40v0);
            } else {
                ArrayList arrayList = new ArrayList();
                AbstractC1446l.m3539m0(iterableM40v0, arrayList);
                arrayListM3541o0 = arrayList;
            }
            Collections.shuffle(arrayListM3541o0);
            Set setM3542p0 = AbstractC1446l.m3542p0(AbstractC1446l.m3538l0(iMo1794c, arrayListM3541o0));
            for (int i12 = 0; i12 < i7; i12++) {
                if (!setM3542p0.contains(Integer.valueOf(i12))) {
                    float f7 = i11 == iM33r ? 0.55f : 0.85f;
                    C0566c c0566c = AbstractC0567d.f3049c;
                    if (c0566c.m1795d() < f7) {
                        int[] iArr2 = iArr[i11];
                        List list = f4149J;
                        iArr2[i12] = ((Number) list.get(c0566c.m1796e(list.size()))).intValue();
                    }
                }
            }
            int[] iArr3 = iArr[i11];
            int length = iArr3.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    iArr[i11][AbstractC0567d.f3049c.m1796e(i7)] = 0;
                    break;
                } else if (iArr3[i13] != 0) {
                    i13++;
                }
            }
            i11++;
        }
        this.f4168m = AbstractC0567d.f3049c.m1796e(f4148I.size());
        m2183i();
        InterfaceC2210c interfaceC2210c = this.f4158c;
        if (interfaceC2210c != null) {
            interfaceC2210c.invoke(Integer.valueOf(this.f4171p));
        }
        invalidate();
    }

    public final InterfaceC2208a getOnGameOver() {
        return this.f4159d;
    }

    public final InterfaceC2210c getOnScoreUpdated() {
        return this.f4158c;
    }

    /* renamed from: h */
    public final void m2182h() {
        if (this.f4174s) {
            int length = this.f4166k[0].length;
            int[][] iArr = new int[length][];
            for (int i7 = 0; i7 < length; i7++) {
                iArr[i7] = new int[this.f4166k.length];
            }
            int length2 = this.f4166k.length;
            for (int i8 = 0; i8 < length2; i8++) {
                int length3 = this.f4166k[0].length;
                for (int i9 = 0; i9 < length3; i9++) {
                    iArr[i9][(r7.length - 1) - i8] = this.f4166k[i8][i9];
                }
            }
            if (m2176b(iArr, this.f4163h, this.f4164i)) {
                this.f4166k = iArr;
                invalidate();
            } else if (m2176b(iArr, this.f4163h - 1, this.f4164i)) {
                this.f4163h--;
                this.f4166k = iArr;
                invalidate();
            } else if (m2176b(iArr, this.f4163h + 1, this.f4164i)) {
                this.f4163h++;
                this.f4166k = iArr;
                invalidate();
            }
        }
    }

    /* renamed from: i */
    public final void m2183i() {
        int i7 = this.f4168m;
        this.f4165j = i7;
        List list = f4148I;
        this.f4166k = (int[][]) list.get(i7);
        int i8 = this.f4165j;
        List list2 = f4149J;
        this.f4167l = ((Number) list2.get(i8)).intValue();
        int iM1796e = AbstractC0567d.f3049c.m1796e(list.size());
        this.f4168m = iM1796e;
        this.f4169n = (int[][]) list.get(iM1796e);
        this.f4170o = ((Number) list2.get(this.f4168m)).intValue();
        int[][] iArr = this.f4166k;
        int length = (this.f4160e - iArr[0].length) / 2;
        this.f4163h = length;
        this.f4164i = 0;
        if (m2176b(iArr, length, 0)) {
            return;
        }
        this.f4174s = false;
        this.f4156G.removeCallbacks(this.f4157H);
        InterfaceC2208a interfaceC2208a = this.f4159d;
        if (interfaceC2208a != null) {
            interfaceC2208a.invoke();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.f4174s = false;
        this.f4156G.removeCallbacks(this.f4157H);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        TetrisGameEngine tetrisGameEngine;
        float f7;
        float f8;
        int i7;
        int i8;
        float f9;
        int i9;
        int i10;
        int i11;
        int i12;
        TetrisGameEngine tetrisGameEngine2 = this;
        Canvas canvas2 = canvas;
        AbstractC2326h.m5099e("canvas", canvas2);
        super.onDraw(canvas);
        canvas2.drawColor(Color.parseColor("#0F172A"));
        float width = tetrisGameEngine2.getWidth() - 80.0f;
        float height = tetrisGameEngine2.getHeight() - 50.0f;
        int i13 = tetrisGameEngine2.f4160e;
        float f10 = width / i13;
        int i14 = tetrisGameEngine2.f4161f;
        float f11 = height / i14;
        Paint paint = tetrisGameEngine2.f4152C;
        paint.setTextSize(20.0f);
        canvas2.drawText(AbstractC0068h.m148h(tetrisGameEngine2.f4171p, "SKOR "), 16.0f, 26.0f, paint);
        paint.setTextSize(16.0f);
        canvas2.drawText(AbstractC0068h.m148h(tetrisGameEngine2.f4173r, "LEVEL "), 16.0f, 46.0f, paint);
        float f12 = 14.0f;
        paint.setTextSize(14.0f);
        float f13 = 8.0f + width;
        canvas2.drawText("NEXT", f13, 66.0f, paint);
        float length = (((4 - r3[0].length) * 14.0f) / 2.0f) + f13;
        int length2 = tetrisGameEngine2.f4169n.length;
        int i15 = 0;
        while (i15 < length2) {
            int length3 = tetrisGameEngine2.f4169n[i15].length;
            int i16 = 0;
            while (i16 < length3) {
                if (tetrisGameEngine2.f4169n[i15][i16] != 0) {
                    float f14 = (i16 * f12) + length;
                    float f15 = (i15 * f12) + 70.0f;
                    float f16 = f12;
                    int i17 = tetrisGameEngine2.f4170o;
                    i9 = length2;
                    Paint paint2 = tetrisGameEngine2.f4180y;
                    paint2.setColor(i17);
                    float f17 = 1;
                    float f18 = (f14 + f16) - f17;
                    float f19 = (f15 + f16) - f17;
                    i10 = i15;
                    i11 = length3;
                    f9 = f16;
                    i12 = i16;
                    canvas2.drawRoundRect(f14, f15, f18, f19, 3.0f, 3.0f, paint2);
                } else {
                    f9 = f12;
                    i9 = length2;
                    i10 = i15;
                    i11 = length3;
                    i12 = i16;
                }
                i16 = i12 + 1;
                length3 = i11;
                length2 = i9;
                f12 = f9;
                i15 = i10;
            }
            i15++;
        }
        canvas2.save();
        canvas2.translate(0.0f, 50.0f);
        int i18 = 0;
        while (i18 < i14) {
            int i19 = 0;
            while (i19 < i13) {
                int i20 = i19 + 1;
                canvas2.drawRect(i19 * f10, i18 * f11, i20 * f10, (i18 + 1) * f11, tetrisGameEngine2.f4181z);
                canvas2 = canvas;
                i19 = i20;
            }
            i18++;
            canvas2 = canvas;
        }
        for (int i21 = 0; i21 < i14; i21++) {
            int i22 = 0;
            while (i22 < i13) {
                int i23 = tetrisGameEngine2.f4162g[i21][i22];
                if (i23 != 0) {
                    tetrisGameEngine2.m2175a(canvas, i22 * f10, i21 * f11, f10, f11, i23);
                }
                i22++;
                tetrisGameEngine2 = tetrisGameEngine2;
            }
        }
        TetrisGameEngine tetrisGameEngine3 = tetrisGameEngine2;
        int ghostY = tetrisGameEngine3.getGhostY();
        int i24 = tetrisGameEngine3.f4167l;
        Paint paint3 = tetrisGameEngine3.f4150A;
        paint3.setColor(i24);
        paint3.setAlpha(100);
        int length4 = tetrisGameEngine3.f4166k.length;
        for (int i25 = 0; i25 < length4; i25++) {
            int length5 = tetrisGameEngine3.f4166k[i25].length;
            int i26 = 0;
            while (i26 < length5) {
                if (tetrisGameEngine3.f4166k[i25][i26] != 0) {
                    float f20 = (tetrisGameEngine3.f4163h + i26) * f10;
                    float f21 = (ghostY + i25) * f11;
                    float f22 = 2;
                    i8 = i26;
                    i7 = length5;
                    canvas.drawRoundRect(f20 + f22, f21 + f22, (f20 + f10) - f22, (f21 + f11) - f22, 8.0f, 8.0f, paint3);
                } else {
                    i7 = length5;
                    i8 = i26;
                }
                i26 = i8 + 1;
                length5 = i7;
            }
        }
        int length6 = tetrisGameEngine3.f4166k.length;
        for (int i27 = 0; i27 < length6; i27++) {
            int length7 = tetrisGameEngine3.f4166k[i27].length;
            int i28 = 0;
            while (i28 < length7) {
                if (tetrisGameEngine3.f4166k[i27][i28] != 0) {
                    tetrisGameEngine = tetrisGameEngine3;
                    f7 = f10;
                    f8 = f11;
                    tetrisGameEngine.m2175a(canvas, (tetrisGameEngine3.f4163h + i28) * f10, (tetrisGameEngine3.f4164i + i27) * f11, f7, f8, tetrisGameEngine3.f4167l);
                } else {
                    tetrisGameEngine = tetrisGameEngine3;
                    f7 = f10;
                    f8 = f11;
                }
                i28++;
                tetrisGameEngine3 = tetrisGameEngine;
                f10 = f7;
                f11 = f8;
            }
        }
        TetrisGameEngine tetrisGameEngine4 = tetrisGameEngine3;
        int i29 = tetrisGameEngine4.f4179x;
        if (i29 > 0) {
            Paint paint4 = tetrisGameEngine4.f4151B;
            paint4.setAlpha(i29);
            canvas.drawText(tetrisGameEngine4.f4178w, width / 2.0f, height / 2.0f, paint4);
            tetrisGameEngine4.f4179x -= 8;
            tetrisGameEngine4.invalidate();
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC2326h.m5099e("event", motionEvent);
        if (!this.f4174s) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                float x5 = motionEvent.getX() - this.f4153D;
                float y6 = motionEvent.getY() - this.f4154E;
                if (Math.abs(x5) < 30.0f && Math.abs(y6) < 30.0f) {
                    m2182h();
                    return true;
                }
                if (Math.abs(x5) > Math.abs(y6)) {
                    if (x5 > 40.0f) {
                        m2179e();
                        return true;
                    }
                    if (x5 < -40.0f) {
                        m2178d();
                        return true;
                    }
                } else if (y6 > 50.0f) {
                    m2177c();
                }
            }
            return true;
        }
        this.f4153D = motionEvent.getX();
        this.f4154E = motionEvent.getY();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f4155F >= 250) {
            this.f4155F = jCurrentTimeMillis;
            return true;
        }
        if (this.f4174s) {
            while (m2176b(this.f4166k, this.f4163h, this.f4164i + 1)) {
                this.f4164i++;
                this.f4171p += 2;
            }
            InterfaceC2210c interfaceC2210c = this.f4158c;
            if (interfaceC2210c != null) {
                interfaceC2210c.invoke(Integer.valueOf(this.f4171p));
            }
            m2180f();
            invalidate();
        }
        this.f4155F = 0L;
        return true;
    }

    public final void setOnGameOver(InterfaceC2208a interfaceC2208a) {
        this.f4159d = interfaceC2208a;
    }

    public final void setOnScoreUpdated(InterfaceC2210c interfaceC2210c) {
        this.f4158c = interfaceC2210c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TetrisGameEngine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        AbstractC2326h.m5099e("context", context);
    }

    public /* synthetic */ TetrisGameEngine(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.sekolah.cbt.TetrisGameEngine$gameRunnable$1] */
    public TetrisGameEngine(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        AbstractC2326h.m5099e("context", context);
        this.f4160e = 10;
        this.f4161f = 20;
        int[][] iArr = new int[20][];
        for (int i8 = 0; i8 < 20; i8++) {
            int i9 = this.f4160e;
            int[] iArr2 = new int[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                iArr2[i10] = 0;
            }
            iArr[i8] = iArr2;
        }
        this.f4162g = iArr;
        this.f4163h = 3;
        List list = f4148I;
        this.f4166k = (int[][]) list.get(0);
        List list2 = f4149J;
        this.f4167l = ((Number) list2.get(0)).intValue();
        int iM1796e = AbstractC0567d.f3049c.m1796e(list.size());
        this.f4168m = iM1796e;
        this.f4169n = (int[][]) list.get(iM1796e);
        this.f4170o = ((Number) list2.get(this.f4168m)).intValue();
        this.f4173r = 1;
        this.f4175t = 500L;
        this.f4177v = 8;
        this.f4178w = HttpUrl.FRAGMENT_ENCODE_SET;
        this.f4180y = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f);
        paint.setColor(Color.parseColor("#334155"));
        this.f4181z = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(3.0f);
        this.f4150A = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#FACC15"));
        paint3.setTextSize(50.0f);
        paint3.setTextAlign(Paint.Align.CENTER);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        paint3.setTypeface(typeface);
        this.f4151B = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setTextSize(20.0f);
        paint4.setTextAlign(Paint.Align.LEFT);
        paint4.setTypeface(typeface);
        this.f4152C = paint4;
        this.f4156G = new Handler(Looper.getMainLooper());
        this.f4157H = new Runnable() { // from class: com.sekolah.cbt.TetrisGameEngine$gameRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                TetrisGameEngine tetrisGameEngine = this.this$0;
                if (tetrisGameEngine.f4174s) {
                    tetrisGameEngine.m2177c();
                    this.this$0.invalidate();
                    TetrisGameEngine tetrisGameEngine2 = this.this$0;
                    tetrisGameEngine2.f4156G.postDelayed(this, tetrisGameEngine2.f4175t);
                }
            }
        };
    }
}
