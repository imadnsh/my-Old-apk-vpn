.class public final enum Lio/sentry/p;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/p;

.field public static final enum All:Lio/sentry/p;

.field public static final enum Attachment:Lio/sentry/p;

.field public static final enum Default:Lio/sentry/p;

.field public static final enum Error:Lio/sentry/p;

.field public static final enum Feedback:Lio/sentry/p;

.field public static final enum LogByte:Lio/sentry/p;

.field public static final enum LogItem:Lio/sentry/p;

.field public static final enum Monitor:Lio/sentry/p;

.field public static final enum Profile:Lio/sentry/p;

.field public static final enum ProfileChunk:Lio/sentry/p;

.field public static final enum ProfileChunkUi:Lio/sentry/p;

.field public static final enum Replay:Lio/sentry/p;

.field public static final enum Security:Lio/sentry/p;

.field public static final enum Session:Lio/sentry/p;

.field public static final enum Span:Lio/sentry/p;

.field public static final enum TraceMetric:Lio/sentry/p;

.field public static final enum TraceMetricByte:Lio/sentry/p;

.field public static final enum Transaction:Lio/sentry/p;

.field public static final enum Unknown:Lio/sentry/p;

.field public static final enum UserReport:Lio/sentry/p;


# instance fields
.field private final category:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lio/sentry/p;
    .locals 21

    sget-object v1, Lio/sentry/p;->All:Lio/sentry/p;

    sget-object v2, Lio/sentry/p;->Default:Lio/sentry/p;

    sget-object v3, Lio/sentry/p;->Error:Lio/sentry/p;

    sget-object v4, Lio/sentry/p;->Feedback:Lio/sentry/p;

    sget-object v5, Lio/sentry/p;->Session:Lio/sentry/p;

    sget-object v6, Lio/sentry/p;->Attachment:Lio/sentry/p;

    sget-object v7, Lio/sentry/p;->LogItem:Lio/sentry/p;

    sget-object v8, Lio/sentry/p;->LogByte:Lio/sentry/p;

    sget-object v9, Lio/sentry/p;->TraceMetric:Lio/sentry/p;

    sget-object v10, Lio/sentry/p;->TraceMetricByte:Lio/sentry/p;

    sget-object v11, Lio/sentry/p;->Monitor:Lio/sentry/p;

    sget-object v12, Lio/sentry/p;->Profile:Lio/sentry/p;

    sget-object v13, Lio/sentry/p;->ProfileChunkUi:Lio/sentry/p;

    sget-object v14, Lio/sentry/p;->ProfileChunk:Lio/sentry/p;

    sget-object v15, Lio/sentry/p;->Transaction:Lio/sentry/p;

    sget-object v16, Lio/sentry/p;->Replay:Lio/sentry/p;

    sget-object v17, Lio/sentry/p;->Span:Lio/sentry/p;

    sget-object v18, Lio/sentry/p;->Security:Lio/sentry/p;

    sget-object v19, Lio/sentry/p;->UserReport:Lio/sentry/p;

    sget-object v20, Lio/sentry/p;->Unknown:Lio/sentry/p;

    filled-new-array/range {v1 .. v20}, [Lio/sentry/p;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x0

    const-string v2, "__all__"

    const-string v3, "All"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->All:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x1

    const-string v2, "default"

    const-string v3, "Default"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Default:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x2

    const-string v2, "error"

    const-string v3, "Error"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Error:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x3

    const-string v2, "feedback"

    const-string v3, "Feedback"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Feedback:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x4

    const-string v2, "session"

    const-string v3, "Session"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Session:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x5

    const-string v2, "attachment"

    const-string v3, "Attachment"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Attachment:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x6

    const-string v2, "log_item"

    const-string v3, "LogItem"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->LogItem:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/4 v1, 0x7

    const-string v2, "log_byte"

    const-string v3, "LogByte"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->LogByte:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0x8

    const-string v2, "trace_metric"

    const-string v3, "TraceMetric"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->TraceMetric:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0x9

    const-string v2, "trace_metric_byte"

    const-string v3, "TraceMetricByte"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->TraceMetricByte:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0xa

    const-string v2, "monitor"

    const-string v3, "Monitor"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Monitor:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0xb

    const-string v2, "profile"

    const-string v3, "Profile"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Profile:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0xc

    const-string v2, "profile_chunk_ui"

    const-string v3, "ProfileChunkUi"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->ProfileChunkUi:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0xd

    const-string v2, "profile_chunk"

    const-string v3, "ProfileChunk"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->ProfileChunk:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0xe

    const-string v2, "transaction"

    const-string v3, "Transaction"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Transaction:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0xf

    const-string v2, "replay"

    const-string v3, "Replay"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Replay:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0x10

    const-string v2, "span"

    const-string v3, "Span"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Span:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0x11

    const-string v2, "security"

    const-string v3, "Security"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Security:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0x12

    const-string v2, "user_report"

    const-string v3, "UserReport"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->UserReport:Lio/sentry/p;

    new-instance v0, Lio/sentry/p;

    const/16 v1, 0x13

    const-string v2, "unknown"

    const-string v3, "Unknown"

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lio/sentry/p;->Unknown:Lio/sentry/p;

    invoke-static {}, Lio/sentry/p;->$values()[Lio/sentry/p;

    move-result-object v0

    sput-object v0, Lio/sentry/p;->$VALUES:[Lio/sentry/p;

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

    iput-object p3, p0, Lio/sentry/p;->category:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/sentry/p;
    .locals 1

    const-class v0, Lio/sentry/p;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/sentry/p;

    return-object p0
.end method

.method public static values()[Lio/sentry/p;
    .locals 1

    sget-object v0, Lio/sentry/p;->$VALUES:[Lio/sentry/p;

    invoke-virtual {v0}, [Lio/sentry/p;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/p;

    return-object v0
.end method


# virtual methods
.method public getCategory()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/p;->category:Ljava/lang/String;

    return-object v0
.end method
