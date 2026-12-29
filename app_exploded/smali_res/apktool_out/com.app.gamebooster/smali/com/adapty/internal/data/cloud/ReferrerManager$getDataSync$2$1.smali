.class public final Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/installreferrer/api/InstallReferrerStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/ReferrerManager;->getDataSync(Lcom/android/installreferrer/api/InstallReferrerClient;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "com/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1",
        "Lcom/android/installreferrer/api/InstallReferrerStateListener;",
        "",
        "responseCode",
        "LTi2;",
        "onInstallReferrerSetupFinished",
        "(I)V",
        "onInstallReferrerServiceDisconnected",
        "()V",
        "adapty_release"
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
.field final synthetic $continuation:Llu;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Llu;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/ReferrerManager;


# direct methods
.method public constructor <init>(Llu;Lcom/adapty/internal/data/cloud/ReferrerManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu;",
            "Lcom/adapty/internal/data/cloud/ReferrerManager;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->$continuation:Llu;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onInstallReferrerServiceDisconnected()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->$continuation:Llu;

    invoke-interface {v0}, Llu;->isActive()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->$continuation:Llu;

    :try_start_0
    sget-object v1, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1$onInstallReferrerServiceDisconnected$1$1;->INSTANCE:Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1$onInstallReferrerServiceDisconnected$1$1;

    const/4 v2, 0x0

    invoke-interface {v0, v2, v1}, Llu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-static {v0}, Lcom/adapty/internal/data/cloud/ReferrerManager;->access$getStartConnectionSemaphore$p(Lcom/adapty/internal/data/cloud/ReferrerManager;)LaQ1;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->releaseQuietly(LaQ1;)V

    return-void
.end method

.method public onInstallReferrerSetupFinished(I)V
    .locals 5

    const-string v0, "Referrer setup finished with error code: "

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->$continuation:Llu;

    invoke-interface {v1}, Llu;->isActive()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->$continuation:Llu;

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/ReferrerManager;

    if-nez p1, :cond_0

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cloud/ReferrerManager;->access$getReferrerClient$p(Lcom/adapty/internal/data/cloud/ReferrerManager;)Lcom/android/installreferrer/api/InstallReferrerClient;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/installreferrer/api/InstallReferrerClient;->getInstallReferrer()Lcom/android/installreferrer/api/ReferrerDetails;

    move-result-object p1

    sget-object v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1$onInstallReferrerSetupFinished$1$1;->INSTANCE:Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1$onInstallReferrerSetupFinished$1$1;

    invoke-interface {v1, p1, v0}, Llu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    sget-object v2, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v3, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    iget v4, v3, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v2, v4}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v4

    if-eqz v4, :cond_1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    new-instance v2, Lcom/adapty/internal/utils/Logger$log$1;

    invoke-direct {v2, v3, p1}, Lcom/adapty/internal/utils/Logger$log$1;-><init>(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_1
    sget-object p1, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1$onInstallReferrerSetupFinished$1$3;->INSTANCE:Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1$onInstallReferrerSetupFinished$1$3;

    const/4 v0, 0x0

    invoke-interface {v1, v0, p1}, Llu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :goto_0
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-static {p1}, Lcom/adapty/internal/data/cloud/ReferrerManager;->access$getStartConnectionSemaphore$p(Lcom/adapty/internal/data/cloud/ReferrerManager;)LaQ1;

    move-result-object p1

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->releaseQuietly(LaQ1;)V

    return-void
.end method
