.class public final Lcom/adapty/internal/crossplatform/RetryLazyValKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a/\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "",
        "T",
        "Lkotlin/Function0;",
        "initializer",
        "Lcom/adapty/internal/crossplatform/RetryLazyVal;",
        "retryLazy",
        "(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;",
        "crossplatform_release"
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
.method public static final retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lte0;",
            ")",
            "Lcom/adapty/internal/crossplatform/RetryLazyVal<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "initializer"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-direct {v0, p0}, Lcom/adapty/internal/crossplatform/RetryLazyVal;-><init>(Lte0;)V

    return-object v0
.end method
