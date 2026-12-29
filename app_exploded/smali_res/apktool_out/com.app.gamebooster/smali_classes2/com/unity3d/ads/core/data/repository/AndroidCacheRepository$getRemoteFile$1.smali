.class final Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository$getRemoteFile$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository"
    f = "AndroidCacheRepository.kt"
    l = {
        0x93
    }
    m = "getRemoteFile"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;->getRemoteFile(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;IILHe0;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository$getRemoteFile$1;->this$0:Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository$getRemoteFile$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository$getRemoteFile$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository$getRemoteFile$1;->label:I

    iget-object v0, p0, Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository$getRemoteFile$1;->this$0:Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v7, p0

    invoke-static/range {v0 .. v7}, Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;->access$getRemoteFile(Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;IILHe0;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
