package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1900l;
import androidx.recyclerview.widget.AbstractC1905q;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.impl.C2618j5;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import java.util.Collection;
import p000.AbstractC13199tE1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MaxRecyclerAdapter extends AbstractC1898j implements MaxAdPlacer.Listener {

    /* renamed from: a */
    private final MaxAdPlacer f26517a;

    /* renamed from: b */
    private final AbstractC1898j f26518b;

    /* renamed from: c */
    private final C2906b f26519c;

    /* renamed from: d */
    private RecyclerView f26520d;

    /* renamed from: e */
    private C2618j5 f26521e;

    /* renamed from: f */
    private MaxAdPlacer.Listener f26522f;

    /* renamed from: g */
    private int f26523g;

    /* renamed from: h */
    private AdPositionBehavior f26524h;

    public enum AdPositionBehavior {
        DYNAMIC_EXCEPT_ON_APPEND,
        DYNAMIC,
        FIXED
    }

    public static class MaxAdRecyclerViewHolder extends AbstractC1905q {

        /* renamed from: a */
        private final ViewGroup f26526a;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.f26526a = (ViewGroup) view.findViewById(C2912R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.f26526a;
        }
    }

    /* renamed from: com.applovin.mediation.nativeAds.adPlacer.MaxRecyclerAdapter$a */
    public class C2905a implements C2618j5.a {
        public C2905a() {
        }

        @Override // com.applovin.impl.C2618j5.a
        /* renamed from: a */
        public void mo12736a(int i, int i2) {
            MaxRecyclerAdapter.this.f26517a.updateFillablePositions(i, Math.min(MaxRecyclerAdapter.this.f26523g + i2, MaxRecyclerAdapter.this.getItemCount() - 1));
        }
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, AbstractC1898j abstractC1898j, Activity activity) {
        C2906b c2906b = new C2906b(this, null);
        this.f26519c = c2906b;
        this.f26523g = 8;
        this.f26524h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        MaxAdPlacer maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, activity);
        this.f26517a = maxAdPlacer;
        maxAdPlacer.setListener(this);
        super.setHasStableIds(abstractC1898j.hasStableIds());
        this.f26518b = abstractC1898j;
        abstractC1898j.registerAdapterDataObserver(c2906b);
    }

    public void destroy() {
        try {
            this.f26518b.unregisterAdapterDataObserver(this.f26519c);
        } catch (Exception unused) {
        }
        this.f26517a.destroy();
        C2618j5 c2618j5 = this.f26521e;
        if (c2618j5 != null) {
            c2618j5.m12732a();
        }
    }

    public MaxAdPlacer getAdPlacer() {
        return this.f26517a;
    }

    public int getAdjustedPosition(int i) {
        return this.f26517a.getAdjustedPosition(i);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public int getItemCount() {
        return this.f26517a.getAdjustedCount(this.f26518b.getItemCount());
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public long getItemId(int i) {
        if (this.f26518b.hasStableIds()) {
            return this.f26517a.isFilledPosition(i) ? this.f26517a.getAdItemId(i) : this.f26518b.getItemId(this.f26517a.getOriginalPosition(i));
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public int getItemViewType(int i) {
        if (this.f26517a.isAdPosition(i)) {
            return -42;
        }
        return this.f26518b.getItemViewType(this.f26517a.getOriginalPosition(i));
    }

    public int getOriginalPosition(int i) {
        return this.f26517a.getOriginalPosition(i);
    }

    public void loadAds() {
        this.f26517a.loadAds();
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f26522f;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdLoaded(int i) {
        notifyItemChanged(i);
        MaxAdPlacer.Listener listener = this.f26522f;
        if (listener != null) {
            listener.onAdLoaded(i);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRemoved(int i) {
        MaxAdPlacer.Listener listener = this.f26522f;
        if (listener != null) {
            listener.onAdRemoved(i);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f26522f;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.f26520d = recyclerView;
        C2618j5 c2618j5 = new C2618j5(recyclerView);
        this.f26521e = c2618j5;
        c2618j5.m12734a(new C2905a());
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void onBindViewHolder(AbstractC1905q abstractC1905q, int i) {
        this.f26521e.m12733a(abstractC1905q.itemView, i);
        if (!this.f26517a.isAdPosition(i)) {
            this.f26518b.onBindViewHolder(abstractC1905q, this.f26517a.getOriginalPosition(i));
            return;
        }
        AppLovinSdkUtils.Size adSize = this.f26517a.getAdSize(i);
        ViewGroup containerView = ((MaxAdRecyclerViewHolder) abstractC1905q).getContainerView();
        ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
        if (adSize == AppLovinSdkUtils.Size.ZERO) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            containerView.setLayoutParams(layoutParams);
        } else {
            layoutParams.width = adSize.getWidth() < 0 ? adSize.getWidth() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getWidth());
            layoutParams.height = adSize.getHeight() < 0 ? adSize.getHeight() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getHeight());
            containerView.setLayoutParams(layoutParams);
            this.f26517a.renderAd(i, containerView);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != -42) {
            return this.f26518b.onCreateViewHolder(viewGroup, i);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C2912R.layout.max_native_ad_recycler_view_item, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        AbstractC1900l layoutManager = this.f26520d.getLayoutManager();
        if (layoutManager == null || !layoutManager.mo10315d()) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
        }
        inflate.setLayoutParams(layoutParams);
        return new MaxAdRecyclerViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f26520d = null;
        C2618j5 c2618j5 = this.f26521e;
        if (c2618j5 != null) {
            c2618j5.m12732a();
            this.f26521e = null;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public boolean onFailedToRecycleView(AbstractC1905q abstractC1905q) {
        if (abstractC1905q instanceof MaxAdRecyclerViewHolder) {
            return false;
        }
        return this.f26518b.onFailedToRecycleView(abstractC1905q);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void onViewAttachedToWindow(AbstractC1905q abstractC1905q) {
        if (abstractC1905q instanceof MaxAdRecyclerViewHolder) {
            return;
        }
        this.f26518b.onViewAttachedToWindow(abstractC1905q);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void onViewDetachedFromWindow(AbstractC1905q abstractC1905q) {
        if (abstractC1905q instanceof MaxAdRecyclerViewHolder) {
            return;
        }
        this.f26518b.onViewDetachedFromWindow(abstractC1905q);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void onViewRecycled(AbstractC1905q abstractC1905q) {
        C2618j5 c2618j5 = this.f26521e;
        if (c2618j5 != null) {
            c2618j5.m12735b(abstractC1905q.itemView);
        }
        if (!(abstractC1905q instanceof MaxAdRecyclerViewHolder)) {
            this.f26518b.onViewRecycled(abstractC1905q);
        } else if (this.f26517a.isFilledPosition(abstractC1905q.getBindingAdapterPosition())) {
            ((MaxAdRecyclerViewHolder) abstractC1905q).getContainerView().removeAllViews();
        }
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.f26524h = adPositionBehavior;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        this.f26518b.unregisterAdapterDataObserver(this.f26519c);
        this.f26518b.setHasStableIds(z);
        this.f26518b.registerAdapterDataObserver(this.f26519c);
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.f26522f = listener;
    }

    public void setLookAhead(int i) {
        this.f26523g = i;
    }

    /* renamed from: com.applovin.mediation.nativeAds.adPlacer.MaxRecyclerAdapter$b */
    public class C2906b extends AbstractC13199tE1 {
        private C2906b() {
        }

        @Override // p000.AbstractC13199tE1
        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // p000.AbstractC13199tE1
        public void onItemRangeChanged(int i, int i2) {
            int adjustedPosition = MaxRecyclerAdapter.this.f26517a.getAdjustedPosition(i);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(adjustedPosition, (MaxRecyclerAdapter.this.f26517a.getAdjustedPosition((i + i2) - 1) - adjustedPosition) + 1);
        }

        @Override // p000.AbstractC13199tE1
        public void onItemRangeInserted(int i, int i2) {
            boolean z = i + i2 >= MaxRecyclerAdapter.this.f26518b.getItemCount();
            if (MaxRecyclerAdapter.this.f26524h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f26524h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.f26517a.getAdjustedPosition(i);
            for (int i3 = 0; i3 < i2; i3++) {
                MaxRecyclerAdapter.this.f26517a.insertItem(adjustedPosition);
            }
            MaxRecyclerAdapter.this.notifyItemRangeInserted(adjustedPosition, i2);
        }

        @Override // p000.AbstractC13199tE1
        public void onItemRangeMoved(int i, int i2, int i3) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // p000.AbstractC13199tE1
        public void onItemRangeRemoved(int i, int i2) {
            int itemCount = MaxRecyclerAdapter.this.f26518b.getItemCount();
            boolean z = i + i2 >= itemCount;
            if (MaxRecyclerAdapter.this.f26524h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f26524h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.f26517a.getAdjustedPosition(i);
            int adjustedCount = MaxRecyclerAdapter.this.f26517a.getAdjustedCount(itemCount + i2);
            for (int i3 = 0; i3 < i2; i3++) {
                MaxRecyclerAdapter.this.f26517a.removeItem(adjustedPosition);
            }
            int adjustedCount2 = MaxRecyclerAdapter.this.f26517a.getAdjustedCount(itemCount);
            int i4 = adjustedCount - adjustedCount2;
            Collection<Integer> clearTrailingAds = MaxRecyclerAdapter.this.f26517a.clearTrailingAds(adjustedCount2 - 1);
            if (!clearTrailingAds.isEmpty()) {
                i4 += clearTrailingAds.size();
            }
            MaxRecyclerAdapter.this.notifyItemRangeRemoved(adjustedPosition - (i4 - i2), i4);
        }

        public /* synthetic */ C2906b(MaxRecyclerAdapter maxRecyclerAdapter, C2905a c2905a) {
            this();
        }
    }
}
