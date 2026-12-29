.class final synthetic Lcom/unity3d/ads/core/domain/AndroidGetAdRequest$invoke$request$1$3$2;
.super LK31;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AndroidGetAdRequest;->invoke(Ljava/lang/String;Lus;Lr5;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    const-string v4, "getMediationAdUnitId()Ljava/lang/String;"

    const/4 v5, 0x0

    const-class v2, Ll5;

    const-string v3, "mediationAdUnitId"

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, LHt1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ll5;

    iget-object v0, v0, Ll5;->a:Lm5;

    invoke-virtual {v0}, Lm5;->c()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getMediationAdUnitId(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public set(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ll5;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "value"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Ll5;->a:Lm5;

    invoke-virtual {v0, p1}, Lm5;->l(Ljava/lang/String;)V

    return-void
.end method
