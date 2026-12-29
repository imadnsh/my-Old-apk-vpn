.class public final Ltw2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public final synthetic e:J

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ltw2;->a:Ljava/lang/String;

    iput p5, p0, Ltw2;->b:I

    iput-wide p3, p0, Ltw2;->c:J

    iput-object p8, p0, Ltw2;->d:Lcom/speedchecker/android/sdk/Public/PayloadType;

    iput-wide p6, p0, Ltw2;->e:J

    iput-object p1, p0, Ltw2;->f:Landroid/content/Context;

    iput-object p9, p0, Ltw2;->g:Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-wide v0, p0, Ltw2;->e:J

    const-string v2, "PROBE|id=VOIP-UI-TEST<CMD>"

    const-string v3, "VOIP|serverIP="

    const/4 v4, 0x0

    filled-new-array {v4}, [Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;

    move-result-object v4

    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Ltw2;->a:Ljava/lang/String;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|callAttemptCount="

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, p0, Ltw2;->b:I

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "|callDuration="

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v6, p0, Ltw2;->c:J

    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "|payloadTypeValue="

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Ltw2;->d:Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getValue()I

    move-result v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "|sipTimeout="

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "|rtpTimeout="

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lvx2;

    invoke-direct {v1}, Lvx2;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Lvx2;->a:Ljava/lang/String;

    const-string v0, "logc"

    iput-object v0, v1, Lvx2;->b:Ljava/lang/String;

    iget-object v0, p0, Ltw2;->f:Landroid/content/Context;

    new-instance v2, LhL1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object p0, v2, LhL1;->b:Ljava/lang/Object;

    iput-object v4, v2, LhL1;->a:Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lxy2;->b(Landroid/content/Context;Lvx2;LhL1;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    const/4 v0, 0x0

    aget-object v0, v4, v0

    iget-object v1, p0, Ltw2;->g:Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;

    if-eqz v0, :cond_0

    if-eqz v1, :cond_1

    invoke-interface {v1, v0}, Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;->onResult(Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;)V

    goto :goto_1

    :cond_0
    if-eqz v1, :cond_1

    const-string v0, "Something went wrong. Result is empty."

    invoke-interface {v1, v0}, Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;->onFatalError(Ljava/lang/String;)V

    :cond_1
    :goto_1
    return-void
.end method
