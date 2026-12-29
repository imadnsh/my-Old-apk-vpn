.class public LIr0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LGr0;

.field public final b:Landroid/net/Uri;

.field public final c:I

.field public d:Ljava/io/File;

.field public final e:Z

.field public final f:Z

.field public final g:Lar0;

.field public final h:LFH1;

.field public final i:LLJ1;

.field public final j:Lxs;

.field public final k:LZr1;

.field public final l:LHr0;

.field public final m:I

.field public final n:Z

.field public final o:Z

.field public final p:LDq1;

.field public final q:LBV;


# direct methods
.method public constructor <init>(LJr0;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, LJr0;->g:LGr0;

    iput-object v0, p0, LIr0;->a:LGr0;

    iget-object v0, p1, LJr0;->a:Landroid/net/Uri;

    iput-object v0, p0, LIr0;->b:Landroid/net/Uri;

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-nez v0, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-static {v0}, LCk2;->c(Landroid/net/Uri;)Z

    move-result v3

    if-eqz v3, :cond_1

    move v2, v1

    goto/16 :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "file"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LKY0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v2, "video/"

    invoke-static {v0, v2, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    goto :goto_0

    :cond_2
    move v0, v1

    :goto_0
    if-eqz v0, :cond_3

    const/4 v2, 0x2

    goto :goto_1

    :cond_3
    const/4 v2, 0x3

    goto :goto_1

    :cond_4
    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "content"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    const/4 v2, 0x4

    goto :goto_1

    :cond_5
    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "asset"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/4 v2, 0x5

    goto :goto_1

    :cond_6
    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "res"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    const/4 v2, 0x6

    goto :goto_1

    :cond_7
    const-string v3, "data"

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/4 v2, 0x7

    goto :goto_1

    :cond_8
    invoke-static {v0}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "android.resource"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    const/16 v2, 0x8

    :cond_9
    :goto_1
    iput v2, p0, LIr0;->c:I

    iget-boolean v0, p1, LJr0;->h:Z

    iput-boolean v0, p0, LIr0;->e:Z

    iget-boolean v0, p1, LJr0;->i:Z

    iput-boolean v0, p0, LIr0;->f:Z

    iget-object v0, p1, LJr0;->f:Lar0;

    iput-object v0, p0, LIr0;->g:Lar0;

    iget-object v0, p1, LJr0;->d:LFH1;

    iput-object v0, p0, LIr0;->h:LFH1;

    iget-object v0, p1, LJr0;->e:LLJ1;

    if-nez v0, :cond_a

    sget-object v0, LLJ1;->b:LLJ1;

    :cond_a
    iput-object v0, p0, LIr0;->i:LLJ1;

    iget-object v0, p1, LJr0;->l:Lxs;

    iput-object v0, p0, LIr0;->j:Lxs;

    iget-object v0, p1, LJr0;->j:LZr1;

    iput-object v0, p0, LIr0;->k:LZr1;

    iget-object v0, p1, LJr0;->b:LHr0;

    iput-object v0, p0, LIr0;->l:LHr0;

    iget v0, p1, LJr0;->c:I

    and-int/lit8 v0, v0, 0x30

    const/4 v2, 0x1

    if-nez v0, :cond_c

    iget-object v0, p1, LJr0;->a:Landroid/net/Uri;

    invoke-static {v0}, LCk2;->c(Landroid/net/Uri;)Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, p1, LJr0;->a:Landroid/net/Uri;

    invoke-static {v0}, LJr0;->c(Landroid/net/Uri;)Z

    move-result v0

    if-eqz v0, :cond_c

    :cond_b
    move v0, v2

    goto :goto_2

    :cond_c
    move v0, v1

    :goto_2
    iput-boolean v0, p0, LIr0;->n:Z

    iget v3, p1, LJr0;->c:I

    if-nez v0, :cond_d

    or-int/lit8 v0, v3, 0x30

    goto :goto_3

    :cond_d
    move v0, v3

    :goto_3
    iput v0, p0, LIr0;->m:I

    and-int/lit8 v0, v3, 0xf

    if-nez v0, :cond_e

    move v1, v2

    :cond_e
    iput-boolean v1, p0, LIr0;->o:Z

    iget-object v0, p1, LJr0;->k:LDq1;

    iput-object v0, p0, LIr0;->p:LDq1;

    iget-object p1, p1, LJr0;->m:LBV;

    iput-object p1, p0, LIr0;->q:LBV;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    iget-boolean v0, p0, LIr0;->f:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final declared-synchronized b()Ljava/io/File;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LIr0;->d:Ljava/io/File;

    if-nez v0, :cond_0

    iget-object v0, p0, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LIr0;->d:Ljava/io/File;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, LIr0;->d:Ljava/io/File;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final c(I)Z
    .locals 1

    iget v0, p0, LIr0;->m:I

    and-int/2addr p1, v0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, LIr0;

    if-nez v0, :cond_0

    goto/16 :goto_1

    :cond_0
    check-cast p1, LIr0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v0, p0, LIr0;->n:Z

    iget-boolean v1, p1, LIr0;->n:Z

    if-eq v0, v1, :cond_1

    goto/16 :goto_1

    :cond_1
    iget-boolean v0, p0, LIr0;->o:Z

    iget-boolean v1, p1, LIr0;->o:Z

    if-eq v0, v1, :cond_2

    goto/16 :goto_1

    :cond_2
    iget-object v0, p0, LIr0;->b:Landroid/net/Uri;

    iget-object v1, p1, LIr0;->b:Landroid/net/Uri;

    invoke-static {v0, v1}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, LIr0;->a:LGr0;

    iget-object v1, p1, LIr0;->a:LGr0;

    invoke-static {v0, v1}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    const/4 v0, 0x0

    invoke-static {v0, v0}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->d:Ljava/io/File;

    iget-object v2, p1, LIr0;->d:Ljava/io/File;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->j:Lxs;

    iget-object v2, p1, LIr0;->j:Lxs;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->g:Lar0;

    iget-object v2, p1, LIr0;->g:Lar0;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->h:LFH1;

    iget-object v2, p1, LIr0;->h:LFH1;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->k:LZr1;

    iget-object v2, p1, LIr0;->k:LZr1;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->l:LHr0;

    iget-object v2, p1, LIr0;->l:LHr0;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget v1, p0, LIr0;->m:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget v2, p1, LIr0;->m:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-static {v0, v0}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-static {v0, v0}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->q:LBV;

    iget-object v2, p1, LIr0;->q:LBV;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LIr0;->i:LLJ1;

    iget-object v2, p1, LIr0;->i:LLJ1;

    invoke-static {v1, v2}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-boolean v1, p0, LIr0;->f:Z

    iget-boolean v2, p1, LIr0;->f:Z

    if-eq v1, v2, :cond_3

    goto :goto_1

    :cond_3
    iget-object v1, p0, LIr0;->p:LDq1;

    if-eqz v1, :cond_4

    invoke-interface {v1}, LDq1;->b()LOs;

    move-result-object v1

    goto :goto_0

    :cond_4
    move-object v1, v0

    :goto_0
    iget-object p1, p1, LIr0;->p:LDq1;

    if-eqz p1, :cond_5

    invoke-interface {p1}, LDq1;->b()LOs;

    move-result-object v0

    :cond_5
    invoke-static {v1, v0}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_1

    :cond_6
    const/4 p1, 0x1

    return p1

    :cond_7
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 5

    const/4 v0, 0x0

    iget-object v1, p0, LIr0;->p:LDq1;

    if-eqz v1, :cond_0

    invoke-interface {v1}, LDq1;->b()LOs;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    iget-object v2, p0, LIr0;->a:LGr0;

    const/4 v3, 0x0

    invoke-static {v3, v2}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->b:Landroid/net/Uri;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->j:Lxs;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->k:LZr1;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->l:LHr0;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget v4, p0, LIr0;->m:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-boolean v4, p0, LIr0;->n:Z

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-boolean v4, p0, LIr0;->o:Z

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->g:Lar0;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    invoke-static {v2, v0}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->h:LFH1;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    iget-object v4, p0, LIr0;->i:LLJ1;

    invoke-static {v2, v4}, Lth0;->t(ILjava/lang/Object;)I

    move-result v2

    invoke-static {v2, v1}, Lth0;->t(ILjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v0}, Lth0;->t(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LIr0;->q:LBV;

    invoke-static {v0, v1}, Lth0;->t(ILjava/lang/Object;)I

    move-result v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lth0;->t(ILjava/lang/Object;)I

    move-result v0

    iget-boolean v1, p0, LIr0;->f:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v0, v1}, Lth0;->t(ILjava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    invoke-static {p0}, LC90;->j0(Ljava/lang/Object;)LjU;

    move-result-object v0

    const-string v1, "uri"

    iget-object v2, p0, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "cacheChoice"

    iget-object v2, p0, LIr0;->a:LGr0;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "decodeOptions"

    iget-object v2, p0, LIr0;->g:Lar0;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "postprocessor"

    iget-object v2, p0, LIr0;->p:LDq1;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "priority"

    iget-object v2, p0, LIr0;->k:LZr1;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "resizeOptions"

    iget-object v2, p0, LIr0;->h:LFH1;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "rotationOptions"

    iget-object v2, p0, LIr0;->i:LLJ1;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bytesRange"

    iget-object v2, p0, LIr0;->j:Lxs;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    const-string v2, "resizingAllowedOverride"

    invoke-virtual {v0, v1, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "downsampleOverride"

    iget-object v3, p0, LIr0;->q:LBV;

    invoke-virtual {v0, v3, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "progressiveRenderingEnabled"

    iget-boolean v3, p0, LIr0;->e:Z

    invoke-virtual {v0, v2, v3}, LjU;->e(Ljava/lang/String;Z)V

    const-string v2, "localThumbnailPreviewsEnabled"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, LjU;->e(Ljava/lang/String;Z)V

    const-string v2, "loadThumbnailOnly"

    iget-boolean v4, p0, LIr0;->f:Z

    invoke-virtual {v0, v2, v4}, LjU;->e(Ljava/lang/String;Z)V

    const-string v2, "lowestPermittedRequestLevel"

    iget-object v4, p0, LIr0;->l:LHr0;

    invoke-virtual {v0, v4, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "cachesDisabled"

    iget v4, p0, LIr0;->m:I

    invoke-virtual {v0, v4, v2}, LjU;->d(ILjava/lang/String;)V

    const-string v2, "isDiskCacheEnabled"

    iget-boolean v4, p0, LIr0;->n:Z

    invoke-virtual {v0, v2, v4}, LjU;->e(Ljava/lang/String;Z)V

    const-string v2, "isMemoryCacheEnabled"

    iget-boolean v4, p0, LIr0;->o:Z

    invoke-virtual {v0, v2, v4}, LjU;->e(Ljava/lang/String;Z)V

    const-string v2, "decodePrefetches"

    invoke-virtual {v0, v1, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "delayMs"

    invoke-virtual {v0, v3, v1}, LjU;->d(ILjava/lang/String;)V

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
