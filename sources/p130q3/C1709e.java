package p130q3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;
import p087l.C1329w2;
import p091l3.C1372i;
import p121p1.AbstractC1593j;
import p123p4.C1611a;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.e */
/* loaded from: classes.dex */
public final class C1709e extends AbstractC1714j {

    /* renamed from: A */
    public static final C1329w2 f7344A;

    /* renamed from: B */
    public static final C1329w2 f7345B;

    /* renamed from: C */
    public static final C1329w2 f7346C;

    /* renamed from: D */
    public static final C1329w2 f7347D;

    /* renamed from: y */
    public static final String[] f7348y = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: z */
    public static final C1329w2 f7349z;

    static {
        new C1611a(PointF.class, "boundsOrigin").f7024b = new Rect();
        f7349z = new C1329w2(PointF.class, "topLeft", 5);
        f7344A = new C1329w2(PointF.class, "bottomRight", 6);
        f7345B = new C1329w2(PointF.class, "bottomRight", 7);
        f7346C = new C1329w2(PointF.class, "topLeft", 8);
        f7347D = new C1329w2(PointF.class, "position", 9);
    }

    /* renamed from: F */
    public static void m3994F(C1720p c1720p) {
        View view = c1720p.f7392b;
        HashMap map = c1720p.f7391a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4316c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: c */
    public final void mo3979c(C1720p c1720p) {
        m3994F(c1720p);
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: f */
    public final void mo3981f(C1720p c1720p) {
        m3994F(c1720p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p130q3.AbstractC1714j
    /* renamed from: j */
    public final Animator mo3995j(ViewGroup viewGroup, C1720p c1720p, C1720p c1720p2) {
        int i7;
        C1709e c1709e;
        ObjectAnimator objectAnimatorOfObject;
        if (c1720p != null) {
            HashMap map = c1720p.f7391a;
            if (c1720p2 != null) {
                HashMap map2 = c1720p2.f7391a;
                ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = c1720p2.f7392b;
                    Rect rect = (Rect) map.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
                    int i8 = rect.left;
                    int i9 = rect2.left;
                    int i10 = rect.top;
                    int i11 = rect2.top;
                    int i12 = rect.right;
                    int i13 = rect2.right;
                    int i14 = rect.bottom;
                    int i15 = rect2.bottom;
                    int i16 = i12 - i8;
                    int i17 = i14 - i10;
                    int i18 = i13 - i9;
                    int i19 = i15 - i11;
                    Rect rect3 = (Rect) map.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
                    if ((i16 == 0 || i17 == 0) && (i18 == 0 || i19 == 0)) {
                        i7 = 0;
                    } else {
                        i7 = (i8 == i9 && i10 == i11) ? 0 : 1;
                        if (i12 != i13 || i14 != i15) {
                            i7++;
                        }
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i7++;
                    }
                    int i20 = i7;
                    if (i20 > 0) {
                        AbstractC1721q.m4017a(view, i8, i10, i12, i14);
                        if (i20 != 2) {
                            c1709e = this;
                            if (i8 == i9 && i10 == i11) {
                                c1709e.f7380u.getClass();
                                objectAnimatorOfObject = ObjectAnimator.ofObject(view, f7345B, (TypeConverter) null, C1372i.m3380f(i12, i14, i13, i15));
                            } else {
                                c1709e.f7380u.getClass();
                                objectAnimatorOfObject = ObjectAnimator.ofObject(view, f7346C, (TypeConverter) null, C1372i.m3380f(i8, i10, i9, i11));
                            }
                        } else if (i16 == i18 && i17 == i19) {
                            c1709e = this;
                            c1709e.f7380u.getClass();
                            objectAnimatorOfObject = ObjectAnimator.ofObject(view, f7347D, (TypeConverter) null, C1372i.m3380f(i8, i10, i9, i11));
                        } else {
                            c1709e = this;
                            C1708d c1708d = new C1708d();
                            c1708d.f7341e = view;
                            c1709e.f7380u.getClass();
                            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(c1708d, f7349z, (TypeConverter) null, C1372i.m3380f(i8, i10, i9, i11));
                            c1709e.f7380u.getClass();
                            ObjectAnimator objectAnimatorOfObject3 = ObjectAnimator.ofObject(c1708d, f7344A, (TypeConverter) null, C1372i.m3380f(i12, i14, i13, i15));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfObject2, objectAnimatorOfObject3);
                            animatorSet.addListener(new C1706b(c1708d));
                            objectAnimatorOfObject = animatorSet;
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            AbstractC1593j.m3784p0(viewGroup4, true);
                            c1709e.m4006a(new C1707c(viewGroup4));
                        }
                        return objectAnimatorOfObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // p130q3.AbstractC1714j
    /* renamed from: o */
    public final String[] mo3996o() {
        return f7348y;
    }
}
