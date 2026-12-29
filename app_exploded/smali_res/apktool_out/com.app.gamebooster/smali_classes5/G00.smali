.class public final LG00;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final c:LdZ0;

.field public final d:LtU1;

.field public final e:Z

.field public final f:Z


# direct methods
.method public constructor <init>(Ljm;LdZ0;LtU1;Z)V
    .locals 0

    invoke-direct {p0, p1}, LKQ;-><init>(Ljm;)V

    iput-object p2, p0, LG00;->c:LdZ0;

    iput-object p3, p0, LG00;->d:LtU1;

    iput-boolean p4, p0, LG00;->e:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LG00;->f:Z

    return-void
.end method


# virtual methods
.method public final h(ILjava/lang/Object;)V
    .locals 4

    check-cast p2, LF00;

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    invoke-static {p1}, Ljm;->b(I)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    iget-object v1, p0, LKQ;->b:Ljm;

    if-nez v0, :cond_4

    if-eqz p2, :cond_4

    and-int/lit8 v0, p1, 0xa

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_4

    :try_start_1
    invoke-virtual {p2}, LF00;->H()V

    iget-object v0, p2, LF00;->b:Ler0;

    sget-object v2, Ler0;->c:Ler0;

    if-ne v0, v2, :cond_1

    goto :goto_3

    :cond_1
    iget-object v0, p2, LF00;->a:LAN;

    invoke-static {v0}, LAN;->g(LAN;)LAN;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v0, :cond_3

    :try_start_2
    iget-boolean v2, p0, LG00;->f:Z

    if-eqz v2, :cond_2

    iget-boolean v2, p0, LG00;->e:Z

    if-eqz v2, :cond_2

    iget-object v2, p0, LG00;->c:LdZ0;

    iget-object v3, p0, LG00;->d:LtU1;

    invoke-interface {v2, v3, v0}, LdZ0;->h(Ljava/lang/Object;LAN;)LAN;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_1
    :try_start_3
    invoke-virtual {v0}, LAN;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v2, :cond_3

    :try_start_4
    new-instance v0, LF00;

    invoke-direct {v0, v2}, LF00;-><init>(LAN;)V

    invoke-virtual {v0, p2}, LF00;->g(LF00;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    invoke-virtual {v2}, LAN;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    const/high16 p2, 0x3f800000    # 1.0f

    :try_start_6
    invoke-virtual {v1, p2}, Ljm;->i(F)V

    invoke-virtual {v1, p1, v0}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    invoke-virtual {v0}, LF00;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    invoke-static {}, Lpe0;->F()V

    return-void

    :catchall_1
    move-exception p1

    goto :goto_4

    :catchall_2
    move-exception p1

    :try_start_8
    invoke-virtual {v0}, LF00;->close()V

    throw p1

    :catchall_3
    move-exception p1

    invoke-virtual {v2}, LAN;->close()V

    throw p1

    :goto_2
    invoke-virtual {v0}, LAN;->close()V

    throw p1

    :cond_3
    invoke-virtual {v1, p1, p2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    invoke-static {}, Lpe0;->F()V

    return-void

    :cond_4
    :goto_3
    :try_start_9
    invoke-virtual {v1, p1, p2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    invoke-static {}, Lpe0;->F()V

    return-void

    :goto_4
    invoke-static {}, Lpe0;->F()V

    throw p1
.end method
