.class public final synthetic LEA0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lexpo/modules/kotlin/jni/JavaScriptTypedArray;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;I)V
    .locals 0

    iput p2, p0, LEA0;->a:I

    iput-object p1, p0, LEA0;->b:Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LEA0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEA0;->b:Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    const-string v1, "byteOffset"

    invoke-virtual {v0, v1}, Lexpo/modules/kotlin/jni/JavaScriptObject;->getProperty(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;

    move-result-object v0

    invoke-virtual {v0}, Lexpo/modules/kotlin/jni/JavaScriptValue;->getDouble()D

    move-result-wide v0

    double-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LEA0;->b:Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    const-string v1, "byteLength"

    invoke-virtual {v0, v1}, Lexpo/modules/kotlin/jni/JavaScriptObject;->getProperty(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;

    move-result-object v0

    invoke-virtual {v0}, Lexpo/modules/kotlin/jni/JavaScriptValue;->getDouble()D

    move-result-wide v0

    double-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LEA0;->b:Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    const-string v1, "length"

    invoke-virtual {v0, v1}, Lexpo/modules/kotlin/jni/JavaScriptObject;->getProperty(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;

    move-result-object v0

    invoke-virtual {v0}, Lexpo/modules/kotlin/jni/JavaScriptValue;->getDouble()D

    move-result-wide v0

    double-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LEA0;->b:Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    invoke-static {v0}, Lexpo/modules/kotlin/jni/JavaScriptTypedArray;->g(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)LZg2;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
