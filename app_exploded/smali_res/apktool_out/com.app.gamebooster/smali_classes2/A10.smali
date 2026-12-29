.class public final LA10;
.super LrY;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXD0;)V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, LA10;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LA10;->b:Ljava/lang/Object;

    .line 3
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 4
    check-cast v0, [Ljava/lang/Enum;

    .line 5
    array-length v1, v0

    if-eqz v1, :cond_3

    .line 6
    iput-object v0, p0, LA10;->c:Ljava/lang/Object;

    .line 7
    invoke-interface {p1}, LXD0;->d()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtE0;

    if-nez v0, :cond_0

    invoke-static {p1}, LCg2;->R(LXD0;)LtE0;

    move-result-object v0

    :cond_0
    if-eqz v0, :cond_2

    .line 8
    iput-object v0, p0, LA10;->d:Ljava/lang/Object;

    .line 9
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, Lexpo/modules/kotlin/types/Enumerable;

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 10
    sget-object v0, LSF;->a:LT41;

    .line 11
    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Enum \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\' should inherit from "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, p1, v1}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    return-void

    .line 14
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot convert js value to enum without the primary constructor"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Passed enum type is empty"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Passed type is not an enum type"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Log2;LzF0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LA10;->a:I

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, LA10;->b:Ljava/lang/Object;

    .line 19
    iput-object p2, p0, LA10;->c:Ljava/lang/Object;

    .line 20
    new-instance p1, LfG;

    const/16 p2, 0x18

    invoke-direct {p1, p0, p2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LA10;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget v0, p0, LA10;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 3

    iget v0, p0, LA10;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->l:LdH;

    filled-new-array {v1}, [LdH;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    return-object v0

    :pswitch_0
    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->h:LdH;

    sget-object v2, LdH;->d:LdH;

    filled-new-array {v1, v2}, [LdH;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LA10;->a:I

    packed-switch v0, :pswitch_data_0

    instance-of v0, p1, Lcom/facebook/react/bridge/ReadableMap;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/facebook/react/bridge/ReadableMap;

    invoke-virtual {p0, p1, p2, p3}, LA10;->i(Lcom/facebook/react/bridge/ReadableMap;Lhg;Z)LXD1;

    move-result-object p1

    goto :goto_0

    :cond_0
    check-cast p1, LXD1;

    :goto_0
    return-object p1

    :pswitch_0
    iget-object p2, p0, LA10;->c:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Enum;

    iget-object p3, p0, LA10;->d:Ljava/lang/Object;

    check-cast p3, LtE0;

    invoke-interface {p3}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, LA10;->h(Ljava/lang/String;[Ljava/lang/Enum;)Ljava/lang/Enum;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-interface {p3}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    invoke-interface {p3}, LSD0;->getParameters()Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LVE0;

    check-cast p3, LYE0;

    invoke-virtual {p3}, LYE0;->getName()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2, p3}, LA10;->g(Ljava/lang/Object;[Ljava/lang/Enum;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p1

    :goto_1
    return-object p1

    :cond_2
    new-instance p2, Lexpo/modules/kotlin/exception/IncompatibleArgTypeException;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    iget-object p3, p0, LA10;->b:Ljava/lang/Object;

    check-cast p3, LXD0;

    invoke-direct {p2, p1, p3}, Lexpo/modules/kotlin/exception/IncompatibleArgTypeException;-><init>(LXD0;LXD0;)V

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Lcom/facebook/react/bridge/Dynamic;Lhg;Z)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LA10;->a:I

    packed-switch v0, :pswitch_data_0

    :try_start_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1, p2, p3}, LA10;->i(Lcom/facebook/react/bridge/ReadableMap;Lhg;Z)LXD1;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableMap;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_2

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_1

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_1
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_2
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_1
    new-instance p1, Lexpo/modules/kotlin/exception/RecordCastException;

    iget-object p3, p0, LA10;->c:Ljava/lang/Object;

    check-cast p3, LzF0;

    const-string v0, "recordType"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot create a record of the type: \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, "\'."

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p1, p3, p2}, Lexpo/modules/kotlin/exception/DecoratedException;-><init>(Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1

    :pswitch_0
    iget-object p2, p0, LA10;->c:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Enum;

    iget-object p3, p0, LA10;->d:Ljava/lang/Object;

    check-cast p3, LtE0;

    invoke-interface {p3}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const-class v1, Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asString()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p0, p1, p2}, LA10;->h(Ljava/lang/String;[Ljava/lang/Enum;)Ljava/lang/Enum;

    move-result-object p1

    goto :goto_2

    :cond_3
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    sget-object p2, LIF1;->a:LJF1;

    invoke-virtual {p2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :cond_4
    invoke-interface {p3}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_5

    invoke-interface {p3}, LSD0;->getParameters()Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LVE0;

    check-cast p3, LYE0;

    invoke-virtual {p3}, LYE0;->getName()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2, p3}, LA10;->g(Ljava/lang/Object;[Ljava/lang/Enum;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p1

    :goto_2
    return-object p1

    :cond_5
    new-instance p2, Lexpo/modules/kotlin/exception/IncompatibleArgTypeException;

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object p1

    const-string p3, "<this>"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p3, LoD1;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p3, p1

    packed-switch p1, :pswitch_data_1

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_1
    const-class p1, Lcom/facebook/react/bridge/ReadableArray;

    :goto_3
    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    goto :goto_4

    :pswitch_2
    const-class p1, Lcom/facebook/react/bridge/ReadableMap;

    goto :goto_3

    :pswitch_3
    sget-object p1, LIF1;->a:LJF1;

    invoke-virtual {p1, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    goto :goto_4

    :pswitch_4
    const-class p1, Ljava/lang/Number;

    goto :goto_3

    :pswitch_5
    sget-object p1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    goto :goto_3

    :pswitch_6
    const-class p1, Ljava/lang/Object;

    goto :goto_3

    :goto_4
    iget-object p3, p0, LA10;->b:Ljava/lang/Object;

    check-cast p3, LXD0;

    invoke-direct {p2, p1, p3}, Lexpo/modules/kotlin/exception/IncompatibleArgTypeException;-><init>(LXD0;LXD0;)V

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public g(Ljava/lang/Object;[Ljava/lang/Enum;Ljava/lang/String;)Ljava/lang/Enum;
    .locals 7

    iget-object v0, p0, LA10;->b:Ljava/lang/Object;

    check-cast v0, LXD0;

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_7

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    instance-of v3, p1, Lcom/facebook/react/bridge/Dynamic;

    const-class v4, Ljava/lang/String;

    if-eqz v3, :cond_1

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move-object v2, p1

    check-cast v2, Lcom/facebook/react/bridge/Dynamic;

    invoke-interface {v2}, Lcom/facebook/react/bridge/Dynamic;->asString()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, p1

    check-cast v2, Lcom/facebook/react/bridge/Dynamic;

    invoke-interface {v2}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_0

    :cond_1
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    goto :goto_0

    :cond_2
    instance-of v2, p1, Ljava/lang/Double;

    if-eqz v2, :cond_3

    move-object v2, p1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    double-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_0

    :cond_3
    move-object v2, p1

    check-cast v2, Ljava/lang/Integer;

    :goto_0
    array-length v3, p2

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v3, :cond_5

    aget-object v5, p2, v4

    invoke-virtual {v1, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_6

    return-object v5

    :cond_6
    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Couldn\'t convert \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\' to "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " where "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " is the enum parameter"

    invoke-static {p3, p1, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_7
    const-string p1, "Cannot find a property for "

    const-string p2, " parameter"

    invoke-static {p1, p3, p2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public h(Ljava/lang/String;[Ljava/lang/Enum;)Ljava/lang/Enum;
    .locals 9

    array-length v0, p2

    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x0

    if-ge v1, v0, :cond_1

    aget-object v3, p2, v1

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    move-object v3, v2

    :goto_1
    if-eqz v3, :cond_2

    return-object v3

    :cond_2
    new-instance v0, Lexpo/modules/kotlin/exception/EnumNoSuchValueException;

    iget-object v1, p0, LA10;->b:Ljava/lang/Object;

    check-cast v1, LXD0;

    invoke-interface {v1}, LXD0;->i()Ljava/lang/String;

    move-result-object v1

    new-instance v7, LEb;

    const/16 v3, 0x16

    invoke-direct {v7, v3}, LEb;-><init>(I)V

    const/16 v8, 0x1e

    const-string v4, ", "

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, p2

    invoke-static/range {v3 .. v8}, Lli;->F0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "\'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\' is not present in "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " enum, it must be one of: "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public i(Lcom/facebook/react/bridge/ReadableMap;Lhg;Z)LXD1;
    .locals 9

    iget-object v0, p0, LA10;->c:Ljava/lang/Object;

    check-cast v0, LzF0;

    invoke-interface {v0}, LzF0;->f()LkE0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlin.reflect.KClass<*>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LXD0;

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_0
    new-instance v4, LWX0;

    const/4 v5, 0x4

    invoke-direct {v4, v1, v5}, LWX0;-><init>(Ljava/lang/Object;I)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v4, v3

    :goto_0
    if-nez v4, :cond_8

    invoke-interface {v0}, LXD0;->d()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v4, 0x0

    move-object v5, v3

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LtE0;

    invoke-interface {v7}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/lang/Iterable;

    instance-of v8, v7, Ljava/util/Collection;

    if-eqz v8, :cond_1

    move-object v8, v7

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_2

    :cond_1
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LVE0;

    check-cast v8, LYE0;

    invoke-virtual {v8}, LYE0;->m()Z

    move-result v8

    if-nez v8, :cond_2

    goto :goto_1

    :cond_3
    :goto_2
    if-eqz v4, :cond_4

    :goto_3
    move-object v5, v3

    goto :goto_4

    :cond_4
    move v4, v2

    move-object v5, v6

    goto :goto_1

    :cond_5
    if-nez v4, :cond_6

    goto :goto_3

    :cond_6
    :goto_4
    check-cast v5, LtE0;

    if-nez v5, :cond_7

    move-object v4, v3

    goto :goto_5

    :cond_7
    new-instance v1, LWX0;

    const/4 v4, 0x5

    invoke-direct {v1, v5, v4}, LWX0;-><init>(Ljava/lang/Object;I)V

    move-object v4, v1

    :goto_5
    if-nez v4, :cond_8

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ljava/io/ObjectStreamClass;

    const-class v4, Ljava/lang/Class;

    :try_start_1
    const-string v5, "getConstructorId"

    filled-new-array {v4}, [Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v1, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const-class v6, Ljava/lang/Object;

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type kotlin.Int"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const-string v6, "newInstance"

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    filled-new-array {v4, v7}, [Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v1, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-instance v6, LCM;

    invoke-direct {v6, v5, v1, v0}, LCM;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    :catchall_0
    :try_start_2
    const-string v1, "sun.misc.Unsafe"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v5, "theUnsafe"

    invoke-virtual {v1, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v5, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "allocateInstance"

    filled-new-array {v4}, [Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v1, v6, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-instance v6, LX5;

    const/16 v4, 0x11

    invoke-direct {v6, v1, v5, v0, v4}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_6

    :catchall_1
    new-instance v6, LWX0;

    const/16 v1, 0x19

    invoke-direct {v6, v0, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    :goto_6
    new-instance v4, LWX0;

    const/4 v0, 0x3

    invoke-direct {v4, v6, v0}, LWX0;-><init>(Ljava/lang/Object;I)V

    :cond_8
    iget v0, v4, LWX0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v4, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LtE0;

    sget-object v1, Lt00;->a:Lt00;

    invoke-interface {v0, v1}, LSD0;->callBy(Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_7

    :pswitch_0
    iget-object v0, v4, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/reflect/Constructor;

    invoke-virtual {v0, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_7

    :pswitch_1
    iget-object v0, v4, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LPj2;

    invoke-interface {v0}, LPj2;->a()Ljava/lang/Object;

    move-result-object v0

    :goto_7
    iget-object v1, p0, LA10;->d:Ljava/lang/Object;

    check-cast v1, Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_12

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LhF0;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LYD1;

    iget-object v6, v4, LYD1;->b:Lexpo/modules/kotlin/records/Field;

    invoke-interface {v6}, Lexpo/modules/kotlin/records/Field;->key()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_9

    goto :goto_9

    :cond_9
    move-object v6, v3

    :goto_9
    if-nez v6, :cond_a

    invoke-interface {v5}, LSD0;->getName()Ljava/lang/String;

    move-result-object v6

    :cond_a
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_c

    iget-boolean v4, v4, LYD1;->c:Z

    if-nez v4, :cond_b

    goto :goto_8

    :cond_b
    new-instance p1, Lexpo/modules/kotlin/exception/FieldRequiredException;

    const-string p2, "property"

    invoke-static {v5, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Value for field \'"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, "\' is required, got nil"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_c
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v6

    :try_start_3
    invoke-static {v5}, LK8;->I(LqF0;)Ljava/lang/reflect/Field;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    iget-object v8, v4, LYD1;->a:Llg2;

    invoke-interface {v8, v6, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-eqz v5, :cond_f

    :try_start_5
    iget-object v4, v4, LYD1;->d:Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_d

    goto :goto_a

    :cond_d
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_e

    const-string p1, "null cannot be cast to non-null type expo.modules.kotlin.records.FieldValidator<kotlin.Any>"

    invoke-static {v3, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    throw v3

    :catchall_2
    move-exception p1

    goto :goto_c

    :cond_e
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_f
    :goto_a
    invoke-virtual {v7, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v7, v0, v5}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    invoke-interface {v6}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    goto/16 :goto_8

    :catchall_3
    move-exception p1

    :try_start_6
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p2, :cond_11

    instance-of p2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz p2, :cond_10

    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    move-object p3, p1

    check-cast p3, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p3}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p3

    move-object v0, p1

    check-cast v0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_b

    :cond_10
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_b

    :cond_11
    move-object p2, p1

    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    :goto_b
    new-instance p1, Lexpo/modules/kotlin/exception/FieldCastException;

    invoke-interface {v5}, LSD0;->getName()Ljava/lang/String;

    move-result-object p3

    invoke-interface {v5}, LSD0;->getReturnType()LzF0;

    move-result-object v0

    invoke-interface {v6}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    invoke-direct {p1, p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/FieldCastException;-><init>(Ljava/lang/String;LzF0;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_c
    invoke-interface {v6}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    throw p1

    :cond_12
    const-string p1, "null cannot be cast to non-null type T of expo.modules.kotlin.records.RecordTypeConverter"

    invoke-static {v0, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LXD1;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
