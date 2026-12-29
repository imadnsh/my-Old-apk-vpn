.class public final Lcom/adapty/ui/internal/mapping/element/ScreenHolderElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u0007"
    }
    d2 = {
        "toScreenHolderElement",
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
.method public static final toScreenHolderElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1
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

    const-string p0, "assets"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement;

    sget-object p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->Companion:Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;->getEMPTY()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement;-><init>(Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object p0
.end method
