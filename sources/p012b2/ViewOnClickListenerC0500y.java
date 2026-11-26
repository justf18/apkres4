package p012b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.y */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0500y implements View.OnClickListener {

    /* renamed from: c */
    public final C0501z f2798c;

    /* renamed from: d */
    public final int f2799d;

    /* renamed from: e */
    public final int f2800e;

    public ViewOnClickListenerC0500y(Context context, C0501z c0501z, XmlResourceParser xmlResourceParser) {
        this.f2799d = -1;
        this.f2800e = 17;
        this.f2798c = c0501z;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4601u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 1) {
                this.f2799d = typedArrayObtainStyledAttributes.getResourceId(index, this.f2799d);
            } else if (index == 0) {
                this.f2800e = typedArrayObtainStyledAttributes.getInt(index, this.f2800e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.view.View] */
    /* renamed from: a */
    public final void m1691a(MotionLayout motionLayout, int i7, C0501z c0501z) {
        int i8 = this.f2799d;
        MotionLayout motionLayoutFindViewById = motionLayout;
        if (i8 != -1) {
            motionLayoutFindViewById = motionLayout.findViewById(i8);
        }
        if (motionLayoutFindViewById == null) {
            return;
        }
        int i9 = c0501z.f2804d;
        int i10 = c0501z.f2803c;
        if (i9 == -1) {
            motionLayoutFindViewById.setOnClickListener(this);
            return;
        }
        int i11 = this.f2800e;
        int i12 = i11 & 1;
        boolean z6 = false;
        boolean z7 = (i12 != 0 && i7 == i9) | (i12 != 0 && i7 == i9) | ((i11 & 256) != 0 && i7 == i9) | ((i11 & 16) != 0 && i7 == i10);
        if ((i11 & 4096) != 0 && i7 == i10) {
            z6 = true;
        }
        if (z7 || z6) {
            motionLayoutFindViewById.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C0501z c0501z = this.f2798c;
        C0470a0 c0470a0 = c0501z.f2810j;
        MotionLayout motionLayout = c0470a0.f2565a;
        if (motionLayout.f1072D) {
            if (c0501z.f2804d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.m695D(c0501z.f2803c);
                    return;
                }
                C0501z c0501z2 = new C0501z(c0470a0, c0501z);
                c0501z2.f2804d = currentState;
                c0501z2.f2803c = c0501z.f2803c;
                motionLayout.setTransition(c0501z2);
                motionLayout.m698q(1.0f);
                motionLayout.f1129z0 = null;
                return;
            }
            C0501z c0501z3 = c0470a0.f2567c;
            int i7 = this.f2800e;
            int i8 = i7 & 1;
            boolean z6 = false;
            boolean z7 = true;
            boolean z8 = (i8 == 0 && (i7 & 256) == 0) ? false : true;
            int i9 = i7 & 16;
            if (i9 == 0 && (i7 & 4096) == 0) {
                z7 = false;
            }
            if (z8 && z7) {
                if (c0501z3 != c0501z) {
                    motionLayout.setTransition(c0501z);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z7 = false;
                    z6 = z8;
                }
            } else {
                z6 = z8;
            }
            if (c0501z != c0501z3) {
                int i10 = c0501z.f2803c;
                int i11 = c0501z.f2804d;
                if (i11 != -1) {
                    int i12 = motionLayout.f1128z;
                    if (i12 != i11 && i12 != i10) {
                        return;
                    }
                } else if (motionLayout.f1128z == i10) {
                    return;
                }
            }
            if (z6 && i8 != 0) {
                motionLayout.setTransition(c0501z);
                motionLayout.m698q(1.0f);
                motionLayout.f1129z0 = null;
                return;
            }
            if (z7 && i9 != 0) {
                motionLayout.setTransition(c0501z);
                motionLayout.m698q(0.0f);
            } else if (z6 && (i7 & 256) != 0) {
                motionLayout.setTransition(c0501z);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z7 || (i7 & 4096) == 0) {
                    return;
                }
                motionLayout.setTransition(c0501z);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}
