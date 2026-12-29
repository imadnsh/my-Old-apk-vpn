.class public final LYE0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVE0;


# static fields
.field public static final synthetic e:[LqF0;


# instance fields
.field public final a:LWD0;

.field public final b:I

.field public final c:LUE0;

.field public final d:LHF1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LFt1;

    const-class v1, LYE0;

    const-string v2, "descriptor"

    const-string v3, "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "annotations"

    const-string v5, "getAnnotations()Ljava/util/List;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LYE0;->e:[LqF0;

    return-void
.end method

.method public constructor <init>(LWD0;ILUE0;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYE0;->a:LWD0;

    iput p2, p0, LYE0;->b:I

    iput-object p3, p0, LYE0;->c:LUE0;

    const/4 p1, 0x0

    invoke-static {p1, p4}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p2

    iput-object p2, p0, LYE0;->d:LHF1;

    new-instance p2, LWE0;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LWE0;-><init>(LYE0;I)V

    invoke-static {p1, p2}, LYI;->w(Lmt;Lte0;)LHF1;

    return-void
.end method


# virtual methods
.method public final a()Lsl1;
    .locals 2

    sget-object v0, LYE0;->e:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v0, p0, LYE0;->d:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsl1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LYE0;

    if-eqz v0, :cond_0

    check-cast p1, LYE0;

    iget-object v0, p1, LYE0;->a:LWD0;

    iget-object v1, p0, LYE0;->a:LWD0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, LYE0;->b:I

    iget p1, p1, LYE0;->b:I

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, LYE0;->a()Lsl1;

    move-result-object v0

    instance-of v1, v0, LMl2;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, LMl2;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, LMl2;->J0()Lkt;

    move-result-object v1

    invoke-interface {v1}, Lkt;->X()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    check-cast v0, LmM;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v1, v0, Lo41;->b:Z

    if-eqz v1, :cond_3

    :goto_1
    return-object v2

    :cond_3
    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LYE0;->a:LWD0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, LYE0;->b:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final k()LBF0;
    .locals 4

    new-instance v0, LBF0;

    invoke-virtual {p0}, LYE0;->a()Lsl1;

    move-result-object v1

    invoke-interface {v1}, LBl2;->getType()LtI0;

    move-result-object v1

    const-string v2, "getType(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LWE0;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LWE0;-><init>(LYE0;I)V

    invoke-direct {v0, v1, v2}, LBF0;-><init>(LtI0;Lte0;)V

    return-object v0
.end method

.method public final m()Z
    .locals 2

    invoke-virtual {p0}, LYE0;->a()Lsl1;

    move-result-object v0

    instance-of v1, v0, LMl2;

    if-eqz v1, :cond_0

    check-cast v0, LMl2;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {v0}, LIR;->a(LMl2;)Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final n()Z
    .locals 2

    invoke-virtual {p0}, LYE0;->a()Lsl1;

    move-result-object v0

    instance-of v1, v0, LMl2;

    if-eqz v1, :cond_0

    check-cast v0, LMl2;

    iget-object v0, v0, LMl2;->k:LtI0;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    sget-object v0, LPF1;->a:LBR;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LYE0;->c:LUE0;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "parameter #"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, LYE0;->b:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LYE0;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    const-string v1, "extension receiver parameter"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_2
    const-string v1, "instance parameter"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_0
    const-string v1, " of "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LYE0;->a:LWD0;

    invoke-virtual {v1}, LWD0;->p()Lmt;

    move-result-object v1

    instance-of v2, v1, Lzt1;

    if-eqz v2, :cond_3

    check-cast v1, Lzt1;

    invoke-static {v1}, LPF1;->c(Lzt1;)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_3
    instance-of v2, v1, LWe0;

    if-eqz v2, :cond_4

    check-cast v1, LWe0;

    invoke-static {v1}, LPF1;->b(LWe0;)Ljava/lang/String;

    move-result-object v1

    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Illegal callable: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
