package com.applovin.mediation.nativeAds;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class MaxNativeAdViewBinder {
    protected final int advertiserTextViewId;
    protected final int bodyTextViewId;
    protected final int callToActionButtonId;
    protected final int iconContentViewId;
    protected final int iconImageViewId;
    protected final int layoutResourceId;
    protected final View mainView;
    protected final int mediaContentFrameLayoutId;
    protected final int mediaContentViewGroupId;
    protected final int optionsContentFrameLayoutId;
    protected final int optionsContentViewGroupId;
    protected final int starRatingContentViewGroupId;
    protected final String templateType;
    protected final int titleTextViewId;

    public static class Builder {

        /* renamed from: a */
        private final View f26492a;

        /* renamed from: b */
        private final int f26493b;

        /* renamed from: c */
        private int f26494c;

        /* renamed from: d */
        private int f26495d;

        /* renamed from: e */
        private int f26496e;

        /* renamed from: f */
        private int f26497f;

        /* renamed from: g */
        private int f26498g;

        /* renamed from: h */
        private int f26499h;

        /* renamed from: i */
        private int f26500i;

        /* renamed from: j */
        private int f26501j;

        /* renamed from: k */
        private int f26502k;

        /* renamed from: l */
        private int f26503l;

        /* renamed from: m */
        private int f26504m;

        /* renamed from: n */
        private String f26505n;

        public Builder(View view) {
            this(-1, view);
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.f26492a, this.f26493b, this.f26494c, this.f26495d, this.f26496e, this.f26497f, this.f26498g, this.f26501j, this.f26499h, this.f26500i, this.f26502k, this.f26503l, this.f26504m, this.f26505n);
        }

        public Builder setAdvertiserTextViewId(int i) {
            this.f26495d = i;
            return this;
        }

        public Builder setBodyTextViewId(int i) {
            this.f26496e = i;
            return this;
        }

        public Builder setCallToActionButtonId(int i) {
            this.f26504m = i;
            return this;
        }

        @Deprecated
        public Builder setIconContentViewId(int i) {
            this.f26498g = i;
            return this;
        }

        public Builder setIconImageViewId(int i) {
            this.f26497f = i;
            return this;
        }

        @Deprecated
        public Builder setMediaContentFrameLayoutId(int i) {
            this.f26503l = i;
            return this;
        }

        public Builder setMediaContentViewGroupId(int i) {
            this.f26502k = i;
            return this;
        }

        @Deprecated
        public Builder setOptionsContentFrameLayoutId(int i) {
            this.f26500i = i;
            return this;
        }

        public Builder setOptionsContentViewGroupId(int i) {
            this.f26499h = i;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(int i) {
            this.f26501j = i;
            return this;
        }

        public Builder setTemplateType(String str) {
            this.f26505n = str;
            return this;
        }

        public Builder setTitleTextViewId(int i) {
            this.f26494c = i;
            return this;
        }

        public Builder(int i) {
            this(i, null);
        }

        private Builder(int i, View view) {
            this.f26494c = -1;
            this.f26495d = -1;
            this.f26496e = -1;
            this.f26497f = -1;
            this.f26498g = -1;
            this.f26499h = -1;
            this.f26500i = -1;
            this.f26501j = -1;
            this.f26502k = -1;
            this.f26503l = -1;
            this.f26504m = -1;
            this.f26493b = i;
            this.f26492a = view;
        }
    }

    private MaxNativeAdViewBinder(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, String str) {
        this.mainView = view;
        this.layoutResourceId = i;
        this.titleTextViewId = i2;
        this.advertiserTextViewId = i3;
        this.bodyTextViewId = i4;
        this.iconImageViewId = i5;
        this.iconContentViewId = i6;
        this.starRatingContentViewGroupId = i7;
        this.optionsContentViewGroupId = i8;
        this.optionsContentFrameLayoutId = i9;
        this.mediaContentViewGroupId = i10;
        this.mediaContentFrameLayoutId = i11;
        this.callToActionButtonId = i12;
        this.templateType = str;
    }
}
