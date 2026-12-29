.class public final Lcom/ironsource/adqualitysdk/sdk/i/Ꭸ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/adqualitysdk/sdk/i/ϯ;


# instance fields
.field public final synthetic ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ร;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ร;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/Ꭸ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ร;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final ﾒ(Ljava/util/ArrayList;Lcom/ironsource/adqualitysdk/sdk/i/า;)Ljava/lang/Object;
    .locals 1

    iget-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/Ꭸ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ร;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hyprmx/android/sdk/core/HyprMXController;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lcom/hyprmx/android/sdk/core/HyprMXController;->getPlacementController()Lcom/hyprmx/android/sdk/placement/PlacementController;

    move-result-object p1

    return-object p1
.end method
