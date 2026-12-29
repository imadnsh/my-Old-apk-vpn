package com.adapty.p007ui;

import android.net.Uri;
import com.adapty.p007ui.AdaptyCustomImageAsset;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.FileLocation;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u001d\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomVideoAsset;", "Lcom/adapty/ui/AdaptyCustomAsset;", "value", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;", "preview", "Lcom/adapty/ui/AdaptyCustomImageAsset;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;Lcom/adapty/ui/AdaptyCustomImageAsset;)V", "getPreview$adapty_ui_release", "()Lcom/adapty/ui/AdaptyCustomImageAsset;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;", "Companion", "Resolution", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyCustomVideoAsset extends AdaptyCustomAsset {
    private final AdaptyCustomImageAsset<?> preview;
    private final AdaptyUI.FlowConfiguration.Asset.Video value;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;", "", "()V", "file", "Lcom/adapty/ui/AdaptyCustomVideoAsset;", "fileLocation", "Lcom/adapty/utils/FileLocation;", "preview", "Lcom/adapty/ui/AdaptyCustomImageAsset$Local;", "resolution", "Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;", ServiceProvider.NAMED_REMOTE, "url", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AdaptyCustomVideoAsset file$default(Companion companion, FileLocation fileLocation, AdaptyCustomImageAsset.Local local, Resolution resolution, int i, Object obj) {
            if ((i & 4) != 0) {
                resolution = null;
            }
            return companion.file(fileLocation, local, resolution);
        }

        public static /* synthetic */ AdaptyCustomVideoAsset remote$default(Companion companion, String str, AdaptyCustomImageAsset.Local local, Resolution resolution, int i, Object obj) {
            if ((i & 4) != 0) {
                resolution = null;
            }
            return companion.remote(str, local, resolution);
        }

        public final AdaptyCustomVideoAsset file(FileLocation fileLocation, AdaptyCustomImageAsset.Local local) {
            AbstractC10379bz0.m10865q(fileLocation, "fileLocation");
            return file$default(this, fileLocation, local, null, 4, null);
        }

        public final AdaptyCustomVideoAsset remote(String str, AdaptyCustomImageAsset.Local local) {
            AbstractC10379bz0.m10865q(str, "url");
            return remote$default(this, str, local, null, 4, null);
        }

        private Companion() {
        }

        public final AdaptyCustomVideoAsset file(FileLocation fileLocation, AdaptyCustomImageAsset.Local preview, Resolution resolution) {
            AdaptyUI.FlowConfiguration.Asset.Video.Source uri;
            AbstractC10379bz0.m10865q(fileLocation, "fileLocation");
            if (fileLocation instanceof FileLocation.Asset) {
                uri = new AdaptyUI.FlowConfiguration.Asset.Video.Source.AndroidAsset(((FileLocation.Asset) fileLocation).getRelativePath());
            } else {
                if (!(fileLocation instanceof FileLocation.Uri)) {
                    throw new NoWhenBranchMatchedException();
                }
                uri = new AdaptyUI.FlowConfiguration.Asset.Video.Source.Uri(((FileLocation.Uri) fileLocation).getUri());
            }
            return new AdaptyCustomVideoAsset(new AdaptyUI.FlowConfiguration.Asset.Video(uri, resolution != null ? resolution.getHeight() : 0, resolution != null ? resolution.getWidth() : 0, null, 8, null), preview);
        }

        public final AdaptyCustomVideoAsset remote(String url, AdaptyCustomImageAsset.Local preview, Resolution resolution) {
            AbstractC10379bz0.m10865q(url, "url");
            return new AdaptyCustomVideoAsset(new AdaptyUI.FlowConfiguration.Asset.Video(new AdaptyUI.FlowConfiguration.Asset.Video.Source.Uri(Uri.parse(url)), resolution != null ? resolution.getHeight() : 0, resolution != null ? resolution.getWidth() : 0, null, 8, null), preview);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;", "", "width", "", "height", "(II)V", "getHeight", "()I", "getWidth", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Resolution {
        public static final int $stable = 0;
        private final int height;
        private final int width;

        public Resolution(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyCustomVideoAsset(AdaptyUI.FlowConfiguration.Asset.Video video, AdaptyCustomImageAsset<?> adaptyCustomImageAsset) {
        super(null);
        AbstractC10379bz0.m10865q(video, "value");
        this.value = video;
        this.preview = adaptyCustomImageAsset;
    }

    public static final AdaptyCustomVideoAsset file(FileLocation fileLocation, AdaptyCustomImageAsset.Local local) {
        return INSTANCE.file(fileLocation, local);
    }

    public static final AdaptyCustomVideoAsset remote(String str, AdaptyCustomImageAsset.Local local) {
        return INSTANCE.remote(str, local);
    }

    public final AdaptyCustomImageAsset<?> getPreview$adapty_ui_release() {
        return this.preview;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final AdaptyUI.FlowConfiguration.Asset.Video getValue() {
        return this.value;
    }

    public static final AdaptyCustomVideoAsset file(FileLocation fileLocation, AdaptyCustomImageAsset.Local local, Resolution resolution) {
        return INSTANCE.file(fileLocation, local, resolution);
    }

    public static final AdaptyCustomVideoAsset remote(String str, AdaptyCustomImageAsset.Local local, Resolution resolution) {
        return INSTANCE.remote(str, local, resolution);
    }
}
