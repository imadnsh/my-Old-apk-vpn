.class public final Lbt1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmY0;
.implements Lr50;
.implements LcQ0;
.implements LhQ0;
.implements LmL1;


# static fields
.field public static final O:Ljava/util/Map;

.field public static final P:Landroidx/media3/common/Format;


# instance fields
.field public A:LVO1;

.field public B:J

.field public C:Z

.field public D:I

.field public E:Z

.field public F:Z

.field public G:I

.field public H:Z

.field public I:J

.field public J:J

.field public K:Z

.field public L:I

.field public M:Z

.field public N:Z

.field public final a:Landroid/net/Uri;

.field public final b:LOJ;

.field public final c:LvX;

.field public final d:LXO;

.field public final e:LwY0;

.field public final f:LrX;

.field public final g:Let1;

.field public final h:LQM;

.field public final i:Ljava/lang/String;

.field public final j:J

.field public final k:J

.field public final l:LHS;

.field public final m:LHS;

.field public final n:Landroidx/media3/common/util/ConditionVariable;

.field public final o:LVs1;

.field public final p:LVs1;

.field public final q:Landroid/os/Handler;

.field public r:LlY0;

.field public s:Lxq0;

.field public t:[LnL1;

.field public u:[LZs1;

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Lat1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "Icy-MetaData"

    const-string v2, "1"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lbt1;->O:Ljava/util/Map;

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v1, "icy"

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    const-string v1, "application/x-icy"

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    sput-object v0, Lbt1;->P:Landroidx/media3/common/Format;

    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;LOJ;LHS;LvX;LrX;LXO;LwY0;Let1;LQM;Ljava/lang/String;IJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbt1;->a:Landroid/net/Uri;

    iput-object p2, p0, Lbt1;->b:LOJ;

    iput-object p4, p0, Lbt1;->c:LvX;

    iput-object p5, p0, Lbt1;->f:LrX;

    iput-object p6, p0, Lbt1;->d:LXO;

    iput-object p7, p0, Lbt1;->e:LwY0;

    iput-object p8, p0, Lbt1;->g:Let1;

    iput-object p9, p0, Lbt1;->h:LQM;

    iput-object p10, p0, Lbt1;->i:Ljava/lang/String;

    int-to-long p1, p11

    iput-wide p1, p0, Lbt1;->j:J

    new-instance p1, LHS;

    const-string p2, "ProgressiveMediaPeriod"

    invoke-direct {p1, p2}, LHS;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lbt1;->l:LHS;

    iput-object p3, p0, Lbt1;->m:LHS;

    iput-wide p12, p0, Lbt1;->k:J

    new-instance p1, Landroidx/media3/common/util/ConditionVariable;

    invoke-direct {p1}, Landroidx/media3/common/util/ConditionVariable;-><init>()V

    iput-object p1, p0, Lbt1;->n:Landroidx/media3/common/util/ConditionVariable;

    new-instance p1, LVs1;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LVs1;-><init>(Lbt1;I)V

    iput-object p1, p0, Lbt1;->o:LVs1;

    new-instance p1, LVs1;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LVs1;-><init>(Lbt1;I)V

    iput-object p1, p0, Lbt1;->p:LVs1;

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, Lbt1;->q:Landroid/os/Handler;

    const/4 p1, 0x0

    new-array p2, p1, [LZs1;

    iput-object p2, p0, Lbt1;->u:[LZs1;

    new-array p1, p1, [LnL1;

    iput-object p1, p0, Lbt1;->t:[LnL1;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lbt1;->J:J

    const/4 p1, 0x1

    iput p1, p0, Lbt1;->D:I

    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 4

    invoke-virtual {p0}, Lbt1;->u()V

    iget-object v0, p0, Lbt1;->z:Lat1;

    iget-object v0, v0, Lat1;->b:[Z

    iget-boolean v1, p0, Lbt1;->K:Z

    if-eqz v1, :cond_2

    aget-boolean v0, v0, p1

    if-eqz v0, :cond_2

    iget-object v0, p0, Lbt1;->t:[LnL1;

    aget-object p1, v0, p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LnL1;->p(Z)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lbt1;->J:J

    iput-boolean v0, p0, Lbt1;->K:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Lbt1;->F:Z

    iput-wide v1, p0, Lbt1;->I:J

    iput v0, p0, Lbt1;->L:I

    iget-object p1, p0, Lbt1;->t:[LnL1;

    array-length v1, p1

    move v2, v0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, p1, v2

    invoke-virtual {v3, v0}, LnL1;->u(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lbt1;->r:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final B(LZs1;)LYc2;
    .locals 5

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v0, v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v2, p0, Lbt1;->u:[LZs1;

    aget-object v2, v2, v1

    invoke-virtual {p1, v2}, LZs1;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object p1, p0, Lbt1;->t:[LnL1;

    aget-object p1, p1, v1

    return-object p1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-boolean v1, p0, Lbt1;->v:Z

    if-eqz v1, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Extractor added new track (id="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, p1, LZs1;->a:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") after finishing tracks."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "ProgressiveMediaPeriod"

    invoke-static {v0, p1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p1, LeU;

    invoke-direct {p1}, LeU;-><init>()V

    return-object p1

    :cond_2
    new-instance v1, LnL1;

    iget-object v2, p0, Lbt1;->c:LvX;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvX;

    iget-object v3, p0, Lbt1;->f:LrX;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LrX;

    iget-object v4, p0, Lbt1;->h:LQM;

    invoke-direct {v1, v4, v2, v3}, LnL1;-><init>(LQM;LvX;LrX;)V

    iput-object p0, v1, LnL1;->f:Ljava/lang/Object;

    iget-object v2, p0, Lbt1;->u:[LZs1;

    add-int/lit8 v3, v0, 0x1

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [LZs1;

    aput-object p1, v2, v0

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNullTypeArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LZs1;

    iput-object p1, p0, Lbt1;->u:[LZs1;

    iget-object p1, p0, Lbt1;->t:[LnL1;

    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LnL1;

    aput-object v1, p1, v0

    invoke-static {p1}, Landroidx/media3/common/util/Util;->castNonNullTypeArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LnL1;

    iput-object p1, p0, Lbt1;->t:[LnL1;

    return-object v1
.end method

.method public final C()V
    .locals 14

    new-instance v0, LXs1;

    iget-object v4, p0, Lbt1;->m:LHS;

    iget-object v6, p0, Lbt1;->n:Landroidx/media3/common/util/ConditionVariable;

    iget-object v2, p0, Lbt1;->a:Landroid/net/Uri;

    iget-object v3, p0, Lbt1;->b:LOJ;

    move-object v5, p0

    move-object v1, p0

    invoke-direct/range {v0 .. v6}, LXs1;-><init>(Lbt1;Landroid/net/Uri;LOJ;LHS;Lbt1;Landroidx/media3/common/util/ConditionVariable;)V

    iget-boolean v2, v1, Lbt1;->w:Z

    if-eqz v2, :cond_2

    invoke-virtual {p0}, Lbt1;->x()Z

    move-result v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v2, v1, Lbt1;->B:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v6, v2, v4

    const/4 v7, 0x1

    if-eqz v6, :cond_0

    iget-wide v8, v1, Lbt1;->J:J

    cmp-long v2, v8, v2

    if-lez v2, :cond_0

    iput-boolean v7, v1, Lbt1;->M:Z

    iput-wide v4, v1, Lbt1;->J:J

    return-void

    :cond_0
    iget-object v2, v1, Lbt1;->A:LVO1;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LVO1;

    iget-wide v8, v1, Lbt1;->J:J

    invoke-interface {v2, v8, v9}, LVO1;->d(J)LUO1;

    move-result-object v2

    iget-object v2, v2, LUO1;->a:LXO1;

    iget-wide v2, v2, LXO1;->b:J

    iget-wide v8, v1, Lbt1;->J:J

    iget-object v6, v0, LXs1;->f:LE80;

    iput-wide v2, v6, LE80;->a:J

    iput-wide v8, v0, LXs1;->i:J

    iput-boolean v7, v0, LXs1;->h:Z

    const/4 v2, 0x0

    iput-boolean v2, v0, LXs1;->l:Z

    iget-object v3, v1, Lbt1;->t:[LnL1;

    array-length v6, v3

    :goto_0
    if-ge v2, v6, :cond_1

    aget-object v7, v3, v2

    iget-wide v8, v1, Lbt1;->J:J

    iput-wide v8, v7, LnL1;->t:J

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iput-wide v4, v1, Lbt1;->J:J

    :cond_2
    invoke-virtual {p0}, Lbt1;->v()I

    move-result v2

    iput v2, v1, Lbt1;->L:I

    iget-object v2, v1, Lbt1;->d:LXO;

    iget v3, v1, Lbt1;->D:I

    invoke-virtual {v2, v3}, LXO;->b(I)I

    move-result v2

    iget-object v3, v1, Lbt1;->l:LHS;

    invoke-virtual {v3, v0, p0, v2}, LHS;->X(LeQ0;LcQ0;I)J

    iget-object v2, v0, LXs1;->j:LSJ;

    new-instance v4, LYP0;

    invoke-direct {v4, v2}, LYP0;-><init>(LSJ;)V

    iget-wide v10, v0, LXs1;->i:J

    iget-wide v12, v1, Lbt1;->B:J

    iget-object v3, v1, Lbt1;->e:LwY0;

    const/4 v5, 0x1

    const/4 v6, -0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-virtual/range {v3 .. v13}, LwY0;->h(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public final D()Z
    .locals 1

    iget-boolean v0, p0, Lbt1;->F:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lbt1;->x()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final a(LeQ0;JJZ)V
    .locals 12

    check-cast p1, LXs1;

    iget-object v0, p1, LXs1;->b:LI02;

    new-instance v2, LYP0;

    iget-object v0, v0, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v0, p4

    invoke-direct {v2, v0, v1}, LYP0;-><init>(J)V

    iget-object v0, p0, Lbt1;->d:LXO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-wide v8, p1, LXs1;->i:J

    iget-wide v10, p0, Lbt1;->B:J

    iget-object v1, p0, Lbt1;->e:LwY0;

    const/4 v3, 0x1

    const/4 v4, -0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-virtual/range {v1 .. v11}, LwY0;->b(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    if-nez p6, :cond_1

    iget-object p1, p0, Lbt1;->t:[LnL1;

    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_0

    aget-object v3, p1, v2

    invoke-virtual {v3, v1}, LnL1;->u(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    iget p1, p0, Lbt1;->G:I

    if-lez p1, :cond_1

    iget-object p1, p0, Lbt1;->r:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    :cond_1
    return-void
.end method

.method public final b([Ld40;[Z[LoL1;[ZJ)J
    .locals 8

    invoke-virtual {p0}, Lbt1;->u()V

    iget-object v0, p0, Lbt1;->z:Lat1;

    iget-object v1, v0, Lat1;->a:LVc2;

    iget-object v0, v0, Lat1;->c:[Z

    iget v2, p0, Lbt1;->G:I

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    array-length v5, p1

    const/4 v6, 0x1

    if-ge v4, v5, :cond_2

    aget-object v5, p3, v4

    if-eqz v5, :cond_1

    aget-object v7, p1, v4

    if-eqz v7, :cond_0

    aget-boolean v7, p2, v4

    if-nez v7, :cond_1

    :cond_0
    check-cast v5, LYs1;

    iget v5, v5, LYs1;->a:I

    aget-boolean v7, v0, v5

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget v7, p0, Lbt1;->G:I

    sub-int/2addr v7, v6

    iput v7, p0, Lbt1;->G:I

    aput-boolean v3, v0, v5

    const/4 v5, 0x0

    aput-object v5, p3, v4

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iget-boolean p2, p0, Lbt1;->E:Z

    if-eqz p2, :cond_4

    if-nez v2, :cond_3

    :goto_1
    move p2, v6

    goto :goto_2

    :cond_3
    move p2, v3

    goto :goto_2

    :cond_4
    const-wide/16 v4, 0x0

    cmp-long p2, p5, v4

    if-eqz p2, :cond_3

    iget-boolean p2, p0, Lbt1;->y:Z

    if-nez p2, :cond_3

    goto :goto_1

    :goto_2
    move v2, v3

    :goto_3
    array-length v4, p1

    if-ge v2, v4, :cond_9

    aget-object v4, p3, v2

    if-nez v4, :cond_8

    aget-object v4, p1, v2

    if-eqz v4, :cond_8

    invoke-interface {v4}, Ld40;->length()I

    move-result v5

    if-ne v5, v6, :cond_5

    move v5, v6

    goto :goto_4

    :cond_5
    move v5, v3

    :goto_4
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-interface {v4, v3}, Ld40;->e(I)I

    move-result v5

    if-nez v5, :cond_6

    move v5, v6

    goto :goto_5

    :cond_6
    move v5, v3

    :goto_5
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-interface {v4}, Ld40;->l()Landroidx/media3/common/TrackGroup;

    move-result-object v4

    invoke-virtual {v1, v4}, LVc2;->b(Landroidx/media3/common/TrackGroup;)I

    move-result v4

    aget-boolean v5, v0, v4

    xor-int/2addr v5, v6

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget v5, p0, Lbt1;->G:I

    add-int/2addr v5, v6

    iput v5, p0, Lbt1;->G:I

    aput-boolean v6, v0, v4

    new-instance v5, LYs1;

    invoke-direct {v5, p0, v4}, LYs1;-><init>(Lbt1;I)V

    aput-object v5, p3, v2

    aput-boolean v6, p4, v2

    if-nez p2, :cond_8

    iget-object p2, p0, Lbt1;->t:[LnL1;

    aget-object p2, p2, v4

    invoke-virtual {p2}, LnL1;->l()I

    move-result v4

    if-eqz v4, :cond_7

    invoke-virtual {p2, p5, p6, v6}, LnL1;->w(JZ)Z

    move-result p2

    if-nez p2, :cond_7

    move p2, v6

    goto :goto_6

    :cond_7
    move p2, v3

    :cond_8
    :goto_6
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_9
    iget p1, p0, Lbt1;->G:I

    if-nez p1, :cond_c

    iput-boolean v3, p0, Lbt1;->K:Z

    iput-boolean v3, p0, Lbt1;->F:Z

    iget-object p1, p0, Lbt1;->l:LHS;

    invoke-virtual {p1}, LHS;->I()Z

    move-result p2

    if-eqz p2, :cond_b

    iget-object p2, p0, Lbt1;->t:[LnL1;

    array-length p3, p2

    :goto_7
    if-ge v3, p3, :cond_a

    aget-object p4, p2, v3

    invoke-virtual {p4}, LnL1;->g()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_7

    :cond_a
    invoke-virtual {p1}, LHS;->s()V

    goto :goto_a

    :cond_b
    iput-boolean v3, p0, Lbt1;->M:Z

    iget-object p1, p0, Lbt1;->t:[LnL1;

    array-length p2, p1

    move p3, v3

    :goto_8
    if-ge p3, p2, :cond_e

    aget-object p4, p1, p3

    invoke-virtual {p4, v3}, LnL1;->u(Z)V

    add-int/lit8 p3, p3, 0x1

    goto :goto_8

    :cond_c
    if-eqz p2, :cond_e

    invoke-virtual {p0, p5, p6}, Lbt1;->f(J)J

    move-result-wide p5

    :goto_9
    array-length p1, p3

    if-ge v3, p1, :cond_e

    aget-object p1, p3, v3

    if-eqz p1, :cond_d

    aput-boolean v6, p4, v3

    :cond_d
    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_e
    :goto_a
    iput-boolean v6, p0, Lbt1;->E:Z

    return-wide p5
.end method

.method public final c()J
    .locals 2

    invoke-virtual {p0}, Lbt1;->p()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(JLWO1;)J
    .locals 9

    invoke-virtual {p0}, Lbt1;->u()V

    iget-object v0, p0, Lbt1;->A:LVO1;

    invoke-interface {v0}, LVO1;->g()Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 p1, 0x0

    return-wide p1

    :cond_0
    iget-object v0, p0, Lbt1;->A:LVO1;

    invoke-interface {v0, p1, p2}, LVO1;->d(J)LUO1;

    move-result-object v0

    iget-object v1, v0, LUO1;->a:LXO1;

    iget-wide v5, v1, LXO1;->a:J

    iget-object v0, v0, LUO1;->b:LXO1;

    iget-wide v7, v0, LXO1;->a:J

    move-wide v3, p1

    move-object v2, p3

    invoke-virtual/range {v2 .. v8}, LWO1;->a(JJJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final e(LeQ0;JJ)V
    .locals 13

    check-cast p1, LXs1;

    iget-wide v0, p0, Lbt1;->B:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    const/4 v1, 0x1

    if-nez v0, :cond_1

    iget-object v0, p0, Lbt1;->A:LVO1;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LVO1;->g()Z

    move-result v0

    invoke-virtual {p0, v1}, Lbt1;->w(Z)J

    move-result-wide v2

    const-wide/high16 v4, -0x8000000000000000L

    cmp-long v4, v2, v4

    if-nez v4, :cond_0

    const-wide/16 v2, 0x0

    goto :goto_0

    :cond_0
    const-wide/16 v4, 0x2710

    add-long/2addr v2, v4

    :goto_0
    iput-wide v2, p0, Lbt1;->B:J

    iget-object v4, p0, Lbt1;->g:Let1;

    iget-boolean v5, p0, Lbt1;->C:Z

    invoke-virtual {v4, v2, v3, v0, v5}, Let1;->w(JZZ)V

    :cond_1
    iget-object v0, p1, LXs1;->b:LI02;

    new-instance v3, LYP0;

    iget-object v0, v0, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v4, p4

    invoke-direct {v3, v4, v5}, LYP0;-><init>(J)V

    iget-object v0, p0, Lbt1;->d:LXO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-wide v9, p1, LXs1;->i:J

    iget-wide v11, p0, Lbt1;->B:J

    iget-object v2, p0, Lbt1;->e:LwY0;

    const/4 v4, 0x1

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-virtual/range {v2 .. v12}, LwY0;->d(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    iput-boolean v1, p0, Lbt1;->M:Z

    iget-object p1, p0, Lbt1;->r:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    return-void
.end method

.method public final f(J)J
    .locals 7

    invoke-virtual {p0}, Lbt1;->u()V

    iget-object v0, p0, Lbt1;->z:Lat1;

    iget-object v0, v0, Lat1;->b:[Z

    iget-object v1, p0, Lbt1;->A:LVO1;

    invoke-interface {v1}, LVO1;->g()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-wide/16 p1, 0x0

    :goto_0
    const/4 v1, 0x0

    iput-boolean v1, p0, Lbt1;->F:Z

    iput-wide p1, p0, Lbt1;->I:J

    invoke-virtual {p0}, Lbt1;->x()Z

    move-result v2

    if-eqz v2, :cond_1

    iput-wide p1, p0, Lbt1;->J:J

    return-wide p1

    :cond_1
    iget v2, p0, Lbt1;->D:I

    const/4 v3, 0x7

    iget-object v4, p0, Lbt1;->l:LHS;

    if-eq v2, v3, :cond_7

    iget-boolean v2, p0, Lbt1;->M:Z

    if-nez v2, :cond_2

    invoke-virtual {v4}, LHS;->I()Z

    move-result v2

    if-eqz v2, :cond_7

    :cond_2
    iget-object v2, p0, Lbt1;->t:[LnL1;

    array-length v2, v2

    move v3, v1

    :goto_1
    if-ge v3, v2, :cond_6

    iget-object v5, p0, Lbt1;->t:[LnL1;

    aget-object v5, v5, v3

    iget-boolean v6, p0, Lbt1;->y:Z

    if-eqz v6, :cond_3

    iget v6, v5, LnL1;->q:I

    invoke-virtual {v5, v6}, LnL1;->v(I)Z

    move-result v5

    goto :goto_2

    :cond_3
    invoke-virtual {v5, p1, p2, v1}, LnL1;->w(JZ)Z

    move-result v5

    :goto_2
    if-nez v5, :cond_5

    aget-boolean v5, v0, v3

    if-nez v5, :cond_4

    iget-boolean v5, p0, Lbt1;->x:Z

    if-nez v5, :cond_5

    :cond_4
    move v0, v1

    goto :goto_3

    :cond_5
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_6
    const/4 v0, 0x1

    :goto_3
    if-eqz v0, :cond_7

    goto :goto_6

    :cond_7
    iput-boolean v1, p0, Lbt1;->K:Z

    iput-wide p1, p0, Lbt1;->J:J

    iput-boolean v1, p0, Lbt1;->M:Z

    invoke-virtual {v4}, LHS;->I()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v2, v0

    :goto_4
    if-ge v1, v2, :cond_8

    aget-object v3, v0, v1

    invoke-virtual {v3}, LnL1;->g()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_8
    invoke-virtual {v4}, LHS;->s()V

    return-wide p1

    :cond_9
    const/4 v0, 0x0

    iput-object v0, v4, LHS;->c:Ljava/lang/Object;

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v2, v0

    move v3, v1

    :goto_5
    if-ge v3, v2, :cond_a

    aget-object v4, v0, v3

    invoke-virtual {v4, v1}, LnL1;->u(Z)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_a
    :goto_6
    return-wide p1
.end method

.method public final g()J
    .locals 2

    iget-boolean v0, p0, Lbt1;->F:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lbt1;->M:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lbt1;->v()I

    move-result v0

    iget v1, p0, Lbt1;->L:I

    if-le v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lbt1;->F:Z

    iget-wide v0, p0, Lbt1;->I:J

    return-wide v0

    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method

.method public final h(LVO1;)V
    .locals 2

    new-instance v0, Lc01;

    const/16 v1, 0x11

    invoke-direct {v0, v1, p0, p1}, Lc01;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lbt1;->q:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final i()V
    .locals 7

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x0

    if-ge v2, v1, :cond_1

    aget-object v4, v0, v2

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, LnL1;->u(Z)V

    iget-object v5, v4, LnL1;->h:LoX;

    if-eqz v5, :cond_0

    iget-object v6, v4, LnL1;->e:LrX;

    invoke-interface {v5, v6}, LoX;->d(LrX;)V

    iput-object v3, v4, LnL1;->h:LoX;

    iput-object v3, v4, LnL1;->g:Landroidx/media3/common/Format;

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lbt1;->m:LHS;

    iget-object v1, v0, LHS;->b:Ljava/lang/Object;

    check-cast v1, Lo50;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Lo50;->release()V

    iput-object v3, v0, LHS;->b:Ljava/lang/Object;

    :cond_2
    iput-object v3, v0, LHS;->c:Ljava/lang/Object;

    return-void
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, Lbt1;->l:LHS;

    invoke-virtual {v0}, LHS;->I()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lbt1;->n:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final j()V
    .locals 3

    iget-object v0, p0, Lbt1;->d:LXO;

    iget v1, p0, Lbt1;->D:I

    invoke-virtual {v0, v1}, LXO;->b(I)I

    move-result v0

    iget-object v1, p0, Lbt1;->l:LHS;

    iget-object v2, v1, LHS;->c:Ljava/lang/Object;

    check-cast v2, Ljava/io/IOException;

    if-nez v2, :cond_5

    iget-object v1, v1, LHS;->b:Ljava/lang/Object;

    check-cast v1, LdQ0;

    if-eqz v1, :cond_2

    const/high16 v2, -0x80000000

    if-ne v0, v2, :cond_0

    iget v0, v1, LdQ0;->a:I

    :cond_0
    iget-object v2, v1, LdQ0;->e:Ljava/io/IOException;

    if-eqz v2, :cond_2

    iget v1, v1, LdQ0;->f:I

    if-gt v1, v0, :cond_1

    goto :goto_0

    :cond_1
    throw v2

    :cond_2
    :goto_0
    iget-boolean v0, p0, Lbt1;->M:Z

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lbt1;->w:Z

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    const-string v0, "Loading finished before preparation is complete."

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_4
    :goto_1
    return-void

    :cond_5
    throw v2
.end method

.method public final k()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lbt1;->v:Z

    iget-object v0, p0, Lbt1;->q:Landroid/os/Handler;

    iget-object v1, p0, Lbt1;->o:LVs1;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final l(LlY0;J)V
    .locals 0

    iput-object p1, p0, Lbt1;->r:LlY0;

    iget-object p1, p0, Lbt1;->n:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {p1}, Landroidx/media3/common/util/ConditionVariable;->open()Z

    invoke-virtual {p0}, Lbt1;->C()V

    return-void
.end method

.method public final m()LVc2;
    .locals 1

    invoke-virtual {p0}, Lbt1;->u()V

    iget-object v0, p0, Lbt1;->z:Lat1;

    iget-object v0, v0, Lat1;->a:LVc2;

    return-object v0
.end method

.method public final n(II)LYc2;
    .locals 1

    new-instance p2, LZs1;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LZs1;-><init>(IZ)V

    invoke-virtual {p0, p2}, Lbt1;->B(LZs1;)LYc2;

    move-result-object p1

    return-object p1
.end method

.method public final o(LqQ0;)Z
    .locals 1

    iget-boolean p1, p0, Lbt1;->M:Z

    if-nez p1, :cond_3

    iget-object p1, p0, Lbt1;->l:LHS;

    iget-object v0, p1, LHS;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/IOException;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lbt1;->K:Z

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lbt1;->w:Z

    if-eqz v0, :cond_1

    iget v0, p0, Lbt1;->G:I

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lbt1;->n:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->open()Z

    move-result v0

    invoke-virtual {p1}, LHS;->I()Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lbt1;->C()V

    const/4 p1, 0x1

    return p1

    :cond_2
    return v0

    :cond_3
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final p()J
    .locals 12

    invoke-virtual {p0}, Lbt1;->u()V

    iget-boolean v0, p0, Lbt1;->M:Z

    const-wide/high16 v1, -0x8000000000000000L

    if-nez v0, :cond_7

    iget v0, p0, Lbt1;->G:I

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {p0}, Lbt1;->x()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-wide v0, p0, Lbt1;->J:J

    return-wide v0

    :cond_1
    iget-boolean v0, p0, Lbt1;->x:Z

    const/4 v3, 0x0

    const-wide v4, 0x7fffffffffffffffL

    if-eqz v0, :cond_3

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v0, v0

    move v6, v3

    move-wide v7, v4

    :goto_0
    if-ge v6, v0, :cond_4

    iget-object v9, p0, Lbt1;->z:Lat1;

    iget-object v10, v9, Lat1;->b:[Z

    aget-boolean v10, v10, v6

    if-eqz v10, :cond_2

    iget-object v9, v9, Lat1;->c:[Z

    aget-boolean v9, v9, v6

    if-eqz v9, :cond_2

    iget-object v9, p0, Lbt1;->t:[LnL1;

    aget-object v9, v9, v6

    monitor-enter v9

    :try_start_0
    iget-boolean v10, v9, LnL1;->w:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v9

    if-nez v10, :cond_2

    iget-object v9, p0, Lbt1;->t:[LnL1;

    aget-object v9, v9, v6

    monitor-enter v9

    :try_start_1
    iget-wide v10, v9, LnL1;->v:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v9

    invoke-static {v7, v8, v10, v11}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v7

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0

    :cond_2
    :goto_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_3
    move-wide v7, v4

    :cond_4
    cmp-long v0, v7, v4

    if-nez v0, :cond_5

    invoke-virtual {p0, v3}, Lbt1;->w(Z)J

    move-result-wide v7

    :cond_5
    cmp-long v0, v7, v1

    if-nez v0, :cond_6

    iget-wide v0, p0, Lbt1;->I:J

    return-wide v0

    :cond_6
    return-wide v7

    :cond_7
    :goto_2
    return-wide v1
.end method

.method public final q()V
    .locals 2

    iget-object v0, p0, Lbt1;->q:Landroid/os/Handler;

    iget-object v1, p0, Lbt1;->o:LVs1;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final r(JZ)V
    .locals 5

    iget-boolean v0, p0, Lbt1;->y:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Lbt1;->u()V

    invoke-virtual {p0}, Lbt1;->x()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lbt1;->z:Lat1;

    iget-object v0, v0, Lat1;->c:[Z

    iget-object v1, p0, Lbt1;->t:[LnL1;

    array-length v1, v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    iget-object v3, p0, Lbt1;->t:[LnL1;

    aget-object v3, v3, v2

    aget-boolean v4, v0, v2

    invoke-virtual {v3, p1, p2, p3, v4}, LnL1;->f(JZZ)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public final s(LeQ0;JJLjava/io/IOException;I)LXP0;
    .locals 14

    move-object/from16 v11, p6

    check-cast p1, LXs1;

    iget-object v0, p1, LXs1;->b:LI02;

    new-instance v1, LYP0;

    iget-object v0, v0, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v2, p4

    invoke-direct {v1, v2, v3}, LYP0;-><init>(J)V

    iget-wide v2, p1, LXs1;->i:J

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->usToMs(J)J

    iget-wide v2, p0, Lbt1;->B:J

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->usToMs(J)J

    iget-object v0, p0, Lbt1;->d:LXO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, v11, Landroidx/media3/common/ParserException;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v4, 0x1

    if-nez v0, :cond_2

    instance-of v0, v11, Ljava/io/FileNotFoundException;

    if-nez v0, :cond_2

    instance-of v0, v11, Landroidx/media3/datasource/HttpDataSource$CleartextNotPermittedException;

    if-nez v0, :cond_2

    instance-of v0, v11, Landroidx/media3/exoplayer/upstream/Loader$UnexpectedLoaderException;

    if-nez v0, :cond_2

    sget v0, Landroidx/media3/datasource/DataSourceException;->b:I

    move-object v0, v11

    :goto_0
    if-eqz v0, :cond_1

    instance-of v5, v0, Landroidx/media3/datasource/DataSourceException;

    if-eqz v5, :cond_0

    move-object v5, v0

    check-cast v5, Landroidx/media3/datasource/DataSourceException;

    iget v5, v5, Landroidx/media3/datasource/DataSourceException;->a:I

    const/16 v6, 0x7d8

    if-ne v5, v6, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    goto :goto_0

    :cond_1
    add-int/lit8 v0, p7, -0x1

    mul-int/lit16 v0, v0, 0x3e8

    const/16 v5, 0x1388

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v0

    int-to-long v5, v0

    goto :goto_2

    :cond_2
    :goto_1
    move-wide v5, v2

    :goto_2
    cmp-long v0, v5, v2

    const/4 v7, 0x0

    if-nez v0, :cond_3

    sget-object v0, LHS;->i:LXP0;

    :goto_3
    move-object v13, v0

    goto :goto_8

    :cond_3
    invoke-virtual {p0}, Lbt1;->v()I

    move-result v0

    iget v8, p0, Lbt1;->L:I

    if-le v0, v8, :cond_4

    move v8, v4

    goto :goto_4

    :cond_4
    move v8, v7

    :goto_4
    iget-boolean v9, p0, Lbt1;->H:Z

    if-nez v9, :cond_8

    iget-object v9, p0, Lbt1;->A:LVO1;

    if-eqz v9, :cond_5

    invoke-interface {v9}, LVO1;->k()J

    move-result-wide v9

    cmp-long v2, v9, v2

    if-eqz v2, :cond_5

    goto :goto_6

    :cond_5
    iget-boolean v0, p0, Lbt1;->w:Z

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lbt1;->D()Z

    move-result v0

    if-nez v0, :cond_6

    iput-boolean v4, p0, Lbt1;->K:Z

    sget-object v0, LHS;->h:LXP0;

    goto :goto_3

    :cond_6
    iget-boolean v0, p0, Lbt1;->w:Z

    iput-boolean v0, p0, Lbt1;->F:Z

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lbt1;->I:J

    iput v7, p0, Lbt1;->L:I

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v9, v0

    move v10, v7

    :goto_5
    if-ge v10, v9, :cond_7

    aget-object v12, v0, v10

    invoke-virtual {v12, v7}, LnL1;->u(Z)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :cond_7
    iget-object v0, p1, LXs1;->f:LE80;

    iput-wide v2, v0, LE80;->a:J

    iput-wide v2, p1, LXs1;->i:J

    iput-boolean v4, p1, LXs1;->h:Z

    iput-boolean v7, p1, LXs1;->l:Z

    goto :goto_7

    :cond_8
    :goto_6
    iput v0, p0, Lbt1;->L:I

    :goto_7
    new-instance v0, LXP0;

    invoke-direct {v0, v8, v5, v6, v7}, LXP0;-><init>(IJZ)V

    goto :goto_3

    :goto_8
    iget v0, v13, LXP0;->a:I

    if-eqz v0, :cond_9

    if-ne v0, v4, :cond_a

    :cond_9
    move v7, v4

    :cond_a
    xor-int/lit8 v12, v7, 0x1

    iget-wide v7, p1, LXs1;->i:J

    iget-wide v9, p0, Lbt1;->B:J

    iget-object v0, p0, Lbt1;->e:LwY0;

    const/4 v2, 0x1

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v0 .. v12}, LwY0;->f(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    return-object v13
.end method

.method public final t(J)V
    .locals 0

    return-void
.end method

.method public final u()V
    .locals 1

    iget-boolean v0, p0, Lbt1;->w:Z

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p0, Lbt1;->z:Lat1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lbt1;->A:LVO1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final v()I
    .locals 6

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    iget v5, v4, LnL1;->q:I

    iget v4, v4, LnL1;->p:I

    add-int/2addr v5, v4

    add-int/2addr v3, v5

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return v3
.end method

.method public final w(Z)J
    .locals 6

    const-wide/high16 v0, -0x8000000000000000L

    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, Lbt1;->t:[LnL1;

    array-length v3, v3

    if-ge v2, v3, :cond_2

    if-nez p1, :cond_0

    iget-object v3, p0, Lbt1;->z:Lat1;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lat1;

    iget-object v3, v3, Lat1;->c:[Z

    aget-boolean v3, v3, v2

    if-eqz v3, :cond_1

    :cond_0
    iget-object v3, p0, Lbt1;->t:[LnL1;

    aget-object v3, v3, v2

    monitor-enter v3

    :try_start_0
    iget-wide v4, v3, LnL1;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_2
    return-wide v0
.end method

.method public final x()Z
    .locals 4

    iget-wide v0, p0, Lbt1;->J:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final y()V
    .locals 15

    iget-boolean v0, p0, Lbt1;->N:Z

    if-nez v0, :cond_c

    iget-boolean v0, p0, Lbt1;->w:Z

    if-nez v0, :cond_c

    iget-boolean v0, p0, Lbt1;->v:Z

    if-eqz v0, :cond_c

    iget-object v0, p0, Lbt1;->A:LVO1;

    if-nez v0, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    invoke-virtual {v4}, LnL1;->o()Landroidx/media3/common/Format;

    move-result-object v4

    if-nez v4, :cond_1

    goto/16 :goto_6

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lbt1;->n:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->close()Z

    iget-object v0, p0, Lbt1;->t:[LnL1;

    array-length v0, v0

    new-array v1, v0, [Landroidx/media3/common/TrackGroup;

    new-array v3, v0, [Z

    move v4, v2

    :goto_1
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    iget-wide v7, p0, Lbt1;->k:J

    const/4 v9, 0x1

    if-ge v4, v0, :cond_a

    iget-object v10, p0, Lbt1;->t:[LnL1;

    aget-object v10, v10, v4

    invoke-virtual {v10}, LnL1;->o()Landroidx/media3/common/Format;

    move-result-object v10

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroidx/media3/common/Format;

    iget-object v11, v10, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v11}, Landroidx/media3/common/MimeTypes;->isAudio(Ljava/lang/String;)Z

    move-result v12

    if-nez v12, :cond_4

    invoke-static {v11}, Landroidx/media3/common/MimeTypes;->isVideo(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_3

    goto :goto_2

    :cond_3
    move v13, v2

    goto :goto_3

    :cond_4
    :goto_2
    move v13, v9

    :goto_3
    aput-boolean v13, v3, v4

    iget-boolean v14, p0, Lbt1;->x:Z

    or-int/2addr v13, v14

    iput-boolean v13, p0, Lbt1;->x:Z

    invoke-static {v11}, Landroidx/media3/common/MimeTypes;->isImage(Ljava/lang/String;)Z

    move-result v11

    cmp-long v5, v7, v5

    if-eqz v5, :cond_5

    if-ne v0, v9, :cond_5

    if-eqz v11, :cond_5

    move v5, v9

    goto :goto_4

    :cond_5
    move v5, v2

    :goto_4
    iput-boolean v5, p0, Lbt1;->y:Z

    iget-object v5, p0, Lbt1;->s:Lxq0;

    if-eqz v5, :cond_9

    iget v6, v5, Lxq0;->a:I

    if-nez v12, :cond_6

    iget-object v7, p0, Lbt1;->u:[LZs1;

    aget-object v7, v7, v4

    iget-boolean v7, v7, LZs1;->b:Z

    if-eqz v7, :cond_8

    :cond_6
    iget-object v7, v10, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    if-nez v7, :cond_7

    new-instance v7, Landroidx/media3/common/Metadata;

    new-array v8, v9, [Landroidx/media3/common/Metadata$Entry;

    aput-object v5, v8, v2

    invoke-direct {v7, v8}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    goto :goto_5

    :cond_7
    new-array v8, v9, [Landroidx/media3/common/Metadata$Entry;

    aput-object v5, v8, v2

    invoke-virtual {v7, v8}, Landroidx/media3/common/Metadata;->copyWithAppendedEntries([Landroidx/media3/common/Metadata$Entry;)Landroidx/media3/common/Metadata;

    move-result-object v7

    :goto_5
    invoke-virtual {v10}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v7}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v10

    :cond_8
    if-eqz v12, :cond_9

    iget v5, v10, Landroidx/media3/common/Format;->averageBitrate:I

    const/4 v7, -0x1

    if-ne v5, v7, :cond_9

    iget v5, v10, Landroidx/media3/common/Format;->peakBitrate:I

    if-ne v5, v7, :cond_9

    if-eq v6, v7, :cond_9

    invoke-virtual {v10}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v10

    :cond_9
    iget-object v5, p0, Lbt1;->c:LvX;

    invoke-interface {v5, v10}, LvX;->d(Landroidx/media3/common/Format;)I

    move-result v5

    invoke-virtual {v10, v5}, Landroidx/media3/common/Format;->copyWithCryptoType(I)Landroidx/media3/common/Format;

    move-result-object v5

    new-instance v6, Landroidx/media3/common/TrackGroup;

    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v7

    filled-new-array {v5}, [Landroidx/media3/common/Format;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    aput-object v6, v1, v4

    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :cond_a
    new-instance v0, Lat1;

    new-instance v2, LVc2;

    invoke-direct {v2, v1}, LVc2;-><init>([Landroidx/media3/common/TrackGroup;)V

    invoke-direct {v0, v2, v3}, Lat1;-><init>(LVc2;[Z)V

    iput-object v0, p0, Lbt1;->z:Lat1;

    iget-boolean v0, p0, Lbt1;->y:Z

    if-eqz v0, :cond_b

    iget-wide v0, p0, Lbt1;->B:J

    cmp-long v0, v0, v5

    if-nez v0, :cond_b

    iput-wide v7, p0, Lbt1;->B:J

    new-instance v0, LWs1;

    iget-object v1, p0, Lbt1;->A:LVO1;

    invoke-direct {v0, p0, v1}, LWs1;-><init>(Lbt1;LVO1;)V

    iput-object v0, p0, Lbt1;->A:LVO1;

    :cond_b
    iget-wide v0, p0, Lbt1;->B:J

    iget-object v2, p0, Lbt1;->A:LVO1;

    invoke-interface {v2}, LVO1;->g()Z

    move-result v2

    iget-boolean v3, p0, Lbt1;->C:Z

    iget-object v4, p0, Lbt1;->g:Let1;

    invoke-virtual {v4, v0, v1, v2, v3}, Let1;->w(JZZ)V

    iput-boolean v9, p0, Lbt1;->w:Z

    iget-object v0, p0, Lbt1;->r:LlY0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LlY0;

    invoke-interface {v0, p0}, LlY0;->onPrepared(LmY0;)V

    :cond_c
    :goto_6
    return-void
.end method

.method public final z(I)V
    .locals 13

    invoke-virtual {p0}, Lbt1;->u()V

    iget-object v0, p0, Lbt1;->z:Lat1;

    iget-object v1, v0, Lat1;->d:[Z

    aget-boolean v2, v1, p1

    if-nez v2, :cond_0

    iget-object v0, v0, Lat1;->a:LVc2;

    invoke-virtual {v0, p1}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v6

    iget-object v0, v6, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v5

    iget-wide v2, p0, Lbt1;->I:J

    move-wide v7, v2

    new-instance v3, LhY0;

    invoke-static {v7, v8}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v9

    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v4, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v12}, LhY0;-><init>(IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    iget-object v0, p0, Lbt1;->e:LwY0;

    invoke-virtual {v0, v3}, LwY0;->a(LhY0;)V

    const/4 v0, 0x1

    aput-boolean v0, v1, p1

    :cond_0
    return-void
.end method
