package p137r3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p005a4.C0047a;
import p048g.AbstractC0836a;
import p098m2.AbstractC1427a;
import p098m2.AbstractC1428b;
import p123p4.C1613c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.e */
/* loaded from: classes.dex */
public final class C1749e extends AbstractC1750f implements Animatable {

    /* renamed from: e */
    public final Context f7466e;

    /* renamed from: f */
    public C0047a f7467f = null;

    /* renamed from: g */
    public ArrayList f7468g = null;

    /* renamed from: h */
    public final C1747c f7469h = new C1747c(this);

    /* renamed from: d */
    public final C1748d f7465d = new C1748d();

    public C1749e(Context context, int i7) {
        this.f7466e = context;
    }

    @Override // p137r3.AbstractC1750f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1428b.m3417a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            return AbstractC1428b.m3418b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C1748d c1748d = this.f7465d;
        c1748d.f7461a.draw(canvas);
        if (c1748d.f7462b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f7470c;
        return drawable != null ? AbstractC1427a.m3412a(drawable) : this.f7465d.f7461a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f7465d.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f7470c;
        return drawable != null ? AbstractC1428b.m3419c(drawable) : this.f7465d.f7461a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f7470c != null) {
            return new C1613c(this.f7470c.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f7465d.f7461a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f7465d.f7461a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.getOpacity() : this.f7465d.f7461a.getOpacity();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        if (r3.f7462b != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
    
        r3.f7462b = new android.animation.AnimatorSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
    
        r3.f7462b.playTogether(r3.f7463c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
    
        return;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void inflate(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            r8 = this;
            android.graphics.drawable.Drawable r0 = r8.f7470c
            if (r0 == 0) goto L8
            p098m2.AbstractC1428b.m3420d(r0, r9, r10, r11, r12)
            return
        L8:
            int r0 = r10.getEventType()
            int r1 = r10.getDepth()
            r2 = 1
            int r1 = r1 + r2
        L12:
            r3.d r3 = r8.f7465d
            if (r0 == r2) goto Lc8
            int r4 = r10.getDepth()
            if (r4 >= r1) goto L1f
            r4 = 3
            if (r0 == r4) goto Lc8
        L1f:
            r4 = 2
            if (r0 != r4) goto Lc2
            java.lang.String r0 = r10.getName()
            java.lang.String r4 = "animated-vector"
            boolean r4 = r4.equals(r0)
            r5 = 0
            if (r4 == 0) goto L68
            int[] r0 = p137r3.AbstractC1745a.f7457e
            android.content.res.TypedArray r0 = p083k2.AbstractC1181b.m3072f(r9, r12, r11, r0)
            int r4 = r0.getResourceId(r5, r5)
            if (r4 == 0) goto L64
            r3.o r6 = new r3.o
            r6.<init>()
            java.lang.ThreadLocal r7 = p083k2.AbstractC1193n.f6127a
            android.graphics.drawable.Drawable r4 = p083k2.AbstractC1188i.m3083a(r9, r4, r12)
            r6.f7470c = r4
            r3.n r4 = new r3.n
            android.graphics.drawable.Drawable r7 = r6.f7470c
            android.graphics.drawable.Drawable$ConstantState r7 = r7.getConstantState()
            r4.<init>(r7)
            r6.f7530h = r5
            r3.c r4 = r8.f7469h
            r6.setCallback(r4)
            r3.o r4 = r3.f7461a
            if (r4 == 0) goto L62
            r5 = 0
            r4.setCallback(r5)
        L62:
            r3.f7461a = r6
        L64:
            r0.recycle()
            goto Lc2
        L68:
            java.lang.String r4 = "target"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lc2
            int[] r0 = p137r3.AbstractC1745a.f7458f
            android.content.res.TypedArray r0 = r9.obtainAttributes(r11, r0)
            java.lang.String r4 = r0.getString(r5)
            int r6 = r0.getResourceId(r2, r5)
            if (r6 == 0) goto Lbf
            android.content.Context r7 = r8.f7466e
            if (r7 == 0) goto Lb4
            android.animation.Animator r6 = android.animation.AnimatorInflater.loadAnimator(r7, r6)
            r3.o r7 = r3.f7461a
            r3.m r7 = r7.f7526d
            r3.l r7 = r7.f7513b
            q.f r7 = r7.f7511o
            java.lang.Object r7 = r7.get(r4)
            r6.setTarget(r7)
            java.util.ArrayList r7 = r3.f7463c
            if (r7 != 0) goto La9
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r3.f7463c = r7
            q.f r7 = new q.f
            r7.<init>(r5)
            r3.f7464d = r7
        La9:
            java.util.ArrayList r5 = r3.f7463c
            r5.add(r6)
            q.f r3 = r3.f7464d
            r3.put(r6, r4)
            goto Lbf
        Lb4:
            r0.recycle()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Context can't be null when inflating animators"
            r9.<init>(r10)
            throw r9
        Lbf:
            r0.recycle()
        Lc2:
            int r0 = r10.next()
            goto L12
        Lc8:
            android.animation.AnimatorSet r9 = r3.f7462b
            if (r9 != 0) goto Ld3
            android.animation.AnimatorSet r9 = new android.animation.AnimatorSet
            r9.<init>()
            r3.f7462b = r9
        Ld3:
            android.animation.AnimatorSet r9 = r3.f7462b
            java.util.ArrayList r10 = r3.f7463c
            r9.playTogether(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p137r3.C1749e.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f7470c;
        return drawable != null ? AbstractC1427a.m3415d(drawable) : this.f7465d.f7461a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f7470c;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f7465d.f7462b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.isStateful() : this.f7465d.f7461a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f7465d.f7461a.setBounds(rect);
        }
    }

    @Override // p137r3.AbstractC1750f, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.setLevel(i7) : this.f7465d.f7461a.setLevel(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.setState(iArr) : this.f7465d.f7461a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.setAlpha(i7);
        } else {
            this.f7465d.f7461a.setAlpha(i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z6) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1427a.m3416e(drawable, z6);
        } else {
            this.f7465d.f7461a.setAutoMirrored(z6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f7465d.f7461a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC0836a.m2481b0(drawable, i7);
        } else {
            this.f7465d.f7461a.setTint(i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1428b.m3424h(drawable, colorStateList);
        } else {
            this.f7465d.f7461a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1428b.m3425i(drawable, mode);
        } else {
            this.f7465d.f7461a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z6, boolean z7) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            return drawable.setVisible(z6, z7);
        }
        this.f7465d.f7461a.setVisible(z6, z7);
        return super.setVisible(z6, z7);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C1748d c1748d = this.f7465d;
        if (c1748d.f7462b.isStarted()) {
            return;
        }
        c1748d.f7462b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f7465d.f7462b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, Resources.NotFoundException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
