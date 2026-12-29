package com.adapty.p007ui.internal.p008ui.attributes;

import com.facebook.react.modules.appstate.AppStateModule;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0005¢\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0005HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;", "", AppStateModule.APP_STATE_BACKGROUND, "Lcom/adapty/ui/internal/ui/attributes/Animation;", "content", "", "(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)V", "getBackground", "()Lcom/adapty/ui/internal/ui/attributes/Animation;", "getContent", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* data */ class AppearanceAnimation {
    private final Animation<?> background;
    private final List<Animation<?>> content;

    /* JADX WARN: Multi-variable type inference failed */
    public AppearanceAnimation(Animation<?> animation, List<? extends Animation<?>> list) {
        AbstractC10379bz0.m10865q(list, "content");
        this.background = animation;
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppearanceAnimation copy$default(AppearanceAnimation appearanceAnimation, Animation animation, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            animation = appearanceAnimation.background;
        }
        if ((i & 2) != 0) {
            list = appearanceAnimation.content;
        }
        return appearanceAnimation.copy(animation, list);
    }

    public final Animation<?> component1() {
        return this.background;
    }

    public final List<Animation<?>> component2() {
        return this.content;
    }

    public final AppearanceAnimation copy(Animation<?> background, List<? extends Animation<?>> content) {
        AbstractC10379bz0.m10865q(content, "content");
        return new AppearanceAnimation(background, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceAnimation)) {
            return false;
        }
        AppearanceAnimation appearanceAnimation = (AppearanceAnimation) other;
        return AbstractC10379bz0.m10859k(this.background, appearanceAnimation.background) && AbstractC10379bz0.m10859k(this.content, appearanceAnimation.content);
    }

    public final Animation<?> getBackground() {
        return this.background;
    }

    public final List<Animation<?>> getContent() {
        return this.content;
    }

    public int hashCode() {
        Animation<?> animation = this.background;
        return this.content.hashCode() + ((animation == null ? 0 : animation.hashCode()) * 31);
    }

    public String toString() {
        return "AppearanceAnimation(background=" + this.background + ", content=" + this.content + ")";
    }
}
