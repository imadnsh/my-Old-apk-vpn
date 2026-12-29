package com.adapty.p007ui;

import android.graphics.Bitmap;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.FileLocation;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\b\t\nB\u000f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0003\u001a\u00028\u0000X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomImageAsset;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/AdaptyCustomAsset;", "value", "(Ljava/lang/Object;)V", "getValue$adapty_ui_release", "()Ljava/lang/Object;", "Ljava/lang/Object;", "Companion", "Local", "Remote", "Lcom/adapty/ui/AdaptyCustomImageAsset$Local;", "Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AdaptyCustomImageAsset<T> extends AdaptyCustomAsset {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final T value;

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomImageAsset$Companion;", "", "()V", "bitmap", "Lcom/adapty/ui/AdaptyCustomImageAsset$Local;", "Landroid/graphics/Bitmap;", "file", "fileLocation", "Lcom/adapty/utils/FileLocation;", ServiceProvider.NAMED_REMOTE, "Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;", "url", "", "preview", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Local bitmap(Bitmap bitmap) {
            AbstractC10379bz0.m10865q(bitmap, "bitmap");
            return new Local(new AdaptyUI.FlowConfiguration.Asset.Image(new AdaptyUI.FlowConfiguration.Asset.Image.Source.Bitmap(bitmap), null, 2, null));
        }

        public final Local file(FileLocation fileLocation) {
            AdaptyUI.FlowConfiguration.Asset.Image.Source uri;
            AbstractC10379bz0.m10865q(fileLocation, "fileLocation");
            if (fileLocation instanceof FileLocation.Asset) {
                uri = new AdaptyUI.FlowConfiguration.Asset.Image.Source.AndroidAsset(((FileLocation.Asset) fileLocation).getRelativePath());
            } else {
                if (!(fileLocation instanceof FileLocation.Uri)) {
                    throw new NoWhenBranchMatchedException();
                }
                uri = new AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri(((FileLocation.Uri) fileLocation).getUri());
            }
            return new Local(new AdaptyUI.FlowConfiguration.Asset.Image(uri, null, 2, null));
        }

        public final Remote remote(String url, Local preview) {
            AbstractC10379bz0.m10865q(url, "url");
            return new Remote(new AdaptyUI.FlowConfiguration.Asset.RemoteImage(url, preview != null ? preview.getValue$adapty_ui_release() : null, null, 4, null));
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomImageAsset$Local;", "Lcom/adapty/ui/AdaptyCustomImageAsset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "value", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Local extends AdaptyCustomImageAsset<AdaptyUI.FlowConfiguration.Asset.Image> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Local(AdaptyUI.FlowConfiguration.Asset.Image image) {
            super(image, null);
            AbstractC10379bz0.m10865q(image, "value");
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;", "Lcom/adapty/ui/AdaptyCustomImageAsset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "value", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Remote extends AdaptyCustomImageAsset<AdaptyUI.FlowConfiguration.Asset.RemoteImage> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Remote(AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage) {
            super(remoteImage, null);
            AbstractC10379bz0.m10865q(remoteImage, "value");
        }
    }

    public /* synthetic */ AdaptyCustomImageAsset(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    public static final Local bitmap(Bitmap bitmap) {
        return INSTANCE.bitmap(bitmap);
    }

    public static final Local file(FileLocation fileLocation) {
        return INSTANCE.file(fileLocation);
    }

    public static final Remote remote(String str, Local local) {
        return INSTANCE.remote(str, local);
    }

    public final T getValue$adapty_ui_release() {
        return this.value;
    }

    private AdaptyCustomImageAsset(T t) {
        super(null);
        this.value = t;
    }
}
