.class final Lcom/unity3d/ads/core/extensions/FlowExtensionsKt$timeoutAfter$1$upstream$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/extensions/FlowExtensionsKt$timeoutAfter$1$upstream$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LA90;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$this$channelFlow:Lzs1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzs1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzs1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzs1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/extensions/FlowExtensionsKt$timeoutAfter$1$upstream$1$1;->$$this$channelFlow:Lzs1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/core/extensions/FlowExtensionsKt$timeoutAfter$1$upstream$1$1;->$$this$channelFlow:Lzs1;

    check-cast v0, Lws1;

    iget-object v0, v0, Lws1;->d:Ljr;

    invoke-interface {v0, p2, p1}, LhQ1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
