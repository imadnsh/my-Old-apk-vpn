.class public final synthetic LbQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LlQ;
.implements Lio/sentry/I1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/e3;ZLjava/util/concurrent/atomic/AtomicReference;Lio/sentry/U2;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbQ;->b:Ljava/lang/Object;

    iput-boolean p2, p0, LbQ;->a:Z

    iput-object p3, p0, LbQ;->c:Ljava/lang/Object;

    iput-object p4, p0, LbQ;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LoQ;LhQ;Z[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbQ;->b:Ljava/lang/Object;

    iput-object p2, p0, LbQ;->c:Ljava/lang/Object;

    iput-boolean p3, p0, LbQ;->a:Z

    iput-object p4, p0, LbQ;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(ILandroidx/media3/common/TrackGroup;[I)LgG1;
    .locals 11

    iget-object v0, p0, LbQ;->b:Ljava/lang/Object;

    check-cast v0, LoQ;

    iget-object v1, p0, LbQ;->c:Ljava/lang/Object;

    move-object v6, v1

    check-cast v6, LhQ;

    iget-object v1, p0, LbQ;->d:Ljava/lang/Object;

    check-cast v1, [I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, LcQ;

    invoke-direct {v9, v0}, LcQ;-><init>(LoQ;)V

    aget v10, v1, p1

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v0

    const/4 v1, 0x0

    move v5, v1

    :goto_0
    iget v1, p2, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v5, v1, :cond_0

    new-instance v2, LdQ;

    aget v7, p3, v5

    iget-boolean v8, p0, LbQ;->a:Z

    move v3, p1

    move-object v4, p2

    invoke-direct/range {v2 .. v10}, LdQ;-><init>(ILandroidx/media3/common/TrackGroup;ILhQ;IZLcQ;I)V

    invoke-virtual {v0, v2}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lis0;->g()LgG1;

    move-result-object p1

    return-object p1
.end method

.method public h(Lio/sentry/f0;)V
    .locals 7

    iget-object v0, p0, LbQ;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lio/sentry/e3;

    iget-object v0, p0, LbQ;->c:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v0, p0, LbQ;->d:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lio/sentry/U2;

    new-instance v1, Lio/sentry/android/core/f0;

    iget-boolean v3, p0, LbQ;->a:Z

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, Lio/sentry/android/core/f0;-><init>(Lio/sentry/e3;ZLio/sentry/f0;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/U2;)V

    invoke-interface {v4, v1}, Lio/sentry/f0;->v(Lio/sentry/E1;)Lio/sentry/f3;

    return-void
.end method
