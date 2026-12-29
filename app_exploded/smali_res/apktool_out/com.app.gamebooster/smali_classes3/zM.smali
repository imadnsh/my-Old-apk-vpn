.class public final LzM;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Class;

.field public final b:Ljava/util/List;

.field public final c:LZH1;

.field public final d:Ltq1;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/util/List;LZH1;Ltq1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzM;->a:Ljava/lang/Class;

    iput-object p4, p0, LzM;->b:Ljava/util/List;

    iput-object p5, p0, LzM;->c:LZH1;

    iput-object p6, p0, LzM;->d:Ltq1;

    new-instance p4, Ljava/lang/StringBuilder;

    const-string p5, "Failed DecodePath{"

    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "->"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo p1, "}"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LzM;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(IILdm;LIJ;LBg1;)LJH1;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    iget-object v7, v1, LzM;->d:Ltq1;

    invoke-interface {v7}, Ltq1;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    const-string v3, "Argument must not be null"

    invoke-static {v2, v3}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v6, v2

    check-cast v6, Ljava/util/List;

    move/from16 v3, p1

    move/from16 v4, p2

    move-object/from16 v2, p4

    move-object/from16 v5, p5

    :try_start_0
    invoke-virtual/range {v1 .. v6}, LzM;->b(LIJ;IILBg1;Ljava/util/List;)LJH1;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v7, v6}, Ltq1;->a(Ljava/lang/Object;)Z

    iget-object v3, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v3, LyM;

    iget v0, v0, Ldm;->b:I

    iget-object v4, v3, LyM;->a:LvM;

    invoke-interface {v2}, LJH1;->get()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v13

    const/4 v5, 0x4

    const/4 v6, 0x0

    if-eq v0, v5, :cond_0

    invoke-virtual {v4, v13}, LvM;->e(Ljava/lang/Class;)LId2;

    move-result-object v5

    iget-object v7, v3, LyM;->h:Lvh0;

    iget v8, v3, LyM;->l:I

    iget v9, v3, LyM;->m:I

    invoke-interface {v5, v7, v2, v8, v9}, LId2;->transform(Landroid/content/Context;LJH1;II)LJH1;

    move-result-object v7

    move-object v12, v5

    move-object v5, v7

    goto :goto_0

    :cond_0
    move-object v5, v2

    move-object v12, v6

    :goto_0
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1

    invoke-interface {v2}, LJH1;->recycle()V

    :cond_1
    iget-object v2, v4, LvM;->c:Lvh0;

    invoke-virtual {v2}, Lvh0;->a()LfG1;

    move-result-object v2

    iget-object v2, v2, LfG1;->d:LxZ1;

    invoke-interface {v5}, LJH1;->a()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v2, v7}, LxZ1;->R(Ljava/lang/Class;)LSH1;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v2, v4, LvM;->c:Lvh0;

    invoke-virtual {v2}, Lvh0;->a()LfG1;

    move-result-object v2

    iget-object v2, v2, LfG1;->d:LxZ1;

    invoke-interface {v5}, LJH1;->a()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v2, v6}, LxZ1;->R(Ljava/lang/Class;)LSH1;

    move-result-object v6

    if-eqz v6, :cond_2

    iget-object v2, v3, LyM;->o:LBg1;

    invoke-interface {v6, v2}, LSH1;->p(LBg1;)I

    move-result v2

    :goto_1
    move-object v15, v6

    goto :goto_2

    :cond_2
    new-instance v0, Lcom/bumptech/glide/Registry$NoResultEncoderAvailableException;

    invoke-interface {v5}, LJH1;->a()Ljava/lang/Class;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/bumptech/glide/Registry$NoResultEncoderAvailableException;-><init>(Ljava/lang/Class;)V

    throw v0

    :cond_3
    const/4 v2, 0x3

    goto :goto_1

    :goto_2
    iget-object v6, v3, LyM;->w:LKF0;

    invoke-virtual {v4}, LvM;->b()Ljava/util/ArrayList;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    :goto_3
    const/4 v11, 0x1

    if-ge v10, v8, :cond_5

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LU01;

    iget-object v14, v14, LU01;->a:LKF0;

    invoke-interface {v14, v6}, LKF0;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_4

    move v6, v11

    goto :goto_4

    :cond_4
    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_5
    move v6, v9

    :goto_4
    iget-object v7, v3, LyM;->n:LnU;

    iget v7, v7, LnU;->a:I

    packed-switch v7, :pswitch_data_0

    const/4 v7, 0x1

    if-nez v6, :cond_6

    const/4 v6, 0x3

    if-eq v0, v6, :cond_7

    :cond_6
    if-ne v0, v7, :cond_8

    :cond_7
    const/4 v0, 0x2

    if-ne v2, v0, :cond_8

    goto :goto_5

    :cond_8
    :pswitch_0
    const/4 v7, 0x0

    :goto_5
    if-eqz v7, :cond_f

    if-eqz v15, :cond_e

    invoke-static {v2}, LLz;->A(I)I

    move-result v0

    if-eqz v0, :cond_d

    if-ne v0, v11, :cond_9

    new-instance v6, LLH1;

    iget-object v0, v4, LvM;->c:Lvh0;

    iget-object v7, v0, Lvh0;->a:LtK0;

    iget-object v8, v3, LyM;->w:LKF0;

    move v0, v9

    iget-object v9, v3, LyM;->i:LKF0;

    iget v10, v3, LyM;->l:I

    move v2, v11

    iget v11, v3, LyM;->m:I

    iget-object v14, v3, LyM;->o:LBg1;

    move v4, v2

    invoke-direct/range {v6 .. v14}, LLH1;-><init>(LtK0;LKF0;LKF0;IILId2;Ljava/lang/Class;LBg1;)V

    goto :goto_7

    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const/4 v3, 0x1

    if-eq v2, v3, :cond_c

    const/4 v3, 0x2

    if-eq v2, v3, :cond_b

    const/4 v3, 0x3

    if-eq v2, v3, :cond_a

    const-string v2, "null"

    goto :goto_6

    :cond_a
    const-string v2, "NONE"

    goto :goto_6

    :cond_b
    const-string v2, "TRANSFORMED"

    goto :goto_6

    :cond_c
    const-string v2, "SOURCE"

    :goto_6
    const-string v3, "Unknown strategy: "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    move v0, v9

    move v4, v11

    new-instance v6, LvJ;

    iget-object v2, v3, LyM;->w:LKF0;

    iget-object v7, v3, LyM;->i:LKF0;

    invoke-direct {v6, v2, v7}, LvJ;-><init>(LKF0;LKF0;)V

    :goto_7
    sget-object v2, LDR0;->e:LjU;

    invoke-virtual {v2}, LjU;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LDR0;

    iput-boolean v0, v2, LDR0;->d:Z

    iput-boolean v4, v2, LDR0;->c:Z

    iput-object v5, v2, LDR0;->b:LJH1;

    iget-object v0, v3, LyM;->f:LHS;

    iput-object v6, v0, LHS;->a:Ljava/lang/Object;

    iput-object v15, v0, LHS;->b:Ljava/lang/Object;

    iput-object v2, v0, LHS;->c:Ljava/lang/Object;

    move-object v5, v2

    goto :goto_8

    :cond_e
    new-instance v0, Lcom/bumptech/glide/Registry$NoResultEncoderAvailableException;

    invoke-interface {v5}, LJH1;->get()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/bumptech/glide/Registry$NoResultEncoderAvailableException;-><init>(Ljava/lang/Class;)V

    throw v0

    :cond_f
    :goto_8
    iget-object v0, v1, LzM;->c:LZH1;

    move-object/from16 v2, p5

    invoke-interface {v0, v5, v2}, LZH1;->k(LJH1;LBg1;)LJH1;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    invoke-interface {v7, v6}, Ltq1;->a(Ljava/lang/Object;)Z

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(LIJ;IILBg1;Ljava/util/List;)LJH1;
    .locals 9

    iget-object v0, p0, LzM;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_3

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LNH1;

    :try_start_0
    invoke-interface {p1}, LIJ;->d()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5, p4}, LNH1;->a(Ljava/lang/Object;LBg1;)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {p1}, LIJ;->d()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5, p2, p3, p4}, LNH1;->b(Ljava/lang/Object;IILBg1;)LJH1;

    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v5

    goto :goto_1

    :catch_1
    move-exception v5

    goto :goto_1

    :catch_2
    move-exception v5

    :goto_1
    const/4 v6, 0x2

    const-string v7, "DecodePath"

    invoke-static {v7, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v6

    if-eqz v6, :cond_0

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Failed to decode data for "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    invoke-interface {p5, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_2
    if-eqz v2, :cond_2

    goto :goto_3

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    :goto_3
    if-eqz v2, :cond_4

    return-object v2

    :cond_4
    new-instance p1, Lcom/bumptech/glide/load/engine/GlideException;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object p3, p0, LzM;->e:Ljava/lang/String;

    invoke-direct {p1, p3, p2}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;Ljava/util/List;)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DecodePath{ dataClass="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LzM;->a:Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", decoders="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LzM;->b:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", transcoder="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LzM;->c:LZH1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
