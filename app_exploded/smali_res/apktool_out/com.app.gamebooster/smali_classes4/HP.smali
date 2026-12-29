.class public abstract LHP;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[I

.field public static final b:[I

.field public static final c:[I

.field public static final d:[I

.field public static final e:[I

.field public static final f:[I

.field public static final g:LaS;

.field public static final h:LyE;

.field public static final i:LpV;

.field public static final j:LNQ1;

.field public static final k:LNQ1;

.field public static final l:LNQ1;

.field public static m:LTs;

.field public static n:F

.field public static o:I

.field public static p:I

.field public static q:Ljava/lang/String;

.field public static r:Landroid/graphics/Path;

.field public static s:Ljava/util/ArrayList;

.field public static t:F

.field public static u:F

.field public static v:F

.field public static w:F

.field public static x:F

.field public static y:F

.field public static z:Z


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    const/16 v0, 0x9

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LHP;->a:[I

    const/16 v0, 0x8

    new-array v0, v0, [I

    fill-array-data v0, :array_1

    sput-object v0, LHP;->b:[I

    const/16 v0, 0xe

    new-array v0, v0, [I

    fill-array-data v0, :array_2

    sput-object v0, LHP;->c:[I

    const v0, 0x1010003

    const v1, 0x1010405

    const v2, 0x101051e

    filled-new-array {v0, v1, v2}, [I

    move-result-object v1

    sput-object v1, LHP;->d:[I

    const v1, 0x1010199

    filled-new-array {v1}, [I

    move-result-object v1

    sput-object v1, LHP;->e:[I

    const v1, 0x10101cd

    filled-new-array {v0, v1}, [I

    move-result-object v0

    sput-object v0, LHP;->f:[I

    new-instance v0, LaS;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LHP;->g:LaS;

    new-instance v0, LyE;

    const-string v1, "ResolutionAnchorProvider"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LyE;-><init>(Ljava/lang/String;I)V

    sput-object v0, LHP;->h:LyE;

    new-instance v0, LpV;

    const-string v1, "NO_THREAD_ELEMENTS"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LHP;->i:LpV;

    new-instance v0, LNQ1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LNQ1;-><init>(I)V

    sput-object v0, LHP;->j:LNQ1;

    new-instance v0, LNQ1;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LNQ1;-><init>(I)V

    sput-object v0, LHP;->k:LNQ1;

    new-instance v0, LNQ1;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LNQ1;-><init>(I)V

    sput-object v0, LHP;->l:LNQ1;

    return-void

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

.method public static A()LTs;
    .locals 9

    sget-object v0, LHP;->m:LTs;

    if-nez v0, :cond_0

    const-class v0, Ljava/lang/Class;

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, LTs;

    const-string v1, "isSealed"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    const-string v1, "getPermittedSubclasses"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    const-string v1, "isRecord"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    const-string v1, "getRecordComponents"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    const/16 v8, 0x10

    invoke-direct/range {v3 .. v8}, LTs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance v1, LTs;

    const/16 v6, 0x10

    move-object v3, v2

    move-object v4, v2

    move-object v5, v2

    invoke-direct/range {v1 .. v6}, LTs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v3, v1

    :goto_0
    sput-object v3, LHP;->m:LTs;

    return-object v3

    :cond_0
    return-object v0
.end method

.method public static final B(Ljava/lang/Object;)Z
    .locals 1

    sget-object v0, LsC2;->b:LpV;

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final C(LDZ;)Z
    .locals 2

    iget-object p0, p0, LDZ;->a:Lfh0;

    const/4 v0, 0x0

    sget-object v1, Lnr0;->n:Lnr0;

    invoke-interface {p0, v0, v1}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LLP1;

    const/4 p0, 0x1

    return p0
.end method

.method public static final D(ILjava/lang/String;)Z
    .locals 0

    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    move-result p0

    const/16 p1, 0x41

    if-gt p1, p0, :cond_0

    const/16 p1, 0x5b

    if-ge p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final E(Lh11;Ljava/lang/Object;)Lh11;
    .locals 1

    new-instance v0, LhJ0;

    invoke-direct {v0, p1}, LhJ0;-><init>(Ljava/lang/Object;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static F(FF)V
    .locals 5

    invoke-static {}, LHP;->P()V

    sput p0, LHP;->t:F

    sput p0, LHP;->v:F

    sput p1, LHP;->u:F

    sput p1, LHP;->w:F

    sget-object v0, LHP;->r:Landroid/graphics/Path;

    sget v1, LHP;->n:F

    mul-float v2, p0, v1

    mul-float/2addr v1, p1

    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->lineTo(FF)V

    sget-object v0, LHP;->s:Ljava/util/ArrayList;

    new-instance v1, Lom1;

    new-instance v2, LHp1;

    float-to-double v3, p0

    float-to-double p0, p1

    invoke-direct {v2, v3, v4, p0, p1}, LHp1;-><init>(DD)V

    filled-new-array {v2}, [LHp1;

    move-result-object p0

    const/4 p1, 0x4

    invoke-direct {v1, p1, p0}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static varargs G(I[I)I
    .locals 3

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p1, v1

    invoke-static {p0, v2}, Ljava/lang/Math;->max(II)I

    move-result p0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return p0
.end method

.method public static H(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;
    .locals 1

    const-string v0, "a"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v0

    if-ltz v0, :cond_0

    return-object p0

    :cond_0
    return-object p1
.end method

.method public static final declared-synchronized I()V
    .locals 2

    const-class v0, LHP;

    monitor-enter v0

    :try_start_0
    const-string v1, "react_newarchdefaults"

    invoke-static {v1}, Lcom/facebook/soloader/SoLoader;->m(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    const-string v1, "appmodules"

    invoke-static {v1}, Lcom/facebook/soloader/SoLoader;->m(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :catch_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method public static J(FF)V
    .locals 5

    sput p0, LHP;->t:F

    sput p0, LHP;->v:F

    sput p0, LHP;->x:F

    sput p1, LHP;->u:F

    sput p1, LHP;->w:F

    sput p1, LHP;->y:F

    sget-object v0, LHP;->r:Landroid/graphics/Path;

    sget v1, LHP;->n:F

    mul-float v2, p0, v1

    mul-float/2addr v1, p1

    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->moveTo(FF)V

    sget-object v0, LHP;->s:Ljava/util/ArrayList;

    new-instance v1, Lom1;

    new-instance v2, LHp1;

    float-to-double v3, p0

    float-to-double p0, p1

    invoke-direct {v2, v3, v4, p0, p1}, LHp1;-><init>(DD)V

    filled-new-array {v2}, [LHp1;

    move-result-object p0

    const/4 p1, 0x3

    invoke-direct {v1, p1, p0}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static K()Z
    .locals 5

    invoke-static {}, LHP;->R()V

    sget-object v0, LHP;->q:Ljava/lang/String;

    sget v1, LHP;->o:I

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x30

    const/16 v2, 0x31

    if-eq v0, v1, :cond_1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/Error;

    invoke-static {v0}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v0

    sget v2, LHP;->o:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LHP;->q:Ljava/lang/String;

    filled-new-array {v0, v2, v3}, [Ljava/lang/Object;

    move-result-object v0

    const-string v2, "Unexpected flag \'%c\' (i=%d, s=%s)"

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    sget v1, LHP;->o:I

    const/4 v3, 0x1

    add-int/2addr v1, v3

    sput v1, LHP;->o:I

    sget v4, LHP;->p:I

    if-ge v1, v4, :cond_2

    sget-object v4, LHP;->q:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v4, 0x2c

    if-ne v1, v4, :cond_2

    sget v1, LHP;->o:I

    add-int/2addr v1, v3

    sput v1, LHP;->o:I

    :cond_2
    invoke-static {}, LHP;->R()V

    if-ne v0, v2, :cond_3

    return v3

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public static L()F
    .locals 10

    sget v0, LHP;->o:I

    sget v1, LHP;->p:I

    const-string v2, ")"

    const-string v3, "Unexpected end (s="

    if-eq v0, v1, :cond_e

    invoke-static {}, LHP;->R()V

    sget v0, LHP;->o:I

    sget v1, LHP;->p:I

    if-eq v0, v1, :cond_d

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x2b

    const/16 v3, 0x2d

    if-eq v1, v3, :cond_0

    if-ne v1, v2, :cond_1

    :cond_0
    sget v1, LHP;->o:I

    add-int/lit8 v1, v1, 0x1

    sput v1, LHP;->o:I

    sget-object v4, LHP;->q:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    :cond_1
    const-string v4, "Invalid number formating character \'%c\' (i=%d, s=%s)"

    const/16 v5, 0x2e

    const/16 v6, 0x39

    const/16 v7, 0x30

    if-lt v1, v7, :cond_2

    if-gt v1, v6, :cond_2

    invoke-static {}, LHP;->Q()V

    sget v8, LHP;->o:I

    sget v9, LHP;->p:I

    if-ge v8, v9, :cond_3

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v1

    goto :goto_0

    :cond_2
    if-ne v1, v5, :cond_c

    :cond_3
    :goto_0
    if-ne v1, v5, :cond_4

    sget v5, LHP;->o:I

    add-int/lit8 v5, v5, 0x1

    sput v5, LHP;->o:I

    invoke-static {}, LHP;->Q()V

    sget v5, LHP;->o:I

    sget v8, LHP;->p:I

    if-ge v5, v8, :cond_4

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v1

    :cond_4
    const/16 v5, 0x65

    if-eq v1, v5, :cond_5

    const/16 v5, 0x45

    if-ne v1, v5, :cond_9

    :cond_5
    sget v1, LHP;->o:I

    add-int/lit8 v1, v1, 0x1

    sget v5, LHP;->p:I

    if-ge v1, v5, :cond_9

    sget-object v5, LHP;->q:Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v5, 0x6d

    if-eq v1, v5, :cond_9

    const/16 v5, 0x78

    if-eq v1, v5, :cond_9

    sget v1, LHP;->o:I

    add-int/lit8 v1, v1, 0x1

    sput v1, LHP;->o:I

    sget-object v5, LHP;->q:Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-eq v1, v2, :cond_8

    if-ne v1, v3, :cond_6

    goto :goto_1

    :cond_6
    if-lt v1, v7, :cond_7

    if-gt v1, v6, :cond_7

    invoke-static {}, LHP;->Q()V

    goto :goto_2

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {v1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1

    sget v2, LHP;->o:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LHP;->q:Ljava/lang/String;

    filled-new-array {v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    :goto_1
    sget v1, LHP;->o:I

    add-int/lit8 v1, v1, 0x1

    sput v1, LHP;->o:I

    invoke-static {}, LHP;->Q()V

    :cond_9
    :goto_2
    sget-object v1, LHP;->q:Ljava/lang/String;

    sget v2, LHP;->o:I

    invoke-virtual {v1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v3

    if-nez v3, :cond_b

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_b

    invoke-static {}, LHP;->R()V

    sget v0, LHP;->o:I

    sget v1, LHP;->p:I

    if-ge v0, v1, :cond_a

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2c

    if-ne v0, v1, :cond_a

    sget v0, LHP;->o:I

    add-int/lit8 v0, v0, 0x1

    sput v0, LHP;->o:I

    :cond_a
    return v2

    :cond_b
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget v3, LHP;->o:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    sget-object v4, LHP;->q:Ljava/lang/String;

    filled-new-array {v1, v0, v3, v4}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Invalid number \'%s\' (start=%d, i=%d, s=%s)"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {v1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1

    sget v2, LHP;->o:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LHP;->q:Ljava/lang/String;

    filled-new-array {v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    new-instance v0, Ljava/lang/Error;

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-static {v3, v1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    new-instance v0, Ljava/lang/Error;

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-static {v3, v1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static M(Lo41;Ljava/lang/String;Ljava/lang/String;I)Lo41;
    .locals 6

    and-int/lit8 v0, p3, 0x4

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    and-int/lit8 p3, p3, 0x8

    const/4 v3, 0x0

    if-eqz p3, :cond_1

    move-object p2, v3

    :cond_1
    iget-boolean p3, p0, Lo41;->b:Z

    if-eqz p3, :cond_2

    goto/16 :goto_4

    :cond_2
    invoke-virtual {p0}, Lo41;->c()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, p1, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-nez v4, :cond_3

    goto/16 :goto_4

    :cond_3
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v5

    if-ne v4, v5, :cond_4

    goto/16 :goto_4

    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {p3, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x61

    if-gt v5, v4, :cond_5

    const/16 v5, 0x7b

    if-ge v4, v5, :cond_5

    goto/16 :goto_4

    :cond_5
    if-eqz p2, :cond_6

    invoke-static {p3, p1}, Lx12;->R0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p0

    return-object p0

    :cond_6
    if-nez v0, :cond_7

    return-object p0

    :cond_7
    invoke-static {p3, p1}, Lx12;->R0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_8

    goto/16 :goto_3

    :cond_8
    invoke-static {v1, p0}, LHP;->D(ILjava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_9

    goto/16 :goto_3

    :cond_9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const-string p2, "substring(...)"

    if-eq p1, v2, :cond_e

    invoke-static {v2, p0}, LHP;->D(ILjava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_2

    :cond_a
    new-instance p1, LBx0;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p3

    sub-int/2addr p3, v2

    invoke-direct {p1, v1, p3, v2}, Lzx0;-><init>(III)V

    invoke-virtual {p1}, Lzx0;->a()LAx0;

    move-result-object p1

    :cond_b
    iget-boolean p3, p1, LAx0;->c:Z

    if-eqz p3, :cond_c

    invoke-virtual {p1}, LAx0;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v0, p0}, LHP;->D(ILjava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_1

    :cond_c
    move-object p3, v3

    :goto_1
    check-cast p3, Ljava/lang/Integer;

    if-eqz p3, :cond_d

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sub-int/2addr p1, v2

    invoke-virtual {p0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3}, LHP;->T(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_3

    :cond_d
    invoke-static {p0}, LHP;->T(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_3

    :cond_e
    :goto_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_f

    goto :goto_3

    :cond_f
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result p1

    const/16 p3, 0x41

    if-gt p3, p1, :cond_10

    const/16 p3, 0x5b

    if-ge p1, p3, :cond_10

    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    move-result p1

    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :cond_10
    :goto_3
    invoke-static {p0}, Lo41;->f(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_11

    :goto_4
    return-object v3

    :cond_11
    invoke-static {p0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p0

    return-object p0
.end method

.method public static N(FFFF)V
    .locals 9

    sput p0, LHP;->v:F

    sput p1, LHP;->w:F

    const/high16 v0, 0x40000000    # 2.0f

    mul-float/2addr p0, v0

    add-float v1, p2, p0

    const/high16 v2, 0x40400000    # 3.0f

    div-float v5, v1, v2

    mul-float/2addr p1, v0

    add-float v0, p3, p1

    div-float v6, v0, v2

    sget v0, LHP;->t:F

    add-float/2addr v0, p0

    div-float v3, v0, v2

    sget p0, LHP;->u:F

    add-float/2addr p0, p1

    div-float v4, p0, v2

    move v7, p2

    move v8, p3

    invoke-static/range {v3 .. v8}, LHP;->u(FFFFFF)V

    return-void
.end method

.method public static final O(LHG;Ljava/lang/Object;)V
    .locals 2

    sget-object v0, LHP;->i:LpV;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Laa2;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast p1, Laa2;

    iget-object p0, p1, Laa2;->b:[LU92;

    array-length v0, p0

    add-int/lit8 v0, v0, -0x1

    if-gez v0, :cond_1

    :goto_0
    return-void

    :cond_1
    aget-object p0, p0, v0

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p0, p1, Laa2;->a:[Ljava/lang/Object;

    aget-object p0, p0, v0

    throw v1

    :cond_2
    sget-object p1, LHP;->k:LNQ1;

    invoke-interface {p0, v1, p1}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    const-string p1, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    invoke-static {p0, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGD0;->s(Ljava/lang/Object;)V

    throw v1
.end method

.method public static P()V
    .locals 1

    sget-boolean v0, LHP;->z:Z

    if-nez v0, :cond_0

    sget v0, LHP;->t:F

    sput v0, LHP;->x:F

    sget v0, LHP;->u:F

    sput v0, LHP;->y:F

    const/4 v0, 0x1

    sput-boolean v0, LHP;->z:Z

    :cond_0
    return-void
.end method

.method public static Q()V
    .locals 2

    :goto_0
    sget v0, LHP;->o:I

    sget v1, LHP;->p:I

    if-ge v0, v1, :cond_0

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    move-result v0

    if-eqz v0, :cond_0

    sget v0, LHP;->o:I

    add-int/lit8 v0, v0, 0x1

    sput v0, LHP;->o:I

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static R()V
    .locals 2

    :goto_0
    sget v0, LHP;->o:I

    sget v1, LHP;->p:I

    if-ge v0, v1, :cond_0

    sget-object v1, LHP;->q:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-eqz v0, :cond_0

    sget v0, LHP;->o:I

    add-int/lit8 v0, v0, 0x1

    sput v0, LHP;->o:I

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final S(LHG;)Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LHP;->j:LNQ1;

    invoke-interface {p0, v0, v1}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final T(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x41

    if-gt v4, v3, :cond_0

    const/16 v4, 0x5b

    if-ge v3, v4, :cond_0

    invoke-static {v3}, Ljava/lang/Character;->toLowerCase(C)C

    move-result v3

    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final U(J)D
    .locals 4

    const/16 v0, 0xb

    ushr-long v0, p0, v0

    long-to-double v0, v0

    const/16 v2, 0x800

    int-to-double v2, v2

    mul-double/2addr v0, v2

    const-wide/16 v2, 0x7ff

    and-long/2addr p0, v2

    long-to-double p0, p0

    add-double/2addr v0, p0

    return-wide v0
.end method

.method public static final V(LHG;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-nez p1, :cond_0

    invoke-static {p0}, LHP;->S(LHG;)Ljava/lang/Object;

    move-result-object p1

    :cond_0
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-ne p1, v0, :cond_1

    sget-object p0, LHP;->i:LpV;

    return-object p0

    :cond_1
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_2

    new-instance v0, Laa2;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-direct {v0, p1, p0}, Laa2;-><init>(ILHG;)V

    sget-object p1, LHP;->l:LNQ1;

    invoke-interface {p0, v0, p1}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_2
    invoke-static {p1}, LGD0;->s(Ljava/lang/Object;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final a(Lfh0;Lo7;LwB;LXB;II)V
    .locals 7

    check-cast p3, LfC;

    const v0, 0x74c75949

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    and-int/lit8 v1, p5, 0x2

    if-eqz v1, :cond_1

    or-int/lit8 v0, v0, 0x30

    goto :goto_2

    :cond_1
    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_1

    :cond_2
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v0, v2

    :goto_2
    and-int/lit16 v0, v0, 0x93

    const/16 v2, 0x92

    if-ne v0, v2, :cond_4

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {p3}, LfC;->R()V

    :goto_3
    move-object v3, p1

    goto :goto_6

    :cond_4
    :goto_4
    if-eqz v1, :cond_5

    sget-object p1, Lo7;->c:Lo7;

    :cond_5
    sget-object v0, Laq;->b:Laq;

    const v1, 0x227c4e56

    invoke-virtual {p3, v1}, LfC;->Z(I)V

    const v1, -0x20ad3f64

    invoke-virtual {p3, v1}, LfC;->Z(I)V

    iget-object v1, p3, LfC;->a:LG;

    instance-of v1, v1, Lxh;

    if-eqz v1, :cond_8

    invoke-virtual {p3}, LfC;->W()V

    iget-boolean v1, p3, LfC;->S:Z

    if-eqz v1, :cond_6

    invoke-virtual {p3, v0}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_6
    invoke-virtual {p3}, LfC;->m0()V

    :goto_5
    sget-object v0, LAb;->s:LAb;

    invoke-static {p3, p0, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->t:LAb;

    invoke-static {p3, p1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v0, 0x6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p2, p3, v0}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    const/4 v0, 0x0

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    goto :goto_3

    :goto_6
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_7

    new-instance v1, LBb;

    move-object v2, p0

    move-object v4, p2

    move v5, p4

    move v6, p5

    invoke-direct/range {v1 .. v6}, LBb;-><init>(Lfh0;Lo7;LwB;II)V

    iput-object v1, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7
    return-void

    :cond_8
    invoke-static {}, Lrh0;->B()V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;
    .locals 1

    new-instance v0, Ljava/util/concurrent/CancellationException;

    invoke-direct {v0, p0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    return-object v0
.end method

.method public static final c(Lh11;FJLXB;I)V
    .locals 10

    move-object v0, p4

    check-cast v0, LfC;

    const v1, 0x47a9d25

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    or-int/lit8 v1, p5, 0x36

    invoke-virtual {v0, p2, p3}, LfC;->e(J)Z

    move-result v2

    const/16 v5, 0x100

    if-eqz v2, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    const/16 v2, 0x80

    :goto_0
    or-int/2addr v1, v2

    and-int/lit16 v2, v1, 0x93

    const/16 v6, 0x92

    if-ne v2, v6, :cond_2

    invoke-virtual {v0}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, LfC;->R()V

    move-object v1, p0

    move v2, p1

    goto :goto_5

    :cond_2
    :goto_1
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v2, p5, 0x1

    if-eqz v2, :cond_4

    invoke-virtual {v0}, LfC;->y()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, LfC;->R()V

    move-object v6, p0

    move v2, p1

    goto :goto_3

    :cond_4
    :goto_2
    sget v2, LYU;->a:F

    sget-object v6, Le11;->a:Le11;

    :goto_3
    invoke-virtual {v0}, LfC;->q()V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v7

    invoke-static {v7, v2}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v7

    and-int/lit16 v8, v1, 0x380

    xor-int/lit16 v8, v8, 0x180

    const/4 v9, 0x0

    if-le v8, v5, :cond_5

    invoke-virtual {v0, p2, p3}, LfC;->e(J)Z

    move-result v8

    if-nez v8, :cond_6

    :cond_5
    and-int/lit16 v1, v1, 0x180

    if-ne v1, v5, :cond_7

    :cond_6
    const/4 v1, 0x1

    goto :goto_4

    :cond_7
    move v1, v9

    :goto_4
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_8

    sget-object v1, LWB;->a:LZ81;

    if-ne v5, v1, :cond_9

    :cond_8
    new-instance v5, LZU;

    invoke-direct {v5, v2, p2, p3}, LZU;-><init>(FJ)V

    invoke-virtual {v0, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-static {v5, v7, v0, v9}, LYI;->a(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    move-object v1, v6

    :goto_5
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_a

    new-instance v0, LaV;

    move-wide v3, p2

    move v5, p5

    invoke-direct/range {v0 .. v5}, LaV;-><init>(Lh11;FJI)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final d(LCr0;Lfh0;ILCz;LXB;II)V
    .locals 10

    check-cast p4, LfC;

    const v0, 0x1d5027f3

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x100

    goto :goto_1

    :cond_1
    const/16 v1, 0x80

    :goto_1
    or-int/2addr v0, v1

    and-int/lit8 v1, p6, 0x8

    if-eqz v1, :cond_2

    or-int/lit16 v0, v0, 0xc00

    goto :goto_3

    :cond_2
    invoke-virtual {p4, p2}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x800

    goto :goto_2

    :cond_3
    const/16 v2, 0x400

    :goto_2
    or-int/2addr v0, v2

    :goto_3
    and-int/lit8 v2, p6, 0x10

    if-eqz v2, :cond_4

    or-int/lit16 v0, v0, 0x6000

    goto :goto_5

    :cond_4
    const v3, 0x8000

    and-int/2addr v3, p5

    invoke-virtual {p4, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x4000

    goto :goto_4

    :cond_5
    const/16 v3, 0x2000

    :goto_4
    or-int/2addr v0, v3

    :goto_5
    and-int/lit16 v0, v0, 0x2493

    const/16 v3, 0x2492

    if-ne v0, v3, :cond_7

    invoke-virtual {p4}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_7

    :cond_6
    invoke-virtual {p4}, LfC;->R()V

    :goto_6
    move v6, p2

    move-object v7, p3

    goto :goto_9

    :cond_7
    :goto_7
    const/4 v0, 0x1

    if-eqz v1, :cond_8

    move p2, v0

    :cond_8
    const/4 v1, 0x0

    if-eqz v2, :cond_9

    move-object p3, v1

    :cond_9
    const v2, 0x81591ab

    invoke-virtual {p4, v2}, LfC;->Z(I)V

    const/4 v2, 0x0

    invoke-virtual {p4, v2}, LfC;->p(Z)V

    sget-object v3, Lmr0;->b:Lmr0;

    const v4, -0x428332f6

    invoke-virtual {p4, v4}, LfC;->Z(I)V

    const v4, 0x7076b8d0

    invoke-virtual {p4, v4}, LfC;->Z(I)V

    iget-object v4, p4, LfC;->a:LG;

    instance-of v4, v4, Lxh;

    if-eqz v4, :cond_c

    invoke-virtual {p4}, LfC;->W()V

    iget-boolean v1, p4, LfC;->S:Z

    if-eqz v1, :cond_a

    new-instance v1, Lma;

    const/16 v4, 0xc

    invoke-direct {v1, v3, v4}, Lma;-><init>(Lte0;I)V

    invoke-virtual {p4, v1}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_a
    invoke-virtual {p4}, LfC;->m0()V

    :goto_8
    sget-object v1, Lnr0;->j:Lnr0;

    invoke-static {p4, p0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, Lnr0;->k:Lnr0;

    invoke-static {p4, p1, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v1, LbF;

    invoke-direct {v1, p2}, LbF;-><init>(I)V

    sget-object v3, Lnr0;->l:Lnr0;

    invoke-static {p4, v1, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, Lnr0;->m:Lnr0;

    invoke-static {p4, p3, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p4, v0}, LfC;->p(Z)V

    invoke-virtual {p4, v2}, LfC;->p(Z)V

    invoke-virtual {p4, v2}, LfC;->p(Z)V

    goto :goto_6

    :goto_9
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_b

    new-instance v3, Lor0;

    move-object v4, p0

    move-object v5, p1

    move v8, p5

    move/from16 v9, p6

    invoke-direct/range {v3 .. v9}, Lor0;-><init>(LCr0;Lfh0;ILCz;II)V

    iput-object v3, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void

    :cond_c
    invoke-static {}, Lrh0;->B()V

    throw v1
.end method

.method public static final e(LXN0;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, -0x53f12d2f

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    or-int/lit8 v0, p3, 0x10

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/16 v1, 0x100

    goto :goto_0

    :cond_0
    const/16 v1, 0x80

    :goto_0
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-eq v1, v2, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {p2}, LfC;->T()V

    and-int/lit8 v1, p3, 0x1

    if-eqz v1, :cond_3

    invoke-virtual {p2}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_3

    :cond_2
    invoke-virtual {p2}, LfC;->R()V

    :goto_2
    and-int/lit8 v0, v0, -0x71

    goto :goto_4

    :cond_3
    :goto_3
    sget-object p0, LAQ0;->a:Ldv1;

    invoke-virtual {p2, p0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LXN0;

    goto :goto_2

    :goto_4
    invoke-virtual {p2}, LfC;->q()V

    sget-object v1, LTi2;->a:LTi2;

    invoke-virtual {p2, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_4

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_5

    :cond_4
    new-instance v2, LfO0;

    invoke-interface {p0}, LXN0;->getLifecycle()LHN0;

    move-result-object v1

    invoke-direct {v2, v1}, LfO0;-><init>(LHN0;)V

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, LfO0;

    and-int/lit16 v0, v0, 0x380

    invoke-static {p0, v2, p1, p2, v0}, LHP;->f(LXN0;LfO0;Lkotlin/jvm/functions/Function1;LXB;I)V

    goto :goto_5

    :cond_6
    invoke-virtual {p2}, LfC;->R()V

    :goto_5
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_7

    new-instance v0, Lhq;

    const/16 v1, 0xb

    invoke-direct {v0, p0, p1, p3, v1}, Lhq;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7
    return-void
.end method

.method public static final f(LXN0;LfO0;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 6

    check-cast p3, LfC;

    const v0, 0xd9cac4e

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    const/16 v2, 0x100

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    move v1, v2

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v3, 0x92

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v1, v3, :cond_6

    move v1, v5

    goto :goto_4

    :cond_6
    move v1, v4

    :goto_4
    and-int/lit8 v3, v0, 0x1

    invoke-virtual {p3, v3, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    and-int/lit16 v0, v0, 0x380

    if-ne v0, v2, :cond_7

    move v4, v5

    :cond_7
    or-int v0, v1, v4

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_8

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_9

    :cond_8
    new-instance v1, LIb;

    const/4 v0, 0x6

    invoke-direct {v1, p0, p1, p2, v0}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p3, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, v1, p3}, LGz0;->d(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    goto :goto_5

    :cond_a
    invoke-virtual {p3}, LfC;->R()V

    :goto_5
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_b

    new-instance v0, LKa;

    const/16 v5, 0x8

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final g(Landroid/content/Context;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    const/16 v0, 0x80

    invoke-static {p0, v0, p1}, Ls81;->i(Landroid/content/Context;ILjava/lang/String;)Ljg;

    move-result-object p0

    if-nez p0, :cond_0

    const-string p0, "ActivityUtils"

    const-string p1, "Package added, but no app info"

    invoke-static {p0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "name"

    iget-object v1, p0, Ljg;->a:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "package"

    iget-object v1, p0, Ljg;->c:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "icon"

    iget-object p0, p0, Ljg;->b:Ljava/lang/String;

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public static i(FFFZZFF)V
    .locals 26

    move/from16 v0, p3

    move/from16 v1, p4

    sget v2, LHP;->t:F

    sget v3, LHP;->u:F

    const/4 v4, 0x0

    cmpl-float v5, p1, v4

    if-nez v5, :cond_1

    cmpl-float v5, p0, v4

    if-nez v5, :cond_0

    sub-float v5, p6, v3

    goto :goto_0

    :cond_0
    move/from16 v5, p0

    goto :goto_0

    :cond_1
    move/from16 v5, p1

    :goto_0
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    cmpl-float v6, p0, v4

    if-nez v6, :cond_2

    sub-float v6, p5, v2

    goto :goto_1

    :cond_2
    move/from16 v6, p0

    :goto_1
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    move-result v6

    cmpl-float v7, v6, v4

    if-eqz v7, :cond_e

    cmpl-float v7, v5, v4

    if-eqz v7, :cond_e

    cmpl-float v7, p5, v2

    if-nez v7, :cond_3

    cmpl-float v7, p6, v3

    if-nez v7, :cond_3

    goto/16 :goto_9

    :cond_3
    move/from16 v7, p2

    float-to-double v7, v7

    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v7

    double-to-float v7, v7

    float-to-double v8, v7

    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v10

    double-to-float v10, v10

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v11

    double-to-float v11, v11

    sub-float v12, p5, v2

    sub-float v13, p6, v3

    mul-float v14, v10, v12

    const/high16 v15, 0x40000000    # 2.0f

    div-float/2addr v14, v15

    mul-float v16, v11, v13

    div-float v16, v16, v15

    add-float v16, v16, v14

    neg-float v14, v11

    mul-float v17, v14, v12

    div-float v17, v17, v15

    mul-float v18, v10, v13

    div-float v18, v18, v15

    add-float v18, v18, v17

    mul-float v17, v6, v6

    mul-float v19, v17, v5

    mul-float v19, v19, v5

    mul-float v20, v5, v5

    mul-float v20, v20, v16

    mul-float v20, v20, v16

    mul-float v17, v17, v18

    mul-float v17, v17, v18

    sub-float v21, v19, v17

    sub-float v21, v21, v20

    cmpg-float v22, v21, v4

    if-gez v22, :cond_4

    const/high16 v16, 0x3f800000    # 1.0f

    div-float v21, v21, v19

    move/from16 v19, v4

    sub-float v4, v16, v21

    move/from16 v22, v2

    move/from16 v23, v3

    float-to-double v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    double-to-float v2, v2

    mul-float/2addr v6, v2

    mul-float/2addr v5, v2

    div-float v2, v12, v15

    div-float v3, v13, v15

    goto :goto_2

    :cond_4
    move/from16 v22, v2

    move/from16 v23, v3

    move/from16 v19, v4

    add-float v17, v17, v20

    div-float v2, v21, v17

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    double-to-float v2, v2

    if-ne v0, v1, :cond_5

    neg-float v2, v2

    :cond_5
    neg-float v3, v2

    mul-float v3, v3, v18

    mul-float/2addr v3, v6

    div-float/2addr v3, v5

    mul-float v2, v2, v16

    mul-float/2addr v2, v5

    div-float/2addr v2, v6

    mul-float v4, v10, v3

    mul-float v16, v11, v2

    sub-float v4, v4, v16

    div-float v16, v12, v15

    add-float v4, v16, v4

    mul-float/2addr v3, v11

    mul-float/2addr v2, v10

    add-float/2addr v2, v3

    div-float v3, v13, v15

    add-float/2addr v3, v2

    move v2, v4

    :goto_2
    div-float v4, v10, v6

    div-float/2addr v11, v6

    div-float/2addr v14, v5

    div-float/2addr v10, v5

    neg-float v15, v2

    mul-float v16, v14, v15

    neg-float v0, v3

    mul-float v17, v10, v0

    move/from16 v18, v0

    add-float v0, v17, v16

    float-to-double v0, v0

    mul-float/2addr v15, v4

    mul-float v16, v11, v18

    add-float v15, v16, v15

    move/from16 v16, v2

    move/from16 v17, v3

    float-to-double v2, v15

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v0

    double-to-float v0, v0

    sub-float v1, v12, v16

    mul-float/2addr v14, v1

    sub-float v2, v13, v17

    mul-float/2addr v10, v2

    add-float/2addr v10, v14

    float-to-double v14, v10

    mul-float/2addr v4, v1

    mul-float/2addr v11, v2

    add-float/2addr v11, v4

    float-to-double v1, v11

    invoke-static {v14, v15, v1, v2}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v1

    double-to-float v1, v1

    add-float v2, v16, v22

    add-float v3, v17, v23

    add-float v12, v12, v22

    add-float v13, v13, v23

    invoke-static {}, LHP;->P()V

    sput v12, LHP;->v:F

    sput v12, LHP;->t:F

    sput v13, LHP;->w:F

    sput v13, LHP;->u:F

    cmpl-float v4, v6, v5

    const/4 v10, 0x1

    if-nez v4, :cond_a

    cmpl-float v4, v7, v19

    if-eqz v4, :cond_6

    goto :goto_5

    :cond_6
    float-to-double v4, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v4

    double-to-float v0, v4

    float-to-double v4, v1

    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v4

    double-to-float v1, v4

    sub-float v1, v0, v1

    const/high16 v4, 0x43b40000    # 360.0f

    rem-float/2addr v1, v4

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v5, 0x43340000    # 180.0f

    if-eqz p3, :cond_7

    cmpg-float v5, v1, v5

    if-gez v5, :cond_8

    :goto_3
    sub-float v1, v4, v1

    goto :goto_4

    :cond_7
    cmpl-float v5, v1, v5

    if-lez v5, :cond_8

    goto :goto_3

    :cond_8
    :goto_4
    if-nez p4, :cond_9

    neg-float v1, v1

    :cond_9
    new-instance v4, Landroid/graphics/RectF;

    sub-float v5, v2, v6

    sget v7, LHP;->n:F

    mul-float/2addr v5, v7

    sub-float v8, v3, v6

    mul-float/2addr v8, v7

    add-float/2addr v2, v6

    mul-float/2addr v2, v7

    add-float/2addr v3, v6

    mul-float/2addr v3, v7

    invoke-direct {v4, v5, v8, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    sget-object v2, LHP;->r:Landroid/graphics/Path;

    invoke-virtual {v2, v4, v0, v1}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    sget-object v0, LHP;->s:Ljava/util/ArrayList;

    new-instance v1, Lom1;

    new-instance v2, LHp1;

    float-to-double v3, v12

    float-to-double v5, v13

    invoke-direct {v2, v3, v4, v5, v6}, LHp1;-><init>(DD)V

    filled-new-array {v2}, [LHp1;

    move-result-object v2

    invoke-direct {v1, v10, v2}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_a
    :goto_5
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v11

    double-to-float v4, v11

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v7

    double-to-float v7, v7

    mul-float v8, v4, v6

    neg-float v9, v7

    mul-float/2addr v9, v5

    mul-float/2addr v7, v6

    mul-float/2addr v4, v5

    sub-float/2addr v1, v0

    cmpg-float v5, v1, v19

    const-wide v11, 0x401921fb54442d18L    # 6.283185307179586

    if-gez v5, :cond_b

    if-eqz p4, :cond_b

    float-to-double v5, v1

    add-double/2addr v5, v11

    :goto_6
    double-to-float v1, v5

    goto :goto_7

    :cond_b
    cmpl-float v5, v1, v19

    if-lez v5, :cond_c

    if-nez p4, :cond_c

    float-to-double v5, v1

    sub-double/2addr v5, v11

    goto :goto_6

    :cond_c
    :goto_7
    float-to-double v5, v1

    const-wide v11, 0x3ff921fb54442d18L    # 1.5707963267948966

    div-double/2addr v5, v11

    const-wide/high16 v11, 0x4024000000000000L    # 10.0

    const-wide/high16 v13, 0x4010000000000000L    # 4.0

    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v11

    mul-double/2addr v5, v11

    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    move-result-wide v5

    long-to-double v5, v5

    div-double/2addr v5, v11

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(D)D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-int v5, v5

    int-to-float v6, v5

    div-float/2addr v1, v6

    const/high16 v6, 0x40800000    # 4.0f

    div-float v6, v1, v6

    float-to-double v11, v6

    invoke-static {v11, v12}, Ljava/lang/Math;->tan(D)D

    move-result-wide v11

    const-wide v13, 0x3ff5555555555555L    # 1.3333333333333333

    mul-double/2addr v11, v13

    double-to-float v6, v11

    float-to-double v11, v0

    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    move-result-wide v13

    double-to-float v13, v13

    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    move-result-wide v11

    double-to-float v11, v11

    const/4 v12, 0x0

    :goto_8
    if-ge v12, v5, :cond_d

    mul-float v14, v6, v11

    sub-float v14, v13, v14

    mul-float/2addr v13, v6

    add-float/2addr v13, v11

    add-float/2addr v0, v1

    float-to-double v10, v0

    move/from16 p2, v0

    move/from16 p1, v1

    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    double-to-float v11, v10

    mul-float v1, v6, v11

    add-float/2addr v1, v0

    mul-float v10, v6, v0

    sub-float v10, v11, v10

    mul-float v15, v8, v14

    add-float/2addr v15, v2

    mul-float v16, v9, v13

    add-float v15, v16, v15

    mul-float/2addr v14, v7

    add-float/2addr v14, v3

    mul-float/2addr v13, v4

    add-float/2addr v13, v14

    mul-float v14, v8, v1

    add-float/2addr v14, v2

    mul-float v16, v9, v10

    add-float v14, v16, v14

    mul-float/2addr v1, v7

    add-float/2addr v1, v3

    mul-float/2addr v10, v4

    add-float/2addr v10, v1

    mul-float v1, v8, v0

    add-float/2addr v1, v2

    mul-float v16, v9, v11

    add-float v1, v16, v1

    mul-float v16, v7, v0

    add-float v16, v16, v3

    mul-float v17, v4, v11

    move/from16 v18, v0

    add-float v0, v17, v16

    sget-object v19, LHP;->r:Landroid/graphics/Path;

    sget v16, LHP;->n:F

    mul-float v20, v15, v16

    mul-float v21, v13, v16

    mul-float v22, v14, v16

    mul-float v23, v10, v16

    mul-float v24, v1, v16

    mul-float v25, v0, v16

    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    move/from16 p5, v2

    sget-object v2, LHP;->s:Ljava/util/ArrayList;

    move/from16 p6, v3

    new-instance v3, Lom1;

    move/from16 p3, v4

    new-instance v4, LHp1;

    move/from16 v16, v5

    move/from16 v17, v6

    float-to-double v5, v15

    move/from16 v19, v7

    move v15, v8

    float-to-double v7, v13

    invoke-direct {v4, v5, v6, v7, v8}, LHp1;-><init>(DD)V

    new-instance v5, LHp1;

    float-to-double v6, v14

    float-to-double v13, v10

    invoke-direct {v5, v6, v7, v13, v14}, LHp1;-><init>(DD)V

    new-instance v6, LHp1;

    float-to-double v7, v1

    float-to-double v0, v0

    invoke-direct {v6, v7, v8, v0, v1}, LHp1;-><init>(DD)V

    filled-new-array {v4, v5, v6}, [LHp1;

    move-result-object v0

    const/4 v1, 0x1

    invoke-direct {v3, v1, v0}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v12, v12, 0x1

    move/from16 v0, p2

    move/from16 v4, p3

    move/from16 v2, p5

    move/from16 v3, p6

    move v10, v1

    move v8, v15

    move/from16 v5, v16

    move/from16 v6, v17

    move/from16 v13, v18

    move/from16 v7, v19

    move/from16 v1, p1

    goto/16 :goto_8

    :cond_d
    return-void

    :cond_e
    :goto_9
    invoke-static/range {p5 .. p6}, LHP;->F(FF)V

    return-void
.end method

.method public static final j(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x61

    if-gt v1, v0, :cond_1

    const/16 v1, 0x7b

    if-ge v0, v1, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-static {v0}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v0, 0x1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {v2, p0, v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :cond_1
    return-object p0
.end method

.method public static l(Ljava/lang/String;J)V
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " ("

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ") must be >= 0"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static m(LXB;)Lk42;
    .locals 42

    sget-object v0, LMz;->a:LD02;

    move-object/from16 v1, p0

    check-cast v1, LfC;

    invoke-virtual {v1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    iget-object v1, v0, LKz;->O:Lk42;

    iget-wide v2, v0, LKz;->p:J

    if-nez v1, :cond_0

    new-instance v4, Lk42;

    sget v1, Lq42;->a:F

    const/16 v1, 0xa

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v5

    const/16 v1, 0x1a

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v7

    sget-wide v9, Lzz;->f:J

    const/16 v1, 0xb

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v11

    const/16 v1, 0x18

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v13

    const/16 v15, 0x27

    invoke-static {v0, v15}, LMz;->b(LKz;I)J

    move-result-wide v16

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v18

    move-wide/from16 v21, v16

    move-wide/from16 v17, v18

    invoke-static {v0, v15}, LMz;->b(LKz;I)J

    move-result-wide v19

    const/16 v1, 0x23

    move-object/from16 p0, v4

    move-wide/from16 v23, v5

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v4

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    invoke-static {v4, v5, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v4

    const/16 v1, 0x12

    move-wide/from16 v25, v4

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v4

    const v6, 0x3df5c28f    # 0.12f

    invoke-static {v6, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    invoke-static {v4, v5, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v4

    move-wide/from16 v27, v7

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v6

    const v8, 0x3ec28f5c    # 0.38f

    invoke-static {v8, v6, v7}, Lzz;->b(FJ)J

    move-result-wide v6

    invoke-static {v6, v7, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v6

    move-wide/from16 v29, v4

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v4

    invoke-static {v8, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    invoke-static {v4, v5, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v4

    move-wide/from16 v31, v9

    invoke-static {v0, v15}, LMz;->b(LKz;I)J

    move-result-wide v8

    const v10, 0x3df5c28f    # 0.12f

    invoke-static {v10, v8, v9}, Lzz;->b(FJ)J

    move-result-wide v8

    invoke-static {v8, v9, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v8

    move-wide/from16 v34, v4

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v4

    invoke-static {v10, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    invoke-static {v4, v5, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v4

    move-wide/from16 v36, v4

    invoke-static {v0, v15}, LMz;->b(LKz;I)J

    move-result-wide v4

    const v10, 0x3ec28f5c    # 0.38f

    invoke-static {v10, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    invoke-static {v4, v5, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v1

    move-wide/from16 v15, v21

    move-wide/from16 v21, v25

    move-wide/from16 v25, v31

    move-wide/from16 v4, v31

    move-wide/from16 v31, v8

    move-wide v9, v4

    move-object/from16 v4, p0

    move-wide/from16 v38, v34

    move-wide/from16 v40, v36

    move-wide/from16 v35, v1

    move-wide/from16 v33, v40

    move-wide/from16 v40, v27

    move-wide/from16 v27, v6

    move-wide/from16 v5, v23

    move-wide/from16 v7, v40

    move-wide/from16 v23, v29

    move-wide/from16 v29, v38

    invoke-direct/range {v4 .. v36}, Lk42;-><init>(JJJJJJJJJJJJJJJJ)V

    iput-object v4, v0, LKz;->O:Lk42;

    return-object v4

    :cond_0
    return-object v1
.end method

.method public static n(LXB;)LXa2;
    .locals 31

    sget-object v0, LMz;->a:LD02;

    move-object/from16 v1, p0

    check-cast v1, LfC;

    invoke-virtual {v1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    iget-object v1, v0, LKz;->Q:LXa2;

    if-nez v1, :cond_0

    sget v1, LAb2;->a:F

    const/16 v1, 0x27

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v3

    const/16 v1, 0xa

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v11

    const/16 v1, 0x12

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v13

    const/16 v1, 0x1a

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v5

    const/16 v1, 0x26

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v7

    sget v1, LAb2;->m:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v9

    sget v1, LAb2;->n:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v15

    sget-wide v17, Lzz;->f:J

    sget v1, LAb2;->o:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v19

    sget v1, LAb2;->p:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v21

    sget v1, LAb2;->s:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v23

    sget v1, LAb2;->u:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v25

    sget v1, LAb2;->t:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v27

    sget v1, LAb2;->v:I

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v29

    new-instance v2, LXa2;

    invoke-direct/range {v2 .. v30}, LXa2;-><init>(JJJJJJJJJJJJJJ)V

    iput-object v2, v0, LKz;->Q:LXa2;

    return-object v2

    :cond_0
    return-object v1
.end method

.method public static o(JJJJJJLXB;I)Lk42;
    .locals 37

    move-object/from16 v0, p12

    move/from16 v1, p13

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    sget v2, Lq42;->a:F

    const/16 v2, 0xa

    invoke-static {v0, v2}, LMz;->c(LXB;I)J

    move-result-wide v2

    move-wide v5, v2

    goto :goto_0

    :cond_0
    move-wide/from16 v5, p0

    :goto_0
    sget-wide v9, Lzz;->f:J

    sget v2, Lq42;->a:F

    const/16 v2, 0xb

    invoke-static {v0, v2}, LMz;->c(LXB;I)J

    move-result-wide v11

    and-int/lit8 v2, v1, 0x10

    const/16 v3, 0x18

    if-eqz v2, :cond_1

    invoke-static {v0, v3}, LMz;->c(LXB;I)J

    move-result-wide v7

    move-wide v13, v7

    goto :goto_1

    :cond_1
    move-wide/from16 v13, p4

    :goto_1
    and-int/lit8 v2, v1, 0x20

    const/16 v4, 0x27

    if-eqz v2, :cond_2

    invoke-static {v0, v4}, LMz;->c(LXB;I)J

    move-result-wide v7

    move-wide v15, v7

    goto :goto_2

    :cond_2
    move-wide/from16 v15, p6

    :goto_2
    and-int/lit8 v2, v1, 0x40

    if-eqz v2, :cond_3

    invoke-static {v0, v3}, LMz;->c(LXB;I)J

    move-result-wide v2

    move-wide/from16 v17, v2

    goto :goto_3

    :cond_3
    move-wide/from16 v17, p8

    :goto_3
    invoke-static {v0, v4}, LMz;->c(LXB;I)J

    move-result-wide v19

    const/16 v2, 0x23

    invoke-static {v0, v2}, LMz;->c(LXB;I)J

    move-result-wide v2

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v2

    sget-object v7, LMz;->a:LD02;

    move-object v8, v0

    check-cast v8, LfC;

    invoke-virtual {v8, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LKz;

    move-wide/from16 p0, v5

    iget-wide v4, v8, LKz;->p:J

    invoke-static {v2, v3, v4, v5}, LyB2;->m(JJ)J

    move-result-wide v21

    and-int/lit16 v1, v1, 0x200

    const v2, 0x3df5c28f    # 0.12f

    const/16 v3, 0x12

    if-eqz v1, :cond_4

    invoke-static {v0, v3}, LMz;->c(LXB;I)J

    move-result-wide v4

    invoke-static {v2, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    move-object v1, v0

    check-cast v1, LfC;

    invoke-virtual {v1, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKz;

    iget-wide v2, v1, LKz;->p:J

    invoke-static {v4, v5, v2, v3}, LyB2;->m(JJ)J

    move-result-wide v1

    move-wide/from16 v23, v1

    const/16 v1, 0x12

    goto :goto_4

    :cond_4
    move-wide/from16 v23, p10

    move v1, v3

    :goto_4
    invoke-static {v0, v1}, LMz;->c(LXB;I)J

    move-result-wide v2

    const v4, 0x3ec28f5c    # 0.38f

    invoke-static {v4, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v2

    move-object v5, v0

    check-cast v5, LfC;

    invoke-virtual {v5, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LKz;

    iget-wide v5, v5, LKz;->p:J

    invoke-static {v2, v3, v5, v6}, LyB2;->m(JJ)J

    move-result-wide v27

    invoke-static {v0, v1}, LMz;->c(LXB;I)J

    move-result-wide v2

    invoke-static {v4, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v1

    move-object v3, v0

    check-cast v3, LfC;

    invoke-virtual {v3, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LKz;

    iget-wide v5, v3, LKz;->p:J

    invoke-static {v1, v2, v5, v6}, LyB2;->m(JJ)J

    move-result-wide v29

    const/16 v1, 0x27

    invoke-static {v0, v1}, LMz;->c(LXB;I)J

    move-result-wide v2

    const v1, 0x3df5c28f    # 0.12f

    invoke-static {v1, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v2

    move-object v5, v0

    check-cast v5, LfC;

    invoke-virtual {v5, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LKz;

    iget-wide v5, v5, LKz;->p:J

    invoke-static {v2, v3, v5, v6}, LyB2;->m(JJ)J

    move-result-wide v31

    const/16 v2, 0x12

    invoke-static {v0, v2}, LMz;->c(LXB;I)J

    move-result-wide v2

    invoke-static {v1, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v1

    move-object v3, v0

    check-cast v3, LfC;

    invoke-virtual {v3, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LKz;

    iget-wide v5, v3, LKz;->p:J

    invoke-static {v1, v2, v5, v6}, LyB2;->m(JJ)J

    move-result-wide v33

    const/16 v1, 0x27

    invoke-static {v0, v1}, LMz;->c(LXB;I)J

    move-result-wide v1

    invoke-static {v4, v1, v2}, Lzz;->b(FJ)J

    move-result-wide v1

    check-cast v0, LfC;

    invoke-virtual {v0, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    iget-wide v3, v0, LKz;->p:J

    invoke-static {v1, v2, v3, v4}, LyB2;->m(JJ)J

    move-result-wide v35

    new-instance v4, Lk42;

    move-wide/from16 v25, v9

    move-wide/from16 v5, p0

    move-wide/from16 v7, p2

    invoke-direct/range {v4 .. v36}, Lk42;-><init>(JJJJJJJJJJJJJJJJ)V

    return-object v4
.end method

.method public static varargs p([Lkotlin/jvm/functions/Function1;)LNA;
    .locals 2

    array-length v0, p0

    if-lez v0, :cond_0

    new-instance v0, LNA;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LNA;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed requirement."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    if-nez p0, :cond_1

    const/4 p0, -0x1

    return p0

    :cond_1
    if-nez p1, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    invoke-interface {p0, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public static final r(LUd;LUd;)LUd;
    .locals 3

    const-string v0, "first"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "second"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    invoke-interface {p1}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p0

    :cond_1
    new-instance v0, LWd;

    const/4 v1, 0x2

    new-array v1, v1, [LUd;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-direct {v0, v1}, LWd;-><init>([LUd;)V

    return-object v0
.end method

.method public static final s(Ly90;I)Laa;
    .locals 7

    sget-object v0, Ltv;->R8:Lsv;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v0, Lsv;->b:I

    if-ge p1, v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, p1

    :goto_0
    sub-int/2addr v0, p1

    instance-of v1, p0, Lwv;

    if-eqz v1, :cond_5

    move-object v1, p0

    check-cast v1, Lwv;

    invoke-virtual {v1}, Lwv;->g()Ly90;

    move-result-object v2

    iget-object v3, v1, Lwv;->c:Lcr;

    if-eqz v2, :cond_5

    new-instance p0, Laa;

    iget v4, v1, Lwv;->b:I

    const/4 v5, -0x3

    if-eq v4, v5, :cond_1

    const/4 v5, -0x2

    if-eq v4, v5, :cond_1

    if-eqz v4, :cond_1

    move v0, v4

    goto :goto_1

    :cond_1
    sget-object v5, Lcr;->a:Lcr;

    const/4 v6, 0x0

    if-ne v3, v5, :cond_3

    if-nez v4, :cond_4

    :cond_2
    move v0, v6

    goto :goto_1

    :cond_3
    if-nez p1, :cond_2

    const/4 v0, 0x1

    :cond_4
    :goto_1
    iget-object p1, v1, Lwv;->a:LHG;

    invoke-direct {p0, v0, v3, p1, v2}, Laa;-><init>(ILcr;LHG;Ly90;)V

    return-object p0

    :cond_5
    new-instance p1, Laa;

    sget-object v1, Lcr;->a:Lcr;

    sget-object v2, Lp00;->a:Lp00;

    invoke-direct {p1, v0, v1, v2, p0}, Laa;-><init>(ILcr;LHG;Ly90;)V

    return-object p1
.end method

.method public static t(Lcom/bumptech/glide/a;Ljava/util/ArrayList;)LfG1;
    .locals 38

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/bumptech/glide/a;->a:LJo;

    iget-object v2, v0, Lcom/bumptech/glide/a;->d:LtK0;

    iget-object v0, v0, Lcom/bumptech/glide/a;->c:Lvh0;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    iget-object v0, v0, Lvh0;->h:LAh0;

    new-instance v4, LfG1;

    invoke-direct {v4}, LfG1;-><init>()V

    const-class v5, LDZ1;

    const-string v6, "BitmapDrawable"

    const-class v7, Ljava/lang/String;

    const-string v8, "legacy_append"

    const-class v9, Ltg0;

    const-string v10, "Animation"

    const-class v11, [B

    const-class v12, Ljava/lang/Integer;

    const-class v13, Landroid/graphics/drawable/BitmapDrawable;

    const-string v14, "Bitmap"

    const-class v15, Ljava/io/File;

    move-object/from16 p0, v11

    const-class v11, Landroid/os/ParcelFileDescriptor;

    move-object/from16 v16, v7

    const-class v7, Landroid/content/res/AssetFileDescriptor;

    move-object/from16 v17, v12

    const-class v12, Ljava/nio/ByteBuffer;

    move-object/from16 v18, v15

    const-class v15, Landroid/graphics/drawable/Drawable;

    move-object/from16 v19, v8

    const-class v8, Landroid/graphics/Bitmap;

    move-object/from16 v20, v5

    const-class v5, Landroid/net/Uri;

    move-object/from16 v21, v5

    const-class v5, Ljava/io/InputStream;

    move-object/from16 v22, v9

    new-instance v9, LFO;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    move-object/from16 v23, v6

    iget-object v6, v4, LfG1;->g:LWC;

    monitor-enter v6

    move-object/from16 v24, v13

    :try_start_0
    iget-object v13, v6, LWC;->a:Ljava/util/ArrayList;

    invoke-virtual {v13, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v6

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    new-instance v9, Le30;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iget-object v13, v4, LfG1;->g:LWC;

    monitor-enter v13

    move-object/from16 v25, v7

    :try_start_1
    iget-object v7, v13, LWC;->a:Ljava/util/ArrayList;

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v13

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v4}, LfG1;->e()Ljava/util/ArrayList;

    move-result-object v9

    new-instance v13, Lds;

    invoke-direct {v13, v3, v9, v1, v2}, Lds;-><init>(Landroid/content/Context;Ljava/util/ArrayList;LJo;LtK0;)V

    move-object/from16 v26, v13

    new-instance v13, LPm2;

    move-object/from16 v27, v7

    new-instance v7, Le91;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    invoke-direct {v13, v1, v7}, LPm2;-><init>(LJo;LNm2;)V

    new-instance v7, LEV;

    move-object/from16 v28, v13

    invoke-virtual {v4}, LfG1;->e()Ljava/util/ArrayList;

    move-result-object v13

    move-object/from16 v29, v11

    invoke-virtual/range {v27 .. v27}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v11

    invoke-direct {v7, v13, v11, v1, v2}, LEV;-><init>(Ljava/util/ArrayList;Landroid/util/DisplayMetrics;LJo;LtK0;)V

    const/16 v11, 0x1c

    if-lt v6, v11, :cond_0

    const-class v13, Lrh0;

    iget-object v11, v0, LAh0;->a:Ljava/util/Map;

    invoke-interface {v11, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_0

    new-instance v11, Lbs;

    const/4 v13, 0x1

    invoke-direct {v11, v13}, Lbs;-><init>(I)V

    new-instance v13, Lbs;

    move-object/from16 v31, v11

    const/4 v11, 0x0

    invoke-direct {v13, v11}, Lbs;-><init>(I)V

    move-object/from16 v11, v31

    :goto_0
    move-object/from16 v30, v0

    const/16 v0, 0x1c

    goto :goto_1

    :cond_0
    new-instance v13, Las;

    const/4 v11, 0x0

    invoke-direct {v13, v7, v11}, Las;-><init>(LEV;I)V

    new-instance v11, Luo;

    move-object/from16 v31, v13

    const/4 v13, 0x2

    invoke-direct {v11, v13, v7, v2}, Luo;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v13, v31

    goto :goto_0

    :goto_1
    if-lt v6, v0, :cond_1

    new-instance v0, LAc;

    move/from16 v31, v6

    new-instance v6, LHw0;

    move-object/from16 v32, v1

    const/4 v1, 0x3

    invoke-direct {v6, v1, v9, v2}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 v1, 0x1

    invoke-direct {v0, v6, v1}, LAc;-><init>(LHw0;I)V

    invoke-virtual {v4, v10, v5, v15, v0}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v0, LAc;

    new-instance v1, LHw0;

    const/4 v6, 0x3

    invoke-direct {v1, v6, v9, v2}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 v6, 0x0

    invoke-direct {v0, v1, v6}, LAc;-><init>(LHw0;I)V

    invoke-virtual {v4, v10, v12, v15, v0}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    goto :goto_2

    :cond_1
    move-object/from16 v32, v1

    move/from16 v31, v6

    :goto_2
    new-instance v0, LQH1;

    invoke-direct {v0, v3}, LQH1;-><init>(Landroid/content/Context;)V

    new-instance v1, Lvo;

    invoke-direct {v1, v2}, Lvo;-><init>(LtK0;)V

    new-instance v6, Ldm;

    move-object/from16 v33, v3

    const/4 v3, 0x1

    invoke-direct {v6, v3}, Ldm;-><init>(I)V

    new-instance v3, LeZ;

    move-object/from16 v34, v6

    const/16 v6, 0x19

    invoke-direct {v3, v6}, LeZ;-><init>(I)V

    invoke-virtual/range {v33 .. v33}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v6

    move-object/from16 v35, v3

    new-instance v3, LeZ;

    move-object/from16 v36, v6

    const/16 v6, 0xe

    invoke-direct {v3, v6}, LeZ;-><init>(I)V

    invoke-virtual {v4, v12, v3}, LfG1;->a(Ljava/lang/Class;LJ00;)V

    new-instance v3, LzX1;

    invoke-direct {v3, v2}, LzX1;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v4, v5, v3}, LfG1;->a(Ljava/lang/Class;LJ00;)V

    invoke-virtual {v4, v14, v12, v8, v13}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    invoke-virtual {v4, v14, v5, v8, v11}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    const-string v3, "robolectric"

    sget-object v6, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    new-instance v3, Las;

    move-object/from16 v37, v6

    const/4 v6, 0x1

    invoke-direct {v3, v7, v6}, Las;-><init>(LEV;I)V

    move-object/from16 v6, v29

    invoke-virtual {v4, v14, v6, v8, v3}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    goto :goto_3

    :cond_2
    move-object/from16 v37, v6

    move-object/from16 v6, v29

    :goto_3
    new-instance v3, LPm2;

    new-instance v7, Lyj1;

    move-object/from16 v29, v0

    const/16 v0, 0x9

    invoke-direct {v7, v0}, Lyj1;-><init>(I)V

    move-object/from16 v0, v32

    invoke-direct {v3, v0, v7}, LPm2;-><init>(LJo;LNm2;)V

    move-object/from16 v7, v25

    invoke-virtual {v4, v14, v7, v8, v3}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    move-object/from16 v3, v28

    invoke-virtual {v4, v14, v6, v8, v3}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    sget-object v7, LW81;->l:LW81;

    invoke-virtual {v4, v8, v8, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    move-object/from16 v28, v15

    new-instance v15, LU60;

    move-object/from16 v32, v7

    const/4 v7, 0x1

    invoke-direct {v15, v7}, LU60;-><init>(I)V

    invoke-virtual {v4, v14, v8, v8, v15}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    invoke-virtual {v4, v8, v1}, LfG1;->b(Ljava/lang/Class;LSH1;)V

    new-instance v7, Luo;

    move-object/from16 v15, v27

    invoke-direct {v7, v15, v13}, Luo;-><init>(Landroid/content/res/Resources;LNH1;)V

    move-object/from16 v13, v23

    move-object/from16 v23, v8

    move-object/from16 v8, v24

    invoke-virtual {v4, v13, v12, v8, v7}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v7, Luo;

    invoke-direct {v7, v15, v11}, Luo;-><init>(Landroid/content/res/Resources;LNH1;)V

    invoke-virtual {v4, v13, v5, v8, v7}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v7, Luo;

    invoke-direct {v7, v15, v3}, Luo;-><init>(Landroid/content/res/Resources;LNH1;)V

    invoke-virtual {v4, v13, v6, v8, v7}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v3, LHw0;

    const/4 v7, 0x6

    invoke-direct {v3, v7, v0, v1}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v8, v3}, LfG1;->b(Ljava/lang/Class;LSH1;)V

    new-instance v1, Lc12;

    move-object/from16 v3, v26

    invoke-direct {v1, v9, v3, v2}, Lc12;-><init>(Ljava/util/ArrayList;Lds;LtK0;)V

    move-object/from16 v7, v22

    invoke-virtual {v4, v10, v5, v7, v1}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    invoke-virtual {v4, v10, v12, v7, v3}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v1, LyV0;

    const/16 v3, 0x19

    invoke-direct {v1, v3}, LyV0;-><init>(I)V

    invoke-virtual {v4, v7, v1}, LfG1;->b(Ljava/lang/Class;LSH1;)V

    move-object/from16 v1, v20

    move-object/from16 v3, v32

    invoke-virtual {v4, v1, v1, v3}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v9, LAo;

    invoke-direct {v9, v0}, LAo;-><init>(LJo;)V

    move-object/from16 v10, v23

    invoke-virtual {v4, v14, v1, v10, v9}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    move-object/from16 v1, v19

    move-object/from16 v11, v21

    move-object/from16 v9, v28

    move-object/from16 v13, v29

    invoke-virtual {v4, v1, v11, v9, v13}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v14, Luo;

    const/4 v7, 0x1

    invoke-direct {v14, v7, v13, v0}, Luo;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v1, v11, v10, v14}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v7, Les;

    const/4 v13, 0x0

    invoke-direct {v7, v13}, Les;-><init>(I)V

    invoke-virtual {v4, v7}, LfG1;->h(LHJ;)V

    new-instance v7, LyV0;

    const/16 v13, 0xe

    invoke-direct {v7, v13}, LyV0;-><init>(I)V

    move-object/from16 v13, v18

    invoke-virtual {v4, v13, v12, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v7, La70;

    new-instance v14, LwN;

    move-object/from16 v32, v0

    const/16 v0, 0x18

    invoke-direct {v14, v0}, LwN;-><init>(I)V

    const/4 v0, 0x6

    invoke-direct {v7, v14, v0}, LA;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v13, v5, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, LU60;

    const/4 v7, 0x0

    invoke-direct {v0, v7}, LU60;-><init>(I)V

    invoke-virtual {v4, v1, v13, v13, v0}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v0, La70;

    new-instance v7, Lbz2;

    const/16 v14, 0x17

    invoke-direct {v7, v14}, Lbz2;-><init>(I)V

    const/4 v14, 0x6

    invoke-direct {v0, v7, v14}, LA;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v13, v6, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v13, v13, v3}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, LNw0;

    invoke-direct {v0, v2}, LNw0;-><init>(LtK0;)V

    invoke-virtual {v4, v0}, LfG1;->h(LHJ;)V

    const-string v0, "robolectric"

    move-object/from16 v2, v37

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    new-instance v0, Les;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, Les;-><init>(I)V

    invoke-virtual {v4, v0}, LfG1;->h(LHJ;)V

    :cond_3
    new-instance v0, Lfz2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v2, v33

    iput-object v2, v0, Lfz2;->a:Landroid/content/Context;

    new-instance v7, LDz2;

    const/4 v14, 0x2

    invoke-direct {v7, v2, v14}, LDz2;-><init>(Landroid/content/Context;I)V

    new-instance v14, LB9;

    move-object/from16 v24, v8

    const/4 v8, 0x1

    invoke-direct {v14, v2, v8}, LB9;-><init>(Landroid/content/Context;I)V

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v4, v8, v5, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    move-object/from16 v23, v10

    move-object/from16 v10, v17

    invoke-virtual {v4, v10, v5, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    move-object/from16 v0, v25

    invoke-virtual {v4, v8, v0, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v10, v0, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v8, v9, v14}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v10, v9, v14}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v7, LB9;

    const/4 v14, 0x3

    invoke-direct {v7, v2, v14}, LB9;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v4, v11, v5, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v7, LDz2;

    invoke-direct {v7, v2, v14}, LDz2;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v4, v11, v0, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v7, Lty2;

    invoke-direct {v7, v15}, Lty2;-><init>(Ljava/lang/Object;)V

    new-instance v14, Lsr2;

    move-object/from16 v19, v1

    const/16 v1, 0x1c

    invoke-direct {v14, v15, v1}, Lsr2;-><init>(Ljava/lang/Object;I)V

    new-instance v1, LOw2;

    invoke-direct {v1, v15}, LOw2;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v4, v10, v11, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v8, v11, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v10, v0, v14}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v8, v0, v14}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v10, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v8, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LxZ1;

    const/16 v7, 0xc

    invoke-direct {v1, v7}, LxZ1;-><init>(I)V

    move-object/from16 v7, v16

    invoke-virtual {v4, v7, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LxZ1;

    const/16 v8, 0xc

    invoke-direct {v1, v8}, LxZ1;-><init>(I)V

    invoke-virtual {v4, v11, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, Lyj1;

    const/4 v8, 0x6

    invoke-direct {v1, v8}, Lyj1;-><init>(I)V

    invoke-virtual {v4, v7, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LZi1;

    invoke-direct {v1, v8}, LZi1;-><init>(I)V

    invoke-virtual {v4, v7, v6, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LTh1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v4, v7, v0, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LT41;

    invoke-virtual {v2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v7

    const/4 v8, 0x5

    invoke-direct {v1, v7, v8}, LT41;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v11, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LO5;

    invoke-virtual {v2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v7

    const/4 v8, 0x6

    invoke-direct {v1, v7, v8}, LO5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v11, v0, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, Liw;

    invoke-direct {v1, v2}, Liw;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, v11, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, Lqy0;

    invoke-direct {v1, v2}, Lqy0;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, v11, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    const/16 v1, 0x1d

    move/from16 v7, v31

    if-lt v7, v1, :cond_4

    new-instance v1, LHv1;

    invoke-direct {v1, v2, v5}, LJ2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v11, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v1, LHv1;

    invoke-direct {v1, v2, v6}, LJ2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v11, v6, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    :cond_4
    const-class v1, Luh0;

    move-object/from16 v7, v30

    iget-object v7, v7, LAh0;->a:Ljava/util/Map;

    invoke-interface {v7, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    new-instance v7, LAk2;

    const/4 v8, 0x2

    move-object/from16 v10, v36

    invoke-direct {v7, v10, v1, v8}, LAk2;-><init>(Landroid/content/ContentResolver;ZI)V

    invoke-virtual {v4, v11, v5, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v7, LAk2;

    const/4 v8, 0x1

    invoke-direct {v7, v10, v1, v8}, LAk2;-><init>(Landroid/content/ContentResolver;ZI)V

    invoke-virtual {v4, v11, v6, v7}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v6, LAk2;

    const/4 v7, 0x0

    invoke-direct {v6, v10, v1, v7}, LAk2;-><init>(Landroid/content/ContentResolver;ZI)V

    invoke-virtual {v4, v11, v0, v6}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, Lwg1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v4, v11, v5, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    const-class v0, Ljava/net/URL;

    new-instance v1, Ltd1;

    const/16 v6, 0x9

    invoke-direct {v1, v6}, Ltd1;-><init>(I)V

    invoke-virtual {v4, v0, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, LxZ1;

    const/16 v1, 0x16

    invoke-direct {v0, v2, v1}, LxZ1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v11, v13, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    const-class v0, LCh0;

    new-instance v1, LQ71;

    const/16 v2, 0x10

    invoke-direct {v1, v2}, LQ71;-><init>(I)V

    invoke-virtual {v4, v0, v5, v1}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, LTA1;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    move-object/from16 v1, p0

    invoke-virtual {v4, v1, v12, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, LwN;

    const/16 v2, 0xe

    invoke-direct {v0, v2}, LwN;-><init>(I)V

    invoke-virtual {v4, v1, v5, v0}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v11, v11, v3}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    invoke-virtual {v4, v9, v9, v3}, LfG1;->c(Ljava/lang/Class;Ljava/lang/Class;LW01;)V

    new-instance v0, LU60;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, LU60;-><init>(I)V

    move-object/from16 v2, v19

    invoke-virtual {v4, v2, v9, v9, v0}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v0, LK71;

    const/4 v2, 0x7

    invoke-direct {v0, v15, v2}, LK71;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v10, v23

    move-object/from16 v8, v24

    invoke-virtual {v4, v10, v8, v0}, LfG1;->i(Ljava/lang/Class;Ljava/lang/Class;LZH1;)V

    move-object/from16 v0, v34

    invoke-virtual {v4, v10, v1, v0}, LfG1;->i(Ljava/lang/Class;Ljava/lang/Class;LZH1;)V

    new-instance v2, LjU;

    const/4 v3, 0x1

    move-object/from16 v5, v32

    move-object/from16 v6, v35

    invoke-direct {v2, v5, v0, v6, v3}, LjU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v4, v9, v1, v2}, LfG1;->i(Ljava/lang/Class;Ljava/lang/Class;LZH1;)V

    move-object/from16 v7, v22

    invoke-virtual {v4, v7, v1, v6}, LfG1;->i(Ljava/lang/Class;Ljava/lang/Class;LZH1;)V

    new-instance v0, LPm2;

    new-instance v1, LTk1;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, LTk1;-><init>(I)V

    invoke-direct {v0, v5, v1}, LPm2;-><init>(LJo;LNm2;)V

    const-class v1, Ljava/nio/ByteBuffer;

    const-string v2, "legacy_append"

    invoke-virtual {v4, v2, v1, v10, v0}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    new-instance v1, Luo;

    invoke-direct {v1, v15, v0}, Luo;-><init>(Landroid/content/res/Resources;LNH1;)V

    const-class v0, Ljava/nio/ByteBuffer;

    const-string v2, "legacy_append"

    invoke-virtual {v4, v2, v0, v8, v1}, LfG1;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;LNH1;)V

    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_5

    return-object v4

    :cond_5
    invoke-static {v0}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object v0

    throw v0

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method

.method public static u(FFFFFF)V
    .locals 7

    invoke-static {}, LHP;->P()V

    sput p4, LHP;->t:F

    sput p5, LHP;->u:F

    sget-object v0, LHP;->r:Landroid/graphics/Path;

    sget v1, LHP;->n:F

    move v2, v1

    mul-float v1, p0, v2

    move v3, v2

    mul-float v2, p1, v3

    move v4, v3

    mul-float v3, p2, v4

    move v5, v4

    mul-float v4, p3, v5

    move v6, v5

    mul-float v5, p4, v6

    mul-float/2addr v6, p5

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    sget-object v0, LHP;->s:Ljava/util/ArrayList;

    new-instance v1, Lom1;

    new-instance v2, LHp1;

    float-to-double v3, p0

    float-to-double p0, p1

    invoke-direct {v2, v3, v4, p0, p1}, LHp1;-><init>(DD)V

    new-instance p0, LHp1;

    float-to-double p1, p2

    float-to-double v3, p3

    invoke-direct {p0, p1, p2, v3, v4}, LHp1;-><init>(DD)V

    new-instance p1, LHp1;

    float-to-double p2, p4

    float-to-double p4, p5

    invoke-direct {p1, p2, p3, p4, p5}, LHp1;-><init>(DD)V

    filled-new-array {v2, p0, p1}, [LHp1;

    move-result-object p0

    const/4 p1, 0x1

    invoke-direct {v1, p1, p0}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static final v(LIW;Lri0;)V
    .locals 18

    move-object/from16 v0, p1

    invoke-interface/range {p0 .. p0}, LIW;->h0()LHS;

    move-result-object v1

    invoke-virtual {v1}, LHS;->B()Ltu;

    move-result-object v1

    invoke-interface/range {p0 .. p0}, LIW;->h0()LHS;

    move-result-object v2

    iget-object v2, v2, LHS;->b:Ljava/lang/Object;

    check-cast v2, Lri0;

    iget-object v3, v0, Lri0;->a:Lti0;

    iget-boolean v4, v0, Lri0;->s:Z

    if-eqz v4, :cond_0

    goto/16 :goto_9

    :cond_0
    invoke-virtual {v0}, Lri0;->a()V

    invoke-interface {v3}, Lti0;->i()Z

    move-result v4

    if-nez v4, :cond_1

    :try_start_0
    iget-object v4, v0, Lri0;->a:Lti0;

    iget-object v5, v0, Lri0;->b:LcR;

    iget-object v6, v0, Lri0;->c:LbJ0;

    iget-object v7, v0, Lri0;->e:Lt7;

    invoke-interface {v4, v5, v6, v0, v7}, Lti0;->s(LcR;LbJ0;Lri0;Lt7;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_1
    invoke-interface {v3}, Lti0;->L()F

    move-result v4

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    const/4 v5, 0x1

    if-lez v4, :cond_2

    move v4, v5

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_3

    invoke-interface {v1}, Ltu;->j()V

    :cond_3
    invoke-static {v1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object v7

    invoke-virtual {v7}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v13

    if-nez v13, :cond_7

    iget-wide v8, v0, Lri0;->t:J

    const/16 v10, 0x20

    shr-long v11, v8, v10

    long-to-int v11, v11

    int-to-float v11, v11

    const-wide v14, 0xffffffffL

    and-long/2addr v8, v14

    long-to-int v8, v8

    int-to-float v9, v8

    move-object v8, v7

    iget-wide v6, v0, Lri0;->u:J

    move-wide/from16 v16, v14

    shr-long v14, v6, v10

    long-to-int v10, v14

    int-to-float v10, v10

    add-float/2addr v10, v11

    and-long v6, v6, v16

    long-to-int v6, v6

    int-to-float v6, v6

    add-float/2addr v6, v9

    invoke-interface {v3}, Lti0;->a()F

    move-result v7

    invoke-interface {v3}, Lti0;->f()LDz;

    move-result-object v12

    invoke-interface {v3}, Lti0;->x()I

    move-result v14

    const/high16 v15, 0x3f800000    # 1.0f

    cmpg-float v15, v7, v15

    if-ltz v15, :cond_5

    const/4 v15, 0x3

    if-ne v14, v15, :cond_5

    if-nez v12, :cond_5

    invoke-interface {v3}, Lti0;->e()I

    move-result v15

    if-ne v15, v5, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v8}, Landroid/graphics/Canvas;->save()I

    move-object v7, v8

    move v8, v11

    goto :goto_2

    :cond_5
    :goto_1
    iget-object v15, v0, Lri0;->p:Laa;

    if-nez v15, :cond_6

    invoke-static {}, LH02;->e()Laa;

    move-result-object v15

    iput-object v15, v0, Lri0;->p:Laa;

    :cond_6
    invoke-virtual {v15, v7}, Laa;->e(F)V

    invoke-virtual {v15, v14}, Laa;->f(I)V

    invoke-virtual {v15, v12}, Laa;->h(LDz;)V

    iget-object v7, v15, Laa;->b:Ljava/lang/Object;

    move-object v12, v7

    check-cast v12, Landroid/graphics/Paint;

    move-object v7, v8

    move v8, v11

    move v11, v6

    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    :goto_2
    invoke-virtual {v7, v8, v9}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-interface {v3}, Lti0;->u()Landroid/graphics/Matrix;

    move-result-object v6

    invoke-virtual {v7, v6}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    :cond_7
    if-nez v13, :cond_8

    iget-boolean v6, v0, Lri0;->w:Z

    if-eqz v6, :cond_8

    move v6, v5

    goto :goto_3

    :cond_8
    const/4 v6, 0x0

    :goto_3
    if-eqz v6, :cond_d

    invoke-interface {v1}, Ltu;->n()V

    invoke-virtual {v0}, Lri0;->d()Lvh1;

    move-result-object v8

    instance-of v9, v8, Lth1;

    if-eqz v9, :cond_9

    check-cast v8, Lth1;

    iget-object v8, v8, Lth1;->a:LiE1;

    invoke-static {v1, v8}, Ltu;->s(Ltu;LiE1;)V

    goto :goto_5

    :cond_9
    instance-of v9, v8, Luh1;

    if-eqz v9, :cond_b

    iget-object v9, v0, Lri0;->m:Lia;

    if-eqz v9, :cond_a

    iget-object v10, v9, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {v10}, Landroid/graphics/Path;->rewind()V

    goto :goto_4

    :cond_a
    invoke-static {}, Lka;->a()Lia;

    move-result-object v9

    iput-object v9, v0, Lri0;->m:Lia;

    :goto_4
    check-cast v8, Luh1;

    iget-object v8, v8, Luh1;->a:LMJ1;

    invoke-static {v9, v8}, Lkm1;->c(Lkm1;LMJ1;)V

    invoke-interface {v1, v9}, Ltu;->b(Lkm1;)V

    goto :goto_5

    :cond_b
    instance-of v9, v8, Lsh1;

    if-eqz v9, :cond_c

    check-cast v8, Lsh1;

    iget-object v8, v8, Lsh1;->a:Lkm1;

    invoke-interface {v1, v8}, Ltu;->b(Lkm1;)V

    goto :goto_5

    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_d
    :goto_5
    if-eqz v2, :cond_13

    iget-object v2, v2, Lri0;->r:Lsc;

    iget-boolean v8, v2, Lsc;->a:Z

    if-nez v8, :cond_e

    const-string v8, "Only add dependencies during a tracking"

    invoke-static {v8}, Lrw0;->a(Ljava/lang/String;)V

    :cond_e
    iget-object v8, v2, Lsc;->d:Ljava/lang/Object;

    check-cast v8, LP31;

    const/4 v9, 0x0

    if-eqz v8, :cond_f

    invoke-virtual {v8, v0}, LP31;->a(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_f
    iget-object v8, v2, Lsc;->b:Ljava/lang/Object;

    check-cast v8, Lri0;

    if-eqz v8, :cond_10

    sget-object v8, LYL1;->a:LP31;

    new-instance v8, LP31;

    invoke-direct {v8}, LP31;-><init>()V

    iget-object v10, v2, Lsc;->b:Ljava/lang/Object;

    check-cast v10, Lri0;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v8, v10}, LP31;->a(Ljava/lang/Object;)Z

    invoke-virtual {v8, v0}, LP31;->a(Ljava/lang/Object;)Z

    iput-object v8, v2, Lsc;->d:Ljava/lang/Object;

    iput-object v9, v2, Lsc;->b:Ljava/lang/Object;

    goto :goto_6

    :cond_10
    iput-object v0, v2, Lsc;->b:Ljava/lang/Object;

    :goto_6
    iget-object v8, v2, Lsc;->e:Ljava/lang/Object;

    check-cast v8, LP31;

    if-eqz v8, :cond_11

    invoke-virtual {v8, v0}, LP31;->l(Ljava/lang/Object;)Z

    move-result v2

    xor-int/2addr v2, v5

    goto :goto_7

    :cond_11
    iget-object v8, v2, Lsc;->c:Ljava/lang/Object;

    check-cast v8, Lri0;

    if-eq v8, v0, :cond_12

    move v2, v5

    goto :goto_7

    :cond_12
    iput-object v9, v2, Lsc;->c:Ljava/lang/Object;

    const/4 v2, 0x0

    :goto_7
    if-eqz v2, :cond_13

    iget v2, v0, Lri0;->q:I

    add-int/2addr v2, v5

    iput v2, v0, Lri0;->q:I

    :cond_13
    invoke-static {v1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v2

    if-nez v2, :cond_15

    iget-object v2, v0, Lri0;->o:Lvu;

    if-nez v2, :cond_14

    new-instance v2, Lvu;

    invoke-direct {v2}, Lvu;-><init>()V

    iput-object v2, v0, Lri0;->o:Lvu;

    :cond_14
    iget-object v3, v2, Lvu;->b:LHS;

    iget-object v5, v0, Lri0;->b:LcR;

    iget-object v8, v0, Lri0;->c:LbJ0;

    iget-wide v9, v0, Lri0;->u:J

    invoke-static {v9, v10}, LH02;->c0(J)J

    move-result-wide v9

    iget-object v11, v3, LHS;->c:Ljava/lang/Object;

    check-cast v11, Lvu;

    iget-object v11, v11, Lvu;->a:Luu;

    iget-object v12, v11, Luu;->a:LcR;

    iget-object v11, v11, Luu;->b:LbJ0;

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v14

    move/from16 p0, v6

    move-object v15, v7

    invoke-virtual {v3}, LHS;->G()J

    move-result-wide v6

    move/from16 v16, v4

    iget-object v4, v3, LHS;->b:Ljava/lang/Object;

    check-cast v4, Lri0;

    invoke-virtual {v3, v5}, LHS;->T(LcR;)V

    invoke-virtual {v3, v8}, LHS;->U(LbJ0;)V

    invoke-virtual {v3, v1}, LHS;->S(Ltu;)V

    invoke-virtual {v3, v9, v10}, LHS;->V(J)V

    iput-object v0, v3, LHS;->b:Ljava/lang/Object;

    invoke-interface {v1}, Ltu;->n()V

    :try_start_1
    invoke-virtual {v0, v2}, Lri0;->c(LIW;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-interface {v1}, Ltu;->h()V

    invoke-virtual {v3, v12}, LHS;->T(LcR;)V

    invoke-virtual {v3, v11}, LHS;->U(LbJ0;)V

    invoke-virtual {v3, v14}, LHS;->S(Ltu;)V

    invoke-virtual {v3, v6, v7}, LHS;->V(J)V

    iput-object v4, v3, LHS;->b:Ljava/lang/Object;

    goto :goto_8

    :catchall_1
    move-exception v0

    invoke-interface {v1}, Ltu;->h()V

    invoke-virtual {v3, v12}, LHS;->T(LcR;)V

    invoke-virtual {v3, v11}, LHS;->U(LbJ0;)V

    invoke-virtual {v3, v14}, LHS;->S(Ltu;)V

    invoke-virtual {v3, v6, v7}, LHS;->V(J)V

    iput-object v4, v3, LHS;->b:Ljava/lang/Object;

    throw v0

    :cond_15
    move/from16 v16, v4

    move/from16 p0, v6

    move-object v15, v7

    invoke-interface {v3, v1}, Lti0;->C(Ltu;)V

    :goto_8
    if-eqz p0, :cond_16

    invoke-interface {v1}, Ltu;->h()V

    :cond_16
    if-eqz v16, :cond_17

    invoke-interface {v1}, Ltu;->o()V

    :cond_17
    if-nez v13, :cond_18

    invoke-virtual {v15}, Landroid/graphics/Canvas;->restore()V

    :cond_18
    :goto_9
    return-void
.end method

.method public static w(Ljava/lang/Object;Ljava/lang/Object;)Z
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

.method public static final x(LiX0;)Ljava/lang/Object;
    .locals 2

    invoke-interface {p0}, LSy0;->t()Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, LiJ0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, LiJ0;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_1

    iget-object p0, p0, LiJ0;->a:Ljava/lang/Object;

    return-object p0

    :cond_1
    return-object v1
.end method

.method public static final y(Landroidx/appcompat/app/AppCompatActivity;)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-static {v1}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final z(Ljava/lang/Object;)LcP1;
    .locals 1

    sget-object v0, LsC2;->b:LpV;

    if-eq p0, v0, :cond_0

    check-cast p0, LcP1;

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Does not contain segment"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public abstract h(IILbJ0;)I
.end method

.method public abstract k()V
.end method
