.class public final Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001b\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0019\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "LSG;",
        "scope",
        "",
        "flowKey",
        "Lcom/adapty/ui/internal/cache/MediaFetchService;",
        "mediaFetchService",
        "<init>",
        "(LSG;Ljava/lang/String;Lcom/adapty/ui/internal/cache/MediaFetchService;)V",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;",
        "remoteImage",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
        "loadImage",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;LyF;)Ljava/lang/Object;",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "LSG;",
        "Ljava/lang/String;",
        "Lcom/adapty/ui/internal/cache/MediaFetchService;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final flowKey:Ljava/lang/String;

.field private final mediaFetchService:Lcom/adapty/ui/internal/cache/MediaFetchService;

.field private final scope:LSG;


# direct methods
.method public constructor <init>(LSG;Ljava/lang/String;Lcom/adapty/ui/internal/cache/MediaFetchService;)V
    .locals 1

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowKey"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mediaFetchService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->scope:LSG;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->flowKey:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->mediaFetchService:Lcom/adapty/ui/internal/cache/MediaFetchService;

    return-void
.end method

.method public static final synthetic access$getFlowKey$p(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->flowKey:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getMediaFetchService$p(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)Lcom/adapty/ui/internal/cache/MediaFetchService;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->mediaFetchService:Lcom/adapty/ui/internal/cache/MediaFetchService;

    return-object p0
.end method

.method public static final synthetic access$loadImage(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->loadImage(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final loadImage(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;LyF;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    invoke-static {p0}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->access$getMediaFetchService$p(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)Lcom/adapty/ui/internal/cache/MediaFetchService;

    move-result-object p2

    new-instance v1, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$loadImage$2$1;

    invoke-direct {v1, v0}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$loadImage$2$1;-><init>(Llu;)V

    const/4 v2, 0x0

    invoke-virtual {p2, p1, v2, v1}, Lcom/adapty/ui/internal/cache/MediaFetchService;->loadImage(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    return-object p1
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "effect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$LoadProducts;

    const/4 v1, 0x3

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->scope:LSG;

    new-instance v3, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;

    invoke-direct {v3, p1, p2, p0, v2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;-><init>(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)V

    invoke-static {v0, v2, v2, v3, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_0
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->scope:LSG;

    new-instance v3, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$2;

    invoke-direct {v3, p0, p1, p2, v2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$2;-><init>(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v0, v2, v2, v3, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1
    return-void
.end method
