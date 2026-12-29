.class public abstract LC90;
.super Ljava/lang/Object;


# static fields
.field public static final a:[I

.field public static final b:[I

.field public static final c:[I

.field public static final d:[I

.field public static final e:LVS;

.field public static final f:Ljava/lang/Object;

.field public static g:Ljava/lang/reflect/Method;

.field public static h:Z

.field public static final i:LQ3;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LC90;->a:[I

    const/16 v0, 0x8

    new-array v0, v0, [I

    fill-array-data v0, :array_1

    sput-object v0, LC90;->b:[I

    const/16 v0, 0xe

    new-array v0, v0, [I

    fill-array-data v0, :array_2

    sput-object v0, LC90;->c:[I

    const v0, 0x1010003

    const v1, 0x1010405

    filled-new-array {v0, v1}, [I

    move-result-object v0

    sput-object v0, LC90;->d:[I

    new-instance v0, LVS;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LC90;->e:LVS;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LC90;->f:Ljava/lang/Object;

    new-instance v0, LQ3;

    const-string v1, "android.widget.extra.CHECKED"

    invoke-direct {v0, v1}, LQ3;-><init>(Ljava/lang/String;)V

    sput-object v0, LC90;->i:LQ3;

    return-void

    nop

    :array_0
    .array-data 4
        0x1010003
        0x1010121
        0x1010155
        0x1010159
        0x101031f
        0x10103ea
        0x10103fb
        0x1010402
        0x1010403
    .end array-data

    :array_1
    .array-data 4
        0x1010003
        0x10101b5
        0x10101b6
        0x1010324
        0x1010325
        0x1010326
        0x101045a
        0x101045b
    .end array-data

    :array_2
    .array-data 4
        0x1010003
        0x1010404
        0x1010405
        0x1010406
        0x1010407
        0x1010408
        0x1010409
        0x101040a
        0x101040b
        0x101040c
        0x101040d
        0x10104cb
        0x10104cc
        0x101051e
    .end array-data
.end method

.method public static A(LmE;ILjava/util/ArrayList;LOs2;)LOs2;
    .locals 7

    if-nez p1, :cond_0

    iget v0, p0, LmE;->n0:I

    goto :goto_0

    :cond_0
    iget v0, p0, LmE;->o0:I

    :goto_0
    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_4

    if-eqz p3, :cond_1

    iget v3, p3, LOs2;->b:I

    if-eq v0, v3, :cond_4

    :cond_1
    move v3, v1

    :goto_1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_5

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LOs2;

    iget v5, v4, LOs2;->b:I

    if-ne v5, v0, :cond_3

    if-eqz p3, :cond_2

    invoke-virtual {p3, p1, v4}, LOs2;->c(ILOs2;)V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_2
    move-object p3, v4

    goto :goto_2

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_4
    if-eq v0, v2, :cond_5

    return-object p3

    :cond_5
    :goto_2
    const/4 v0, 0x1

    if-nez p3, :cond_c

    instance-of v3, p0, LWj0;

    if-eqz v3, :cond_a

    move-object v3, p0

    check-cast v3, LWj0;

    move v4, v1

    :goto_3
    iget v5, v3, LWj0;->r0:I

    if-ge v4, v5, :cond_8

    iget-object v5, v3, LWj0;->q0:[LmE;

    aget-object v5, v5, v4

    if-nez p1, :cond_6

    iget v6, v5, LmE;->n0:I

    if-eq v6, v2, :cond_6

    goto :goto_4

    :cond_6
    if-ne p1, v0, :cond_7

    iget v6, v5, LmE;->o0:I

    if-eq v6, v2, :cond_7

    goto :goto_4

    :cond_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_8
    move v6, v2

    :goto_4
    if-eq v6, v2, :cond_a

    move v3, v1

    :goto_5
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_a

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LOs2;

    iget v5, v4, LOs2;->b:I

    if-ne v5, v6, :cond_9

    move-object p3, v4

    goto :goto_6

    :cond_9
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_a
    :goto_6
    if-nez p3, :cond_b

    new-instance p3, LOs2;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p3, LOs2;->a:Ljava/util/ArrayList;

    const/4 v3, 0x0

    iput-object v3, p3, LOs2;->d:Ljava/util/ArrayList;

    iput v2, p3, LOs2;->e:I

    sget v2, LOs2;->f:I

    add-int/lit8 v3, v2, 0x1

    sput v3, LOs2;->f:I

    iput v2, p3, LOs2;->b:I

    iput p1, p3, LOs2;->c:I

    :cond_b
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    iget v2, p3, LOs2;->b:I

    iget-object v3, p3, LOs2;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_d

    return-object p3

    :cond_d
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    instance-of v3, p0, LWi0;

    if-eqz v3, :cond_f

    move-object v3, p0

    check-cast v3, LWi0;

    iget-object v4, v3, LWi0;->t0:LRD;

    iget v3, v3, LWi0;->u0:I

    if-nez v3, :cond_e

    move v1, v0

    :cond_e
    invoke-virtual {v4, v1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    :cond_f
    if-nez p1, :cond_10

    iput v2, p0, LmE;->n0:I

    iget-object v0, p0, LmE;->I:LRD;

    invoke-virtual {v0, p1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    iget-object v0, p0, LmE;->K:LRD;

    invoke-virtual {v0, p1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    goto :goto_7

    :cond_10
    iput v2, p0, LmE;->o0:I

    iget-object v0, p0, LmE;->J:LRD;

    invoke-virtual {v0, p1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    iget-object v0, p0, LmE;->M:LRD;

    invoke-virtual {v0, p1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    iget-object v0, p0, LmE;->L:LRD;

    invoke-virtual {v0, p1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    :goto_7
    iget-object p0, p0, LmE;->P:LRD;

    invoke-virtual {p0, p1, p3, p2}, LRD;->c(ILOs2;Ljava/util/ArrayList;)V

    return-object p3
.end method

.method public static final B(Lty2;Lkx;Lo01;)LEF1;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metadataVersion"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, Lty2;->e(Lkx;Lo01;)LT41;

    move-result-object p0

    if-eqz p0, :cond_0

    iget-object p0, p0, LT41;->b:Ljava/lang/Object;

    check-cast p0, LEF1;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final C(Ly90;LyF;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LY51;->g:LpV;

    instance-of v1, p1, Lha0;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, Lha0;

    iget v2, v1, Lha0;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lha0;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, Lha0;

    invoke-direct {v1, p1}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p1, v1, Lha0;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lha0;->i:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget-object p0, v1, Lha0;->g:Lfa0;

    iget-object v2, v1, Lha0;->f:LYE1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v0, p1, LYE1;->a:Ljava/lang/Object;

    new-instance v3, Lfa0;

    const/4 v5, 0x0

    invoke-direct {v3, p1, v5}, Lfa0;-><init>(LYE1;I)V

    :try_start_1
    iput-object p1, v1, Lha0;->f:LYE1;

    iput-object v3, v1, Lha0;->g:Lfa0;

    iput v4, v1, Lha0;->i:I

    invoke-interface {p0, v3, v1}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v2, :cond_3

    return-object v2

    :cond_3
    move-object v2, p1

    goto :goto_2

    :catch_1
    move-exception p0

    move-object v2, p1

    move-object p1, p0

    move-object p0, v3

    :goto_1
    iget-object v3, p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;

    if-ne v3, p0, :cond_5

    invoke-interface {v1}, LyF;->getContext()LHG;

    move-result-object p0

    invoke-static {p0}, Luh0;->v(LHG;)V

    :goto_2
    iget-object p0, v2, LYE1;->a:Ljava/lang/Object;

    if-eq p0, v0, :cond_4

    return-object p0

    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    const-string p1, "Expected at least one element"

    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    throw p1
.end method

.method public static final D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LY51;->g:LpV;

    instance-of v1, p2, Lia0;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lia0;

    iget v2, v1, Lia0;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lia0;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, Lia0;

    invoke-direct {v1, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v1, Lia0;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lia0;->i:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget-object p0, v1, Lia0;->g:LQ90;

    iget-object p1, v1, Lia0;->f:LYE1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p2

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LYE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object v0, p2, LYE1;->a:Ljava/lang/Object;

    new-instance v3, LQ90;

    const/4 v5, 0x4

    invoke-direct {v3, v5, p1, p2}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    :try_start_1
    iput-object p2, v1, Lia0;->f:LYE1;

    iput-object v3, v1, Lia0;->g:LQ90;

    iput v4, v1, Lia0;->i:I

    invoke-interface {p0, v3, v1}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v2, :cond_3

    return-object v2

    :cond_3
    move-object p1, p2

    goto :goto_2

    :catch_1
    move-exception p0

    move-object p1, p2

    move-object p2, p0

    move-object p0, v3

    :goto_1
    iget-object v2, p2, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;

    if-ne v2, p0, :cond_5

    invoke-interface {v1}, LyF;->getContext()LHG;

    move-result-object p0

    invoke-static {p0}, Luh0;->v(LHG;)V

    :goto_2
    iget-object p0, p1, LYE1;->a:Ljava/lang/Object;

    if-eq p0, v0, :cond_4

    return-object p0

    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    const-string p1, "Expected at least one element matching the predicate"

    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    throw p2
.end method

.method public static final E(Ly90;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, Lja0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lja0;

    iget v1, v0, Lja0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lja0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lja0;

    invoke-direct {v0, p1}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p1, v0, Lja0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lja0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lja0;->g:Lfa0;

    iget-object v1, v0, Lja0;->f:LYE1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lfa0;

    const/4 v4, 0x1

    invoke-direct {v2, p1, v4}, Lfa0;-><init>(LYE1;I)V

    :try_start_1
    iput-object p1, v0, Lja0;->f:LYE1;

    iput-object v2, v0, Lja0;->g:Lfa0;

    iput v3, v0, Lja0;->i:I

    invoke-interface {p0, v2, v0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v1, p1

    goto :goto_2

    :catch_1
    move-exception p0

    move-object v1, p1

    move-object p1, p0

    move-object p0, v2

    :goto_1
    iget-object v2, p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;

    if-ne v2, p0, :cond_4

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p0

    invoke-static {p0}, Luh0;->v(LHG;)V

    :goto_2
    iget-object p0, v1, LYE1;->a:Ljava/lang/Object;

    return-object p0

    :cond_4
    throw p1
.end method

.method public static final F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;
    .locals 2

    sget v0, Lea0;->a:I

    new-instance v0, LJ90;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, LJ90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p0, LO90;

    const/4 p1, 0x2

    invoke-direct {p0, v0, p1}, LO90;-><init>(Ly90;I)V

    return-object p0
.end method

.method public static final G(Ly90;LHG;)Ly90;
    .locals 6

    sget-object v0, LV81;->h:LV81;

    invoke-interface {p1, v0}, LHG;->get(LGG;)LFG;

    move-result-object v0

    if-nez v0, :cond_2

    sget-object v0, Lp00;->a:Lp00;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    instance-of v0, p0, Lnf0;

    if-eqz v0, :cond_1

    check-cast p0, Lnf0;

    const/4 v0, 0x0

    const/4 v1, 0x6

    const/4 v2, 0x0

    invoke-static {p0, p1, v2, v0, v1}, LCg2;->N(Lnf0;LHG;ILcr;I)Ly90;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v0, LEv;

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v3, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, LEv;-><init>(Ly90;LHG;ILcr;I)V

    return-object v0

    :cond_2
    move-object v2, p1

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Flow context cannot contain job in it. Had "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final H(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/StackTraceElement;)Ljava/lang/String;
    .locals 4

    const-string v0, "exceptionMessage"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->lineSeparator()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    const-string v1, ": "

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p1, p2

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_1

    aget-object v2, p2, v1

    const-string v3, "\tat "

    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final I(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static J()I
    .locals 11

    const/4 v0, -0x1

    const/4 v1, 0x0

    move v3, v0

    move v2, v1

    :goto_0
    :try_start_0
    invoke-static {}, LC90;->O()I

    move-result v4

    if-ge v2, v4, :cond_3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "/sys/devices/system/cpu/cpu"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, "/cpufreq/cpuinfo_max_freq"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {v5}, Ljava/io/File;->canRead()Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x80

    new-array v6, v4, [B

    new-instance v7, Ljava/io/FileInputStream;

    invoke-direct {v7, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-static {v7, v5}, Lio/sentry/config/a;->g(Ljava/io/FileInputStream;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v5
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    :try_start_1
    invoke-virtual {v5, v6}, Ljava/io/FileInputStream;->read([B)I

    move v7, v1

    :goto_1
    aget-byte v8, v6, v7

    invoke-static {v8}, Ljava/lang/Character;->isDigit(I)Z

    move-result v8

    if-eqz v8, :cond_0

    if-ge v7, v4, :cond_0

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_0
    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v6, v1, v7}, Ljava/lang/String;-><init>([BII)V

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-le v4, v3, :cond_1

    move v3, v4

    :catch_0
    :cond_1
    :try_start_2
    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V

    goto :goto_2

    :catchall_0
    move-exception v1

    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V

    throw v1

    :cond_2
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    if-ne v3, v0, :cond_b

    new-instance v2, Ljava/io/FileInputStream;

    const-string v4, "/proc/cpuinfo"

    invoke-direct {v2, v4}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v4}, Lio/sentry/config/a;->i(Ljava/io/FileInputStream;Ljava/lang/String;)Ljava/io/FileInputStream;

    move-result-object v2
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    :try_start_3
    const-string v4, "cpu MHz"

    const/16 v5, 0x400

    new-array v5, v5, [B
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v2, v5}, Ljava/io/FileInputStream;->read([B)I

    move-result v6

    :goto_3
    if-ge v1, v6, :cond_9

    aget-byte v7, v5, v1

    const/16 v8, 0xa

    if-eq v7, v8, :cond_4

    if-nez v1, :cond_8

    :cond_4
    if-ne v7, v8, :cond_5

    add-int/lit8 v1, v1, 0x1

    :cond_5
    move v7, v1

    :goto_4
    if-ge v7, v6, :cond_8

    sub-int v8, v7, v1

    aget-byte v9, v5, v7

    invoke-virtual {v4, v8}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-eq v9, v10, :cond_6

    goto :goto_5

    :cond_6
    const/4 v9, 0x6

    if-ne v8, v9, :cond_7

    invoke-static {v7, v5}, LC90;->z(I[B)I

    move-result v1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_6

    :cond_7
    add-int/lit8 v7, v7, 0x1

    goto :goto_4

    :cond_8
    :goto_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :catch_1
    :cond_9
    move v1, v0

    :goto_6
    mul-int/lit16 v1, v1, 0x3e8

    if-le v1, v3, :cond_a

    move v3, v1

    :cond_a
    :try_start_5
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V

    :cond_b
    move v0, v3

    goto :goto_7

    :catchall_1
    move-exception v1

    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V

    throw v1
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    :catch_2
    :goto_7
    return v0
.end method

.method public static K(Ljava/lang/String;)I
    .locals 3

    const/4 v0, -0x1

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Ljava/io/FileInputStream;

    invoke-direct {v2, p0}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    invoke-static {v2, p0}, Lio/sentry/config/a;->i(Ljava/io/FileInputStream;Ljava/lang/String;)Ljava/io/FileInputStream;

    move-result-object v1

    new-instance p0, Ljava/io/BufferedReader;

    new-instance v2, Ljava/io/InputStreamReader;

    invoke-direct {v2, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {p0, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    invoke-virtual {p0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Ljava/io/BufferedReader;->close()V

    if-eqz v2, :cond_1

    const-string p0, "0-[\\d]+$"

    invoke-virtual {v2, p0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x2

    invoke-virtual {v2, p0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v0, p0, 0x1

    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    return v0

    :catchall_0
    move-exception p0

    if-eqz v1, :cond_2

    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    :cond_2
    throw p0

    :catch_2
    if-eqz v1, :cond_3

    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :cond_3
    return v0
.end method

.method public static final L(LOf0;LRf0;)Ljava/lang/Object;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extension"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LOf0;->j(LRf0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final M(LOf0;LRf0;I)Ljava/lang/Object;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extension"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LOf0;->m(LRf0;)V

    iget-object v0, p0, LOf0;->a:LK60;

    iget-object v1, p1, LRf0;->d:LPf0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LK60;->a:LoW1;

    iget-boolean v2, v1, LPf0;->c:Z

    const-string v3, "getRepeatedField() can only be called on repeated fields."

    if-eqz v2, :cond_4

    invoke-virtual {v0, v1}, LoW1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    :goto_0
    if-ge p2, v2, :cond_3

    invoke-virtual {p0, p1}, LOf0;->m(LRf0;)V

    iget-boolean p0, v1, LPf0;->c:Z

    if-eqz p0, :cond_2

    invoke-virtual {v0, v1}, LoW1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_1

    check-cast p0, Ljava/util/List;

    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p1, p0}, LRf0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    const/4 p0, 0x0

    return-object p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final N(LXN0;)LKN0;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LXN0;->getLifecycle()LHN0;

    move-result-object p0

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHN0;->a:LxZ1;

    :goto_0
    iget-object v1, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKN0;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    new-instance v1, LKN0;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v2

    sget-object v3, LJU;->a:LAP;

    sget-object v3, LlV0;->a:Lqj0;

    iget-object v3, v3, Lqj0;->e:Lqj0;

    invoke-static {v2, v3}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object v2

    invoke-direct {v1, p0, v2}, LKN0;-><init>(LHN0;LHG;)V

    iget-object v2, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    :cond_1
    const/4 v3, 0x0

    invoke-virtual {v2, v3, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object p0, LJU;->a:LAP;

    sget-object p0, LlV0;->a:Lqj0;

    iget-object p0, p0, Lqj0;->e:Lqj0;

    new-instance v0, LJN0;

    invoke-direct {v0, v1, v3}, LJN0;-><init>(LKN0;LyF;)V

    const/4 v2, 0x2

    invoke-static {v1, p0, v3, v0, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-object v1

    :cond_2
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    goto :goto_0
.end method

.method public static O()I
    .locals 3

    const/4 v0, -0x1

    :try_start_0
    const-string v1, "/sys/devices/system/cpu/possible"

    invoke-static {v1}, LC90;->K(Ljava/lang/String;)I

    move-result v1

    if-ne v1, v0, :cond_0

    const-string v1, "/sys/devices/system/cpu/present"

    invoke-static {v1}, LC90;->K(Ljava/lang/String;)I

    move-result v1

    :cond_0
    if-ne v1, v0, :cond_1

    new-instance v1, Ljava/io/File;

    const-string v2, "/sys/devices/system/cpu/"

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    sget-object v2, LC90;->e:LVS;

    invoke-virtual {v1, v2}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v1

    array-length v0, v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :cond_1
    return v1

    :catch_0
    return v0
.end method

.method public static final P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    check-cast p0, LfC;

    iget-boolean v0, p0, LfC;->S:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, LfC;->b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :cond_0
    return-void
.end method

.method public static final Q(Lzt1;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lzt1;->getGetter()LCt1;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final R(Ly90;LSG;)LzZ1;
    .locals 2

    new-instance v0, LE90;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LE90;-><init>(Ly90;LyF;)V

    const/4 p0, 0x3

    invoke-static {p1, v1, v1, v0, p0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p0

    return-object p0
.end method

.method public static final S(Lh11;LHe0;)Lh11;
    .locals 1

    new-instance v0, LdJ0;

    invoke-direct {v0, p1}, LdJ0;-><init>(LHe0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final T(Ly90;Lkotlin/jvm/functions/Function2;)LIv;
    .locals 7

    sget v0, Lea0;->a:I

    new-instance v2, Lsa0;

    const/4 v0, 0x0

    invoke-direct {v2, p1, v0}, Lsa0;-><init>(Lkotlin/jvm/functions/Function2;LyF;)V

    new-instance v1, LIv;

    const/4 v5, -0x2

    sget-object v6, Lcr;->a:Lcr;

    sget-object v4, Lp00;->a:Lp00;

    move-object v3, p0

    invoke-direct/range {v1 .. v6}, LIv;-><init>(LHe0;Ly90;LHG;ILcr;)V

    return-object v1
.end method

.method public static U(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Lgq;
    .locals 12

    const/4 v0, 0x0

    if-eqz p1, :cond_7

    const-string v1, "offsetX"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_7

    const-string v2, "offsetY"

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v3

    double-to-float v6, v3

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-float v7, v1

    const-string v1, "color"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v3, Lfq;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v3, v3, v4

    const/4 v4, 0x1

    if-eq v3, v4, :cond_2

    const/4 v4, 0x2

    if-ne v3, v4, :cond_1

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    invoke-static {v1, p0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p0

    :goto_0
    move-object v8, p0

    goto :goto_1

    :cond_1
    new-instance p0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Unsupported color type "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto :goto_0

    :cond_3
    move-object v8, v0

    :goto_1
    const-string p0, "blurRadius"

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-float p0, v1

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    move-object v9, p0

    goto :goto_2

    :cond_4
    move-object v9, v0

    :goto_2
    const-string p0, "spreadDistance"

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-float p0, v1

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    move-object v10, p0

    goto :goto_3

    :cond_5
    move-object v10, v0

    :goto_3
    const-string p0, "inset"

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :cond_6
    move-object v11, v0

    new-instance v5, Lgq;

    invoke-direct/range {v5 .. v11}, Lgq;-><init>(FFLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;)V

    return-object v5

    :cond_7
    :goto_4
    return-object v0
.end method

.method public static final V(LXB;Lkotlin/jvm/functions/Function1;)V
    .locals 2

    new-instance v0, Lca;

    const/16 v1, 0x13

    invoke-direct {v0, p1, v1}, Lca;-><init>(Ljava/lang/Object;I)V

    check-cast p0, LfC;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {p0, p1, v0}, LfC;->b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public static final W([Ljava/lang/Object;LKL1;Lte0;LXB;I)Ljava/lang/Object;
    .locals 7

    array-length v0, p0

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    shl-int/lit8 p0, p4, 0x3

    and-int/lit16 p0, p0, 0x1c00

    const/16 p4, 0x180

    or-int v5, p4, p0

    const/4 v6, 0x0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v1 .. v6}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;
    .locals 8

    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_0

    sget-object p1, Lsh0;->a:LPH1;

    :cond_0
    move-object v1, p1

    check-cast p3, LfC;

    iget-wide v2, p3, LfC;->T:J

    const/16 p1, 0x24

    invoke-static {p1}, Lbz0;->s(I)V

    invoke-static {v2, v3, p1}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object v3

    const-string p1, "toString(...)"

    invoke-static {v3, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"

    invoke-static {v1, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LvL1;->a:LD02;

    invoke-virtual {p3, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, LtL1;

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    const/4 p5, 0x0

    sget-object v6, LWB;->a:LZ81;

    if-ne p1, v6, :cond_3

    if-eqz v2, :cond_1

    invoke-interface {v2, v3}, LtL1;->e(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {v1, p1}, LKL1;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_1
    move-object p1, p5

    :goto_0
    if-nez p1, :cond_2

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    :cond_2
    move-object v4, p1

    new-instance v0, LpL1;

    move-object v5, p0

    invoke-direct/range {v0 .. v5}, LpL1;-><init>(LKL1;LtL1;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    invoke-virtual {p3, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object p1, v0

    goto :goto_1

    :cond_3
    move-object v5, p0

    :goto_1
    check-cast p1, LpL1;

    iget-object p0, p1, LpL1;->e:[Ljava/lang/Object;

    invoke-static {v5, p0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_4

    iget-object p5, p1, LpL1;->d:Ljava/lang/Object;

    :cond_4
    if-nez p5, :cond_5

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p5

    :cond_5
    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result p0

    and-int/lit8 p2, p4, 0x70

    xor-int/lit8 p2, p2, 0x30

    const/16 v0, 0x20

    if-le p2, v0, :cond_6

    invoke-virtual {p3, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    :cond_6
    and-int/lit8 p2, p4, 0x30

    if-ne p2, v0, :cond_8

    :cond_7
    const/4 p2, 0x1

    goto :goto_2

    :cond_8
    const/4 p2, 0x0

    :goto_2
    or-int/2addr p0, p2

    invoke-virtual {p3, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p0, p2

    invoke-virtual {p3, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p0, p2

    invoke-virtual {p3, p5}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p0, p2

    invoke-virtual {p3, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p0, p2

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p0, :cond_a

    if-ne p2, v6, :cond_9

    goto :goto_3

    :cond_9
    move-object v5, p5

    goto :goto_4

    :cond_a
    :goto_3
    new-instance v0, LZh1;

    const/4 v7, 0x1

    move-object v4, v3

    move-object v6, v5

    move-object v5, p5

    move-object v3, v2

    move-object v2, v1

    move-object v1, p1

    invoke-direct/range {v0 .. v7}, LZh1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p3, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object p2, v0

    :goto_4
    check-cast p2, Lte0;

    invoke-static {p2, p3}, LGz0;->p(Lte0;LXB;)V

    return-object v5
.end method

.method public static final Y(LtI0;Ljava/util/ArrayList;)LtI0;
    .locals 7

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lbg2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v1, Lbg2;->c:LtI0;

    iget-object v4, v1, Lbg2;->b:LtI0;

    iget-object v1, v1, Lbg2;->a:LEg2;

    sget-object v5, LvI0;->a:LL81;

    invoke-virtual {v5, v4, v3}, LL81;->b(LtI0;LtI0;)Z

    invoke-static {v4, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v5

    sget-object v6, LRl2;->d:LRl2;

    if-ne v5, v6, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v4}, LhI0;->F(LtI0;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v5

    if-eq v5, v6, :cond_2

    new-instance v2, LIZ1;

    sget-object v4, LRl2;->e:LRl2;

    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v1

    if-ne v4, v1, :cond_1

    sget-object v4, LRl2;->c:LRl2;

    :cond_1
    invoke-direct {v2, v3, v4}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_2

    :cond_2
    if-eqz v3, :cond_6

    invoke-static {v3}, LhI0;->y(LtI0;)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v3}, LtI0;->t0()Z

    move-result v2

    if-eqz v2, :cond_4

    new-instance v2, LIZ1;

    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v1

    if-ne v6, v1, :cond_3

    sget-object v6, LRl2;->c:LRl2;

    :cond_3
    invoke-direct {v2, v4, v6}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_2

    :cond_4
    new-instance v2, LIZ1;

    sget-object v4, LRl2;->e:LRl2;

    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v1

    if-ne v4, v1, :cond_5

    sget-object v4, LRl2;->c:LRl2;

    :cond_5
    invoke-direct {v2, v3, v4}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_2

    :cond_6
    const/16 p0, 0x8c

    invoke-static {p0}, LhI0;->a(I)V

    throw v2

    :cond_7
    :goto_1
    new-instance v2, LIZ1;

    invoke-direct {v2, v4}, LIZ1;-><init>(LtI0;)V

    :goto_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_8
    const/4 p1, 0x6

    invoke-static {p0, v0, v2, p1}, Lqh2;->j0(LtI0;Ljava/util/List;LUd;I)LtI0;

    move-result-object p0

    return-object p0
.end method

.method public static final Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    check-cast p0, LfC;

    iget-boolean v0, p0, LfC;->S:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, LfC;->j0(Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, LfC;->b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public static a()LQA;
    .locals 2

    new-instance v0, LQA;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LnB0;-><init>(Z)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LnB0;->O(LZA0;)V

    return-object v0
.end method

.method public static final a0(LJb2;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LtM1;->d:LyF;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v0

    invoke-static {v0}, LFB1;->f0(LHG;)LCQ;

    move-result-object v0

    iget-wide v1, p0, LJb2;->e:J

    iget-object v3, p0, Lq0;->c:LHG;

    invoke-interface {v0, v1, v2, p0, v3}, LCQ;->M(JLjava/lang/Runnable;LHG;)LRU;

    move-result-object v0

    new-instance v1, LUU;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LUU;-><init>(Ljava/lang/Object;I)V

    const/4 v0, 0x1

    invoke-static {p0, v0, v1}, Luh0;->B(LZA0;ZLdB0;)LRU;

    const/4 v0, 0x0

    invoke-static {p0, v0, p0, p1}, LeM;->o0(LtM1;ZLtM1;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lde2;Lh11;Llf2;Lkotlin/jvm/functions/Function1;LwB;LXB;I)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v6, p1

    move/from16 v7, p6

    move-object/from16 v8, p5

    check-cast v8, LfC;

    const v0, -0x6fe6665e

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v8, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v7

    and-int/lit8 v3, v7, 0x30

    if-nez v3, :cond_2

    invoke-virtual {v8, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/16 v3, 0x20

    goto :goto_1

    :cond_1
    const/16 v3, 0x10

    :goto_1
    or-int/2addr v0, v3

    :cond_2
    and-int/lit16 v3, v7, 0x180

    if-nez v3, :cond_4

    move-object/from16 v3, p2

    invoke-virtual {v8, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v4, 0x100

    goto :goto_2

    :cond_3
    const/16 v4, 0x80

    :goto_2
    or-int/2addr v0, v4

    goto :goto_3

    :cond_4
    move-object/from16 v3, p2

    :goto_3
    or-int/lit16 v0, v0, 0xc00

    and-int/lit16 v4, v7, 0x6000

    if-nez v4, :cond_6

    move-object/from16 v4, p4

    invoke-virtual {v8, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x4000

    goto :goto_4

    :cond_5
    const/16 v5, 0x2000

    :goto_4
    or-int/2addr v0, v5

    goto :goto_5

    :cond_6
    move-object/from16 v4, p4

    :goto_5
    and-int/lit16 v5, v0, 0x2493

    const/16 v9, 0x2492

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eq v5, v9, :cond_7

    move v5, v10

    goto :goto_6

    :cond_7
    move v5, v11

    :goto_6
    and-int/lit8 v9, v0, 0x1

    invoke-virtual {v8, v9, v5}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v9, LWB;->a:LZ81;

    if-ne v5, v9, :cond_8

    sget-object v5, Li3;->I:Li3;

    invoke-virtual {v8, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    move-object v12, v5

    check-cast v12, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_9

    new-instance v5, LlX1;

    invoke-direct {v5}, LlX1;-><init>()V

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v5, v13}, LlX1;->add(Ljava/lang/Object;)Z

    invoke-virtual {v8, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    move-object v13, v5

    check-cast v13, LlX1;

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_a

    sget-object v5, LXL1;->a:[J

    new-instance v5, LO31;

    invoke-direct {v5}, LO31;-><init>()V

    invoke-virtual {v8, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    move-object v14, v5

    check-cast v14, LO31;

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v5

    iget-object v15, v1, Lde2;->d:LOl1;

    invoke-virtual {v15}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const v5, 0x12da4980

    if-eqz v2, :cond_10

    const v2, 0x13244968

    invoke-virtual {v8, v2}, LfC;->Y(I)V

    invoke-virtual {v13}, LlX1;->size()I

    move-result v2

    if-ne v2, v10, :cond_c

    invoke-virtual {v13, v11}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v15}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v2, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {v8, v5}, LfC;->Y(I)V

    :goto_7
    invoke-virtual {v8, v11}, LfC;->p(Z)V

    goto :goto_a

    :cond_c
    :goto_8
    const v2, 0x1326563a

    invoke-virtual {v8, v2}, LfC;->Y(I)V

    const/16 v2, 0xe

    and-int/2addr v0, v2

    const/4 v10, 0x4

    if-ne v0, v10, :cond_d

    const/4 v0, 0x1

    goto :goto_9

    :cond_d
    move v0, v11

    :goto_9
    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_e

    if-ne v10, v9, :cond_f

    :cond_e
    new-instance v10, Lt7;

    invoke-direct {v10, v1, v2}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v8, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v10, Lkotlin/jvm/functions/Function1;

    invoke-static {v13, v10}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v14}, LO31;->a()V

    goto :goto_7

    :goto_a
    invoke-virtual {v8, v11}, LfC;->p(Z)V

    goto :goto_b

    :cond_10
    invoke-virtual {v8, v5}, LfC;->Y(I)V

    goto :goto_a

    :goto_b
    invoke-virtual {v15}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v14, v0}, LO31;->b(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const v0, 0x132a41bb

    invoke-virtual {v8, v0}, LfC;->Y(I)V

    invoke-virtual {v13}, LlX1;->listIterator()Ljava/util/ListIterator;

    move-result-object v0

    move v2, v11

    :goto_c
    move-object v5, v0

    check-cast v5, Lik0;

    invoke-virtual {v5}, Lik0;->hasNext()Z

    move-result v9

    const/4 v10, -0x1

    if-eqz v9, :cond_12

    invoke-virtual {v5}, Lik0;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v12, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v15}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v12, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v5, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_11

    goto :goto_d

    :cond_11
    add-int/lit8 v2, v2, 0x1

    goto :goto_c

    :cond_12
    move v2, v10

    :goto_d
    if-ne v2, v10, :cond_13

    invoke-virtual {v15}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v13, v0}, LlX1;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_13
    invoke-virtual {v15}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v13, v2, v0}, LlX1;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :goto_e
    invoke-virtual {v14}, LO31;->a()V

    invoke-virtual {v13}, LlX1;->size()I

    move-result v9

    move v10, v11

    :goto_f
    if-ge v10, v9, :cond_14

    invoke-virtual {v13, v10}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v3

    new-instance v0, LCH;

    const/4 v5, 0x0

    move-object/from16 v2, p2

    invoke-direct/range {v0 .. v5}, LCH;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v1, -0x37b2e7f5

    invoke-static {v1, v0, v8}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    invoke-virtual {v14, v3, v0}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p4

    goto :goto_f

    :cond_14
    :goto_10
    invoke-virtual {v8, v11}, LfC;->p(Z)V

    goto :goto_11

    :cond_15
    invoke-virtual {v8, v5}, LfC;->Y(I)V

    goto :goto_10

    :goto_11
    sget-object v0, LyV0;->b:LDn;

    invoke-static {v11, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v1, v8, LfC;->T:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v2

    invoke-static {v8, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v5, v8, LfC;->S:Z

    if-eqz v5, :cond_16

    invoke-virtual {v8, v4}, LfC;->k(Lte0;)V

    goto :goto_12

    :cond_16
    invoke-virtual {v8}, LfC;->m0()V

    :goto_12
    sget-object v4, LTB;->f:LAb;

    invoke-static {v8, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {v8, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {v8, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {v8, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {v8, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, -0x4e3e53b8

    invoke-virtual {v8, v0}, LfC;->Y(I)V

    invoke-virtual {v13}, LlX1;->size()I

    move-result v0

    move v1, v11

    :goto_13
    if-ge v1, v0, :cond_18

    invoke-virtual {v13, v1}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v2

    const v3, 0x45d4d0b9

    invoke-interface {v12, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v8, v3, v4}, LfC;->V(ILjava/lang/Object;)V

    invoke-virtual {v14, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function2;

    if-nez v2, :cond_17

    const v2, 0x74c5d4d0

    invoke-virtual {v8, v2}, LfC;->Y(I)V

    :goto_14
    invoke-virtual {v8, v11}, LfC;->p(Z)V

    goto :goto_15

    :cond_17
    const v3, 0x45d4d551

    invoke-virtual {v8, v3}, LfC;->Y(I)V

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v8, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_14

    :goto_15
    invoke-virtual {v8, v11}, LfC;->p(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_13

    :cond_18
    invoke-virtual {v8, v11}, LfC;->p(Z)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, LfC;->p(Z)V

    move-object v4, v12

    goto :goto_16

    :cond_19
    invoke-virtual {v8}, LfC;->R()V

    move-object/from16 v4, p3

    :goto_16
    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1a

    new-instance v0, Lec;

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move-object v2, v6

    move v6, v7

    invoke-direct/range {v0 .. v6}, Lec;-><init>(Lde2;Lh11;Llf2;Lkotlin/jvm/functions/Function1;LwB;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1a
    return-void
.end method

.method public static final b0(Ly90;LSG;I)LsD1;
    .locals 8

    invoke-static {p0, p2}, LHP;->s(Ly90;I)Laa;

    move-result-object p0

    iget v0, p0, Laa;->a:I

    iget-object v1, p0, Laa;->c:Ljava/lang/Object;

    check-cast v1, Lcr;

    invoke-static {p2, v0, v1}, LU51;->c(IILcr;)LpT1;

    move-result-object v5

    iget-object p2, p0, Laa;->d:Ljava/lang/Object;

    check-cast p2, LHG;

    iget-object p0, p0, Laa;->b:Ljava/lang/Object;

    move-object v4, p0

    check-cast v4, Ly90;

    sget-object v6, LU51;->e:LpV;

    sget-object v3, LFT1;->a:LQc1;

    invoke-virtual {v3, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object p0, LVG;->a:LVG;

    goto :goto_0

    :cond_0
    sget-object p0, LVG;->d:LVG;

    :goto_0
    new-instance v2, Lna0;

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lna0;-><init>(LGT1;Ly90;LS31;Ljava/lang/Object;LyF;)V

    invoke-static {p1, p2}, LK8;->T(LSG;LHG;)LHG;

    move-result-object p1

    sget-object p2, LVG;->b:LVG;

    if-ne p0, p2, :cond_1

    new-instance p2, LFM0;

    invoke-direct {p2, p1, v2}, LFM0;-><init>(LHG;Lkotlin/jvm/functions/Function2;)V

    goto :goto_1

    :cond_1
    new-instance p2, LzZ1;

    const/4 v0, 0x1

    invoke-direct {p2, p1, v0}, Lq0;-><init>(LHG;Z)V

    :goto_1
    invoke-virtual {p2, p0, p2, v2}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    new-instance p0, LsD1;

    invoke-direct {p0, v5}, LsD1;-><init>(LpT1;)V

    return-object p0
.end method

.method public static final c(Ljava/lang/Object;Lh11;Llf2;Ljava/lang/String;LwB;LXB;I)V
    .locals 8

    move-object v5, p5

    check-cast v5, LfC;

    const p5, -0x1e970fed

    invoke-virtual {v5, p5}, LfC;->a0(I)LfC;

    invoke-virtual {v5, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_0

    const/4 p5, 0x4

    goto :goto_0

    :cond_0
    const/4 p5, 0x2

    :goto_0
    or-int/2addr p5, p6

    invoke-virtual {v5, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    goto :goto_1

    :cond_1
    const/16 v0, 0x10

    :goto_1
    or-int/2addr p5, v0

    or-int/lit16 p5, p5, 0xc00

    and-int/lit16 v0, p5, 0x2493

    const/16 v1, 0x2492

    if-eq v0, v1, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    and-int/lit8 v1, p5, 0x1

    invoke-virtual {v5, v1, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_3

    and-int/lit8 p3, p5, 0xe

    or-int/lit8 p3, p3, 0x30

    const-string v7, "Crossfade"

    invoke-static {p0, v7, v5, p3}, Lfe2;->d(Ljava/lang/Object;Ljava/lang/String;LXB;I)Lde2;

    move-result-object v0

    const p3, 0xe3f0

    and-int v6, p5, p3

    const/4 v3, 0x0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p4

    invoke-static/range {v0 .. v6}, LC90;->b(Lde2;Lh11;Llf2;Lkotlin/jvm/functions/Function1;LwB;LXB;I)V

    move-object p2, v1

    move-object p5, v4

    move-object p4, v7

    goto :goto_3

    :cond_3
    move-object v2, p2

    move-object p5, p4

    move-object p2, p1

    invoke-virtual {v5}, LfC;->R()V

    move-object p4, p3

    :goto_3
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_4

    move-object p1, p0

    new-instance p0, LzH;

    move-object p3, v2

    invoke-direct/range {p0 .. p6}, LzH;-><init>(Ljava/lang/Object;Lh11;Llf2;Ljava/lang/String;LwB;I)V

    iput-object p0, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_4
    return-void
.end method

.method public static final c0(Ly90;LAF;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LY51;->g:LpV;

    instance-of v1, p1, Lka0;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, Lka0;

    iget v2, v1, Lka0;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lka0;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, Lka0;

    invoke-direct {v1, p1}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p1, v1, Lka0;->g:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lka0;->h:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget-object p0, v1, Lka0;->f:LYE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v0, p1, LYE1;->a:Ljava/lang/Object;

    new-instance v3, Lfa0;

    const/4 v5, 0x2

    invoke-direct {v3, p1, v5}, Lfa0;-><init>(LYE1;I)V

    iput-object p1, v1, Lka0;->f:LYE1;

    iput v4, v1, Lka0;->h:I

    invoke-interface {p0, v3, v1}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v2, :cond_3

    return-object v2

    :cond_3
    move-object p0, p1

    :goto_1
    iget-object p0, p0, LYE1;->a:Ljava/lang/Object;

    if-eq p0, v0, :cond_4

    return-object p0

    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    const-string p1, "Flow is empty"

    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V
    .locals 18

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v8, p8

    move-object/from16 v0, p7

    check-cast v0, LfC;

    const v1, 0x441d0e20

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    move-object/from16 v10, p0

    invoke-virtual {v0, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v8

    and-int/lit8 v4, v8, 0x30

    if-nez v4, :cond_2

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v4, 0x20

    goto :goto_1

    :cond_1
    const/16 v4, 0x10

    :goto_1
    or-int/2addr v1, v4

    :cond_2
    and-int/lit16 v4, v8, 0x180

    if-nez v4, :cond_4

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v4, 0x100

    goto :goto_2

    :cond_3
    const/16 v4, 0x80

    :goto_2
    or-int/2addr v1, v4

    :cond_4
    and-int/lit8 v4, p9, 0x8

    if-eqz v4, :cond_5

    or-int/lit16 v1, v1, 0xc00

    move-object/from16 v6, p3

    goto :goto_4

    :cond_5
    move-object/from16 v6, p3

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_3

    :cond_6
    const/16 v7, 0x400

    :goto_3
    or-int/2addr v1, v7

    :goto_4
    and-int/lit8 v7, p9, 0x10

    if-eqz v7, :cond_8

    or-int/lit16 v1, v1, 0x6000

    :cond_7
    move-object/from16 v9, p4

    goto :goto_6

    :cond_8
    and-int/lit16 v9, v8, 0x6000

    if-nez v9, :cond_7

    move-object/from16 v9, p4

    invoke-virtual {v0, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    const/16 v11, 0x4000

    goto :goto_5

    :cond_9
    const/16 v11, 0x2000

    :goto_5
    or-int/2addr v1, v11

    :goto_6
    and-int/lit8 v11, p9, 0x20

    if-eqz v11, :cond_a

    const/high16 v12, 0x30000

    or-int/2addr v1, v12

    move/from16 v12, p5

    goto :goto_8

    :cond_a
    move/from16 v12, p5

    invoke-virtual {v0, v12}, LfC;->c(F)Z

    move-result v13

    if-eqz v13, :cond_b

    const/high16 v13, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v13, 0x10000

    :goto_7
    or-int/2addr v1, v13

    :goto_8
    and-int/lit8 v13, p9, 0x40

    const/high16 v14, 0x180000

    if-eqz v13, :cond_d

    or-int/2addr v1, v14

    :cond_c
    move-object/from16 v14, p6

    goto :goto_a

    :cond_d
    and-int/2addr v14, v8

    if-nez v14, :cond_c

    move-object/from16 v14, p6

    invoke-virtual {v0, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_e

    const/high16 v15, 0x100000

    goto :goto_9

    :cond_e
    const/high16 v15, 0x80000

    :goto_9
    or-int/2addr v1, v15

    :goto_a
    const v15, 0x92493

    and-int/2addr v15, v1

    const v5, 0x92492

    move/from16 v16, v1

    const/4 v1, 0x1

    if-eq v15, v5, :cond_f

    move v5, v1

    goto :goto_b

    :cond_f
    const/4 v5, 0x0

    :goto_b
    and-int/lit8 v15, v16, 0x1

    invoke-virtual {v0, v15, v5}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_1a

    if-eqz v4, :cond_10

    sget-object v4, LyV0;->f:LDn;

    move/from16 v17, v11

    move-object v11, v4

    move/from16 v4, v17

    goto :goto_c

    :cond_10
    move v4, v11

    move-object v11, v6

    :goto_c
    if-eqz v7, :cond_11

    sget-object v5, LaF;->b:LwN;

    move-object v12, v5

    goto :goto_d

    :cond_11
    move-object v12, v9

    :goto_d
    if-eqz v4, :cond_12

    const/high16 v4, 0x3f800000    # 1.0f

    move/from16 v17, v13

    move v13, v4

    move/from16 v4, v17

    goto :goto_e

    :cond_12
    move v4, v13

    move/from16 v13, p5

    :goto_e
    if-eqz v4, :cond_13

    const/4 v4, 0x0

    move-object v14, v4

    :cond_13
    sget-object v4, Le11;->a:Le11;

    sget-object v5, LWB;->a:LZ81;

    if-eqz v2, :cond_17

    const v6, 0x7133d784

    invoke-virtual {v0, v6}, LfC;->Y(I)V

    and-int/lit8 v6, v16, 0x70

    const/16 v7, 0x20

    if-ne v6, v7, :cond_14

    move v6, v1

    goto :goto_f

    :cond_14
    const/4 v6, 0x0

    :goto_f
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_15

    if-ne v7, v5, :cond_16

    :cond_15
    new-instance v7, Lkr0;

    const/4 v6, 0x0

    invoke-direct {v7, v2, v6}, Lkr0;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v7, Lkotlin/jvm/functions/Function1;

    const/4 v6, 0x0

    invoke-static {v4, v6, v7}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v4

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    goto :goto_10

    :cond_17
    const/4 v6, 0x0

    const v7, 0x713643c2

    invoke-virtual {v0, v7}, LfC;->Y(I)V

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    :goto_10
    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    invoke-static {v4}, LR81;->t(Lh11;)Lh11;

    move-result-object v9

    const/4 v15, 0x2

    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/draw/a;->a(Lh11;Lhl1;Lp7;LcF;FLDz;I)Lh11;

    move-result-object v4

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v5, :cond_18

    sget-object v6, Li9;->h:Li9;

    invoke-virtual {v0, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_18
    check-cast v6, LnX0;

    iget-wide v9, v0, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-static {v0, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v7

    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_19

    invoke-virtual {v0, v9}, LfC;->k(Lte0;)V

    goto :goto_11

    :cond_19
    invoke-virtual {v0}, LfC;->m0()V

    :goto_11
    sget-object v9, LTB;->f:LAb;

    invoke-static {v0, v6, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->e:LAb;

    invoke-static {v0, v7, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->h:Li3;

    invoke-static {v0, v6}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v6, LTB;->d:LAb;

    invoke-static {v0, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LTB;->g:LAb;

    invoke-static {v0, v4, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    move-object v4, v11

    move-object v5, v12

    move v6, v13

    :goto_12
    move-object v7, v14

    goto :goto_13

    :cond_1a
    invoke-virtual {v0}, LfC;->R()V

    move-object v4, v6

    move-object v5, v9

    move/from16 v6, p5

    goto :goto_12

    :goto_13
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_1b

    new-instance v0, Llr0;

    move-object/from16 v1, p0

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, Llr0;-><init>(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;II)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1b
    return-void
.end method

.method public static d0(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/io/StringWriter;

    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    new-instance v1, Ljava/io/PrintWriter;

    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    invoke-virtual {p0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    invoke-virtual {v1}, Ljava/io/PrintWriter;->flush()V

    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final e(LXq0;Lh11;Lp7;LcF;LDz;LXB;II)V
    .locals 14

    move/from16 v0, p6

    and-int/lit8 v1, p7, 0x8

    if-eqz v1, :cond_0

    sget-object v1, LyV0;->f:LDn;

    move-object v5, v1

    goto :goto_0

    :cond_0
    move-object/from16 v5, p2

    :goto_0
    and-int/lit8 v1, p7, 0x10

    if-eqz v1, :cond_1

    sget-object v1, LaF;->b:LwN;

    move-object v6, v1

    goto :goto_1

    :cond_1
    move-object/from16 v6, p3

    :goto_1
    and-int/lit8 v1, p7, 0x40

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    move-object v8, v1

    goto :goto_2

    :cond_2
    move-object/from16 v8, p4

    :goto_2
    move-object/from16 v9, p5

    check-cast v9, LfC;

    invoke-virtual {v9, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_3

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_4

    :cond_3
    move-object v1, p0

    check-cast v1, LG9;

    iget-object v2, v1, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    iget-object v1, v1, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    int-to-long v2, v2

    const/16 v4, 0x20

    shl-long/2addr v2, v4

    int-to-long v10, v1

    const-wide v12, 0xffffffffL

    and-long/2addr v10, v12

    or-long v1, v2, v10

    new-instance v3, Landroidx/compose/ui/graphics/painter/BitmapPainter;

    invoke-direct {v3, p0, v1, v2}, Landroidx/compose/ui/graphics/painter/BitmapPainter;-><init>(LXq0;J)V

    const/4 p0, 0x1

    iput p0, v3, Landroidx/compose/ui/graphics/painter/BitmapPainter;->g:I

    invoke-virtual {v9, v3}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v3

    :cond_4
    check-cast v2, Landroidx/compose/ui/graphics/painter/BitmapPainter;

    and-int/lit16 p0, v0, 0x380

    const/16 v1, 0x38

    or-int/2addr p0, v1

    const v1, 0xe000

    and-int/2addr v0, v1

    or-int v10, p0, v0

    const/4 v11, 0x0

    const/4 v3, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    move-object v4, p1

    invoke-static/range {v2 .. v11}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    return-void
.end method

.method public static final e0(JJJLjava/lang/String;)J
    .locals 4

    sget v0, LU42;->a:I

    :try_start_0
    invoke-static {p6}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_0

    return-wide p0

    :cond_0
    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p0

    const/16 p1, 0x27

    const-string v1, "System property \'"

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long p0, p2, v2

    if-gtz p0, :cond_1

    cmp-long p0, v2, p4

    if-gtz p0, :cond_1

    return-wide v2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "\' should be in range "

    invoke-virtual {v0, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, ".."

    const-string p3, ", but is \'"

    invoke-static {v0, p2, p4, p5, p3}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "\' has unrecognized value \'"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final f(LiV1;LVp;)LpP1;
    .locals 4

    invoke-virtual {p0}, LiV1;->j()LyH;

    move-result-object v0

    iget-object p0, p0, LiV1;->d:Ljava/lang/Object;

    check-cast p0, LOw;

    sget-object v1, LyH;->a:LyH;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    new-instance v1, LpP1;

    invoke-static {p0, v0, v3, p1}, LC90;->i(LOw;ZZLVp;)LoP1;

    move-result-object v3

    invoke-static {p0, v0, v2, p1}, LC90;->i(LOw;ZZLVp;)LoP1;

    move-result-object p0

    invoke-direct {v1, v3, p0, v0}, LpP1;-><init>(LoP1;LoP1;Z)V

    return-object v1
.end method

.method public static f0(IILjava/lang/String;)I
    .locals 7

    and-int/lit8 p1, p1, 0x8

    if-eqz p1, :cond_0

    const p1, 0x7fffffff

    goto :goto_0

    :cond_0
    const p1, 0x1ffffe

    :goto_0
    int-to-long v0, p0

    const/4 p0, 0x1

    int-to-long v2, p0

    int-to-long v4, p1

    move-object v6, p2

    invoke-static/range {v0 .. v6}, LC90;->e0(JJJLjava/lang/String;)J

    move-result-wide p0

    long-to-int p0, p0

    return p0
.end method

.method public static final g(LiV1;LOw;LoP1;)LoP1;
    .locals 16

    move-object/from16 v1, p1

    move-object/from16 v6, p2

    iget v7, v1, LOw;->c:I

    iget v8, v1, LOw;->b:I

    move-object/from16 v4, p0

    iget-boolean v9, v4, LiV1;->b:Z

    if-eqz v9, :cond_0

    move v2, v8

    goto :goto_0

    :cond_0
    move v2, v7

    :goto_0
    iget-object v0, v1, LOw;->e:Ljava/lang/Object;

    move-object v10, v0

    check-cast v10, Le92;

    iget v11, v1, LOw;->d:I

    sget-object v12, LOM0;->c:LOM0;

    new-instance v0, LrP1;

    const/4 v13, 0x0

    invoke-direct {v0, v1, v2, v13}, LrP1;-><init>(Ljava/lang/Object;II)V

    invoke-static {v12, v0}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v5

    if-eqz v9, :cond_1

    move v3, v7

    goto :goto_1

    :cond_1
    move v3, v8

    :goto_1
    new-instance v0, LsP1;

    invoke-direct/range {v0 .. v5}, LsP1;-><init>(LOw;IILiV1;Lkotlin/Lazy;)V

    invoke-static {v12, v0}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    const-wide/16 v3, 0x1

    iget-wide v14, v6, LoP1;->c:J

    cmp-long v3, v3, v14

    if-eqz v3, :cond_2

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoP1;

    return-object v0

    :cond_2
    if-ne v2, v11, :cond_3

    return-object v6

    :cond_3
    iget-object v3, v10, Le92;->b:LS21;

    invoke-virtual {v3, v11}, LS21;->d(I)I

    move-result v3

    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    if-eq v4, v3, :cond_4

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoP1;

    return-object v0

    :cond_4
    iget v3, v6, LoP1;->b:I

    invoke-virtual {v10, v3}, Le92;->j(I)J

    move-result-wide v4

    const/4 v6, -0x1

    if-ne v11, v6, :cond_5

    goto :goto_3

    :cond_5
    if-ne v2, v11, :cond_6

    goto :goto_5

    :cond_6
    if-ge v8, v7, :cond_7

    sget-object v6, LyH;->b:LyH;

    goto :goto_2

    :cond_7
    if-le v8, v7, :cond_8

    sget-object v6, LyH;->a:LyH;

    goto :goto_2

    :cond_8
    sget-object v6, LyH;->c:LyH;

    :goto_2
    sget-object v7, LyH;->a:LyH;

    if-ne v6, v7, :cond_9

    const/4 v13, 0x1

    :cond_9
    xor-int v6, v9, v13

    if-eqz v6, :cond_a

    if-ge v2, v11, :cond_d

    goto :goto_3

    :cond_a
    if-le v2, v11, :cond_d

    :goto_3
    sget v6, Lv92;->c:I

    const/16 v6, 0x20

    shr-long v6, v4, v6

    long-to-int v6, v6

    if-eq v3, v6, :cond_c

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    long-to-int v4, v4

    if-ne v3, v4, :cond_b

    goto :goto_4

    :cond_b
    invoke-virtual {v1, v2}, LOw;->b(I)LoP1;

    move-result-object v0

    return-object v0

    :cond_c
    :goto_4
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoP1;

    return-object v0

    :cond_d
    :goto_5
    invoke-virtual {v1, v2}, LOw;->b(I)LoP1;

    move-result-object v0

    return-object v0
.end method

.method public static g0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;
    .locals 9

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    if-ge v3, v4, :cond_2

    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    sget-object v5, Ly6;->a:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v5, v4

    packed-switch v4, :pswitch_data_0

    invoke-static {}, Lcom/adjust/sdk/AdjustFactory;->getLogger()Lcom/adjust/sdk/ILogger;

    move-result-object v4

    const-string v5, "Could not convert object with index: "

    const-string v6, "."

    invoke-static {v3, v5, v6}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-array v6, v2, [Ljava/lang/Object;

    invoke-interface {v4, v5, v6}, Lcom/adjust/sdk/ILogger;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_0
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getArray(I)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v1

    invoke-static {v1}, LC90;->g0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;

    move-result-object v1

    goto :goto_1

    :pswitch_1
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v4

    invoke-static {v4}, LC90;->h0(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :pswitch_2
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :pswitch_3
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v4

    double-to-int v6, v4

    int-to-double v7, v6

    cmpl-double v7, v4, v7

    if-nez v7, :cond_1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :pswitch_4
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :pswitch_5
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "exception"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq p0, p1, :cond_3

    sget-object v0, LDz0;->a:Ljava/lang/Integer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x13

    if-lt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_2

    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    return-void

    :cond_2
    sget-object v0, Lto1;->a:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_3

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-void
.end method

.method public static h0(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;
    .locals 10

    const/4 v0, 0x0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v2

    if-nez v2, :cond_1

    :goto_0
    return-object v0

    :cond_1
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    :goto_1
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v3

    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    sget-object v5, Ly6;->a:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v5, v4

    const/4 v5, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-static {}, Lcom/adjust/sdk/AdjustFactory;->getLogger()Lcom/adjust/sdk/ILogger;

    move-result-object v4

    const-string v6, "Could not convert object with key: "

    const-string v7, "."

    invoke-static {v6, v3, v7}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    new-array v7, v5, [Ljava/lang/Object;

    invoke-interface {v4, v6, v7}, Lcom/adjust/sdk/ILogger;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    :pswitch_0
    move-object v4, v0

    goto :goto_2

    :pswitch_1
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v4

    invoke-static {v4}, LC90;->g0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;

    move-result-object v4

    goto :goto_2

    :pswitch_2
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v4

    invoke-static {v4}, LC90;->h0(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object v4

    goto :goto_2

    :pswitch_3
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    :pswitch_4
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v6

    double-to-int v4, v6

    int-to-double v8, v4

    cmpl-double v8, v6, v8

    if-nez v8, :cond_2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_2

    :cond_2
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    goto :goto_2

    :pswitch_5
    invoke-interface {p0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    :goto_2
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_3

    invoke-static {}, Lcom/adjust/sdk/AdjustFactory;->getLogger()Lcom/adjust/sdk/ILogger;

    move-result-object v4

    const-string v6, "Null parameter inside key-value pair with key: "

    invoke-static {v6, v3}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-array v5, v5, [Ljava/lang/Object;

    invoke-interface {v4, v3, v5}, Lcom/adjust/sdk/ILogger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static final i(LOw;ZZLVp;)LoP1;
    .locals 2

    if-eqz p2, :cond_0

    iget v0, p0, LOw;->b:I

    goto :goto_0

    :cond_0
    iget v0, p0, LOw;->c:I

    :goto_0
    invoke-interface {p3, p0, v0}, LVp;->j(LOw;I)J

    move-result-wide v0

    xor-int/2addr p1, p2

    if-eqz p1, :cond_1

    sget p1, Lv92;->c:I

    const/16 p1, 0x20

    shr-long p1, v0, p1

    :goto_1
    long-to-int p1, p1

    goto :goto_2

    :cond_1
    sget p1, Lv92;->c:I

    const-wide p1, 0xffffffffL

    and-long/2addr p1, v0

    goto :goto_1

    :goto_2
    invoke-virtual {p0, p1}, LOw;->b(I)LoP1;

    move-result-object p0

    return-object p0
.end method

.method public static final i0(Ljava/util/List;Lkm1;)V
    .locals 31

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lia;

    iget-object v2, v1, Lia;->a:Landroid/graphics/Path;

    iget-object v3, v1, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->getFillType()Landroid/graphics/Path$FillType;

    move-result-object v2

    sget-object v4, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-ne v2, v4, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    move v2, v6

    :goto_0
    invoke-virtual {v3}, Landroid/graphics/Path;->rewind()V

    if-ne v2, v5, :cond_1

    goto :goto_1

    :cond_1
    sget-object v4, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    :goto_1
    invoke-virtual {v3, v4}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v2, Lsm1;->c:Lsm1;

    goto :goto_2

    :cond_2
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKm1;

    :goto_2
    move-object v4, v0

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v10

    const/4 v11, 0x0

    move v12, v6

    move v4, v11

    move v5, v4

    move v13, v5

    move v14, v13

    move/from16 v18, v14

    move/from16 v19, v18

    :goto_3
    if-ge v12, v10, :cond_1a

    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v15, v6

    check-cast v15, LKm1;

    instance-of v6, v15, Lsm1;

    if-eqz v6, :cond_3

    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    move-object/from16 p1, v3

    move/from16 v20, v10

    move/from16 v24, v11

    move/from16 v21, v12

    move-object/from16 v22, v15

    move/from16 v4, v18

    move v13, v4

    move/from16 v5, v19

    :goto_4
    move v14, v5

    goto/16 :goto_d

    :cond_3
    instance-of v6, v15, LEm1;

    if-eqz v6, :cond_4

    move-object v2, v15

    check-cast v2, LEm1;

    iget v6, v2, LEm1;->c:F

    add-float/2addr v13, v6

    iget v2, v2, LEm1;->d:F

    add-float/2addr v14, v2

    invoke-virtual {v3, v6, v2}, Landroid/graphics/Path;->rMoveTo(FF)V

    move-object/from16 p1, v3

    move/from16 v20, v10

    move/from16 v24, v11

    move/from16 v21, v12

    move/from16 v18, v13

    move/from16 v19, v14

    :goto_5
    move-object/from16 v22, v15

    goto/16 :goto_d

    :cond_4
    instance-of v6, v15, Lwm1;

    if-eqz v6, :cond_5

    move-object v2, v15

    check-cast v2, Lwm1;

    iget v6, v2, Lwm1;->c:F

    iget v2, v2, Lwm1;->d:F

    invoke-virtual {v3, v6, v2}, Landroid/graphics/Path;->moveTo(FF)V

    move v14, v2

    move/from16 v19, v14

    move-object/from16 p1, v3

    move v13, v6

    move/from16 v18, v13

    :goto_6
    move/from16 v20, v10

    move/from16 v24, v11

    move/from16 v21, v12

    goto :goto_5

    :cond_5
    instance-of v6, v15, LDm1;

    if-eqz v6, :cond_6

    move-object v2, v15

    check-cast v2, LDm1;

    iget v6, v2, LDm1;->c:F

    iget v7, v2, LDm1;->d:F

    invoke-virtual {v3, v6, v7}, Landroid/graphics/Path;->rLineTo(FF)V

    iget v2, v2, LDm1;->c:F

    add-float/2addr v13, v2

    add-float/2addr v14, v7

    :goto_7
    move-object/from16 p1, v3

    goto :goto_6

    :cond_6
    instance-of v6, v15, Lvm1;

    if-eqz v6, :cond_7

    move-object v2, v15

    check-cast v2, Lvm1;

    iget v6, v2, Lvm1;->c:F

    iget v7, v2, Lvm1;->d:F

    invoke-virtual {v1, v6, v7}, Lia;->e(FF)V

    iget v2, v2, Lvm1;->c:F

    move v13, v2

    move-object/from16 p1, v3

    move v14, v7

    goto :goto_6

    :cond_7
    instance-of v6, v15, LCm1;

    if-eqz v6, :cond_8

    move-object v2, v15

    check-cast v2, LCm1;

    iget v6, v2, LCm1;->c:F

    invoke-virtual {v3, v6, v11}, Landroid/graphics/Path;->rLineTo(FF)V

    iget v2, v2, LCm1;->c:F

    add-float/2addr v13, v2

    goto :goto_7

    :cond_8
    instance-of v6, v15, Lum1;

    if-eqz v6, :cond_9

    move-object v2, v15

    check-cast v2, Lum1;

    iget v6, v2, Lum1;->c:F

    invoke-virtual {v1, v6, v14}, Lia;->e(FF)V

    iget v2, v2, Lum1;->c:F

    move v13, v2

    goto :goto_7

    :cond_9
    instance-of v6, v15, LIm1;

    if-eqz v6, :cond_a

    move-object v2, v15

    check-cast v2, LIm1;

    iget v6, v2, LIm1;->c:F

    invoke-virtual {v3, v11, v6}, Landroid/graphics/Path;->rLineTo(FF)V

    iget v2, v2, LIm1;->c:F

    :goto_8
    add-float/2addr v14, v2

    goto :goto_7

    :cond_a
    instance-of v6, v15, LJm1;

    if-eqz v6, :cond_b

    move-object v2, v15

    check-cast v2, LJm1;

    iget v6, v2, LJm1;->c:F

    invoke-virtual {v1, v13, v6}, Lia;->e(FF)V

    iget v2, v2, LJm1;->c:F

    move v14, v2

    goto :goto_7

    :cond_b
    instance-of v6, v15, LBm1;

    if-eqz v6, :cond_c

    move-object v2, v15

    check-cast v2, LBm1;

    iget v4, v2, LBm1;->c:F

    iget v5, v2, LBm1;->d:F

    iget v6, v2, LBm1;->e:F

    iget v7, v2, LBm1;->f:F

    iget v8, v2, LBm1;->g:F

    iget v9, v2, LBm1;->h:F

    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Path;->rCubicTo(FFFFFF)V

    iget v4, v2, LBm1;->e:F

    add-float/2addr v4, v13

    iget v5, v2, LBm1;->f:F

    add-float/2addr v5, v14

    iget v6, v2, LBm1;->g:F

    add-float/2addr v13, v6

    iget v2, v2, LBm1;->h:F

    goto :goto_8

    :cond_c
    instance-of v6, v15, Ltm1;

    if-eqz v6, :cond_d

    move-object v2, v15

    check-cast v2, Ltm1;

    iget v4, v2, Ltm1;->c:F

    iget v5, v2, Ltm1;->d:F

    iget v6, v2, Ltm1;->e:F

    iget v7, v2, Ltm1;->f:F

    iget v8, v2, Ltm1;->g:F

    iget v9, v2, Ltm1;->h:F

    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    iget v4, v2, Ltm1;->e:F

    iget v5, v2, Ltm1;->f:F

    iget v6, v2, Ltm1;->g:F

    iget v2, v2, Ltm1;->h:F

    :goto_9
    move v14, v2

    move-object/from16 p1, v3

    move v13, v6

    goto/16 :goto_6

    :cond_d
    instance-of v6, v15, LGm1;

    if-eqz v6, :cond_f

    iget-boolean v2, v2, LKm1;->a:Z

    if-eqz v2, :cond_e

    sub-float v2, v13, v4

    sub-float v4, v14, v5

    move v5, v4

    move v4, v2

    goto :goto_a

    :cond_e
    move v4, v11

    move v5, v4

    :goto_a
    move-object v2, v15

    check-cast v2, LGm1;

    iget v6, v2, LGm1;->c:F

    iget v7, v2, LGm1;->d:F

    iget v8, v2, LGm1;->e:F

    iget v9, v2, LGm1;->f:F

    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Path;->rCubicTo(FFFFFF)V

    iget v4, v2, LGm1;->c:F

    add-float/2addr v4, v13

    iget v5, v2, LGm1;->d:F

    add-float/2addr v5, v14

    iget v6, v2, LGm1;->e:F

    add-float/2addr v13, v6

    iget v2, v2, LGm1;->f:F

    goto/16 :goto_8

    :cond_f
    instance-of v6, v15, Lym1;

    const/4 v7, 0x2

    if-eqz v6, :cond_11

    iget-boolean v2, v2, LKm1;->a:Z

    if-eqz v2, :cond_10

    int-to-float v2, v7

    mul-float/2addr v13, v2

    sub-float/2addr v13, v4

    mul-float/2addr v2, v14

    sub-float v14, v2, v5

    :cond_10
    move v4, v13

    move v5, v14

    move-object v2, v15

    check-cast v2, Lym1;

    iget v6, v2, Lym1;->c:F

    iget v7, v2, Lym1;->d:F

    iget v8, v2, Lym1;->e:F

    iget v9, v2, Lym1;->f:F

    invoke-virtual/range {v3 .. v9}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    iget v4, v2, Lym1;->c:F

    iget v5, v2, Lym1;->d:F

    iget v6, v2, Lym1;->e:F

    iget v2, v2, Lym1;->f:F

    goto :goto_9

    :cond_11
    instance-of v6, v15, LFm1;

    if-eqz v6, :cond_12

    move-object v2, v15

    check-cast v2, LFm1;

    iget v4, v2, LFm1;->c:F

    iget v5, v2, LFm1;->f:F

    iget v6, v2, LFm1;->e:F

    iget v7, v2, LFm1;->d:F

    invoke-virtual {v3, v4, v7, v6, v5}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    iget v2, v2, LFm1;->c:F

    add-float/2addr v2, v13

    add-float/2addr v7, v14

    add-float/2addr v13, v6

    add-float/2addr v14, v5

    move v4, v2

    move-object/from16 p1, v3

    :goto_b
    move v5, v7

    goto/16 :goto_6

    :cond_12
    instance-of v6, v15, Lxm1;

    if-eqz v6, :cond_13

    move-object v2, v15

    check-cast v2, Lxm1;

    iget v4, v2, Lxm1;->c:F

    iget v5, v2, Lxm1;->f:F

    iget v6, v2, Lxm1;->e:F

    iget v7, v2, Lxm1;->d:F

    invoke-virtual {v3, v4, v7, v6, v5}, Landroid/graphics/Path;->quadTo(FFFF)V

    iget v2, v2, Lxm1;->c:F

    move v4, v2

    move-object/from16 p1, v3

    move v14, v5

    move v13, v6

    goto :goto_b

    :cond_13
    instance-of v6, v15, LHm1;

    if-eqz v6, :cond_15

    iget-boolean v2, v2, LKm1;->b:Z

    if-eqz v2, :cond_14

    sub-float v2, v13, v4

    sub-float v4, v14, v5

    goto :goto_c

    :cond_14
    move v2, v11

    move v4, v2

    :goto_c
    move-object v5, v15

    check-cast v5, LHm1;

    iget v6, v5, LHm1;->c:F

    iget v7, v5, LHm1;->d:F

    invoke-virtual {v3, v2, v4, v6, v7}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    add-float/2addr v2, v13

    add-float/2addr v4, v14

    iget v5, v5, LHm1;->c:F

    add-float/2addr v13, v5

    add-float/2addr v14, v7

    move-object/from16 p1, v3

    move v5, v4

    move/from16 v20, v10

    move/from16 v24, v11

    move/from16 v21, v12

    move-object/from16 v22, v15

    move v4, v2

    goto/16 :goto_d

    :cond_15
    instance-of v6, v15, Lzm1;

    if-eqz v6, :cond_17

    iget-boolean v2, v2, LKm1;->b:Z

    if-eqz v2, :cond_16

    int-to-float v2, v7

    mul-float/2addr v13, v2

    sub-float/2addr v13, v4

    mul-float/2addr v2, v14

    sub-float v14, v2, v5

    :cond_16
    move-object v2, v15

    check-cast v2, Lzm1;

    iget v4, v2, Lzm1;->c:F

    iget v5, v2, Lzm1;->d:F

    invoke-virtual {v3, v13, v14, v4, v5}, Landroid/graphics/Path;->quadTo(FFFF)V

    iget v2, v2, Lzm1;->c:F

    move/from16 p1, v14

    move v14, v5

    move/from16 v5, p1

    move-object/from16 p1, v3

    move/from16 v20, v10

    move/from16 v24, v11

    move/from16 v21, v12

    move v4, v13

    move-object/from16 v22, v15

    move v13, v2

    goto/16 :goto_d

    :cond_17
    instance-of v2, v15, LAm1;

    if-eqz v2, :cond_18

    move-object v2, v15

    check-cast v2, LAm1;

    iget v4, v2, LAm1;->h:F

    add-float/2addr v4, v13

    iget v5, v2, LAm1;->i:F

    add-float/2addr v5, v14

    float-to-double v6, v13

    float-to-double v8, v14

    move-wide v13, v6

    float-to-double v6, v4

    move-wide/from16 v16, v8

    float-to-double v8, v5

    iget v11, v2, LAm1;->c:F

    move-object/from16 v20, v1

    float-to-double v0, v11

    iget v11, v2, LAm1;->d:F

    move-wide/from16 v21, v0

    float-to-double v0, v11

    iget v11, v2, LAm1;->e:F

    move-wide/from16 v23, v0

    float-to-double v0, v11

    iget-boolean v11, v2, LAm1;->f:Z

    iget-boolean v2, v2, LAm1;->g:Z

    move-object/from16 p1, v3

    move-wide/from16 v27, v16

    move/from16 v17, v2

    move/from16 v16, v11

    move-wide v2, v13

    move-wide/from16 v29, v21

    move/from16 v22, v4

    move/from16 v21, v12

    move-wide/from16 v12, v23

    const/16 v24, 0x0

    move/from16 v23, v5

    move-wide/from16 v4, v27

    move-object/from16 v27, v20

    move/from16 v20, v10

    move-wide/from16 v10, v29

    move-wide/from16 v28, v0

    move-object v0, v15

    move-wide/from16 v14, v28

    move-object/from16 v1, v27

    invoke-static/range {v1 .. v17}, LC90;->v(Lkm1;DDDDDDDZZ)V

    move/from16 v4, v22

    move v13, v4

    move/from16 v5, v23

    move v14, v5

    move-object/from16 v22, v0

    goto :goto_d

    :cond_18
    move-object/from16 p1, v3

    move/from16 v20, v10

    move/from16 v24, v11

    move/from16 v21, v12

    move-object v0, v15

    instance-of v2, v0, Lrm1;

    if-eqz v2, :cond_19

    float-to-double v2, v13

    float-to-double v4, v14

    move-object v6, v0

    check-cast v6, Lrm1;

    iget v7, v6, Lrm1;->h:F

    iget v8, v6, Lrm1;->i:F

    float-to-double v9, v7

    move v7, v8

    move-wide v10, v9

    float-to-double v8, v7

    iget v12, v6, Lrm1;->c:F

    float-to-double v12, v12

    iget v14, v6, Lrm1;->d:F

    float-to-double v14, v14

    move-object/from16 v22, v0

    iget v0, v6, Lrm1;->e:F

    move-object/from16 v16, v1

    float-to-double v0, v0

    move-wide/from16 v25, v0

    iget-boolean v0, v6, Lrm1;->f:Z

    iget-boolean v1, v6, Lrm1;->g:Z

    move/from16 v17, v1

    move/from16 v23, v7

    move-object/from16 v1, v16

    move/from16 v16, v0

    move-object v0, v6

    move-wide v6, v10

    move-wide v10, v12

    move-wide v12, v14

    move-wide/from16 v14, v25

    invoke-static/range {v1 .. v17}, LC90;->v(Lkm1;DDDDDDDZZ)V

    iget v0, v0, Lrm1;->h:F

    move v4, v0

    move v13, v4

    move/from16 v5, v23

    goto/16 :goto_4

    :goto_d
    add-int/lit8 v12, v21, 0x1

    move-object/from16 v0, p0

    move-object/from16 v3, p1

    move/from16 v10, v20

    move-object/from16 v2, v22

    move/from16 v11, v24

    goto/16 :goto_3

    :cond_19
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1a
    return-void
.end method

.method public static final j(LtI0;)LCh;
    .locals 12

    const-string v0, "type"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LyB2;->J(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LyB2;->N(LtI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, LC90;->j(LtI0;)LCh;

    move-result-object v0

    invoke-static {p0}, LyB2;->c0(LtI0;)LKU1;

    move-result-object v1

    invoke-static {v1}, LC90;->j(LtI0;)LCh;

    move-result-object v1

    new-instance v2, LCh;

    iget-object v3, v0, LCh;->a:Ljava/lang/Object;

    check-cast v3, LtI0;

    invoke-static {v3}, LyB2;->N(LtI0;)LKU1;

    move-result-object v3

    iget-object v4, v1, LCh;->a:Ljava/lang/Object;

    check-cast v4, LtI0;

    invoke-static {v4}, LyB2;->c0(LtI0;)LKU1;

    move-result-object v4

    invoke-static {v3, v4}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v3

    invoke-static {v3, p0}, Lgw2;->H(Llk2;LtI0;)Llk2;

    move-result-object v3

    iget-object v0, v0, LCh;->b:Ljava/lang/Object;

    check-cast v0, LtI0;

    invoke-static {v0}, LyB2;->N(LtI0;)LKU1;

    move-result-object v0

    iget-object v1, v1, LCh;->b:Ljava/lang/Object;

    check-cast v1, LtI0;

    invoke-static {v1}, LyB2;->c0(LtI0;)LKU1;

    move-result-object v1

    invoke-static {v0, v1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v0

    invoke-static {v0, p0}, Lgw2;->H(Llk2;LtI0;)Llk2;

    move-result-object p0

    invoke-direct {v2, v3, p0}, LCh;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    :cond_0
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v1

    instance-of v1, v1, LCu;

    const/4 v2, 0x2

    const-string v3, "getType(...)"

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LCu;

    invoke-interface {v0}, LCu;->a()LIg2;

    move-result-object v0

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result v3

    invoke-static {v1, v3}, LUg2;->h(LtI0;Z)LtI0;

    move-result-object v1

    invoke-virtual {v0}, LIg2;->a()LRl2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eq v3, v4, :cond_2

    if-ne v3, v2, :cond_1

    new-instance v0, LCh;

    invoke-static {p0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v2

    invoke-virtual {v2}, LhI0;->o()LKU1;

    move-result-object v2

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result p0

    invoke-static {v2, p0}, LUg2;->h(LtI0;Z)LtI0;

    move-result-object p0

    invoke-direct {v0, p0, v1}, LCh;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Only nontrivial projections should have been captured, not: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p0

    :cond_2
    new-instance v0, LCh;

    invoke-static {p0}, LUv2;->E(LtI0;)LhI0;

    move-result-object p0

    invoke-virtual {p0}, LhI0;->p()LKU1;

    move-result-object p0

    invoke-direct {v0, v1, p0}, LCh;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_3
    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_11

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {v0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-eq v1, v5, :cond_4

    goto/16 :goto_5

    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    const-string v7, "getParameters(...)"

    invoke-static {v0, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v6, v0}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Pair;

    iget-object v7, v6, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v7, LIg2;

    iget-object v6, v6, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v6, LEg2;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v6}, LEg2;->s()LRl2;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v8, :cond_b

    if-eqz v7, :cond_a

    sget-object v9, LQg2;->b:LQg2;

    invoke-virtual {v7}, LIg2;->c()Z

    move-result v9

    if-eqz v9, :cond_5

    sget-object v8, LRl2;->e:LRl2;

    goto :goto_1

    :cond_5
    invoke-virtual {v7}, LIg2;->a()LRl2;

    move-result-object v9

    invoke-static {v8, v9}, LQg2;->b(LRl2;LRl2;)LRl2;

    move-result-object v8

    :goto_1
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    if-eqz v8, :cond_8

    if-eq v8, v4, :cond_7

    if-ne v8, v2, :cond_6

    new-instance v8, Lbg2;

    invoke-static {v6}, LIR;->e(LlM;)LhI0;

    move-result-object v9

    invoke-virtual {v9}, LhI0;->o()LKU1;

    move-result-object v9

    invoke-virtual {v7}, LIg2;->b()LtI0;

    move-result-object v10

    invoke-static {v10, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v8, v6, v9, v10}, Lbg2;-><init>(LEg2;LtI0;LtI0;)V

    goto :goto_2

    :cond_6
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_7
    new-instance v8, Lbg2;

    invoke-virtual {v7}, LIg2;->b()LtI0;

    move-result-object v9

    invoke-static {v9, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, LIR;->e(LlM;)LhI0;

    move-result-object v10

    invoke-virtual {v10}, LhI0;->p()LKU1;

    move-result-object v10

    const-string v11, "getNullableAnyType(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v8, v6, v9, v10}, Lbg2;-><init>(LEg2;LtI0;LtI0;)V

    goto :goto_2

    :cond_8
    new-instance v8, Lbg2;

    invoke-virtual {v7}, LIg2;->b()LtI0;

    move-result-object v9

    invoke-static {v9, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, LIg2;->b()LtI0;

    move-result-object v10

    invoke-static {v10, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v8, v6, v9, v10}, Lbg2;-><init>(LEg2;LtI0;LtI0;)V

    :goto_2
    invoke-virtual {v7}, LIg2;->c()Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_9
    iget-object v6, v8, Lbg2;->b:LtI0;

    invoke-static {v6}, LC90;->j(LtI0;)LCh;

    move-result-object v6

    iget-object v7, v6, LCh;->a:Ljava/lang/Object;

    check-cast v7, LtI0;

    iget-object v6, v6, LCh;->b:Ljava/lang/Object;

    check-cast v6, LtI0;

    iget-object v9, v8, Lbg2;->c:LtI0;

    invoke-static {v9}, LC90;->j(LtI0;)LCh;

    move-result-object v9

    iget-object v10, v9, LCh;->a:Ljava/lang/Object;

    check-cast v10, LtI0;

    iget-object v9, v9, LCh;->b:Ljava/lang/Object;

    check-cast v9, LtI0;

    new-instance v11, Lbg2;

    iget-object v8, v8, Lbg2;->a:LEg2;

    invoke-direct {v11, v8, v6, v10}, Lbg2;-><init>(LEg2;LtI0;LtI0;)V

    new-instance v6, Lbg2;

    invoke-direct {v6, v8, v7, v9}, Lbg2;-><init>(LEg2;LtI0;LtI0;)V

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_a
    const/16 p0, 0x24

    invoke-static {p0}, LQg2;->a(I)V

    throw v9

    :cond_b
    const/16 p0, 0x23

    invoke-static {p0}, LQg2;->a(I)V

    throw v9

    :cond_c
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_e

    :cond_d
    move v4, v2

    goto :goto_3

    :cond_e
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lbg2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LvI0;->a:LL81;

    iget-object v7, v3, Lbg2;->b:LtI0;

    iget-object v3, v3, Lbg2;->c:LtI0;

    invoke-virtual {v6, v7, v3}, LL81;->b(LtI0;LtI0;)Z

    move-result v3

    if-nez v3, :cond_f

    :goto_3
    new-instance v0, LCh;

    if-eqz v4, :cond_10

    invoke-static {p0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v1

    invoke-virtual {v1}, LhI0;->o()LKU1;

    move-result-object v1

    goto :goto_4

    :cond_10
    invoke-static {p0, v1}, LC90;->Y(LtI0;Ljava/util/ArrayList;)LtI0;

    move-result-object v1

    :goto_4
    invoke-static {p0, v5}, LC90;->Y(LtI0;Ljava/util/ArrayList;)LtI0;

    move-result-object p0

    invoke-direct {v0, v1, p0}, LCh;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_11
    :goto_5
    new-instance v0, LCh;

    invoke-direct {v0, p0, p0}, LCh;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public static j0(Ljava/lang/Object;)LjU;
    .locals 2

    new-instance v0, LjU;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    const/16 v1, 0x18

    invoke-direct {v0, p0, v1}, LjU;-><init>(Ljava/lang/String;I)V

    return-object v0
.end method

.method public static k(Lcom/adjust/sdk/AdjustAttribution;)Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->trackerToken:Ljava/lang/String;

    const-string v2, ""

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    const-string v3, "trackerToken"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->trackerName:Ljava/lang/String;

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    move-object v1, v2

    :goto_1
    const-string v3, "trackerName"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->network:Ljava/lang/String;

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    move-object v1, v2

    :goto_2
    const-string v3, "network"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->campaign:Ljava/lang/String;

    if-eqz v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v1, v2

    :goto_3
    const-string v3, "campaign"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->adgroup:Ljava/lang/String;

    if-eqz v1, :cond_5

    goto :goto_4

    :cond_5
    move-object v1, v2

    :goto_4
    const-string v3, "adgroup"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->creative:Ljava/lang/String;

    if-eqz v1, :cond_6

    goto :goto_5

    :cond_6
    move-object v1, v2

    :goto_5
    const-string v3, "creative"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->clickLabel:Ljava/lang/String;

    if-eqz v1, :cond_7

    goto :goto_6

    :cond_7
    move-object v1, v2

    :goto_6
    const-string v3, "clickLabel"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->costType:Ljava/lang/String;

    if-eqz v1, :cond_8

    goto :goto_7

    :cond_8
    move-object v1, v2

    :goto_7
    const-string v3, "costType"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->costAmount:Ljava/lang/Double;

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Ljava/lang/Double;->isNaN()Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->costAmount:Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_8

    :cond_9
    const-wide/16 v3, 0x0

    :goto_8
    const-string v1, "costAmount"

    invoke-interface {v0, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->costCurrency:Ljava/lang/String;

    if-eqz v1, :cond_a

    goto :goto_9

    :cond_a
    move-object v1, v2

    :goto_9
    const-string v3, "costCurrency"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adjust/sdk/AdjustAttribution;->jsonResponse:Ljava/lang/String;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_a

    :cond_b
    move-object v1, v2

    :goto_a
    const-string v3, "jsonResponse"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/adjust/sdk/AdjustAttribution;->fbInstallReferrer:Ljava/lang/String;

    if-eqz p0, :cond_c

    move-object v2, p0

    :cond_c
    const-string p0, "fbInstallReferrer"

    invoke-interface {v0, p0, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public static k0(IIII)Z
    .locals 4

    const/4 v0, 0x4

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq p2, v2, :cond_1

    if-eq p2, v1, :cond_1

    if-ne p2, v0, :cond_0

    if-eq p0, v1, :cond_0

    goto :goto_0

    :cond_0
    move p0, v3

    goto :goto_1

    :cond_1
    :goto_0
    move p0, v2

    :goto_1
    if-eq p3, v2, :cond_3

    if-eq p3, v1, :cond_3

    if-ne p3, v0, :cond_2

    if-eq p1, v1, :cond_2

    goto :goto_2

    :cond_2
    move p1, v3

    goto :goto_3

    :cond_3
    :goto_2
    move p1, v2

    :goto_3
    if-nez p0, :cond_5

    if-eqz p1, :cond_4

    goto :goto_4

    :cond_4
    return v3

    :cond_5
    :goto_4
    return v2
.end method

.method public static final l([JJ)I
    .locals 5

    array-length v0, p0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :goto_0
    if-gt v1, v0, :cond_2

    add-int v2, v1, v0

    ushr-int/lit8 v2, v2, 0x1

    aget-wide v3, p0, v2

    cmp-long v3, p1, v3

    if-lez v3, :cond_0

    add-int/lit8 v1, v2, 0x1

    goto :goto_0

    :cond_0
    if-gez v3, :cond_1

    add-int/lit8 v0, v2, -0x1

    goto :goto_0

    :cond_1
    return v2

    :cond_2
    add-int/lit8 v1, v1, 0x1

    neg-int p0, v1

    return p0
.end method

.method public static final l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-lez v0, :cond_0

    new-instance v0, LJb2;

    invoke-direct {v0, p0, p1, p3}, LJb2;-><init>(JLAF;)V

    invoke-static {v0, p2}, LC90;->a0(LJb2;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0

    :cond_0
    new-instance p0, Lkotlinx/coroutines/TimeoutCancellationException;

    const-string p1, "Timed out immediately"

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/TimeoutCancellationException;-><init>(Ljava/lang/String;LZA0;)V

    throw p0
.end method

.method public static m(Ly90;I)Ly90;
    .locals 7

    sget-object v0, Lcr;->a:Lcr;

    const/4 v1, -0x1

    if-gez p1, :cond_1

    const/4 v2, -0x2

    if-eq p1, v2, :cond_1

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string p0, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "

    invoke-static {p1, p0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-ne p1, v1, :cond_2

    sget-object v0, Lcr;->b:Lcr;

    const/4 p1, 0x0

    :cond_2
    move v4, p1

    move-object v5, v0

    instance-of p1, p0, Lnf0;

    if-eqz p1, :cond_3

    check-cast p0, Lnf0;

    const/4 p1, 0x0

    const/4 v0, 0x1

    invoke-static {p0, p1, v4, v5, v0}, LCg2;->N(Lnf0;LHG;ILcr;I)Ly90;

    move-result-object p0

    return-object p0

    :cond_3
    new-instance v1, LEv;

    const/4 v3, 0x0

    const/4 v6, 0x2

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LEv;-><init>(Ly90;LHG;ILcr;I)V

    return-object v1
.end method

.method public static final m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p3, LKb2;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LKb2;

    iget v1, v0, LKb2;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LKb2;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LKb2;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, LKb2;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LKb2;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LKb2;->f:LYE1;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p3

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    const-wide/16 v4, 0x0

    cmp-long p3, p0, v4

    if-gtz p3, :cond_3

    goto :goto_2

    :cond_3
    new-instance p3, LYE1;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iput-object p3, v0, LKb2;->f:LYE1;

    iput v3, v0, LKb2;->h:I

    new-instance v2, LJb2;

    invoke-direct {v2, p0, p1, v0}, LJb2;-><init>(JLAF;)V

    iput-object v2, p3, LYE1;->a:Ljava/lang/Object;

    invoke-static {v2, p2}, LC90;->a0(LJb2;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v1, :cond_4

    return-object v1

    :cond_4
    return-object p0

    :catch_1
    move-exception p1

    move-object p0, p3

    :goto_1
    iget-object p2, p1, Lkotlinx/coroutines/TimeoutCancellationException;->a:LZA0;

    iget-object p0, p0, LYE1;->a:Ljava/lang/Object;

    if-ne p2, p0, :cond_5

    :goto_2
    const/4 p0, 0x0

    return-object p0

    :cond_5
    throw p1
.end method

.method public static final n(Ljava/lang/String;[Ljava/lang/StackTraceElement;J)LfH;
    .locals 6

    const-string v0, "Background main-thread block for "

    const-string v1, "ms | "

    invoke-static {p2, p3, v0, v1}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-static {p1}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/StackTraceElement;

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_1

    :cond_0
    const-string p3, "unknown"

    :cond_1
    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_3

    aget-object v3, p1, v2

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v4

    const-string v5, "getClassName(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "com.onesignal"

    invoke-static {v4, v5, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    :cond_4
    const-string v0, "none"

    :cond_5
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "top="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "|onesignal="

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-instance p3, LfH;

    const-string v0, "BackgroundMainThreadBlockException"

    invoke-static {v0, p2, p1}, LC90;->H(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/StackTraceElement;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p0, v0, p2, p1}, LfH;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p3
.end method

.method public static final o(LAF;Ly90;LA90;)Ljava/io/Serializable;
    .locals 5

    instance-of v0, p0, LL90;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LL90;

    iget v1, v0, LL90;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LL90;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LL90;

    invoke-direct {v0, p0}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p0, v0, LL90;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LL90;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LL90;->f:LYE1;

    :try_start_0
    invoke-static {p0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p0, LYE1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    :try_start_1
    new-instance v2, LWU;

    invoke-direct {v2, p2, p0}, LWU;-><init>(LA90;LYE1;)V

    iput-object p0, v0, LL90;->f:LYE1;

    iput v3, v0, LL90;->h:I

    invoke-interface {p1, v2, v0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p0, 0x0

    return-object p0

    :catchall_1
    move-exception p1

    move-object v4, p1

    move-object p1, p0

    move-object p0, v4

    :goto_2
    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Throwable;

    if-eqz p1, :cond_4

    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    :cond_4
    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p2

    sget-object v0, LV81;->h:LV81;

    invoke-interface {p2, v0}, LHG;->get(LGG;)LFG;

    move-result-object p2

    check-cast p2, LZA0;

    if-eqz p2, :cond_7

    invoke-interface {p2}, LZA0;->Q()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {p2}, LZA0;->g()Ljava/util/concurrent/CancellationException;

    move-result-object p2

    if-eqz p2, :cond_7

    invoke-virtual {p2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    goto :goto_3

    :cond_6
    throw p0

    :cond_7
    :goto_3
    if-nez p1, :cond_8

    return-object p0

    :cond_8
    instance-of p2, p0, Ljava/util/concurrent/CancellationException;

    if-eqz p2, :cond_9

    invoke-static {p1, p0}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    throw p1

    :cond_9
    invoke-static {p0, p1}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    throw p0
.end method

.method public static final p(LoP1;LOw;I)LoP1;
    .locals 2

    iget-object p1, p1, LOw;->e:Ljava/lang/Object;

    check-cast p1, Le92;

    invoke-virtual {p1, p2}, Le92;->a(I)LIH1;

    move-result-object p1

    iget-wide v0, p0, LoP1;->c:J

    new-instance p0, LoP1;

    invoke-direct {p0, p1, p2, v0, v1}, LoP1;-><init>(LIH1;IJ)V

    return-object p0
.end method

.method public static q(III)I
    .locals 0

    if-ge p0, p1, :cond_0

    return p1

    :cond_0
    if-le p0, p2, :cond_1

    return p2

    :cond_1
    return p0
.end method

.method public static final r(Ly90;LyF;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lv91;->a:Lv91;

    invoke-interface {p0, v0, p1}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final s(Ly90;Lkotlin/jvm/functions/Function2;LP32;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1}, LC90;->T(Ly90;Lkotlin/jvm/functions/Function2;)LIv;

    move-result-object p0

    const/4 p1, 0x0

    invoke-static {p0, p1}, LC90;->m(Ly90;I)Ly90;

    move-result-object p0

    invoke-static {p0, p2}, LC90;->r(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static t(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 3

    const-string v0, "connectivity"

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    if-eqz p0, :cond_7

    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    move-result-object p0

    if-nez p0, :cond_1

    :goto_0
    sget-object p0, Ls00;->a:Ls00;

    return-object p0

    :cond_1
    invoke-virtual {p0}, Landroid/net/LinkProperties;->getDnsServers()Ljava/util/List;

    move-result-object p0

    const-string v0, "getDnsServers(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/net/InetAddress;

    invoke-virtual {v1}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_4

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const/16 v2, 0x25

    invoke-static {v1, v2}, Lx12;->f1(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    invoke-static {v0}, Ltz;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "ConnectivityManager is unavailable"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final u(Ly90;)Ly90;
    .locals 1

    instance-of v0, p0, Le02;

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    instance-of v0, p0, LXU;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, LXU;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0

    :cond_1
    new-instance v0, LXU;

    invoke-direct {v0, p0}, LXU;-><init>(Ly90;)V

    return-object v0
.end method

.method public static final v(Lkm1;DDDDDDDZZ)V
    .locals 54

    move-wide/from16 v1, p1

    move-wide/from16 v5, p5

    move-wide/from16 v3, p9

    const/16 v0, 0xb4

    int-to-double v7, v0

    div-double v7, p13, v7

    const-wide v9, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v7, v9

    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    move-result-wide v11

    invoke-static {v7, v8}, Ljava/lang/Math;->sin(D)D

    move-result-wide v13

    mul-double v15, v1, v11

    mul-double v17, p3, v13

    add-double v17, v17, v15

    div-double v17, v17, v3

    move-wide v15, v9

    neg-double v9, v1

    mul-double/2addr v9, v13

    mul-double v19, p3, v11

    add-double v19, v19, v9

    div-double v19, v19, p11

    mul-double v9, v5, v11

    mul-double v21, p7, v13

    add-double v21, v21, v9

    div-double v21, v21, v3

    neg-double v9, v5

    mul-double/2addr v9, v13

    mul-double v23, p7, v11

    add-double v23, v23, v9

    div-double v23, v23, p11

    sub-double v9, v17, v21

    sub-double v25, v19, v23

    add-double v27, v17, v21

    const/4 v0, 0x2

    int-to-double v0, v0

    div-double v27, v27, v0

    add-double v29, v19, v23

    div-double v29, v29, v0

    mul-double v31, v9, v9

    mul-double v33, v25, v25

    add-double v33, v33, v31

    const-wide/16 v31, 0x0

    cmpg-double v2, v33, v31

    if-nez v2, :cond_0

    goto/16 :goto_4

    :cond_0
    const-wide/high16 v35, 0x3ff0000000000000L    # 1.0

    div-double v35, v35, v33

    const-wide/high16 v37, 0x3fd0000000000000L    # 0.25

    sub-double v35, v35, v37

    cmpg-double v2, v35, v31

    if-gez v2, :cond_1

    invoke-static/range {v33 .. v34}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    const-wide v7, 0x3ffffff583a53b8eL    # 1.99999

    div-double/2addr v0, v7

    double-to-float v0, v0

    float-to-double v0, v0

    mul-double v9, v3, v0

    mul-double v11, p11, v0

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-wide/from16 v7, p7

    move-wide/from16 v13, p13

    move/from16 v15, p15

    move/from16 v16, p16

    invoke-static/range {v0 .. v16}, LC90;->v(Lkm1;DDDDDDDZZ)V

    return-void

    :cond_1
    move/from16 v2, p16

    invoke-static/range {v35 .. v36}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v5

    mul-double/2addr v9, v5

    mul-double v5, v5, v25

    move-wide/from16 v25, v15

    move/from16 v15, p15

    if-ne v15, v2, :cond_2

    sub-double v27, v27, v5

    add-double v29, v29, v9

    goto :goto_0

    :cond_2
    add-double v27, v27, v5

    sub-double v29, v29, v9

    :goto_0
    sub-double v5, v19, v29

    sub-double v9, v17, v27

    invoke-static {v5, v6, v9, v10}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v5

    sub-double v9, v23, v29

    move-wide v15, v0

    sub-double v0, v21, v27

    invoke-static {v9, v10, v0, v1}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v0

    sub-double/2addr v0, v5

    cmpl-double v9, v0, v31

    if-ltz v9, :cond_3

    const/4 v10, 0x1

    goto :goto_1

    :cond_3
    const/4 v10, 0x0

    :goto_1
    if-eq v2, v10, :cond_5

    const-wide v17, 0x401921fb54442d18L    # 6.283185307179586

    if-lez v9, :cond_4

    sub-double v0, v0, v17

    goto :goto_2

    :cond_4
    add-double v0, v0, v17

    :cond_5
    :goto_2
    mul-double v27, v27, v3

    mul-double v29, v29, p11

    mul-double v9, v27, v11

    mul-double v17, v29, v13

    sub-double v9, v9, v17

    mul-double v27, v27, v13

    mul-double v29, v29, v11

    add-double v29, v29, v27

    const/4 v2, 0x4

    int-to-double v11, v2

    mul-double v13, v0, v11

    div-double v13, v13, v25

    invoke-static {v13, v14}, Ljava/lang/Math;->abs(D)D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v13

    double-to-int v2, v13

    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    move-result-wide v13

    invoke-static {v7, v8}, Ljava/lang/Math;->sin(D)D

    move-result-wide v7

    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    move-result-wide v17

    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    move-result-wide v19

    move-wide/from16 p6, v0

    neg-double v0, v3

    mul-double v25, v0, v13

    mul-double v21, v25, v19

    mul-double v27, p11, v7

    mul-double v23, v27, v17

    sub-double v21, v21, v23

    mul-double/2addr v0, v7

    mul-double v19, v19, v0

    mul-double v31, p11, v13

    mul-double v17, v17, v31

    add-double v17, v17, v19

    move-wide/from16 p14, v0

    int-to-double v0, v2

    div-double v0, p6, v0

    move-wide/from16 v33, p3

    move-wide/from16 p11, v0

    move-wide/from16 v35, v17

    move-wide/from16 v37, v21

    const/4 v0, 0x0

    move-wide/from16 v17, v5

    move-wide/from16 v5, p1

    :goto_3
    if-ge v0, v2, :cond_6

    add-double v39, v17, p11

    invoke-static/range {v39 .. v40}, Ljava/lang/Math;->sin(D)D

    move-result-wide v19

    invoke-static/range {v39 .. v40}, Ljava/lang/Math;->cos(D)D

    move-result-wide v21

    move-wide/from16 p1, v3

    move-wide/from16 p7, v9

    move-wide/from16 p3, v13

    move-wide/from16 p5, v21

    invoke-static/range {p1 .. p8}, LMm1;->d(DDDD)D

    move-result-wide v3

    mul-double v23, v27, v19

    sub-double v3, v3, v23

    move-wide/from16 p1, p9

    move-wide/from16 p3, v7

    move-wide/from16 p7, v29

    invoke-static/range {p1 .. p8}, LMm1;->d(DDDD)D

    move-result-wide v7

    move-wide/from16 v41, p3

    mul-double v23, v31, v19

    add-double v7, v23, v7

    mul-double v23, v25, v19

    mul-double v43, v27, v21

    sub-double v43, v23, v43

    mul-double v19, v19, p14

    mul-double v21, v21, v31

    add-double v45, v21, v19

    sub-double v17, v39, v17

    div-double v19, v17, v15

    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->tan(D)D

    move-result-wide v19

    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->sin(D)D

    move-result-wide v47

    move-wide/from16 v17, v19

    const-wide/high16 v19, 0x4008000000000000L    # 3.0

    move-wide/from16 v21, v17

    move-wide/from16 v23, v11

    invoke-static/range {v17 .. v24}, LMm1;->d(DDDD)D

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v11

    move-wide/from16 p1, v5

    const/4 v1, 0x1

    int-to-double v5, v1

    sub-double/2addr v11, v5

    mul-double v11, v11, v47

    const/4 v5, 0x3

    int-to-double v5, v5

    div-double/2addr v11, v5

    mul-double v37, v37, v11

    add-double v5, v37, p1

    mul-double v35, v35, v11

    move/from16 v17, v2

    add-double v1, v35, v33

    mul-double v18, v11, v43

    move-wide/from16 p7, v9

    sub-double v9, v3, v18

    mul-double v11, v11, v45

    sub-double v11, v7, v11

    double-to-float v5, v5

    double-to-float v1, v1

    double-to-float v2, v9

    double-to-float v6, v11

    double-to-float v9, v3

    double-to-float v10, v7

    move-object/from16 v11, p0

    check-cast v11, Lia;

    iget-object v11, v11, Lia;->a:Landroid/graphics/Path;

    move/from16 v49, v1

    move/from16 v50, v2

    move/from16 v48, v5

    move/from16 v51, v6

    move/from16 v52, v9

    move/from16 v53, v10

    move-object/from16 v47, v11

    invoke-virtual/range {v47 .. v53}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    add-int/lit8 v0, v0, 0x1

    move-wide/from16 v9, p7

    move-wide v5, v3

    move-wide/from16 v33, v7

    move/from16 v2, v17

    move-wide/from16 v11, v23

    move-wide/from16 v17, v39

    move-wide/from16 v7, v41

    move-wide/from16 v37, v43

    move-wide/from16 v35, v45

    move-wide/from16 v3, p9

    goto/16 :goto_3

    :cond_6
    :goto_4
    return-void
.end method

.method public static final w(LAF;Ly90;LA90;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p2, Lsa2;

    if-nez v0, :cond_1

    invoke-interface {p1, p2, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :cond_1
    check-cast p2, Lsa2;

    iget-object p0, p2, Lsa2;->a:Ljava/lang/Throwable;

    throw p0
.end method

.method public static final x(LpP1;LiV1;)LpP1;
    .locals 9

    iget-object v0, p1, LiV1;->d:Ljava/lang/Object;

    check-cast v0, LOw;

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, LpP1;->a:LoP1;

    iget-wide v2, v1, LoP1;->c:J

    iget-object v4, p0, LpP1;->b:LoP1;

    iget-wide v5, v4, LoP1;->c:J

    cmp-long v2, v2, v5

    if-nez v2, :cond_1

    iget v1, v1, LoP1;->b:I

    iget v2, v4, LoP1;->b:I

    if-ne v1, v2, :cond_e

    goto :goto_1

    :cond_1
    iget-boolean v2, p0, LpP1;->c:Z

    if-eqz v2, :cond_2

    move-object v3, v1

    goto :goto_0

    :cond_2
    move-object v3, v4

    :goto_0
    iget v3, v3, LoP1;->b:I

    if-eqz v3, :cond_3

    goto/16 :goto_3

    :cond_3
    if-eqz v2, :cond_4

    move-object v1, v4

    :cond_4
    iget-object v2, v0, LOw;->e:Ljava/lang/Object;

    check-cast v2, Le92;

    iget-object v2, v2, Le92;->a:LZ82;

    iget-object v2, v2, LZ82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    iget v1, v1, LoP1;->b:I

    if-eq v2, v1, :cond_5

    goto/16 :goto_3

    :cond_5
    :goto_1
    iget-object v1, v0, LOw;->e:Ljava/lang/Object;

    check-cast v1, Le92;

    iget-object v1, v1, Le92;->a:LZ82;

    iget-object v1, v1, LZ82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iget-object v2, p1, LiV1;->c:Ljava/lang/Object;

    check-cast v2, LpP1;

    iget-boolean p1, p1, LiV1;->b:Z

    if-eqz v2, :cond_e

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_3

    :cond_6
    iget-object v1, v0, LOw;->e:Ljava/lang/Object;

    check-cast v1, Le92;

    iget-object v1, v1, Le92;->a:LZ82;

    iget-object v1, v1, LZ82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iget v3, v0, LOw;->b:I

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-nez v3, :cond_8

    invoke-static {v6, v1}, Lqh2;->J(ILjava/lang/String;)I

    move-result v1

    if-eqz p1, :cond_7

    iget-object p1, p0, LpP1;->a:LoP1;

    invoke-static {p1, v0, v1}, LC90;->p(LoP1;LOw;I)LoP1;

    move-result-object p1

    invoke-static {p0, p1, v7, v8, v5}, LpP1;->a(LpP1;LoP1;LoP1;ZI)LpP1;

    move-result-object p0

    return-object p0

    :cond_7
    iget-object p1, p0, LpP1;->b:LoP1;

    invoke-static {p1, v0, v1}, LC90;->p(LoP1;LOw;I)LoP1;

    move-result-object p1

    invoke-static {p0, v7, p1, v6, v8}, LpP1;->a(LpP1;LoP1;LoP1;ZI)LpP1;

    move-result-object p0

    return-object p0

    :cond_8
    if-ne v3, v4, :cond_a

    invoke-static {v4, v1}, Lqh2;->P(ILjava/lang/String;)I

    move-result v1

    if-eqz p1, :cond_9

    iget-object p1, p0, LpP1;->a:LoP1;

    invoke-static {p1, v0, v1}, LC90;->p(LoP1;LOw;I)LoP1;

    move-result-object p1

    invoke-static {p0, p1, v7, v6, v5}, LpP1;->a(LpP1;LoP1;LoP1;ZI)LpP1;

    move-result-object p0

    return-object p0

    :cond_9
    iget-object p1, p0, LpP1;->b:LoP1;

    invoke-static {p1, v0, v1}, LC90;->p(LoP1;LOw;I)LoP1;

    move-result-object p1

    invoke-static {p0, v7, p1, v8, v8}, LpP1;->a(LpP1;LoP1;LoP1;ZI)LpP1;

    move-result-object p0

    return-object p0

    :cond_a
    iget-boolean v2, v2, LpP1;->c:Z

    if-ne v2, v8, :cond_b

    move v6, v8

    :cond_b
    xor-int v2, p1, v6

    if-eqz v2, :cond_c

    invoke-static {v3, v1}, Lqh2;->P(ILjava/lang/String;)I

    move-result v1

    goto :goto_2

    :cond_c
    invoke-static {v3, v1}, Lqh2;->J(ILjava/lang/String;)I

    move-result v1

    :goto_2
    if-eqz p1, :cond_d

    iget-object p1, p0, LpP1;->a:LoP1;

    invoke-static {p1, v0, v1}, LC90;->p(LoP1;LOw;I)LoP1;

    move-result-object p1

    invoke-static {p0, p1, v7, v6, v5}, LpP1;->a(LpP1;LoP1;LoP1;ZI)LpP1;

    move-result-object p0

    return-object p0

    :cond_d
    iget-object p1, p0, LpP1;->b:LoP1;

    invoke-static {p1, v0, v1}, LC90;->p(LoP1;LOw;I)LoP1;

    move-result-object p1

    invoke-static {p0, v7, p1, v6, v8}, LpP1;->a(LpP1;LoP1;LoP1;ZI)LpP1;

    move-result-object p0

    :cond_e
    :goto_3
    return-object p0
.end method

.method public static y(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    if-eq p0, p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static z(I[B)I
    .locals 3

    :goto_0
    array-length v0, p1

    if-ge p0, v0, :cond_2

    aget-byte v0, p1, p0

    const/16 v1, 0xa

    if-eq v0, v1, :cond_2

    invoke-static {v0}, Ljava/lang/Character;->isDigit(I)Z

    move-result v0

    if-eqz v0, :cond_1

    add-int/lit8 v0, p0, 0x1

    :goto_1
    array-length v1, p1

    if-ge v0, v1, :cond_0

    aget-byte v1, p1, v0

    invoke-static {v1}, Ljava/lang/Character;->isDigit(I)Z

    move-result v1

    if-eqz v1, :cond_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/lang/String;

    const/4 v2, 0x0

    sub-int/2addr v0, p0

    invoke-direct {v1, p1, v2, p0, v0}, Ljava/lang/String;-><init>([BIII)V

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p0

    return p0

    :cond_1
    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_2
    const/4 p0, -0x1

    return p0
.end method
