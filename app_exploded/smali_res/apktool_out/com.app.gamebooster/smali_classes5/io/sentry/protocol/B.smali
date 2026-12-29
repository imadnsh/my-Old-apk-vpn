.class public final enum Lio/sentry/protocol/B;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/protocol/B;

.field public static final enum ALL:Lio/sentry/protocol/B;

.field public static final enum ALL_BUT_FIRST:Lio/sentry/protocol/B;

.field public static final enum AUTO:Lio/sentry/protocol/B;

.field public static final enum NONE:Lio/sentry/protocol/B;


# direct methods
.method private static synthetic $values()[Lio/sentry/protocol/B;
    .locals 4

    sget-object v0, Lio/sentry/protocol/B;->AUTO:Lio/sentry/protocol/B;

    sget-object v1, Lio/sentry/protocol/B;->ALL:Lio/sentry/protocol/B;

    sget-object v2, Lio/sentry/protocol/B;->ALL_BUT_FIRST:Lio/sentry/protocol/B;

    sget-object v3, Lio/sentry/protocol/B;->NONE:Lio/sentry/protocol/B;

    filled-new-array {v0, v1, v2, v3}, [Lio/sentry/protocol/B;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/sentry/protocol/B;

    const-string v1, "AUTO"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/sentry/protocol/B;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/protocol/B;->AUTO:Lio/sentry/protocol/B;

    new-instance v0, Lio/sentry/protocol/B;

    const-string v1, "ALL"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lio/sentry/protocol/B;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/protocol/B;->ALL:Lio/sentry/protocol/B;

    new-instance v0, Lio/sentry/protocol/B;

    const-string v1, "ALL_BUT_FIRST"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lio/sentry/protocol/B;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/protocol/B;->ALL_BUT_FIRST:Lio/sentry/protocol/B;

    new-instance v0, Lio/sentry/protocol/B;

    const-string v1, "NONE"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lio/sentry/protocol/B;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/protocol/B;->NONE:Lio/sentry/protocol/B;

    invoke-static {}, Lio/sentry/protocol/B;->$values()[Lio/sentry/protocol/B;

    move-result-object v0

    sput-object v0, Lio/sentry/protocol/B;->$VALUES:[Lio/sentry/protocol/B;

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

.method public static valueOf(Ljava/lang/String;)Lio/sentry/protocol/B;
    .locals 1

    const-class v0, Lio/sentry/protocol/B;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/sentry/protocol/B;

    return-object p0
.end method

.method public static values()[Lio/sentry/protocol/B;
    .locals 1

    sget-object v0, Lio/sentry/protocol/B;->$VALUES:[Lio/sentry/protocol/B;

    invoke-virtual {v0}, [Lio/sentry/protocol/B;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/protocol/B;

    return-object v0
.end method


# virtual methods
.method public serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    return-void
.end method
