.class public abstract Lhe;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:[Lje;

.field public c:Z

.field public d:LzF0;

.field public e:Z

.field public final f:I


# direct methods
.method public constructor <init>(Ljava/lang/String;[Lje;)V
    .locals 2

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhe;->a:Ljava/lang/String;

    iput-object p2, p0, Lhe;->b:[Lje;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lhe;->e:Z

    array-length p1, p2

    if-nez p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    goto :goto_0

    :cond_0
    invoke-static {p2}, Lli;->Q0([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    :goto_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 p2, 0x0

    move v0, p2

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lje;

    iget-object v1, v1, Lje;->a:LzF0;

    invoke-interface {v1}, LzF0;->c()Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, -0x1

    :goto_2
    if-gez v0, :cond_3

    goto :goto_3

    :cond_3
    iget-object p1, p0, Lhe;->b:[Lje;

    array-length p1, p1

    sub-int p2, p1, v0

    :goto_3
    iput p2, p0, Lhe;->f:I

    return-void
.end method

.method public static b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lhe;->b:[Lje;

    iget p0, p0, Lhe;->f:I

    array-length v1, p1

    const/4 v2, 0x0

    if-gt p0, v1, :cond_b

    array-length v1, p1

    array-length v3, v0

    if-le v1, v3, :cond_0

    goto/16 :goto_6

    :cond_0
    array-length p0, v0

    array-length v1, p1

    if-ne p0, v1, :cond_1

    move-object p0, p1

    goto :goto_0

    :cond_1
    array-length p0, v0

    new-array p0, p0, [Ljava/lang/Object;

    :goto_0
    array-length v1, p1

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    if-ge v4, v1, :cond_a

    aget-object v5, p1, v4

    aget-object v6, v0, v4

    :try_start_0
    iget-object v7, v6, Lje;->c:Lv42;

    invoke-virtual {v7}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Llg2;

    invoke-interface {v8}, Llg2;->b()Z

    move-result v8

    if-eqz v8, :cond_2

    instance-of v8, v5, Lcom/facebook/react/bridge/Dynamic;

    if-nez v8, :cond_2

    move-object v7, v5

    goto :goto_2

    :cond_2
    invoke-virtual {v7}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Llg2;

    invoke-interface {v7, v5, p2, v3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object v7

    :goto_2
    aput-object v7, p0, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :catchall_0
    move-exception p0

    instance-of p1, p0, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz p1, :cond_3

    check-cast p0, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_4

    :cond_3
    instance-of p1, p0, Lexpo/modules/core/errors/CodedException;

    if-eqz p1, :cond_4

    new-instance p1, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p0, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p0}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    invoke-direct {p1, p2, v0, p0}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    move-object p0, p1

    goto :goto_4

    :cond_4
    new-instance p1, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p1, p0}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_3

    :goto_4
    new-instance p1, Lexpo/modules/kotlin/exception/ArgumentCastException;

    iget-object p2, v6, Lje;->a:LzF0;

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    :cond_5
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "argDesiredType"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x1

    add-int/2addr v4, v1

    rem-int/lit8 v2, v4, 0x64

    const/16 v3, 0xb

    const-string v5, "th"

    if-gt v3, v2, :cond_6

    const/16 v3, 0xe

    if-lt v2, v3, :cond_9

    :cond_6
    rem-int/lit8 v2, v4, 0xa

    if-eq v2, v1, :cond_8

    const/4 v1, 0x2

    if-eq v2, v1, :cond_7

    const/4 v1, 0x3

    if-ne v2, v1, :cond_9

    const-string v5, "rd"

    goto :goto_5

    :cond_7
    const-string v5, "nd"

    goto :goto_5

    :cond_8
    const-string v5, "st"

    :cond_9
    :goto_5
    invoke-static {v4, v5}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "The "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " argument cannot be cast to type "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " (received "

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ")"

    invoke-static {v0, p2, v2}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p0}, Lexpo/modules/kotlin/exception/DecoratedException;-><init>(Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1

    :cond_a
    return-object p0

    :cond_b
    :goto_6
    new-instance p2, Lexpo/modules/kotlin/exception/InvalidArgsNumberException;

    array-length p1, p1

    array-length v0, v0

    const-string v1, " arguments, but "

    const-string v3, "Received "

    if-ge p0, v0, :cond_c

    const-string v4, " was expected and at least "

    invoke-static {p1, v3, v0, v1, v4}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v0, " is required"

    invoke-static {p0, v0, p1}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    goto :goto_7

    :cond_c
    const-string p0, " was expected"

    invoke-static {p1, v3, v0, v1, p0}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_7
    invoke-direct {p2, p0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method


# virtual methods
.method public abstract a(Lhg;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
.end method

.method public final c()Ljava/util/ArrayList;
    .locals 5

    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lhe;->b:[Lje;

    array-length v2, v1

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    iget-object v4, v4, Lje;->c:Lv42;

    invoke-virtual {v4}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llg2;

    invoke-interface {v4}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final d()Z
    .locals 4

    iget-boolean v0, p0, Lhe;->c:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, Lhe;->b:[Lje;

    invoke-static {v0}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lje;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lje;->a:LzF0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LzF0;->f()LkE0;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    instance-of v2, v0, LXD0;

    if-eqz v2, :cond_1

    check-cast v0, LXD0;

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    const-class v2, Lexpo/modules/kotlin/jni/JavaScriptObject;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v0, 0x1

    return v0

    :cond_3
    iget-object v2, p0, Lhe;->d:LzF0;

    if-eqz v2, :cond_4

    invoke-interface {v2}, LzF0;->f()LkE0;

    move-result-object v2

    goto :goto_2

    :cond_4
    move-object v2, v1

    :goto_2
    instance-of v3, v2, LXD0;

    if-eqz v3, :cond_5

    move-object v1, v2

    check-cast v1, LXD0;

    :cond_5
    if-nez v1, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_7
    :goto_3
    const/4 v0, 0x0

    return v0
.end method

.method public final e()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lhe;->c:Z

    return-void
.end method

.method public final f(LzF0;)V
    .locals 0

    iput-object p1, p0, Lhe;->d:LzF0;

    return-void
.end method
