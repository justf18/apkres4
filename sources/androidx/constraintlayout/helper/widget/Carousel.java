package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.activity.RunnableC0071k;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;
import p012b2.C0474c0;
import p012b2.C0501z;
import p027d2.AbstractC0714r;
import p189z1.InterfaceC2302a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Carousel extends MotionHelper {

    /* renamed from: A */
    public float f1009A;

    /* renamed from: o */
    public final ArrayList f1010o;

    /* renamed from: p */
    public int f1011p;

    /* renamed from: q */
    public MotionLayout f1012q;

    /* renamed from: r */
    public int f1013r;

    /* renamed from: s */
    public boolean f1014s;

    /* renamed from: t */
    public int f1015t;

    /* renamed from: u */
    public int f1016u;

    /* renamed from: v */
    public int f1017v;

    /* renamed from: w */
    public int f1018w;

    /* renamed from: x */
    public float f1019x;

    /* renamed from: y */
    public int f1020y;

    /* renamed from: z */
    public int f1021z;

    public Carousel(Context context) {
        super(context);
        this.f1010o = new ArrayList();
        this.f1011p = 0;
        this.f1013r = -1;
        this.f1014s = false;
        this.f1015t = -1;
        this.f1016u = -1;
        this.f1017v = -1;
        this.f1018w = -1;
        this.f1019x = 0.9f;
        this.f1020y = 4;
        this.f1021z = 1;
        this.f1009A = 2.0f;
        new RunnableC0071k(10, this);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, p012b2.InterfaceC0497v
    /* renamed from: a */
    public final void mo674a(int i7) {
        int i8 = this.f1011p;
        if (i7 == this.f1018w) {
            this.f1011p = i8 + 1;
        } else if (i7 == this.f1017v) {
            this.f1011p = i8 - 1;
        }
        if (!this.f1014s) {
            throw null;
        }
        throw null;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.f1011p;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        C0474c0 c0474c0;
        C0474c0 c0474c02;
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i7 = 0; i7 < this.f1235d; i7++) {
                this.f1010o.add(motionLayout.m732d(this.f1234c[i7]));
            }
            this.f1012q = motionLayout;
            if (this.f1021z == 2) {
                C0501z c0501zM704w = motionLayout.m704w(this.f1016u);
                if (c0501zM704w != null && (c0474c02 = c0501zM704w.f2812l) != null) {
                    c0474c02.f2597c = 5;
                }
                C0501z c0501zM704w2 = this.f1012q.m704w(this.f1015t);
                if (c0501zM704w2 == null || (c0474c0 = c0501zM704w2.f2812l) == null) {
                    return;
                }
                c0474c0.f2597c = 5;
            }
        }
    }

    /* renamed from: s */
    public final void m675s(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4581a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 3) {
                    this.f1013r = typedArrayObtainStyledAttributes.getResourceId(index, this.f1013r);
                } else if (index == 1) {
                    this.f1015t = typedArrayObtainStyledAttributes.getResourceId(index, this.f1015t);
                } else if (index == 4) {
                    this.f1016u = typedArrayObtainStyledAttributes.getResourceId(index, this.f1016u);
                } else if (index == 2) {
                    this.f1020y = typedArrayObtainStyledAttributes.getInt(index, this.f1020y);
                } else if (index == 7) {
                    this.f1017v = typedArrayObtainStyledAttributes.getResourceId(index, this.f1017v);
                } else if (index == 6) {
                    this.f1018w = typedArrayObtainStyledAttributes.getResourceId(index, this.f1018w);
                } else if (index == 9) {
                    this.f1019x = typedArrayObtainStyledAttributes.getFloat(index, this.f1019x);
                } else if (index == 8) {
                    this.f1021z = typedArrayObtainStyledAttributes.getInt(index, this.f1021z);
                } else if (index == 10) {
                    this.f1009A = typedArrayObtainStyledAttributes.getFloat(index, this.f1009A);
                } else if (index == 5) {
                    this.f1014s = typedArrayObtainStyledAttributes.getBoolean(index, this.f1014s);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1010o = new ArrayList();
        this.f1011p = 0;
        this.f1013r = -1;
        this.f1014s = false;
        this.f1015t = -1;
        this.f1016u = -1;
        this.f1017v = -1;
        this.f1018w = -1;
        this.f1019x = 0.9f;
        this.f1020y = 4;
        this.f1021z = 1;
        this.f1009A = 2.0f;
        new RunnableC0071k(10, this);
        m675s(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1010o = new ArrayList();
        this.f1011p = 0;
        this.f1013r = -1;
        this.f1014s = false;
        this.f1015t = -1;
        this.f1016u = -1;
        this.f1017v = -1;
        this.f1018w = -1;
        this.f1019x = 0.9f;
        this.f1020y = 4;
        this.f1021z = 1;
        this.f1009A = 2.0f;
        new RunnableC0071k(10, this);
        m675s(context, attributeSet);
    }

    public void setAdapter(InterfaceC2302a interfaceC2302a) {
    }
}
