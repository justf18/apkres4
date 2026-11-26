package p137r3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.m */
/* loaded from: classes.dex */
public final class C1757m extends Drawable.ConstantState {

    /* renamed from: a */
    public int f7512a;

    /* renamed from: b */
    public C1756l f7513b;

    /* renamed from: c */
    public ColorStateList f7514c;

    /* renamed from: d */
    public PorterDuff.Mode f7515d;

    /* renamed from: e */
    public boolean f7516e;

    /* renamed from: f */
    public Bitmap f7517f;

    /* renamed from: g */
    public ColorStateList f7518g;

    /* renamed from: h */
    public PorterDuff.Mode f7519h;

    /* renamed from: i */
    public int f7520i;

    /* renamed from: j */
    public boolean f7521j;

    /* renamed from: k */
    public boolean f7522k;

    /* renamed from: l */
    public Paint f7523l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f7512a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C1759o(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C1759o(this);
    }
}
