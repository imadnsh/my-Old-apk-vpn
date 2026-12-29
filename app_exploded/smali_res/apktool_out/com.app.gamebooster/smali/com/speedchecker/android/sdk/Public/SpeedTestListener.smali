.class public interface abstract Lcom/speedchecker/android/sdk/Public/SpeedTestListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;
    }
.end annotation


# virtual methods
.method public abstract onDownloadTestFinished(D)V
.end method

.method public abstract onDownloadTestProgress(IDD)V
.end method

.method public abstract onDownloadTestStarted()V
.end method

.method public abstract onFetchServerFailed(Ljava/lang/Integer;)V
.end method

.method public abstract onFindingBestServerStarted()V
.end method

.method public abstract onPingFinished(II)V
.end method

.method public abstract onPingStarted()V
.end method

.method public abstract onTestFatalError(Ljava/lang/String;)V
.end method

.method public abstract onTestFinished(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V
.end method

.method public abstract onTestInterrupted(Ljava/lang/String;)V
.end method

.method public abstract onTestStarted()V
.end method

.method public abstract onTestWarning(Ljava/lang/String;)V
.end method

.method public abstract onUploadTestFinished(D)V
.end method

.method public abstract onUploadTestProgress(IDD)V
.end method

.method public abstract onUploadTestStarted()V
.end method
