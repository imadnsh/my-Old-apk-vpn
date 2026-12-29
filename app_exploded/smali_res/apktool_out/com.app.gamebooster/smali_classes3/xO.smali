.class public final LxO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LcQ0;


# static fields
.field public static final o:LSM;


# instance fields
.field public final a:LtO;

.field public final b:LFk0;

.field public final c:LXO;

.field public final d:Ljava/util/HashMap;

.field public final e:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public f:LwY0;

.field public g:LHS;

.field public h:Landroid/os/Handler;

.field public i:Lzk0;

.field public j:LCk0;

.field public k:Landroid/net/Uri;

.field public l:Lyk0;

.field public m:Z

.field public n:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LSM;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LSM;-><init>(I)V

    sput-object v0, LxO;->o:LSM;

    return-void
.end method

.method public constructor <init>(LtO;LXO;LFk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LxO;->a:LtO;

    iput-object p3, p0, LxO;->b:LFk0;

    iput-object p2, p0, LxO;->c:LXO;

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, LxO;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LxO;->d:Ljava/util/HashMap;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LxO;->n:J

    return-void
.end method


# virtual methods
.method public final a(LeQ0;JJZ)V
    .locals 11

    check-cast p1, Lam1;

    new-instance v1, LYP0;

    iget-wide p2, p1, Lam1;->a:J

    iget-object p1, p1, Lam1;->d:LI02;

    iget-object p1, p1, LI02;->c:Landroid/net/Uri;

    move-wide p1, p4

    invoke-direct {v1, p1, p2}, LYP0;-><init>(J)V

    iget-object p1, p0, LxO;->c:LXO;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LxO;->f:LwY0;

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v2, 0x4

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v0 .. v10}, LwY0;->b(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public final b(ZLandroid/net/Uri;)Lyk0;
    .locals 4

    iget-object v0, p0, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LwO;

    iget-object v1, v1, LwO;->d:Lyk0;

    if-eqz v1, :cond_5

    if-eqz p1, :cond_5

    iget-object p1, p0, LxO;->k:Landroid/net/Uri;

    invoke-virtual {p2, p1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, LxO;->j:LCk0;

    iget-object p1, p1, LCk0;->e:Ljava/util/List;

    const/4 v2, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_3

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LBk0;

    iget-object v3, v3, LBk0;->a:Landroid/net/Uri;

    invoke-virtual {p2, v3}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object p1, p0, LxO;->l:Lyk0;

    if-eqz p1, :cond_0

    iget-boolean p1, p1, Lyk0;->o:Z

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    iput-object p2, p0, LxO;->k:Landroid/net/Uri;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwO;

    iget-object v2, p1, LwO;->d:Lyk0;

    if-eqz v2, :cond_1

    iget-boolean v3, v2, Lyk0;->o:Z

    if-eqz v3, :cond_1

    iput-object v2, p0, LxO;->l:Lyk0;

    iget-object p1, p0, LxO;->i:Lzk0;

    invoke-virtual {p1, v2}, Lzk0;->w(Lyk0;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p2}, LxO;->c(Landroid/net/Uri;)Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {p1, v2}, LwO;->g(Landroid/net/Uri;)V

    goto :goto_1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwO;

    iget-object p2, p1, LwO;->d:Lyk0;

    iget-boolean v0, p1, LwO;->k:Z

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    const/4 v0, 0x1

    iput-boolean v0, p1, LwO;->k:Z

    if-eqz p2, :cond_5

    iget-boolean p2, p2, Lyk0;->o:Z

    if-nez p2, :cond_5

    invoke-virtual {p1, v0}, LwO;->d(Z)V

    :cond_5
    :goto_2
    return-object v1
.end method

.method public final c(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 3

    iget-object v0, p0, LxO;->l:Lyk0;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lyk0;->v:Lxk0;

    iget-boolean v1, v1, Lxk0;->e:Z

    if-eqz v1, :cond_1

    iget-object v0, v0, Lyk0;->t:Lrs0;

    check-cast v0, LlG1;

    invoke-virtual {v0, p1}, LlG1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Luk0;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object p1

    iget-wide v1, v0, Luk0;->b:J

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "_HLS_msn"

    invoke-virtual {p1, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    iget v0, v0, Luk0;->c:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const-string v1, "_HLS_part"

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object p1

    :cond_1
    return-object p1
.end method

.method public final d(Landroid/net/Uri;)Z
    .locals 7

    iget-object v0, p0, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwO;

    iget-object v0, p1, LwO;->d:Lyk0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iget-object v2, p1, LwO;->d:Lyk0;

    iget-wide v2, v2, Lyk0;->u:J

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v2

    const-wide/16 v4, 0x7530

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    iget-object v4, p1, LwO;->d:Lyk0;

    iget-boolean v5, v4, Lyk0;->o:Z

    const/4 v6, 0x1

    if-nez v5, :cond_2

    iget v4, v4, Lyk0;->d:I

    const/4 v5, 0x2

    if-eq v4, v5, :cond_2

    if-eq v4, v6, :cond_2

    iget-wide v4, p1, LwO;->e:J

    add-long/2addr v4, v2

    cmp-long p1, v4, v0

    if-lez p1, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_1
    return v6
.end method

.method public final e(LeQ0;JJ)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lam1;

    iget-object v2, v1, Lam1;->f:Ljava/lang/Object;

    check-cast v2, LDk0;

    instance-of v3, v2, Lyk0;

    if-eqz v3, :cond_0

    iget-object v4, v2, LDk0;->a:Ljava/lang/String;

    sget-object v5, LCk0;->n:LCk0;

    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v7

    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v5, "0"

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    const-string v5, "application/x-mpegURL"

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setContainerMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v8

    new-instance v6, LBk0;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v6 .. v12}, LBk0;-><init>(Landroid/net/Uri;Landroidx/media3/common/Format;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    new-instance v7, LCk0;

    sget-object v9, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const/16 v17, 0x0

    sget-object v18, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    const-string v8, ""

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object v11, v9

    move-object v12, v9

    move-object v13, v9

    move-object v14, v9

    move-object/from16 v19, v9

    invoke-direct/range {v7 .. v19}, LCk0;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/media3/common/Format;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;)V

    goto :goto_0

    :cond_0
    move-object v7, v2

    check-cast v7, LCk0;

    :goto_0
    iput-object v7, v0, LxO;->j:LCk0;

    iget-object v4, v7, LCk0;->e:Ljava/util/List;

    const/4 v5, 0x0

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LBk0;

    iget-object v4, v4, LBk0;->a:Landroid/net/Uri;

    iput-object v4, v0, LxO;->k:Landroid/net/Uri;

    iget-object v4, v0, LxO;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v6, LvO;

    invoke-direct {v6, v0}, LvO;-><init>(LxO;)V

    invoke-virtual {v4, v6}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v7, LCk0;->d:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    move v7, v5

    :goto_1
    if-ge v7, v6, :cond_1

    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/net/Uri;

    new-instance v9, LwO;

    invoke-direct {v9, v0, v8}, LwO;-><init>(LxO;Landroid/net/Uri;)V

    iget-object v10, v0, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v10, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_1
    new-instance v9, LYP0;

    iget-object v1, v1, Lam1;->d:LI02;

    iget-object v1, v1, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v6, p4

    invoke-direct {v9, v6, v7}, LYP0;-><init>(J)V

    iget-object v1, v0, LxO;->d:Ljava/util/HashMap;

    iget-object v4, v0, LxO;->k:Landroid/net/Uri;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LwO;

    if-eqz v3, :cond_2

    check-cast v2, Lyk0;

    invoke-virtual {v1, v2, v9}, LwO;->h(Lyk0;LYP0;)V

    goto :goto_2

    :cond_2
    invoke-virtual {v1, v5}, LwO;->d(Z)V

    :goto_2
    iget-object v1, v0, LxO;->c:LXO;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v8, v0, LxO;->f:LwY0;

    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v10, 0x4

    const/4 v11, -0x1

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-virtual/range {v8 .. v18}, LwY0;->d(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public final s(LeQ0;JJLjava/io/IOException;I)LXP0;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v12, p6

    move-object/from16 v1, p1

    check-cast v1, Lam1;

    new-instance v2, LYP0;

    iget-wide v3, v1, Lam1;->a:J

    iget-object v3, v1, Lam1;->d:LI02;

    iget-object v3, v3, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v3, p4

    invoke-direct {v2, v3, v4}, LYP0;-><init>(J)V

    iget v3, v1, Lam1;->c:I

    iget-object v1, v0, LxO;->c:LXO;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, v12, Landroidx/media3/common/ParserException;

    const/4 v4, 0x1

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    if-nez v1, :cond_2

    instance-of v1, v12, Ljava/io/FileNotFoundException;

    if-nez v1, :cond_2

    instance-of v1, v12, Landroidx/media3/datasource/HttpDataSource$CleartextNotPermittedException;

    if-nez v1, :cond_2

    instance-of v1, v12, Landroidx/media3/exoplayer/upstream/Loader$UnexpectedLoaderException;

    if-nez v1, :cond_2

    sget v1, Landroidx/media3/datasource/DataSourceException;->b:I

    move-object v1, v12

    :goto_0
    if-eqz v1, :cond_1

    instance-of v7, v1, Landroidx/media3/datasource/DataSourceException;

    if-eqz v7, :cond_0

    move-object v7, v1

    check-cast v7, Landroidx/media3/datasource/DataSourceException;

    iget v7, v7, Landroidx/media3/datasource/DataSourceException;->a:I

    const/16 v8, 0x7d8

    if-ne v7, v8, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    goto :goto_0

    :cond_1
    add-int/lit8 v1, p7, -0x1

    mul-int/lit16 v1, v1, 0x3e8

    const/16 v7, 0x1388

    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    move-result v1

    int-to-long v7, v1

    move-wide v14, v7

    goto :goto_2

    :cond_2
    :goto_1
    move-wide v14, v5

    :goto_2
    cmp-long v1, v14, v5

    const/4 v5, 0x0

    if-nez v1, :cond_3

    move v13, v4

    goto :goto_3

    :cond_3
    move v13, v5

    :goto_3
    iget-object v1, v0, LxO;->f:LwY0;

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v4, -0x1

    move v6, v5

    const/4 v5, 0x0

    move v7, v6

    const/4 v6, 0x0

    move/from16 v16, v7

    const/4 v7, 0x0

    move/from16 v0, v16

    invoke-virtual/range {v1 .. v13}, LwY0;->f(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    if-eqz v13, :cond_4

    sget-object v0, LHS;->i:LXP0;

    return-object v0

    :cond_4
    new-instance v1, LXP0;

    invoke-direct {v1, v0, v14, v15, v0}, LXP0;-><init>(IJZ)V

    return-object v1
.end method
