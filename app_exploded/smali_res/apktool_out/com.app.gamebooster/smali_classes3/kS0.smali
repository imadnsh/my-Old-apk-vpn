.class public final enum LkS0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LkS0$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LkS0;

.field public static final Companion:LkS0$a;

.field public static final enum DEBUG:LkS0;

.field public static final enum ERROR:LkS0;

.field public static final enum FATAL:LkS0;

.field public static final enum INFO:LkS0;

.field public static final enum TRACE:LkS0;

.field public static final enum WARN:LkS0;


# instance fields
.field private final severityNumber:I

.field private final severityText:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LkS0;

    const-string v1, "TRACE"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3, v1}, LkS0;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    sput-object v0, LkS0;->TRACE:LkS0;

    new-instance v1, LkS0;

    const-string v2, "DEBUG"

    const/4 v4, 0x5

    invoke-direct {v1, v2, v3, v4, v2}, LkS0;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    sput-object v1, LkS0;->DEBUG:LkS0;

    new-instance v2, LkS0;

    const/4 v3, 0x2

    const/16 v5, 0x9

    const-string v6, "INFO"

    invoke-direct {v2, v6, v3, v5, v6}, LkS0;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    sput-object v2, LkS0;->INFO:LkS0;

    new-instance v3, LkS0;

    const/4 v5, 0x3

    const/16 v6, 0xd

    const-string v7, "WARN"

    invoke-direct {v3, v7, v5, v6, v7}, LkS0;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    sput-object v3, LkS0;->WARN:LkS0;

    move v5, v4

    new-instance v4, LkS0;

    const/4 v6, 0x4

    const/16 v7, 0x11

    const-string v8, "ERROR"

    invoke-direct {v4, v8, v6, v7, v8}, LkS0;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    sput-object v4, LkS0;->ERROR:LkS0;

    move v6, v5

    new-instance v5, LkS0;

    const-string v7, "FATAL"

    const/16 v8, 0x15

    invoke-direct {v5, v7, v6, v8, v7}, LkS0;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    sput-object v5, LkS0;->FATAL:LkS0;

    filled-new-array/range {v0 .. v5}, [LkS0;

    move-result-object v0

    sput-object v0, LkS0;->$VALUES:[LkS0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LkS0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LkS0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LkS0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LkS0;->Companion:LkS0$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LkS0;->severityNumber:I

    iput-object p4, p0, LkS0;->severityText:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LkS0;
    .locals 1

    const-class v0, LkS0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LkS0;

    return-object p0
.end method

.method public static values()[LkS0;
    .locals 1

    sget-object v0, LkS0;->$VALUES:[LkS0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LkS0;

    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, LkS0;->severityNumber:I

    return v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LkS0;->severityText:Ljava/lang/String;

    return-object v0
.end method
