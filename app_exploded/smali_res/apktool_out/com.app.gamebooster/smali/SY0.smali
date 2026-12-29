.class public final LSY0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:I


# direct methods
.method public constructor <init>(LBF0;ILkotlin/Lazy;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LSY0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSY0;->b:Ljava/lang/Object;

    iput p2, p0, LSY0;->d:I

    iput-object p3, p0, LSY0;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LVY0;LD1;II)V
    .locals 0

    .line 2
    iput p4, p0, LSY0;->a:I

    iput-object p1, p0, LSY0;->b:Ljava/lang/Object;

    iput-object p2, p0, LSY0;->c:Ljava/lang/Object;

    iput p3, p0, LSY0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LSY0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LSY0;->b:Ljava/lang/Object;

    check-cast v0, LBF0;

    iget-object v1, v0, LBF0;->b:LHF1;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Type;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    instance-of v2, v1, Ljava/lang/Class;

    if-eqz v2, :cond_2

    check-cast v1, Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Class;->isArray()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v0

    goto :goto_1

    :cond_1
    const-class v0, Ljava/lang/Object;

    :goto_1
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    instance-of v2, v1, Ljava/lang/reflect/GenericArrayType;

    iget v3, p0, LSY0;->d:I

    if-eqz v2, :cond_4

    if-nez v3, :cond_3

    check-cast v1, Ljava/lang/reflect/GenericArrayType;

    invoke-interface {v1}, Ljava/lang/reflect/GenericArrayType;->getGenericComponentType()Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    new-instance v1, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Array type has been queried for a non-0th argument: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    instance-of v1, v1, Ljava/lang/reflect/ParameterizedType;

    if-eqz v1, :cond_7

    iget-object v0, p0, LSY0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    instance-of v1, v0, Ljava/lang/reflect/WildcardType;

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    check-cast v0, Ljava/lang/reflect/WildcardType;

    invoke-interface {v0}, Ljava/lang/reflect/WildcardType;->getLowerBounds()[Ljava/lang/reflect/Type;

    move-result-object v1

    const-string v2, "getLowerBounds(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Type;

    if-nez v1, :cond_6

    invoke-interface {v0}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v0

    const-string v1, "getUpperBounds(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lli;->v0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    goto :goto_2

    :cond_6
    move-object v0, v1

    :goto_2
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_3
    return-object v0

    :cond_7
    new-instance v1, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Non-generic type has been queried for arguments: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v0, p0, LSY0;->b:Ljava/lang/Object;

    check-cast v0, LVY0;

    iget-object v1, p0, LSY0;->c:Ljava/lang/Object;

    check-cast v1, LD1;

    iget-object v2, v0, LVY0;->a:LBL0;

    iget-object v3, v2, LBL0;->c:Ljava/lang/Object;

    check-cast v3, LlM;

    invoke-virtual {v0, v3}, LVY0;->a(LlM;)LG;

    move-result-object v0

    if-eqz v0, :cond_8

    iget-object v2, v2, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->e:Ljava/lang/Object;

    check-cast v2, LBd;

    iget v3, p0, LSY0;->d:I

    invoke-interface {v2, v0, v1, v3}, LLd;->y(LG;LD1;I)Ljava/util/List;

    move-result-object v0

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    :goto_4
    if-nez v0, :cond_9

    sget-object v0, Ls00;->a:Ls00;

    :cond_9
    return-object v0

    :pswitch_1
    iget-object v0, p0, LSY0;->b:Ljava/lang/Object;

    check-cast v0, LVY0;

    iget-object v1, p0, LSY0;->c:Ljava/lang/Object;

    check-cast v1, LD1;

    iget-object v2, v0, LVY0;->a:LBL0;

    iget-object v3, v2, LBL0;->c:Ljava/lang/Object;

    check-cast v3, LlM;

    invoke-virtual {v0, v3}, LVY0;->a(LlM;)LG;

    move-result-object v0

    if-eqz v0, :cond_a

    iget-object v2, v2, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->e:Ljava/lang/Object;

    check-cast v2, LBd;

    iget v3, p0, LSY0;->d:I

    invoke-interface {v2, v0, v1, v3}, LLd;->f(LG;LD1;I)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_5

    :cond_a
    const/4 v0, 0x0

    :goto_5
    if-nez v0, :cond_b

    sget-object v0, Ls00;->a:Ls00;

    :cond_b
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
