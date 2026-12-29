.class public final LCc1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llg2;


# instance fields
.field public final synthetic a:I

.field public final b:Llg2;


# direct methods
.method public constructor <init>(Llg2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LCc1;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LCc1;->b:Llg2;

    return-void
.end method

.method public constructor <init>(Log2;LzF0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LCc1;->a:I

    const-string v0, "innerType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-interface {p2}, LzF0;->j()Ljava/util/List;

    move-result-object p2

    invoke-static {p2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LGF0;

    .line 5
    iget-object p2, p2, LGF0;->b:LzF0;

    if-eqz p2, :cond_0

    .line 6
    invoke-virtual {p1, p2}, Log2;->a(LzF0;)Llg2;

    move-result-object p1

    iput-object p1, p0, LCc1;->b:Llg2;

    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The ValueOrUndefined type should contain the argument type."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LCc1;->a:I

    packed-switch v0, :pswitch_data_0

    instance-of p3, p1, LHl2;

    if-eqz p3, :cond_0

    sget-object p1, LHl2;->a:LHl2;

    goto :goto_0

    :cond_0
    iget-object p3, p0, LCc1;->b:Llg2;

    const/4 v0, 0x0

    invoke-interface {p3, p1, p2, v0}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1

    new-instance p2, LIl2;

    invoke-direct {p2, p1}, LIl2;-><init>(Ljava/lang/Object;)V

    move-object p1, p2

    :goto_0
    return-object p1

    :pswitch_0
    if-eqz p1, :cond_3

    instance-of v0, p1, Lcom/facebook/react/bridge/Dynamic;

    if-eqz v0, :cond_1

    move-object v1, p1

    check-cast v1, Lcom/facebook/react/bridge/Dynamic;

    invoke-interface {v1}, Lcom/facebook/react/bridge/Dynamic;->isNull()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, p0, LCc1;->b:Llg2;

    invoke-interface {v1}, Llg2;->b()Z

    move-result v2

    if-eqz v2, :cond_2

    if-nez p3, :cond_2

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {v1, p1, p2, p3}, Llg2;->a(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1

    goto :goto_2

    :cond_3
    :goto_1
    const/4 p1, 0x0

    :goto_2
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b()Z
    .locals 1

    iget v0, p0, LCc1;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    iget-object v0, p0, LCc1;->b:Llg2;

    invoke-interface {v0}, Llg2;->b()Z

    move-result v0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 4

    iget v0, p0, LCc1;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v1, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v2, LdH;->x:LdH;

    iget-object v3, p0, LCc1;->b:Llg2;

    invoke-interface {v3}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v3

    filled-new-array {v3}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v1}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v0

    :pswitch_0
    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v1, Lexpo/modules/kotlin/jni/SingleType;

    sget-object v2, LdH;->w:LdH;

    iget-object v3, p0, LCc1;->b:Llg2;

    invoke-interface {v3}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v3

    filled-new-array {v3}, [Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lexpo/modules/kotlin/jni/SingleType;-><init>(LdH;[Lexpo/modules/kotlin/jni/ExpectedType;)V

    filled-new-array {v1}, [Lexpo/modules/kotlin/jni/SingleType;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
