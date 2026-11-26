package p078j5;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.sekolah.cbt.R;
import p087l.AbstractC1309r3;
import p191z3.C2304a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j5.a */
/* loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC1133a implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f5886a;

    /* renamed from: b */
    public final /* synthetic */ Object f5887b;

    public /* synthetic */ ViewOnLayoutChangeListenerC1133a(int i7, Object obj) {
        this.f5886a = i7;
        this.f5887b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        C2304a c2304a;
        switch (this.f5886a) {
            case 0:
                C1134b c1134b = (C1134b) this.f5887b;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                c1134b.f5899L = iArr[0];
                view.getWindowVisibleDisplayFrame(c1134b.f5893F);
                break;
            case 1:
                SearchView searchView = (SearchView) this.f5887b;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.f436r;
                View view2 = searchView.f444z;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.f438t.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean zM3219a = AbstractC1309r3.m3219a(searchView);
                    int dimensionPixelSize = searchView.f419O ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    searchAutoComplete.setDropDownHorizontalOffset(zM3219a ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    break;
                }
                break;
            default:
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f5887b;
                ImageView imageView = navigationBarItemView.f3601p;
                if (imageView.getVisibility() == 0 && (c2304a = navigationBarItemView.f3587H) != null) {
                    Rect rect2 = new Rect();
                    imageView.getDrawingRect(rect2);
                    c2304a.setBounds(rect2);
                    c2304a.m5080i(imageView, null);
                    break;
                }
                break;
        }
    }
}
