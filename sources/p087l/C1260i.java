package p087l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p080k.C1141b;
import p098m2.AbstractC1428b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.i */
/* loaded from: classes.dex */
public final class C1260i extends AppCompatImageView implements InterfaceC1275l {

    /* renamed from: f */
    public final /* synthetic */ C1270k f6271f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1260i(C1270k c1270k, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f6271f = c1270k;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC0836a.m2483c0(this, getContentDescription());
        setOnTouchListener(new C1141b(this, this, 1));
    }

    @Override // p087l.InterfaceC1275l
    /* renamed from: a */
    public final boolean mo182a() {
        return false;
    }

    @Override // p087l.InterfaceC1275l
    /* renamed from: c */
    public final boolean mo184c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f6271f.m3190n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i7, int i8, int i9, int i10) {
        boolean frame = super.setFrame(i7, i8, i9, i10);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC1428b.m3422f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
