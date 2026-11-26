package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p027d2.AbstractC0714r;
import p027d2.C0699c;
import p027d2.C0716t;
import p027d2.InterfaceC0715s;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ReactiveGuide extends View implements InterfaceC0715s {

    /* renamed from: c */
    public int f1265c;

    /* renamed from: d */
    public boolean f1266d;

    /* renamed from: e */
    public int f1267e;

    /* renamed from: f */
    public boolean f1268f;

    public ReactiveGuide(Context context) {
        super(context);
        this.f1265c = -1;
        this.f1266d = false;
        this.f1267e = 0;
        this.f1268f = true;
        super.setVisibility(8);
        m740a(null);
    }

    /* renamed from: a */
    public final void m740a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4584d);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 3) {
                    this.f1265c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1265c);
                } else if (index == 0) {
                    this.f1266d = typedArrayObtainStyledAttributes.getBoolean(index, this.f1266d);
                } else if (index == 2) {
                    this.f1267e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1267e);
                } else if (index == 1) {
                    this.f1268f = typedArrayObtainStyledAttributes.getBoolean(index, this.f1268f);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f1265c != -1) {
            ConstraintLayout.getSharedValues().m2283a(this.f1265c, this);
        }
    }

    public int getApplyToConstraintSetId() {
        return this.f1267e;
    }

    public int getAttributeId() {
        return this.f1265c;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z6) {
        this.f1266d = z6;
    }

    public void setApplyToConstraintSetId(int i7) {
        this.f1267e = i7;
    }

    public void setAttributeId(int i7) {
        HashSet hashSet;
        C0716t sharedValues = ConstraintLayout.getSharedValues();
        int i8 = this.f1265c;
        if (i8 != -1 && (hashSet = (HashSet) sharedValues.f4607a.get(Integer.valueOf(i8))) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC0715s interfaceC0715s = (InterfaceC0715s) weakReference.get();
                if (interfaceC0715s == null || interfaceC0715s == this) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
        this.f1265c = i7;
        if (i7 != -1) {
            sharedValues.m2283a(i7, this);
        }
    }

    public void setGuidelineBegin(int i7) {
        C0699c c0699c = (C0699c) getLayoutParams();
        c0699c.f4366a = i7;
        setLayoutParams(c0699c);
    }

    public void setGuidelineEnd(int i7) {
        C0699c c0699c = (C0699c) getLayoutParams();
        c0699c.f4368b = i7;
        setLayoutParams(c0699c);
    }

    public void setGuidelinePercent(float f7) {
        C0699c c0699c = (C0699c) getLayoutParams();
        c0699c.f4370c = f7;
        setLayoutParams(c0699c);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1265c = -1;
        this.f1266d = false;
        this.f1267e = 0;
        this.f1268f = true;
        super.setVisibility(8);
        m740a(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1265c = -1;
        this.f1266d = false;
        this.f1267e = 0;
        this.f1268f = true;
        super.setVisibility(8);
        m740a(attributeSet);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
    }
}
