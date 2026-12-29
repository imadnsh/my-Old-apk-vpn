.class public final enum Llt0$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llt0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Llt0$a;

.field public static final enum ERROR:Llt0$a;

.field public static final enum LOCATION_PERMISSIONS_MISSING_MANIFEST:Llt0$a;

.field public static final enum PERMISSION_DENIED:Llt0$a;

.field public static final enum PERMISSION_GRANTED:Llt0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Llt0$a;

    const-string v1, "PERMISSION_GRANTED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llt0$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llt0$a;->PERMISSION_GRANTED:Llt0$a;

    new-instance v1, Llt0$a;

    const-string v2, "PERMISSION_DENIED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Llt0$a;-><init>(Ljava/lang/String;I)V

    sput-object v1, Llt0$a;->PERMISSION_DENIED:Llt0$a;

    new-instance v2, Llt0$a;

    const-string v3, "LOCATION_PERMISSIONS_MISSING_MANIFEST"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Llt0$a;-><init>(Ljava/lang/String;I)V

    sput-object v2, Llt0$a;->LOCATION_PERMISSIONS_MISSING_MANIFEST:Llt0$a;

    new-instance v3, Llt0$a;

    const-string v4, "ERROR"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Llt0$a;-><init>(Ljava/lang/String;I)V

    sput-object v3, Llt0$a;->ERROR:Llt0$a;

    filled-new-array {v0, v1, v2, v3}, [Llt0$a;

    move-result-object v0

    sput-object v0, Llt0$a;->$VALUES:[Llt0$a;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Llt0$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)Llt0$a;
    .locals 1

    const-class v0, Llt0$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llt0$a;

    return-object p0
.end method

.method public static values()[Llt0$a;
    .locals 1

    sget-object v0, Llt0$a;->$VALUES:[Llt0$a;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llt0$a;

    return-object v0
.end method
