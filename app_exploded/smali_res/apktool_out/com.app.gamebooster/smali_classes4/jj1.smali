.class public final Ljj1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final p:LZi1;

.field public static volatile q:Ljj1;


# instance fields
.field public a:Ljava/lang/ref/WeakReference;

.field public final b:Lg02;

.field public final c:LuD1;

.field public final d:LuF;

.field public final e:Ljava/util/LinkedHashMap;

.field public f:LzZ1;

.field public g:Lvn;

.field public h:LWn1;

.field public i:Ljava/lang/String;

.field public volatile j:J

.field public final k:LRh;

.field public final l:LRQ1;

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/util/LinkedHashMap;

.field public o:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZi1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LZi1;-><init>(I)V

    sput-object v0, Ljj1;->p:LZi1;

    return-void
.end method

.method public constructor <init>()V
    .locals 20

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LXh1;

    new-instance v2, Lvj1;

    const/4 v9, 0x0

    const/16 v10, 0x7f

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v2 .. v10}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v3, Lvj1;

    const/4 v10, 0x0

    const/16 v11, 0x7f

    invoke-direct/range {v3 .. v11}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v4, Lvj1;

    const/4 v11, 0x0

    const/16 v12, 0x7f

    invoke-direct/range {v4 .. v12}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v5, Lvj1;

    const/4 v12, 0x0

    const/16 v13, 0x7f

    invoke-direct/range {v5 .. v13}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v6, Lvj1;

    const/4 v13, 0x0

    const/16 v14, 0x7f

    invoke-direct/range {v6 .. v14}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v7, Lvj1;

    const/4 v14, 0x0

    const/16 v15, 0x7f

    invoke-direct/range {v7 .. v15}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v8, Lvj1;

    const/4 v15, 0x0

    const/16 v16, 0x7f

    invoke-direct/range {v8 .. v16}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    new-instance v10, LXn1;

    const/16 v9, 0x7f

    const/4 v11, 0x0

    invoke-direct {v10, v11, v11, v12, v9}, LXn1;-><init>(IILjava/lang/String;I)V

    move v9, v11

    new-instance v11, LwD;

    invoke-direct {v11, v12, v12, v12}, LwD;-><init>(Lq81;Ljava/lang/String;Ljava/lang/String;)V

    const-string v16, ""

    const/16 v18, 0x0

    move v12, v9

    const/4 v9, 0x0

    move v13, v12

    sget-object v12, Lt00;->a:Lt00;

    move v14, v13

    const/4 v13, 0x0

    move v15, v14

    const/4 v14, 0x0

    move/from16 v17, v15

    const-string v15, "00:00:00"

    move/from16 v19, v17

    const/16 v17, 0x0

    invoke-direct/range {v1 .. v18}, LXh1;-><init>(Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/Map;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V

    invoke-static {v1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v1

    iput-object v1, v0, Ljj1;->b:Lg02;

    new-instance v2, LuD1;

    invoke-direct {v2, v1}, LuD1;-><init>(Lg02;)V

    iput-object v2, v0, Ljj1;->c:LuD1;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v1

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    invoke-static {v1, v2}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object v1

    invoke-static {v1}, LZI;->b(LHG;)LuF;

    move-result-object v1

    iput-object v1, v0, Ljj1;->d:LuF;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v2, v0, Ljj1;->e:Ljava/util/LinkedHashMap;

    const-string v2, ""

    iput-object v2, v0, Ljj1;->i:Ljava/lang/String;

    new-instance v2, LRh;

    const/4 v15, 0x0

    invoke-direct {v2, v15}, LRh;-><init>(I)V

    iput-object v2, v0, Ljj1;->k:LRh;

    new-instance v2, LRQ1;

    invoke-direct {v2, v1}, LRQ1;-><init>(LuF;)V

    iput-object v2, v0, Ljj1;->l:LRQ1;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Ljj1;->m:Ljava/lang/Object;

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, v0, Ljj1;->n:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static final a(Ljj1;LXn1;)Ljava/lang/Integer;
    .locals 1

    iget p0, p1, LXn1;->g:I

    if-gtz p0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p0, p1, LXn1;->f:Ljava/lang/Double;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p0

    invoke-static {p0, p1}, Lfk0;->k0(D)I

    move-result p0

    const/4 p1, 0x0

    const/16 v0, 0x64

    invoke-static {p0, p1, v0}, Lfk0;->r(III)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static e()V
    .locals 4

    sget-object v0, Llj1;->a:Llj1;

    monitor-enter v0

    :try_start_0
    sget-object v1, Llj1;->c:Lg02;

    sget-object v2, Ls00;->a:Ls00;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object v1, Llj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    sput-object v3, Llj1;->f:Ljava/lang/Integer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static f(Ljava/lang/String;)F
    .locals 2

    if-eqz p0, :cond_1

    const/16 v0, 0x2c

    const/16 v1, 0x2e

    invoke-static {p0, v0, v1}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object p0

    const-string v0, "[^0-9.]"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, ""

    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "replaceAll(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p0}, LD12;->g0(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method public final b(Lnj1;F)V
    .locals 7

    iget-object v0, p0, Ljj1;->m:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Ljj1;->n:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    const/16 v4, 0x28

    if-nez v2, :cond_1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_0

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance v5, LRh;

    invoke-direct {v5, v2}, LRh;-><init>(Ljava/util/List;)V

    invoke-interface {v1, p1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v5

    :cond_1
    check-cast v2, LRh;

    iget p1, v2, LRh;->c:I

    if-lt p1, v4, :cond_2

    invoke-virtual {v2}, LRh;->removeFirst()Ljava/lang/Object;

    :cond_2
    cmpg-float p1, p2, v3

    if-gez p1, :cond_3

    move p2, v3

    :cond_3
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {v2, p1}, LRh;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final c(LXn1;)V
    .locals 33

    move-object/from16 v1, p0

    move-object/from16 v11, p1

    const v0, 0x7f080186

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v0, v1, Ljj1;->l:LRQ1;

    iget-wide v4, v11, LXn1;->e:J

    iget-object v2, v0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, Lg02;

    const-wide/16 v6, 0x0

    cmp-long v6, v4, v6

    const/4 v7, 0x3

    const/4 v8, 0x0

    if-gtz v6, :cond_0

    goto :goto_0

    :cond_0
    const-wide v9, 0xe8d4a51000L

    cmp-long v6, v4, v9

    if-gez v6, :cond_1

    const/16 v6, 0x3e8

    int-to-long v9, v6

    mul-long/2addr v4, v9

    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    sub-long/2addr v9, v4

    const-wide/16 v4, 0x1388

    cmp-long v4, v9, v4

    if-ltz v4, :cond_2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v8, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v8, v4}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v2, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v2, LzZ1;

    if-eqz v2, :cond_3

    invoke-virtual {v2, v8}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    iget-object v2, v0, LRQ1;->a:Ljava/lang/Object;

    check-cast v2, LuF;

    new-instance v4, LQQ1;

    invoke-direct {v4, v0, v9, v10, v8}, LQQ1;-><init>(LRQ1;JLyF;)V

    invoke-static {v2, v8, v8, v4, v7}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v2

    iput-object v2, v0, LRQ1;->d:Ljava/lang/Object;

    :goto_0
    sget-object v0, Lnj1;->c:Lnj1;

    iget-object v2, v1, Ljj1;->m:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v4, v1, Ljj1;->n:Ljava/util/LinkedHashMap;

    invoke-virtual {v4, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRh;

    if-eqz v0, :cond_4

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_13

    :cond_4
    sget-object v0, Ls00;->a:Ls00;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit v2

    move-object v2, v0

    check-cast v2, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v2, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    float-to-double v9, v6

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v6, 0x2

    const/4 v12, 0x1

    if-ge v2, v6, :cond_6

    const-wide/16 v9, 0x0

    goto :goto_3

    :cond_6
    invoke-static {v12, v4}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v9

    invoke-static {v6, v4}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v13

    sub-double/2addr v9, v13

    invoke-static {v9, v10}, Ljava/lang/Math;->abs(D)D

    move-result-wide v9

    :goto_3
    invoke-static {v9, v10}, Lfk0;->k0(D)I

    move-result v2

    const/16 v21, 0x0

    if-gez v2, :cond_7

    move/from16 v14, v21

    goto :goto_4

    :cond_7
    move v14, v2

    :goto_4
    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    iget v4, v11, LXn1;->a:I

    int-to-float v4, v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v2, v4}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    iget v4, v11, LXn1;->a:I

    iget v9, v11, LXn1;->b:I

    iget-wide v7, v11, LXn1;->e:J

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v4, "|"

    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    iget-object v4, v1, Ljj1;->o:Ljava/lang/String;

    invoke-static {v4, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v2, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    float-to-double v7, v5

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_8
    invoke-static {v4}, Lsh0;->J(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_9

    move v2, v12

    goto :goto_6

    :cond_9
    move/from16 v2, v21

    :goto_6
    const-string v4, "OverlayMetricsManager"

    iget v5, v11, LXn1;->a:I

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const-string v7, "pingReceiver: ping="

    const-string v8, "ms jitter="

    const-string v9, "ms spikeDetected="

    invoke-static {v5, v7, v14, v8, v9}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v7, " historySize="

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget v0, v11, LXn1;->a:I

    int-to-float v0, v0

    iget v4, v11, LXn1;->b:I

    int-to-float v4, v4

    invoke-static {v0, v4}, LpY0;->k(FF)LvD;

    move-result-object v0

    iget-object v4, v1, Ljj1;->a:Ljava/lang/ref/WeakReference;

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Landroid/content/Context;

    move-object v13, v8

    goto :goto_7

    :cond_a
    const/4 v13, 0x0

    :goto_7
    if-nez v13, :cond_b

    return-void

    :cond_b
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const v22, 0x7f0600ed

    if-eqz v0, :cond_10

    if-eq v0, v12, :cond_f

    if-eq v0, v6, :cond_e

    const v4, 0x7f0600ea

    const/4 v10, 0x3

    if-eq v0, v10, :cond_c

    const/4 v5, 0x4

    if-ne v0, v5, :cond_d

    :cond_c
    :goto_8
    move v0, v4

    goto :goto_9

    :cond_d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_e
    const v4, 0x7f0604ab

    goto :goto_8

    :cond_f
    const v4, 0x7f060469

    goto :goto_8

    :cond_10
    move/from16 v0, v22

    :goto_9
    iget-object v4, v1, Ljj1;->b:Lg02;

    invoke-virtual {v4}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LXh1;

    iget-object v4, v4, LXh1;->j:LwD;

    iget-object v4, v4, LwD;->b:Lq81;

    sget-object v5, Lq81;->a:Lq81;

    if-ne v4, v5, :cond_11

    move/from16 v23, v12

    goto :goto_a

    :cond_11
    move/from16 v23, v21

    :goto_a
    iget-object v4, v1, Ljj1;->l:LRQ1;

    iget-object v4, v4, LRQ1;->c:Ljava/lang/Object;

    check-cast v4, LuD1;

    iget-object v4, v4, LuD1;->a:Lg02;

    invoke-virtual {v4}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v24

    iget-object v4, v1, Ljj1;->b:Lg02;

    :goto_b
    invoke-virtual {v4}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LXh1;

    iget v7, v6, LXh1;->m:I

    add-int v16, v7, v2

    const v7, 0x7f13013c

    if-nez v23, :cond_12

    if-nez v24, :cond_13

    :cond_12
    move/from16 v25, v2

    move-object/from16 v26, v4

    move-object/from16 v27, v5

    move-object/from16 v20, v6

    goto :goto_e

    :cond_13
    move-object v8, v6

    iget-object v6, v11, LXn1;->c:Ljava/lang/String;

    iget v9, v11, LXn1;->a:I

    move v10, v2

    new-instance v2, Lvj1;

    move-object/from16 v17, v4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    if-lez v9, :cond_14

    const-string v7, "ms"

    invoke-static {v9, v7}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    goto :goto_c

    :cond_14
    invoke-virtual {v13, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    const-string v9, "getString(...)"

    invoke-static {v7, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_c
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    move/from16 v18, v10

    const/16 v10, 0x24

    move-object/from16 v19, v5

    const/4 v5, 0x0

    move-object/from16 v20, v8

    const/4 v8, 0x0

    move-object/from16 v26, v17

    move/from16 v25, v18

    move-object/from16 v27, v19

    invoke-direct/range {v2 .. v10}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    :goto_d
    move-object/from16 v28, v3

    move-object v3, v2

    goto :goto_f

    :goto_e
    new-instance v2, Lvj1;

    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v13, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    const/16 v10, 0x2c

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v9, v4

    invoke-direct/range {v2 .. v10}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    goto :goto_d

    :goto_f
    if-eqz v23, :cond_16

    if-eqz v24, :cond_15

    goto :goto_11

    :cond_15
    move/from16 v10, v21

    :goto_10
    move-object v8, v13

    goto :goto_12

    :cond_16
    :goto_11
    move v10, v12

    goto :goto_10

    :goto_12
    invoke-virtual {v1}, Ljj1;->d()Ljava/util/LinkedHashMap;

    move-result-object v13

    const/16 v19, 0x0

    move-object/from16 v2, v20

    const v20, 0x3c67e

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object/from16 v17, v9

    const/4 v9, 0x0

    move/from16 v18, v12

    const/4 v12, 0x0

    move-object/from16 v29, v15

    move/from16 v15, v16

    const/16 v16, 0x0

    move-object/from16 v30, v17

    const/16 v17, 0x0

    move/from16 v31, v18

    const/16 v18, 0x0

    move/from16 v32, v0

    move-object/from16 v0, v29

    invoke-static/range {v2 .. v20}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v2

    move-object/from16 v3, v26

    move-object/from16 v4, v27

    invoke-virtual {v3, v4, v2}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_17

    iput-object v0, v1, Ljj1;->o:Ljava/lang/String;

    return-void

    :cond_17
    move-object/from16 v11, p1

    move-object v15, v0

    move-object v4, v3

    move/from16 v2, v25

    move-object/from16 v3, v28

    move-object/from16 v13, v30

    move/from16 v12, v31

    move/from16 v0, v32

    goto/16 :goto_b

    :goto_13
    monitor-exit v2

    throw v0
.end method

.method public final d()Ljava/util/LinkedHashMap;
    .locals 5

    iget-object v0, p0, Ljj1;->m:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Ljj1;->n:Ljava/util/LinkedHashMap;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    monitor-exit v0

    return-object v2

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final g(Lnj1;JLkotlin/jvm/functions/Function1;)V
    .locals 10

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "startJob: type="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " interval="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "ms"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "OverlayMetricsManager"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Ljj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZA0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v1, v2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    new-instance v3, Lfj1;

    const/4 v9, 0x0

    move-object v4, p0

    move-object v8, p1

    move-wide v5, p2

    move-object v7, p4

    invoke-direct/range {v3 .. v9}, Lfj1;-><init>(Ljj1;JLkotlin/jvm/functions/Function1;Lnj1;LyF;)V

    const/4 p1, 0x3

    iget-object p2, v4, Ljj1;->d:LuF;

    invoke-static {p2, v2, v2, v3, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    invoke-interface {v0, v8, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final h(Lnj1;Landroid/content/Context;)V
    .locals 5

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "startMetric: type="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "OverlayMetricsManager"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Ljj1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_c

    const-wide/16 v1, 0x7d0

    const/4 v3, 0x1

    if-eq p1, v3, :cond_b

    const/4 v4, 0x2

    if-eq p1, v4, :cond_5

    const/4 v4, 0x4

    if-eq p1, v4, :cond_4

    const/4 v4, 0x5

    if-eq p1, v4, :cond_1

    const/4 v4, 0x6

    if-eq p1, v4, :cond_0

    const/16 v0, 0x8

    if-eq p1, v0, :cond_1

    goto :goto_0

    :cond_0
    sget-object p1, Lnj1;->g:Lnj1;

    new-instance p2, Ldj1;

    invoke-direct {p2, v3, v0}, LP32;-><init>(ILyF;)V

    invoke-virtual {p0, p1, v1, v2, p2}, Ljj1;->g(Lnj1;JLkotlin/jvm/functions/Function1;)V

    return-void

    :cond_1
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Ljj1;->a:Ljava/lang/ref/WeakReference;

    iget-object p2, p0, Ljj1;->g:Lvn;

    if-nez p2, :cond_2

    new-instance p2, Lvn;

    invoke-direct {p2, p0}, Lvn;-><init>(Ljj1;)V

    iput-object p2, p0, Ljj1;->g:Lvn;

    :cond_2
    iget-object p2, p0, Ljj1;->g:Lvn;

    if-eqz p2, :cond_3

    iget-boolean v0, p2, Lvn;->b:Z

    if-nez v0, :cond_3

    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    iput-boolean v3, p2, Lvn;->b:Z

    :cond_3
    :goto_0
    return-void

    :cond_4
    sget-object p1, Lnj1;->e:Lnj1;

    new-instance v3, Lgj1;

    invoke-direct {v3, p2, v0}, Lgj1;-><init>(Landroid/content/Context;LyF;)V

    invoke-virtual {p0, p1, v1, v2, v3}, Ljj1;->g(Lnj1;JLkotlin/jvm/functions/Function1;)V

    return-void

    :cond_5
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Ljj1;->a:Ljava/lang/ref/WeakReference;

    iget-object p1, p0, Ljj1;->h:LWn1;

    if-nez p1, :cond_7

    sget-object p1, LwN;->g:LjU;

    if-eqz p1, :cond_6

    iget-object p1, p1, LjU;->b:Ljava/lang/Object;

    check-cast p1, LTs;

    iget-object p1, p1, LTs;->e:Ljava/lang/Object;

    check-cast p1, LsM1;

    const-class p2, LWn1;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v1

    new-instance v2, Lwl1;

    invoke-static {v1}, Lli;->Q0([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-direct {v2, v4, v1}, Lwl1;-><init>(ILjava/util/ArrayList;)V

    invoke-virtual {p1, p2, v2, v0}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LWn1;

    iput-object p1, p0, Ljj1;->h:LWn1;

    goto :goto_1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "KoinApplication has not been started"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_1
    iget-object p1, p0, Ljj1;->h:LWn1;

    const/4 p2, 0x3

    if-eqz p1, :cond_9

    iget-object v1, p1, LWn1;->d:LzZ1;

    if-eqz v1, :cond_8

    goto :goto_2

    :cond_8
    iget-object v1, p1, LWn1;->c:LuF;

    new-instance v2, LVn1;

    invoke-direct {v2, p1, v0}, LVn1;-><init>(LWn1;LyF;)V

    invoke-static {v1, v0, v0, v2, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v1

    iput-object v1, p1, LWn1;->d:LzZ1;

    :cond_9
    :goto_2
    sget-object p1, Lnj1;->c:Lnj1;

    iget-object v1, p0, Ljj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LZA0;

    if-eqz v2, :cond_a

    invoke-interface {v2, v0}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_a
    new-instance v2, Lcj1;

    invoke-direct {v2, p0, v0}, Lcj1;-><init>(Ljj1;LyF;)V

    iget-object v3, p0, Ljj1;->d:LuF;

    invoke-static {v3, v0, v0, v2, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p2

    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_b
    sget-object p1, Lnj1;->b:Lnj1;

    new-instance v3, Laj1;

    invoke-direct {v3, v0, p0, p2}, Laj1;-><init>(LyF;Ljj1;Landroid/content/Context;)V

    invoke-virtual {p0, p1, v1, v2, v3}, Ljj1;->g(Lnj1;JLkotlin/jvm/functions/Function1;)V

    return-void

    :cond_c
    iget-object p1, p0, Ljj1;->k:LRh;

    invoke-virtual {p1}, LRh;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_d

    sget-object v1, LvD;->a:LvD;

    invoke-virtual {p1, v1}, LRh;->addLast(Ljava/lang/Object;)V

    :cond_d
    sget-object p1, Lnj1;->a:Lnj1;

    new-instance v1, Lbj1;

    invoke-direct {v1, v0, p0, p2}, Lbj1;-><init>(LyF;Ljj1;Landroid/content/Context;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {p0, p1, v2, v3, v1}, Ljj1;->g(Lnj1;JLkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final i(Ljava/util/List;Lcom/app/gamebooster/features/overlay/OverlayService;)V
    .locals 1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnj1;

    invoke-virtual {p0, v0, p2}, Ljj1;->h(Lnj1;Landroid/content/Context;)V

    goto :goto_0

    :cond_0
    return-void
.end method
