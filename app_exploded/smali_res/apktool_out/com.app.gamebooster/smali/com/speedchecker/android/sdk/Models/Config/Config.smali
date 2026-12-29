.class public Lcom/speedchecker/android/sdk/Models/Config/Config;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private checkInterval:J
    .annotation runtime LJQ1;
        value = "checkInterval"
    .end annotation
.end field

.field public disabledGDPRApps:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "disabledGDPRApps"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private jobs:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "jobs"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Job;",
            ">;"
        }
    .end annotation
.end field

.field private lastModified:J
    .annotation runtime LJQ1;
        value = "lastModified"
    .end annotation
.end field

.field public launchJobs:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "launchJobs"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;",
            ">;"
        }
    .end annotation
.end field

.field private maxMobileMB:J
    .annotation runtime LJQ1;
        value = "maxMobileMB"
    .end annotation
.end field

.field private maxMobileMBPerApp:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "maxMobileMBPerApp"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;",
            ">;"
        }
    .end annotation
.end field

.field public minBatteryPercent:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "minBatteryPercent"
    .end annotation
.end field

.field public nonAppIspMb:Ljava/lang/Long;
    .annotation runtime LJQ1;
        value = "nonAppIspMb"
    .end annotation
.end field

.field private sendAdID:Z
    .annotation runtime LJQ1;
        value = "sendAdID"
    .end annotation
.end field

.field public sendSignalStrengthDetails:Z
    .annotation runtime LJQ1;
        value = "sendSignalStrengthDetails"
    .end annotation
.end field

.field private settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;
    .annotation runtime LJQ1;
        value = "settings"
    .end annotation
.end field

.field public smTrafficMb:Ljava/lang/Long;
    .annotation runtime LJQ1;
        value = "smTrafficMb"
    .end annotation
.end field

.field private version:J
    .annotation runtime LJQ1;
        value = "version"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendAdID:Z

    const/4 v1, 0x0

    .line 3
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->jobs:Ljava/util/List;

    .line 4
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->launchJobs:Ljava/util/List;

    .line 5
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    .line 6
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMBPerApp:Ljava/util/List;

    .line 7
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->disabledGDPRApps:Ljava/util/List;

    .line 8
    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendSignalStrengthDetails:Z

    return-void
.end method

.method public constructor <init>(JJJZJLjava/util/List;Lcom/speedchecker/android/sdk/Models/Config/Settings;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZJ",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Job;",
            ">;",
            "Lcom/speedchecker/android/sdk/Models/Config/Settings;",
            ")V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->launchJobs:Ljava/util/List;

    .line 11
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMBPerApp:Ljava/util/List;

    .line 12
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->disabledGDPRApps:Ljava/util/List;

    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendSignalStrengthDetails:Z

    .line 14
    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->version:J

    .line 15
    iput-wide p3, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->lastModified:J

    .line 16
    iput-wide p5, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->checkInterval:J

    .line 17
    iput-wide p8, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMB:J

    .line 18
    iput-boolean p7, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendAdID:Z

    .line 19
    iput-object p10, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->jobs:Ljava/util/List;

    .line 20
    iput-object p11, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    return-void
.end method


# virtual methods
.method public getCheckInterval()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->checkInterval:J

    return-wide v0
.end method

.method public getJobs()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Job;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->jobs:Ljava/util/List;

    return-object v0
.end method

.method public getLastModified()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->lastModified:J

    return-wide v0
.end method

.method public getLaunchJob(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;
    .locals 5

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->launchJobs:Ljava/util/List;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->appIds:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_2

    invoke-virtual {v3, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {}, Ldr2;->b()Z

    move-result v4

    if-eqz v4, :cond_1

    const-string v4, "<FREE>"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    :goto_0
    return-object v1

    :cond_3
    const/4 p1, 0x0

    return-object p1
.end method

.method public getMaxMobileMB()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMB:J

    return-wide v0
.end method

.method public getMaxMobileMBPerApp()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMBPerApp:Ljava/util/List;

    return-object v0
.end method

.method public getServersUrl(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGetServers()Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGetServers()Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/speedchecker/android/sdk/Models/Config/GetServers;->getUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGetServers()Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/speedchecker/android/sdk/Models/Config/GetServers;->getUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    return-object v0
.end method

.method public getVersion()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->version:J

    return-wide v0
.end method

.method public isLocationOptional(Ljava/lang/String;)Z
    .locals 1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/speedchecker/android/sdk/Models/Config/General;->isLocationOptional(Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public isOptionalLocationAllowedByCountry(Ljava/lang/String;)Z
    .locals 1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/speedchecker/android/sdk/Models/Config/General;->isLocationOptionalCountryAllowed(Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public isSendAdID()Z
    .locals 1

    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendAdID:Z

    return v0
.end method

.method public setCheckInterval(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->checkInterval:J

    return-void
.end method

.method public setJobs(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Job;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->jobs:Ljava/util/List;

    return-void
.end method

.method public setLastModified(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->lastModified:J

    return-void
.end method

.method public setMaxMobileMB(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMB:J

    return-void
.end method

.method public setMaxMobileMBPerApp(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMBPerApp:Ljava/util/List;

    return-void
.end method

.method public setSendAdID(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendAdID:Z

    return-void
.end method

.method public setSettings(Lcom/speedchecker/android/sdk/Models/Config/Settings;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    return-void
.end method

.method public setVersion(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->version:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Config{version="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->version:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", lastModified="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->lastModified:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", checkInterval="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->checkInterval:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", maxMobileMB="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMB:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", sendAdID="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendAdID:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", jobs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->jobs:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", settings="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->settings:Lcom/speedchecker/android/sdk/Models/Config/Settings;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", maxMobileMBPerApp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Config;->maxMobileMBPerApp:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
