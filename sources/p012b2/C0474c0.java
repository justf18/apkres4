package p012b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.c0 */
/* loaded from: classes.dex */
public final class C0474c0 {

    /* renamed from: E */
    public static final float[][] f2589E = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: F */
    public static final float[][] f2590F = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: A */
    public final float f2591A;

    /* renamed from: B */
    public final float f2592B;

    /* renamed from: C */
    public final int f2593C;

    /* renamed from: D */
    public final int f2594D;

    /* renamed from: a */
    public final int f2595a;

    /* renamed from: b */
    public final int f2596b;

    /* renamed from: c */
    public int f2597c;

    /* renamed from: d */
    public final int f2598d;

    /* renamed from: e */
    public final int f2599e;

    /* renamed from: f */
    public final int f2600f;

    /* renamed from: g */
    public float f2601g;

    /* renamed from: h */
    public float f2602h;

    /* renamed from: i */
    public final int f2603i;

    /* renamed from: j */
    public final boolean f2604j;

    /* renamed from: k */
    public float f2605k;

    /* renamed from: l */
    public float f2606l;

    /* renamed from: m */
    public boolean f2607m = false;

    /* renamed from: n */
    public final float[] f2608n = new float[2];

    /* renamed from: o */
    public final int[] f2609o = new int[2];

    /* renamed from: p */
    public float f2610p;

    /* renamed from: q */
    public float f2611q;

    /* renamed from: r */
    public final MotionLayout f2612r;

    /* renamed from: s */
    public final float f2613s;

    /* renamed from: t */
    public final float f2614t;

    /* renamed from: u */
    public final boolean f2615u;

    /* renamed from: v */
    public final float f2616v;

    /* renamed from: w */
    public final int f2617w;

    /* renamed from: x */
    public final float f2618x;

    /* renamed from: y */
    public final float f2619y;

    /* renamed from: z */
    public final float f2620z;

    public C0474c0(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f2595a = 0;
        this.f2596b = 0;
        this.f2597c = 0;
        this.f2598d = -1;
        this.f2599e = -1;
        this.f2600f = -1;
        this.f2601g = 0.5f;
        this.f2602h = 0.5f;
        this.f2603i = -1;
        this.f2604j = false;
        this.f2605k = 0.0f;
        this.f2606l = 1.0f;
        this.f2613s = 4.0f;
        this.f2614t = 1.2f;
        this.f2615u = true;
        this.f2616v = 1.0f;
        this.f2617w = 0;
        this.f2618x = 10.0f;
        this.f2619y = 10.0f;
        this.f2620z = 1.0f;
        this.f2591A = Float.NaN;
        this.f2592B = Float.NaN;
        this.f2593C = 0;
        this.f2594D = 0;
        this.f2612r = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4602v);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 16) {
                this.f2598d = typedArrayObtainStyledAttributes.getResourceId(index, this.f2598d);
            } else if (index == 17) {
                int i8 = typedArrayObtainStyledAttributes.getInt(index, this.f2595a);
                this.f2595a = i8;
                float[] fArr = f2589E[i8];
                this.f2602h = fArr[0];
                this.f2601g = fArr[1];
            } else if (index == 1) {
                int i9 = typedArrayObtainStyledAttributes.getInt(index, this.f2596b);
                this.f2596b = i9;
                if (i9 < 6) {
                    float[] fArr2 = f2590F[i9];
                    this.f2605k = fArr2[0];
                    this.f2606l = fArr2[1];
                } else {
                    this.f2606l = Float.NaN;
                    this.f2605k = Float.NaN;
                    this.f2604j = true;
                }
            } else if (index == 6) {
                this.f2613s = typedArrayObtainStyledAttributes.getFloat(index, this.f2613s);
            } else if (index == 5) {
                this.f2614t = typedArrayObtainStyledAttributes.getFloat(index, this.f2614t);
            } else if (index == 7) {
                this.f2615u = typedArrayObtainStyledAttributes.getBoolean(index, this.f2615u);
            } else if (index == 2) {
                this.f2616v = typedArrayObtainStyledAttributes.getFloat(index, this.f2616v);
            } else if (index == 3) {
                this.f2618x = typedArrayObtainStyledAttributes.getFloat(index, this.f2618x);
            } else if (index == 18) {
                this.f2599e = typedArrayObtainStyledAttributes.getResourceId(index, this.f2599e);
            } else if (index == 9) {
                this.f2597c = typedArrayObtainStyledAttributes.getInt(index, this.f2597c);
            } else if (index == 8) {
                this.f2617w = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 4) {
                this.f2600f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 10) {
                this.f2603i = typedArrayObtainStyledAttributes.getResourceId(index, this.f2603i);
            } else if (index == 12) {
                this.f2619y = typedArrayObtainStyledAttributes.getFloat(index, this.f2619y);
            } else if (index == 13) {
                this.f2620z = typedArrayObtainStyledAttributes.getFloat(index, this.f2620z);
            } else if (index == 14) {
                this.f2591A = typedArrayObtainStyledAttributes.getFloat(index, this.f2591A);
            } else if (index == 15) {
                this.f2592B = typedArrayObtainStyledAttributes.getFloat(index, this.f2592B);
            } else if (index == 11) {
                this.f2593C = typedArrayObtainStyledAttributes.getInt(index, this.f2593C);
            } else if (index == 0) {
                this.f2594D = typedArrayObtainStyledAttributes.getInt(index, this.f2594D);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final RectF m1641a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i7 = this.f2600f;
        if (i7 == -1 || (viewFindViewById = viewGroup.findViewById(i7)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* renamed from: b */
    public final RectF m1642b(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i7 = this.f2599e;
        if (i7 == -1 || (viewFindViewById = viewGroup.findViewById(i7)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* renamed from: c */
    public final void m1643c(boolean z6) {
        float[][] fArr = f2589E;
        float[][] fArr2 = f2590F;
        if (z6) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f2595a];
        this.f2602h = fArr3[0];
        this.f2601g = fArr3[1];
        int i7 = this.f2596b;
        if (i7 >= 6) {
            return;
        }
        float[] fArr4 = fArr2[i7];
        this.f2605k = fArr4[0];
        this.f2606l = fArr4[1];
    }

    public final String toString() {
        if (Float.isNaN(this.f2605k)) {
            return "rotation";
        }
        return this.f2605k + " , " + this.f2606l;
    }
}
