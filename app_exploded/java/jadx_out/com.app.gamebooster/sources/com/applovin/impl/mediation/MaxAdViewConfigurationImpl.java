package com.applovin.impl.mediation;

import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAdViewConfiguration;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxAdViewConfigurationImpl implements MaxAdViewConfiguration {

    /* renamed from: a */
    private final MaxAdViewConfiguration.AdaptiveType f24791a;

    /* renamed from: b */
    private final int f24792b;

    /* renamed from: c */
    private final int f24793c;

    public static class BuilderImpl implements MaxAdViewConfiguration.Builder {

        /* renamed from: a */
        private MaxAdViewConfiguration.AdaptiveType f24794a = MaxAdViewConfiguration.AdaptiveType.NONE;

        /* renamed from: b */
        private int f24795b = -1;

        /* renamed from: c */
        private int f24796c = -1;

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration build() {
            return new MaxAdViewConfigurationImpl(this);
        }

        public MaxAdViewConfiguration.AdaptiveType getAdaptiveType() {
            return this.f24794a;
        }

        public int getAdaptiveWidth() {
            return this.f24795b;
        }

        public int getInlineMaximumHeight() {
            return this.f24796c;
        }

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration.Builder setAdaptiveType(MaxAdViewConfiguration.AdaptiveType adaptiveType) {
            C2803p.m15044e("MaxAdViewConfiguration", "setAdaptiveType(adaptiveType=" + adaptiveType + ")");
            this.f24794a = adaptiveType;
            return this;
        }

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration.Builder setAdaptiveWidth(int i) {
            C2803p.m15044e("MaxAdViewConfiguration", "setAdaptiveWidth(adaptiveWidth=" + i + ")");
            this.f24795b = i;
            return this;
        }

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration.Builder setInlineMaximumHeight(int i) {
            C2803p.m15044e("MaxAdViewConfiguration", "setInlineMaximumHeight(inlineMaximumHeight=" + i + ")");
            this.f24796c = i;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MaxAdViewConfiguration.Builder{adaptiveType=");
            sb.append(this.f24794a);
            sb.append(", adaptiveWidth=");
            sb.append(this.f24795b);
            sb.append(", inlineMaximumHeight=");
            return AbstractC0804Lz.m4590g(this.f24796c, "}", sb);
        }
    }

    @Override // com.applovin.mediation.MaxAdViewConfiguration
    public MaxAdViewConfiguration.AdaptiveType getAdaptiveType() {
        return this.f24791a;
    }

    @Override // com.applovin.mediation.MaxAdViewConfiguration
    public int getAdaptiveWidth() {
        return this.f24792b;
    }

    @Override // com.applovin.mediation.MaxAdViewConfiguration
    public int getInlineMaximumHeight() {
        return this.f24793c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdViewConfiguration{adaptiveType=");
        sb.append(this.f24791a);
        sb.append(", adaptiveWidth=");
        sb.append(this.f24792b);
        sb.append(", inlineMaximumHeight=");
        return AbstractC0804Lz.m4590g(this.f24793c, "}", sb);
    }

    private MaxAdViewConfigurationImpl(BuilderImpl builderImpl) {
        this.f24791a = builderImpl.f24794a;
        this.f24792b = builderImpl.f24795b;
        this.f24793c = builderImpl.f24796c;
    }
}
