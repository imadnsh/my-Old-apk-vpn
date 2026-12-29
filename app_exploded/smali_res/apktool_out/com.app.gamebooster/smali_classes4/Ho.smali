.class public LHo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final synthetic a:I

.field public final b:LdZ0;

.field public final c:LwN;

.field public final d:Lus1;


# direct methods
.method public synthetic constructor <init>(Lgz2;LwN;Lus1;I)V
    .locals 0

    iput p4, p0, LHo;->a:I

    iput-object p1, p0, LHo;->b:LdZ0;

    iput-object p2, p0, LHo;->c:LwN;

    iput-object p3, p0, LHo;->d:Lus1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 12

    iget v0, p0, LHo;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "EncodedMemoryCacheProducer"

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    move-object v1, p2

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->c:Lys1;

    invoke-interface {v1, p2, v0}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    move-object v2, p2

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->a:LIr0;

    iget-object v3, p0, LHo;->c:LwN;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v3, v2}, LwN;->F(Landroid/net/Uri;)LtU1;

    move-result-object v2

    move-object v3, p2

    check-cast v3, LDm;

    iget-object v3, v3, LDm;->a:LIr0;

    const/4 v4, 0x4

    invoke-virtual {v3, v4}, LIr0;->c(I)Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v4, p0, LHo;->b:LdZ0;

    const/4 v5, 0x0

    if-eqz v3, :cond_0

    :try_start_1
    invoke-interface {v4, v2}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_8

    :cond_0
    move-object v3, v5

    :goto_0
    const-string v6, "memory_encoded"

    const/4 v7, 0x1

    const-string v8, "cached_value_found"

    if-eqz v3, :cond_2

    :try_start_2
    new-instance v2, LF00;

    invoke-direct {v2, v3}, LF00;-><init>(LAN;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-interface {v1, p2, v0}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    const-string v4, "true"

    invoke-static {v8, v4}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v5

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_1
    :goto_1
    invoke-interface {v1, p2, v0, v5}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {v1, p2, v0, v7}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    check-cast p2, LDm;

    const-string v0, "default"

    invoke-virtual {p2, v6, v0}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2}, Ljm;->i(F)V

    invoke-virtual {p1, v7, v2}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v2}, LF00;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-virtual {v3}, LAN;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_2
    invoke-static {}, Lpe0;->F()V

    goto :goto_6

    :catchall_2
    move-exception p1

    goto :goto_7

    :goto_3
    :try_start_6
    invoke-virtual {v2}, LF00;->close()V

    throw p1

    :cond_2
    move-object v9, p2

    check-cast v9, LDm;

    iget-object v9, v9, LDm;->e:LHr0;

    iget v9, v9, LHr0;->a:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    const/4 v10, 0x3

    const-string v11, "false"

    if-lt v9, v10, :cond_4

    :try_start_7
    invoke-interface {v1, p2, v0}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-static {v8, v11}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v2

    goto :goto_4

    :cond_3
    move-object v2, v5

    :goto_4
    invoke-interface {v1, p2, v0, v2}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    const/4 v2, 0x0

    invoke-interface {v1, p2, v0, v2}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string v0, "nil-result"

    check-cast p2, LDm;

    invoke-virtual {p2, v6, v0}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v7, v5}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_5
    :try_start_8
    invoke-static {v3}, LAN;->h(LAN;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    goto :goto_2

    :cond_4
    :try_start_9
    new-instance v6, LG00;

    move-object v7, p2

    check-cast v7, LDm;

    iget-object v7, v7, LDm;->a:LIr0;

    const/16 v9, 0x8

    invoke-virtual {v7, v9}, LIr0;->c(I)Z

    move-result v7

    move-object v9, p2

    check-cast v9, LDm;

    iget-object v9, v9, LDm;->l:Lzr0;

    iget-object v9, v9, Lzr0;->u:Lne0;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v6, p1, v4, v2, v7}, LG00;-><init>(Ljm;LdZ0;LtU1;Z)V

    invoke-interface {v1, p2, v0}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-static {v8, v11}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v5

    :cond_5
    invoke-interface {v1, p2, v0, v5}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    iget-object p1, p0, LHo;->d:Lus1;

    invoke-interface {p1, v6, p2}, Lus1;->b(Ljm;Lvs1;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    goto :goto_5

    :goto_6
    return-void

    :goto_7
    :try_start_a
    invoke-static {v3}, LAN;->h(LAN;)V

    throw p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :goto_8
    invoke-static {}, Lpe0;->F()V

    throw p1

    :pswitch_0
    :try_start_b
    invoke-static {}, Lpe0;->F()V

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v0, v0, LDm;->c:Lys1;

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p2, v1}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    move-object v1, p2

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->a:LIr0;

    move-object v2, p2

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->d:Ljava/lang/Object;

    iget-object v3, p0, LHo;->c:LwN;

    invoke-virtual {v3, v1, v2}, LwN;->E(LIr0;Ljava/lang/Object;)LEo;

    move-result-object v1

    move-object v2, p2

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->a:LIr0;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LIr0;->c(I)Z

    move-result v2

    const/4 v4, 0x0

    if-eqz v2, :cond_6

    iget-object v2, p0, LHo;->b:LdZ0;

    invoke-interface {v2, v1}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    goto :goto_9

    :catchall_3
    move-exception p1

    goto/16 :goto_e

    :cond_6
    move-object v2, v4

    :goto_9
    const-string v5, "memory_bitmap"

    const-string v6, "cached_value_found"

    if-eqz v2, :cond_9

    :try_start_c
    invoke-virtual {v2}, LAN;->p()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lir0;

    invoke-interface {v7}, Lir0;->getExtras()Ljava/util/Map;

    move-result-object v7

    move-object v8, p2

    check-cast v8, LDm;

    invoke-virtual {v8, v7}, LDm;->i(Ljava/util/Map;)V

    invoke-virtual {v2}, LAN;->p()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LVy;

    invoke-interface {v7}, LVy;->W()LMv1;

    move-result-object v7

    check-cast v7, Lts0;

    iget-boolean v7, v7, Lts0;->c:Z

    if-eqz v7, :cond_8

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v0, p2, v9}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_7

    const-string v9, "true"

    invoke-static {v6, v9}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v9

    goto :goto_a

    :cond_7
    move-object v9, v4

    :goto_a
    invoke-interface {v0, p2, v8, v9}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v0, p2, v8, v3}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    invoke-virtual {p0}, LHo;->c()Ljava/lang/String;

    move-result-object v8

    move-object v9, p2

    check-cast v9, LDm;

    invoke-virtual {v9, v5, v8}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-virtual {p1, v8}, Ljm;->i(F)V

    :cond_8
    invoke-virtual {p1, v7, v2}, Ljm;->g(ILjava/lang/Object;)V

    invoke-virtual {v2}, LAN;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    if-eqz v7, :cond_9

    :goto_b
    invoke-static {}, Lpe0;->F()V

    goto :goto_d

    :cond_9
    :try_start_d
    move-object v2, p2

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->e:LHr0;

    iget v2, v2, LHr0;->a:I
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    const/4 v7, 0x4

    const-string v8, "false"

    if-lt v2, v7, :cond_b

    :try_start_e
    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, p2, v2}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-static {v6, v8}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v2

    goto :goto_c

    :cond_a
    move-object v2, v4

    :goto_c
    invoke-interface {v0, p2, v1, v2}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v0, p2, v1, v2}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    invoke-virtual {p0}, LHo;->c()Ljava/lang/String;

    move-result-object v0

    check-cast p2, LDm;

    invoke-virtual {p2, v5, v0}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v3, v4}, Ljm;->g(ILjava/lang/Object;)V

    goto :goto_b

    :cond_b
    move-object v2, p2

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->a:LIr0;

    const/4 v3, 0x2

    invoke-virtual {v2, v3}, LIr0;->c(I)Z

    move-result v2

    invoke-virtual {p0, p1, v1, v2}, LHo;->e(Ljm;LEo;Z)Ljm;

    move-result-object p1

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, LHo;->d()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, p2, v2}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-static {v6, v8}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v4

    :cond_c
    invoke-interface {v0, p2, v1, v4}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-static {}, Lpe0;->F()V

    iget-object v0, p0, LHo;->d:Lus1;

    invoke-interface {v0, p1, p2}, Lus1;->b(Ljm;Lvs1;)V

    invoke-static {}, Lpe0;->F()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    goto :goto_b

    :goto_d
    return-void

    :goto_e
    invoke-static {}, Lpe0;->F()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public c()Ljava/lang/String;
    .locals 1

    const-string v0, "pipe_bg"

    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "BitmapMemoryCacheProducer"

    return-object v0
.end method

.method public e(Ljm;LEo;Z)Ljm;
    .locals 1

    new-instance v0, LGo;

    invoke-direct {v0, p0, p1, p2, p3}, LGo;-><init>(LHo;Ljm;LEo;Z)V

    return-object v0
.end method
