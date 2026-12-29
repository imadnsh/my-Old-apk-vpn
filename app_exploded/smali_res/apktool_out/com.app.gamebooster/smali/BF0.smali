.class public final LBF0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzF0;


# static fields
.field public static final synthetic e:[LqF0;


# instance fields
.field public final a:LtI0;

.field public final b:LHF1;

.field public final c:LHF1;

.field public final d:LHF1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LFt1;

    const-class v1, LBF0;

    const-string v2, "classifier"

    const-string v3, "getClassifier()Lkotlin/reflect/KClassifier;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "arguments"

    const-string v5, "getArguments()Ljava/util/List;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LBF0;->e:[LqF0;

    return-void
.end method

.method public constructor <init>(LtI0;Lte0;)V
    .locals 2

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBF0;->a:LtI0;

    instance-of p1, p2, LHF1;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    move-object p1, p2

    check-cast p1, LHF1;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-nez p1, :cond_2

    if-eqz p2, :cond_1

    invoke-static {v0, p2}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :cond_2
    :goto_1
    iput-object p1, p0, LBF0;->b:LHF1;

    new-instance p1, LAF0;

    const/4 v1, 0x0

    invoke-direct {p1, p0, v1}, LAF0;-><init>(LBF0;I)V

    invoke-static {v0, p1}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p1

    iput-object p1, p0, LBF0;->c:LHF1;

    new-instance p1, Ln2;

    const/16 v1, 0xc

    invoke-direct {p1, v1, p0, p2}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, p1}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p1

    iput-object p1, p0, LBF0;->d:LHF1;

    return-void
.end method


# virtual methods
.method public final a(LtI0;)LkE0;
    .locals 3

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, Ldx;

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    check-cast v0, Ldx;

    invoke-static {v0}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {p1}, LtI0;->l0()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ltz;->l1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIg2;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LIg2;->b()LtI0;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1}, LBF0;->a(LtI0;)LkE0;

    move-result-object p1

    if-eqz p1, :cond_2

    new-instance v0, LfE0;

    invoke-static {p1}, LyB2;->w(LkE0;)LXD0;

    move-result-object p1

    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p1

    const/4 v1, 0x0

    invoke-static {p1, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-direct {v0, p1}, LfE0;-><init>(Ljava/lang/Class;)V

    return-object v0

    :cond_2
    new-instance p1, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot determine classifier for array element type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_0
    new-instance p1, LfE0;

    invoke-direct {p1, v0}, LfE0;-><init>(Ljava/lang/Class;)V

    return-object p1

    :cond_4
    invoke-static {p1}, LUg2;->e(LtI0;)Z

    move-result p1

    if-nez p1, :cond_6

    new-instance p1, LfE0;

    sget-object v1, LcF1;->b:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Class;

    if-nez v1, :cond_5

    goto :goto_1

    :cond_5
    move-object v0, v1

    :goto_1
    invoke-direct {p1, v0}, LfE0;-><init>(Ljava/lang/Class;)V

    return-object p1

    :cond_6
    new-instance p1, LfE0;

    invoke-direct {p1, v0}, LfE0;-><init>(Ljava/lang/Class;)V

    return-object p1

    :cond_7
    instance-of p1, v0, LEg2;

    if-eqz p1, :cond_8

    new-instance p1, LDF0;

    check-cast v0, LEg2;

    invoke-direct {p1, v2, v0}, LDF0;-><init>(LEF0;LEg2;)V

    return-object p1

    :cond_8
    instance-of p1, v0, Lag2;

    if-nez p1, :cond_9

    :goto_2
    return-object v2

    :cond_9
    new-instance p1, LA91;

    const-string v0, "An operation is not implemented: Type alias classifiers are not yet supported"

    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LBF0;->a:LtI0;

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LBF0;

    if-eqz v0, :cond_0

    check-cast p1, LBF0;

    iget-object v0, p1, LBF0;->a:LtI0;

    iget-object v1, p0, LBF0;->a:LtI0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LBF0;->f()LkE0;

    move-result-object v0

    invoke-virtual {p1}, LBF0;->f()LkE0;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LBF0;->j()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1}, LBF0;->j()Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final f()LkE0;
    .locals 2

    sget-object v0, LBF0;->e:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v0, p0, LBF0;->c:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LkE0;

    return-object v0
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LBF0;->a:LtI0;

    invoke-static {v0}, Lil2;->d(Lrd;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LBF0;->a:LtI0;

    invoke-virtual {v0}, LtI0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, LBF0;->f()LkE0;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, LBF0;->j()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final j()Ljava/util/List;
    .locals 2

    sget-object v0, LBF0;->e:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v0, p0, LBF0;->d:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    sget-object v0, LPF1;->a:LBR;

    iget-object v0, p0, LBF0;->a:LtI0;

    invoke-static {v0}, LPF1;->d(LtI0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
