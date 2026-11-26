package p123p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.emoji2.text.C0241u;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import p001a0.C0001a;
import p014b4.C0508c;
import p015b5.C0529j;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p043f2.ViewTreeObserverOnPreDrawListenerC0822f;
import p068i3.C1006a;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p178x3.AbstractC2156a;
import p178x3.C2160e;
import p185y4.AbstractC2207a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.r */
/* loaded from: classes.dex */
public abstract class AbstractC1628r {

    /* renamed from: C */
    public static final C1006a f7084C = AbstractC2156a.f8732c;

    /* renamed from: D */
    public static final int f7085D = R.attr.motionDurationLong2;

    /* renamed from: E */
    public static final int f7086E = R.attr.motionEasingEmphasizedInterpolator;

    /* renamed from: F */
    public static final int f7087F = R.attr.motionDurationMedium1;

    /* renamed from: G */
    public static final int f7088G = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* renamed from: H */
    public static final int[] f7089H = {android.R.attr.state_pressed, android.R.attr.state_enabled};

    /* renamed from: I */
    public static final int[] f7090I = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};

    /* renamed from: J */
    public static final int[] f7091J = {android.R.attr.state_focused, android.R.attr.state_enabled};

    /* renamed from: K */
    public static final int[] f7092K = {android.R.attr.state_hovered, android.R.attr.state_enabled};

    /* renamed from: L */
    public static final int[] f7093L = {android.R.attr.state_enabled};

    /* renamed from: M */
    public static final int[] f7094M = new int[0];

    /* renamed from: B */
    public ViewTreeObserverOnPreDrawListenerC0822f f7096B;

    /* renamed from: a */
    public C0535p f7097a;

    /* renamed from: b */
    public C0529j f7098b;

    /* renamed from: c */
    public Drawable f7099c;

    /* renamed from: d */
    public C1614d f7100d;

    /* renamed from: e */
    public LayerDrawable f7101e;

    /* renamed from: f */
    public boolean f7102f;

    /* renamed from: h */
    public float f7104h;

    /* renamed from: i */
    public float f7105i;

    /* renamed from: j */
    public float f7106j;

    /* renamed from: k */
    public int f7107k;

    /* renamed from: l */
    public Animator f7108l;

    /* renamed from: m */
    public C2160e f7109m;

    /* renamed from: n */
    public C2160e f7110n;

    /* renamed from: o */
    public float f7111o;

    /* renamed from: q */
    public int f7113q;

    /* renamed from: s */
    public ArrayList f7115s;

    /* renamed from: t */
    public ArrayList f7116t;

    /* renamed from: u */
    public ArrayList f7117u;

    /* renamed from: v */
    public final FloatingActionButton f7118v;

    /* renamed from: w */
    public final C0001a f7119w;

    /* renamed from: g */
    public boolean f7103g = true;

    /* renamed from: p */
    public float f7112p = 1.0f;

    /* renamed from: r */
    public int f7114r = 0;

    /* renamed from: x */
    public final Rect f7120x = new Rect();

    /* renamed from: y */
    public final RectF f7121y = new RectF();

    /* renamed from: z */
    public final RectF f7122z = new RectF();

    /* renamed from: A */
    public final Matrix f7095A = new Matrix();

    public AbstractC1628r(FloatingActionButton floatingActionButton, C0001a c0001a) {
        this.f7118v = floatingActionButton;
        this.f7119w = c0001a;
        C0241u c0241u = new C0241u(10);
        C1630t c1630t = (C1630t) this;
        c0241u.m876l(f7089H, m3846d(new C1626p(c1630t, 1)));
        c0241u.m876l(f7090I, m3846d(new C1626p(c1630t, 0)));
        c0241u.m876l(f7091J, m3846d(new C1626p(c1630t, 0)));
        c0241u.m876l(f7092K, m3846d(new C1626p(c1630t, 0)));
        c0241u.m876l(f7093L, m3846d(new C1626p(c1630t, 2)));
        c0241u.m876l(f7094M, m3846d(new C1625o(c1630t)));
        this.f7111o = floatingActionButton.getRotation();
    }

    /* renamed from: d */
    public static ValueAnimator m3846d(AbstractC1627q abstractC1627q) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f7084C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(abstractC1627q);
        valueAnimator.addUpdateListener(abstractC1627q);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: a */
    public final void m3847a(float f7, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f7118v.getDrawable();
        if (drawable == null || this.f7113q == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF = this.f7121y;
        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        float f8 = this.f7113q;
        RectF rectF2 = this.f7122z;
        rectF2.set(0.0f, 0.0f, f8, f8);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f9 = this.f7113q / 2.0f;
        matrix.postScale(f7, f7, f9, f9);
    }

    /* renamed from: b */
    public final AnimatorSet m3848b(C2160e c2160e, float f7, float f8, float f9) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f7};
        FloatingActionButton floatingActionButton = this.f7118v;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        c2160e.m4812f("opacity").m4815a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f8);
        c2160e.m4812f("scale").m4815a(objectAnimatorOfFloat2);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 == 26) {
            C1624n c1624n = new C1624n();
            c1624n.f7077b = new FloatEvaluator();
            objectAnimatorOfFloat2.setEvaluator(c1624n);
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f8);
        c2160e.m4812f("scale").m4815a(objectAnimatorOfFloat3);
        if (i7 == 26) {
            C1624n c1624n2 = new C1624n();
            c1624n2.f7077b = new FloatEvaluator();
            objectAnimatorOfFloat3.setEvaluator(c1624n2);
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f7095A;
        m3847a(f9, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new C1611a(), new C1622l(this), new Matrix(matrix));
        c2160e.m4812f("iconScale").m4815a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC1593j.m3765Y(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: c */
    public final AnimatorSet m3849c(float f7, float f8, float f9, int i7, int i8) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f7118v;
        valueAnimatorOfFloat.addUpdateListener(new C1623m(this, floatingActionButton.getAlpha(), f7, floatingActionButton.getScaleX(), f8, floatingActionButton.getScaleY(), this.f7112p, f9, new Matrix(this.f7095A)));
        arrayList.add(valueAnimatorOfFloat);
        AbstractC1593j.m3765Y(animatorSet, arrayList);
        animatorSet.setDuration(AbstractC1593j.m3771e0(floatingActionButton.getContext(), i7, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(AbstractC1593j.m3772f0(floatingActionButton.getContext(), i8, AbstractC2156a.f8731b));
        return animatorSet;
    }

    /* renamed from: e */
    public abstract float mo3850e();

    /* renamed from: f */
    public void mo3851f(Rect rect) {
        int iMax = this.f7102f ? Math.max((this.f7107k - this.f7118v.getSizeDimension()) / 2, 0) : 0;
        int iMax2 = Math.max(iMax, (int) Math.ceil(this.f7103g ? mo3850e() + this.f7106j : 0.0f));
        int iMax3 = Math.max(iMax, (int) Math.ceil(r0 * 1.5f));
        rect.set(iMax2, iMax3, iMax2, iMax3);
    }

    /* renamed from: g */
    public abstract void mo3852g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i7);

    /* renamed from: h */
    public abstract void mo3853h();

    /* renamed from: i */
    public abstract void mo3854i();

    /* renamed from: j */
    public abstract void mo3855j(int[] iArr);

    /* renamed from: k */
    public abstract void mo3856k(float f7, float f8, float f9);

    /* renamed from: l */
    public final void m3857l() {
        ArrayList arrayList = this.f7117u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                C1620j c1620j = (C1620j) obj;
                C0508c c0508c = c1620j.f7057a;
                FloatingActionButton floatingActionButton = c1620j.f7058b;
                c0508c.getClass();
                BottomAppBar bottomAppBar = c0508c.f2865c;
                bottomAppBar.f3154a0.m1759n((floatingActionButton.getVisibility() == 0 && bottomAppBar.f3159f0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    /* renamed from: m */
    public final void m3858m() {
        ArrayList arrayList = this.f7117u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                C1620j c1620j = (C1620j) obj;
                C0508c c0508c = c1620j.f7057a;
                FloatingActionButton floatingActionButton = c1620j.f7058b;
                c0508c.getClass();
                BottomAppBar bottomAppBar = c0508c.f2865c;
                int i8 = bottomAppBar.f3159f0;
                C0529j c0529j = bottomAppBar.f3154a0;
                if (i8 == 1) {
                    float translationX = floatingActionButton.getTranslationX();
                    if (bottomAppBar.getTopEdgeTreatment().f2883i != translationX) {
                        bottomAppBar.getTopEdgeTreatment().f2883i = translationX;
                        c0529j.invalidateSelf();
                    }
                    float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                    if (bottomAppBar.getTopEdgeTreatment().f2882h != fMax) {
                        bottomAppBar.getTopEdgeTreatment().m1733p(fMax);
                        c0529j.invalidateSelf();
                    }
                    c0529j.m1759n(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
                }
            }
        }
    }

    /* renamed from: n */
    public void mo3859n(ColorStateList colorStateList) {
        Drawable drawable = this.f7099c;
        if (drawable != null) {
            AbstractC1428b.m3424h(drawable, AbstractC2207a.m4884c(colorStateList));
        }
    }

    /* renamed from: o */
    public final void m3860o(C0535p c0535p) {
        this.f7097a = c0535p;
        C0529j c0529j = this.f7098b;
        if (c0529j != null) {
            c0529j.setShapeAppearanceModel(c0535p);
        }
        Object obj = this.f7099c;
        if (obj instanceof InterfaceC0516a0) {
            ((InterfaceC0516a0) obj).setShapeAppearanceModel(c0535p);
        }
        C1614d c1614d = this.f7100d;
        if (c1614d != null) {
            c1614d.f7047o = c0535p;
            c1614d.invalidateSelf();
        }
    }

    /* renamed from: p */
    public abstract boolean mo3861p();

    /* renamed from: q */
    public abstract void mo3862q();

    /* renamed from: r */
    public final void m3863r() {
        Rect rect = this.f7120x;
        mo3851f(rect);
        AbstractC1593j.m3777k("Didn't initialize content background", this.f7101e);
        boolean zMo3861p = mo3861p();
        C0001a c0001a = this.f7119w;
        if (zMo3861p) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f7101e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f7101e;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                c0001a.getClass();
            }
        }
        int i7 = rect.left;
        int i8 = rect.top;
        int i9 = rect.right;
        int i10 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) c0001a.f9d;
        floatingActionButton.f3500n.set(i7, i8, i9, i10);
        int i11 = floatingActionButton.f3497k;
        floatingActionButton.setPadding(i7 + i11, i8 + i11, i9 + i11, i10 + i11);
    }
}
