.class public interface abstract Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract onPingFinished(I)V
.end method

.method public abstract onPingStarted()V
.end method

.method public abstract onTestFatalError(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;)V
.end method

.method public abstract onTestFinished(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;)V
.end method

.method public abstract onTestInterrupted(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;)V
.end method

.method public abstract onTestProgress(IDD)V
.end method

.method public abstract onTestStarted()V
.end method

.method public abstract onTestWarning(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;)V
.end method
