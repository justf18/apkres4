package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.List;
import p122p2.AbstractC1609l;
import p122p2.AbstractC1610m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.f0 */
/* loaded from: classes.dex */
public abstract class AbstractC0356f0 {
    private final C0359g0 mObservable = new C0359g0();
    private boolean mHasStableIds = false;

    public final void bindViewHolder(AbstractC0354e1 abstractC0354e1, int i7) {
        abstractC0354e1.mPosition = i7;
        if (hasStableIds()) {
            abstractC0354e1.mItemId = getItemId(i7);
        }
        abstractC0354e1.setFlags(1, 519);
        int i8 = AbstractC1610m.f7022a;
        AbstractC1609l.m3835a("RV OnBindView");
        onBindViewHolder(abstractC0354e1, i7, abstractC0354e1.getUnmodifiedPayloads());
        abstractC0354e1.clearPayload();
        ViewGroup.LayoutParams layoutParams = abstractC0354e1.itemView.getLayoutParams();
        if (layoutParams instanceof C0388q0) {
            ((C0388q0) layoutParams).f2139c = true;
        }
        AbstractC1609l.m3836b();
    }

    public final AbstractC0354e1 createViewHolder(ViewGroup viewGroup, int i7) {
        try {
            int i8 = AbstractC1610m.f7022a;
            AbstractC1609l.m3835a("RV CreateView");
            AbstractC0354e1 abstractC0354e1OnCreateViewHolder = onCreateViewHolder(viewGroup, i7);
            if (abstractC0354e1OnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            abstractC0354e1OnCreateViewHolder.mItemViewType = i7;
            AbstractC1609l.m3836b();
            return abstractC0354e1OnCreateViewHolder;
        } catch (Throwable th) {
            int i9 = AbstractC1610m.f7022a;
            AbstractC1609l.m3836b();
            throw th;
        }
    }

    public abstract int getItemCount();

    public long getItemId(int i7) {
        return -1L;
    }

    public int getItemViewType(int i7) {
        return 0;
    }

    public final boolean hasObservers() {
        return this.mObservable.m1287a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.m1288b();
    }

    public final void notifyItemChanged(int i7) {
        this.mObservable.m1290d(i7, 1, null);
    }

    public final void notifyItemInserted(int i7) {
        this.mObservable.m1291e(i7, 1);
    }

    public final void notifyItemMoved(int i7, int i8) {
        this.mObservable.m1289c(i7, i8);
    }

    public final void notifyItemRangeChanged(int i7, int i8) {
        this.mObservable.m1290d(i7, i8, null);
    }

    public final void notifyItemRangeInserted(int i7, int i8) {
        this.mObservable.m1291e(i7, i8);
    }

    public final void notifyItemRangeRemoved(int i7, int i8) {
        this.mObservable.m1292f(i7, i8);
    }

    public final void notifyItemRemoved(int i7) {
        this.mObservable.m1292f(i7, 1);
    }

    public abstract void onBindViewHolder(AbstractC0354e1 abstractC0354e1, int i7);

    public void onBindViewHolder(AbstractC0354e1 abstractC0354e1, int i7, List<Object> list) {
        onBindViewHolder(abstractC0354e1, i7);
    }

    public abstract AbstractC0354e1 onCreateViewHolder(ViewGroup viewGroup, int i7);

    public boolean onFailedToRecycleView(AbstractC0354e1 abstractC0354e1) {
        return false;
    }

    public void registerAdapterDataObserver(AbstractC0362h0 abstractC0362h0) {
        this.mObservable.registerObserver(abstractC0362h0);
    }

    public void setHasStableIds(boolean z6) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z6;
    }

    public void unregisterAdapterDataObserver(AbstractC0362h0 abstractC0362h0) {
        this.mObservable.unregisterObserver(abstractC0362h0);
    }

    public final void notifyItemChanged(int i7, Object obj) {
        this.mObservable.m1290d(i7, 1, obj);
    }

    public final void notifyItemRangeChanged(int i7, int i8, Object obj) {
        this.mObservable.m1290d(i7, i8, obj);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public void onViewAttachedToWindow(AbstractC0354e1 abstractC0354e1) {
    }

    public void onViewDetachedFromWindow(AbstractC0354e1 abstractC0354e1) {
    }

    public void onViewRecycled(AbstractC0354e1 abstractC0354e1) {
    }
}
