package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.WeakHashMap;
import p000.AE1;
import p000.AbstractC13199tE1;
import p000.AbstractC13935xn2;
import p000.C13036sE1;
import p000.EnumC12873rE1;
import p000.Lc2;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1898j {
    private final C13036sE1 mObservable = new C13036sE1();
    private boolean mHasStableIds = false;
    private EnumC12873rE1 mStateRestorationPolicy = EnumC12873rE1.f56023a;

    public final void bindViewHolder(AbstractC1905q abstractC1905q, int i) {
        boolean z = abstractC1905q.mBindingAdapter == null;
        if (z) {
            abstractC1905q.mPosition = i;
            if (hasStableIds()) {
                abstractC1905q.mItemId = getItemId(i);
            }
            abstractC1905q.setFlags(1, 519);
            int i2 = Lc2.f8789a;
            Trace.beginSection("RV OnBindView");
        }
        abstractC1905q.mBindingAdapter = this;
        if (RecyclerView.sDebugAssertionsEnabled) {
            if (abstractC1905q.itemView.getParent() == null) {
                View view = abstractC1905q.itemView;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                if (view.isAttachedToWindow() != abstractC1905q.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + abstractC1905q.isTmpDetached() + ", attached to window: " + abstractC1905q.itemView.isAttachedToWindow() + ", holder: " + abstractC1905q);
                }
            }
            if (abstractC1905q.itemView.getParent() == null) {
                View view2 = abstractC1905q.itemView;
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                if (view2.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + abstractC1905q);
                }
            }
        }
        onBindViewHolder(abstractC1905q, i, abstractC1905q.getUnmodifiedPayloads());
        if (z) {
            abstractC1905q.clearPayload();
            ViewGroup.LayoutParams layoutParams = abstractC1905q.itemView.getLayoutParams();
            if (layoutParams instanceof AE1) {
                ((AE1) layoutParams).f124c = true;
            }
            int i3 = Lc2.f8789a;
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int ordinal = this.mStateRestorationPolicy.ordinal();
        return ordinal != 1 ? ordinal != 2 : getItemCount() > 0;
    }

    public final AbstractC1905q createViewHolder(ViewGroup viewGroup, int i) {
        try {
            int i2 = Lc2.f8789a;
            Trace.beginSection("RV CreateView");
            AbstractC1905q onCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (onCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            onCreateViewHolder.mItemViewType = i;
            Trace.endSection();
            return onCreateViewHolder;
        } catch (Throwable th) {
            int i3 = Lc2.f8789a;
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(AbstractC1898j abstractC1898j, AbstractC1905q abstractC1905q, int i) {
        if (abstractC1898j == this) {
            return i;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i) {
        return -1L;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    public final EnumC12873rE1 getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.m34203a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.m34204b();
    }

    public final void notifyItemChanged(int i) {
        this.mObservable.m34206d(i, 1, null);
    }

    public final void notifyItemInserted(int i) {
        this.mObservable.m34207e(i, 1);
    }

    public final void notifyItemMoved(int i, int i2) {
        this.mObservable.m34205c(i, i2);
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        this.mObservable.m34206d(i, i2, null);
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        this.mObservable.m34207e(i, i2);
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        this.mObservable.m34208f(i, i2);
    }

    public final void notifyItemRemoved(int i) {
        this.mObservable.m34208f(i, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(AbstractC1905q abstractC1905q, int i);

    public void onBindViewHolder(AbstractC1905q abstractC1905q, int i, List<Object> list) {
        onBindViewHolder(abstractC1905q, i);
    }

    public abstract AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(AbstractC1905q abstractC1905q) {
        return false;
    }

    public void onViewAttachedToWindow(AbstractC1905q abstractC1905q) {
    }

    public void onViewDetachedFromWindow(AbstractC1905q abstractC1905q) {
    }

    public void onViewRecycled(AbstractC1905q abstractC1905q) {
    }

    public void registerAdapterDataObserver(AbstractC13199tE1 abstractC13199tE1) {
        this.mObservable.registerObserver(abstractC13199tE1);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z;
    }

    public void setStateRestorationPolicy(EnumC12873rE1 enumC12873rE1) {
        this.mStateRestorationPolicy = enumC12873rE1;
        this.mObservable.m34209g();
    }

    public void unregisterAdapterDataObserver(AbstractC13199tE1 abstractC13199tE1) {
        this.mObservable.unregisterObserver(abstractC13199tE1);
    }

    public final void notifyItemChanged(int i, Object obj) {
        this.mObservable.m34206d(i, 1, obj);
    }

    public final void notifyItemRangeChanged(int i, int i2, Object obj) {
        this.mObservable.m34206d(i, i2, obj);
    }
}
