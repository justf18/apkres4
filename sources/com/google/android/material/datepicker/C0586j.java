package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.sekolah.cbt.R;
import p151t2.C1868c;
import p158u2.C1993m;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes.dex */
public final class C0586j extends C1868c {

    /* renamed from: f */
    public final /* synthetic */ int f3393f;

    /* renamed from: g */
    public final /* synthetic */ Object f3394g;

    public /* synthetic */ C0586j(int i7, Object obj) {
        this.f3393f = i7;
        this.f3394g = obj;
    }

    @Override // p151t2.C1868c
    /* renamed from: g */
    public void mo1280g(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f3393f) {
            case 3:
                super.mo1280g(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f3394g).f3527f);
                break;
            case 4:
            default:
                super.mo1280g(view, accessibilityEvent);
                break;
            case 5:
                super.mo1280g(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                accessibilityEvent.setScrollable(false);
                accessibilityEvent.getEventType();
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public void mo1281h(View view, C1994n c1994n) {
        int i7;
        int i8 = this.f3393f;
        Object obj = this.f3394g;
        View.AccessibilityDelegate accessibilityDelegate = this.f7796c;
        switch (i8) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                C0589m c0589m = (C0589m) obj;
                c1994n.m4544m(c0589m.f3410e0.getVisibility() == 0 ? c0589m.m1001u().getResources().getString(R.string.mtrl_picker_toggle_to_year_selection) : c0589m.m1001u().getResources().getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            case 1:
            default:
                super.mo1281h(view, c1994n);
                break;
            case 2:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i9 = MaterialButtonToggleGroup.f3272m;
                if (view instanceof MaterialButton) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < materialButtonToggleGroup.getChildCount(); i11++) {
                        if (materialButtonToggleGroup.getChildAt(i11) == view) {
                            i7 = i10;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i11) instanceof MaterialButton) && materialButtonToggleGroup.m1890c(i11)) {
                                i10++;
                            }
                        }
                    }
                    i7 = -1;
                } else {
                    i7 = -1;
                }
                c1994n.m4542k(C1993m.m4531a(0, 1, i7, 1, false, ((MaterialButton) view).f3269q));
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo.setCheckable(checkableImageButton.f3528g);
                accessibilityNodeInfo.setChecked(checkableImageButton.f3527f);
                break;
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c1994n.f7995a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCheckable(((NavigationMenuItemView) obj).f3553z);
                break;
            case 5:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
                c1994n.m4540i(ViewPager.class.getName());
                c1994n.m4545n(false);
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: i */
    public void mo1282i(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f3393f) {
            case 1:
                super.mo1282i(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.f3394g;
                    int i7 = BottomSheetDragHandleView.f3246o;
                    bottomSheetDragHandleView.m1881b();
                    break;
                }
                break;
            default:
                super.mo1282i(view, accessibilityEvent);
                break;
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: k */
    public boolean mo1284k(View view, int i7, Bundle bundle) {
        switch (this.f3393f) {
            case 5:
                ViewPager viewPager = (ViewPager) this.f3394g;
                if (super.mo1284k(view, i7, bundle)) {
                    return true;
                }
                if (i7 == 4096 || i7 == 8192) {
                    viewPager.getClass();
                }
                return false;
            default:
                return super.mo1284k(view, i7, bundle);
        }
    }
}
