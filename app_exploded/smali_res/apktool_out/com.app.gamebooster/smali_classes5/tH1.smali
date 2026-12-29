.class public final LtH1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyD;


# instance fields
.field public final a:LiV1;

.field public final synthetic b:LuH1;


# direct methods
.method public constructor <init>(LuH1;LiV1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LtH1;->b:LuH1;

    iput-object p2, p0, LtH1;->a:LiV1;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 4

    if-eqz p1, :cond_3

    iget-object p1, p0, LtH1;->b:LuH1;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, LtH1;->a:LiV1;

    iget-object v1, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    invoke-static {v1}, Lfl2;->e(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LjH1;

    invoke-interface {v2}, LjH1;->b()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, LjH1;->d()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, LjH1;->clear()V

    iget-boolean v3, v0, LiV1;->b:Z

    if-nez v3, :cond_1

    invoke-interface {v2}, LjH1;->j()V

    goto :goto_0

    :cond_1
    iget-object v3, v0, LiV1;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_3
    return-void
.end method
