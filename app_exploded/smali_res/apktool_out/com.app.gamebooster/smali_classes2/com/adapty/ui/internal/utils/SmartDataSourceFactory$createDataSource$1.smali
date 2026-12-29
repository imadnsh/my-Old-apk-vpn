.class public final Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOJ;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->createDataSource()LOJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000U\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010!\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\'\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J!\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00120\u00130\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00190\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "com/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1",
        "LOJ;",
        "LSJ;",
        "dataSpec",
        "",
        "open",
        "(LSJ;)J",
        "",
        "buffer",
        "",
        "offset",
        "length",
        "read",
        "([BII)I",
        "Landroid/net/Uri;",
        "getUri",
        "()Landroid/net/Uri;",
        "",
        "",
        "",
        "getResponseHeaders",
        "()Ljava/util/Map;",
        "LTi2;",
        "close",
        "()V",
        "Lud2;",
        "transferListener",
        "addTransferListener",
        "(Lud2;)V",
        "actual",
        "LOJ;",
        "",
        "transferListeners",
        "Ljava/util/List;",
        "adapty-ui-video_release"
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
.field private actual:LOJ;

.field final synthetic this$0:Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

.field private final transferListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lud2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->this$0:Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->transferListeners:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public addTransferListener(Lud2;)V
    .locals 1

    const-string v0, "transferListener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->transferListeners:Ljava/util/List;

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public close()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LOJ;->close()V

    :cond_0
    return-void
.end method

.method public getResponseHeaders()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, Lt00;->a:Lt00;

    :cond_1
    return-object v0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LOJ;->getUri()Landroid/net/Uri;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public open(LSJ;)J
    .locals 3

    const-string v0, "dataSpec"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LSJ;->a:Landroid/net/Uri;

    const-string v1, "dataSpec.uri"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "https"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :sswitch_1
    const-string v1, "asset"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lwi;

    iget-object v1, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->this$0:Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

    invoke-static {v1}, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->access$getContext$p(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lwi;-><init>(Landroid/content/Context;)V

    goto :goto_1

    :sswitch_2
    const-string v1, "http"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->this$0:Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->access$getCacheFactory$p(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)LGs;

    move-result-object v0

    invoke-virtual {v0}, LGs;->a()LHs;

    move-result-object v0

    goto :goto_1

    :sswitch_3
    const-string v1, "file"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, LT60;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lmm;-><init>(Z)V

    goto :goto_1

    :sswitch_4
    const-string v1, "android.resource"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance v0, Lly1;

    iget-object v1, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->this$0:Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

    invoke-static {v1}, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->access$getContext$p(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lly1;-><init>(Landroid/content/Context;)V

    goto :goto_1

    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->this$0:Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;->access$getCacheFactory$p(Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;)LGs;

    move-result-object v0

    invoke-virtual {v0}, LGs;->a()LHs;

    move-result-object v0

    :goto_1
    iput-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->transferListeners:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lud2;

    iget-object v2, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    if-eqz v2, :cond_4

    invoke-interface {v2, v1}, LOJ;->addTransferListener(Lud2;)V

    goto :goto_2

    :cond_5
    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    if-eqz v0, :cond_6

    invoke-interface {v0, p1}, LOJ;->open(LSJ;)J

    move-result-wide v0

    return-wide v0

    :cond_6
    const-wide/16 v0, -0x1

    return-wide v0

    :sswitch_data_0
    .sparse-switch
        -0x15fbb353 -> :sswitch_4
        0x2ff57c -> :sswitch_3
        0x310888 -> :sswitch_2
        0x58ceaf0 -> :sswitch_1
        0x5f008eb -> :sswitch_0
    .end sparse-switch
.end method

.method public read([BII)I
    .locals 1

    const-string v0, "buffer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory$createDataSource$1;->actual:LOJ;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method
