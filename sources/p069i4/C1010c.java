package p069i4;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import okhttp3.HttpUrl;
import p013b3.AbstractC0503b;
import p158u2.C1988h;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i4.c */
/* loaded from: classes.dex */
public final class C1010c extends AbstractC0503b {

    /* renamed from: s */
    public final /* synthetic */ Chip f5623s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1010c(Chip chip, Chip chip2) {
        super(chip2);
        this.f5623s = chip;
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: r */
    public final int mo1701r(float f7, float f8) {
        Rect rect = Chip.f3336z;
        Chip chip = this.f5623s;
        return (chip.m1926d() && chip.getCloseIconTouchBounds().contains(f7, f8)) ? 1 : 0;
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: s */
    public final void mo1702s(ArrayList arrayList) {
        C1012e c1012e;
        arrayList.add(0);
        Rect rect = Chip.f3336z;
        Chip chip = this.f5623s;
        if (!chip.m1926d() || (c1012e = chip.f3337g) == null || !c1012e.f5647N || chip.f3340j == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: w */
    public final boolean mo1706w(int i7, int i8, Bundle bundle) {
        boolean z6 = false;
        if (i8 == 16) {
            Chip chip = this.f5623s;
            if (i7 == 0) {
                return chip.performClick();
            }
            if (i7 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f3340j;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z6 = true;
                }
                if (chip.f3352v) {
                    chip.f3351u.m1696B(1, 1);
                }
            }
        }
        return z6;
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: x */
    public final void mo1707x(C1994n c1994n) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
        Chip chip = this.f5623s;
        C1012e c1012e = chip.f3337g;
        accessibilityNodeInfo.setCheckable(c1012e != null && c1012e.f5653T);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        c1994n.m4540i(chip.getAccessibilityClassName());
        c1994n.m4546o(chip.getText());
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: y */
    public final void mo1708y(int i7, C1994n c1994n) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
        CharSequence charSequence = HttpUrl.FRAGMENT_ENCODE_SET;
        if (i7 != 1) {
            c1994n.m4543l(HttpUrl.FRAGMENT_ENCODE_SET);
            accessibilityNodeInfo.setBoundsInParent(Chip.f3336z);
            return;
        }
        Chip chip = this.f5623s;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            c1994n.m4543l(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            if (!TextUtils.isEmpty(text)) {
                charSequence = text;
            }
            c1994n.m4543l(context.getString(R.string.mtrl_chip_close_icon_content_description, charSequence).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        c1994n.m4534b(C1988h.f7978g);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }

    @Override // p013b3.AbstractC0503b
    /* renamed from: z */
    public final void mo1709z(int i7, boolean z6) {
        if (i7 == 1) {
            Chip chip = this.f5623s;
            chip.f3346p = z6;
            chip.refreshDrawableState();
        }
    }
}
