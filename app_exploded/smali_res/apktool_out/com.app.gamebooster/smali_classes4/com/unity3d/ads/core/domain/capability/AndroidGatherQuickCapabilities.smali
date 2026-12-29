.class public final Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/capability/GatherQuickCapabilities;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u0008\u001a\u00020\u0007H\u0096\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\t\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;",
        "Lcom/unity3d/ads/core/domain/capability/GatherQuickCapabilities;",
        "",
        "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;",
        "checkers",
        "<init>",
        "(Ljava/util/List;)V",
        "Ldw0;",
        "invoke",
        "()Ldw0;",
        "Ljava/util/List;",
        "capabilities$delegate",
        "Lkotlin/Lazy;",
        "getCapabilities",
        "capabilities",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final capabilities$delegate:Lkotlin/Lazy;

.field private final checkers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;",
            ">;)V"
        }
    .end annotation

    const-string v0, "checkers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->checkers:Ljava/util/List;

    new-instance p1, LV7;

    const/4 v0, 0x7

    invoke-direct {p1, p0, v0}, LV7;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->capabilities$delegate:Lkotlin/Lazy;

    return-void
.end method

.method public static synthetic a(Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;)Ldw0;
    .locals 0

    invoke-static {p0}, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->capabilities_delegate$lambda$2(Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;)Ldw0;

    move-result-object p0

    return-object p0
.end method

.method private static final capabilities_delegate$lambda$2(Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;)Ldw0;
    .locals 3

    invoke-static {}, Ldw0;->g()Lbw0;

    move-result-object v0

    const-string v1, "newBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lbw0;->c()Lhy0;

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->checkers:Ljava/util/List;

    check-cast p0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;

    invoke-interface {v2}, Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;->invoke()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    invoke-static {v1}, Ltz;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-virtual {v0, p0}, Lbw0;->b(Ljava/lang/Iterable;)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p0

    const-string v0, "build(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ldw0;

    return-object p0
.end method

.method private final getCapabilities()Ldw0;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->capabilities$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldw0;

    return-object v0
.end method


# virtual methods
.method public invoke()Ldw0;
    .locals 1

    invoke-direct {p0}, Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;->getCapabilities()Ldw0;

    move-result-object v0

    return-object v0
.end method
