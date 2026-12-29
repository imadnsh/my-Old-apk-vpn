.class public final Lcom/adapty/ui/internal/mapping/element/ImageElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u0007"
    }
    d2 = {
        "toImageElement",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "",
        "assets",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final toImageElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;)",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "asset_id"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toAssetVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object p1

    if-eqz p1, :cond_1

    new-instance v1, Lcom/adapty/ui/internal/ui/element/ImageElement;

    const-string v2, "aspect"

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toAspectRatio(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v2

    const-string v3, "tint"

    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-static {v3}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    :cond_0
    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p0

    invoke-direct {v1, p1, v2, v0, p0}, Lcom/adapty/ui/internal/ui/element/ImageElement;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v1

    :cond_1
    sget-object p0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 p1, 0x1

    const-string v1, "asset_id in Image must not be empty"

    invoke-static {v0, v1, p0, p1, v0}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method
