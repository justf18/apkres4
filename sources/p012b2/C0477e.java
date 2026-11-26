package p012b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.e */
/* loaded from: classes.dex */
public final class C0477e extends AbstractC0473c {

    /* renamed from: e */
    public int f2635e = -1;

    /* renamed from: f */
    public float f2636f = Float.NaN;

    /* renamed from: g */
    public float f2637g = Float.NaN;

    /* renamed from: h */
    public float f2638h = Float.NaN;

    /* renamed from: i */
    public float f2639i = Float.NaN;

    /* renamed from: j */
    public float f2640j = Float.NaN;

    /* renamed from: k */
    public float f2641k = Float.NaN;

    /* renamed from: l */
    public float f2642l = Float.NaN;

    /* renamed from: m */
    public float f2643m = Float.NaN;

    /* renamed from: n */
    public float f2644n = Float.NaN;

    /* renamed from: o */
    public float f2645o = Float.NaN;

    /* renamed from: p */
    public float f2646p = Float.NaN;

    /* renamed from: q */
    public float f2647q = Float.NaN;

    /* renamed from: r */
    public float f2648r = Float.NaN;

    /* renamed from: s */
    public float f2649s = Float.NaN;

    public C0477e() {
        this.f2588d = new HashMap();
    }

    @Override // p012b2.AbstractC0473c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AbstractC0473c clone() {
        C0477e c0477e = new C0477e();
        c0477e.f2585a = this.f2585a;
        c0477e.f2586b = this.f2586b;
        c0477e.f2587c = this.f2587c;
        c0477e.f2588d = this.f2588d;
        c0477e.f2635e = this.f2635e;
        c0477e.f2636f = this.f2636f;
        c0477e.f2637g = this.f2637g;
        c0477e.f2638h = this.f2638h;
        c0477e.f2639i = this.f2639i;
        c0477e.f2640j = this.f2640j;
        c0477e.f2641k = this.f2641k;
        c0477e.f2642l = this.f2642l;
        c0477e.f2643m = this.f2643m;
        c0477e.f2644n = this.f2644n;
        c0477e.f2645o = this.f2645o;
        c0477e.f2646p = this.f2646p;
        c0477e.f2647q = this.f2647q;
        c0477e.f2648r = this.f2648r;
        c0477e.f2649s = this.f2649s;
        return c0477e;
    }

    @Override // p012b2.AbstractC0473c
    /* renamed from: b */
    public final void mo1638b(HashSet hashSet) {
        if (!Float.isNaN(this.f2636f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2637g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2638h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2639i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2640j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2641k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f2642l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f2646p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2647q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2648r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f2643m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2644n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2645o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2649s)) {
            hashSet.add("progress");
        }
        if (this.f2588d.size() > 0) {
            Iterator it = this.f2588d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // p012b2.AbstractC0473c
    /* renamed from: c */
    public final void mo1639c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4590j);
        SparseIntArray sparseIntArray = AbstractC0475d.f2621a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            SparseIntArray sparseIntArray2 = AbstractC0475d.f2621a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f2636f = typedArrayObtainStyledAttributes.getFloat(index, this.f2636f);
                    break;
                case 2:
                    this.f2637g = typedArrayObtainStyledAttributes.getDimension(index, this.f2637g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f2638h = typedArrayObtainStyledAttributes.getFloat(index, this.f2638h);
                    break;
                case 5:
                    this.f2639i = typedArrayObtainStyledAttributes.getFloat(index, this.f2639i);
                    break;
                case 6:
                    this.f2640j = typedArrayObtainStyledAttributes.getFloat(index, this.f2640j);
                    break;
                case 7:
                    this.f2644n = typedArrayObtainStyledAttributes.getFloat(index, this.f2644n);
                    break;
                case 8:
                    this.f2643m = typedArrayObtainStyledAttributes.getFloat(index, this.f2643m);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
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
                case 12:
                    this.f2585a = typedArrayObtainStyledAttributes.getInt(index, this.f2585a);
                    break;
                case 13:
                    this.f2635e = typedArrayObtainStyledAttributes.getInteger(index, this.f2635e);
                    break;
                case 14:
                    this.f2645o = typedArrayObtainStyledAttributes.getFloat(index, this.f2645o);
                    break;
                case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                    this.f2646p = typedArrayObtainStyledAttributes.getDimension(index, this.f2646p);
                    break;
                case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                    this.f2647q = typedArrayObtainStyledAttributes.getDimension(index, this.f2647q);
                    break;
                case 17:
                    this.f2648r = typedArrayObtainStyledAttributes.getDimension(index, this.f2648r);
                    break;
                case 18:
                    this.f2649s = typedArrayObtainStyledAttributes.getFloat(index, this.f2649s);
                    break;
                case 19:
                    this.f2641k = typedArrayObtainStyledAttributes.getDimension(index, this.f2641k);
                    break;
                case 20:
                    this.f2642l = typedArrayObtainStyledAttributes.getDimension(index, this.f2642l);
                    break;
            }
        }
    }

    @Override // p012b2.AbstractC0473c
    /* renamed from: d */
    public final void mo1640d(HashMap map) {
        if (this.f2635e == -1) {
            return;
        }
        if (!Float.isNaN(this.f2636f)) {
            map.put("alpha", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2637g)) {
            map.put("elevation", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2638h)) {
            map.put("rotation", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2639i)) {
            map.put("rotationX", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2640j)) {
            map.put("rotationY", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2641k)) {
            map.put("transformPivotX", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2642l)) {
            map.put("transformPivotY", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2646p)) {
            map.put("translationX", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2647q)) {
            map.put("translationY", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2648r)) {
            map.put("translationZ", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2643m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2644n)) {
            map.put("scaleX", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2645o)) {
            map.put("scaleY", Integer.valueOf(this.f2635e));
        }
        if (!Float.isNaN(this.f2649s)) {
            map.put("progress", Integer.valueOf(this.f2635e));
        }
        if (this.f2588d.size() > 0) {
            Iterator it = this.f2588d.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f2635e));
            }
        }
    }

    /* renamed from: f */
    public final void m1646f(String str, Object obj) {
        switch (str) {
            case "motionProgress":
                this.f2649s = AbstractC0473c.m1636e((Number) obj);
                break;
            case "transitionEasing":
                obj.toString();
                break;
            case "rotationX":
                this.f2639i = AbstractC0473c.m1636e((Number) obj);
                break;
            case "rotationY":
                this.f2640j = AbstractC0473c.m1636e((Number) obj);
                break;
            case "translationX":
                this.f2646p = AbstractC0473c.m1636e((Number) obj);
                break;
            case "translationY":
                this.f2647q = AbstractC0473c.m1636e((Number) obj);
                break;
            case "translationZ":
                this.f2648r = AbstractC0473c.m1636e((Number) obj);
                break;
            case "scaleX":
                this.f2644n = AbstractC0473c.m1636e((Number) obj);
                break;
            case "scaleY":
                this.f2645o = AbstractC0473c.m1636e((Number) obj);
                break;
            case "transformPivotX":
                this.f2641k = AbstractC0473c.m1636e((Number) obj);
                break;
            case "transformPivotY":
                this.f2642l = AbstractC0473c.m1636e((Number) obj);
                break;
            case "rotation":
                this.f2638h = AbstractC0473c.m1636e((Number) obj);
                break;
            case "elevation":
                this.f2637g = AbstractC0473c.m1636e((Number) obj);
                break;
            case "transitionPathRotate":
                this.f2643m = AbstractC0473c.m1636e((Number) obj);
                break;
            case "alpha":
                this.f2636f = AbstractC0473c.m1636e((Number) obj);
                break;
            case "curveFit":
                Number number = (Number) obj;
                this.f2635e = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                break;
            case "visibility":
                if (!(obj instanceof Boolean)) {
                    Boolean.parseBoolean(obj.toString());
                    break;
                }
                break;
        }
    }
}
