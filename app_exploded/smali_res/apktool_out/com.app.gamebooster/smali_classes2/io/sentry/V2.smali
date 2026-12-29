.class public final enum Lio/sentry/V2;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/V2;

.field public static final enum BUFFER:Lio/sentry/V2;

.field public static final enum SESSION:Lio/sentry/V2;


# direct methods
.method private static synthetic $values()[Lio/sentry/V2;
    .locals 2

    sget-object v0, Lio/sentry/V2;->SESSION:Lio/sentry/V2;

    sget-object v1, Lio/sentry/V2;->BUFFER:Lio/sentry/V2;

    filled-new-array {v0, v1}, [Lio/sentry/V2;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/sentry/V2;

    const-string v1, "SESSION"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/sentry/V2;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/V2;->SESSION:Lio/sentry/V2;

    new-instance v0, Lio/sentry/V2;

    const-string v1, "BUFFER"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lio/sentry/V2;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/sentry/V2;->BUFFER:Lio/sentry/V2;

    invoke-static {}, Lio/sentry/V2;->$values()[Lio/sentry/V2;

    move-result-object v0

    sput-object v0, Lio/sentry/V2;->$VALUES:[Lio/sentry/V2;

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

.method public static valueOf(Ljava/lang/String;)Lio/sentry/V2;
    .locals 1

    const-class v0, Lio/sentry/V2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/sentry/V2;

    return-object p0
.end method

.method public static values()[Lio/sentry/V2;
    .locals 1

    sget-object v0, Lio/sentry/V2;->$VALUES:[Lio/sentry/V2;

    invoke-virtual {v0}, [Lio/sentry/V2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/V2;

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

    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p2

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    return-void
.end method
