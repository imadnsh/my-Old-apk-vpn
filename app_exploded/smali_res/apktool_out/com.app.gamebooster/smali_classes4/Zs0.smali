.class public final enum LZs0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZs0$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LZs0;

.field public static final enum BROWSER:LZs0;

.field public static final Companion:LZs0$a;

.field public static final enum IN_APP_WEBVIEW:LZs0;

.field public static final enum REPLACE_CONTENT:LZs0;


# instance fields
.field private final text:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LZs0;

    const/4 v1, 0x0

    const-string v2, "webview"

    const-string v3, "IN_APP_WEBVIEW"

    invoke-direct {v0, v3, v1, v2}, LZs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LZs0;->IN_APP_WEBVIEW:LZs0;

    new-instance v1, LZs0;

    const/4 v2, 0x1

    const-string v3, "browser"

    const-string v4, "BROWSER"

    invoke-direct {v1, v4, v2, v3}, LZs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LZs0;->BROWSER:LZs0;

    new-instance v2, LZs0;

    const/4 v3, 0x2

    const-string v4, "replacement"

    const-string v5, "REPLACE_CONTENT"

    invoke-direct {v2, v5, v3, v4}, LZs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LZs0;->REPLACE_CONTENT:LZs0;

    filled-new-array {v0, v1, v2}, [LZs0;

    move-result-object v0

    sput-object v0, LZs0;->$VALUES:[LZs0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LZs0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LZs0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LZs0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LZs0;->Companion:LZs0$a;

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

    iput-object p3, p0, LZs0;->text:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(LZs0;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, LZs0;->text:Ljava/lang/String;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LZs0;
    .locals 1

    const-class v0, LZs0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZs0;

    return-object p0
.end method

.method public static values()[LZs0;
    .locals 1

    sget-object v0, LZs0;->$VALUES:[LZs0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZs0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LZs0;->text:Ljava/lang/String;

    return-object v0
.end method
