.class public final enum Lio/sentry/S;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/S;

.field public static final enum CONNECTED:Lio/sentry/S;

.field public static final enum DISCONNECTED:Lio/sentry/S;

.field public static final enum NO_PERMISSION:Lio/sentry/S;

.field public static final enum UNKNOWN:Lio/sentry/S;


# direct methods
.method private static synthetic $values()[Lio/sentry/S;
    .locals 4

    sget-object v0, Lio/sentry/S;->UNKNOWN:Lio/sentry/S;

    sget-object v1, Lio/sentry/S;->CONNECTED:Lio/sentry/S;

    sget-object v2, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    sget-object v3, Lio/sentry/S;->NO_PERMISSION:Lio/sentry/S;

    filled-new-array {v0, v1, v2, v3}, [Lio/sentry/S;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/sentry/S;

    const-string v1, "UNKNOWN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/sentry/S;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/S;->UNKNOWN:Lio/sentry/S;

    new-instance v0, Lio/sentry/S;

    const-string v1, "CONNECTED"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lio/sentry/S;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/S;->CONNECTED:Lio/sentry/S;

    new-instance v0, Lio/sentry/S;

    const-string v1, "DISCONNECTED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lio/sentry/S;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    new-instance v0, Lio/sentry/S;

    const-string v1, "NO_PERMISSION"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lio/sentry/S;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/S;->NO_PERMISSION:Lio/sentry/S;

    invoke-static {}, Lio/sentry/S;->$values()[Lio/sentry/S;

    move-result-object v0

    sput-object v0, Lio/sentry/S;->$VALUES:[Lio/sentry/S;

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

.method public static valueOf(Ljava/lang/String;)Lio/sentry/S;
    .locals 1

    const-class v0, Lio/sentry/S;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/sentry/S;

    return-object p0
.end method

.method public static values()[Lio/sentry/S;
    .locals 1

    sget-object v0, Lio/sentry/S;->$VALUES:[Lio/sentry/S;

    invoke-virtual {v0}, [Lio/sentry/S;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/S;

    return-object v0
.end method
