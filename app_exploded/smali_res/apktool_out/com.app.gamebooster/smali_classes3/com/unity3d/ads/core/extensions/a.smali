.class public final synthetic Lcom/unity3d/ads/core/extensions/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:LZA0;

.field public final synthetic b:Lzs1;


# direct methods
.method public synthetic constructor <init>(LZA0;Lzs1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/extensions/a;->a:LZA0;

    iput-object p2, p0, Lcom/unity3d/ads/core/extensions/a;->b:Lzs1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/unity3d/ads/core/extensions/a;->a:LZA0;

    iget-object v1, p0, Lcom/unity3d/ads/core/extensions/a;->b:Lzs1;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/extensions/FlowExtensionsKt$timeoutAfter$1;->d(LZA0;Lzs1;)LTi2;

    move-result-object v0

    return-object v0
.end method
