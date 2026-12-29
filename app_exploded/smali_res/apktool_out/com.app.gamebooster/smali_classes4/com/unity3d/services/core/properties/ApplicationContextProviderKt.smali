.class public final Lcom/unity3d/services/core/properties/ApplicationContextProviderKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a+\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "T",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "Lkotlin/Function0;",
        "initializer",
        "Lkotlin/Lazy;",
        "lazyOnceContextSet",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lte0;)Lkotlin/Lazy;",
        "unity-ads_defaultRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final lazyOnceContextSet(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lte0;)Lkotlin/Lazy;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "Lte0;",
            ")",
            "Lkotlin/Lazy;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/unity3d/services/core/properties/ContextGatedLazy;

    invoke-direct {v0, p0, p1}, Lcom/unity3d/services/core/properties/ContextGatedLazy;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lte0;)V

    return-object v0
.end method
