package p184y3;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y3.k */
/* loaded from: classes.dex */
public abstract class AbstractC2206k {

    /* renamed from: a */
    public static final int[] f9078a = {R.attr.stateListAnimator};

    /* renamed from: a */
    public static void m4881a(AppBarLayout appBarLayout, float f7) {
        int integer = appBarLayout.getResources().getInteger(com.sekolah.cbt.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j7 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.sekolah.cbt.R.attr.state_liftable, -2130904047}, ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(j7));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(appBarLayout, "elevation", f7).setDuration(j7));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(0L));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }
}
