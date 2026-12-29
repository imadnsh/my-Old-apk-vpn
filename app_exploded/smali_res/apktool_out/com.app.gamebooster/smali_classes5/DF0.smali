.class public final LDF0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCF0;
.implements LlE0;


# static fields
.field public static final synthetic d:[LqF0;


# instance fields
.field public final a:LEg2;

.field public final b:LHF1;

.field public final c:LEF0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LDF0;

    const-string v2, "upperBounds"

    const-string v3, "getUpperBounds()Ljava/util/List;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LDF0;->d:[LqF0;

    return-void
.end method

.method public constructor <init>(LEF0;LEg2;)V
    .locals 3

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LDF0;->a:LEg2;

    new-instance v0, Li2;

    const/16 v1, 0x19

    invoke-direct {v0, p0, v1}, Li2;-><init>(Ljava/lang/Object;I)V

    const/4 v1, 0x0

    invoke-static {v1, v0}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object v0

    iput-object v0, p0, LDF0;->b:LHF1;

    if-nez p1, :cond_9

    invoke-interface {p2}, LlM;->f()LlM;

    move-result-object p1

    const-string p2, "getContainingDeclaration(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Ldx;

    if-eqz v0, :cond_0

    check-cast p1, Ldx;

    invoke-static {p1}, LDF0;->c(Ldx;)LfE0;

    move-result-object p1

    goto :goto_4

    :cond_0
    instance-of v0, p1, Lmt;

    if-eqz v0, :cond_8

    move-object v0, p1

    check-cast v0, Lmt;

    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v0

    invoke-static {v0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p2, v0, Ldx;

    if-eqz p2, :cond_1

    check-cast v0, Ldx;

    invoke-static {v0}, LDF0;->c(Ldx;)LfE0;

    move-result-object p2

    goto :goto_3

    :cond_1
    instance-of p2, p1, LcS;

    if-eqz p2, :cond_2

    move-object p2, p1

    check-cast p2, LcS;

    goto :goto_0

    :cond_2
    move-object p2, v1

    :goto_0
    if-eqz p2, :cond_7

    invoke-interface {p2}, LcS;->B()LZR;

    move-result-object v0

    instance-of v2, v0, LlD0;

    if-eqz v2, :cond_3

    check-cast v0, LlD0;

    goto :goto_1

    :cond_3
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_4

    iget-object v0, v0, LlD0;->c:LEF1;

    goto :goto_2

    :cond_4
    move-object v0, v1

    :goto_2
    instance-of v2, v0, LEF1;

    if-eqz v2, :cond_5

    move-object v1, v0

    :cond_5
    if-eqz v1, :cond_6

    iget-object v0, v1, LEF1;->a:Ljava/lang/Class;

    if-eqz v0, :cond_6

    invoke-static {v0}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object p2

    check-cast p2, LfE0;

    :goto_3
    new-instance v0, LxZ1;

    const/16 v1, 0xb

    invoke-direct {v0, p2, v1}, LxZ1;-><init>(Ljava/lang/Object;I)V

    sget-object p2, LTi2;->a:LTi2;

    invoke-interface {p1, v0, p2}, LlM;->c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_4
    check-cast p1, LEF0;

    goto :goto_5

    :cond_6
    new-instance p1, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Container of deserialized member is not resolved: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p2, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Non-class callable descriptor must be deserialized: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, LpI0;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_8
    new-instance p2, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unknown type parameter container: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, LpI0;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_9
    :goto_5
    iput-object p1, p0, LDF0;->c:LEF0;

    return-void
.end method

.method public static c(Ldx;)LfE0;
    .locals 3

    invoke-static {p0}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    check-cast v0, LfE0;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, LpI0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Type parameter container is not resolved: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, LDF0;->a:LEg2;

    invoke-interface {v0}, LlM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LDF0;

    if-eqz v0, :cond_0

    check-cast p1, LDF0;

    iget-object v0, p1, LDF0;->c:LEF0;

    iget-object v1, p0, LDF0;->c:LEF0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDF0;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LDF0;->a()Ljava/lang/String;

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

.method public final getDescriptor()Lzx;
    .locals 1

    iget-object v0, p0, LDF0;->a:LEg2;

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LDF0;->c:LEF0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, LDF0;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LDF0;->a:LEg2;

    invoke-interface {v1}, LEg2;->s()LRl2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    sget-object v1, LIF0;->c:LIF0;

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    sget-object v1, LIF0;->b:LIF0;

    goto :goto_0

    :cond_2
    sget-object v1, LIF0;->a:LIF0;

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_5

    if-eq v1, v3, :cond_4

    if-ne v1, v2, :cond_3

    const-string v1, "out "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_3
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_4
    const-string v1, "in "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_5
    :goto_1
    invoke-virtual {p0}, LDF0;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
