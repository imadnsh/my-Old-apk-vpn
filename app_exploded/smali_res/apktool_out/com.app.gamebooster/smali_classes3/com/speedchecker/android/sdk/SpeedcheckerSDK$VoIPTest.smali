.class public final Lcom/speedchecker/android/sdk/SpeedcheckerSDK$VoIPTest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/SpeedcheckerSDK;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "VoIPTest"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static startTest(Landroid/content/Context;JIJLcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V
    .locals 9

    .line 2
    const-string v1, "159.223.21.76"

    sget-object v7, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    move-object v0, p0

    move-wide v2, p1

    move v4, p3

    move-wide v5, p4

    move-object v8, p6

    invoke-static/range {v0 .. v8}, LFw2;->a(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V

    return-void
.end method

.method public static startTest(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V
    .locals 9

    const-wide/16 v5, 0x2710

    .line 3
    sget-object v7, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    const-string v1, "159.223.21.76"

    const-wide/16 v2, 0x7d0

    const/4 v4, 0x3

    move-object v0, p0

    move-object v8, p1

    invoke-static/range {v0 .. v8}, LFw2;->a(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V

    return-void
.end method

.method public static startTest(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, LFw2;->a(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V

    return-void
.end method
