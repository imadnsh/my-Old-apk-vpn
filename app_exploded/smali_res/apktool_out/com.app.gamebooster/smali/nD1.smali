.class public final synthetic LnD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/bridge/ReadableNativeMap;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/bridge/ReadableNativeMap;I)V
    .locals 0

    iput p2, p0, LnD1;->a:I

    iput-object p1, p0, LnD1;->b:Lcom/facebook/react/bridge/ReadableNativeMap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LnD1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LnD1;->b:Lcom/facebook/react/bridge/ReadableNativeMap;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReadableNativeMap;->d(Lcom/facebook/react/bridge/ReadableNativeMap;)Ljava/util/HashMap;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LnD1;->b:Lcom/facebook/react/bridge/ReadableNativeMap;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReadableNativeMap;->b(Lcom/facebook/react/bridge/ReadableNativeMap;)Ljava/util/HashMap;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LnD1;->b:Lcom/facebook/react/bridge/ReadableNativeMap;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReadableNativeMap;->a(Lcom/facebook/react/bridge/ReadableNativeMap;)[Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
