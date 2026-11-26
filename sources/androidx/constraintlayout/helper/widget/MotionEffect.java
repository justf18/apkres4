package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionEffect extends MotionHelper {

    /* renamed from: o */
    public float f1053o;

    /* renamed from: p */
    public int f1054p;

    /* renamed from: q */
    public int f1055q;

    /* renamed from: r */
    public int f1056r;

    /* renamed from: s */
    public int f1057s;

    /* renamed from: t */
    public boolean f1058t;

    /* renamed from: u */
    public int f1059u;

    /* renamed from: v */
    public int f1060v;

    public MotionEffect(Context context) {
        super(context);
        this.f1053o = 0.1f;
        this.f1054p = 49;
        this.f1055q = 50;
        this.f1056r = 0;
        this.f1057s = 0;
        this.f1058t = true;
        this.f1059u = -1;
        this.f1060v = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x016b, code lost:
    
        if (r15 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0186, code lost:
    
        if (r15 == 0.0f) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d9  */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo688r(androidx.constraintlayout.motion.widget.MotionLayout r26, java.util.HashMap r27) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.mo688r(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    /* renamed from: s */
    public final void m689s(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4595o);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 3) {
                    int i8 = typedArrayObtainStyledAttributes.getInt(index, this.f1054p);
                    this.f1054p = i8;
                    this.f1054p = Math.max(Math.min(i8, 99), 0);
                } else if (index == 1) {
                    int i9 = typedArrayObtainStyledAttributes.getInt(index, this.f1055q);
                    this.f1055q = i9;
                    this.f1055q = Math.max(Math.min(i9, 99), 0);
                } else if (index == 5) {
                    this.f1056r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1056r);
                } else if (index == 6) {
                    this.f1057s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1057s);
                } else if (index == 0) {
                    this.f1053o = typedArrayObtainStyledAttributes.getFloat(index, this.f1053o);
                } else if (index == 2) {
                    this.f1060v = typedArrayObtainStyledAttributes.getInt(index, this.f1060v);
                } else if (index == 4) {
                    this.f1058t = typedArrayObtainStyledAttributes.getBoolean(index, this.f1058t);
                } else if (index == 7) {
                    this.f1059u = typedArrayObtainStyledAttributes.getResourceId(index, this.f1059u);
                }
            }
            int i10 = this.f1054p;
            int i11 = this.f1055q;
            if (i10 == i11) {
                if (i10 > 0) {
                    this.f1054p = i10 - 1;
                } else {
                    this.f1055q = i11 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1053o = 0.1f;
        this.f1054p = 49;
        this.f1055q = 50;
        this.f1056r = 0;
        this.f1057s = 0;
        this.f1058t = true;
        this.f1059u = -1;
        this.f1060v = -1;
        m689s(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1053o = 0.1f;
        this.f1054p = 49;
        this.f1055q = 50;
        this.f1056r = 0;
        this.f1057s = 0;
        this.f1058t = true;
        this.f1059u = -1;
        this.f1060v = -1;
        m689s(context, attributeSet);
    }
}
