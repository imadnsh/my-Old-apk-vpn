.class public final Lcom/adapty/internal/crossplatform/AdaptyUIMediaCacheConfigurationDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyUIMediaCacheConfigurationDeserializer;",
        "LMB0;",
        "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;
    .locals 2

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 2
    :try_start_0
    instance-of p3, p1, LgC0;

    if-eqz p3, :cond_0

    check-cast p1, LgC0;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    move-object p1, p2

    :goto_0
    if-eqz p1, :cond_1

    const-string p3, "disk_storage_size_limit"

    invoke-virtual {p1, p3}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LlC0;->m()Ljava/lang/Number;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_1
    move-object p1, p2

    goto :goto_2

    .line 3
    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 4
    :goto_2
    instance-of p3, p1, LiI1;

    if-eqz p3, :cond_2

    goto :goto_3

    :cond_2
    move-object p2, p1

    .line 5
    :goto_3
    check-cast p2, Ljava/lang/Long;

    .line 6
    new-instance p1, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Builder;

    invoke-direct {p1}, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Builder;-><init>()V

    if-nez p2, :cond_3

    goto :goto_4

    .line 7
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    invoke-virtual {p1, p2, p3}, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Builder;->overrideDiskStorageSizeLimit(J)Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Builder;

    move-result-object p1

    .line 8
    :goto_4
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Builder;->build()Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyUIMediaCacheConfigurationDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;

    move-result-object p1

    return-object p1
.end method
