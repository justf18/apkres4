package p178x3;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Property;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import p126q.C1673t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x3.e */
/* loaded from: classes.dex */
public final class C2160e {

    /* renamed from: a */
    public final C1673t f8738a = new C1673t(0);

    /* renamed from: b */
    public final C1673t f8739b = new C1673t(0);

    /* renamed from: a */
    public static C2160e m4807a(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        if (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0) {
            return null;
        }
        return m4808b(context, resourceId);
    }

    /* renamed from: b */
    public static C2160e m4808b(Context context, int i7) throws Resources.NotFoundException {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i7);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m4809c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m4809c(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i7);
            return null;
        }
    }

    /* renamed from: c */
    public static C2160e m4809c(ArrayList arrayList) {
        C2160e c2160e = new C2160e();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            Animator animator = (Animator) arrayList.get(i7);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c2160e.m4814h(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = AbstractC2156a.f8731b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = AbstractC2156a.f8732c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = AbstractC2156a.f8733d;
            }
            C2161f c2161f = new C2161f();
            c2161f.f8743d = 0;
            c2161f.f8744e = 1;
            c2161f.f8740a = startDelay;
            c2161f.f8741b = duration;
            c2161f.f8742c = interpolator;
            c2161f.f8743d = objectAnimator.getRepeatCount();
            c2161f.f8744e = objectAnimator.getRepeatMode();
            c2160e.f8738a.put(propertyName, c2161f);
        }
        return c2160e;
    }

    /* renamed from: d */
    public final ObjectAnimator m4810d(String str, Object obj, Property property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, m4811e(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        m4812f(str).m4815a(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* renamed from: e */
    public final PropertyValuesHolder[] m4811e(String str) {
        if (!m4813g(str)) {
            throw new IllegalArgumentException();
        }
        PropertyValuesHolder[] propertyValuesHolderArr = (PropertyValuesHolder[]) this.f8739b.get(str);
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i7 = 0; i7 < propertyValuesHolderArr.length; i7++) {
            propertyValuesHolderArr2[i7] = propertyValuesHolderArr[i7].clone();
        }
        return propertyValuesHolderArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2160e) {
            return this.f8738a.equals(((C2160e) obj).f8738a);
        }
        return false;
    }

    /* renamed from: f */
    public final C2161f m4812f(String str) {
        C1673t c1673t = this.f8738a;
        if (c1673t.get(str) != null) {
            return (C2161f) c1673t.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: g */
    public final boolean m4813g(String str) {
        return this.f8739b.get(str) != null;
    }

    /* renamed from: h */
    public final void m4814h(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f8739b.put(str, propertyValuesHolderArr);
    }

    public final int hashCode() {
        return this.f8738a.hashCode();
    }

    public final String toString() {
        return "\n" + C2160e.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f8738a + "}\n";
    }
}
