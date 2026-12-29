.class public final enum Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/Models/DebugCounters;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Counter"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum DB_CLEAR_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum DB_CLEAR_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum DB_CLEAR_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum DB_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum DB_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum DB_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum SENT_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum SENT_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

.field public static final enum SENT_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;


# direct methods
.method private static synthetic $values()[Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;
    .locals 9

    sget-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v1, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v2, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v3, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v4, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v5, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v6, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v7, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    sget-object v8, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    filled-new-array/range {v0 .. v8}, [Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "DB_CLEAR_LOG_PM"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "DB_CLEAR_LOG_C"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "DB_CLEAR_LOG_S"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "DB_LOG_PM"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "DB_LOG_C"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "DB_LOG_S"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "SENT_LOG_PM"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "SENT_LOG_C"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    const-string v1, "SENT_LOG_S"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->SENT_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    invoke-static {}, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->$values()[Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->$VALUES:[Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;
    .locals 1

    const-class v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    return-object p0
.end method

.method public static values()[Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->$VALUES:[Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    invoke-virtual {v0}, [Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    return-object v0
.end method
