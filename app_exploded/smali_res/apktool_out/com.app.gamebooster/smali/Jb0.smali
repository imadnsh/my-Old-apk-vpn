.class public final LJb0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHb0;


# instance fields
.field public final a:LB9;

.field public final b:LC9;

.field public final c:LhL1;

.field public final d:LPb0;

.field public final e:LxZ1;

.field public final f:Lk0;


# direct methods
.method public constructor <init>(LB9;LC9;)V
    .locals 4

    sget-object v0, LKb0;->a:LhL1;

    new-instance v1, LPb0;

    sget-object v2, LKb0;->b:LHS;

    invoke-direct {v1, v2}, LPb0;-><init>(LHS;)V

    new-instance v2, LxZ1;

    const/16 v3, 0x18

    invoke-direct {v2, v3}, LxZ1;-><init>(I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJb0;->a:LB9;

    iput-object p2, p0, LJb0;->b:LC9;

    iput-object v0, p0, LJb0;->c:LhL1;

    iput-object v1, p0, LJb0;->d:LPb0;

    iput-object v2, p0, LJb0;->e:LxZ1;

    new-instance p1, Lk0;

    const/16 p2, 0x13

    invoke-direct {p1, p0, p2}, Lk0;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LJb0;->f:Lk0;

    return-void
.end method


# virtual methods
.method public final a(Ljh2;)Lmh2;
    .locals 5

    iget-object v0, p0, LJb0;->c:LhL1;

    new-instance v1, LS;

    const/16 v2, 0xb

    invoke-direct {v1, v2, p0, p1}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v2, v0, LhL1;->a:Ljava/lang/Object;

    check-cast v2, Lf91;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v3, LYU0;

    invoke-virtual {v3, p1}, LYU0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lmh2;

    if-eqz v3, :cond_1

    invoke-interface {v3}, Lmh2;->a()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_0

    monitor-exit v2

    return-object v3

    :cond_0
    :try_start_1
    iget-object v3, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v3, LYU0;

    invoke-virtual {v3, p1}, LYU0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lmh2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    :goto_0
    monitor-exit v2

    :try_start_2
    new-instance v2, LUN1;

    const/16 v3, 0xb

    invoke-direct {v2, v3, v0, p1}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, LS;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lmh2;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    iget-object v2, v0, LhL1;->a:Ljava/lang/Object;

    check-cast v2, Lf91;

    monitor-enter v2

    :try_start_3
    iget-object v3, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v3, LYU0;

    invoke-virtual {v3, p1}, LYU0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_2

    invoke-interface {v1}, Lmh2;->a()Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v0, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v0, LYU0;

    invoke-virtual {v0, p1, v1}, LYU0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    monitor-exit v2

    return-object v1

    :goto_2
    monitor-exit v2

    throw p1

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Could not load font"

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :goto_3
    monitor-exit v2

    throw p1
.end method

.method public final b(LIb0;Loc0;II)Lmh2;
    .locals 6

    new-instance v0, Ljh2;

    iget-object v1, p0, LJb0;->b:LC9;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v1, LC9;->a:I

    if-eqz v1, :cond_1

    const v2, 0x7fffffff

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    iget p2, p2, Loc0;->a:I

    add-int/2addr p2, v1

    const/4 v1, 0x1

    const/16 v2, 0x3e8

    invoke-static {p2, v1, v2}, Lfk0;->r(III)I

    move-result p2

    new-instance v1, Loc0;

    invoke-direct {v1, p2}, Loc0;-><init>(I)V

    move-object v2, v1

    goto :goto_1

    :cond_1
    :goto_0
    move-object v2, p2

    :goto_1
    iget-object p2, p0, LJb0;->a:LB9;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    move-object v1, p1

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Ljh2;-><init>(LIb0;Loc0;IILjava/lang/Object;)V

    invoke-virtual {p0, v0}, LJb0;->a(Ljh2;)Lmh2;

    move-result-object p1

    return-object p1
.end method
