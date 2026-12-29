.class public final Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatchOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LHf0;",
        "Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatchOrBuilder;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$4700()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    move-result-object v0

    invoke-direct {p0, v0}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/vungle/ads/internal/protos/Ilrd$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;-><init>()V

    return-void
.end method


# virtual methods
.method public addAllEvents(Ljava/lang/Iterable;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;",
            ">;)",
            "Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;"
        }
    .end annotation

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/Iterable;)V

    return-object p0
.end method

.method public addEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 7
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 8
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    .line 9
    invoke-virtual {p2}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p2

    check-cast p2, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    .line 10
    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public addEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 3
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 4
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public addEvents(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 5
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 6
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {p1}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p1

    check-cast p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$4900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public addEvents(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 2
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$4900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearAppSetId()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V

    return-object p0
.end method

.method public clearAppSetIdScope()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V

    return-object p0
.end method

.method public clearEvents()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V

    return-object p0
.end method

.method public clearGaid()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V

    return-object p0
.end method

.method public clearIfa()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V

    return-object p0
.end method

.method public clearOs()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V

    return-object p0
.end method

.method public getAppSetId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getAppSetId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getAppSetIdBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getAppSetIdBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getAppSetIdScope()J
    .locals 2

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getAppSetIdScope()J

    move-result-wide v0

    return-wide v0
.end method

.method public getEvents(I)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getEvents(I)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object p1

    return-object p1
.end method

.method public getEventsCount()I
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getEventsCount()I

    move-result v0

    return v0
.end method

.method public getEventsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getEventsList()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getGaid()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getGaid()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getGaidBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getGaidBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getIfa()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getIfa()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getIfaBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getIfaBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getOs()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getOs()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getOsBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getOsBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public removeEvents(I)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;I)V

    return-object p0
.end method

.method public setAppSetId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V

    return-object p0
.end method

.method public setAppSetIdBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V

    return-object p0
.end method

.method public setAppSetIdScope(J)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;J)V

    return-object p0
.end method

.method public setEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 3
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 4
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    .line 5
    invoke-virtual {p2}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p2

    check-cast p2, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    .line 6
    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$4800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public setEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 2
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$4800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public setGaid(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V

    return-object p0
.end method

.method public setGaidBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$6200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V

    return-object p0
.end method

.method public setIfa(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V

    return-object p0
.end method

.method public setIfaBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V

    return-object p0
.end method

.method public setOs(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V

    return-object p0
.end method

.method public setOsBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->access$5600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V

    return-object p0
.end method
