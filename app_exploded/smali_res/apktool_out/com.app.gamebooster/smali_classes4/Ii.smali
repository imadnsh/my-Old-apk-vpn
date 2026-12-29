.class public LIi;
.super Lem;
.source "SourceFile"


# instance fields
.field public final synthetic h:I

.field public final i:LGe0;


# direct methods
.method public constructor <init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LIi;->h:I

    .line 1
    invoke-direct {p0, p1, p2}, Lhe;-><init>(Ljava/lang/String;[Lje;)V

    .line 2
    sget-object p1, LNv1;->b:LNv1;

    iput-object p1, p0, Lem;->g:LNv1;

    .line 3
    iput-object p3, p0, LIi;->i:LGe0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LIi;->h:I

    .line 4
    invoke-direct {p0, p1, p2}, Lhe;-><init>(Ljava/lang/String;[Lje;)V

    .line 5
    sget-object p1, LNv1;->b:LNv1;

    iput-object p1, p0, Lem;->g:LNv1;

    .line 6
    iput-object p3, p0, LIi;->i:LGe0;

    return-void
.end method


# virtual methods
.method public final a(Lhg;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
    .locals 9

    const-string v0, "moduleName"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lhe;->d()Z

    move-result v0

    iget-boolean v7, p0, Lhe;->e:Z

    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, p0, Lhe;->b:[Lje;

    array-length v4, v3

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    array-length v4, v3

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v4, :cond_0

    aget-object v8, v3, v6

    iget-object v8, v8, Lje;->c:Lv42;

    invoke-virtual {v8}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Llg2;

    invoke-interface {v8}, Llg2;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v8

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    new-array v3, v5, [Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, [Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v1, LX5;

    const/4 v6, 0x1

    move-object v4, p0

    move-object v5, p1

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, LX5;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lem;Lhg;I)V

    move-object p1, v4

    iget-object v4, p1, Lhe;->a:Ljava/lang/String;

    move-object v3, p2

    move v5, v0

    move v6, v7

    move-object v7, v8

    move-object v8, v1

    invoke-virtual/range {v3 .. v8}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerAsyncFunction(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;)V

    return-void
.end method

.method public g([Ljava/lang/Object;Lkt1;Lhg;)V
    .locals 1

    iget v0, p0, LIi;->h:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p2, p1}, Lkt1;->resolve(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LIi;->i:LGe0;

    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {p0, p1, p3}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
