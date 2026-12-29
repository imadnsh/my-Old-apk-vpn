.class public final enum Lio/sentry/s2;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/s2;

.field public static final enum Attachment:Lio/sentry/s2;

.field public static final enum CheckIn:Lio/sentry/s2;

.field public static final enum ClientReport:Lio/sentry/s2;

.field public static final enum Event:Lio/sentry/s2;

.field public static final enum Feedback:Lio/sentry/s2;

.field public static final enum Log:Lio/sentry/s2;

.field public static final enum Profile:Lio/sentry/s2;

.field public static final enum ProfileChunk:Lio/sentry/s2;

.field public static final enum ReplayEvent:Lio/sentry/s2;

.field public static final enum ReplayRecording:Lio/sentry/s2;

.field public static final enum ReplayVideo:Lio/sentry/s2;

.field public static final enum Session:Lio/sentry/s2;

.field public static final enum Span:Lio/sentry/s2;

.field public static final enum TraceMetric:Lio/sentry/s2;

.field public static final enum Transaction:Lio/sentry/s2;

.field public static final enum Unknown:Lio/sentry/s2;

.field public static final enum UserFeedback:Lio/sentry/s2;


# instance fields
.field private final itemType:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lio/sentry/s2;
    .locals 18

    sget-object v1, Lio/sentry/s2;->Session:Lio/sentry/s2;

    sget-object v2, Lio/sentry/s2;->Event:Lio/sentry/s2;

    sget-object v3, Lio/sentry/s2;->UserFeedback:Lio/sentry/s2;

    sget-object v4, Lio/sentry/s2;->Attachment:Lio/sentry/s2;

    sget-object v5, Lio/sentry/s2;->Transaction:Lio/sentry/s2;

    sget-object v6, Lio/sentry/s2;->Profile:Lio/sentry/s2;

    sget-object v7, Lio/sentry/s2;->ProfileChunk:Lio/sentry/s2;

    sget-object v8, Lio/sentry/s2;->ClientReport:Lio/sentry/s2;

    sget-object v9, Lio/sentry/s2;->ReplayEvent:Lio/sentry/s2;

    sget-object v10, Lio/sentry/s2;->ReplayRecording:Lio/sentry/s2;

    sget-object v11, Lio/sentry/s2;->ReplayVideo:Lio/sentry/s2;

    sget-object v12, Lio/sentry/s2;->CheckIn:Lio/sentry/s2;

    sget-object v13, Lio/sentry/s2;->Feedback:Lio/sentry/s2;

    sget-object v14, Lio/sentry/s2;->Log:Lio/sentry/s2;

    sget-object v15, Lio/sentry/s2;->TraceMetric:Lio/sentry/s2;

    sget-object v16, Lio/sentry/s2;->Span:Lio/sentry/s2;

    sget-object v17, Lio/sentry/s2;->Unknown:Lio/sentry/s2;

    filled-new-array/range {v1 .. v17}, [Lio/sentry/s2;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x0

    const-string v2, "session"

    const-string v3, "Session"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Session:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x1

    const-string v2, "event"

    const-string v3, "Event"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Event:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x2

    const-string v2, "user_report"

    const-string v3, "UserFeedback"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->UserFeedback:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x3

    const-string v2, "attachment"

    const-string v3, "Attachment"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Attachment:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x4

    const-string v2, "transaction"

    const-string v3, "Transaction"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Transaction:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x5

    const-string v2, "profile"

    const-string v3, "Profile"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Profile:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x6

    const-string v2, "profile_chunk"

    const-string v3, "ProfileChunk"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->ProfileChunk:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/4 v1, 0x7

    const-string v2, "client_report"

    const-string v3, "ClientReport"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->ClientReport:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0x8

    const-string v2, "replay_event"

    const-string v3, "ReplayEvent"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->ReplayEvent:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0x9

    const-string v2, "replay_recording"

    const-string v3, "ReplayRecording"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->ReplayRecording:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0xa

    const-string v2, "replay_video"

    const-string v3, "ReplayVideo"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->ReplayVideo:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0xb

    const-string v2, "check_in"

    const-string v3, "CheckIn"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->CheckIn:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0xc

    const-string v2, "feedback"

    const-string v3, "Feedback"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Feedback:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0xd

    const-string v2, "log"

    const-string v3, "Log"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Log:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0xe

    const-string v2, "trace_metric"

    const-string v3, "TraceMetric"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->TraceMetric:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0xf

    const-string v2, "span"

    const-string v3, "Span"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Span:Lio/sentry/s2;

    new-instance v0, Lio/sentry/s2;

    const/16 v1, 0x10

    const-string v2, "__unknown__"

    const-string v3, "Unknown"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/s2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/s2;->Unknown:Lio/sentry/s2;

    invoke-static {}, Lio/sentry/s2;->$values()[Lio/sentry/s2;

    move-result-object v0

    sput-object v0, Lio/sentry/s2;->$VALUES:[Lio/sentry/s2;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lio/sentry/s2;->itemType:Ljava/lang/String;

    return-void
.end method

.method public static resolve(Ljava/lang/Object;)Lio/sentry/s2;
    .locals 2

    instance-of v0, p0, Lio/sentry/k2;

    if-eqz v0, :cond_1

    check-cast p0, Lio/sentry/k2;

    iget-object p0, p0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    const-string v0, "feedback"

    const-class v1, Lio/sentry/protocol/k;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lio/sentry/protocol/k;

    if-nez p0, :cond_0

    sget-object p0, Lio/sentry/s2;->Event:Lio/sentry/s2;

    return-object p0

    :cond_0
    sget-object p0, Lio/sentry/s2;->Feedback:Lio/sentry/s2;

    return-object p0

    :cond_1
    instance-of v0, p0, Lio/sentry/protocol/F;

    if-eqz v0, :cond_2

    sget-object p0, Lio/sentry/s2;->Transaction:Lio/sentry/s2;

    return-object p0

    :cond_2
    instance-of v0, p0, Lio/sentry/f3;

    if-eqz v0, :cond_3

    sget-object p0, Lio/sentry/s2;->Session:Lio/sentry/s2;

    return-object p0

    :cond_3
    instance-of p0, p0, Lio/sentry/clientreport/b;

    if-eqz p0, :cond_4

    sget-object p0, Lio/sentry/s2;->ClientReport:Lio/sentry/s2;

    return-object p0

    :cond_4
    sget-object p0, Lio/sentry/s2;->Attachment:Lio/sentry/s2;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/sentry/s2;
    .locals 1

    const-class v0, Lio/sentry/s2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/sentry/s2;

    return-object p0
.end method

.method public static valueOfLabel(Ljava/lang/String;)Lio/sentry/s2;
    .locals 5

    invoke-static {}, Lio/sentry/s2;->values()[Lio/sentry/s2;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    iget-object v4, v3, Lio/sentry/s2;->itemType:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    sget-object p0, Lio/sentry/s2;->Unknown:Lio/sentry/s2;

    return-object p0
.end method

.method public static values()[Lio/sentry/s2;
    .locals 1

    sget-object v0, Lio/sentry/s2;->$VALUES:[Lio/sentry/s2;

    invoke-virtual {v0}, [Lio/sentry/s2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/s2;

    return-object v0
.end method


# virtual methods
.method public getItemType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/s2;->itemType:Ljava/lang/String;

    return-object v0
.end method

.method public serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object p2, p0, Lio/sentry/s2;->itemType:Ljava/lang/String;

    invoke-interface {p1, p2}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    return-void
.end method
