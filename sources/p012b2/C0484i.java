package p012b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashSet;
import p027d2.AbstractC0714r;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.i */
/* loaded from: classes.dex */
public final class C0484i extends AbstractC0473c {

    /* renamed from: e */
    public int f2680e = -1;

    /* renamed from: f */
    public String f2681f = null;

    /* renamed from: g */
    public int f2682g = -1;

    /* renamed from: h */
    public int f2683h = 0;

    /* renamed from: i */
    public float f2684i = Float.NaN;

    /* renamed from: j */
    public float f2685j = Float.NaN;

    /* renamed from: k */
    public float f2686k = Float.NaN;

    /* renamed from: l */
    public float f2687l = Float.NaN;

    /* renamed from: m */
    public int f2688m = 0;

    @Override // p012b2.AbstractC0473c
    /* renamed from: a */
    public final AbstractC0473c clone() {
        C0484i c0484i = new C0484i();
        c0484i.f2585a = this.f2585a;
        c0484i.f2586b = this.f2586b;
        c0484i.f2587c = this.f2587c;
        c0484i.f2588d = this.f2588d;
        c0484i.f2681f = this.f2681f;
        c0484i.f2682g = this.f2682g;
        c0484i.f2683h = this.f2683h;
        c0484i.f2684i = this.f2684i;
        c0484i.f2685j = Float.NaN;
        c0484i.f2686k = this.f2686k;
        c0484i.f2687l = this.f2687l;
        return c0484i;
    }

    @Override // p012b2.AbstractC0473c
    /* renamed from: c */
    public final void mo1639c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4591k);
        SparseIntArray sparseIntArray = AbstractC0483h.f2679a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            SparseIntArray sparseIntArray2 = AbstractC0483h.f2679a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.f1065J0) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2586b);
                        this.f2586b = resourceId;
                        if (resourceId == -1) {
                            this.f2587c = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f2587c = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f2586b = typedArrayObtainStyledAttributes.getResourceId(index, this.f2586b);
                        break;
                    }
                case 2:
                    this.f2585a = typedArrayObtainStyledAttributes.getInt(index, this.f2585a);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f2681f = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f2681f = C2069e.f8183d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    this.f2680e = typedArrayObtainStyledAttributes.getInteger(index, this.f2680e);
                    break;
                case 5:
                    this.f2683h = typedArrayObtainStyledAttributes.getInt(index, this.f2683h);
                    break;
                case 6:
                    this.f2686k = typedArrayObtainStyledAttributes.getFloat(index, this.f2686k);
                    break;
                case 7:
                    this.f2687l = typedArrayObtainStyledAttributes.getFloat(index, this.f2687l);
                    break;
                case 8:
                    float f7 = typedArrayObtainStyledAttributes.getFloat(index, this.f2685j);
                    this.f2684i = f7;
                    this.f2685j = f7;
                    break;
                case 9:
                    this.f2688m = typedArrayObtainStyledAttributes.getInt(index, this.f2688m);
                    break;
                case 10:
                    this.f2682g = typedArrayObtainStyledAttributes.getInt(index, this.f2682g);
                    break;
                case 11:
                    this.f2684i = typedArrayObtainStyledAttributes.getFloat(index, this.f2684i);
                    break;
                case 12:
                    this.f2685j = typedArrayObtainStyledAttributes.getFloat(index, this.f2685j);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    /* renamed from: f */
    public final void m1660f(String str, Object obj) {
        switch (str) {
            case "transitionEasing":
                this.f2681f = obj.toString();
                break;
            case "percentWidth":
                this.f2684i = AbstractC0473c.m1636e((Number) obj);
                break;
            case "percentHeight":
                this.f2685j = AbstractC0473c.m1636e((Number) obj);
                break;
            case "drawPath":
                Number number = (Number) obj;
                this.f2683h = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                break;
            case "sizePercent":
                float fM1636e = AbstractC0473c.m1636e((Number) obj);
                this.f2684i = fM1636e;
                this.f2685j = fM1636e;
                break;
            case "percentX":
                this.f2686k = AbstractC0473c.m1636e((Number) obj);
                break;
            case "percentY":
                this.f2687l = AbstractC0473c.m1636e((Number) obj);
                break;
        }
    }

    @Override // p012b2.AbstractC0473c
    /* renamed from: b */
    public final void mo1638b(HashSet hashSet) {
    }
}
