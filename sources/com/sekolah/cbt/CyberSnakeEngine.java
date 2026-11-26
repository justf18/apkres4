package com.sekolah.cbt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.activity.AbstractC0068h;
import androidx.fragment.app.C0277p;
import java.util.ArrayList;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p022c6.AbstractC0564a;
import p022c6.AbstractC0567d;
import p022c6.C0566c;
import p093l5.C1381d;
import p121p1.AbstractC1593j;
import p146s5.InterfaceC1847a;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class CyberSnakeEngine extends View {

    /* renamed from: A */
    public float f3988A;

    /* renamed from: B */
    public final ArrayList f3989B;

    /* renamed from: C */
    public int f3990C;

    /* renamed from: D */
    public final long f3991D;

    /* renamed from: E */
    public long f3992E;

    /* renamed from: F */
    public boolean f3993F;

    /* renamed from: G */
    public int f3994G;

    /* renamed from: H */
    public float f3995H;

    /* renamed from: I */
    public float f3996I;

    /* renamed from: J */
    public final Paint f3997J;

    /* renamed from: K */
    public final Paint f3998K;

    /* renamed from: L */
    public final int f3999L;

    /* renamed from: M */
    public final int f4000M;

    /* renamed from: N */
    public final int f4001N;

    /* renamed from: O */
    public final int f4002O;

    /* renamed from: P */
    public final int f4003P;

    /* renamed from: Q */
    public final int f4004Q;

    /* renamed from: R */
    public final int f4005R;

    /* renamed from: S */
    public final int f4006S;

    /* renamed from: T */
    public final int f4007T;

    /* renamed from: U */
    public final int f4008U;

    /* renamed from: V */
    public final int f4009V;

    /* renamed from: W */
    public final int f4010W;

    /* renamed from: a0 */
    public final int f4011a0;

    /* renamed from: b0 */
    public final int f4012b0;

    /* renamed from: c */
    public InterfaceC2210c f4013c;

    /* renamed from: c0 */
    public final int f4014c0;

    /* renamed from: d */
    public InterfaceC2208a f4015d;

    /* renamed from: d0 */
    public final int f4016d0;

    /* renamed from: e */
    public final int f4017e;

    /* renamed from: e0 */
    public final int f4018e0;

    /* renamed from: f */
    public final int f4019f;

    /* renamed from: f0 */
    public final int f4020f0;

    /* renamed from: g */
    public final ArrayList f4021g;

    /* renamed from: g0 */
    public final int f4022g0;

    /* renamed from: h */
    public final ArrayList f4023h;

    /* renamed from: h0 */
    public final Handler f4024h0;

    /* renamed from: i */
    public C1381d f4025i;

    /* renamed from: i0 */
    public final CyberSnakeEngine$gameRunnable$1 f4026i0;

    /* renamed from: j */
    public int f4027j;

    /* renamed from: k */
    public int f4028k;

    /* renamed from: l */
    public int f4029l;

    /* renamed from: m */
    public int f4030m;

    /* renamed from: n */
    public int f4031n;

    /* renamed from: o */
    public C1381d f4032o;

    /* renamed from: p */
    public C1381d f4033p;

    /* renamed from: q */
    public C1381d f4034q;

    /* renamed from: r */
    public FoodType f4035r;

    /* renamed from: s */
    public int f4036s;

    /* renamed from: t */
    public int f4037t;

    /* renamed from: u */
    public int f4038u;

    /* renamed from: v */
    public int f4039v;

    /* renamed from: w */
    public String f4040w;

    /* renamed from: x */
    public int f4041x;

    /* renamed from: y */
    public int f4042y;

    /* renamed from: z */
    public int f4043z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Floater {
        private int alpha;
        private final int color;
        private float scale;
        private final String text;

        /* renamed from: x */
        private float f4044x;

        /* renamed from: y */
        private float f4045y;

        public Floater(float f7, float f8, int i7, float f9, String str, int i8) {
            AbstractC2326h.m5099e("text", str);
            this.f4044x = f7;
            this.f4045y = f8;
            this.alpha = i7;
            this.scale = f9;
            this.text = str;
            this.color = i8;
        }

        public static /* synthetic */ Floater copy$default(Floater floater, float f7, float f8, int i7, float f9, String str, int i8, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                f7 = floater.f4044x;
            }
            if ((i9 & 2) != 0) {
                f8 = floater.f4045y;
            }
            if ((i9 & 4) != 0) {
                i7 = floater.alpha;
            }
            if ((i9 & 8) != 0) {
                f9 = floater.scale;
            }
            if ((i9 & 16) != 0) {
                str = floater.text;
            }
            if ((i9 & 32) != 0) {
                i8 = floater.color;
            }
            String str2 = str;
            int i10 = i8;
            return floater.copy(f7, f8, i7, f9, str2, i10);
        }

        public final float component1() {
            return this.f4044x;
        }

        public final float component2() {
            return this.f4045y;
        }

        public final int component3() {
            return this.alpha;
        }

        public final float component4() {
            return this.scale;
        }

        public final String component5() {
            return this.text;
        }

        public final int component6() {
            return this.color;
        }

        public final Floater copy(float f7, float f8, int i7, float f9, String str, int i8) {
            AbstractC2326h.m5099e("text", str);
            return new Floater(f7, f8, i7, f9, str, i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Floater)) {
                return false;
            }
            Floater floater = (Floater) obj;
            return Float.compare(this.f4044x, floater.f4044x) == 0 && Float.compare(this.f4045y, floater.f4045y) == 0 && this.alpha == floater.alpha && Float.compare(this.scale, floater.scale) == 0 && AbstractC2326h.m5095a(this.text, floater.text) && this.color == floater.color;
        }

        public final int getAlpha() {
            return this.alpha;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getScale() {
            return this.scale;
        }

        public final String getText() {
            return this.text;
        }

        public final float getX() {
            return this.f4044x;
        }

        public final float getY() {
            return this.f4045y;
        }

        public int hashCode() {
            return Integer.hashCode(this.color) + ((this.text.hashCode() + AbstractC0068h.m145e(AbstractC0068h.m146f(this.alpha, AbstractC0068h.m145e(Float.hashCode(this.f4044x) * 31, this.f4045y, 31), 31), this.scale, 31)) * 31);
        }

        public final void setAlpha(int i7) {
            this.alpha = i7;
        }

        public final void setScale(float f7) {
            this.scale = f7;
        }

        public final void setX(float f7) {
            this.f4044x = f7;
        }

        public final void setY(float f7) {
            this.f4045y = f7;
        }

        public String toString() {
            return "Floater(x=" + this.f4044x + ", y=" + this.f4045y + ", alpha=" + this.alpha + ", scale=" + this.scale + ", text=" + this.text + ", color=" + this.color + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class FoodType {
        private static final /* synthetic */ InterfaceC1847a $ENTRIES;
        private static final /* synthetic */ FoodType[] $VALUES;
        public static final FoodType NORMAL = new FoodType("NORMAL", 0);
        public static final FoodType SLOW_MOTION = new FoodType("SLOW_MOTION", 1);
        public static final FoodType SHIELD = new FoodType("SHIELD", 2);
        public static final FoodType BOMB = new FoodType("BOMB", 3);

        private static final /* synthetic */ FoodType[] $values() {
            return new FoodType[]{NORMAL, SLOW_MOTION, SHIELD, BOMB};
        }

        static {
            FoodType[] foodTypeArr$values = $values();
            $VALUES = foodTypeArr$values;
            $ENTRIES = AbstractC1593j.m3787r(foodTypeArr$values);
        }

        private FoodType(String str, int i7) {
        }

        public static InterfaceC1847a getEntries() {
            return $ENTRIES;
        }

        public static FoodType valueOf(String str) {
            return (FoodType) Enum.valueOf(FoodType.class, str);
        }

        public static FoodType[] values() {
            return (FoodType[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FoodType.values().length];
            try {
                iArr[FoodType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FoodType.SLOW_MOTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FoodType.SHIELD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FoodType.BOMB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberSnakeEngine(Context context) {
        this(context, null, 6, 0);
        AbstractC2326h.m5099e("context", context);
    }

    /* renamed from: a */
    public final void m2084a() {
        int i7;
        int i8;
        float fM1795d = AbstractC0567d.f3049c.m1795d();
        FoodType foodType = fM1795d < 0.7f ? FoodType.NORMAL : fM1795d < 0.8f ? FoodType.SLOW_MOTION : fM1795d < 0.9f ? FoodType.SHIELD : FoodType.BOMB;
        this.f4035r = foodType;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i9 = iArr[foodType.ordinal()];
        if (i9 == 1) {
            i7 = this.f4009V;
        } else if (i9 == 2) {
            i7 = this.f4010W;
        } else if (i9 == 3) {
            i7 = this.f4011a0;
        } else {
            if (i9 != 4) {
                throw new C0277p();
            }
            i7 = this.f4012b0;
        }
        this.f4036s = i7;
        int i10 = iArr[this.f4035r.ordinal()];
        if (i10 == 1) {
            i8 = 15;
        } else if (i10 == 2) {
            i8 = 25;
        } else if (i10 == 3) {
            i8 = 30;
        } else {
            if (i10 != 4) {
                throw new C0277p();
            }
            i8 = 40;
        }
        this.f4037t = i8;
        while (true) {
            C0566c c0566c = AbstractC0567d.f3049c;
            AbstractC0564a abstractC0564a = AbstractC0567d.f3050d;
            int iMo1794c = abstractC0564a.mo1794c(0, this.f4017e);
            int iMo1794c2 = abstractC0564a.mo1794c(0, this.f4019f);
            if (!this.f4021g.contains(new C1381d(Integer.valueOf(iMo1794c), Integer.valueOf(iMo1794c2)))) {
                if (!this.f4023h.contains(new C1381d(Integer.valueOf(iMo1794c), Integer.valueOf(iMo1794c2))) && !AbstractC2326h.m5095a(this.f4025i, new C1381d(Integer.valueOf(iMo1794c), Integer.valueOf(iMo1794c2)))) {
                    this.f4034q = new C1381d(Integer.valueOf(iMo1794c), Integer.valueOf(iMo1794c2));
                    return;
                }
            }
        }
    }

    public final InterfaceC2208a getOnGameOver() {
        return this.f4015d;
    }

    public final InterfaceC2210c getOnScoreUpdated() {
        return this.f4013c;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.f3993F = false;
        this.f4024h0.removeCallbacks(this.f4026i0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Canvas canvas3;
        int i7;
        int i8;
        float f7;
        int i9;
        Canvas canvas4 = canvas;
        AbstractC2326h.m5099e("canvas", canvas4);
        super.onDraw(canvas);
        if (this.f3995H <= 0.0f || this.f3996I <= 0.0f) {
            return;
        }
        canvas4.drawColor(this.f3999L);
        int i10 = this.f4000M;
        Paint paint = this.f3997J;
        paint.setColor(i10);
        paint.setStrokeWidth(1.5f);
        int i11 = 0;
        int i12 = this.f4017e;
        if (i12 >= 0) {
            int i13 = 0;
            while (true) {
                float f8 = i13 * this.f3995H;
                canvas4.drawLine(f8, 0.0f, f8, getHeight(), paint);
                if (i13 == i12) {
                    break;
                }
                i13++;
                canvas4 = canvas;
            }
        }
        int i14 = this.f4019f;
        if (i14 >= 0) {
            int i15 = 0;
            while (true) {
                float f9 = i15;
                canvas.drawLine(0.0f, f9 * this.f3996I, getWidth(), f9 * this.f3996I, paint);
                if (i15 == i14) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f4001N);
        ArrayList arrayList = this.f4023h;
        int size = arrayList.size();
        int i16 = 0;
        while (i16 < size) {
            int i17 = i16 + 1;
            C1381d c1381d = (C1381d) arrayList.get(i16);
            canvas.drawRoundRect((((Number) c1381d.f6598c).floatValue() * this.f3995H) + 3.0f, (((Number) c1381d.f6599d).floatValue() * this.f3996I) + 3.0f, ((((Number) c1381d.f6598c).intValue() + 1) * this.f3995H) - 3.0f, ((r3.intValue() + 1) * this.f3996I) - 3.0f, 6.0f, 6.0f, paint);
            i16 = i17;
        }
        C1381d c1381d2 = this.f4034q;
        float f10 = 2.0f;
        if (c1381d2 != null) {
            paint.setColor(this.f4036s);
            float fFloatValue = ((Number) c1381d2.f6598c).floatValue();
            float f11 = this.f3995H;
            float f12 = (f11 / 2.0f) + (fFloatValue * f11);
            float fFloatValue2 = ((Number) c1381d2.f6599d).floatValue();
            float f13 = this.f3996I;
            float f14 = (f13 / 2.0f) + (fFloatValue2 * f13);
            float fMin = Math.min(this.f3995H, f13) / 2.3f;
            canvas.drawCircle(f12, f14, fMin, paint);
            float fSin = (float) ((Math.sin(this.f3994G * 0.15d) * 0.3d) + 0.7d);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.0f);
            paint.setAlpha(AbstractC0000a.m33r((int) (150 * fSin), 0, 255));
            canvas.drawCircle(f12, f14, 1.4f * fMin, paint);
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f4020f0);
            float f15 = fMin / 3.0f;
            canvas.drawCircle(f12 - f15, f14 - f15, f15, paint);
        }
        if (this.f4031n > 0 && (i9 = this.f4029l) >= 0) {
            float f16 = i9 * this.f3995H;
            float f17 = this.f4030m * this.f3996I;
            paint.setColor(this.f4004Q);
            paint.setAlpha(AbstractC0000a.m33r(((int) (Math.sin(this.f3994G * 0.4d) * 100)) + 100, 0, 255));
            canvas.drawRoundRect(f16 + 2.0f, f17 + 2.0f, (f16 + this.f3995H) - 2.0f, (f17 + this.f3996I) - 2.0f, 10.0f, 10.0f, paint);
            paint.setAlpha(255);
        }
        C1381d c1381d3 = this.f4025i;
        if (c1381d3 != null) {
            float fFloatValue3 = ((Number) c1381d3.f6598c).floatValue() * this.f3995H;
            float fFloatValue4 = ((Number) c1381d3.f6599d).floatValue() * this.f3996I;
            paint.setColor(this.f4002O);
            canvas2 = canvas;
            canvas2.drawRoundRect(fFloatValue3 + 2.0f, fFloatValue4 + 2.0f, (this.f3995H + fFloatValue3) - 2.0f, (fFloatValue4 + this.f3996I) - 2.0f, 10.0f, 10.0f, paint);
            paint.setColor(this.f4003P);
            canvas2.drawCircle((this.f3995H * 0.35f) + fFloatValue3, (this.f3996I * 0.4f) + fFloatValue4, 4.0f, paint);
            canvas2.drawCircle((this.f3995H * 0.65f) + fFloatValue3, (this.f3996I * 0.4f) + fFloatValue4, 4.0f, paint);
        } else {
            canvas2 = canvas;
        }
        ArrayList arrayList2 = this.f4021g;
        int size2 = arrayList2.size();
        int i18 = 0;
        while (i18 < size2) {
            C1381d c1381d4 = (C1381d) arrayList2.get(i18);
            float fFloatValue5 = ((Number) c1381d4.f6598c).floatValue() * this.f3995H;
            float fFloatValue6 = ((Number) c1381d4.f6599d).floatValue() * this.f3996I;
            if (i18 == 0) {
                int i19 = this.f4038u;
                int i20 = this.f4005R;
                paint.setColor(i19 > 0 ? i20 : this.f4006S);
                f7 = f10;
                i8 = i18;
                i7 = size2;
                canvas2.drawRoundRect(fFloatValue5 + f10, fFloatValue6 + f10, (fFloatValue5 + this.f3995H) - f10, (fFloatValue6 + this.f3996I) - f7, 12.0f, 12.0f, paint);
                paint.setColor(this.f4008U);
                canvas2.drawCircle((this.f3995H / f7) + fFloatValue5 + (((Number) this.f4032o.f6598c).floatValue() * 6.0f), (this.f3996I / f7) + fFloatValue6 + (((Number) this.f4032o.f6599d).floatValue() * 6.0f), 5.0f, paint);
                if (this.f4038u > 0) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(3.0f);
                    paint.setColor(i20);
                    paint.setAlpha(AbstractC0000a.m33r(((int) (Math.sin(this.f3994G * 0.2d) * 100)) + 150, 0, 255));
                    canvas2.drawRoundRect(fFloatValue5 - f7, fFloatValue6 - f7, fFloatValue5 + this.f3995H + f7, fFloatValue6 + this.f3996I + f7, 14.0f, 14.0f, paint);
                    paint.setAlpha(255);
                    paint.setStyle(Paint.Style.FILL);
                }
            } else {
                i7 = size2;
                i8 = i18;
                f7 = f10;
                paint.setColor(this.f4007T);
                int i21 = i8 * 8;
                if (i21 > 160) {
                    i21 = 160;
                }
                paint.setAlpha(255 - i21);
                canvas.drawRoundRect(fFloatValue5 + 3.0f, fFloatValue6 + 3.0f, (fFloatValue5 + this.f3995H) - 3.0f, (fFloatValue6 + this.f3996I) - 3.0f, 8.0f, 8.0f, paint);
            }
            i18 = i8 + 1;
            canvas2 = canvas;
            f10 = f7;
            size2 = i7;
        }
        float f18 = f10;
        paint.setAlpha(255);
        float f19 = this.f3988A;
        Paint paint2 = this.f3998K;
        if (f19 <= 1.0f || this.f4043z <= 0) {
            canvas3 = canvas;
        } else {
            float width = getWidth() * 0.6f;
            float width2 = (getWidth() - width) / f18;
            paint.setColor(this.f4014c0);
            canvas.drawRoundRect(width2, 20.0f, width2 + width, 30.0f, 5.0f, 5.0f, paint);
            paint.setColor(this.f4016d0);
            canvas3 = canvas;
            canvas3.drawRoundRect(width2, 20.0f, ((this.f4043z / 18.0f) * width) + width2, 30.0f, 5.0f, 5.0f, paint);
            paint2.setColor(this.f4018e0);
            paint2.setTextSize(32.0f);
            paint2.setAlpha(255);
            canvas3.drawText("COMBO x" + this.f3988A, getWidth() / f18, 60.0f, paint2);
        }
        ArrayList arrayList3 = this.f3989B;
        int size3 = arrayList3.size();
        while (i11 < size3) {
            Object obj = arrayList3.get(i11);
            i11++;
            Floater floater = (Floater) obj;
            paint2.setColor(floater.getColor());
            paint2.setAlpha(floater.getAlpha());
            paint2.setTextSize(26.0f);
            canvas3.save();
            canvas3.scale(floater.getScale(), floater.getScale(), floater.getX(), floater.getY());
            canvas3.drawText(floater.getText(), floater.getX(), floater.getY(), paint2);
            canvas3.restore();
        }
        if (this.f4041x > 0) {
            paint2.setColor(this.f4022g0);
            paint2.setAlpha(this.f4041x);
            paint2.setTextSize(42.0f);
            canvas3.drawText(this.f4040w, getWidth() / f18, getHeight() / 3.0f, paint2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (i7 <= 0 || i8 <= 0) {
            return;
        }
        this.f3995H = i7 / this.f4017e;
        this.f3996I = i8 / this.f4019f;
    }

    public final void setDirection(int i7, int i8) {
        if (i7 != 0 && ((Number) this.f4032o.f6598c).intValue() != (-i7)) {
            this.f4033p = new C1381d(Integer.valueOf(i7), 0);
        }
        if (i8 == 0 || ((Number) this.f4032o.f6599d).intValue() == (-i8)) {
            return;
        }
        this.f4033p = new C1381d(0, Integer.valueOf(i8));
    }

    public final void setOnGameOver(InterfaceC2208a interfaceC2208a) {
        this.f4015d = interfaceC2208a;
    }

    public final void setOnScoreUpdated(InterfaceC2210c interfaceC2210c) {
        this.f4013c = interfaceC2210c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberSnakeEngine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        AbstractC2326h.m5099e("context", context);
    }

    public /* synthetic */ CyberSnakeEngine(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.sekolah.cbt.CyberSnakeEngine$gameRunnable$1] */
    public CyberSnakeEngine(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        AbstractC2326h.m5099e("context", context);
        this.f4017e = 14;
        this.f4019f = 22;
        this.f4021g = new ArrayList();
        this.f4023h = new ArrayList();
        this.f4029l = -1;
        this.f4030m = -1;
        this.f4032o = new C1381d(1, 0);
        this.f4033p = new C1381d(1, 0);
        this.f4035r = FoodType.NORMAL;
        this.f4037t = 15;
        this.f4040w = HttpUrl.FRAGMENT_ENCODE_SET;
        this.f3988A = 1.0f;
        this.f3989B = new ArrayList();
        this.f3991D = 240L;
        this.f3992E = 240L;
        this.f3997J = new Paint(1);
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        this.f3998K = paint;
        this.f3999L = Color.parseColor("#0F172A");
        this.f4000M = Color.parseColor("#1E293B");
        this.f4001N = Color.parseColor("#475569");
        this.f4002O = Color.parseColor("#EF4444");
        this.f4003P = -256;
        this.f4004Q = Color.parseColor("#F87171");
        this.f4005R = Color.parseColor("#FACC15");
        this.f4006S = Color.parseColor("#38BDF8");
        this.f4007T = Color.parseColor("#0EA5E9");
        this.f4008U = -16777216;
        this.f4009V = Color.parseColor("#EF4444");
        this.f4010W = Color.parseColor("#EAB308");
        this.f4011a0 = Color.parseColor("#06B6D4");
        this.f4012b0 = Color.parseColor("#EC4899");
        this.f4014c0 = Color.parseColor("#334155");
        this.f4016d0 = Color.parseColor("#F59E0B");
        this.f4018e0 = Color.parseColor("#FACC15");
        this.f4020f0 = -1;
        this.f4022g0 = Color.parseColor("#FACC15");
        this.f4024h0 = new Handler(Looper.getMainLooper());
        this.f4026i0 = new Runnable() { // from class: com.sekolah.cbt.CyberSnakeEngine$gameRunnable$1
            /* JADX WARN: Removed duplicated region for block: B:142:0x02fd  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 888
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sekolah.cbt.CyberSnakeEngine$gameRunnable$1.run():void");
            }
        };
    }
}
