.class public final Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0004"
    }
    d2 = {
        "T",
        "Lcom/google/common/util/concurrent/ListenableFuture;",
        "await",
        "(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;",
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
.method public static final await(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/util/concurrent/ListenableFuture;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p1, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt$await$2$1;

    invoke-direct {p1, v0, p0}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt$await$2$1;-><init>(Llu;Lcom/google/common/util/concurrent/ListenableFuture;)V

    sget-object v1, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt$await$2$2;->INSTANCE:Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt$await$2$2;

    invoke-interface {p0, p1, v1}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance p1, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt$await$2$3;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt$await$2$3;-><init>(Lcom/google/common/util/concurrent/ListenableFuture;)V

    invoke-virtual {v0, p1}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method
