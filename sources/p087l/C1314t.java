package p087l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.emoji2.text.C0241u;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p098m2.AbstractC1428b;
import p151t2.AbstractC1945z0;
import p177x2.AbstractC2135b;
import p177x2.AbstractC2136c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.t */
/* loaded from: classes.dex */
public final class C1314t {

    /* renamed from: a */
    public ColorStateList f6426a = null;

    /* renamed from: b */
    public PorterDuff.Mode f6427b = null;

    /* renamed from: c */
    public boolean f6428c = false;

    /* renamed from: d */
    public boolean f6429d = false;

    /* renamed from: e */
    public boolean f6430e;

    /* renamed from: f */
    public final TextView f6431f;

    public /* synthetic */ C1314t(TextView textView) {
        this.f6431f = textView;
    }

    /* renamed from: a */
    public void m3235a() {
        CompoundButton compoundButton = (CompoundButton) this.f6431f;
        Drawable drawableM4756a = AbstractC2136c.m4756a(compoundButton);
        if (drawableM4756a != null) {
            if (this.f6428c || this.f6429d) {
                Drawable drawableMutate = drawableM4756a.mutate();
                if (this.f6428c) {
                    AbstractC1428b.m3424h(drawableMutate, this.f6426a);
                }
                if (this.f6429d) {
                    AbstractC1428b.m3425i(drawableMutate, this.f6427b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* renamed from: b */
    public void m3236b() {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) this.f6431f;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f6428c || this.f6429d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f6428c) {
                    AbstractC1428b.m3424h(drawableMutate, this.f6426a);
                }
                if (this.f6429d) {
                    AbstractC1428b.m3425i(drawableMutate, this.f6427b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* renamed from: c */
    public void m3237c(AttributeSet attributeSet, int i7) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f6431f;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC0735a.f4724n;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        AbstractC1945z0.m4473o(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC0836a.m2463H(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC0836a.m2463H(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                AbstractC2135b.m4754c(compoundButton, c0241uM845P.m888z(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC2135b.m4755d(compoundButton, AbstractC1257h1.m3183c(typedArray.getInt(3, -1), null));
            }
            c0241uM845P.m863S();
        } catch (Throwable th) {
            c0241uM845P.m863S();
            throw th;
        }
    }
}
