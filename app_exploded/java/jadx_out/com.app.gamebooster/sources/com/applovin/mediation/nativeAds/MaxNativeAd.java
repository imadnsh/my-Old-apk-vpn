package com.applovin.mediation.nativeAds;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl;
import com.applovin.mediation.MaxAdFormat;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxNativeAd extends MaxNativeAdImpl {
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final MaxAdFormat format;
    private final MaxNativeAdImage icon;
    private final View iconView;
    private boolean isExpired;
    private final MaxNativeAdImage mainImage;
    private final float mediaContentAspectRatio;
    private final View mediaView;
    private MaxNativeAdView nativeAdView;
    private final View optionsView;
    private final Double starRating;
    private final String title;

    public static class Builder {

        /* renamed from: a */
        private MaxAdFormat f26461a;

        /* renamed from: b */
        private String f26462b;

        /* renamed from: c */
        private String f26463c;

        /* renamed from: d */
        private String f26464d;

        /* renamed from: e */
        private String f26465e;

        /* renamed from: f */
        private MaxNativeAdImage f26466f;

        /* renamed from: g */
        private View f26467g;

        /* renamed from: h */
        private View f26468h;

        /* renamed from: i */
        private View f26469i;

        /* renamed from: j */
        private MaxNativeAdImage f26470j;

        /* renamed from: k */
        private float f26471k;

        /* renamed from: l */
        private Double f26472l;

        public MaxNativeAd build() {
            return new MaxNativeAd(this);
        }

        public Builder setAdFormat(MaxAdFormat maxAdFormat) {
            this.f26461a = maxAdFormat;
            return this;
        }

        public Builder setAdvertiser(String str) {
            this.f26463c = str;
            return this;
        }

        public Builder setBody(String str) {
            this.f26464d = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.f26465e = str;
            return this;
        }

        public Builder setIcon(MaxNativeAdImage maxNativeAdImage) {
            this.f26466f = maxNativeAdImage;
            return this;
        }

        public Builder setIconView(View view) {
            this.f26467g = view;
            return this;
        }

        public Builder setMainImage(MaxNativeAdImage maxNativeAdImage) {
            this.f26470j = maxNativeAdImage;
            return this;
        }

        public Builder setMediaContentAspectRatio(float f) {
            this.f26471k = f;
            return this;
        }

        public Builder setMediaView(View view) {
            this.f26469i = view;
            return this;
        }

        public Builder setOptionsView(View view) {
            this.f26468h = view;
            return this;
        }

        public Builder setStarRating(Double d) {
            this.f26472l = d;
            return this;
        }

        public Builder setTitle(String str) {
            this.f26462b = str;
            return this;
        }
    }

    public MaxNativeAd(Builder builder) {
        this.format = builder.f26461a;
        this.title = builder.f26462b;
        this.advertiser = builder.f26463c;
        this.body = builder.f26464d;
        this.callToAction = builder.f26465e;
        this.icon = builder.f26466f;
        this.iconView = builder.f26467g;
        this.optionsView = builder.f26468h;
        this.mediaView = builder.f26469i;
        this.mainImage = builder.f26470j;
        this.mediaContentAspectRatio = builder.f26471k;
        Double d = builder.f26472l;
        this.starRating = (d == null || d.doubleValue() < 3.0d) ? null : d;
    }

    public final String getAdvertiser() {
        return this.advertiser;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getCallToAction() {
        return this.callToAction;
    }

    public final MaxAdFormat getFormat() {
        return this.format;
    }

    public final MaxNativeAdImage getIcon() {
        return this.icon;
    }

    public final View getIconView() {
        return this.iconView;
    }

    public final MaxNativeAdImage getMainImage() {
        return this.mainImage;
    }

    public final float getMediaContentAspectRatio() {
        return this.mediaContentAspectRatio;
    }

    public final View getMediaView() {
        return this.mediaView;
    }

    public final View getOptionsView() {
        return this.optionsView;
    }

    public final Double getStarRating() {
        return this.starRating;
    }

    public final String getTitle() {
        return this.title;
    }

    public boolean isContainerClickable() {
        return false;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public void performClick() {
        Button callToActionButton;
        MaxNativeAdView maxNativeAdView = this.nativeAdView;
        if (maxNativeAdView == null || (callToActionButton = maxNativeAdView.getCallToActionButton()) == null) {
            return;
        }
        callToActionButton.performClick();
    }

    public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
        return false;
    }

    @Deprecated
    public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
    }

    public void setExpired() {
        this.isExpired = true;
    }

    public void setNativeAdView(MaxNativeAdView maxNativeAdView) {
        this.nativeAdView = maxNativeAdView;
    }

    public boolean shouldPrepareViewForInteractionOnMainThread() {
        return true;
    }

    public static class MaxNativeAdImage {

        /* renamed from: a */
        private Drawable f26473a;

        /* renamed from: b */
        private Uri f26474b;

        public MaxNativeAdImage(Drawable drawable) {
            this.f26473a = drawable;
        }

        public Drawable getDrawable() {
            return this.f26473a;
        }

        public Uri getUri() {
            return this.f26474b;
        }

        public MaxNativeAdImage(Uri uri) {
            this.f26474b = uri;
        }
    }
}
