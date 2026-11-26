package p069i4;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.WeakHashMap;
import p134r.C1732b;
import p138r4.C1760a;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i4.j */
/* loaded from: classes.dex */
public final class ViewGroupOnHierarchyChangeListenerC1017j implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: c */
    public ViewGroup.OnHierarchyChangeListener f5687c;

    /* renamed from: d */
    public final /* synthetic */ ChipGroup f5688d;

    public ViewGroupOnHierarchyChangeListenerC1017j(ChipGroup chipGroup) {
        this.f5688d = chipGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        ChipGroup chipGroup = this.f5688d;
        if (view == chipGroup && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                view2.setId(AbstractC1893i0.m4295a());
            }
            C1760a c1760a = chipGroup.f3359j;
            Chip chip = (Chip) view2;
            c1760a.f7534a.put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                c1760a.m4051a(chip);
            }
            chip.setInternalOnCheckedChangeListener(new C1732b(2, c1760a));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f5687c;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        ChipGroup chipGroup = this.f5688d;
        if (view == chipGroup && (view2 instanceof Chip)) {
            C1760a c1760a = chipGroup.f3359j;
            Chip chip = (Chip) view2;
            c1760a.getClass();
            chip.setInternalOnCheckedChangeListener(null);
            c1760a.f7534a.remove(Integer.valueOf(chip.getId()));
            c1760a.f7535b.remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f5687c;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
