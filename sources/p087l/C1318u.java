package p087l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.compose.p008ui.platform.C0175q;
import androidx.fragment.app.C0277p;
import com.sekolah.cbt.R;
import java.io.Serializable;
import p011b1.AbstractC0430g0;
import p012b2.C0482g0;
import p075j2.AbstractC1121d;
import p081k0.AbstractC1173c;
import p090l2.AbstractC1351a;
import p101m5.AbstractC1445k;
import p104n0.C1493g;
import p104n0.C1494h;
import p104n0.EnumC1492f;
import p104n0.InterfaceC1488b;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.u */
/* loaded from: classes.dex */
public final class C1318u implements InterfaceC1488b {

    /* renamed from: a */
    public final Object f6438a;

    /* renamed from: b */
    public final Object f6439b;

    /* renamed from: c */
    public final Object f6440c;

    /* renamed from: d */
    public final Object f6441d;

    /* renamed from: e */
    public Serializable f6442e;

    /* renamed from: f */
    public Object f6443f;

    public C1318u(C0175q c0175q) {
        C1493g c1493g = new C1493g();
        c1493g.f6811q = EnumC1492f.f6807e;
        this.f6438a = c1493g;
        this.f6439b = new C0482g0(c0175q);
        this.f6440c = new C1494h();
        this.f6441d = new AbstractC0430g0() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
            @Override // p011b1.AbstractC0430g0
            /* renamed from: d */
            public final AbstractC1173c mo274d() {
                return (C1493g) this.f556a.f6438a;
            }

            @Override // p011b1.AbstractC0430g0
            /* renamed from: e */
            public final /* bridge */ /* synthetic */ void mo275e(AbstractC1173c abstractC1173c) {
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            public final int hashCode() {
                return ((C1493g) this.f556a.f6438a).hashCode();
            }
        };
    }

    /* renamed from: a */
    public static boolean m3239a(int[] iArr, int i7) {
        for (int i8 : iArr) {
            if (i8 == i7) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static ColorStateList m3240c(Context context, int i7) {
        int iM3272c = AbstractC1337y2.m3272c(context, R.attr.colorControlHighlight);
        int iM3271b = AbstractC1337y2.m3271b(context, R.attr.colorButtonNormal);
        int[] iArr = AbstractC1337y2.f6481b;
        int[] iArr2 = AbstractC1337y2.f6483d;
        int iM3327c = AbstractC1351a.m3327c(iM3272c, i7);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC1337y2.f6482c, AbstractC1337y2.f6485f}, new int[]{iM3271b, iM3327c, AbstractC1351a.m3327c(iM3272c, i7), i7});
    }

    /* renamed from: d */
    public static LayerDrawable m3241d(C1253g2 c1253g2, Context context, int i7) throws Resources.NotFoundException {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i7);
        Drawable drawableM3177c = c1253g2.m3177c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableM3177c2 = c1253g2.m3177c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableM3177c instanceof BitmapDrawable) && drawableM3177c.getIntrinsicWidth() == dimensionPixelSize && drawableM3177c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableM3177c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableM3177c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM3177c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableM3177c2 instanceof BitmapDrawable) && drawableM3177c2.getIntrinsicWidth() == dimensionPixelSize && drawableM3177c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableM3177c2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableM3177c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM3177c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    /* renamed from: g */
    public static void m3242g(Drawable drawable, int i7, PorterDuff.Mode mode) {
        int[] iArr = AbstractC1257h1.f6268a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C1322v.f6450b;
        }
        drawableMutate.setColorFilter(C1322v.m3249c(i7, mode));
    }

    /* renamed from: b */
    public void m3243b(boolean z6, boolean z7) {
        EnumC1492f enumC1492f;
        int iM4899f;
        C1493g c1493g = (C1493g) this.f6438a;
        C1494h c1494h = (C1494h) this.f6440c;
        try {
            if (c1494h.f6814c) {
                C1494h.m3591a(c1494h);
            }
            c1494h.f6814c = true;
            if (!z6 && ((iM4899f = AbstractC2233g0.m4899f(AbstractC1445k.m3485D(c1493g))) == 1 || iM4899f == 2 || iM4899f == 3)) {
                C1494h.m3592b(c1494h);
                return;
            }
            EnumC1492f enumC1492fM3587m = c1493g.m3587m();
            if (AbstractC1445k.m3516o(c1493g, z6, z7)) {
                int iOrdinal = enumC1492fM3587m.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                    enumC1492f = EnumC1492f.f6805c;
                } else {
                    if (iOrdinal != 3) {
                        throw new C0277p();
                    }
                    enumC1492f = EnumC1492f.f6807e;
                }
                c1493g.m3590p(enumC1492f);
            }
            C1494h.m3592b(c1494h);
        } catch (Throwable th) {
            C1494h.m3592b(c1494h);
            throw th;
        }
    }

    /* renamed from: e */
    public ColorStateList m3244e(Context context, int i7) {
        if (i7 == R.drawable.abc_edit_text_material) {
            return AbstractC1121d.m2981c(context, R.color.abc_tint_edittext);
        }
        if (i7 == R.drawable.abc_switch_track_mtrl_alpha) {
            return AbstractC1121d.m2981c(context, R.color.abc_tint_switch_track);
        }
        if (i7 != R.drawable.abc_switch_thumb_material) {
            if (i7 == R.drawable.abc_btn_default_mtrl_shape) {
                return m3240c(context, AbstractC1337y2.m3272c(context, R.attr.colorButtonNormal));
            }
            if (i7 == R.drawable.abc_btn_borderless_material) {
                return m3240c(context, 0);
            }
            if (i7 == R.drawable.abc_btn_colored_material) {
                return m3240c(context, AbstractC1337y2.m3272c(context, R.attr.colorAccent));
            }
            if (i7 == R.drawable.abc_spinner_mtrl_am_alpha || i7 == R.drawable.abc_spinner_textfield_background_material) {
                return AbstractC1121d.m2981c(context, R.color.abc_tint_spinner);
            }
            if (m3239a((int[]) this.f6439b, i7)) {
                return AbstractC1337y2.m3273d(context, R.attr.colorControlNormal);
            }
            if (m3239a((int[]) this.f6442e, i7)) {
                return AbstractC1121d.m2981c(context, R.color.abc_tint_default);
            }
            if (m3239a((int[]) this.f6443f, i7)) {
                return AbstractC1121d.m2981c(context, R.color.abc_tint_btn_checkable);
            }
            if (i7 == R.drawable.abc_seekbar_thumb_material) {
                return AbstractC1121d.m2981c(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListM3273d = AbstractC1337y2.m3273d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListM3273d == null || !colorStateListM3273d.isStateful()) {
            iArr[0] = AbstractC1337y2.f6481b;
            iArr2[0] = AbstractC1337y2.m3271b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = AbstractC1337y2.f6484e;
            iArr2[1] = AbstractC1337y2.m3272c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC1337y2.f6485f;
            iArr2[2] = AbstractC1337y2.m3272c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = AbstractC1337y2.f6481b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListM3273d.getColorForState(iArr3, 0);
            iArr[1] = AbstractC1337y2.f6484e;
            iArr2[1] = AbstractC1337y2.m3272c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC1337y2.f6485f;
            iArr2[2] = colorStateListM3273d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x00d3, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0132, code lost:
    
        throw new androidx.fragment.app.C0277p();
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m3245f(int r19) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p087l.C1318u.m3245f(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [int[], java.io.Serializable] */
    public C1318u() {
        this.f6438a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.f6439b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f6440c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.f6441d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f6442e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f6443f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }
}
