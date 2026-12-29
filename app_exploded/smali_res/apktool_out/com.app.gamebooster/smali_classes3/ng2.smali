.class public final Lng2;
.super LrY;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lexpo/modules/kotlin/jni/ExpectedType;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/kotlin/jni/ExpectedType;I)V
    .locals 0

    iput p2, p0, Lng2;->a:I

    iput-object p1, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 1

    iget v0, p0, Lng2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_5
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_6
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_7
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_8
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_9
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_a
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_b
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_c
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_d
    iget-object v0, p0, Lng2;->b:Lexpo/modules/kotlin/jni/ExpectedType;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 0

    iget p2, p0, Lng2;->a:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, [Z

    return-object p1

    :pswitch_0
    check-cast p1, [F

    return-object p1

    :pswitch_1
    check-cast p1, [D

    return-object p1

    :pswitch_2
    check-cast p1, [J

    return-object p1

    :pswitch_3
    check-cast p1, [I

    :pswitch_4
    return-object p1

    :pswitch_5
    check-cast p1, Lcom/facebook/react/bridge/ReadableMap;

    return-object p1

    :pswitch_6
    check-cast p1, Lcom/facebook/react/bridge/ReadableArray;

    return-object p1

    :pswitch_7
    check-cast p1, Ljava/lang/String;

    return-object p1

    :pswitch_8
    check-cast p1, Ljava/lang/Boolean;

    return-object p1

    :pswitch_9
    check-cast p1, Ljava/lang/Float;

    return-object p1

    :pswitch_a
    check-cast p1, Ljava/lang/Double;

    return-object p1

    :pswitch_b
    check-cast p1, Ljava/lang/Long;

    return-object p1

    :pswitch_c
    check-cast p1, Ljava/lang/Integer;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Lcom/facebook/react/bridge/Dynamic;Lhg;Z)Ljava/lang/Object;
    .locals 3

    iget p2, p0, Lng2;->a:I

    packed-switch p2, :pswitch_data_0

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p2

    new-array p3, p2, [Z

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result v1

    aput-boolean v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p3

    :cond_1
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p2

    new-array p3, p2, [F

    const/4 v0, 0x0

    :goto_1
    if-ge v0, p2, :cond_2

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v1

    double-to-float v1, v1

    aput v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    return-object p3

    :cond_3
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_1
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p2

    new-array p3, p2, [D

    const/4 v0, 0x0

    :goto_2
    if-ge v0, p2, :cond_4

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v1

    aput-wide v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_4
    return-object p3

    :cond_5
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_2
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p2

    new-array p3, p2, [J

    const/4 v0, 0x0

    :goto_3
    if-ge v0, p2, :cond_6

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v1

    double-to-long v1, v1

    aput-wide v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_6
    return-object p3

    :cond_7
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_3
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p2

    new-array p3, p2, [I

    const/4 v0, 0x0

    :goto_4
    if-ge v0, p2, :cond_8

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v1

    aput v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_8
    return-object p3

    :cond_9
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_4
    new-instance p1, Lexpo/modules/kotlin/exception/UnsupportedClass;

    const-class p2, Ljava/lang/Object;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/UnsupportedClass;-><init>(LXD0;)V

    throw p1

    :pswitch_5
    new-instance p1, Lexpo/modules/kotlin/exception/UnsupportedClass;

    const-class p2, Ljava/lang/Object;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/UnsupportedClass;-><init>(LXD0;)V

    throw p1

    :pswitch_6
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    if-eqz p1, :cond_a

    return-object p1

    :cond_a
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableMap;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_7
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-eqz p1, :cond_b

    return-object p1

    :cond_b
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Lcom/facebook/react/bridge/ReadableArray;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_8
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asString()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_c

    return-object p1

    :cond_c
    new-instance p1, Lexpo/modules/kotlin/exception/DynamicCastException;

    const-class p2, Ljava/lang/String;

    sget-object p3, LIF1;->a:LJF1;

    invoke-virtual {p3, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(LXD0;)V

    throw p1

    :pswitch_9
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asBoolean()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_a
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide p1

    double-to-float p1, p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_b
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1

    :pswitch_c
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide p1

    double-to-long p1, p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :pswitch_d
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide p1

    double-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
