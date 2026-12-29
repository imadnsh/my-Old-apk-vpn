.class public final Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatchOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/vungle/ads/internal/protos/Ilrd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "IlrdBatch"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/e;",
        "Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatchOrBuilder;"
    }
.end annotation


# static fields
.field public static final APP_SET_ID_FIELD_NUMBER:I = 0x5

.field public static final APP_SET_ID_SCOPE_FIELD_NUMBER:I = 0x6

.field private static final DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

.field public static final EVENTS_FIELD_NUMBER:I = 0x1

.field public static final GAID_FIELD_NUMBER:I = 0x4

.field public static final IFA_FIELD_NUMBER:I = 0x3

.field public static final OS_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private appSetIdScope_:J

.field private appSetId_:Ljava/lang/String;

.field private events_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private gaid_:Ljava/lang/String;

.field private ifa_:Ljava/lang/String;

.field private os_:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-direct {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    const-class v1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    const-string v0, ""

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->os_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ifa_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->gaid_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetId_:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$4700()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object v0
.end method

.method public static synthetic access$4800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-void
.end method

.method public static synthetic access$4900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->addEvents(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-void
.end method

.method public static synthetic access$5000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->addEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-void
.end method

.method public static synthetic access$5100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/Iterable;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->addAllEvents(Ljava/lang/Iterable;)V

    return-void
.end method

.method public static synthetic access$5200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->clearEvents()V

    return-void
.end method

.method public static synthetic access$5300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;I)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->removeEvents(I)V

    return-void
.end method

.method public static synthetic access$5400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setOs(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$5500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->clearOs()V

    return-void
.end method

.method public static synthetic access$5600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setOsBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$5700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setIfa(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$5800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->clearIfa()V

    return-void
.end method

.method public static synthetic access$5900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setIfaBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$6000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setGaid(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$6100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->clearGaid()V

    return-void
.end method

.method public static synthetic access$6200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setGaidBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$6300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setAppSetId(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$6400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->clearAppSetId()V

    return-void
.end method

.method public static synthetic access$6500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setAppSetIdBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$6600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;J)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->setAppSetIdScope(J)V

    return-void
.end method

.method public static synthetic access$6700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->clearAppSetIdScope()V

    return-void
.end method

.method private addAllEvents(Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ensureEventsIsMutable()V

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-static {p1, v0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method private addEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 1

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ensureEventsIsMutable()V

    .line 6
    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    return-void
.end method

.method private addEvents(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ensureEventsIsMutable()V

    .line 3
    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private clearAppSetId()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getAppSetId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetId_:Ljava/lang/String;

    return-void
.end method

.method private clearAppSetIdScope()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetIdScope_:J

    return-void
.end method

.method private clearEvents()V
    .locals 1

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    return-void
.end method

.method private clearGaid()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getGaid()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->gaid_:Ljava/lang/String;

    return-void
.end method

.method private clearIfa()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getIfa()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ifa_:Ljava/lang/String;

    return-void
.end method

.method private clearOs()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->getOs()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->os_:Ljava/lang/String;

    return-void
.end method

.method private ensureEventsIsMutable()V
    .locals 2

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    :cond_0
    return-void
.end method

.method public static getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object v0
.end method

.method public static newBuilder()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    return-object v0
.end method

.method public static newBuilder(Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0, p0}, Lcom/google/protobuf/e;->createBuilder(Lcom/google/protobuf/e;)LHf0;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseDelimitedFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseDelimitedFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Ldz;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ldz;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Ldz;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 10
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 8
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom(Lus;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;[B)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parseFrom([BLW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;[BLW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static parser()LWl1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LWl1;"
        }
    .end annotation

    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->getParserForType()LWl1;

    move-result-object v0

    return-object v0
.end method

.method private removeEvents(I)V
    .locals 1

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ensureEventsIsMutable()V

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    return-void
.end method

.method private setAppSetId(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetId_:Ljava/lang/String;

    return-void
.end method

.method private setAppSetIdBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetId_:Ljava/lang/String;

    return-void
.end method

.method private setAppSetIdScope(J)V
    .locals 0

    iput-wide p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetIdScope_:J

    return-void
.end method

.method private setEvents(ILcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 1

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ensureEventsIsMutable()V

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private setGaid(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->gaid_:Ljava/lang/String;

    return-void
.end method

.method private setGaidBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->gaid_:Ljava/lang/String;

    return-void
.end method

.method private setIfa(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ifa_:Ljava/lang/String;

    return-void
.end method

.method private setIfaBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ifa_:Ljava/lang/String;

    return-void
.end method

.method private setOs(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->os_:Ljava/lang/String;

    return-void
.end method

.method private setOsBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->os_:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 p2, 0x0

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object p1

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p1

    :pswitch_2
    new-instance p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    invoke-direct {p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;-><init>(Lcom/vungle/ads/internal/protos/Ilrd$1;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    invoke-direct {p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "events_"

    const-class v1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    const-string v2, "os_"

    const-string v3, "ifa_"

    const-string v4, "gaid_"

    const-string v5, "appSetId_"

    const-string v6, "appSetIdScope_"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    const-string p3, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002\u0208\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0002"

    invoke-static {p2, p3, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_5
    return-object p2

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getAppSetId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetId_:Ljava/lang/String;

    return-object v0
.end method

.method public getAppSetIdBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetId_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getAppSetIdScope()J
    .locals 2

    iget-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->appSetIdScope_:J

    return-wide v0
.end method

.method public getEvents(I)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p1
.end method

.method public getEventsCount()I
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0}, Ljava/util/List;->size()I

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

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    return-object v0
.end method

.method public getEventsOrBuilder(I)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;

    return-object p1
.end method

.method public getEventsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->events_:Lky0;

    return-object v0
.end method

.method public getGaid()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->gaid_:Ljava/lang/String;

    return-object v0
.end method

.method public getGaidBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->gaid_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getIfa()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ifa_:Ljava/lang/String;

    return-object v0
.end method

.method public getIfaBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->ifa_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getOs()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->os_:Ljava/lang/String;

    return-object v0
.end method

.method public getOsBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->os_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method
