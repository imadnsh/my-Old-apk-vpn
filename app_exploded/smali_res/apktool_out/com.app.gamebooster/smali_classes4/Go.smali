.class public final LGo;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final synthetic c:I

.field public final d:LEo;

.field public final e:Z

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHo;Ljm;LEo;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LGo;->c:I

    .line 5
    iput-object p1, p0, LGo;->f:Ljava/lang/Object;

    iput-object p3, p0, LGo;->d:LEo;

    iput-boolean p4, p0, LGo;->e:Z

    invoke-direct {p0, p2}, LKQ;-><init>(Ljm;)V

    return-void
.end method

.method public constructor <init>(Ljm;LEo;LdZ0;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LGo;->c:I

    .line 1
    invoke-direct {p0, p1}, LKQ;-><init>(Ljm;)V

    .line 2
    iput-object p2, p0, LGo;->d:LEo;

    .line 3
    iput-object p3, p0, LGo;->f:Ljava/lang/Object;

    .line 4
    iput-boolean p4, p0, LGo;->e:Z

    return-void
.end method


# virtual methods
.method public final h(ILjava/lang/Object;)V
    .locals 9

    iget v0, p0, LGo;->c:I

    packed-switch v0, :pswitch_data_0

    check-cast p2, LAN;

    const/4 v0, 0x0

    iget-object v1, p0, LKQ;->b:Ljm;

    if-nez p2, :cond_0

    invoke-static {p1}, Ljm;->a(I)Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {v1, p1, v0}, Ljm;->g(ILjava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ljm;->b(I)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v2, p0, LGo;->e:Z

    if-eqz v2, :cond_2

    iget-object v0, p0, LGo;->f:Ljava/lang/Object;

    check-cast v0, LdZ0;

    iget-object v2, p0, LGo;->d:LEo;

    invoke-interface {v0, v2, p2}, LdZ0;->h(Ljava/lang/Object;LAN;)LAN;

    move-result-object v0

    :cond_2
    const/high16 v2, 0x3f800000    # 1.0f

    :try_start_0
    invoke-virtual {v1, v2}, Ljm;->i(F)V

    if-eqz v0, :cond_3

    move-object p2, v0

    :cond_3
    invoke-virtual {v1, p1, p2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LAN;->h(LAN;)V

    :cond_4
    :goto_0
    return-void

    :catchall_0
    move-exception p1

    invoke-static {v0}, LAN;->h(LAN;)V

    throw p1

    :pswitch_0
    check-cast p2, LAN;

    iget-object v0, p0, LGo;->f:Ljava/lang/Object;

    check-cast v0, LHo;

    iget-object v0, v0, LHo;->b:LdZ0;

    :try_start_1
    invoke-static {}, Lpe0;->F()V

    invoke-static {p1}, Ljm;->a(I)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v2, 0x0

    iget-object v3, p0, LKQ;->b:Ljm;

    if-nez p2, :cond_6

    if-eqz v1, :cond_5

    :try_start_2
    invoke-virtual {v3, p1, v2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto/16 :goto_8

    :cond_5
    :goto_1
    invoke-static {}, Lpe0;->F()V

    goto/16 :goto_7

    :cond_6
    :try_start_3
    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVy;

    invoke-interface {v4}, LVy;->j()Z

    move-result v4

    if-nez v4, :cond_e

    const/16 v4, 0x8

    invoke-static {p1, v4}, Ljm;->l(II)Z

    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v4, :cond_7

    goto :goto_6

    :cond_7
    iget-object v4, p0, LGo;->d:LEo;

    if-nez v1, :cond_a

    :try_start_4
    invoke-interface {v0, v4}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-eqz v5, :cond_a

    :try_start_5
    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LVy;

    invoke-interface {v6}, LVy;->W()LMv1;

    move-result-object v6

    invoke-virtual {v5}, LAN;->p()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LVy;

    invoke-interface {v7}, LVy;->W()LMv1;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lts0;

    iget-boolean v8, v8, Lts0;->c:Z

    if-nez v8, :cond_9

    check-cast v7, Lts0;

    iget v7, v7, Lts0;->a:I

    check-cast v6, Lts0;

    iget v6, v6, Lts0;->a:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-lt v7, v6, :cond_8

    goto :goto_2

    :cond_8
    :try_start_6
    invoke-virtual {v5}, LAN;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_3

    :cond_9
    :goto_2
    :try_start_7
    invoke-virtual {v3, p1, v5}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    invoke-virtual {v5}, LAN;->close()V

    goto :goto_1

    :catchall_2
    move-exception p1

    invoke-virtual {v5}, LAN;->close()V

    throw p1

    :cond_a
    :goto_3
    iget-boolean v5, p0, LGo;->e:Z

    if-eqz v5, :cond_b

    invoke-interface {v0, v4, p2}, LdZ0;->h(Ljava/lang/Object;LAN;)LAN;

    move-result-object v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :cond_b
    if-eqz v1, :cond_c

    const/high16 v0, 0x3f800000    # 1.0f

    :try_start_9
    invoke-virtual {v3, v0}, Ljm;->i(F)V

    goto :goto_4

    :catchall_3
    move-exception p1

    goto :goto_5

    :cond_c
    :goto_4
    if-eqz v2, :cond_d

    move-object p2, v2

    :cond_d
    invoke-virtual {v3, p1, p2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :try_start_a
    invoke-static {v2}, LAN;->h(LAN;)V

    goto :goto_1

    :goto_5
    invoke-static {v2}, LAN;->h(LAN;)V

    throw p1

    :cond_e
    :goto_6
    invoke-virtual {v3, p1, p2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    goto :goto_1

    :goto_7
    return-void

    :goto_8
    invoke-static {}, Lpe0;->F()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
