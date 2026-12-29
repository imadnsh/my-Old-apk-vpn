.class public final enum Ljv0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljv0$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Ljv0;

.field public static final Companion:Ljv0$a;

.field public static final enum IAM:Ljv0;

.field public static final enum NOTIFICATION:Ljv0;


# instance fields
.field private final nameValue:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Ljv0;

    const/4 v1, 0x0

    const-string v2, "iam"

    const-string v3, "IAM"

    invoke-direct {v0, v3, v1, v2}, Ljv0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Ljv0;->IAM:Ljv0;

    new-instance v1, Ljv0;

    const/4 v2, 0x1

    const-string v3, "notification"

    const-string v4, "NOTIFICATION"

    invoke-direct {v1, v4, v2, v3}, Ljv0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Ljv0;->NOTIFICATION:Ljv0;

    filled-new-array {v0, v1}, [Ljv0;

    move-result-object v0

    sput-object v0, Ljv0;->$VALUES:[Ljv0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Ljv0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, Ljv0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljv0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ljv0;->Companion:Ljv0$a;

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

    iput-object p3, p0, Ljv0;->nameValue:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljv0;
    .locals 1

    const-class v0, Ljv0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ljv0;

    return-object p0
.end method

.method public static values()[Ljv0;
    .locals 1

    sget-object v0, Ljv0;->$VALUES:[Ljv0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljv0;

    return-object v0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Z
    .locals 1

    iget-object v0, p0, Ljv0;->nameValue:Ljava/lang/String;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Ljv0;->nameValue:Ljava/lang/String;

    return-object v0
.end method
