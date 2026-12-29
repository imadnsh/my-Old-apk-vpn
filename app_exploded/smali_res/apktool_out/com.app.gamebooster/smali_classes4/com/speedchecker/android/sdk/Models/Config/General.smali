.class public Lcom/speedchecker/android/sdk/Models/Config/General;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private alarmWakeupIntervalPerApp:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "alarmWakeupIntervalPerApp"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;",
            ">;"
        }
    .end annotation
.end field

.field private configDisabledPerApp:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "configDisabledPerApp"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private optionalLocationCountries:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "optionalLocationCountries"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private optionalLocationPerApp:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "optionalLocationPerApp"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private passiveDisabledPerApp:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "passiveDisabledPerApp"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->alarmWakeupIntervalPerApp:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->configDisabledPerApp:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->passiveDisabledPerApp:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->optionalLocationPerApp:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->optionalLocationCountries:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public getPackageAlarmWakeupInterval(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->alarmWakeupIntervalPerApp:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->alarmWakeupIntervalPerApp:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;->getAppId()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;->getAppId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public isConfigDisabled(Ljava/lang/String;)Z
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->configDisabledPerApp:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->configDisabledPerApp:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {p1, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public isLocationOptional(Ljava/lang/String;)Z
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->optionalLocationPerApp:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->optionalLocationPerApp:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {p1, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public isLocationOptionalCountryAllowed(Ljava/lang/String;)Z
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->optionalLocationCountries:Ljava/util/List;

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->optionalLocationCountries:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    return v1

    :cond_1
    const/4 p1, 0x0

    return p1

    :cond_2
    return v1
.end method

.method public isPassiveDisabled(Ljava/lang/String;)Z
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->passiveDisabledPerApp:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->passiveDisabledPerApp:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {p1, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "General{alarmWakeupIntervalPerApp="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/General;->alarmWakeupIntervalPerApp:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
