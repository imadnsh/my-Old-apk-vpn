.class public final Lcom/adapty/internal/utils/SingleVariationExtractHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/utils/SingleVariationExtractHelper$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/internal/utils/SingleVariationExtractHelper;",
        "",
        "<init>",
        "()V",
        "LgC0;",
        "jsonObject",
        "LlC0;",
        "snapshotAt",
        "LTi2;",
        "addSnapshotAtIfMissing",
        "(LgC0;LlC0;)V",
        "placementJsonObject",
        "addPlacementIfMissing",
        "(LgC0;LgC0;)V",
        "extractPlacementForCompatIfMissing",
        "(LgC0;)V",
        "Companion",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/adapty/internal/utils/SingleVariationExtractHelper$Companion;

.field public static final placementKey:Ljava/lang/String; = "placement"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final snapshotAtKey:Ljava/lang/String; = "snapshot_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/utils/SingleVariationExtractHelper$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/utils/SingleVariationExtractHelper$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->Companion:Lcom/adapty/internal/utils/SingleVariationExtractHelper$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final addPlacementIfMissing(LgC0;LgC0;)V
    .locals 2

    const-string v0, "jsonObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "placementJsonObject"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LgC0;->a:LRO0;

    const-string v1, "placement"

    invoke-virtual {v0, v1}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1, v1, p2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    :cond_0
    return-void
.end method

.method public final addSnapshotAtIfMissing(LgC0;LlC0;)V
    .locals 2

    const-string v0, "jsonObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "snapshotAt"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LgC0;->a:LRO0;

    const-string v1, "snapshot_at"

    invoke-virtual {v0, v1}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1, v1, p2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    :cond_0
    return-void
.end method

.method public final extractPlacementForCompatIfMissing(LgC0;)V
    .locals 8

    const-string v0, "jsonObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LgC0;->a:LRO0;

    const-string v1, "placement"

    invoke-virtual {v0, v1}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    new-instance v0, LgC0;

    invoke-direct {v0}, LgC0;-><init>()V

    const-string v6, "ab_test_name"

    const-string v7, "is_tracking_purchases"

    const-string v2, "developer_id"

    const-string v3, "audience_name"

    const-string v4, "placement_audience_version_id"

    const-string v5, "revision"

    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p1, v3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v0, v3, v4}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1, v1, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    :cond_2
    return-void
.end method
