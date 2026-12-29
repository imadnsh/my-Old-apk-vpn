.class public Lcom/speedchecker/android/sdk/Models/Config/Command;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Models/Config/Command$DateRange;,
        Lcom/speedchecker/android/sdk/Models/Config/Command$DateRangeString;
    }
.end annotation


# instance fields
.field private areaInterval:J
    .annotation runtime LJQ1;
        value = "areaInterval"
    .end annotation
.end field

.field private command:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "command"
    .end annotation
.end field

.field private connectionType:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "connectionType"
    .end annotation
.end field

.field private count:J
    .annotation runtime LJQ1;
        value = "count"
    .end annotation
.end field

.field private excludeDateRanges:Ljava/util/ArrayList;
    .annotation runtime LJQ1;
        value = "excludeDateRanges"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command$DateRange;",
            ">;"
        }
    .end annotation
.end field

.field private excludedHourRanges:Ljava/util/ArrayList;
    .annotation runtime LJQ1;
        value = "excludedHourRanges"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command$DateRange;",
            ">;"
        }
    .end annotation
.end field

.field public excludedHourRangesHHmm:Ljava/util/ArrayList;
    .annotation runtime LJQ1;
        value = "excludedHourRangesHHmm"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command$DateRangeString;",
            ">;"
        }
    .end annotation
.end field

.field private gridInterval:J
    .annotation runtime LJQ1;
        value = "gridInterval"
    .end annotation
.end field

.field private id:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "id"
    .end annotation
.end field

.field public minTrafficMb:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "minTrafficMb"
    .end annotation
.end field

.field private runInRoaming:Z
    .annotation runtime LJQ1;
        value = "runInRoaming"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getAreaInterval()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->areaInterval:J

    return-wide v0
.end method

.method public getCommand()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->command:Ljava/lang/String;

    return-object v0
.end method

.method public getConnectionType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->connectionType:Ljava/lang/String;

    return-object v0
.end method

.method public getCount()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->count:J

    return-wide v0
.end method

.method public getGridInterval()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->gridInterval:J

    return-wide v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->id:Ljava/lang/String;

    return-object v0
.end method

.method public isAllowedByDateRange()Ljava/lang/Boolean;
    .locals 6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->excludeDateRanges:Ljava/util/ArrayList;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->excludeDateRanges:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Config/Command$DateRange;

    iget-object v4, v3, Lcom/speedchecker/android/sdk/Models/Config/Command$DateRange;->from:Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v4, v0, v4

    if-lez v4, :cond_0

    iget-object v3, v3, Lcom/speedchecker/android/sdk/Models/Config/Command$DateRange;->to:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    cmp-long v3, v0, v3

    if-gez v3, :cond_0

    const-string v0, "@ ConfigJobHelper::prepareGridTest()::Command skipped by date range"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_1
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->excludedHourRangesHHmm:Ljava/util/ArrayList;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    const/16 v2, 0xb

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    const/16 v3, 0xc

    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v1, v2}, LSw2;->w(Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Integer;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public isRunInRoaming()Z
    .locals 1

    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->runInRoaming:Z

    return v0
.end method

.method public setAreaInterval(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->areaInterval:J

    return-void
.end method

.method public setCommand(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->command:Ljava/lang/String;

    return-void
.end method

.method public setConnectionType(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->connectionType:Ljava/lang/String;

    return-void
.end method

.method public setCount(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->count:J

    return-void
.end method

.method public setGridInterval(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->gridInterval:J

    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->id:Ljava/lang/String;

    return-void
.end method

.method public setRunInRoaming(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->runInRoaming:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Command{id=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->id:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', command=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->command:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', connectionType=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->connectionType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', count="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->count:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", areaInterval="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->areaInterval:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", gridInterval="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->gridInterval:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", runInRoaming="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Command;->runInRoaming:Z

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, LGD0;->n(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
