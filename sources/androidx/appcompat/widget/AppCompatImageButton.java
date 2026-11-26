package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.recyclerview.widget.C0343b;
import com.sekolah.cbt.R;
import p010b0.C0409a;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1224a3;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {

    /* renamed from: c */
    public final C0343b f331c;

    /* renamed from: d */
    public final C0409a f332d;

    /* renamed from: e */
    public boolean f333e;

    public AppCompatImageButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C0409a c0409a = this.f332d;
        if (c0409a != null) {
            c0409a.m1417a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1224a3 c1224a3;
        C0409a c0409a = this.f332d;
        if (c0409a == null || (c1224a3 = (C1224a3) c0409a.f2316c) == null) {
            return null;
        }
        return c1224a3.f6204a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1224a3 c1224a3;
        C0409a c0409a = this.f332d;
        if (c0409a == null || (c1224a3 = (C1224a3) c0409a.f2316c) == null) {
            return null;
        }
        return c1224a3.f6205b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f332d.f2315b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0409a c0409a = this.f332d;
        if (c0409a != null) {
            c0409a.m1417a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0409a c0409a = this.f332d;
        if (c0409a != null && drawable != null && !this.f333e) {
            c0409a.f2314a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0409a != null) {
            c0409a.m1417a();
            if (this.f333e) {
                return;
            }
            ImageView imageView = (ImageView) c0409a.f2315b;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0409a.f2314a);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i7) {
        super.setImageLevel(i7);
        this.f333e = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        this.f332d.m1422g(i7);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0409a c0409a = this.f332d;
        if (c0409a != null) {
            c0409a.m1417a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f331c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0409a c0409a = this.f332d;
        if (c0409a != null) {
            if (((C1224a3) c0409a.f2316c) == null) {
                c0409a.f2316c = new C1224a3();
            }
            C1224a3 c1224a3 = (C1224a3) c0409a.f2316c;
            c1224a3.f6204a = colorStateList;
            c1224a3.f6207d = true;
            c0409a.m1417a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0409a c0409a = this.f332d;
        if (c0409a != null) {
            if (((C1224a3) c0409a.f2316c) == null) {
                c0409a.f2316c = new C1224a3();
            }
            C1224a3 c1224a3 = (C1224a3) c0409a.f2316c;
            c1224a3.f6205b = mode;
            c1224a3.f6206c = true;
            c0409a.m1417a();
        }
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        this.f333e = false;
        AbstractC1337y2.m3270a(this, getContext());
        C0343b c0343b = new C0343b(this);
        this.f331c = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C0409a c0409a = new C0409a(this);
        this.f332d = c0409a;
        c0409a.m1420e(attributeSet, i7);
    }
}
