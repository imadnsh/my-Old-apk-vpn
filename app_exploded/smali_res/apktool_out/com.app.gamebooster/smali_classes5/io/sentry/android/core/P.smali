.class public abstract synthetic Lio/sentry/android/core/P;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Landroid/net/NetworkCapabilities;)I
    .locals 0

    invoke-virtual {p0}, Landroid/net/NetworkCapabilities;->getSignalStrength()I

    move-result p0

    return p0
.end method

.method public static bridge synthetic b(Landroid/app/ActivityManager$RecentTaskInfo;)Landroid/content/Intent;
    .locals 0

    iget-object p0, p0, Landroid/app/ActivityManager$RecentTaskInfo;->baseIntent:Landroid/content/Intent;

    return-object p0
.end method

.method public static bridge synthetic c(Landroid/graphics/text/MeasuredText;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/text/MeasuredText;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
