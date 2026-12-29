.class public final LZr;
.super Lu91;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LZr;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b()Z
    .locals 1

    iget v0, p0, LZr;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Lu91;->b()Z

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_1
    const/4 v0, 0x0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 3

    iget v0, p0, LZr;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->v:LdH;

    filled-new-array {v1}, [LdH;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    return-object v0

    :pswitch_0
    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->t:LdH;

    sget-object v2, LdH;->d:LdH;

    filled-new-array {v1, v2}, [LdH;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    return-object v0

    :pswitch_1
    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->m:LdH;

    filled-new-array {v1}, [LdH;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 1

    iget p3, p0, LZr;->a:I

    packed-switch p3, :pswitch_data_0

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    instance-of p3, p1, Lcom/facebook/react/bridge/Dynamic;

    if-eqz p3, :cond_0

    check-cast p1, Lcom/facebook/react/bridge/Dynamic;

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    move-result p1

    goto :goto_0

    :cond_0
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_0
    if-eqz p2, :cond_5

    iget-object p2, p2, Lhg;->b:LqK1;

    const-string p3, "runtimeContext"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p2, LqK1;->g:LH9;

    iget-object p3, p2, LH9;->d:Ljava/lang/Object;

    check-cast p3, Ljava/util/LinkedHashMap;

    new-instance v0, LrT1;

    invoke-direct {v0, p1}, LrT1;-><init>(I)V

    invoke-interface {p3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz p1, :cond_2

    iget p2, p2, LH9;->b:I

    if-lt p1, p2, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Lexpo/modules/kotlin/exception/UsingReleasedSharedObjectException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/UsingReleasedSharedObjectException;-><init>()V

    throw p1

    :cond_2
    :goto_1
    new-instance p2, LrT1;

    invoke-direct {p2, p1}, LrT1;-><init>(I)V

    invoke-virtual {p3, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/Pair;

    if-eqz p1, :cond_3

    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Lexpo/modules/kotlin/sharedobjects/SharedObject;

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    :goto_2
    if-eqz p1, :cond_4

    return-object p1

    :cond_4
    new-instance p1, Lexpo/modules/kotlin/exception/InvalidSharedObjectIdException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/InvalidSharedObjectIdException;-><init>()V

    throw p1

    :cond_5
    new-instance p1, Lexpo/modules/kotlin/exception/Exceptions$AppContextLost;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/Exceptions$AppContextLost;-><init>()V

    throw p1

    :pswitch_1
    check-cast p1, [B

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
