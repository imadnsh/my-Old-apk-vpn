.class public final LBs1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/ContentResolver;

.field public final b:Lxs1;

.field public final c:LCg2;

.field public final d:Z

.field public final e:LHU1;

.field public final f:LBV;

.field public final g:Z

.field public final h:LPr0;

.field public final i:Ljava/util/Set;

.field public final j:Ljava/util/LinkedHashMap;

.field public final k:Lv42;

.field public final l:Lv42;

.field public final m:Lv42;

.field public final n:Lv42;

.field public final o:Lv42;

.field public final p:Lv42;

.field public final q:Lv42;

.field public final r:Lv42;

.field public final s:Lv42;

.field public final t:Lv42;

.field public final u:Lv42;

.field public final v:Lv42;

.field public final w:Lv42;

.field public final x:Lv42;

.field public final y:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/ContentResolver;Lxs1;LCg2;ZLHU1;LBV;ZLJ21;Ljava/util/Set;)V
    .locals 1

    const-string v0, "contentResolver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "producerFactory"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkFetcher"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadHandoffProducerQueue"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "downsampleMode"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageTranscoderFactory"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBs1;->a:Landroid/content/ContentResolver;

    iput-object p2, p0, LBs1;->b:Lxs1;

    iput-object p3, p0, LBs1;->c:LCg2;

    iput-boolean p4, p0, LBs1;->d:Z

    iput-object p5, p0, LBs1;->e:LHU1;

    iput-object p6, p0, LBs1;->f:LBV;

    iput-boolean p7, p0, LBs1;->g:Z

    iput-object p8, p0, LBs1;->h:LPr0;

    iput-object p9, p0, LBs1;->i:Ljava/util/Set;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LBs1;->j:Ljava/util/LinkedHashMap;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance p1, LAs1;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0x11

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->k:Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->l:Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->m:Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x5

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->n:Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x6

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->o:Lv42;

    new-instance p1, LAs1;

    const/4 p2, 0x7

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->p:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0x8

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->q:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0x9

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->r:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0xa

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->s:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0xb

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->t:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0xc

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->u:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0xd

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->v:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0xe

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->w:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0xf

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->x:Lv42;

    new-instance p1, LAs1;

    const/16 p2, 0x10

    invoke-direct {p1, p0, p2}, LAs1;-><init>(LBs1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBs1;->y:Lv42;

    return-void
.end method


# virtual methods
.method public final a(LIr0;)Lus1;
    .locals 4

    invoke-static {}, Lpe0;->F()V

    iget-object v0, p1, LIr0;->b:Landroid/net/Uri;

    const-string v1, "getSourceUri(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v1, p1, LIr0;->c:I

    if-eqz v1, :cond_6

    iget-object v2, p0, LBs1;->s:Lv42;

    iget-object v3, p0, LBs1;->u:Lv42;

    packed-switch v1, :pswitch_data_0

    iget-object p1, p0, LBs1;->i:Ljava/util/Set;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p1}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-static {v0}, LTk1;->a(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Unsupported uri scheme! Uri is: "

    invoke-static {v1, v0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    iget-object p1, p0, LBs1;->v:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :pswitch_1
    iget-object p1, p0, LBs1;->y:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :pswitch_2
    iget-object p1, p0, LBs1;->w:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :pswitch_3
    iget-object p1, p0, LBs1;->x:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :pswitch_4
    invoke-virtual {p1}, LIr0;->a()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :cond_1
    iget-object p1, p0, LBs1;->a:Landroid/content/ContentResolver;

    invoke-virtual {p1, v0}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, LKY0;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    const-string v1, "video/"

    invoke-static {p1, v1, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :cond_3
    iget-object p1, p0, LBs1;->t:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :pswitch_5
    invoke-virtual {p1}, LIr0;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :cond_4
    iget-object p1, p0, LBs1;->r:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :pswitch_6
    invoke-virtual {p1}, LIr0;->a()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :cond_5
    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    :cond_6
    iget-object p1, p0, LBs1;->k:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lus1;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(LIr0;)Lus1;
    .locals 4

    iget-object v0, p1, LIr0;->l:LHr0;

    iget v0, v0, LHr0;->a:I

    const/4 v1, 0x3

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    iget v0, p1, LIr0;->c:I

    const-string v2, "getValue(...)"

    if-eqz v0, :cond_3

    const/4 v3, 0x2

    if-eq v0, v3, :cond_2

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p1, LIr0;->b:Landroid/net/Uri;

    const-string v0, "getSourceUri(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1}, LTk1;->a(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unsupported uri scheme for encoded image fetch! Uri is: "

    invoke-static {v1, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_1
    iget-object p1, p0, LBs1;->o:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lus1;

    return-object p1

    :cond_3
    iget-object p1, p0, LBs1;->m:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lus1;

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final declared-synchronized c(Lus1;)Lus1;
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LBs1;->j:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lus1;

    if-nez v0, :cond_0

    iget-object v0, p0, LBs1;->b:Lxs1;

    new-instance v1, LmU;

    iget-object v2, v0, Lxs1;->o:Lmo1;

    iget-object v0, v0, Lxs1;->i:LV20;

    check-cast v0, LsN;

    iget-object v0, v0, LsN;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ExecutorService;

    invoke-direct {v1, p1, v2, v0}, LmU;-><init>(Lus1;Lmo1;Ljava/util/concurrent/Executor;)V

    iget-object v0, p0, LBs1;->b:Lxs1;

    new-instance v2, LmU;

    iget-object v3, v0, Lxs1;->m:Lgz2;

    iget-object v0, v0, Lxs1;->n:LwN;

    const/4 v4, 0x3

    invoke-direct {v2, v3, v0, v1, v4}, LmU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v0, p0, LBs1;->j:Ljava/util/LinkedHashMap;

    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final d(Lus1;)Lus1;
    .locals 5

    new-instance v0, LHo;

    iget-object v1, p0, LBs1;->b:Lxs1;

    iget-object v2, v1, Lxs1;->m:Lgz2;

    iget-object v3, v1, Lxs1;->n:LwN;

    const/4 v4, 0x0

    invoke-direct {v0, v2, v3, p1, v4}, LHo;-><init>(Lgz2;LwN;Lus1;I)V

    new-instance p1, LFo;

    invoke-direct {p1, v3, v0}, LFo;-><init>(LwN;LHo;)V

    new-instance v0, LW92;

    iget-object v2, p0, LBs1;->e:LHU1;

    invoke-direct {v0, p1, v2}, LW92;-><init>(Lus1;LHU1;)V

    new-instance p1, LDo;

    iget-object v1, v1, Lxs1;->m:Lgz2;

    const-string v2, "memoryCache"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "cacheKeyFactory"

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-direct {p1, v1, v3, v0, v2}, LHo;-><init>(Lgz2;LwN;Lus1;I)V

    return-object p1
.end method

.method public final e(Lus1;)Lus1;
    .locals 11

    const-string v0, "inputProducer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lpe0;->F()V

    new-instance v1, LFM;

    iget-object v0, p0, LBs1;->b:Lxs1;

    iget-object v2, v0, Lxs1;->d:LYf0;

    iget-object v3, v0, Lxs1;->i:LV20;

    check-cast v3, LsN;

    iget-object v3, v3, LsN;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ExecutorService;

    iget-object v4, v0, Lxs1;->e:Lcr0;

    iget-object v5, v0, Lxs1;->f:LGU1;

    iget-object v6, v0, Lxs1;->g:LBV;

    iget-boolean v7, v0, Lxs1;->h:Z

    iget v9, v0, Lxs1;->q:I

    iget-object v10, v0, Lxs1;->p:LT41;

    move-object v8, p1

    invoke-direct/range {v1 .. v10}, LFM;-><init>(LYf0;Ljava/util/concurrent/Executor;Lcr0;LGU1;LBV;ZLus1;ILT41;)V

    invoke-virtual {p0, v1}, LBs1;->d(Lus1;)Lus1;

    move-result-object p1

    return-object p1
.end method

.method public final f(LzQ0;[LBa2;)Lus1;
    .locals 5

    invoke-virtual {p0, p1}, LBs1;->g(Lus1;)LFo;

    move-result-object p1

    new-instance v0, Lg6;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lg6;-><init>(Lus1;I)V

    iget-object p1, p0, LBs1;->b:Lxs1;

    const/4 v1, 0x1

    iget-object v2, p0, LBs1;->h:LPr0;

    invoke-virtual {p1, v0, v1, v2}, Lxs1;->a(Lus1;ZLPr0;)LEH1;

    move-result-object v0

    new-instance v3, Lqa2;

    iget-object v4, p1, Lxs1;->i:LV20;

    check-cast v4, LsN;

    iget-object v4, v4, LsN;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ExecutorService;

    invoke-direct {v3, v4, v0}, Lqa2;-><init>(Ljava/util/concurrent/Executor;LEH1;)V

    new-instance v0, Lg6;

    invoke-direct {v0, p2}, Lg6;-><init>([LBa2;)V

    invoke-virtual {p1, v0, v1, v2}, Lxs1;->a(Lus1;ZLPr0;)LEH1;

    move-result-object p1

    new-instance p2, LW92;

    invoke-direct {p2, p1, v3}, LW92;-><init>(LEH1;Lqa2;)V

    invoke-virtual {p0, p2}, LBs1;->e(Lus1;)Lus1;

    move-result-object p1

    return-object p1
.end method

.method public final g(Lus1;)LFo;
    .locals 5

    iget-boolean v0, p0, LBs1;->g:Z

    iget-object v1, p0, LBs1;->b:Lxs1;

    if-eqz v0, :cond_0

    invoke-static {}, Lpe0;->F()V

    new-instance v0, LmU;

    iget-object v2, v1, Lxs1;->k:Lm32;

    iget-object v3, v1, Lxs1;->n:LwN;

    const/4 v4, 0x1

    invoke-direct {v0, v2, v3, p1, v4}, LmU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p1, LmU;

    const/4 v4, 0x0

    invoke-direct {p1, v2, v3, v0, v4}, LmU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    :cond_0
    new-instance v0, LHo;

    iget-object v2, v1, Lxs1;->l:Lgz2;

    iget-object v1, v1, Lxs1;->n:LwN;

    const/4 v3, 0x1

    invoke-direct {v0, v2, v1, p1, v3}, LHo;-><init>(Lgz2;LwN;Lus1;I)V

    new-instance p1, LFo;

    invoke-direct {p1, v1, v0}, LFo;-><init>(LwN;Lus1;)V

    return-object p1
.end method
