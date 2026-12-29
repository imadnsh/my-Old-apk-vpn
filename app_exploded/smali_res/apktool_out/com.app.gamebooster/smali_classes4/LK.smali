.class public final LLK;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkm0;


# instance fields
.field public final a:LWl0;

.field public final b:Ljava/lang/Object;

.field public c:LEc1;


# direct methods
.method public constructor <init>(LWl0;)V
    .locals 1

    const-string v0, "_application"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLK;->a:LWl0;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLK;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()LEc1;
    .locals 8

    iget-object v0, p0, LLK;->c:LEc1;

    if-nez v0, :cond_1

    iget-object v1, p0, LLK;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v0, p0, LLK;->c:LEc1;

    if-nez v0, :cond_0

    new-instance v2, LEc1;

    new-instance v3, Lrh1;

    invoke-direct {v3}, Lrh1;-><init>()V

    iget-object v0, p0, LLK;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v4, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v6, 0x4

    const/4 v7, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, LEc1;-><init>(Lrh1;Landroid/content/Context;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v2, p0, LLK;->c:LEc1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1

    throw v0

    :cond_1
    :goto_2
    iget-object v0, p0, LLK;->c:LEc1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method
